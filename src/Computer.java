import java.math.BigDecimal;

public class Computer {
    private String model;
    private Double diagonalOfMonitor;
    private BigDecimal price;
    private boolean isNotebook;
    private boolean isCompanyComputer;

    //konstruktor

    public Computer(String model, Double diagonalOfMonitor, BigDecimal price, boolean isNotebook, boolean isCompanyComputer) {
        this.model = model;
        this.diagonalOfMonitor = diagonalOfMonitor;
        this.price = price;
        this.isNotebook = isNotebook;
        this.isCompanyComputer = isCompanyComputer;
    }

    public Computer(String model, Double diagonalOfMonitor, BigDecimal price) {
        this(model,diagonalOfMonitor,price,true,true);
    }

    //pristupy

    public void setModel(String model) {
        this.model = model;
    }

    public void setDiagonalOfMonitor(Double diagonalOfMonitor) {
        this.diagonalOfMonitor = diagonalOfMonitor;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setNotebook(boolean notebook) {
        isNotebook = notebook;
    }

    public void setCompanyComputer(boolean companyComputer) {
        isCompanyComputer = companyComputer;
    }

    public String getModel() {
        return model;
    }

    public Double getDiagonalOfMonitor() {
        return diagonalOfMonitor;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public boolean isNotebook() {
        return isNotebook;
    }

    public boolean isCompanyComputer() {
        return isCompanyComputer;
    }

    @Override
    public String toString() {
        return  '\n' +
                "Model.......: " + model + '\n' +
                "Uhlopricka..: " + diagonalOfMonitor +'\n'+
                "Cena........: " + price + '\n' +
                "Notebook....: " + isNotebook + '\n'+
                "Firemni.....: " + isCompanyComputer + '\n';
    }
}
