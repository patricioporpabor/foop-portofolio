public class CoopItem{
    private String name;
    private double itemPrice;
    public CoopItem(String name, double itemPrice){
        this.name = name;
        this.itemPrice = itemPrice;
    }
    
    public String getName(){
        return name;
    }
    
    public double getPrice(){
        return itemPrice;
    }
    
    public void setPrice(double itemPrice){
        if (itemPrice > 0){
            this.itemPrice = itemPrice;
        }
    }
    
    public void showInfo(){
        System.out.printf("Item: %s%n", name);
        System.out.printf("Price: P%.2f%n", itemPrice);
    }
}