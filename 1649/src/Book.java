public class Book {
    private static int idCounter = 001;
    private final int bookId;
    private final String title;
    private final String author;
    private final double price;
    private int stock;
    private final String currency; // mệnh giá

    public Book(String title, String author, double price, int stock, String currency) {
        this.bookId = idCounter++;
        this.title = title;
        this.author = author;
        this.price = price;
        this.stock = stock;
        this.currency = currency;
    }

    public int getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public String getCurrency() { return currency; }

    public void reduceStock(int quantity) {
        if (quantity <= stock) stock -= quantity;
    }

    @Override
    public String toString() {
        return bookId + " | " + title + " | " + author + " | " 
               + price + " " + currency + " | Stock: " + stock;
    }
}
