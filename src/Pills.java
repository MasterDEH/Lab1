import java.util.Scanner;

public class Pills extends Medication implements Treat{
    private int count;

    Pills() {
        super();
        count = 0;
    }
    Pills (String name, double price, int count){
        super(name, price);
        this.count = count;
    }
    public void setCount (int count) {
        this.count = count;
    }
    public int getCount () {
        return count;
    }
    @Override 
    public String toString() {
        return super.toString() + 
               "Тип: таблетки.\n"+
               "Количество: " + count + "\n";
    }
    public void input(Scanner scanner) {
        System.out.println("Введите таблетки:");
        super.input(scanner);
        System.out.print("Введите количество: ");
        this.count = scanner.nextInt();
        scanner.nextLine();
    }
    public void output() {
        System.out.println(this.toString());
    }
    @Override
    public void apply() {
        System.out.println("Применение: рассасывать");
    }
    @Override
    public String getDiseaseTarget() {
        return "Головная боль, воспаление";
    }
    @Override
    public int getAgeRestrictions() {
        return 12;
    }
}
