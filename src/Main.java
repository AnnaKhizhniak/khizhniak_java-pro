import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
  static void main(String[] args) {
    List<Product> products = new ArrayList<>();
    products.add(new Product("book", 1234.56));
    products.add(new Product("phone", 2930.56));
    products.add(new Product("book", 3456.23));
    products.add(new Product("tablet", 7654.12));
    products.add(new Product("tablet", 65437.98));
    products.add(new Product("tablet", 345567.00));
    products.add(new Product("book", 5432));
    products.add(new Product("laptop", 56784.89));
    products.add(new Product("book", 1234.56, true));
    products.add(new Product("phone", 2930.56, true));
    products.add(new Product("book", 3456.23, true));
    products.add(new Product("tablet", 7654.12, true));
    products.add(new Product("tablet", 65437.98, true));
    products.add(new Product("tablet", 345567.00, true));
    products.add(new Product("book", 5432, true));
    products.add(new Product("laptop", 56784.89, true));

    List<Product> filteredProducts = filterByTypeAndPrice("book", 250, products);
    filteredProducts.forEach(System.out::println);

    List<Product> filteredProductsWithDiscount = filterByTypeAndPriceWithDiscount("book", products);
    filteredProductsWithDiscount.forEach(System.out::println);

    // will be exception
    Product cheeperProduct = getCheeperProduct("knife", products);
    System.out.println(cheeperProduct);

    List<Product> lastAdded = getLastAddedProducts(3, products);
    System.out.println(lastAdded);

    double generalPriceOfProductsAddedThisYear = generalPrice("book", 75, products);
    System.out.println(generalPriceOfProductsAddedThisYear);

    Map<String, List<Product>> groupedCollection = groupByObjectType(products);
    System.out.println(groupedCollection);

  }

  public static List<Product> filterByTypeAndPrice(String type, double price, List<Product> products) {
    return products.stream()
        .filter(product -> product.getType().equals(type) && product.getPrice() > price)
        .toList();
  }

  public static List<Product> filterByTypeAndPriceWithDiscount(String type, List<Product> products) {
    return products.stream()
        .filter(product -> product.getType().equals(type) && product.isDiscount())
        .map(product -> {
          Product copy = new Product(product);
          copy.setPrice(copy.getPrice() * 0.9);
          return copy;
        })
        .toList();
  }

  public static Product getCheeperProduct(String type, List<Product> products) {
    return products.stream()
        .filter(product -> product.getType().equals(type))
        .min(Comparator.comparingDouble(Product::getPrice))
        .orElseThrow(() -> new NoSuchElementException("The product [ category: " + type + " ] did not found!"));
  }

  public static List<Product> getLastAddedProducts(int count, List<Product> products) {
    return products.stream()
        .filter(product -> product.getCreatedDate() != null)
        .sorted(Comparator.comparing(Product::getCreatedDate).reversed())
        .limit(count)
        .toList();
  }

  public static double generalPrice(String type, double price, List<Product> products) {
    return products.stream()
        .filter(product -> product.getCreatedDate() != null
                && product.getCreatedDate().getYear() == LocalDateTime.now().getYear()
                && product.getType().equals(type)
                && product.getPrice() <= price
              )
        .mapToDouble(Product::getPrice)
        .sum();
  }

  public static Map<String, List<Product>> groupByObjectType(List<Product> products) {
    return products.stream()
        .collect(Collectors.groupingBy(Product::getType));
  }

}
