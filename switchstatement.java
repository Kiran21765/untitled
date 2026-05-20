import java.util.Scanner;
public class switchstatement {
    public static void main(String[] args){
        char c='R';
        switch(c)
        {
            case 'R':
                System.out.println("Stop");
                break;
            case 'Y':
                System.out.println("Be ready");
                break;
            case 'g':
                System.out.println("Go");
                break;
            default:
                System.out.println("enter valied color");
                break;
        }
    }
}
