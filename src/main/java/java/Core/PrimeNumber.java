package java.Core;

public class PrimeNumber {


    // Method to check if a number is prime
    public static boolean isPrime(int num) {
        if (num <= 1) return false; // 0 and 1 are not prime

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false; // divisible by a number other than 1 and itself
            }
        }
        return true; // no divisors found, number is prime
    }

    public static void main(String[] args) {
        int number = 62;

        if (isPrime(number)) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }

        System.out.println(isPrimeNumber(number) + "        fffffffffffff");


        System.out.println(isp(number) + "   gtf     fffffffffffff");
    }


    public static boolean isPrimeNumber(int num) {

        if (num <= 1) {
            return false;
        } else {

            for (int i = 2; i < num; i++) {
                if (num % i == 0) {
                    return false;
                }
            }

        }
        return true;
    }



    public static boolean isp(int num) {

        ///235711
        boolean isprime= true;

        if (num==2){
            return isprime;
        }

        for (int i=2; i<num; num++){
            if(num % i==0){
                isprime=false;
                return isprime;
            }
        }

        return isprime;
    }
}
