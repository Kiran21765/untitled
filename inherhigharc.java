class pare
{
    public void java(){
        System.out.println("parent class");
    }
}
class son extends  pare
{
    public void learn(){
        System.out.println("child1 class");
    }
}
class gson extends  son{

    public void react(){
        System.out.println("child2 class");
    }
}
public class inherhigharc {
    public static void main ( String[] args){
        son obj1 =new son();
        obj1.java();
        obj1.learn();
        gson obj2 =new gson();
        obj1.java();
        obj1.learn();
        obj2.react();


    }
}
//
//class bank1
//{
//    String ifse;
//    bank1(String ifse)
//    {
//        this.ifse=ifse;
//    }
//    public void bdetail()
//    {
//        System.out.println(ifse);
//    }
//}
//class person1
//{
//    String name;
//    String address;
//    person1( String ifsc,String name,String address){
//        this.name=name;
//        this.address=address;
//    }
//    public void p1data(){
//        System.out.println( name+" "+address);
//    }
//}
//class person2 {
//    String name;
//    int regno;
//
//    person2( String ifsc,  String name, int regno) {
//        this.name = name;
//        this.regno = regno;
//    }
//
//    public void p2data() {
//        System.out.println(name+" "+regno);
//    }
//}
//
//    public class inherhigharc {
//        public static void main(String[] args) {
//            person1 p1=new person1("fer32424fdf","kiran","rammurthynagar @3");
//            p1.p1data();
//            person2 p2=new person2("trd5445r54","jaga",1234555);
//            p2.p2data();
//
//        }
//}
// univeri=sity==name
// college1===nameof col,address
// college2===name,no of departments
//college 3===name,fees


/*for multi level
animal==color
animal2== name and age
animal3== breed
 */

