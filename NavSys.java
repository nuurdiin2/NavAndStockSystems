public class NavSys extends StockItem{// NavSys is now a child class of StockItem.
   
    public NavSys(String stockcode, int quantity, double price){
        super(stockcode, quantity, price);// super keyword helps us call the StockItem constructor
    }
     @Override
     public String getStockName(){
        return "Navigation system";// changes the output of Unkown Stock name to this
     }
     @Override
     public String getStockDescription(){
        return "Geo Vision Sat Nav";// changes the outpur of stock description
     }
     @Override 
     public String toString(){
        return "Stock type: "+ getStockName() + "\nDescription: " + getStockDescription() 
        + "\nStock code: " + getStockCode()+  "\nPrice without VAT: " + getPrice() 
        + "\nPrice with VAT: " + getPriceWithVAT() + "\nTotal unit in stock: " + getQuantity();
        }// text was change from descriion stock code to just stock code
     }
    
