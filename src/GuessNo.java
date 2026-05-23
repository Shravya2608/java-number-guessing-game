import java.util.*;
public class GuessNo {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        Random o = new Random();
        char choice=0;
        do {
            choice=0;
            System.out.println("Enter the difficulty level(1.Easy,2.Medium,3.Hard):");
            int input = 0;
            input = sc.nextInt();
            int range =0;
            if(input<1 || input>3){
                System.out.println("Input out of range!");
                choice='y';
                continue;
            }
            if (input == 1) {
                range = 50;
                System.out.println("Easy Level");
                System.out.println("Enter numbers between 1 to 50 :");
            } else if (input == 2) {
                range = 100;
                System.out.println("Medium Level");
                System.out.println("Enter numbers between 1 to 100 :");
            } else {
                range = 200;
                System.out.println("Difficult Level");
                System.out.println("Enter numbers between 1 to 200 :");
            }
            int count = 0;
            int num2=0;
            int num1 = o.nextInt(range) + 1;
            while (num1 != num2 && count<5) {

                System.out.println("Enter your guess:");
                num2 = sc.nextInt();
                count++;

                if(num2<1 || num2>range){
                    System.out.println("The number is out of range!");
                }else if(num1==num2){
                    System.out.println("Correct! You guessed in "+count+" attempts!");
                }else{
                    if(Math.abs(num1-num2)<5){
                        System.out.println("Very Close!");
                    }
                    if(num2>num1){
                        System.out.println("Too High!");
                    }else {
                        System.out.println("Too Low!");
                    }
                }

            }
            if(count==5 && num1 != num2){
                System.out.println("Game Over! The number was : "+num1);
            }
            System.out.println("Do you want to play again? (Y/N)");
            choice = sc.next().charAt(0);
        }while(choice=='Y'  || choice=='y');
        sc.close();
    }

}


