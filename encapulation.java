class abc2{
    private String name="jaga";
    private int health=50;
    private int level=45;
    public String getname(){
        return name;
    }
    public int gethealth()
    {
        return health;
    }
    public int getlevel()
    {
        return level;
    }
    public void setname(String name){
        this.name=name;
    }
    public void sethealth(int health) {
        this.health=health;
    }
    public void setlevel(int level) {
        this.level=level;
    }
}

public class encapulation {
    public static void main(String[] args){
        abc2 obj=new abc2();
        System.out.println("old name "+obj.getname());
        System.out.println("old health "+obj.gethealth());
        System.out.println("old level "+obj.getlevel());
        obj.setname("jagadeesh");
        obj.sethealth(70);
        obj.setlevel(55);
        System.out.println("new name "+obj.getname());
        System.out.println("new health "+obj.gethealth());
        System.out.println("new level "+obj.getlevel());

    }

}