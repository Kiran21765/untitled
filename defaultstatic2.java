 interface p
 {

        default void java(){
            System.out.println("java");
        }
        static void python(){
            System.out.println("kiran");
        }
        void demo(int i,int j);
        }

    public class defaultstatic2  {
        public static void main(String[] args){   /// //lambda expression
          p obj= (int i,int j)->System.out.println("kiran\n"+(i+j));
          obj.demo(5,8);
        }
    }

