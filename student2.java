import java.util.HashMap;
import java.util.*;

class Attendance{
    int c;
    int a;
    float per;
    Attendance(){
        c = 0;
        a = 0;
        per = 0;
    }
    Attendance(int c, int a){
        this.c = c;
        this.a = a;
        if(this.c == 0){
            this.per = 0;
        }
        else{
            this.per = ((float)this.a / this.c) * 100;
        }
    }
    void update(int c, int a){
        this.c = this.c + c;
        this.a = this.a + a;
        if(this.c == 0){
            this.per = 0;
        }
        else{
            float res = ((float)this.a / this.c) * 100;
            this.per = res;
        }
    }
}

public class student2 {

    public static void main(String[] args) {

        HashMap<String, Attendance> hm = new HashMap<>();

        Scanner s = new Scanner(System.in);

        int n = 0;

        String name = "";

        while(n != 6){

            System.out.println();
            System.out.println("***********************************************");
            System.out.println("                Student Record                 ");
            System.out.println("***********************************************");
            System.out.println("1.Add student");
            System.out.println("2.Update Attendance");
            System.out.println("3.Search for student");
            System.out.println("4.Print data");
            System.out.println("5.Enter attendance for all students");
            System.out.println("6.Exit");

            System.out.println("Enter a value :");

            if(!s.hasNextInt()){
                System.out.println("Enter valid input");
                s.next();
                continue;
            }

            n = s.nextInt();

            switch(n){

                case 1:

                    System.out.println("Enter number of Students ");

                    int b = s.nextInt();

                    for(int i = 0; i < b; i++){

                        System.out.println("Enter student roll number :");

                        name = s.next();

                        if(hm.containsKey(name)){
                            System.out.println("Student already exists");
                        }
                        else{
                            hm.put(name, new Attendance());
                            System.out.println("Student added successfully");
                        }
                    }

                    break;

                case 2:

                    System.out.println("Enter roll number to update attendance");

                    name = s.next();

                    if(!hm.containsKey(name)){
                        System.out.println("Roll number does not exist");
                        break;
                    }

                    System.out.println("Enter number of classes conducted :");

                    int x = s.nextInt();

                    System.out.println("Enter number of classes Attended :");

                    int y = s.nextInt();

                    if(x < 0 || y < 0){
                        System.out.println("Values cannot be negative");
                        break;
                    }

                    if(y > x){
                        System.out.println("Enter correct value and try again");
                        break;
                    }

                    hm.get(name).update(x, y);

                    System.out.println("Total number of classes conducted : "
                            + hm.get(name).c);

                    System.out.println("Total number of classes Attended : "
                            + hm.get(name).a);

                    System.out.printf("Current percentage : %.2f\n",
                            hm.get(name).per);

                    if(hm.get(name).per < 75){
                        System.out.println("Attendance shortage");
                    }

                    break;

                case 3:

                    System.out.println("Enter student roll number: ");

                    name = s.next();

                    if(hm.containsKey(name)){

                        System.out.println("Total number of classes conducted : "
                                + hm.get(name).c);

                        System.out.println("Total number of classes Attended : "
                                + hm.get(name).a);

                        System.out.printf("Current percentage : %.2f\n",
                                hm.get(name).per);

                    }
                    else{
                        System.out.println("Roll number does not exist");
                    }

                    break;

                case 4:

                    if(hm.isEmpty()){
                        System.out.println("No student records found");
                        break;
                    }

                    System.out.printf("%-15s %-15s %-15s %-15s\n",
                            "RollNo",
                            "Conducted",
                            "Attended",
                            "Percentage");

                    for(Map.Entry<String, Attendance> i : hm.entrySet()){

                        System.out.printf("%-15s %-15d %-15d %-15.2f\n",

                                i.getKey(),

                                i.getValue().c,

                                i.getValue().a,

                                i.getValue().per);
                    }

                    break;

                case 5:

                    if(hm.isEmpty()){
                        System.out.println("No students available");
                        break;
                    }

                    System.out.println("Enter number of classes conducted :");

                    int z = s.nextInt();

                    if(z < 0){
                        System.out.println("Invalid value");
                        break;
                    }

                    for(Map.Entry<String, Attendance> i : hm.entrySet()){

                        System.out.println("Number classes attended by "
                                + i.getKey());

                        int l = s.nextInt();

                        if(l < 0 || l > z){
                            System.out.println("Enter correct value");
                            continue;
                        }

                        i.getValue().update(z, l);
                    }

                    System.out.println("Attendance updated successfully");

                    break;

                case 6:

                    System.out.println("Exiting program...");
                    break;

                default:

                    System.out.println("Enter correct value");
            }
        }

        s.close();
    }
}