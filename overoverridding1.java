
    class demo1{

    public void area(int side) {
        System.out.println("area of side " +side*side);
    }

    public void area(int length,int breadth) {
        System.out.println("area of a rectangle" + length*breadth);
    }
        public void area(double radius) {
            System.out.println("area of a rectangle" + (3.4*radius*radius));
        }
}
    public class overoverridding1 {
        public static void main(String[] args){
            demo1 obj = new demo1();
            obj.area(10);
            obj.area(4,2);
            obj.area(5);
        }
}

