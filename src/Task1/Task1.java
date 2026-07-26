package Task1;

// Tapşırıq 1 Orta əməliyyat məbləği

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        int umumiXerc = 1240;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Əməliyyat sayını daxil edin: ");

        try {
            int emeliyyatSayi = Integer.parseInt(scanner.nextLine());

            if (emeliyyatSayi == 0) {
                throw new ArithmeticException("sıfıra bölmə");
            }

            double ortaMebleg = (double) umumiXerc / emeliyyatSayi;
            System.out.println("Orta əməliyyat məbləği: " + ortaMebleg);

        } catch (ArithmeticException e) {
            System.out.println("Xəta: Sıfıra bölmək olmaz.");
        } catch (Exception e) {
            System.out.println("Xəta baş verdi: " + e.getMessage());
        } finally {
            System.out.println("Hesabat tamamlandı");
        }

        scanner.close();
    }
}
