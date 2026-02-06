package practice_3;

public class Company {

    static String companyName = "ASUS company";
    final int employeeID;
    String employeeName;

    public Company(int employeeID, String employeeName) {
        this.employeeID = employeeID;
        this.employeeName = employeeName;
    }

    static void printCompanyName() {
        System.out.println(companyName);
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

   /* public void setEmployeeID(int employeeID) {
        this.employeeID = employeeID;      // Метод сеттер не подходит для данного поля,
    }*/                                  //   т.к. поме employeeID - содержет ключевое слово final.


    public void printInfo() {
        System.out.println("Название компании: " + companyName);
        System.out.println("Имя сотрудника: " + getEmployeeName());
        System.out.println("ID сотрудника: " + employeeID);
    }

}
