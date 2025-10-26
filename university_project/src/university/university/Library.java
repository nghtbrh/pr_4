package university.university;

public class Library {
    protected int totalBooks;

    public Library(int totalBooks) {
        this.totalBooks = totalBooks;
    }

    @Override
    public String toString() {
        return "Library{" + totalBooks + " книг}";
    }
}

