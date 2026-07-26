package Taskk3;

// Tapşırıq 3: Köçürmə validasiyası (throw & Custom Exception - unchecked)

public class Taskk3 {

    static void kocurmeEt(double meblegh) {
        if (meblegh <= 0) {
            throw new IllegalArgumentException("Məbləğ sıfır və ya mənfi ola bilməz: " + meblegh);
        }
        System.out.println("Köçürüldü: " + meblegh);
    }

    public static void main(String[] args) {
        // 1-ci çağırış: müsbət məbləğ
        try {
            kocurmeEt(500.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Xəta: " + e.getMessage());
        }

        // 2-ci çağırış: mənfi məbləğ
        try {
            kocurmeEt(-200.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Xəta: " + e.getMessage());
        }

        System.out.println("Proqram davam edir və dayanmır.");
    }
}
