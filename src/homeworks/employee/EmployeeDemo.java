package homeworks.employee;

import java.util.Scanner;

import homeworks.employee.exception.CompanyNotFoundException;
import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.EmployeeNotFoundException;
import homeworks.employee.exception.InvalidSalaryException;

public class EmployeeDemo {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        EmployeeStorage employeeStorage = new EmployeeStorage();
        CompanyStorage companyStorage = new CompanyStorage();

        while (true) {

            System.out.println("0. exit");
            System.out.println("1. add employee");
            System.out.println("2. print all employees");
            System.out.println("3. search employee by ID");
            System.out.println("4. print employees by company name");
            System.out.println("5. add company");
            System.out.println("6. print all companies");
            System.out.println("7. search company by ID");
            System.out.println("8. print employees by company ID");
            System.out.println("9. change employee company");
            System.out.println("10. print employee's company info");
            System.out.println("11. change employee status");
            System.out.println("12. search employees by status");
            System.out.println("13. search employees by department");
            System.out.println("14. change employee salary");
            System.out.println("15. print available statuses");
            System.out.println("16. print available departments");

            System.out.print("choose command: ");
            int command = Integer.parseInt(scanner.nextLine());

            switch (command) {

                case 0:
                    System.out.println("bye");
                    return;

                case 1:
                    try {
                        System.out.print("enter name: ");
                        String name = scanner.nextLine();

                        System.out.print("enter surname: ");
                        String surname = scanner.nextLine();

                        System.out.print("enter employee ID: ");
                        String employeeID = scanner.nextLine();

                        System.out.print("enter salary: ");
                        double salary = Double.parseDouble(scanner.nextLine());

                        System.out.print("enter company ID: ");
                        String companyID = scanner.nextLine();

                        Company company = companyStorage.getById(companyID);

                        System.out.print("enter position: ");
                        String position = scanner.nextLine();

                        System.out.print("enter department (ENGINEERING, HR, SALES, MARKETING, FINANCE, SUPPORT): ");
                        String departmentInput = scanner.nextLine();

                        Department department = Department.valueOf(departmentInput);

                        Employee employee = new Employee(
                                name, surname, employeeID,
                                salary, company, position, department
                        );

                        employeeStorage.add(employee);
                        System.out.println("employee added successfully");

                    } catch (CompanyNotFoundException e) {
                        System.out.println("error: " + e.getMessage());

                    } catch (DuplicateEmployeeException e) {
                        System.out.println("error: " + e.getMessage());

                    } catch (InvalidSalaryException e) {
                        System.out.println("error: " + e.getMessage());

                    } catch (IllegalArgumentException e) {
                        System.out.println("invalid input. Please check the salary or department.");
                    }
                    break;

                case 2:
                    employeeStorage.printAll();
                    break;

                case 3:
                    try {
                        System.out.print("enter employee ID: ");
                        String searchEmployeeID = scanner.nextLine();

                        Employee foundEmployee = employeeStorage.getById(searchEmployeeID);

                        System.out.println(foundEmployee);

                    } catch (EmployeeNotFoundException e) {
                        System.out.println("error: " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.print("enter company name: ");
                    String companyName = scanner.nextLine();

                    employeeStorage.printByCompanyName(companyName);
                    break;

                case 5:
                    System.out.print("enter company ID: ");
                    String newCompanyID = scanner.nextLine();

                    System.out.print("enter company name: ");
                    String newCompanyName = scanner.nextLine();

                    System.out.print("enter industry: ");
                    String industry = scanner.nextLine();

                    System.out.print("enter country: ");
                    String country = scanner.nextLine();

                    Company newCompany = new Company(
                            newCompanyID, newCompanyName, industry, country
                    );

                    companyStorage.add(newCompany);
                    break;

                case 6:
                    companyStorage.printAll();
                    break;

                case 7:
                    try {
                        System.out.print("enter company ID: ");
                        String searchCompanyID = scanner.nextLine();

                        Company foundCompany = companyStorage.getById(searchCompanyID);

                        System.out.println(foundCompany);

                    } catch (CompanyNotFoundException e) {
                        System.out.println("error: " + e.getMessage());
                    }
                    break;

                case 8:
                    System.out.print("enter company ID: ");
                    String employeeCompanyID = scanner.nextLine();

                    employeeStorage.printByCompanyId(employeeCompanyID);
                    break;


                case 9:
                    try {
                        System.out.print("enter employee ID: ");
                        String changeEmployeeID = scanner.nextLine();

                        Employee employeeToChange = employeeStorage.getById(changeEmployeeID);

                        System.out.print("enter new company ID: ");
                        String targetCompanyID = scanner.nextLine();

                        Company targetCompany = companyStorage.getById(targetCompanyID);

                        employeeToChange.setCompany(targetCompany);

                        System.out.println("employee company changed successfully");

                    } catch (EmployeeNotFoundException e) {
                        System.out.println("error: " + e.getMessage());

                    } catch (CompanyNotFoundException e) {
                        System.out.println("error: " + e.getMessage());
                    }
                    break;


                case 10:
                    try {
                        System.out.print("enter employee ID: ");
                        String infoEmployeeID = scanner.nextLine();

                        Employee infoEmployee = employeeStorage.getById(infoEmployeeID);

                        System.out.println(infoEmployee.getCompany());

                    } catch (EmployeeNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 11:
                    try {
                        System.out.print("enter employee ID: ");
                        String statusEmployeeID = scanner.nextLine();

                        Employee statusEmployee = employeeStorage.getById(statusEmployeeID);

                        System.out.println("Current status: " + statusEmployee.getStatus());

                        System.out.print("enter new status (ACTIVE, ON_LEAVE, INACTIVE, FIRED): ");
                        String newStatusInput = scanner.nextLine();

                        EmployeeStatus newStatus = EmployeeStatus.valueOf(newStatusInput);

                        statusEmployee.setStatus(newStatus);

                        System.out.println("Employee status successfully updated.");

                    } catch (EmployeeNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());

                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid status. Please enter a valid status.");
                    }
                    break;

                case 12:
                    try {
                        System.out.print("enter employee status (ACTIVE, ON_LEAVE, INACTIVE, FIRED): ");
                        String statusInput = scanner.nextLine();

                        EmployeeStatus status = EmployeeStatus.valueOf(statusInput);

                        employeeStorage.printByStatus(status);

                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid status. Please enter a valid status.");
                    }
                    break;


                case 13:
                    try {
                        System.out.print("enter department (ENGINEERING, HR, SALES, MARKETING, FINANCE, SUPPORT): ");
                        String departmentInput = scanner.nextLine();

                        Department department = Department.valueOf(departmentInput);

                        employeeStorage.printByDepartment(department);

                    } catch (IllegalArgumentException e) {
                        System.out.println("invalid department. please enter a valid department.");
                    }
                    break;

                case 14:
                    try {
                        System.out.print("enter employee ID: ");
                        String salaryEmployeeID = scanner.nextLine();

                        Employee salaryEmployee = employeeStorage.getById(salaryEmployeeID);

                        System.out.println("Current salary: " + salaryEmployee.getSalary());

                        System.out.print("enter new salary: ");
                        double newSalary = Double.parseDouble(scanner.nextLine());

                        salaryEmployee.setSalary(newSalary);

                        System.out.println("salary successfully updated.");

                    } catch (EmployeeNotFoundException e) {
                        System.out.println("error: " + e.getMessage());

                    } catch (InvalidSalaryException e) {
                        System.out.println("error: " + e.getMessage());

                    } catch (NumberFormatException e) {
                        System.out.println("invalid salary. Please enter a number.");
                    }
                    break;

                case 15:
                    System.out.println("available statuses:");

                    for (EmployeeStatus status : EmployeeStatus.values()) {
                        System.out.println(status);
                    }
                    break;

                case 16:
                    System.out.println("available departments:");

                    for (Department department : Department.values()) {
                        System.out.println(department);
                    }
                    break;


                default:
                    System.out.println("invalid command :(((");
            }
        }
    }
}