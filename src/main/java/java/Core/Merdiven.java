package java.Core;

public class Merdiven {

    public static void printStairs(int steps) {
        for (int i = 1; i <= steps; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }





    public static void main(String[] args) {
        int basamakSayisi = 5;
        printStairs(basamakSayisi);
       // stairs(basamakSayisi);
    }


}
