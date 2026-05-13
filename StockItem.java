public class StockItem {
    //We dont want other classes changing the variables so we make them private:
    private String stockCode;
    private int quantity;
    private double price;

    StockItem(String stockcode, int quantity,double price){
        this.stockCode=stockcode;
        this.quantity=quantity;
        this.price=price;
    // We only need a setter for price as stock code is fixed and quantity gets changed by adding and selling stock
    }
    //Here are the Getters
    public String getStockCode(){
        return this.stockCode;
    }
    public int getQuantity(){
        return this.quantity;
    }
    public double getPrice(){
        return this.price;
    }
    public String getStockName(){
        return  "Unknown Stock Name";
    }
    public String getStockDescription(){
        return  "Unknown Stock Description";
    }
    public double getVAT(){
        return 17.5;
    }
    public double getPriceWithVAT(){
        return price * (1 + getVAT()/100 );
    }

    //Here are the setters 
    public void setPrice(double price){
        this.price=price;
    }

    //ADD STOCK METHOD
    public void addStock(int adding){//adding is how much stock we are adding to the quantity.
        if(adding<1){
            System.out.println("Increseased item must be greater than or equal to one");
        }
        else if(adding>100){
            System.out.println("Error you can't add that much stock ");
        }
        else{
            quantity= quantity+adding;
        }

    }
    //SELL STOCK METHOD
    public boolean sellStock(int adding){
        if (adding< 1){
            System.out.println("Error you can't sell less than 1");
            return false;// return false or true allows us to know if the sale is succesful.
        }
        else if(adding<=quantity){
            quantity=quantity-adding;
            return true;
        }
        else{
            System.out.println("Error there is not enough stock");
            return false;
        }
    }
    //toString Method
    public String toString(){
        
        return "Stock type: "+ getStockName() + "\nDescription: " + getStockDescription() + "\nDescription Stock code: " + getStockCode()+ 
        "\nPrice without VAT: " + getPrice() + "\nPrice with VAT: " + getPriceWithVAT() + "\nTotal unit in stock: " + getQuantity();
        }
}
