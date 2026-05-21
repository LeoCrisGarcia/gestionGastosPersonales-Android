import {
  Injectable,
  ConflictException,
  UnauthorizedException,
} from '@nestjs/common';
import { JwtService } from '@nestjs/jwt';
import { PrismaClient } from '@prisma/client';
import * as bcrypt from 'bcryptjs';
import { v4 as uuid } from 'uuid';
import { RegisterDto } from './dto/register.dto';
import { LoginDto } from './dto/login.dto';

@Injectable()
export class AuthService {
  constructor(
    private prisma: PrismaClient,
    private jwt: JwtService,
  ) {}

  async register(dto: RegisterDto) {
    const exists = await this.prisma.user.findUnique({
      where: { email: dto.email },
    });
    if (exists) throw new ConflictException('El email ya está registrado');

    const hashed = await bcrypt.hash(dto.password, 10);
    const user = await this.prisma.user.create({
      data: { email: dto.email, name: dto.name, password: hashed },
    });

    await this._createDefaultCategories(user.id);

    return this._tokens(user);
  }

  async login(dto: LoginDto) {
    const user = await this.prisma.user.findUnique({
      where: { email: dto.email },
    });
    if (!user) throw new UnauthorizedException('Credenciales inválidas');

    const valid = await bcrypt.compare(dto.password, user.password);
    if (!valid) throw new UnauthorizedException('Credenciales inválidas');

    return this._tokens(user);
  }

  async refresh(refreshToken: string) {
    const stored = await this.prisma.refreshToken.findUnique({
      where: { token: refreshToken },
      include: { user: true },
    });
    if (!stored || stored.expiresAt < new Date()) {
      if (stored) {
        await this.prisma.refreshToken.delete({ where: { id: stored.id } });
      }
      throw new UnauthorizedException('Refresh token inválido o expirado');
    }

    await this.prisma.refreshToken.delete({ where: { id: stored.id } });
    return this._tokens(stored.user);
  }

  async getProfile(userId: string) {
    return this.prisma.user.findUnique({
      where: { id: userId },
      select: { id: true, email: true, name: true, createdAt: true },
    });
  }

  private async _tokens(user: { id: string; email: string }) {
    const accessToken = this.jwt.sign(
      { sub: user.id, email: user.email },
      { expiresIn: (process.env.JWT_EXPIRES_IN ?? '15m') as any },
    );

    const refreshToken = uuid();
    const expiresAt = new Date();
    expiresAt.setDate(expiresAt.getDate() + 7);

    await this.prisma.refreshToken.create({
      data: {
        token: refreshToken,
        userId: user.id,
        expiresAt,
      },
    });

    return {
      accessToken,
      refreshToken,
      user: { id: user.id, email: user.email },
    };
  }

  private async _createDefaultCategories(userId: string) {
    const defaults = [
      { name: 'Comida', icon: 'restaurant', color: '#FF6B6B' },
      { name: 'Transporte', icon: 'directions_car', color: '#4ECDC4' },
      { name: 'Servicios', icon: 'home', color: '#45B7D1' },
      { name: 'Entretenimiento', icon: 'movie', color: '#96CEB4' },
      { name: 'Salud', icon: 'local_hospital', color: '#FFEAA7' },
      { name: 'Educación', icon: 'school', color: '#DDA0DD' },
      { name: 'Ropa', icon: 'checkroom', color: '#98D8C8' },
      { name: 'Otros', icon: 'category', color: '#B0B0B0' },
    ];

    const existing = await this.prisma.category.findMany({
      where: { userId },
      select: { name: true },
    });
    const existingNames = new Set(existing.map((c) => c.name));
    const toCreate = defaults.filter((c) => !existingNames.has(c.name));

    if (toCreate.length > 0) {
      await this.prisma.category.createMany({
        data: toCreate.map((c) => ({ ...c, userId })),
      });
    }
  }
}
