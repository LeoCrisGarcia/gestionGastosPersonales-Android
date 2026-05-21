import { Injectable } from '@nestjs/common';
import { PrismaClient } from '@prisma/client';

@Injectable()
export class StatisticsService {
  constructor(private prisma: PrismaClient) {}

  async summary(userId: string, month?: string) {
    const date = month ? new Date(month) : new Date();
    const year = date.getFullYear();
    const monthNum = date.getMonth();

    const start = new Date(year, monthNum, 1);
    const end = new Date(year, monthNum + 1, 0, 23, 59, 59, 999);

    const [expenses, categoryTotals] = await Promise.all([
      this.prisma.expense.aggregate({
        where: { userId, date: { gte: start, lte: end } },
        _sum: { amount: true },
        _count: true,
      }),
      this.prisma.category.findMany({
        where: { userId },
        include: {
          expenses: {
            where: { date: { gte: start, lte: end } },
            select: { amount: true },
          },
        },
      }),
    ]);

    const byCategory = categoryTotals
      .map((c) => ({
        id: c.id,
        name: c.name,
        icon: c.icon,
        color: c.color,
        total: c.expenses.reduce((sum, e) => sum + e.amount, 0),
        count: c.expenses.length,
      }))
      .filter((c) => c.count > 0)
      .sort((a, b) => b.total - a.total);

    return {
      total: expenses._sum.amount ?? 0,
      count: expenses._count,
      byCategory,
      period: { year, month: monthNum + 1 },
    };
  }

  async byCategory(
    userId: string,
    from?: string,
    to?: string,
  ) {
    const where: any = { userId };
    if (from || to) {
      where.date = {};
      if (from) where.date.gte = new Date(from);
      if (to) where.date.lte = new Date(to);
    }

    const categories = await this.prisma.category.findMany({
      where: { userId },
      include: {
        expenses: {
          where: from || to ? {
            date: {
              ...(from ? { gte: new Date(from) } : {}),
              ...(to ? { lte: new Date(to) } : {}),
            },
          } : {},
          select: { amount: true, date: true },
          orderBy: { date: 'asc' },
        },
      },
    });

    const grandTotal = categories.reduce(
      (sum, c) => sum + c.expenses.reduce((s, e) => s + e.amount, 0),
      0,
    );

    return categories
      .map((c) => {
        const total = c.expenses.reduce((sum, e) => sum + e.amount, 0);
        return {
          id: c.id,
          name: c.name,
          icon: c.icon,
          color: c.color,
          total,
          percentage: grandTotal > 0 ? Math.round((total / grandTotal) * 100) : 0,
          count: c.expenses.length,
          daily: c.expenses.reduce(
            (acc, e) => {
              const day = e.date.toISOString().slice(0, 10);
              acc[day] = (acc[day] ?? 0) + e.amount;
              return acc;
            },
            {} as Record<string, number>,
          ),
        };
      })
      .filter((c) => c.count > 0)
      .sort((a, b) => b.total - a.total);
  }
}
