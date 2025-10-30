import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Employee {
    private String name;
    private LocalDate birthdate;
    private List computers = new ArrayList<>();

    //konstruktor

    public Employee(String name, LocalDate birthdate) {
        this.name = name;
        this.birthdate = birthdate;
    }

    //metody
    public void addComputer(Computer computer){
        computers.add(computer);
    }

    public void removeComputer(Computer computer){
        computers.remove(computer);
    }

    public List<Computer> getComputers(){
        return new ArrayList<>(computers);
        // vratime kopiu seznamu (klucove slovo new vytvori novy objekt)
    }

    //vstupy,vystupy

    public void setName(String name) {
        this.name = name;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    @Override
    public String toString() {
        return  "Zamestnanec" + '\n' +
                "===========" + '\n' +
                "Jmeno...........: " + name + '\n' +
                "Datum narozeni..: " + birthdate + "\n"
                + computers ;
    }
}
