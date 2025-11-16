import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import java.util.Scanner;

//Agam ben abu 326481322

public class Ex1Test
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter an even number  (n > 4): ");
        int n = sc.nextInt();

        long startTime = System.nanoTime();

        //ex1
        // calling for a function to find two prime numbers p1,p2 such that   p1+p2 = n , and return them as output.
        int[] result =  findPrimePair(n);
        if(result != null && result.length > 0){
            System.out.println("1. " + n + " = " + result[0] + " + " + result[1]);
        }
        else {
            System.out.println("NO RESULTS FOUND");
        }



        //ex2
        // calling for a function to find two prime numbers p1,p2 such that   p1-p2 = n , and return them as output.
        int[] resultDifference = findPrimePairDifference(n);
        if (resultDifference != null) {
            System.out.println("2." + n + " = " + resultDifference[0] + " - " + resultDifference[1]);
        } else {
            System.out.println("there isnt result for p1 - p2 = " + n);
        }

        //ex3
        //calling for a function to compute and return how many prime numbers exist in the range [2,n).
        int primeCount = countPrimesUpToN(n);
        System.out.println("there are " + primeCount + " prime numbers in the range of [2, " +n +")");

        //ex4
        //calling for a function to compute and return the prime decomposition of n, in the form n = q1 * q2 * q3 *... * qk.
        String decomposition = primeDecomposition(n);
        System.out.println(decomposition);


        //ex5
        //Compute and print the program runtime (in seconds).
        long endTime = System.nanoTime();
        double durationInSeconds = (endTime - startTime) / 1_000_000_000.0;
        System.out.println("5.זמן הריצה: " + durationInSeconds + " שניות");

        //ex6
        //Print student ID.
        System.out.println( "6.my ID: 326481322" );
    }

    //A function to find two prime numbers p1,p2 such that p1+p2 = n , and return them as output.
    public static int[] findPrimePair(int n)
    {
        if (n <= 4 || n % 2 != 0) {
           throw new IllegalArgumentException("n חייב להיות זוגי וגדול מ-4");
        }

        int [] p = new int[2];
        for (int p1 = 2; p1 < n; p1++) {
            if (isPrime(p1)) {
                int p2 = n - p1;
                if (isPrime(p2)) {
                    p[0] = p1;
                    p[1] = p2;
                    return p;
                }
            }
        }
        return null;
    }

    @Test
    public void TestFindPrimePair(){
        int[] exResult = {3,5};
        int n = 8;
        Assertions.assertArrayEquals(exResult , findPrimePair(n));
    }

    //A function to find two prime numbers p1,p2 such that p1-p2 = n , and return them as output.
    public static int[] findPrimePairDifference(int n) {
        for (int p3 = n + 2; p3 <= 100000000; p3++) {  // מגבלה גבוהה כדי לחפש מספיק רחוק
            if (isPrime(p3)) {
                int p4 = p3 - n;
                if (p4 > 1 && isPrime(p4)) {
                    return new int[]{p3, p4};
                }
            }
        }
        return null;
    }

    @Test
    public void TestFindPrimePairDifference(){
        int[] exResult = {11,3};
        int n = 8;
        Assertions.assertArrayEquals(exResult , findPrimePairDifference(n));
    }

    // a function to compute and return how many prime numbers exist in the range [2,n).
    public static int countPrimesUpToN(int n) {
        int count = 0;
        for (int i = 2; i <= n; i++) {
            if (isPrime(i)) {
                count++;
            }
        }
        return count;
    }
    @Test
    public void TestCountPrimesUpToN() {
        int exResult = 4;
        int n = 8;
        Assertions.assertEquals(exResult, countPrimesUpToN(n));
    }

    public static String primeDecomposition(int n){
        StringBuilder str = new StringBuilder();
        int num =n;
        for (int i = 2; i <= num; i++){
            while ( num%i==0 ){
                num = num/i;
                str.append(i).append("*");
            }
        }
        String s = str.toString();
        s = s.substring(0, str.length()-1);
        return ( n + "="+s);
    }

    @Test
    public void testPrimeDecomposition() {
        Assertions.assertEquals("60=2*2*3*5", primeDecomposition(60));
        Assertions.assertEquals("28=2*2*7", primeDecomposition(28));
        Assertions.assertEquals("12=2*2*3", primeDecomposition(12));
    }


    // a function to find two prime numbers.
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        if(num == 2) return true;
        if(num % 2 == 0 )return false;
        if(num == 3 )return true;
        for (int i = 3; i <= Math.sqrt(num); i+=2) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
    @Test
    public void TestIsPrime(){
        int n = 11 ;
        Assertions.assertTrue(isPrime(n));
    }


}


