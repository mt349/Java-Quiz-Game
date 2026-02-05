import java.util.Scanner;

class Main{
    public static void main(String[] args) {

        String[] questions = {"1.Who is the President of United States of America?",
                              "2.Which is my favourite coding language?",
                              "3.Whats is my favourite sitcom to watch?",
                              "4. WHat is my favourite song?" };

        String[][] options = {
                               {"1.Donald Trump","2.Imran Khan","3.Obama","4.Mahnoor"},
                               {"1.Python","2.Java","3.Php","4.C"},
                               {"1. 2 broke sisters","2. Friends" , "3.Maxton hall" , "4.The office"},
                               {"1.No one noticed", "2.Wild Flower", "3.Baby", "4. What makes u beautiful"}
                            };

        int[] answers = {1,2,2,1};
        int score = 0;
        int guess;

        Scanner scanner = new Scanner(System.in);

        System.out.println("************************");
        System.out.println("Welcome to the Quiz Game!");
        System.out.println("*************************");

        for(int i = 0; i < questions.length;i++) {
            System.out.println(questions[i]);

        for(String option : options[i]) {
            System.out.println(option);
        }

        System.out.println("Enter your guess : ");
    guess = scanner.nextInt();

    if(guess == answers[i]) {
        System.out.println("CORRECT!");
        score++;
    } else {
        System.out.println("INCORECT!The correct answer was : " + answers[i]);
    }

    }

    System.out.println("Your Final score is : " + score + "/" + questions.length);

    scanner.close();

    
    }
}
