import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        // Medication med = new Medication("Pantenol",500);
        // System.out.println(">>> Ввод данных о препарате <<<");
        // med.input(scanner);
        // System.out.println("\n>>> Информация: <<<");
        // med.output();

        //Pills pil = new Pills();
        Syrup syr = new Syrup();
        syr.input(scanner);
        syr.output();
        syr.apply();
        System.out.println("Лечит: " + syr.getDiseaseTarget());
        System.out.println("Минимальный возраст: " + syr.getAgeRestrictions() + " лет");
        scanner.close();
    }
}
