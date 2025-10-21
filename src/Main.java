//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String typeTax1 = "PROPORTIONAL";
        String typeTax2 = "PROGRESSIVE";
        Employee[] employees = new Employee[10];
        Employee[] employees2 = new Employee[2];

        Employee emp1 = new Employee("Ivanov", "Ivan", "Ivanovich", 2, 70000);
        Employee emp2 = new Employee("Petrov", "Petr", "Petrovich", 4, 160000);
        Employee emp3 = new Employee("Semenova", "Irina", "Olegovna", 3, 400000);

        System.out.println();

        System.out.println(emp1);
        System.out.println(emp2);

        System.out.println();

        emp1.printShortInfo();
        emp2.printShortInfo();

        EmployeeBook book = new EmployeeBook(employees);
        book.addEmployeeInBook(emp1);
        book.addEmployeeInBook(emp2);
        book.addEmployeeInBook(emp3);

        System.out.println();

        book.printBook();
        System.out.println();

        EmployeeBook book2 = new EmployeeBook(employees2);
        book2.addEmployeeInBook(emp1);
        book2.addEmployeeInBook(emp2);
        book2.addEmployeeInBook(emp3);//нет места для записи
        System.out.println();
        book2.printBook();//печатаем что влезло

        System.out.println();
        book.averageSalary();

        System.out.println();
        book.taxPrint(typeTax1);
        System.out.println();
        book.taxPrint(typeTax2);

        System.out.println();
        book.indexingSalary(4,0.17);

        System.out.println();
        book.salaryFilter(3,50000);

        System.out.println("\nПоследний метод:");
        book.salaryFilterTwo(100000, 2);

        Employee empForEquals = new Employee("Fadeev", "Nikita", "Ivanovich", 1, 70000);

        System.out.println();
        book.equalsSalary(empForEquals);

        System.out.println();
        book.foundPlace(empForEquals);

        System.out.println();
        book.foundEqualsId(3);

        System.out.println();
        EmployeeBook bookTest11 = new EmployeeBook(employees);
        for (int i = 0; i < 11; i++) {
            bookTest11.addEmployeeInBook(emp1);
        }
    }
}