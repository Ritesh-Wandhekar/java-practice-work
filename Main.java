import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

 class Exercise{
    private String title;
    private String topic;
    private int level;
    private boolean completed;

    public Exercise(String Tital, String Topic, int Level, boolean Completed){
        this.title = Tital;
        this.topic = Topic;
        this.level = Level;
        this.completed = Completed;
    }



    public String getTitle(){
        return title;
    }
    public String getTopic(){
        return topic;
    }
    public int getLevel(){
        return level;
    }
    

    public Boolean isCompleted(){
        return completed;
    }

    public void markCompleted(){
        this.completed = true;
    }


}
public class Main{

    private static void addExercise(List<Exercise> list, Scanner sc){
        System.out.println("Enter Tital");
        String title = sc.nextLine();
        System.out.println();
        System.out.println("Enter Topic");
        String topic = sc.nextLine();
        System.out.println();
        try {
    System.out.println("Enter level");
int level = Integer.parseInt(sc.nextLine());

list.add(new Exercise(title, topic, level, false));
        System.out.println("Added");
} catch (NumberFormatException e) {
    System.out.println("Level must be a number");
}
       

    }


    private static void markByTitle(List<Exercise> list, Scanner sc) {
       System.out.print("Which title did you finish?");
       String title = sc.nextLine();

        boolean found = false;
    for(int i = 0; i < list.size(); i++){
        if(title.equalsIgnoreCase(list.get(i).getTitle())){
            list.get(i).markCompleted();
            found = true;
        }
        
    }

    if (!found) {
    System.out.println("Not found");
}
    }

    
    static void printUnfinished(List<Exercise> list, String topic) {
        boolean finished = true;
        for(int i = 0; i < list.size(); i++){
        
        if (topic.equalsIgnoreCase(list.get(i).getTopic()) && !list.get(i).isCompleted())  {
            System.out.println(list.get(i).getTitle());
            finished = false;
        }
        
        
    }
    if(finished == true){
            System.out.println("All Done");

            
        } 
    
}
    public static void main(String[] args){
    List<Exercise> list = new ArrayList<>();
    list.add(new Exercise("Loops practice", "Loops", 0, true));
    list.add(new Exercise("DSA rivision", "DSA", 1, true));
    list.add(new Exercise("JAVA", "JAVA basics", 0, false));
    list.add(new Exercise("HTML", "tags", 2, true));
    list.add(new Exercise("css practice", "CSS", 3, false));
    Scanner sc = new Scanner(System.in);
    
   boolean running = true;

while (running) {
    System.out.println("1. Show unfinished");
    System.out.println("2. Mark completed");
    System.out.println("3. Add exercise");
    System.out.println("4. Exit");
    String choice = sc.nextLine();

    switch (choice) {
        case "1":
            
            System.out.print("Enter topic: ");
            String topic = sc.nextLine(); 
            printUnfinished(list, topic);
            
            break;
        
        case "2":
            markByTitle(list, sc);
            break;

        case "3":
            addExercise(list, sc);
            break;
        case "4":
            running = false;
            break;
        default:
            System.out.println("Invalid choice");
    }
}
    }
    
}
