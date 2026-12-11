 public class CoopItem{
    private String name;
    private double price;
    private int stock;
    private double priceUpdate;
    
    public CoopItem(){}
    public CoopItem(String name, double price, int stock, double priceUpdate){
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.priceUpdate = priceUpdate;
    }
    
    public void showInfo(){
        System.out.printf("Item: %s%nPrice: P%.2f%nStock: %d%n", name, price, stock);
    }
    public void showUpdate(){
        System.out.printf("%nAfter price update:%n");
        if (priceUpdate > 0){
            System.out.printf("Item: %s%nPrice: P%.2f%nStock: %d", name, priceUpdate, stock);
        }
        else {
            System.out.printf("Item: %s%nPrice: P%.2f%nStock: %d", name, price, stock);
        }
    }
}