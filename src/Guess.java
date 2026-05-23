
//Number Guessing Game

//Basic

/*    import java.util.*;
public class guess {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Random o = new Random();
        int num1 = o.nextInt(50)+1;
        int count = 0;
        System.out.println("Guess a number between 1 and 50");
        int num2=0;
        while(num1!=num2) {
            System.out.println("Enter your guess:");
            num2 = sc.nextInt();
            if (num1 < num2) {
                System.out.println("Too High!");
            } else if (num1 > num2) {
                System.out.println("Too Low!");
            } else {
                System.out.println("Correct! You guessed in " + count + " attempts!");
            }
            count++;
        }
    }
}   */



//Advanced

/*   import java.util.*;
public class guess {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Random o = new Random();
        int num1 = o.nextInt(50)+1;
        int count = 0;
        System.out.println("Enter the difficulty level(1.Easy,2.Medium,3.Hard):");
        int input=0;
        input=sc.nextInt();
        int num2=0;
        if(input==1) {
            System.out.println("Easy Level");
            System.out.println("Guess a number between 1 and 50");
            while (num1 != num2) {
                System.out.println("Enter your guess:");
                num2 = sc.nextInt();
                if (num1 < num2) {
                    System.out.println("Too High!");
                } else if (num1 > num2) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("Correct! You guessed in " + count + " attempts!");
                }
                count++;
            }
        }
             else if(input==2) {
            System.out.println("Medium Level");
            System.out.println("Guess a number between 1 and 100");
            while (num1 != num2) {
                System.out.println("Enter your guess:");
                num2 = sc.nextInt();
                if (num1 < num2) {
                    System.out.println("Too High!");
                } else if (num1 > num2) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("Correct! You guessed in " + count + " attempts!");
                }
                count++;
            }
        }
             else{
            System.out.println("Hard Level");
                    System.out.println("Guess a number between 1 and 200");
                    while(num1!=num2) {
                        System.out.println("Enter your guess:");
                        num2 = sc.nextInt();
                        if (num1 < num2) {
                            System.out.println("Too High!");
                        } else if (num1 > num2) {
                            System.out.println("Too Low!");
                        } else {
                            System.out.println("Correct! You guessed in " + count + " attempts!");
                        }
                        count++;
                    }
                }
            }
        }   */



//More Optimal and Structured

/*   import java.util.*;
public class Guess {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int num2=0;

        System.out.println("Enter the difficulty level(1.Easy,2.Medium,3.Hard):");
        int input = 0;
        input = sc.nextInt();
        int range =0;
        //if(input>1 && input <3) {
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
        //}

        Random o = new Random();
        //int num1 = o.nextInt(range) + 1;
        //int count = 0;
        char choice=0;
        do {
            int count = 0;
            int num1 = o.nextInt(range) + 1;
            while (num1 != num2 && count<5) {

                System.out.println("Enter your guess:");
                num2 = sc.nextInt();
                count++;

                if (num2 < 1 || num2 > range) {
                    System.out.println("The number is out of range!");
                } else if (num1 < num2) {
                    System.out.println("Too High!");
                } else if (num1 > num2) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("Correct! You guessed in " + count + " attempts!");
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

}   */


//More optimized

import java.util.*;
public class Guess {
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

