class A1 {
    public void demo1() {
        System.out.println("grand parent");
    }

}
    class B1 extends A1
    {
        public void demo2()
        {
            System.out.println("child and parent");
        }
    }
    class C1 extends B1
    {
        public void demo3()
        {
            System.out.println("child");
        }
    }

public class inheritance2 {
    public static void main(String[] args){
        C1 obj=new C1();
            obj.demo1();
            obj.demo2();
            obj.demo3();

    }
}
