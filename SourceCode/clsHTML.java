/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

import java.awt.Desktop;
import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Admin
 */
public class clsHTML {

    double taxRate = 0.0825;
    DecimalFormat decimalFormat = new DecimalFormat("#,##0.00");

    public void generateReceipt(String firstName, String lastName, String phone, ArrayList<ItemsChosen> itemsChosen, ArrayList<Discount> discountList, double total, double tax, double grandTotal) {

        try {

            //this will get the user documents folder location
            String userHome = System.getProperty("user.home");
            Path receiptDir = Paths.get(userHome, "Documents", "Kevin's Comics");

            //this checks if the file exist
            if (!Files.exists(receiptDir)) {
                Files.createDirectories(receiptDir);
            }

            File folder = new File(System.getProperty("user.home") + "/Documents/Kevin's Comics");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            Pattern pattern = Pattern.compile("Invoice_(\\d+)_\\d{4}-\\d{2}-\\d{2}.html");

            int maxNumber = 0;
            for (File file : folder.listFiles()) {
                Matcher matcher = pattern.matcher(file.getName());
                if (matcher.matches()) {
                    int number = Integer.parseInt(matcher.group(1));
                    if (number > maxNumber) {
                        maxNumber = number;
                    }
                }

            }

            int nextInvoice = maxNumber + 1;
            String formattedNumber = String.format("%03d", nextInvoice);

            LocalDate today = LocalDate.now();

            String fileName = "Invoice_" + formattedNumber + "_" + today + ".html";

//            //this is the file and the file name
//            String fileName = "receipt_" + today + ".html";
//            Path filePath = receiptDir.resolve(fileName);
            Path filePath = receiptDir.resolve(fileName);

            //to generate the html content
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>");
            html.append("<html><head><title>Kevin's Comics</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; margin: 20px; }");
            html.append("h1, h2 { text-align: center; }");
            html.append("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
            html.append("th, td { border: 1px solid #000; padding: 8px; text-align: center; }");
            html.append("th { background-color: #f2f2f2; }");
            html.append("</style>");
            html.append("</head><body>");

            String title = "Kevin's Comics";
            html.append("<div style='text-align: center; margin-bottom: 10px;'>");
            html.append("<h1 style='margin: 0;'>").append(title).append("</h1>");
            html.append("</div>");

            //this will be the header info
            html.append("<div style='display: flex; justify-content: space-between;'>");
            html.append("<div>");
            html.append("<p><strong>FirstName:</strong> ").append(firstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(lastName).append("</p>");
            html.append("<p><strong>Phone:</strong> ").append(phone).append("</p>");
            html.append("<p><strong>Invoice:#</strong> ").append(formattedNumber).append("</p>");
            html.append("</div>");
            html.append("</div>");

            //items in the table
            html.append("<table>");
            html.append("<tr><th>Item</th><th>Price</th><th>Quantity</th><th>TotalPrice</th></tr>");

            for (ItemsChosen item : itemsChosen) {

                html.append("<tr>")
                        .append("<td>").append(item.name).append("</td>")
                        .append("<td>$").append(String.format("%.2f", item.price)).append("</td>")
                        .append("<td>").append(item.ammount).append("</td>")
                        .append("<td>$").append(String.format("%.2f", item.total)).append("</td>")
                        .append("</tr>");
            }
            html.append("</table>");

            double total2 = 0;
            for (int i = 0; i < itemsChosen.size(); i++) {
                total2 += itemsChosen.get(i).total;
            }

            html.append("<div style='text-align: right; margin-top: 20px;'>");

            double beforDiscount = 0;
            for (int i = 0; i < itemsChosen.size(); i++) {
                beforDiscount = (itemsChosen.get(i).price * itemsChosen.get(i).ammount);
            }

            double subtracted = 0;
            if (!discountList.isEmpty()) {
                for (int i = 0; i < discountList.size(); i++) {

                    if (discountList.get(i).level == 0) {
                        
                        if(discountList.get(i).discountType == 0){
                           subtracted = total2 * discountList.get(i).discount; 
                           html.append("<h3>Cart Discount: -$").append(decimalFormat.format(subtracted)).append("</h3>");
                        }else if(discountList.get(i).discountType == 1){ 
                           html.append("<h3>Cart Discount: -$").append(decimalFormat.format(discountList.get(i).discountDollar)).append("</h3>");
                        }
                          
                    } else if (discountList.get(i).level == 1) {
                         
                        if(discountList.get(i).discountType == 0){
                           subtracted = beforDiscount * discountList.get(i).discount;
                           html.append("<h3>Item Discount: -$").append(decimalFormat.format(subtracted)).append("</h3>");
                        }else if(discountList.get(i).discountType == 1){ 
                           html.append("<h3>Item Discount: -$").append(decimalFormat.format(discountList.get(i).discountDollar)).append("</h3>");
                        }
                           
                    }
                }
            }

            //display the item totals
            html.append("<h3>Total: $").append(decimalFormat.format(total)).append("</h3>");

//            double tax = total * taxRate;
//            
//            
//            double grandTotal = total + tax;
            html.append("<h3>Tax (8.25%): $").append(decimalFormat.format(tax)).append("</h3>");

            html.append("<h2>Grand Total: $").append(decimalFormat.format(grandTotal)).append("</h2>");
            html.append("</div>");

            html.append("</body></html>");

            Files.write(filePath, html.toString().getBytes());
            Desktop.getDesktop().browse(filePath.toUri());

        } catch (Exception x) {
            x.printStackTrace();
        }

    }

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    public void generateReport(ArrayList<SalesTotal> salesTotal, String personTitle, String firstName, String lastName) {

        try {

            //this will get the user documents folder location
            String userHome = System.getProperty("user.home");
            Path receiptDir = Paths.get(userHome, "Documents", "Sales Reports");

            //this checks if the file exist
            if (!Files.exists(receiptDir)) {
                Files.createDirectories(receiptDir);
            }

            File folder = new File(System.getProperty("user.home") + "/Documents/Sales Reports");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            Pattern pattern = Pattern.compile("Invoice_(\\d+)_\\d{4}-\\d{2}-\\d{2}.html");

            int maxNumber = 0;
            for (File file : folder.listFiles()) {
                Matcher matcher = pattern.matcher(file.getName());
                if (matcher.matches()) {
                    int number = Integer.parseInt(matcher.group(1));
                    if (number > maxNumber) {
                        maxNumber = number;
                    }
                }

            }

            int nextInvoice = maxNumber + 1;
            String formattedNumber = String.format("%03d", nextInvoice);

            LocalDate today = LocalDate.now();

            String fileName = "Invoice_" + formattedNumber + "_" + today + ".html";

 
            Path filePath = receiptDir.resolve(fileName);

            //to generate the html content
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>");
            html.append("<html><head><title>Kevin's Comics Sales Reports</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; margin: 20px; }");
            html.append("h1, h2 { text-align: center; }");
            html.append("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
            html.append("th, td { border: 1px solid #000; padding: 8px; text-align: center; }");
            html.append("th { background-color: #f2f2f2; }");
            html.append("</style>");
            html.append("</head><body>");

            String title = "Kevin's Comics";
            html.append("<div style='text-align: center; margin-bottom: 10px;'>");
            html.append("<h1 style='margin: 0;'>").append("Sales Reports Daily").append("</h1>");
            html.append("</div>");

            //this will be the header info
            html.append("<div style='display: flex; justify-content: space-between;'>");
            html.append("<div>");
             html.append("<p><strong>Title:</strong> ").append(personTitle).append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(firstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(lastName).append("</p>"); 
            html.append("<p><strong>Invoice:#</strong> ").append(formattedNumber).append("</p>");
            html.append("</div>");
            html.append("</div>");

 
            
            //items in the table
            html.append("<table>");
            html.append("<tr><th>Item</th><th>Price</th><th>RestockThreshold</th><th>Discontinued</th><th>Amount</th><th>Total</th></tr>");

 

            Map<String, SalesTotal> merged = new HashMap<>();
            for(SalesTotal st : salesTotal){
                String key = st.itemName;
                
                if(merged.containsKey(key)){
                  //add totals together
                  SalesTotal existing = merged.get(key);
                  existing.total += st.total;
                  existing.amount += st.amount;
                }else{
                 merged.put(key, new SalesTotal(st.itemName, st.itemPrice, st.restock, st.discontinued, st.amount, st.total));
                }
                
            }
             
            ArrayList<SalesTotal> finalList = new ArrayList<>(merged.values());
              
            for (SalesTotal sale : finalList) {

                        String dis = "";
                        if(sale.discontinued == 0){
                         dis = "False";
                        }else{
                         dis = "True";
                        } 
                        if(sale.total <= 0){
                           sale.total = 0;
                        }
                         html.append("<tr>")
                        .append("<td>").append(sale.itemName).append("</td>")
                        .append("<td>$").append(String.format("%.2f", sale.itemPrice)).append("</td>")
                        .append("<td>").append(sale.restock).append("</td>")
                        .append("<td>").append(dis).append("</td>")
                        .append("<td>").append(sale.amount).append("</td>")
                                 
                        .append("<td>$").append(String.format("%.2f", sale.total)).append("</td>")
                        .append("</tr>");
            }
             
            
            html.append("</table>");
 
            html.append("</body></html>");

            Files.write(filePath, html.toString().getBytes());
            Desktop.getDesktop().browse(filePath.toUri());

        } catch (Exception x) {
            x.printStackTrace();
        }

    }
    
    
    
    
    
    public void generateReport2(ArrayList<SalesTotal> salesTotal, String personTitle, String firstName, String lastName) {

        try {

            //this will get the user documents folder location
            String userHome = System.getProperty("user.home");
            Path receiptDir = Paths.get(userHome, "Documents", "Sales Reports");

            //this checks if the file exist
            if (!Files.exists(receiptDir)) {
                Files.createDirectories(receiptDir);
            }

            File folder = new File(System.getProperty("user.home") + "/Documents/Sales Reports");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            Pattern pattern = Pattern.compile("Invoice_(\\d+)_\\d{4}-\\d{2}-\\d{2}.html");

            int maxNumber = 0;
            for (File file : folder.listFiles()) {
                Matcher matcher = pattern.matcher(file.getName());
                if (matcher.matches()) {
                    int number = Integer.parseInt(matcher.group(1));
                    if (number > maxNumber) {
                        maxNumber = number;
                    }
                }

            }

            int nextInvoice = maxNumber + 1;
            String formattedNumber = String.format("%03d", nextInvoice);

            LocalDate today = LocalDate.now();

            String fileName = "Invoice_" + formattedNumber + "_" + today + ".html";

 
            Path filePath = receiptDir.resolve(fileName);

            //to generate the html content
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>");
            html.append("<html><head><title>Kevin's Comics Sales Reports</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; margin: 20px; }");
            html.append("h1, h2 { text-align: center; }");
            html.append("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
            html.append("th, td { border: 1px solid #000; padding: 8px; text-align: center; }");
            html.append("th { background-color: #f2f2f2; }");
            html.append("</style>");
            html.append("</head><body>");

            String title = "Kevin's Comics";
            html.append("<div style='text-align: center; margin-bottom: 10px;'>");
            html.append("<h1 style='margin: 0;'>").append("Sales Reports Weekly").append("</h1>");
            html.append("</div>");

            //this will be the header info
            html.append("<div style='display: flex; justify-content: space-between;'>");
            html.append("<div>");
             html.append("<p><strong>Title:</strong> ").append(personTitle).append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(firstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(lastName).append("</p>"); 
            html.append("<p><strong>Invoice:#</strong> ").append(formattedNumber).append("</p>");
            html.append("</div>");
            html.append("</div>");

 
            
            //items in the table
            html.append("<table>");
            html.append("<tr><th>Item</th><th>Price</th><th>RestockThreshold</th><th>Discontinued</th><th>Amount</th><th>Total</th></tr>");

            Map<String, SalesTotal> merged = new HashMap<>();
            for(SalesTotal st : salesTotal){
                String key = st.itemName;
                
                if(merged.containsKey(key)){
                  //add totals together
                  SalesTotal existing = merged.get(key);
                  existing.total += st.total;
                  existing.amount += st.amount;
                }else{
                 merged.put(key, new SalesTotal(st.itemName, st.itemPrice, st.restock, st.discontinued, st.amount, st.total));
                }
                
            }
             
            ArrayList<SalesTotal> finalList = new ArrayList<>(merged.values());
              
            for (SalesTotal sale : finalList) {

                        String dis = "";
                        if(sale.discontinued == 0){
                         dis = "False";
                        }else{
                         dis = "True";
                        } 
                        if(sale.total <= 0){
                           sale.total = 0;
                        }
                         html.append("<tr>")
                        .append("<td>").append(sale.itemName).append("</td>")
                        .append("<td>$").append(String.format("%.2f", sale.itemPrice)).append("</td>")
                        .append("<td>").append(sale.restock).append("</td>")
                        .append("<td>").append(dis).append("</td>")
                        .append("<td>").append(sale.amount).append("</td>")
                                 
                        .append("<td>$").append(String.format("%.2f", sale.total)).append("</td>")
                        .append("</tr>");
            }
            html.append("</table>");
 
            html.append("</body></html>");

            Files.write(filePath, html.toString().getBytes());
            Desktop.getDesktop().browse(filePath.toUri());

        } catch (Exception x) {
            x.printStackTrace();
        }

    }
    
    
    
    public void generateReport3(ArrayList<SalesTotal> salesTotal, String personTitle, String firstName, String lastName) {

        try {

            //this will get the user documents folder location
            String userHome = System.getProperty("user.home");
            Path receiptDir = Paths.get(userHome, "Documents", "Sales Reports");

            //this checks if the file exist
            if (!Files.exists(receiptDir)) {
                Files.createDirectories(receiptDir);
            }

            File folder = new File(System.getProperty("user.home") + "/Documents/Sales Reports");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            Pattern pattern = Pattern.compile("Invoice_(\\d+)_\\d{4}-\\d{2}-\\d{2}.html");

            int maxNumber = 0;
            for (File file : folder.listFiles()) {
                Matcher matcher = pattern.matcher(file.getName());
                if (matcher.matches()) {
                    int number = Integer.parseInt(matcher.group(1));
                    if (number > maxNumber) {
                        maxNumber = number;
                    }
                }

            }

            int nextInvoice = maxNumber + 1;
            String formattedNumber = String.format("%03d", nextInvoice);

            LocalDate today = LocalDate.now();

            String fileName = "Invoice_" + formattedNumber + "_" + today + ".html";

 
            Path filePath = receiptDir.resolve(fileName);

            //to generate the html content
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>");
            html.append("<html><head><title>Kevin's Comics Sales Reports</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; margin: 20px; }");
            html.append("h1, h2 { text-align: center; }");
            html.append("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
            html.append("th, td { border: 1px solid #000; padding: 8px; text-align: center; }");
            html.append("th { background-color: #f2f2f2; }");
            html.append("</style>");
            html.append("</head><body>");

            String title = "Kevin's Comics";
            html.append("<div style='text-align: center; margin-bottom: 10px;'>");
            html.append("<h1 style='margin: 0;'>").append("Sales Reports Monthly").append("</h1>");
            html.append("</div>");

            //this will be the header info
            html.append("<div style='display: flex; justify-content: space-between;'>");
            html.append("<div>");
             html.append("<p><strong>Title:</strong> ").append(personTitle).append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(firstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(lastName).append("</p>"); 
            html.append("<p><strong>Invoice:#</strong> ").append(formattedNumber).append("</p>");
            html.append("</div>");
            html.append("</div>");
 
            //items in the table
            html.append("<table>");
            html.append("<tr><th>Item</th><th>Price</th><th>RestockThreshold</th><th>Discontinued</th><th>Amount</th><th>Total</th></tr>");

            Map<String, SalesTotal> merged = new HashMap<>();
            for(SalesTotal st : salesTotal){
                String key = st.itemName;
                
                if(merged.containsKey(key)){
                  //add totals together
                  SalesTotal existing = merged.get(key);
                  existing.total += st.total;
                  existing.amount += st.amount;
                }else{
                 merged.put(key, new SalesTotal(st.itemName, st.itemPrice, st.restock, st.discontinued, st.amount, st.total));
                }
                
            }
             
            ArrayList<SalesTotal> finalList = new ArrayList<>(merged.values());
              
            for (SalesTotal sale : finalList) {

                        String dis = "";
                        if(sale.discontinued == 0){
                         dis = "False";
                        }else{
                         dis = "True";
                        } 
                        if(sale.total <= 0){
                           sale.total = 0;
                        }
                         html.append("<tr>")
                        .append("<td>").append(sale.itemName).append("</td>")
                        .append("<td>$").append(String.format("%.2f", sale.itemPrice)).append("</td>")
                        .append("<td>").append(sale.restock).append("</td>")
                        .append("<td>").append(dis).append("</td>")
                        .append("<td>").append(sale.amount).append("</td>")
                                 
                        .append("<td>$").append(String.format("%.2f", sale.total)).append("</td>")
                        .append("</tr>");
            }
            html.append("</table>");
 
            html.append("</body></html>");

            Files.write(filePath, html.toString().getBytes());
            Desktop.getDesktop().browse(filePath.toUri());

        } catch (Exception x) {
            x.printStackTrace();
        }

    }
    
    
    
    
    public void generateInventoryReport(ArrayList<Inventory> inventory, String personTitle, String firstName, String lastName) {

        try {

            //this will get the user documents folder location
            String userHome = System.getProperty("user.home");
            Path receiptDir = Paths.get(userHome, "Documents", "Inventory Reports");

            //this checks if the file exist
            if (!Files.exists(receiptDir)) {
                Files.createDirectories(receiptDir);
            }

            File folder = new File(System.getProperty("user.home") + "/Documents/Inventory Reports");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            Pattern pattern = Pattern.compile("Invoice_(\\d+)_\\d{4}-\\d{2}-\\d{2}.html");

            int maxNumber = 0;
            for (File file : folder.listFiles()) {
                Matcher matcher = pattern.matcher(file.getName());
                if (matcher.matches()) {
                    int number = Integer.parseInt(matcher.group(1));
                    if (number > maxNumber) {
                        maxNumber = number;
                    }
                }

            }

            int nextInvoice = maxNumber + 1;
            String formattedNumber = String.format("%03d", nextInvoice);

            LocalDate today = LocalDate.now();

            String fileName = "Invoice_" + formattedNumber + "_" + today + ".html";

 
            Path filePath = receiptDir.resolve(fileName);

            //to generate the html content
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>");
            html.append("<html><head><title>Kevin's Comics Inventory Reports</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; margin: 20px; }");
            html.append("h1, h2 { text-align: center; }");
            html.append("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
            html.append("th, td { border: 1px solid #000; padding: 8px; text-align: center; }");
            html.append("th { background-color: #f2f2f2; }");
            html.append("</style>");
            html.append("</head><body>");

            String title = "Kevin's Comics";
            html.append("<div style='text-align: center; margin-bottom: 10px;'>");
            html.append("<h1 style='margin: 0;'>").append("Inventory Reports Available").append("</h1>");
            html.append("</div>");

            //this will be the header info
            html.append("<div style='display: flex; justify-content: space-between;'>");
            html.append("<div>");
             html.append("<p><strong>Title:</strong> ").append(personTitle).append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(firstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(lastName).append("</p>"); 
            html.append("<p><strong>Invoice:#</strong> ").append(formattedNumber).append("</p>");
            html.append("</div>");
            html.append("</div>");
 
            //items in the table
            html.append("<table>");
            html.append("<tr><th>Item</th><th>Category</th><th>RetailPrice</th><th>Quantity</th><th>RestockThreshold</th><th>Discontinued</th></tr>");

  
            for (Inventory item : inventory) {
                
                        String categoryString = "";
                        if(item.category == 1){
                         categoryString = "Marvel";
                        }else{
                         categoryString = "DC";
                        }
                        
                        String des = "";
                        if(item.discontinued == 0){
                         des = "False";
                        }else if(item.discontinued == 1){
                         des = "True";
                        }
                html.append("<tr>")
                        .append("<td>").append(item.itemName).append("</td>")
                        .append("<td>").append(categoryString).append("</td>")
                        .append("<td>$").append(String.format("%.2f", item.retailPrice)).append("</td>")
                        .append("<td>").append(item.quantity).append("</td>")
                        .append("<td>").append(item.restock).append("</td>")
                        .append("<td>").append(des).append("</td>") 
                        .append("</tr>");
            }
            html.append("</table>");
 
            html.append("</body></html>");

            Files.write(filePath, html.toString().getBytes());
            Desktop.getDesktop().browse(filePath.toUri());

        } catch (Exception x) {
            x.printStackTrace();
        }
        
    }
        
        
        
        public void generateInventoryReport2(ArrayList<Inventory> inventory, String personTitle, String firstName, String lastName) {

        try {

            //this will get the user documents folder location
            String userHome = System.getProperty("user.home");
            Path receiptDir = Paths.get(userHome, "Documents", "Inventory Reports");

            //this checks if the file exist
            if (!Files.exists(receiptDir)) {
                Files.createDirectories(receiptDir);
            }

            File folder = new File(System.getProperty("user.home") + "/Documents/Inventory Reports");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            Pattern pattern = Pattern.compile("Invoice_(\\d+)_\\d{4}-\\d{2}-\\d{2}.html");

            int maxNumber = 0;
            for (File file : folder.listFiles()) {
                Matcher matcher = pattern.matcher(file.getName());
                if (matcher.matches()) {
                    int number = Integer.parseInt(matcher.group(1));
                    if (number > maxNumber) {
                        maxNumber = number;
                    }
                }

            }

            int nextInvoice = maxNumber + 1;
            String formattedNumber = String.format("%03d", nextInvoice);

            LocalDate today = LocalDate.now();

            String fileName = "Invoice_" + formattedNumber + "_" + today + ".html";

 
            Path filePath = receiptDir.resolve(fileName);

            //to generate the html content
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>");
            html.append("<html><head><title>Kevin's Comics Inventory Reports</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; margin: 20px; }");
            html.append("h1, h2 { text-align: center; }");
            html.append("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
            html.append("th, td { border: 1px solid #000; padding: 8px; text-align: center; }");
            html.append("th { background-color: #f2f2f2; }");
            html.append("</style>");
            html.append("</head><body>");

            String title = "Kevin's Comics";
            html.append("<div style='text-align: center; margin-bottom: 10px;'>");
            html.append("<h1 style='margin: 0;'>").append("Inventory Reports Need Restock").append("</h1>");
            html.append("</div>");

            //this will be the header info
            html.append("<div style='display: flex; justify-content: space-between;'>");
            html.append("<div>");
             html.append("<p><strong>Title:</strong> ").append(personTitle).append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(firstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(lastName).append("</p>"); 
            html.append("<p><strong>Invoice:#</strong> ").append(formattedNumber).append("</p>");
            html.append("</div>");
            html.append("</div>");
 
            //items in the table
            html.append("<table>");
            html.append("<tr><th>Item</th><th>Category</th><th>RetailPrice</th><th>Quantity</th><th>RestockThreshold</th><th>Discontinued</th></tr>");

  
            for (Inventory item : inventory) {
                        String categoryString = "";
                        if(item.category == 1){
                         categoryString = "Marvel";
                        }else{
                         categoryString = "DC";
                        }
                        
                        String des = "";
                        if(item.discontinued == 0){
                         des = "False";
                        }else if(item.discontinued == 1){
                         des = "True";
                        }
                html.append("<tr>")
                        .append("<td>").append(item.itemName).append("</td>")
                        .append("<td>").append(categoryString).append("</td>")
                        .append("<td>$").append(String.format("%.2f", item.retailPrice)).append("</td>")
                        .append("<td>").append(item.quantity).append("</td>")
                        .append("<td>").append(item.restock).append("</td>")
                        .append("<td>").append(des).append("</td>") 
                        .append("</tr>");
            }
            html.append("</table>");
 
            html.append("</body></html>");

            Files.write(filePath, html.toString().getBytes());
            Desktop.getDesktop().browse(filePath.toUri());

        } catch (Exception x) {
            x.printStackTrace();
        }

    }
        
        
        
        
        
        
        public void generateInventoryReport3(ArrayList<Inventory> inventory, String personTitle, String firstName, String lastName) {

        try {

            //this will get the user documents folder location
            String userHome = System.getProperty("user.home");
            Path receiptDir = Paths.get(userHome, "Documents", "Inventory Reports");

            //this checks if the file exist
            if (!Files.exists(receiptDir)) {
                Files.createDirectories(receiptDir);
            }

            File folder = new File(System.getProperty("user.home") + "/Documents/Inventory Reports");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            Pattern pattern = Pattern.compile("Invoice_(\\d+)_\\d{4}-\\d{2}-\\d{2}.html");

            int maxNumber = 0;
            for (File file : folder.listFiles()) {
                Matcher matcher = pattern.matcher(file.getName());
                if (matcher.matches()) {
                    int number = Integer.parseInt(matcher.group(1));
                    if (number > maxNumber) {
                        maxNumber = number;
                    }
                }

            }

            int nextInvoice = maxNumber + 1;
            String formattedNumber = String.format("%03d", nextInvoice);

            LocalDate today = LocalDate.now();

            String fileName = "Invoice_" + formattedNumber + "_" + today + ".html";

 
            Path filePath = receiptDir.resolve(fileName);

            //to generate the html content
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>");
            html.append("<html><head><title>Kevin's Comics Inventory Reports</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; margin: 20px; }");
            html.append("h1, h2 { text-align: center; }");
            html.append("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
            html.append("th, td { border: 1px solid #000; padding: 8px; text-align: center; }");
            html.append("th { background-color: #f2f2f2; }");
            html.append("</style>");
            html.append("</head><body>");

            String title = "Kevin's Comics";
            html.append("<div style='text-align: center; margin-bottom: 10px;'>");
            html.append("<h1 style='margin: 0;'>").append("Inventory Reports Need Restock").append("</h1>");
            html.append("</div>");

            //this will be the header info
            html.append("<div style='display: flex; justify-content: space-between;'>");
            html.append("<div>");
             html.append("<p><strong>Title:</strong> ").append(personTitle).append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(firstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(lastName).append("</p>"); 
            html.append("<p><strong>Invoice:#</strong> ").append(formattedNumber).append("</p>");
            html.append("</div>");
            html.append("</div>");
 
            //items in the table
            html.append("<table>");
            html.append("<tr><th>Item</th><th>Category</th><th>RetailPrice</th><th>Quantity</th><th>RestockThreshold</th><th>Discontinued</th></tr>");

  
            for (Inventory item : inventory) {
                        String categoryString = "";
                        if(item.category == 1){
                         categoryString = "Marvel";
                        }else{
                         categoryString = "DC";
                        }
                        
                        String des = "";
                        if(item.discontinued == 0){
                         des = "False";
                        }else if(item.discontinued == 1){
                         des = "True";
                        }
                html.append("<tr>")
                        .append("<td>").append(item.itemName).append("</td>")
                        .append("<td>").append(categoryString).append("</td>")
                        .append("<td>$").append(String.format("%.2f", item.retailPrice)).append("</td>")
                        .append("<td>").append(item.quantity).append("</td>")
                        .append("<td>").append(item.restock).append("</td>")
                        .append("<td>").append(des).append("</td>") 
                        .append("</tr>");
            }
            html.append("</table>");
 
            html.append("</body></html>");

            Files.write(filePath, html.toString().getBytes());
            Desktop.getDesktop().browse(filePath.toUri());

        } catch (Exception x) {
            x.printStackTrace();
        }

    }
         
        
        public void generateReceipt2(String firstName, String lastName, String phone, ArrayList<ItemsChosen> itemsChosen, ArrayList<Discount> discountList, double total, double tax, double grandTotal, String title, String firstNamePerson, String lastNamePerson) {

        try {

            //this will get the user documents folder location
            String userHome = System.getProperty("user.home");
            Path receiptDir = Paths.get(userHome, "Documents", "Kevin's Comics");

            //this checks if the file exist
            if (!Files.exists(receiptDir)) {
                Files.createDirectories(receiptDir);
            }

            File folder = new File(System.getProperty("user.home") + "/Documents/Kevin's Comics");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            Pattern pattern = Pattern.compile("Invoice_(\\d+)_\\d{4}-\\d{2}-\\d{2}.html");

            int maxNumber = 0;
            for (File file : folder.listFiles()) {
                Matcher matcher = pattern.matcher(file.getName());
                if (matcher.matches()) {
                    int number = Integer.parseInt(matcher.group(1));
                    if (number > maxNumber) {
                        maxNumber = number;
                    }
                }

            }

            int nextInvoice = maxNumber + 1;
            String formattedNumber = String.format("%03d", nextInvoice);

            LocalDate today = LocalDate.now();

            String fileName = "Invoice_" + formattedNumber + "_" + today + ".html";

//            //this is the file and the file name
//            String fileName = "receipt_" + today + ".html";
//            Path filePath = receiptDir.resolve(fileName);
            Path filePath = receiptDir.resolve(fileName);

            //to generate the html content
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>");
            html.append("<html><head><title>Kevin's Comics</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; margin: 20px; }");
            html.append("h1, h2 { text-align: center; }");
            html.append("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
            html.append("th, td { border: 1px solid #000; padding: 8px; text-align: center; }");
            html.append("th { background-color: #f2f2f2; }");
            html.append("</style>");
            html.append("</head><body>");

            String title2 = "Kevin's Comics";
            html.append("<div style='text-align: center; margin-bottom: 10px;'>");
            html.append("<h1 style='margin: 0;'>").append(title2).append("</h1>");
            html.append("</div>");

            //this will be the header info
            html.append("<div style='display: flex; justify-content: space-between;'>");
            html.append("<div>");
             html.append("<p><strong>Title:</strong> ").append(title).append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(firstNamePerson).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(lastNamePerson).append("</p>");
             html.append("<p><strong>Title</strong> ").append("Customer").append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(firstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(lastName).append("</p>");
            html.append("<p><strong>Phone:</strong> ").append(phone).append("</p>");
            html.append("<p><strong>Invoice:#</strong> ").append(formattedNumber).append("</p>");
            html.append("</div>");
            html.append("</div>");

            //items in the table
            html.append("<table>");
            html.append("<tr><th>Item</th><th>Price</th><th>Quantity</th><th>TotalPrice</th></tr>");

            for (ItemsChosen item : itemsChosen) {

                html.append("<tr>")
                        .append("<td>").append(item.name).append("</td>")
                        .append("<td>$").append(String.format("%.2f", item.price)).append("</td>")
                        .append("<td>").append(item.ammount).append("</td>")
                        .append("<td>$").append(String.format("%.2f", item.total)).append("</td>")
                        .append("</tr>");
            }
            html.append("</table>");

            double total2 = 0;
            for (int i = 0; i < itemsChosen.size(); i++) {
                total2 += itemsChosen.get(i).total;
            }

            html.append("<div style='text-align: right; margin-top: 20px;'>");

            double beforDiscount = 0;
            for (int i = 0; i < itemsChosen.size(); i++) {
                beforDiscount = (itemsChosen.get(i).price * itemsChosen.get(i).ammount);
            }

            double subtracted = 0;
            if (!discountList.isEmpty()) {
                for (int i = 0; i < discountList.size(); i++) {

                    if (discountList.get(i).level == 0) {
                        
                        if(discountList.get(i).discountType == 0){
                           subtracted = total2 * discountList.get(i).discount; 
                           html.append("<h3>Cart Discount: -$").append(decimalFormat.format(subtracted)).append("</h3>");
                        }else if(discountList.get(i).discountType == 1){ 
                           html.append("<h3>Cart Discount: -$").append(decimalFormat.format(discountList.get(i).discountDollar)).append("</h3>");
                        }
                          
                    } else if (discountList.get(i).level == 1) {
                         
                        if(discountList.get(i).discountType == 0){
                           subtracted = beforDiscount * discountList.get(i).discount;
                           html.append("<h3>Item Discount: -$").append(decimalFormat.format(subtracted)).append("</h3>");
                        }else if(discountList.get(i).discountType == 1){ 
                           html.append("<h3>Item Discount: -$").append(decimalFormat.format(discountList.get(i).discountDollar)).append("</h3>");
                        }
                           
                    }
                }
            }

            //display the item totals
            html.append("<h3>Total: $").append(decimalFormat.format(total)).append("</h3>");

//            double tax = total * taxRate;
//            
//            
//            double grandTotal = total + tax;
            html.append("<h3>Tax (8.25%): $").append(decimalFormat.format(tax)).append("</h3>");

            html.append("<h2>Grand Total: $").append(decimalFormat.format(grandTotal)).append("</h2>");
            html.append("</div>");

            html.append("</body></html>");

            Files.write(filePath, html.toString().getBytes());
            Desktop.getDesktop().browse(filePath.toUri());

        } catch (Exception x) {
            x.printStackTrace();
        }

    }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        public void generateReportCustomers(ArrayList<CustomerSalesTotal> CustomerTotal, String personTitle, String firstName, String lastName, String customerPosition, String customerReportFirstName, String customerReportLastName) {

        try {

            //this will get the user documents folder location
            String userHome = System.getProperty("user.home");
            Path receiptDir = Paths.get(userHome, "Documents", "Customer Sales Reports");

            //this checks if the file exist
            if (!Files.exists(receiptDir)) {
                Files.createDirectories(receiptDir);
            }

            File folder = new File(System.getProperty("user.home") + "/Documents/Customer Sales Reports");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            Pattern pattern = Pattern.compile("Invoice_(\\d+)_\\d{4}-\\d{2}-\\d{2}.html");

            int maxNumber = 0;
            for (File file : folder.listFiles()) {
                Matcher matcher = pattern.matcher(file.getName());
                if (matcher.matches()) {
                    int number = Integer.parseInt(matcher.group(1));
                    if (number > maxNumber) {
                        maxNumber = number;
                    }
                }

            }

            int nextInvoice = maxNumber + 1;
            String formattedNumber = String.format("%03d", nextInvoice);

            LocalDate today = LocalDate.now();

            String fileName = "Invoice_" + formattedNumber + "_" + today + ".html";

 
            Path filePath = receiptDir.resolve(fileName);

            //to generate the html content
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>");
            html.append("<html><head><title>Kevin's Comics Sales Reports</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; margin: 20px; }");
            html.append("h1, h2 { text-align: center; }");
            html.append("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
            html.append("th, td { border: 1px solid #000; padding: 8px; text-align: center; }");
            html.append("th { background-color: #f2f2f2; }");
            html.append("</style>");
            html.append("</head><body>");

            String title = "Kevin's Comics";
            html.append("<div style='text-align: center; margin-bottom: 10px;'>");
            html.append("<h1 style='margin: 0;'>").append("Customer Sales Reports Daily").append("</h1>");
            html.append("</div>");

            //this will be the header info
            html.append("<div style='display: flex; justify-content: space-between;'>");
            html.append("<div>");
             html.append("<p><strong>Title:</strong> ").append(personTitle).append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(firstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(lastName).append("</p>"); 
            html.append("<p><strong>Title:</strong> ").append(customerPosition).append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(customerReportFirstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(customerReportLastName).append("</p>");
            html.append("<p><strong>Invoice:#</strong> ").append(formattedNumber).append("</p>");
            html.append("</div>");
            html.append("</div>");

  
            //items in the table
            html.append("<table>"); 
            html.append("<tr><th>Item</th><th>Price</th><th>RestockThreshold</th><th>Discontinued</th><th>Amount</th><th>Total</th></tr>");
 
            Map<String, CustomerSalesTotal> merged = new HashMap<>();
            for(CustomerSalesTotal st : CustomerTotal){
                String key = st.itemName;
                
                 
                
                if(merged.containsKey(key)){
                  //add totals together
                  CustomerSalesTotal existing = merged.get(key);
                  existing.total += st.total;
                  existing.amount += st.amount; 
                }else{
                 merged.put(key, new CustomerSalesTotal(st.itemName, st.itemPrice, st.restock, st.discontinued, st.amount, st.total));
                }
                
                
                  
                
            }
             
            ArrayList<CustomerSalesTotal> finalList = new ArrayList<>(merged.values());
              
            for (CustomerSalesTotal sale : finalList) {

                        String dis = "";
                        if(sale.discontinued == 0){
                         dis = "False";
                        }else{
                         dis = "True";
                        } 
                        if(sale.total <= 0){
                           sale.total = 0;
                        }
                         html.append("<tr>")
                        .append("<td>").append(sale.itemName).append("</td>")
                        .append("<td>$").append(String.format("%.2f", sale.itemPrice)).append("</td>")
                        .append("<td>").append(sale.restock).append("</td>")
                        .append("<td>").append(dis).append("</td>")
                        .append("<td>").append(sale.amount).append("</td>") 
                        .append("<td>$").append(String.format("%.2f", sale.total)).append("</td>")
                        .append("</tr>");
            }
            
            
            double grandTotal = 0;
            for(int i = 0; i < finalList.size(); i++){
            
                grandTotal += finalList.get(i).total;
            
            }
             
            html.append("</table>");
            
            html.append("<div style='text-align: right; margin-top: 20px;'>");
            
            html.append("<h3>GrandTotal: $").append(decimalFormat.format(grandTotal)).append("</h3>");
            html.append("</div>");
 
            html.append("</body></html>");

            Files.write(filePath, html.toString().getBytes());
            Desktop.getDesktop().browse(filePath.toUri());

        } catch (Exception x) {
            x.printStackTrace();
        }

    }
        
        
        
         public void generateReportCustomers2(ArrayList<CustomerSalesTotal> CustomerTotal, String personTitle, String firstName, String lastName, String customerPosition, String customerReportFirstName, String customerReportLastName) {

        try {

            //this will get the user documents folder location
            String userHome = System.getProperty("user.home");
            Path receiptDir = Paths.get(userHome, "Documents", "Customer Sales Reports");

            //this checks if the file exist
            if (!Files.exists(receiptDir)) {
                Files.createDirectories(receiptDir);
            }

            File folder = new File(System.getProperty("user.home") + "/Documents/Customer Sales Reports");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            Pattern pattern = Pattern.compile("Invoice_(\\d+)_\\d{4}-\\d{2}-\\d{2}.html");

            int maxNumber = 0;
            for (File file : folder.listFiles()) {
                Matcher matcher = pattern.matcher(file.getName());
                if (matcher.matches()) {
                    int number = Integer.parseInt(matcher.group(1));
                    if (number > maxNumber) {
                        maxNumber = number;
                    }
                }

            }

            int nextInvoice = maxNumber + 1;
            String formattedNumber = String.format("%03d", nextInvoice);

            LocalDate today = LocalDate.now();

            String fileName = "Invoice_" + formattedNumber + "_" + today + ".html";

 
            Path filePath = receiptDir.resolve(fileName);

            //to generate the html content
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>");
            html.append("<html><head><title>Kevin's Comics Sales Reports</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; margin: 20px; }");
            html.append("h1, h2 { text-align: center; }");
            html.append("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
            html.append("th, td { border: 1px solid #000; padding: 8px; text-align: center; }");
            html.append("th { background-color: #f2f2f2; }");
            html.append("</style>");
            html.append("</head><body>");

            String title = "Kevin's Comics";
            html.append("<div style='text-align: center; margin-bottom: 10px;'>");
            html.append("<h1 style='margin: 0;'>").append("Customer Sales Reports Weekly").append("</h1>");
            html.append("</div>");

            //this will be the header info
            html.append("<div style='display: flex; justify-content: space-between;'>");
            html.append("<div>");
             html.append("<p><strong>Title:</strong> ").append(personTitle).append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(firstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(lastName).append("</p>"); 
            html.append("<p><strong>Title:</strong> ").append(customerPosition).append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(customerReportFirstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(customerReportLastName).append("</p>");
            html.append("<p><strong>Invoice:#</strong> ").append(formattedNumber).append("</p>");
            html.append("</div>");
            html.append("</div>");

  
            //items in the table
            html.append("<table>"); 
            html.append("<tr><th>Item</th><th>Price</th><th>RestockThreshold</th><th>Discontinued</th><th>Amount</th><th>Total</th></tr>");
 
            Map<String, CustomerSalesTotal> merged = new HashMap<>();
            for(CustomerSalesTotal st : CustomerTotal){
                String key = st.itemName;
                
                if(merged.containsKey(key)){
                  //add totals together
                  CustomerSalesTotal existing = merged.get(key);
                  existing.total += st.total;
                  existing.amount += st.amount; 
                }else{
                 merged.put(key, new CustomerSalesTotal(st.itemName, st.itemPrice, st.restock, st.discontinued, st.amount, st.total));
                }
                
            }
  
            ArrayList<CustomerSalesTotal> finalList = new ArrayList<>(merged.values());
              
            for (CustomerSalesTotal sale : finalList) {

                        String dis = "";
                        if(sale.discontinued == 0){
                         dis = "False";
                        }else{
                         dis = "True";
                        } 
                        if(sale.total <= 0){
                           sale.total = 0;
                        }
                         html.append("<tr>")
                        .append("<td>").append(sale.itemName).append("</td>")
                        .append("<td>$").append(String.format("%.2f", sale.itemPrice)).append("</td>")
                        .append("<td>").append(sale.restock).append("</td>")
                        .append("<td>").append(dis).append("</td>")
                        .append("<td>").append(sale.amount).append("</td>") 
                        .append("<td>$").append(String.format("%.2f", sale.total)).append("</td>")
                        .append("</tr>");
            }
            
            
            double grandTotal = 0;
            for(int i = 0; i < finalList.size(); i++){
            
                grandTotal += finalList.get(i).total;
            
            }
             
            html.append("</table>");
            
            html.append("<div style='text-align: right; margin-top: 20px;'>");
            
            html.append("<h3>GrandTotal: $").append(decimalFormat.format(grandTotal)).append("</h3>");
            html.append("</div>");
 
            html.append("</body></html>");

            Files.write(filePath, html.toString().getBytes());
            Desktop.getDesktop().browse(filePath.toUri());

        } catch (Exception x) {
            x.printStackTrace();
        }

    }
        
        
        
        
        
        
        
        
        
         public void generateReportCustomers3(ArrayList<CustomerSalesTotal> CustomerTotal, String personTitle, String firstName, String lastName, String customerPosition, String customerReportFirstName, String customerReportLastName) {

        try {

            //this will get the user documents folder location
            String userHome = System.getProperty("user.home");
            Path receiptDir = Paths.get(userHome, "Documents", "Customer Sales Reports");

            //this checks if the file exist
            if (!Files.exists(receiptDir)) {
                Files.createDirectories(receiptDir);
            }

            File folder = new File(System.getProperty("user.home") + "/Documents/Customer Sales Reports");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            Pattern pattern = Pattern.compile("Invoice_(\\d+)_\\d{4}-\\d{2}-\\d{2}.html");

            int maxNumber = 0;
            for (File file : folder.listFiles()) {
                Matcher matcher = pattern.matcher(file.getName());
                if (matcher.matches()) {
                    int number = Integer.parseInt(matcher.group(1));
                    if (number > maxNumber) {
                        maxNumber = number;
                    }
                }

            }

            int nextInvoice = maxNumber + 1;
            String formattedNumber = String.format("%03d", nextInvoice);

            LocalDate today = LocalDate.now();

            String fileName = "Invoice_" + formattedNumber + "_" + today + ".html";

 
            Path filePath = receiptDir.resolve(fileName);

            //to generate the html content
            StringBuilder html = new StringBuilder();
            html.append("<!DOCTYPE html>");
            html.append("<html><head><title>Kevin's Comics Sales Reports</title>");
            html.append("<style>");
            html.append("body { font-family: Arial, sans-serif; margin: 20px; }");
            html.append("h1, h2 { text-align: center; }");
            html.append("table { width: 100%; border-collapse: collapse; margin-top: 20px; }");
            html.append("th, td { border: 1px solid #000; padding: 8px; text-align: center; }");
            html.append("th { background-color: #f2f2f2; }");
            html.append("</style>");
            html.append("</head><body>");

            String title = "Kevin's Comics";
            html.append("<div style='text-align: center; margin-bottom: 10px;'>");
            html.append("<h1 style='margin: 0;'>").append("Customer Sales Reports Monthly").append("</h1>");
            html.append("</div>");

            //this will be the header info
            html.append("<div style='display: flex; justify-content: space-between;'>");
            html.append("<div>");
             html.append("<p><strong>Title:</strong> ").append(personTitle).append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(firstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(lastName).append("</p>"); 
            html.append("<p><strong>Title:</strong> ").append(customerPosition).append("</p>");
            html.append("<p><strong>FirstName:</strong> ").append(customerReportFirstName).append("</p>");
            html.append("<p><strong>LastName:</strong> ").append(customerReportLastName).append("</p>");
            html.append("<p><strong>Invoice:#</strong> ").append(formattedNumber).append("</p>");
            html.append("</div>");
            html.append("</div>");

  
            //items in the table
            html.append("<table>"); 
            html.append("<tr><th>Item</th><th>Price</th><th>RestockThreshold</th><th>Discontinued</th><th>Amount</th><th>Total</th></tr>");
 
            Map<String, CustomerSalesTotal> merged = new HashMap<>();
            for(CustomerSalesTotal st : CustomerTotal){
                String key = st.itemName;
                
                if(merged.containsKey(key)){
                  //add totals together
                  CustomerSalesTotal existing = merged.get(key);
                  existing.total += st.total;
                  existing.amount += st.amount;
                }else{
                 merged.put(key, new CustomerSalesTotal(st.itemName, st.itemPrice, st.restock, st.discontinued, st.amount, st.total));
                }
                
            }
             
            ArrayList<CustomerSalesTotal> finalList = new ArrayList<>(merged.values());
              
            for (CustomerSalesTotal sale : finalList) {

                        String dis = "";
                        if(sale.discontinued == 0){
                         dis = "False";
                        }else{
                         dis = "True";
                        } 
                        if(sale.total <= 0){
                           sale.total = 0;
                        }
                         html.append("<tr>")
                        .append("<td>").append(sale.itemName).append("</td>")
                        .append("<td>$").append(String.format("%.2f", sale.itemPrice)).append("</td>")
                        .append("<td>").append(sale.restock).append("</td>")
                        .append("<td>").append(dis).append("</td>")
                        .append("<td>").append(sale.amount).append("</td>") 
                        .append("<td>$").append(String.format("%.2f", sale.total)).append("</td>")
                        .append("</tr>");
            }
            
            
            double grandTotal = 0;
            for(int i = 0; i < finalList.size(); i++){
            
                grandTotal += finalList.get(i).total;
            
            }
             
            html.append("</table>");
            
            html.append("<div style='text-align: right; margin-top: 20px;'>");
            
            html.append("<h3>GrandTotal: $").append(decimalFormat.format(grandTotal)).append("</h3>");
            html.append("</div>");
 
            html.append("</body></html>");

            Files.write(filePath, html.toString().getBytes());
            Desktop.getDesktop().browse(filePath.toUri());

        } catch (Exception x) {
            x.printStackTrace();
        }

    }
        
        
        
        
        
        
        
         
    
}
