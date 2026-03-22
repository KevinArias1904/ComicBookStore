/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

import java.awt.Color;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

/**
 *
 * @author Admin
 */
public class ClsValidation {

    ClsSQL sql = new ClsSQL();

    public boolean titleIsValid(JTextField t) {
        ArrayList<String> titlesAllowed = new ArrayList<>();

        titlesAllowed.add("Dr.");
        titlesAllowed.add("Mr.");
        titlesAllowed.add("Ms.");
        titlesAllowed.add("Mrs.");
        titlesAllowed.add("PFC");
        titlesAllowed.add("LT.");
        titlesAllowed.add("Gen.");
        titlesAllowed.add("Adm.");
        titlesAllowed.add("1stLt.");

        boolean valid = false;

        for (int i = 0; i < titlesAllowed.size(); i++) {

            if (t.getText().isEmpty() || titlesAllowed.contains(t.getText().trim())) {
                valid = true;
            } else {
                valid = false;

            }

        }

        return valid == true;
    }

     
    
    public boolean nameIsValid2(JTextField t) {

        boolean valid = false;

        if (t.getText().isEmpty() || !t.getText().isEmpty()) {
            valid = true;
        }  

        return valid == true;
    }
    
    
    public boolean validateAddress2(JTextField t) {

        boolean validate = false;

        if (t.getText().isEmpty() || !t.getText().isEmpty()) {
            validate = true;
        }  


        return validate == true;
    }
    
     public boolean validateCity2(JTextField t) {

        boolean validate = false;

 
         if(t.getText().matches("^[a-zA-Z\\s.-]+$") || t.getText().isEmpty()){

            validate = true;

        }

        return validate == true;
    }
    
    
    public boolean validateZipCode2(JTextField t) {

        boolean validate = false;

        if (t.getText().matches("^[0-9]{5}(-[0-9]{4})?$") || t.getText().isEmpty()) {

            validate = true;

        } else {

            validate = false;

        }
 
        return validate == true;
    }
    
    
    public boolean validState2(JTextField t) {

        ArrayList<String> states = new ArrayList<>();

        states.add("AL");
        states.add("AK");
        states.add("AZ");
        states.add("AR");
        states.add("CA");
        states.add("CO");
        states.add("CT");
        states.add("DE");
        states.add("DE");
        states.add("FL");
        states.add("GA");
        states.add("HI");
        states.add("ID");
        states.add("IL");
        states.add("IN");
        states.add("IA");
        states.add("KS");
        states.add("KY");
        states.add("LA");
        states.add("ME");
        states.add("MD");
        states.add("MA");
        states.add("MI");
        states.add("MN");
        states.add("MS");
        states.add("MO");
        states.add("MT");
        states.add("NE");
        states.add("NV");
        states.add("NH");
        states.add("NJ");
        states.add("NM");
        states.add("NY");
        states.add("NC");
        states.add("ND");
        states.add("OH");
        states.add("OK");
        states.add("OR");
        states.add("PA");
        states.add("RI");
        states.add("SC");
        states.add("SD");
        states.add("TN");
        states.add("TX");
        states.add("UT");
        states.add("VT");
        states.add("VA");
        states.add("WA");
        states.add("WV");
        states.add("WI");
        states.add("WY");

        states.add("California");
        states.add("Texas");
        states.add("Florida");
        states.add("Virginia");
        states.add("Massachussetts");
        states.add("Ohio");
        states.add("Alaska");
        states.add("North Carolina");
        states.add("Pennsylvania");
        states.add("Michigan");
        states.add("Kentucky");
        states.add("Arizona");
        states.add("New Jersey");
        states.add("Georgia");
        states.add("Hawaii");
        states.add("Illinois");
        states.add("New York");
        states.add("Utah");
        states.add("Indiana");
        states.add("Colorado");
        states.add("Maine");
        states.add("Oklahoma");
        states.add("Alabama");
        states.add("Oregon");
        states.add("Montana");
        states.add("Minnesota");
        states.add("New Hamphire");
        states.add("Tennessee");
        states.add("Washington");
        states.add("Maryland");
        states.add("Missouri");
        states.add("Louisiana");
        states.add("Arkansas");
        states.add("Idaho");
        states.add("New Mexico");
        states.add("Wyoming");
        states.add("Connecticut");
        states.add("Delaware");
        states.add("South Dekota");
        states.add("Kansas");
        states.add("Nebraska");
        states.add("Iowa");
        states.add("Nevada");
        states.add("Rhode Island");
        states.add("South Carolina");
        states.add("Wisconsin");
        states.add("Vermont");
        states.add("North Dakota");
        states.add("West Virginia");
        states.add("Mississippi");

        boolean validate = false;

        for (int i = 0; i < states.size(); i++) {
            if (t.getText().equalsIgnoreCase(states.get(i)) || t.getText().isEmpty()) {

                validate = true;
                break;
            }
        } 
        return validate == true;
    }
      
    public boolean nameIsValid(JTextField t) {

        boolean valid = false;

        if (t.getText().isEmpty()) {
            valid = false;
        } else {
            valid = true;

        }

        return valid == true;
    }

    public boolean middileNameIsValid(JTextField t) {

        boolean valid = false;

        if (t.getText().isEmpty() || !t.getText().isEmpty()) {
            valid = true;
        } else {
            valid = true;
        }

        return valid == true;
    }

    public boolean validateAddress(JTextField t) {

        boolean validate = false;

        if (t.getText().isEmpty()) {

            validate = false;

        } else {

            validate = true;

        }

        return validate == true;
    }

    public boolean validateCity(JTextField t) {

        boolean validate = false;

        if (t.getText().isEmpty() || !t.getText().matches("^[a-zA-Z\\s.-]+$")) {

            validate = false;

        } else {

            validate = true;

        }

        return validate == true;
    }

    public boolean validateZipCode(JTextField t) {

        boolean validate = false;

        if (t.getText().isEmpty() || !t.getText().matches("^[0-9]{5}(-[0-9]{4})?$") || t.getText().contains("\t") || t.getText().contains(" ") || t.getText().contains("\n")) {

            validate = false;

        } else {

            validate = true;

        }

        return validate == true;
    }

    public boolean validState(JTextField t) {

        ArrayList<String> states = new ArrayList<>();

        states.add("AL");
        states.add("AK");
        states.add("AZ");
        states.add("AR");
        states.add("CA");
        states.add("CO");
        states.add("CT");
        states.add("DE");
        states.add("DE");
        states.add("FL");
        states.add("GA");
        states.add("HI");
        states.add("ID");
        states.add("IL");
        states.add("IN");
        states.add("IA");
        states.add("KS");
        states.add("KY");
        states.add("LA");
        states.add("ME");
        states.add("MD");
        states.add("MA");
        states.add("MI");
        states.add("MN");
        states.add("MS");
        states.add("MO");
        states.add("MT");
        states.add("NE");
        states.add("NV");
        states.add("NH");
        states.add("NJ");
        states.add("NM");
        states.add("NY");
        states.add("NC");
        states.add("ND");
        states.add("OH");
        states.add("OK");
        states.add("OR");
        states.add("PA");
        states.add("RI");
        states.add("SC");
        states.add("SD");
        states.add("TN");
        states.add("TX");
        states.add("UT");
        states.add("VT");
        states.add("VA");
        states.add("WA");
        states.add("WV");
        states.add("WI");
        states.add("WY");

        states.add("California");
        states.add("Texas");
        states.add("Florida");
        states.add("Virginia");
        states.add("Massachussetts");
        states.add("Ohio");
        states.add("Alaska");
        states.add("North Carolina");
        states.add("Pennsylvania");
        states.add("Michigan");
        states.add("Kentucky");
        states.add("Arizona");
        states.add("New Jersey");
        states.add("Georgia");
        states.add("Hawaii");
        states.add("Illinois");
        states.add("New York");
        states.add("Utah");
        states.add("Indiana");
        states.add("Colorado");
        states.add("Maine");
        states.add("Oklahoma");
        states.add("Alabama");
        states.add("Oregon");
        states.add("Montana");
        states.add("Minnesota");
        states.add("New Hamphire");
        states.add("Tennessee");
        states.add("Washington");
        states.add("Maryland");
        states.add("Missouri");
        states.add("Louisiana");
        states.add("Arkansas");
        states.add("Idaho");
        states.add("New Mexico");
        states.add("Wyoming");
        states.add("Connecticut");
        states.add("Delaware");
        states.add("South Dekota");
        states.add("Kansas");
        states.add("Nebraska");
        states.add("Iowa");
        states.add("Nevada");
        states.add("Rhode Island");
        states.add("South Carolina");
        states.add("Wisconsin");
        states.add("Vermont");
        states.add("North Dakota");
        states.add("West Virginia");
        states.add("Mississippi");

        boolean validate = false;

        for (int i = 0; i < states.size(); i++) {
            if (t.getText().equalsIgnoreCase(states.get(i))) {

                validate = true;
                break;
            }
        }

        if (t.getText().isEmpty()) {

            validate = false;

        }
        return validate == true;
    }

    public boolean validateEmail(JTextField email) {

        boolean emailSize = false;
        if (email.getText().trim().length() > 40) {
            emailSize = false;
        } else {
            emailSize = true;
        }
        
        boolean maybe = false;
        if (email.getText().matches("^[A-Za-z0-9+_.-]+@gmail\\.com$")) {

            maybe = true;

        } else {

            maybe = false;
        }

        return emailSize == true && maybe == true;
    }

    
    
    public boolean validatePhone(JTextField t) {

        boolean validate = false;

        if (t.getText().contains("++") || t.getText().matches(".*[a-zA-Z].*") || !t.getText().matches("^(\\+1\\s?)?(\\(?\\d{3}\\)?[\\s.-]?\\d{3}[\\s.-]?\\d{4})$")) {

            validate = false;

        } else {

            validate = true;

        }

        return validate == true;
    }

    public void validateButton(boolean titel, boolean firstName, boolean middileName, boolean lastName, boolean suffix,
            boolean address1, boolean address2, boolean address3, boolean city, boolean zipCode, boolean state, boolean email,
            boolean phonePrimary, boolean phoneSecond, JButton button){

        if (titel == true && firstName == true && middileName == true && lastName == true && suffix == true && address1 == true
                && address2 == true && address3 == true && city == true && zipCode == true && state == true && email == true
                && phonePrimary == true && phoneSecond == true) {
            button.setVisible(true);
        } else {
            button.setVisible(false);
        }
    }

    public void validateButton2(boolean titel, boolean firstName, boolean middileName, boolean lastName, boolean suffix,
            boolean address1, boolean address2, boolean address3, boolean city, boolean zipCode, boolean state, boolean email,
            boolean phonePrimary, boolean phoneSecond, JButton button, boolean positionBool){

        if (titel == true && firstName == true && middileName == true && lastName == true && suffix == true && address1 == true
                && address2 == true && address3 == true && city == true && zipCode == true && state == true && email == true
                && phonePrimary == true && phoneSecond == true && positionBool == true) {
            button.setVisible(true);
        } else {
            button.setVisible(false);
        }
    }
    
    public boolean validateUsername(JLabel l, JTextField t) {

        boolean valid;
//        boolean used = sql.userNameDup(t);

        if (t.getText().length() < 8 || t.getText().length() > 20) {
            valid = false;
            l.setText("UserName length minimum 8 Characters and Max 20 Characters");
        } else if (t.getText().contains(" ")) {
            valid = false;
            l.setText("UserName can't have spaces.");
        } else if (!t.getText().matches("[A-Za-z0-9]+")) {
            valid = false;
            l.setText("Username can only have letters or numbers.");
        } else if (t.getText().isEmpty()) {
            valid = false;
            l.setText("Please enter a username.");
        } else {
            valid = true;
            l.setText("");
        }

        return valid == true;
    }

    public boolean validatePassword(String newPassword, JLabel l) {

        boolean valid = false;

        //count of lower charaters
        int countOfLower = 0;
        for (int i = 0; i < newPassword.length(); i++) {
            char character = newPassword.charAt(i);
            if (Character.isLowerCase(character)) {
                int count = 0;
                count++;
                countOfLower = count;
            }
        }

        //count of upper letters
        int countOfUpper = 0;
        for (int i = 0; i < newPassword.length(); i++) {
            char character = newPassword.charAt(i);
            if (Character.isUpperCase(character)) {
                int count = 0;
                count++;
                countOfUpper = count;
            }
        }

        //this will check is the password has a number
        int countOfNumber = 0;
        for (int i = 0; i < newPassword.length(); i++) {
            char character = newPassword.charAt(i);
            if (Character.isDigit(character)) {
                int count = 0;
                count++;
                countOfNumber = count;
            }
        }

        //this one will check if it has a special character 
        int countOfCharacter = 0;
        for (int i = 0; i < newPassword.length(); i++) {
            switch (newPassword.charAt(i)) {
                case '(':
                case ')':
                case '!':
                case '@':
                case '#':
                case '$':
                case '%':
                case '^':
                case '&':
                case '*':
                    countOfCharacter++;
            }

        }

        if (newPassword.length() < 5) {
            valid = false;
            l.setText("Password must be min 8 characters long.");
        } else if (countOfLower < 1) {
            valid = false;
            l.setText("Password must have atleast one lower letter.");
        } else if (countOfUpper < 1) {
            valid = false;
            l.setText("Password must have atleast one upper letter.");
        } else if (countOfNumber < 1) {
            valid = false;
            l.setText("Password must have atleast one number.");
        } else if (countOfCharacter == 0) {
            valid = false;
            l.setText("Password must have atleast one special character.");
        } else if (newPassword.contains(" ")) {
            valid = false;
            l.setText("Password can't have spaces.");
        } else {
            valid = true;
            l.setText("");
        }

        return valid == true;
    }

    public boolean validateCreditCard(JTextField cardNumber, JLabel label, JLabel wrong) {

        boolean valid = false;

        if (cardNumber.getText().isEmpty()) {
            valid = false;
            label.setBackground(Color.red);
            wrong.setText("Enter card number.");
        } else if (!cardNumber.getText().matches("^\\d{4}-\\d{4}-\\d{4}-\\d{4}$|^\\d{16}$") || cardNumber.getText().equals("0000-0000-0000-0000")) {
            valid = false;
            label.setBackground(Color.red);
            wrong.setText("Wrong Card Format Ex: 1111-1111-1111-1111");
        } else {
            wrong.setText("");
            label.setBackground(Color.green);
            valid = true;
        }

        return valid == true;
    }

    public boolean validateExDate(JTextField cardDate, JLabel label, JLabel wrong) {

        boolean valid = false;
        YearMonth expDate = null;
        String date = cardDate.getText();

        if (date.isEmpty()) {
            valid = false;
            wrong.setText("Enter Expiration Date.");
        }

        if (date.matches("(0[1-9]|1[0-2])/\\d{2}") || date.matches("(0[1-9]|1[0-2])/\\d{4}")) {
            valid = true;
            wrong.setText("");
        } else {
            valid = false;
            wrong.setText("Wrong Expiration Date Format Ex: MM/YY or MM/YYYY");
        }

        try {
            if (date.matches("(0[1-9]|1[0-2])/\\d{2}")) {
                expDate = YearMonth.parse(date, DateTimeFormatter.ofPattern("MM/yy"));
                wrong.setText("");
            } else if (date.matches("(0[1-9]|1[0-2])/\\d{4}")) {
                expDate = YearMonth.parse(date, DateTimeFormatter.ofPattern("MM/yyyy"));
                valid = true;
                wrong.setText("");
            }
        } catch (Exception x) {

            valid = false;
            x.printStackTrace();

        }

        YearMonth now = YearMonth.now();
        YearMonth max = now.plusYears(5);

        return !expDate.isBefore(now) && !expDate.isAfter(max) && valid == true;

    }

    public boolean validateCVV(JTextField cardCVV, JLabel label, JLabel wrong) {

        boolean valid = false;

        if (cardCVV.getText().isEmpty()) {
            valid = false;
            label.setBackground(Color.red);
            wrong.setText("Enter CVV.");
        } else if (!cardCVV.getText().matches("\\d{3}") || cardCVV.getText().equals("000")) {
            valid = false;
            label.setBackground(Color.red);
            wrong.setText("The CVV needs to be three or four numbers.");
        } else {
            valid = true;
            label.setBackground(Color.green);
            wrong.setText("");
        }

        return valid == true;
    }

    public void validateCartSubmit(boolean cardNumber, boolean cardDate, boolean cvv, JButton submit) {

        if (cardNumber == true && cardDate == true && cvv == true) {
            submit.setVisible(true);
        } else {
            submit.setVisible(false);
        }
    }
 
    public boolean validateNewItemName(JTextField name, JLabel l) {

        boolean valid = false;
         
        if(name.getText().isEmpty()){
           l.setText("Must enter a name.");
           valid = false;
        }else{
           valid = true;
           l.setText(""); 
        } 
         
        return valid == true;
    }
    
    
    public boolean validateNewItemDes(JTextField desc, JLabel l) {

        boolean valid = false;
         
        if(desc.getText().isEmpty()){
           l.setText("Must enter a description.");
           valid = false;
        }else{
           valid = true;
           l.setText(""); 
        } 
        return valid == true;
    }
    
    public boolean validateNewItemRetail(JTextField retail, JLabel l) {

        boolean valid = false;
         
        if(retail.getText().isEmpty()){
           l.setText("Must enter a retail.");
           valid = false;
        }else if(!retail.getText().matches("^\\d+(\\.\\d{1,2})?$")){
           l.setText("retail format Ex: 1.11 or 11");
           valid = false;
        }else{
           valid = true;
           l.setText(""); 
        } 
        return valid == true;
    }
    
    public boolean validateNewItemCost(JTextField cost, JLabel l) {

        boolean valid = false;
         
        if(cost.getText().isEmpty()){
           l.setText("Must enter a cost.");
           valid = false;
        }else if(!cost.getText().matches("^\\d+(\\.\\d{1,2})?$")){
           l.setText("Cost format Ex: 1.11 or 11");
           valid = false;
        }else{
           valid = true;
           l.setText(""); 
        } 
        return valid == true;
    }
    
    public boolean validateNewItemQuantity(JTextField quantity, JLabel l) {

        boolean valid = false;
         
        if(quantity.getText().isEmpty()){
           l.setText("Must enter a quantity.");
           valid = false;
        }else if(!quantity.getText().matches("^[1-9]\\d*$")){
           l.setText("Quantity format Ex: 11");
           valid = false;
        }else{
           valid = true;
           l.setText(""); 
        } 
        return valid == true;
    }
    
    public boolean validateNewItemRestock(JTextField restock, JLabel l) {

        boolean valid = false;
         
        if(restock.getText().isEmpty()){
           l.setText("Must enter a restock.");
           valid = false;
        }else if(!restock.getText().matches("^[1-9]\\d*$")){
           l.setText("Restock format Ex: 11");
           valid = false;
        }else{
           valid = true;
           l.setText(""); 
        } 
        return valid == true;
    }
    
    
    
    public boolean validateSubmitNewItem(boolean itemNameBool, boolean itemDescritpionBool, boolean categoryBool,
    boolean retailBool, boolean costBool, boolean quantityBool, boolean restockBool, boolean imageBool){
    
      boolean valid = false;
     
       if(itemNameBool == true && itemDescritpionBool == true && categoryBool == true &&
          retailBool == true && costBool == true && quantityBool == true && restockBool == true && imageBool == true){
       
          valid = true;
       
       }else{
          valid = false;
       }
     
      return valid == true;
    
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    public boolean validateCode(JTextField t){
    
        boolean valid = false;
     
        if(t.getText().contains(" ") || t.getText().contains("\n") || t.getText().isEmpty() || t.getText().length() > 20){
           valid = false;    
        }else{
           valid = true;
        }
        
        return valid == true;
    
    }
    
    
    public boolean validateDes(JTextField t){
    
        boolean valid = false;
    
   
        if(t.getText().isEmpty() || t.getText().length() > 50){
           valid = false;    
        }else{
           valid = true;
        }
        
        return valid == true;
    
    }
    
    
    public boolean validatePercentage(JTextField t){
    
        boolean valid = false; 
         
//        \\d*(\\.\\d{0,2})?
        if(!t.getText().matches("^\\d{1,3}(\\.\\d{1,2})?$") || t.getText().matches(".*[a-zA-Z].*")){
           valid = false;    
        }else{
           valid = true;
        }
        
        if(t.getText().isEmpty()){
           valid = true;
        }
        
        
        
        return valid == true;
    
    }
     
    
    public boolean validateDollar(JTextField t){
    
        boolean valid = false; 
         
//        "\\d*(\\.\\d{0,2})?"
        if(!t.getText().matches("^\\d{1,11}(\\.\\d{1,2})?$") || t.getText().matches(".*[a-zA-Z].*")){
           valid = false;    
        }else{
           valid = true;
        }
        
        if(t.getText().isEmpty()){
           valid = true;
        }
        
        return valid == true;
    
    }
     
    
    public boolean validateStartDate(JTextField t){
    
       boolean valid = false;
       String date = t.getText();
       LocalDate date1;
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        
       
        if (date.isEmpty()) {
            valid = false;
            
        }

        if (date.matches("^\\d{2}/\\d{2}/\\d{4}")) {
            valid = true;
            
        } else {
            valid = false;
            
        }
         
        try{
        
            date1 = LocalDate.parse(date, formatter);
             
        }catch(Exception x){
           x.printStackTrace();
           valid = false;
        }
 
        
        return valid == true;
    
    }
     
    
    public boolean validateEndDate(JTextField t){
    
       boolean valid = false;
       String date = t.getText();
        LocalDate date1;
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        
       
        if (date.isEmpty()) {
            valid = false;
            
        }

        if (date.matches("^\\d{2}/\\d{2}/\\d{4}")) {
            valid = true;
            
        } else {
            valid = false;
            
        }
         
        try{
        
            date1 = LocalDate.parse(date, formatter);
             
        }catch(Exception x){
           x.printStackTrace();
           valid = false;
        }
 
        
        return valid == true;
    
    }
    
    
    
    public boolean validateSubmit(boolean discountCodeBool, boolean descriptionBool, boolean discountPercentageBool,
    boolean discountDollarBool, boolean startDateBool, boolean endDateBool,Button button, boolean discountType, String type){
    
       boolean valid = false;
       
       if(discountCodeBool == true && descriptionBool == true && discountPercentageBool == true && discountDollarBool == true && 
          startDateBool == true && endDateBool == true && discountType == true && type != ""){
          button.setVisible(true);
       }else{
          button.setVisible(false);
       }
        
        return valid == true;
    
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    public boolean validateCode2(JTextField t){
    
        boolean valid = false;
     
        if(t.getText().contains(" ") || t.getText().contains("\n") || t.getText().length() > 20){
           valid = false;    
        }else{
           valid = true;
        }
        
        return valid == true;
    
    }
    
    
    public boolean validateDes2(JTextField t){
    
        boolean valid = false;
    
   
        if(t.getText().length() > 50){
           valid = false;    
        }else{
           valid = true;
        }
        
        return valid == true;
    
    }
    
    
    public boolean validatePercentage2(JTextField t){
    
        boolean valid = false; 
         
//        \\d*(\\.\\d{0,2})?
        if(!t.getText().matches("^\\d{1,3}(\\.\\d{1,2})?$") || t.getText().matches(".*[a-zA-Z].*")){
           valid = false;    
        }else{
           valid = true;
        }
        
        if(t.getText().isEmpty()){
           valid = true;
        }
        
        
        
        return valid == true;
    
    }
     
    
    public boolean validateDollar2(JTextField t){
    
        boolean valid = false; 
         
//        "\\d*(\\.\\d{0,2})?"
        if(!t.getText().matches("^\\d{1,11}(\\.\\d{1,2})?$") || t.getText().matches(".*[a-zA-Z].*")){
           valid = false;    
        }else{
           valid = true;
        }
        
        if(t.getText().isEmpty()){
           valid = true;
        }
        
        return valid == true;
    
    }
     
    
    public boolean validateStartDate2(JTextField t){
    
       boolean valid = false;
       String date = t.getText();
       LocalDate date1;
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        

        if (date.matches("^\\d{2}/\\d{2}/\\d{4}")) {
            valid = true;
            
        } else {
            valid = false;
            
        }
         
        try{
        
            date1 = LocalDate.parse(date, formatter);
             
        }catch(Exception x){
           x.printStackTrace();
           valid = false;
        }
 
        
        return valid == true;
    
    }
     
    
    public boolean validateEndDate2(JTextField t){
    
       boolean valid = false;
       String date = t.getText();
        LocalDate date1;
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
 
        if (date.matches("^\\d{2}/\\d{2}/\\d{4}")) {
            valid = true;
            
        } else {
            valid = false;
            
        }
         
        try{
        
            date1 = LocalDate.parse(date, formatter);
             
        }catch(Exception x){
           x.printStackTrace();
           valid = false;
        }
 
        
        return valid == true;
    
    }
    
   
    
    
    
    
    
    
    
    
    
    
    
    
    
}
