import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;

public class datetime1 {
    public static void main(String[] args) {
        //LocalDate d= LocalDate.now(); //current date
//        LocalDate d= LocalDate.of(2000,1,14);  // any date
        //LocalTime d=LocalTime.now(); // current time
        //LocalDateTime d=LocalDateTime.now(); // current date and time
//        LocalTime d=LocalTime.now(ZoneId.of("Poland"));  //gmt
//        System.out.println(d);
//        for (String i:ZoneId.getAvailableZoneIds()){
//            System.out.println(i);
        LocalDate d=LocalDate.now(ZoneId.of("America/Cuiaba"));  //gmt
        System.out.println(d);
        for (String i:ZoneId.getAvailableZoneIds()){
            System.out.println(i);
        }
    }
}
