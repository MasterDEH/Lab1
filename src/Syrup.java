import java.util.Scanner;

public class Syrup extends Medication implements Treat{
    int volume;
    SyrupType type;

    Syrup() {
        super();
        volume = 0;
        type = SyrupType.COUGH;
    }
    Syrup (String name, double price, int volume, SyrupType type) {
        super(name, price);
        this.volume = volume;
        this.type = type;
    }
    public void setVolume (int volume) {
        this.volume =volume;
    }
    public int getVolume () {
        return volume;
    }
    public SyrupType getType() {
        return type;
    }
    @Override 
    public String toString() {
        return super.toString() + 
               "Тип: сироп.\n"+
               "Объем: " + volume + "\n" +
               "Описание: " + type.getDescription() + "\n";
    }
    public void input(Scanner scanner) {
        System.out.println("Введите сироп:");
        super.input(scanner);
        System.out.print("Введите объем: ");
        this.volume = scanner.nextInt();
        System.out.print("Введите тип: 0 - COUGH, 1 - ANTIPYRETIC, 2 - EXPECTORANT, 3 - VITAMIN\n");
        this.type = SyrupType.values()[scanner.nextInt()];
        scanner.nextLine();
    }
    public void output() {
        System.out.println(this.toString());
    }
    @Override
    public void apply() {
        System.out.println("Применение: пить");
    }
    @Override
    public String getDiseaseTarget() {
        switch (type) {
            case COUGH: return "Кашель, бронхит";
            case ANTIPYRETIC: return "Повышенная температура";
            case EXPECTORANT: return "Заболевания дыхательных путей";
            case VITAMIN: return "Авитаминоз, профилактика";
            default: return "Не указано";
        }
    }
    @Override
    public int getAgeRestrictions() {
        switch (type) {
            case COUGH: return 3;
            case ANTIPYRETIC: return 5;
            case EXPECTORANT: return 15;
            case VITAMIN: return 0;
            default: return 18;
        }
    }
}
