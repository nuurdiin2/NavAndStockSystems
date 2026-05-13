import javax.swing.*;
import java.util.ArrayList;
public class Main {
    static StockItem stockItem;// making this static allows the action listeners to access item and update in whenever. As it would have to be final if it were inside the main method.
    static ArrayList<StockItem> stockList = new ArrayList<StockItem>();// creates a list 
    public static void main(String[] args) {
        //Java window
        JFrame frame = new JFrame("Car Parts & Accessories");
        frame.setSize(500,500);//sets width and heit of window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//closes the app when window is closed
        
        // Panel
        JPanel panel= new JPanel();
        frame.add(panel);//adds the panel to the frame

        //Label and text field for stock code, quantity and price.
        JLabel codeLabel= new JLabel("Stock code:");
        JTextField codeField= new JTextField(10);
        panel.add(codeLabel);//adds the text field to the panel
        panel.add(codeField);//adds the label to the panel

        JLabel QuantityLabel= new JLabel("Quantity");
        JTextField QuantityField= new JTextField(10);
        panel.add(QuantityLabel);
        panel.add(QuantityField);
        
        JLabel PriceLabel= new JLabel("Price");
        JTextField PriceField= new JTextField(10);
        panel.add(PriceLabel);        
        panel.add(PriceField);

        //Buttons
        JButton createItemButton= new JButton("Create Stock Item");
        JButton priceButton = new JButton("Change price");
        JButton displayButton= new JButton("Display item");
        JButton addStockButton = new JButton("Add stock");
        JButton sellStockButton = new JButton("Sell stock");
        JButton showallButton= new JButton("Showw all stock");

        panel.add(createItemButton);
        panel.add(priceButton);
        panel.add(displayButton);
        panel.add(addStockButton);
        panel.add(sellStockButton);
        panel.add(showallButton);

        //Text area (so we can show display output)
        JTextArea displayArea= new JTextArea(20,30);
        displayArea.setEditable(false);// makes it so that the users cannot type in this area
        panel.add(displayArea);

        // Action listers for the buttons

    createItemButton.addActionListener(e-> { //lambda expression makes it so that we dont have to create an action listner method
        String code= codeField.getText();// Gets the text from the text box
        int quantity= Integer.parseInt(QuantityField.getText());// gets the text and converts it to the int data type.
        double price= Double.parseDouble(PriceField.getText());// gets the text and converts it to the double data type.

        stockItem= new StockItem(code, quantity, price);// calls in the contructor in order to make a new stock item object from the input.
        stockList.add(stockItem);// adds to the list 
        displayArea.setText("Stock item creation succesful \n"+ stockItem.toString());// displays the stock item deatails 
    });

    // Add stock 
    addStockButton.addActionListener(e->{
        if(stockItem== null){//checks if users as created a stock item first
            displayArea.setText("Error: You need to make a stock item first");//displays "" text 
        }
        else{
            int quantity= Integer.parseInt(QuantityField.getText());//converts the input from the text box to an interger
            stockItem.addStock(quantity);//calls the add stock method from StockItem class
            displayArea.setText("Stock has beed added\n" + stockItem.toString());// displays the new details.
        }
    });

    //Sell stock
    sellStockButton.addActionListener(e->{
        if(stockItem== null){
            displayArea.setText("Error: You need to make a stock item first");
        }
        else{
            int quantity= Integer.parseInt(QuantityField.getText());
            boolean selling= stockItem.sellStock(quantity);//this runs the sell stock method which returns a boolean on wether the stock can be sold or not.
            if(selling == true){
                displayArea.setText("Order has been completed\n"+ stockItem.toString());
            }
            else{
                displayArea.setText("Error there is not enough stock for this order");
            }
        }
    });

    //Price
    priceButton.addActionListener(e->{
        if (stockItem==null){
            displayArea.setText("Error: You need to make a stock item first");
        }
        else{
            double price= Double.parseDouble(PriceField.getText());
            stockItem.setPrice(price);
            displayArea.setText("Price has been updated\n" + stockItem.toString() );
        }
    });

    //display
    displayButton.addActionListener(e->{
        if (stockItem==null){
            displayArea.setText("Error: You need to make a stock item first");
        }
        else{
            displayArea.setText(stockItem.toString());// displays item details
        }
    });
    showallButton.addActionListener(e->{
        if(stockList.isEmpty()){
            displayArea.setText("Error no Stock items have been created yet");
        }
        else{
            String stock="Here are all the Stock items:\n\n";
            for(StockItem all :stockList){// loops through each item in the list
                stock= stock+ all.toString()+"\n\n";
            }
            displayArea.setText(stock);
        }
    }
    );

        frame.setVisible(true);//window is now visible must always be last.
}
}