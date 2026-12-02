package kitchen.model;
public class DineInCounter extends Counter{
    public DineInCounter(String[] items,DaySales sales){
        super("Dine-In",items,sales);

    }
    @Override
    public int extraCharge(){
        return 20;
    }
}
