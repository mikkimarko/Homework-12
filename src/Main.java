//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Author pushkin = new Author("Александр", "Пушкин");
        Author tolstoy = new Author("Лев", "Толстой");

        Book bookOne = new Book("Евгений Онегин", pushkin, 1833);
        Book bookTwo = new Book("Война и мир", tolstoy, 1869);

        bookTwo.setPublicationYear(1873);

        System.out.println(
                bookOne.getTitle() + " — " +
                        bookOne.getAuthor().getFirstName() + " " +
                        bookOne.getAuthor().getLastName() + ", " +
                        bookOne.getPublicationYear()
        );

        System.out.println(
                bookTwo.getTitle() + " — " +
                        bookTwo.getAuthor().getFirstName() + " " +
                        bookTwo.getAuthor().getLastName() + ", " +
                        bookTwo.getPublicationYear()
        );
    }
    }
