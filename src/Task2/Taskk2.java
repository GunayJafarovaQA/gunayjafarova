package Task2;

// Tapşırıq 2: Kart sahibinin adı

public class Taskk2 {

    static String kartSahibi;

    static void adSimvolSayiniCapEt() {
        try {
            if (kartSahibi == null) {
                throw new NullPointerException("Kart məlumatı tapılmadı");
            }
            System.out.println("Kart sahibinin adında " + kartSahibi.length() + " simvol var.");
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Sessiya bağlandı");
        }
    }

    public static void main(String[] args) {
        System.out.println("--- 1-ci hal: kartSahibi = null ---");
        kartSahibi = null;
        adSimvolSayiniCapEt();

        System.out.println("\n--- 2-ci hal: kartSahibi = real ad ---");
        kartSahibi = "Gunay Jafarova";
        adSimvolSayiniCapEt();
    }
}

