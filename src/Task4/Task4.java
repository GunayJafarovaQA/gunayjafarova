package Task4;


class LimitKecildiException extends Exception {
    public LimitKecildiException(String mesaj) {
        super(mesaj);
    }
}

public class Task4 {

    static final double GUNDELIK_LIMIT = 2000.0;

    static void nagdCixar(double meblegh) throws LimitKecildiException {
        if (meblegh > GUNDELIK_LIMIT) {
            throw new LimitKecildiException(
                    "Gündəlik limit aşıldı! Limit: " + GUNDELIK_LIMIT + " AZN, tələb olunan: " + meblegh + " AZN"
            );
        }
        System.out.println(meblegh + " AZN uğurla çıxarıldı.");
    }

    public static void main(String[] args) {
        // Limitə uyğun məbləğ
        try {
            nagdCixar(1500.0);
        } catch (LimitKecildiException e) {
            System.out.println("Xəta: " + e.getMessage());
        }

        // Limiti aşan məbləğ
        try {
            nagdCixar(2500.0);
        } catch (LimitKecildiException e) {
            System.out.println("Xəta: " + e.getMessage());
        }

        System.out.println("Proqram normal davam edir.");
    }
}

