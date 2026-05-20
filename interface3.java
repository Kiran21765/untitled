interface c{
    void companyname(String name,String address);
}
interface c2 extends c{
    void empname(String name,int salary);
}
interface c3 extends c{
    void department(String department,String project);
}
class man1 implements c,c2,c3 {
    public void companyname(String name, String address) {
        System.out.println(name + " " + address);
    }

    public void empname(String name, int salary) {
        System.out.println(name + " " + salary);
    }

    public void department(String department, String project) {
        System.out.println(department + " " + project);
    }
}

  public class interface3 {
        public static void main(String[] args) {
            man1 n=new man1();
            n.companyname("tata strive","@hebbal");
            n.empname("kiran",50000);
            n.department("java fullstack","develope ai");
        }
}
