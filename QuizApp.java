import java.util.*;

class Question{
    String question;

    Question(String question){
        this.question = question;
    }

    void display(){
        System.out.println("Question :"+ question);
    }

    boolean checkAnswer(String answer){
        return false;
    }
}

class MCQ extends Question{
    String [] options;
    String ans;

    MCQ(String question,String [] options, String ans){
        super(question);
        this.options = options;
        this.ans = ans;
    }

    void display() {
        super.display();
        for (String option : options) {
            System.out.println(option);
        }
    }

    boolean checkAnswer(String answer){
        return answer.equalsIgnoreCase(ans);
    }
}

public class QuizApp{
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);
        int score = 0;
        Question [] question = {
            new MCQ("Which Language is a platform Independent? ", new String[]{"C","JAVA","C++"}, "JAVA"),
            new MCQ("Which Organization Invented JAVA ?",new String[]{"SUN Microsystem","Google","Microsoft"}, "SUN Microsystem")
        };

        for(Question q : question){
            q.display();
            System.out.print("Enter your answer: ");
            String userAnswer = sc.nextLine();
            if (q.checkAnswer(userAnswer)){
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
            }
        }
        System.out.println("Your score is: " + score);

        

    }
}
