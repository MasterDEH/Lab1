import java.util.Scanner;

public abstract class Medication {
    private String name;
    private double price;

    Medication (String name, double price) {
        this.name = name;
        this.price = price;
    }
    Medication () {
        this.name = "";
        this.price = 0;
    }
    public void setName (String name) {
        this.name = name;
    }
    public void setPrice (double price) {
        this.price = price;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    @Override 
    public String toString() {
        return "=== Медикамент ===\n" +
               "Название: " + name + "\n" +
               "Цена: " + price + " руб.\n";
    }
    public void input(Scanner scanner) {
        System.out.print("Введите название: ");
        this.name = scanner.nextLine();
        System.out.print("Введите цену: ");
        this.price = scanner.nextDouble();
    }
    public void output() {
        System.out.println(this.toString());
    }
    public abstract void  apply();
}
