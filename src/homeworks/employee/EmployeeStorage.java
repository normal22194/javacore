
package homeworks.employee;

import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeNotFoundException;

public class EmployeeStorage {

    private Employee[] employees = new Employee[10];
    private int size = 0;

    public void add(Employee employee) throws DuplicateEmployeeException {
        for (int i = 0; i < size; i++) {
            if (employees[i].equals(employee)) {
                throw new DuplicateEmployeeException(
                        "Employee with ID " + employee.getEmployeeID() + " already exists."
                );
            }
        }

        if (size == employees.length) {
            extend();
        }

        employees[size++] = employee;
    }

    private void extend() {
        Employee[] newEmployees = new Employee[employees.length + 10];

        for (int i = 0; i < size; i++) {
            newEmployees[i] = employees[i];
        }

        employees = newEmployees;
    }

    public void printAll() {
        if (size == 0) {
            System.out.println("No employees found.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(employees[i]);
            System.out.println("--------------------");
        }
    }

    public Employee getById(String id) throws EmployeeNotFoundException {
        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(id)) {
                return employees[i];
            }
        }

        throw new EmployeeNotFoundException(
                "Employee with ID " + id + " not found."
        );
    }

    public void printByCompanyName(String name) {
        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().getName().equalsIgnoreCase(name)) {
                System.out.println(employees[i]);
                System.out.println("--------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found for this company.");
        }
    }

    public void printByCompanyId(String id) {
        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().getCompanyId().equals(id)) {
                System.out.println(employees[i]);
                System.out.println("--------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found for this company.");
        }
    }

    public void printByStatus(EmployeeStatus status) {
        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getStatus() == status) {
                System.out.println(employees[i]);
                System.out.println("--------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found with this status.");
        }
    }

    public void printByDepartment(Department department) {
        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getDepartment() == department) {
                System.out.println(employees[i]);
                System.out.println("--------------------");
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found in this department.");
        }
    }
}
