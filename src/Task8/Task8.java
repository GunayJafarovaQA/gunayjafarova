package Task8;

import java.util.HashMap;
import java.util.Map;

// Tapşırıq 8: Filial hesabatı

public class Task8 {
    public static void main(String[] args) {
        HashMap<String, Integer> filiallar = new HashMap<>();
        filiallar.put("28 May", 145);
        filiallar.put("Nərimanov", 98);
        filiallar.put("Gənclik", 210);
        filiallar.put("Nəsimi", 76);

        System.out.println("--- İlkin hesabat ---");
        for (Map.Entry<String, Integer> cut : filiallar.entrySet()) {
            System.out.println(cut.getKey() + " -> " + cut.getValue());
        }

        filiallar.remove("Nəsimi");

        System.out.println("\n--- Yenilənmiş hesabat (Nəsimi bağlandı) ---");
        for (Map.Entry<String, Integer> cut : filiallar.entrySet()) {
            System.out.println(cut.getKey() + " -> " + cut.getValue());  }
    }
}
