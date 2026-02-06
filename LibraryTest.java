package practice_3;

public class LibraryTest {
    public static void main(String[] args) {


        Library author1 = new Library("Ужас", "Vasya", 2000, "Ужасы");


        author1.year = 3000;
        author1.author = "Artem";
        author1.category = "Comedy";
        author1.setBookTitle("Я поменял через сеттер");

        author1.printInfo1();

    }
}
