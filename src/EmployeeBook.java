public class EmployeeBook {
    private Employee[] emp;
    private int size = 0;
    private double total;
    //private int count = 0;

    public EmployeeBook(Employee[] emp) {
        this.emp = emp;
    }

    public void addEmployeeInBook(Employee employee) {
        if (employee == null) {
            System.out.println("Пустое значение");
            return;
        }

        if (size >= emp.length) {
            System.out.println("Нет места для записи.");
            return;
        }

        this.emp[size] = employee;
        size++;
    }

    public void printBook() {

        if (emp[0] == null) {
            System.out.println("Журнал пустой.");
        }


        for (Employee employee : emp) {
            if (employee != null) {
                System.out.println(employee);
            }
        }
    }

    public void averageSalary() {
        int count = 0;
        double average;

        if (emp[0] == null) System.out.println("Журнал пустой.");

        for (Employee employee : emp) {
            if (employee != null) {
                total = employee.getSalary() + total;
                count++;
            } else break;
        }
        average = total / count;
        System.out.println("Средняя зарплата сотрудников: " + average);
    }

    public void taxPrint(String taxType) {
        int t;
        double tax = 0;

        if (emp[0] == null) System.out.println("Журнал пустой.");

        if (taxType.equals("PROPORTIONAL")) {
            t = 0;
        } else if (taxType.equals("PROGRESSIVE")) {
            t = 1;
        } else {
            System.out.println("Неизвестный метод расчета.");
            return;
        }

        switch (t) {
            case 0:
                System.out.println("По схеме PROPORTIONAL.");
                for (Employee employee : emp) {
                    if (employee != null) {
                        tax = employee.getSalary() * 0.13;
                        System.out.println("Налог работника " + employee.getFirstName() + " составляет - " + tax + " руб.");
                    }
                }
                break;
            case 1:
                System.out.println("По схеме PROGRESSIVE.");
                for (Employee employee : emp) {
                    if (employee != null) {
                        if (employee.getSalary() <= 150000) tax = employee.getSalary() * 0.13;
                        if (employee.getSalary() > 150000 && employee.getSalary() <= 350000)
                            tax = employee.getSalary() * 0.17;
                        if (employee.getSalary() > 350000) tax = employee.getSalary() * 0.21;
                        System.out.println("Налог работника " + employee.getFirstName() + " составляет - " + tax + " руб.");
                    } else return;
                }
                break;
            default:
                break;
        }
    }

    public void indexingSalary(int department, double percent) {

        if (department < 1 || department > 5) {
            System.out.println("Номер отдела должен быть от 1 до 5.");
            return;
        }

        if (percent == 0) {
            System.out.println("Процент индексации равен 0. Изменения не применяются.");
            return;
        }

        if (emp[0] == null) {
            System.out.println("Журнал пустой.");
            return;
        }

        for (Employee employee : emp) {
            if (employee != null) {
                if (employee.getDepartment() != department) continue;

                employee.setSalary(employee.getSalary() + (employee.getSalary() * percent));
                System.out.println("Индексация прошла успешно у " + employee.getFirstName() + ". Новая ЗП: " + employee.getSalary() + " руб.");
            } else return;
        }
    }

    public void salaryFilter(int department, double salaryFilter) {
        boolean found = false;

        if (department < 1 || department > 5) {
            System.out.println("Номер отдела должен быть от 1 до 5.");
            return;
        }

        if (emp[0] == null) {
            System.out.println("Журнал пустой.");
            return;
        }

        for (Employee employee : emp) {
            if (employee != null && employee.getDepartment() == department && employee.getSalary() > salaryFilter) {
                System.out.println("Порядковый номер сотрудника: " + employee.getId());
                employee.printShortInfo();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Ни одного совпадения не найдено.");
        }
    }

    /*public int countEmployees() {
        if (emp[0] == null) System.out.println("Журнал пустой.");

        for (Employee employee : emp) {
            if (employee != null) {
                total = employee.getSalary() + total;
                count++;
            } else break;
        }
        return count;
    }*/

    public void salaryFilterTwo(double wage, int countEmployees) {
        boolean found = false;
        int index = countEmployees;

        if (countEmployees == 0) {
            System.out.println("Количество сотрудников не должно равняться 0.");
            return;
        }

        for (Employee employee : emp) {
            while (countEmployees > 0) {
                if (employee != null && employee.getSalary() < wage) {
                    employee.printShortInfo();
                    countEmployees--;
                    found = true;
                }
                if (countEmployees != 0) {
                    found = false;
                    break;
                }
            }
        }
        if (!found && countEmployees == index) System.out.println("Сотрудники не подходят под условия.");
        if (!found && countEmployees < index) System.out.println("Больше никто не подходит.");
    }

    public boolean equalsSalary(Employee empFound) {
        boolean found = false;

        for (Employee employee : emp) {
            if (employee != null && employee.equals(empFound)) {
                found = true;
            }
        }
        System.out.println("Найденные совпадения: " + found);
        return found;
    }

    public boolean foundPlace(Employee employeeAdd) {
        boolean found = false;

        for (Employee employee : emp) {
            if (employee != null) {
                continue;
            } else {
                addEmployeeInBook(employeeAdd);
                found = true;
                System.out.println("Сотрудник добавлен!");
                printBook();
                break;
            }
        }
        if (!found) System.out.println("Нет свободного места в журнале.");
        return found;
    }

    public boolean foundEqualsId(int id) {
        boolean found = false;

        for (Employee employee : emp) {
            if (employee != null && employee.getId() == id) {
                System.out.println("Найден сотрудник под заданным номером " + id + ":");
                employee.printShortInfo();
                found = true;
            }
        }
        if (!found) System.out.println("Сотрудник не найден по заданному id.");
        return found;
    }
}


