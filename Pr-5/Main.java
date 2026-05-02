// 5. Create a class Book with private fields title and author, then create a subclass EBook that adds fileSize and display information using getters and setters.
class Book {
    private String title;
    private String author;

    Book(String title, String author) {
        setTitle(title);
        setAuthor(author);
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public void setTitle(String title) {
        if (title != null && !title.isEmpty()) {
            this.title = title;
        } else {
            System.out.println("Title Can't Be Blank...");
        }
    }

    public void setAuthor(String author) {
        if (author != null && !author.isEmpty()) {
            this.author = author;
        } else {
            System.out.println("Author Can't Be Blank...");
        }
    }
}

class EBook extends Book {
    private double fileSize;

    EBook(String title, String author, double fileSize) {
        super(title, author);
        setFileSize(fileSize);
    }

    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        if (fileSize > 0) {
            this.fileSize = fileSize;
        } else {
            System.out.println("Invalid File Size...");
        }
    }

    public void display() {
        System.out.println("---------- Book Details ----------");
        System.out.println("Title: " + getTitle());
        System.out.println("Author: " + getAuthor());
        System.out.println("File Size: " + getFileSize());
    }
}