public class Book {
    private BookGenre bookgenre;
    private Author author;

    public Book() {
        this.bookgenre = BookGenre.SCIENCE;
        this.author = new Author();
    }

    public Book(BookGenre bookgenre, Author author) {
        this.bookgenre = bookgenre;
        this.author = author;
    }

    public BookGenre getBookgenre() {
        return bookgenre;
    }

    public void setBookgenre(BookGenre bookgenre) {
        this.bookgenre = bookgenre;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }


    @Override
    public String toString() {
        return "Book info: Book Genre: %s".formatted(bookgenre) +
                "\nAuthor info: Author: %s".formatted(author);
    }
}
