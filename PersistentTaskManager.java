import java.io.*;
import java.util.*;

public class PersistentTaskManager {

    static final String FILE_NAME = "tasks.txt";

    static ArrayList<String> tasks = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void loadTasks(){

        try {

            File file = new File(FILE_NAME);

            if(!file.exists())
              return;

            BufferedReader br= new BufferedReader(new FileReader(file));

            String line;

            while((line = br.readLine())!= null){
                tasks.add(line);
            }

            br.close();
            
        } catch (Exception e) {
            System.out.println("Error loading file.");
        }
    }

    static void saveTasks(){

        try {
            
            BufferedWriter bw= new BufferedWriter(new FileWriter(FILE_NAME));

            for(String task: tasks){
                bw.write(task);
                bw.newLine();
            }
            bw.close();

        } catch (Exception e) {
            System.out.println("Error saving file.");
        }
    }

    public static void main(String[] args) {
        
        loadTasks();

        while (true) { 
             
            System.out.println("\n1.Add");
            System.out.println("2.View");
            System.out.println("3.Delete");
            System.out.println("4.Exit");

            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
               
                case 1:
                    System.out.print("Task: ");
                    tasks.add(sc.nextLine()); 
                    saveTasks();                  
                    break;

                case 2:
                    for(String task: tasks)
                      System.out.println(task);
                    break;

                case 3:
                    System.out.print("Index: ");
                    int index = sc.nextInt();
                    
                    if(index>0 && index<= tasks.size()){
                        tasks.remove(index-1);
                        saveTasks();
                    }
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
    
}
