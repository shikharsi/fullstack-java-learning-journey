import java.util.Scanner;

public class QuestionService {

    Question[] questions=new Question[5];
    String[] selection=new String[5];
    int score=0;
    public QuestionService(){
        questions[0] = new Question(1, "size of int", new String[]{"2", "6", "4", "8"}, "4");
        questions[1] = new Question(2, "size of double", new String[]{"2", "6", "4", "8"}, "8");
        questions[2] = new Question(3, "size of char", new String[]{"2", "6", "4", "8"}, "2");
        questions[3] = new Question(4, "size of long", new String[]{"2", "6", "4", "8"}, "8");
        questions[4] = new Question(5, "size of boolean", new String[]{"1", "2", "4", "8"}, "1");
    }

    public void playQuiz(){
        int i=0;
        for(Question q:questions){
            System.out.println("Question no. : "+q.getId());
            System.out.println(q.getQuestion());
            String[] op=q.getOptions();
            for(String s:op){
                System.out.println(s);
            }
            Scanner sc =new Scanner(System.in);
            selection[i++]=sc.nextLine();
        }

        System.out.print("User selected : ");
        for(String s:selection){
            System.out.print(s+" ");
        }
    }

    public void printScore(){
        int score=0;
        for(int i=0;i<questions.length;i++){
            Question ques=questions[i];
            String ans=ques.getAnswer();
            String userAns=selection[i];
            if(ans.equals(userAns)){
                score++;
            }
        }
        System.out.println("Your Score is : "+ score);
    }
}