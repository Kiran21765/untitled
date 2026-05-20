class parentcon{
    String name;
    String model;
    int ram;
    String network;
    String rom;
    public void parentdata(String name,String model,int ram,String network,String rom){
        System.out.println("parent mobil configuration>>" + name +" "+model+" "+ram+" "+network+" "+rom);
    }
}
class studentcon extends parentcon{
    String name;
    String model;
    int ram;
    String network;
    String rom;
    public void studentdata(String name,String model,int ram,String network,String rom){
        System.out.println("student mobil configuration>>\n" + name +" \n"+model+"\n "+ram+"\n "+network+" "+rom);
    }
}
public class overloading3 {
    public static void main (String[] args){
        studentcon obj = new studentcon();
        obj.studentdata("realme","narzo 80 pro",512,"5g","12");
    }
}
