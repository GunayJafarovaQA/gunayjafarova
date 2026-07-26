package Task5;

import java.util.ArrayList;

// Tapşırıq 5: VIP müştəri növbəsi (ArrayList)

public class Task5 {
    public static void main(String[] args) {
        ArrayList<String> novbe = new ArrayList<>();
        novbe.add("Elvin");
        novbe.add("Aysel");
        novbe.add("Gunay");
        novbe.add("Nigar");

        System.out.println("Əvvəlki növbə: " + novbe);

        // VIP müştəri başda dayanmalıdır, digərləri geriyə sürüşür
        novbe.add(0, "VIP - Kamran");
        System.out.println("VIP əlavə olunandan sonra: " + novbe);

        // Konkret adın növbədə olub-olmadığını yoxla
        String axtarilan = "Aysel";
        System.out.println("\"" + axtarilan + "\" növbədədirmi? " + novbe.contains(axtarilan));

        // Növbədəki bir müştərinin adını başqa adla əvəz et
        int indeks = novbe.indexOf("Gunay");
        if (indeks != -1) {
            novbe.set(indeks, "Gunay Jafarova");
        }

        // Siyahını adi for dövrü ilə "indeks: ad" formatında çap et
        System.out.println("\nYekun növbə:");
        for (int i = 0; i < novbe.size(); i++) {
            System.out.println(i + ": " + novbe.get(i));
        }
    }
}

