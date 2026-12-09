//650610855 Rudjaya Witthayaprapakorn
public class Book {
    String title;
    String author;
    double price;

    public Book() {
        this("Unknown title", "Unknown author", 0.0);
    }

    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        if (price > 0)
            this.price = price;
    }

    public String getDetails() {
        return "Title: " + this.title + "\nAuthor: "
                + this.author + "\nPrice: " + this.price;
    }

    public void updatePrice(double newPrice) {
        if (newPrice > 0)
            this.price = newPrice;
    }

    public void applyDiscount(double discount) {
        if (discount > 0.00 && discount < 100.00) {
            this.price = this.price - (this.price * discount / 100);
            System.out.println("Discount applied: " + discount + "%");
            System.out.println("Updated price: " + this.price);
        } else {
            System.out.println("Invalid discount percentage.");
        }
    }
}