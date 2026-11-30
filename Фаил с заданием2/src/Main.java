import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int earnings = 0;    // доходы
        int spendings = 0;   // расходы

        // Цикл будет работать, пока пользователь не введёт `end`
        while (true) {
            System.out.println("Выберите операцию и введите её номер:");
            System.out.println("1. Добавить новый доход");
            System.out.println("2. Добавить новый расход");
            System.out.println("3. Выбрать систему налогообложения");

            String input = scanner.nextLine();
            if ("end".equals(input)) {
                break;
            }

            int operation;
            try {
                operation = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Такой операции нет");
                continue;
            }

            switch (operation) {
                case 1:
                    System.out.println("Введите сумму дохода:");
                    String incomeStr = scanner.nextLine();
                    int income;
                    try {
                        income = Integer.parseInt(incomeStr);
                    } catch (NumberFormatException e) {
                        System.out.println("Некорректная сумма дохода");
                        break;
                    }
                    if (income <= 0) {
                        System.out.println("Сумма дохода должна быть положительным числом");
                        break;
                    }
                    earnings += income;
                    break;

                case 2:
                    System.out.println("Введите сумму расхода:");
                    String spendingStr = scanner.nextLine();
                    int spending;
                    try {
                        spending = Integer.parseInt(spendingStr);
                    } catch (NumberFormatException e) {
                        System.out.println("Некорректная сумма расхода");
                        break;
                    }
                    if (spending <= 0) {
                        System.out.println("Сумма расхода должна быть положительным числом");
                        break;
                    }
                    spendings += spending;
                    break;

                case 3:
                    int taxIncome = taxEarnings(earnings);
                    int taxIncomeMinusSpendings = taxEarningsMinusSpendings(earnings, spendings);
                    if (taxIncome < taxIncomeMinusSpendings) {
                        System.out.println("Мы советуем вам УСН доходы");
                        System.out.println("Ваш налог составит: " + taxIncome + " рублей");
                        System.out.println("Налог на другой системе: " + taxIncomeMinusSpendings + " рублей");
                        System.out.println("Экономия: " + (taxIncomeMinusSpendings - taxIncome) + " рублей");
                    } else if (taxIncomeMinusSpendings < taxIncome) {
                        System.out.println("Мы советуем вам УСН доходы минус расходы");
                        System.out.println("Ваш налог составит: " + taxIncomeMinusSpendings + " рублей");
                        System.out.println("Налог на другой системе: " + taxIncome + " рублей");
                        System.out.println("Экономия: " + (taxIncome - taxIncomeMinusSpendings) + " рублей");
                    } else {
                        System.out.println("Можете выбрать любую систему налогообложения");
                    }
                    break;

                default:
                    System.out.println("Такой операции нет");
            }
        }

        System.out.println("Программа завершена!");
    }

    public static int taxEarnings(int earnings) {
        int tax = earnings * 6 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;
        }
    }

    public static int taxEarningsMinusSpendings(int earnings, int spendings) {
        int tax = (earnings - spendings) * 15 / 100;
        if (tax >= 0) {
            return tax;
        } else {
            return 0;
        }
    }
}