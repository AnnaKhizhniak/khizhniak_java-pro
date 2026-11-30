import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Product {
  private static int counter = 0;
  private int id;
  private String type;
  private double price;
  private boolean discount;
  private LocalDateTime createdDate;
  private static final DateTimeFormatter DATE_FORMATTER =
      DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

  public Product(String type, double price) {
    this.price = price;
    this.type = type;
    this.id = ++counter;
  }

  public Product(String type, double price, boolean discount) {
    this(type, price);
    this.discount = discount;
    this.createdDate = LocalDateTime.now();
  }

  public Product(Product product) {
    this.id = product.id;
    this.type = product.type;
    this.price = product.price;
    this.discount = product.discount;
    this.createdDate = product.createdDate;
  }

  public String getType() {
    return type;
  }

  public double getPrice() {
    return price;
  }

  public int getId() {
    return id;
  }

  public boolean isDiscount() {
    return discount;
  }

  public void setPrice(double price) {
    this.price = price;
  }

  public LocalDateTime getCreatedDate() {
    return createdDate;
  }

  @Override
  public String toString() {
    return "Product{" +
        "type='" + type + '\'' +
        ", price=" + price +
        ", discount=" + discount +
        (createdDate != null ? ", createdDate=" + createdDate.format(DATE_FORMATTER) : "")  +
        '}';
  }
}
