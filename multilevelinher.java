class univercity{
    String sname;
    univercity(String name){
        this.sname=name;
    }
    public void unidata(){
        System.out.println(sname);
    }
}
class college1 extends univercity
{
   String name;
   String address;
   college1 (String sname,String address, String name){
       super(sname);
       this.name=name;
       this.address=address;
   }
   public void coll1data(){
       System.out.println(sname+" , "+name+", in "+address);
   }
}
class college2 extends univercity
{
    String name;
    int no_of_departments;
    college2 (String sname,int no_of_departments, String name){
        super(sname);
        this.name=name;
        this.no_of_departments=no_of_departments;
    }
    public void coll2data(){
        System.out.println(sname+" , "+name+" , there are  "+ no_of_departments + "departments");
    }
}
class college3 extends univercity {
    String name;
    int fees;

    college3(String sname, int fees, String name) {
        super(sname);
        this.name = name;
        this.fees = fees;
    }

    public void col3data() {
        System.out.println(sname + " , " + name + ", 1 student fee is  " + fees);
    }
}

public class multilevelinher {
    public static void main (String [] args){
        college1 obj=new college1("john sena","hebbal","SEA college");
        obj.coll1data();
        college2 obj2=new college2("roman rings",7,"bangalore university");
        obj2.coll2data();
        college3 obj3=new college3("black lesner",300000,"East point college");
        obj3.col3data();
    }
}
