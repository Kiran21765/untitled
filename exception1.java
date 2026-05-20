public class exception1 {
    public static void main(String[] args){
//        int a=10;
//        int b=0;  // critical exception
//        try {
//              System.out.println(a / b);
//        }
//        catch (Exception e){
//            System.out.println(e);
//        }





//        int[] num={1,2,3,4};
//        try {
//
//            System.out.println(num[9]);
//        }
//        catch (ArithmeticException e){  // multiple catch blocks are used but only one will execute
//            System.out.println(e);
//        }
//        catch (Exception n){
//            System.out.println("modification not possible");
//        }



        int[] num={1,2,3,4};
        try {
            System.out.println(num[9]);
        }
        catch (Exception n){
            System.out.println("modification not possible");
        }
        finally {     // mutual friend of try and catch
            System.out.println("hii");
        }
    }
}
