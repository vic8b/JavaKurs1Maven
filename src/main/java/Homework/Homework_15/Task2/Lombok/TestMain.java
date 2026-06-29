package Homework.Homework_15.Task2.Lombok;

import java.math.BigDecimal;

class TestMain {
    public static void main(String[] args) {
        Product productNoArgs = new Product();
        System.out.println("No args product");
        System.out.println("toString: " + productNoArgs);
        System.out.println("Getter: " + productNoArgs.getColor());
        productNoArgs.setQuantity(4);
        productNoArgs.setColor("blue");
        productNoArgs.setExpiration(true);
        System.out.println("Setter: " + productNoArgs);
        System.out.println("Hashcode: " + productNoArgs.hashCode());

        Product productArgs = new Product(3, "red", false);
        System.out.println("Args product");
        System.out.println("toString: " + productArgs);
        System.out.println("Getter: " + productArgs.getColor());
        productArgs.setQuantity(10);
        productArgs.setColor("yellow");
        System.out.println("Setter: " + productArgs);
        System.out.println("Hashcode: " + productArgs.hashCode());
        System.out.println("Products equals: " + productArgs.equals(productNoArgs) + " (should be false)");

        Product productEquals = new Product(4, "blue", true);
        System.out.println("2nd equals: " + productEquals.equals(productNoArgs) + " (should be true)");
        System.out.println();

        System.out.println("Order with @Data");
        Order order = new Order(10);
        System.out.println("toString (quantity exluded): " + order);
        System.out.println("Quantity:");
        System.out.println("Getter: " + order.getQuantity());
        order.setQuantity(13);
        System.out.println("Setter: " + order.getQuantity());
        System.out.println();

        System.out.println("Money with @Value");
        Money money = new Money(new BigDecimal("10"));
        System.out.println("toString: " + money);
        System.out.println("Getter: " + money.getQuantity());
        System.out.println();

        User user1 = User.create()
                .name("Mark")
                .age(18)
                .id(1)
                .complete();

        User user2 = User.create()
                .name("Andrew")
                .age(23)
                .id(2)
                .complete();

        User user3 = User.create()
                .name("Jack")
                .age(29)
                .id(3)
                .complete();

        System.out.println("User built (SuperBuilder) with parameters:");
        System.out.println(user1 + ", " + user2 + ", " + user3);
        System.out.println();

        CompanyUser companyUser1 = CompanyUser.create().name("John").age(30).id(3).company("Nestle").complete();
        System.out.println("CompanyUser extends User:");
        System.out.println(companyUser1);
        System.out.println();

        System.out.println("Company builder:");
        Company testCompany = Company.builder()
                .name("Nestle")
                .user(user1)
                .user(user2)
                .user(user3)
                .user(companyUser1)
                .build();
        System.out.println(testCompany);
    }
}
