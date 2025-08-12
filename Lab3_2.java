import java.util.Scanner;
class university{
    String uni_name;
    int uni_id;
    university(String name,int id){
        uni_name=name;
        uni_id=id;
    }
    void display(){
        System.out.println("University Name : "+uni_name);
        System.out.println("University ID : "+uni_id);
    }
    class Department{
        String dep_name;
        public Department(String dept_name){
            dep_name=dept_name;
            }
        void display(){
            System.out.println("Department Name : "+dep_name);
        }    
        }
}
public class unidetails {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the University name:");
        String name=sc.next();
        System.out.println("Enter the University ID:");
        int id=sc.nextInt();
        university uni=new university(name,id);
        System.out.println("Enter the Department name:");
        String dept_name=sc.next();
        university.Department dept=uni.new Department(dept_name);
        uni.display();
        dept.display();   
        }
}
