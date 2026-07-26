package Task7;

import java.util.HashMap;
import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        HashMap<String, String> mushteriler = new HashMap<>();
        mushteriler.put("C001", "Gunay Jafarova");
        mushteriler.put("C002", "Aydan Quliyeva");
        mushteriler.put("C003", "Rəşad Əliyev");
        mushteriler.put("C004", "Nigar Həsənova");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Müştəri kodunu daxil edin: ");
        String kod = scanner.nextLine();

        if (mushteriler.containsKey(kod)) {
            System.out.println("Müştəri: " + mushteriler.get(kod));
        } else {
            System.out.println("Belə müştəri tapılmadı");
        }

        scanner.close();
    }
}

