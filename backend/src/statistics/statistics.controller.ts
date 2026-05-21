import { Controller, Get, Query } from '@nestjs/common';
import { StatisticsService } from './statistics.service';
import { CurrentUser } from '../common/decorators/current-user.decorator';

@Controller('statistics')
export class StatisticsController {
  constructor(private stats: StatisticsService) {}

  @Get('summary')
  summary(
    @CurrentUser('id') userId: string,
    @Query('month') month?: string,
  ) {
    return this.stats.summary(userId, month);
  }

  @Get('by-category')
  byCategory(
    @CurrentUser('id') userId: string,
    @Query('from') from?: string,
    @Query('to') to?: string,
  ) {
    return this.stats.byCategory(userId, from, to);
  }
}
