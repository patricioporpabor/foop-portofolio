public class Uniform extends CoopItem{
    private String size;
    public Uniform(String productName, double itemPrice, String size){
        super(productName,itemPrice);
        setSize(size);
    }
    
    public String getSize(){
        return size;
    }
    
    public void setSize(String size){
        if (size.equals("S") || size.equals("M") || size.equals("L") || size.equals("XL")){
            this.size = size;
        }
        else {
            System.out.println("Invalid size: " + size + ". Only S, M, L, or XL is allowed.");
        }
    }
    
    @Override
    public void showInfo(){
        super.showInfo();
        System.out.println("Size: " + size);
    }
}