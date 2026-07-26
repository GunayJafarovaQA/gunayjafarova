package Task6;

import java.util.ArrayList;

// Tapşırıq 6: Günün əməliyyatları (

public class Task6 {
    public static void main(String[] args) {
        ArrayList<Integer> emeliyyatlar = new ArrayList<>();
        emeliyyatlar.add(150);
        emeliyyatlar.add(320);
        emeliyyatlar.add(75);
        emeliyyatlar.add(500);
        emeliyyatlar.add(90);

        int cemi = 0;
        for (int meblegh : emeliyyatlar) { // for-each dövrü
            cemi += meblegh;
        }
        System.out.println("Ümumi cəm: " + cemi);

        emeliyyatlar.clear();
        boolean bosdur = emeliyyatlar.isEmpty();
        System.out.println("Siyahı boşaldıldı, boşdur? " + bosdur); }
}

