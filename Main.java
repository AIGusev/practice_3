package practice_3;

public class Main {
    static void main(String[] args) {

        Company petya = new Company(1, "Петя");
        Company kolya = new Company(2, "Коля");

        Company.printCompanyName();

        petya.printInfo();
        kolya.printInfo();

        /*petya.employeeID(3);*/  // ошибка: final поле нельзя менять — проверка

        System.out.println();


        System.out.println(MathConstants.calculateCircleArea(1.2));
        System.out.println(MathConstants.calculateCircleArea(2.34));
        System.out.println(MathConstants.calculateCircumference(1.2));
        System.out.println(MathConstants.calculateCircumference(1.9));
        System.out.println();

        University student1 = new University(1, "Петя");
        University student2 = new University(2, "Коля");
        University student3 = new University(3, "Ваня");

        student1.printStudentInfo();
        System.out.println();
        student2.printStudentInfo();
        System.out.println();
        student3.printStudentInfo();
        System.out.println();

        University.changeUniversityName("МФЮА");

        student1.printStudentInfo();
        System.out.println();
        student2.printStudentInfo();
        System.out.println();
        student3.printStudentInfo();
        System.out.println();

        GameSettings game1 = new GameSettings("Крестики нолики");
        GameSettings game2 = new GameSettings("Гонки");

        GameSettings.setMaxPlayers(4);

        game1.addPlayer();
        game1.addPlayer();
        game1.addPlayer();
        game1.addPlayer();
        game2.addPlayer();
        game2.addPlayer();
        game2.addPlayer();
        game2.addPlayer();

        game1.printGameStatus();
        System.out.println();
        game2.printGameStatus();
        System.out.println();

        Person person1 = new Person("Artem", "Gusev", "123-12-1212");
        Person person2 = new Person("Anton", "Frolov", "321-21-3214");

        person2.setFirstName("Dima");

        person1.printPersonInfo();
        System.out.println();
        person2.printPersonInfo();


    }
}
