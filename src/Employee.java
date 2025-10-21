public class Employee {
    private String lastName;
    private String firstName;
    private String patronymic;
    private int department;
    private double salary;
    private static int idCount = 1;
    private int id;

    public Employee(String lastName, String firstName, String patronymic, int department, float salary) {
        this.id = idCount++;
        this.lastName = lastName;
        this.firstName = firstName;
        this.patronymic = patronymic;
        this.department = department;
        this.salary = salary;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public int getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public static int getIdCount() {
        return idCount;
    }

    public int getId() {
        return id;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {

        if (this == o) return true;

        if (o == null || getClass() != o.getClass()) {
            return false;
        }

        Employee otherSalary = (Employee) o;

        return this.salary == otherSalary.salary;
    }

    @Override
    public String toString() {
        return "№ " + id + ": " + firstName + " " + lastName + " " + patronymic + ", отдел - " + department + ", зарплата - " + salary + " руб.";
    }

    public void printShortInfo() {
        System.out.println("Имя: " + firstName + ", зарплата - " + salary + " руб.");
    }

}
