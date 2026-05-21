import { Injectable, NotFoundException, ConflictException } from '@nestjs/common';
import { PrismaClient } from '@prisma/client';
import { CreateCategoryDto } from './dto/create-category.dto';
import { UpdateCategoryDto } from './dto/update-category.dto';

@Injectable()
export class CategoriesService {
  constructor(private prisma: PrismaClient) {}

  async findAll(userId: string) {
    return this.prisma.category.findMany({
      where: { userId },
      orderBy: { name: 'asc' },
    });
  }

  async findOne(id: string, userId: string) {
    const category = await this.prisma.category.findFirst({
      where: { id, userId },
      include: { _count: { select: { expenses: true } } },
    });
    if (!category) throw new NotFoundException('Categoría no encontrada');
    return category;
  }

  async create(userId: string, dto: CreateCategoryDto) {
    const existing = await this.prisma.category.findFirst({
      where: { userId, name: dto.name },
    });
    if (existing) throw new ConflictException('Ya existe una categoría con ese nombre');

    return this.prisma.category.create({
      data: { ...dto, userId },
    });
  }

  async update(id: string, userId: string, dto: UpdateCategoryDto) {
    await this.findOne(id, userId);

    if (dto.name) {
      const dup = await this.prisma.category.findFirst({
        where: { userId, name: dto.name, id: { not: id } },
      });
      if (dup) throw new ConflictException('Ya existe una categoría con ese nombre');
    }

    return this.prisma.category.update({
      where: { id },
      data: dto,
    });
  }

  async remove(id: string, userId: string) {
    await this.findOne(id, userId);

    const count = await this.prisma.expense.count({ where: { categoryId: id } });
    if (count > 0) {
      throw new ConflictException(
        `No se puede eliminar: ${count} gasto(s) usan esta categoría`,
      );
    }

    return this.prisma.category.delete({ where: { id } });
  }
}
