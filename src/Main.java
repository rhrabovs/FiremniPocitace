import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Computer computer1 = new Computer("Dell 5150",15.6, new BigDecimal("45000"));
        Computer computer2 = new Computer("MacBook Pro",14.0,new BigDecimal("55700"),true,true);
        String comp = null;
        String is = null;

        List<Computer> computerList = new ArrayList<>();

        computerList.add(computer1);
        computerList.add(computer2);

        //vypis na obrazovku
        System.out.println(computerList.get(0).getModel());
        System.out.println("V seznamu je "+computerList.size()+" pocitacu");

        if (computerList.size() == 2 ){
            comp = "pocitace";
            is = "jsou";
        } else if (computerList.size() == 3 ) {
            comp = "pocitace";
            is = "jsou";
        } else if (computerList.size() == 4) {
            comp = "pocitace";
            is = "jsou";
        } else if (computerList.size() == 1) {
            comp = "pocitac";
            is = "je";
        } else if (computerList.size() > 4) {
            comp = "pocitacu";
            is = "je";
        }

        System.out.println("V seznamu "+is+' '+computerList.size()+' '+comp+"\n");

        Employee katalin = new Employee("Katalin", LocalDate.of(1968,6,17));
        Employee roman = new Employee("Roman", LocalDate.of(1969,6,17));

        katalin.addComputer(computer1);
        roman.addComputer(computer2);

        System.out.println(katalin);
        System.out.println(roman);

    }
}