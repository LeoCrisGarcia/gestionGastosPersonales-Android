import { IsNumber, IsString, IsOptional, IsDateString } from 'class-validator';

export class CreateExpenseDto {
  @IsNumber()
  amount!: number;

  @IsString()
  description!: string;

  @IsOptional()
  @IsDateString()
  date?: string;

  @IsString()
  categoryId!: string;
}
