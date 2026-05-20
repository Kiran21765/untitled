class asmd
{
    public void add(int a, int b)
    {
        System.out.println("addition of"  +(a+b));
    }
    public int sub(int a, int b)
    {
        return a - b;
    }
    public void mul(int a, int b) {
        System.out.println("multiplication of"  + (a * b));
    }
    public int div(int a, int b)
    {
        return a/b;
    }
}
public class method4 {
    public static void main (String[] args){
      asmd obj= new asmd();
      obj.add(3,7);
       int r= obj.sub(3,7);
        obj.mul(3,7);
       int k= obj.div(3,7);

      System.out.println("substration is" + (r));
        System.out.println("division is" + (k));

    }
}
