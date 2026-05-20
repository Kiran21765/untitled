class student{
    String name="Kiran Kumar";
    String branch="ISE";
    String roll_no="1SP22IS031";
    int age= 20;
    String mob_no="6303137663";
}
class company{
    String Emp_name="naveen Kumar";
    String roll_name="manager";
    int salary=50000;
}

public class class2 {
    public static void main(String[] args){
        student obj=new student();
        company obj1=new company();
        System.out.println(obj.name+" "+obj.branch+" "+obj.roll_no+" "+obj.age +"years old"+" "+obj.mob_no);
        System.out.println(obj1.Emp_name+" "+ obj1.roll_name+" "+obj1.salary);
        System.out.println();
    }
}
