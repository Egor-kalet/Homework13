import java.util.Objects;

public class Main {
    public static void main(String[] args) {

        Product tomato = new Product(1, "Tomato", 100, "Vegetables");
        Product apple = new Product(2, "Apple", 50, "Fruits");
        Product tomato2 = new Product(1, "Tomato", 100, "Vegetables");
        Product cola = new Product(3, "Cola", 80, "Soda");
        Product fanta = new Product(4, "Fanta", 75, "Soda");


        System.out.println(tomato);
        System.out.println(apple);
        System.out.println(tomato2);
        System.out.println(cola);
        System.out.println(fanta);

        System.out.println(Objects.equals(tomato,tomato2));
        System.out.println(Objects.equals(tomato,apple));

        Product[] basket1 = {tomato,apple};
        Product[] basket2 = {cola,fanta};
        Product[] basket3 = {tomato,fanta};


        Order order1 = new Order("Ivan", basket1);
        Order order2 = new Order("Vladimir", basket2);
        Order order3 = new Order("Ivan", basket1);

        System.out.println(Objects.equals(order1,order2));
        System.out.println(Objects.equals(order1,order3));

        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);


    }
}