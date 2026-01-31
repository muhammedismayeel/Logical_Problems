import java.util.Scanner;
class Logic_problem_1{
    public static void main(String[]arge){
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        int sum = 0 ; 
        while (num>0) {
            int digit = num%10;
            sum = num + digit;
            num = num / 10;
        }
        System.out.print(sum);
    }
}