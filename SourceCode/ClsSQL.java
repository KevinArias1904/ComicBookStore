/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

//import java.awt.Color;
//import java.awt.Image;
//import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
//import java.time.YearMonth;
//import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.ButtonGroup;
//import javax.imageio.ImageIO;
//import javax.swing.ImageIcon;
//import javax.swing.JButton;
//import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
//import javax.swing.JPasswordField;
import javax.swing.JTextField;
//import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author Admin
 */
public class ClsSQL {

//    String mySQLURL = "jdbc:mysql://13.58.236.216:3306/inew233xfa25_AriasKevin";
//    String userNameSQL = "AriaKevin25fa233x";
//    String passwordSQL = "cpt1_Tstc_AriasK";
    Connection conection = null;

//    //this method is to open connection to database.
//    public void openConnection() {
//        try {
//            conection = DriverManager.getConnection(mySQLURL, userNameSQL, passwordSQL);
////            System.out.println("Connection Opened.");
//        } catch (Exception x) {
//            x.printStackTrace();
//        }
//    }
//
//    //this method is to close connection
//    public void closeConnection() {
//        if (conection != null) {
//            try {
//                conection.close();
//
//            } catch (Exception x) {
//                x.printStackTrace();
//            }
//        }
//    }
    /**
     *This method is called to get a connection to the database.
     */
    //this method is to open connection to database.
    public void openConnection() {
        try {

            String name = "Kevin's Comics Data";
            String doc = "Documents";
            Path appDir = Paths.get(System.getProperty("user.home"), doc, name);

            Files.createDirectories(appDir);

            Path dbPath = appDir.resolve("KAriasM2Database.db");

            if (!Files.exists(dbPath)) {

                try (InputStream in = getClass().getResourceAsStream("/KAriasM2Database.db")) {

                    Files.copy(in, dbPath);

                }

            }

//          String url = "jdbc:sqlite:app/KAriasM2Database.db"; 
//          conection = DriverManager.getConnection(url);
            String url = "jdbc:sqlite:" + dbPath.toString();
            conection = DriverManager.getConnection(url);

        } catch (Exception x) {
            x.printStackTrace();
        }
    }

    /**
     *This method makes sure the connection is closed.
     */
    //this method is to close connection
    public void closeConnection() {
        if (conection != null) {
            try {
                conection.close();
            } catch (Exception x) {
                x.printStackTrace();
            }
        }
    }

    /**
     * Checks if the username is duplicated.
     * @param t
     * @return 
     */
//  boolean userNameUsed = false;
    public boolean userNameDup(JTextField t) {

        this.openConnection();
        String sql = "SELECT LogonName From Logon";

        try (Statement statement = this.conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {
                String dbUserName = rs.getString("LogonName");

                if (t.getText().equalsIgnoreCase(dbUserName)) {
                    return true;
                }

            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

        return false;

    }

    /**
     * Checks the username.
     * @param t
     * @param questions
     * @param answers 
     */
    public void checkUserName(JTextField t, ArrayList<String> questions, ArrayList<String> answers) {

        this.openConnection();
        String sql = "SELECT PersonID, LogonName, FirstChallengeQuestion, FirstChallengeAnswer, SecondChallengeQuestion, SecondChallengeAnswer, ThirdChallengeQuestion, ThirdChallengeAnswer FROM Logon;";

        try (Statement statement = this.conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            questions.clear();
            answers.clear();

            int dbID = 0;
            int q1 = 0;
            int q2 = 0;
            int q3 = 0;
            String answer1 = "";
            String answer2 = "";
            String answer3 = "";

            while (rs.next()) {

                String dbUserName = rs.getString("LogonName");
                dbID = rs.getInt("PersonID");
                q1 = rs.getInt("FirstChallengeQuestion");
                q2 = rs.getInt("SecondChallengeQuestion");
                q3 = rs.getInt("ThirdChallengeQuestion");
                answer1 = rs.getString("FirstChallengeAnswer");
                answer2 = rs.getString("SecondChallengeAnswer");
                answer3 = rs.getString("ThirdChallengeAnswer");

                if (t.getText().equalsIgnoreCase(dbUserName)) {

                    answers.add(answer1);
                    answers.add(answer2);
                    answers.add(answer3);

                    break;
                }

            }

            String sql2 = "SELECT QuestionPrompt FROM SecurityQuestions WHERE QuestionID = " + q1 + ";";

            String sql3 = "SELECT QuestionPrompt FROM SecurityQuestions WHERE QuestionID = " + q2 + ";";

            String sql4 = "SELECT QuestionPrompt FROM SecurityQuestions WHERE QuestionID = " + q3 + ";";

            try (Statement statement2 = this.conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2)) {
                while (rs2.next()) {
                    String dbQuestion = rs2.getString("QuestionPrompt");
                    questions.add(dbQuestion);

                }
            } catch (Exception x) {
                x.printStackTrace();
            }

            try (Statement statement3 = this.conection.createStatement(); ResultSet rs3 = statement3.executeQuery(sql3);) {
                while (rs3.next()) {
                    String dbQuestion = rs3.getString("QuestionPrompt");
                    questions.add(dbQuestion);
                }
            } catch (Exception x) {
                x.printStackTrace();
            }

            try (Statement statement4 = this.conection.createStatement(); ResultSet rs4 = statement4.executeQuery(sql4);) {
                while (rs4.next()) {
                    String dbQuestion = rs4.getString("QuestionPrompt");
                    questions.add(dbQuestion);
                }
            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    /**
     * This method makes sure the password is changed.
     * @param password
     * @param userName 
     */
    public void changePassword(String password, String userName) {

        this.openConnection();
        String sql = "UPDATE Logon SET Password = " + "'" + password + "'" + " WHERE " + "LogonName = " + "'" + userName + "';";

        try (Statement statement = this.conection.createStatement();) {

            int rowsAffected = statement.executeUpdate(sql);

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    public boolean loginButtonValid(String userName, String password) {

        this.openConnection();

        boolean valid = false;
        int personID = 0;
        String sql = "SELECT PersonID, LogonName, Password, PositionTitle, AccountDisabled, AccountDeleted FROM Logon WHERE LogonName = '" + userName + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                personID = rs.getInt("PersonID");

                String dbuserName = rs.getString("LogonName");

                String dbUserNameEncrypted = rs.getString("Password");
                String dbDesipheredPassword = decipher(dbUserNameEncrypted);

                String dbTitle = rs.getString("PositionTitle");

                int disabled = rs.getInt("AccountDisabled");
                int deleted = rs.getInt("AccountDeleted");

                if (userName.equalsIgnoreCase(dbuserName) && dbDesipheredPassword.equals(password) && disabled == 0 && deleted == 0) {

                    return true;
                }

            }

        } catch (Exception x) {
            x.printStackTrace();

        } finally {
            this.closeConnection();
        }

        return false;
    }

    public String getNameFirst(String userName, String password) {

        this.openConnection();

        int personID = 0;
        String name = "";
        String sql = "SELECT PersonID, LogonName, Password, PositionTitle FROM Logon WHERE LogonName = '" + userName + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                personID = rs.getInt("PersonID");

                String dbuserName = rs.getString("LogonName");

                String dbUserNameEncrypted = rs.getString("Password");
                String dbDesipheredPassword = decipher(dbUserNameEncrypted);

                if (userName.equalsIgnoreCase(dbuserName) && dbDesipheredPassword.equals(password)) {

                    String sql2 = "SELECT PersonID, NameFirst, NameLast FROM Person WHERE PersonID = '" + personID + "';";

                    Statement statement2 = conection.createStatement();
                    ResultSet rs2 = statement2.executeQuery(sql2);

                    while (rs2.next()) {

                        int id = rs2.getInt("PersonID");
                        String dbNameFirst = rs2.getString("NameFirst");
                        String dbNameLast = rs2.getString("NameLast");

                        if (personID == id) {

                            name = dbNameFirst;

                            return name;
                        }
                    }

                }

            }

        } catch (Exception x) {
            x.printStackTrace();

        } finally {
            this.closeConnection();
        }

        return name;
    }

    public String getNameLast(String userName, String password) {

        this.openConnection();

        int personID = 0;
        String name = "";
        String sql = "SELECT PersonID, LogonName, Password, PositionTitle FROM Logon WHERE LogonName = '" + userName + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                personID = rs.getInt("PersonID");

                String dbuserName = rs.getString("LogonName");

                String dbUserNameEncrypted = rs.getString("Password");
                String dbDesipheredPassword = decipher(dbUserNameEncrypted);

                if (userName.equalsIgnoreCase(dbuserName) && dbDesipheredPassword.equals(password)) {

                    String sql2 = "SELECT PersonID, NameFirst, NameLast FROM Person WHERE PersonID = '" + personID + "';";

                    Statement statement2 = conection.createStatement();
                    ResultSet rs2 = statement2.executeQuery(sql2);

                    while (rs2.next()) {

                        int id = rs2.getInt("PersonID");
                        String dbNameFirst = rs2.getString("NameFirst");
                        String dbNameLast = rs2.getString("NameLast");

                        if (personID == id) {

                            name = dbNameLast;

                            return name;
                        }
                    }

                }

            }

        } catch (Exception x) {
            x.printStackTrace();

        } finally {
            this.closeConnection();
        }

        return name;

    }

    public String getPhoneNumber(String userName, String password) {

        this.openConnection();

        int personID = 0;
        String phone = "";
        String sql = "SELECT PersonID, LogonName, Password, PositionTitle FROM Logon WHERE LogonName = '" + userName + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                personID = rs.getInt("PersonID");

                String dbuserName = rs.getString("LogonName");

                String dbUserNameEncrypted = rs.getString("Password");
                String dbDesipheredPassword = decipher(dbUserNameEncrypted);

                if (userName.equalsIgnoreCase(dbuserName) && dbDesipheredPassword.equals(password)) {

                    String sql2 = "SELECT PersonID, PhonePrimary FROM Person WHERE PersonID = '" + personID + "';";

                    try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {
                        while (rs2.next()) {

                            int id = rs2.getInt("PersonID");
                            String dbPhone = rs2.getString("PhonePrimary");

                            if (personID == id) {

                                phone = dbPhone;

                                return phone;
                            }
                        }

                    } catch (Exception x) {
                        x.printStackTrace();
                    }

                }

            }

        } catch (Exception x) {
            x.printStackTrace();

        } finally {
            this.closeConnection();
        }

        return phone;

    }

    public String getTitel(String userName, String password) {

        this.openConnection();

        String title = "";
        int personID = 0;
        String sql = "SELECT PersonID, LogonName, Password, PositionTitle FROM Logon WHERE LogonName = '" + userName + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                personID = rs.getInt("PersonID");

                String dbuserName = rs.getString("LogonName");

                String dbUserNameEncrypted = rs.getString("Password");
                String dbDesipheredPassword = decipher(dbUserNameEncrypted);

                String dbTitle = rs.getString("PositionTitle");

                if (userName.equalsIgnoreCase(dbuserName) && dbDesipheredPassword.equals(password)) {

                    if (dbTitle.equals("Customer")) {
                        title = "Customer";
                    } else if (dbTitle.equals("Employee")) {
                        title = "Employee";
                    } else if (dbTitle.equals("Manager")) {
                        title = "Manager";
                    }

                    return title;
                }

            }

        } catch (Exception x) {
            x.printStackTrace();

        } finally {
            this.closeConnection();
        }

        return title;

    }

    
    public String decipher(String encryptedPassword) {

        //this is the deceiphered password
        String decryptedPassword = "";

        //this String holds the encrypted password 
        //substrings the distracter character
        String passwordWDistracter = encryptedPassword.substring(0, encryptedPassword.length() - 1);

        //this reverses the math operation
        String passwordSwapped = "";
        for (int i = passwordWDistracter.length() - 1; i >= 0; i--) {
            char character = passwordWDistracter.charAt(i);
            passwordSwapped += character;
        }

        //this reverses the math operation on the password    
        for (int i = 0; i < passwordSwapped.length(); i++) {
            char character = passwordSwapped.charAt(i);
            char reversedChar = (char) (character - 2);
            decryptedPassword += reversedChar;
        }

        return decryptedPassword;
    }

    /**
     * This method is called to add a customer.
     * @param answerTitle
     * @param answerFirstName
     * @param answerMiddileName
     * @param answerLastName
     * @param answerSuffix
     * @param answerAddress1
     * @param answerAddress2
     * @param answerAddress3
     * @param answerCity
     * @param answerZip
     * @param answerState
     * @param answerEmail
     * @param answerPhone1
     * @param answerPhone2
     * @param answerUserName
     * @param answerPassword
     * @param question1
     * @param question2
     * @param question3
     * @param question1Answer
     * @param question2Answer
     * @param question3Answer
     * @param customer
     * @param file
     * @param file1 
     */
    public void addCustomer(String answerTitle, String answerFirstName, String answerMiddileName,
            String answerLastName, String answerSuffix, String answerAddress1, String answerAddress2, String answerAddress3, String answerCity, String answerZip, String answerState, String answerEmail,
            String answerPhone1, String answerPhone2, String answerUserName, String answerPassword, int question1, int question2, int question3, String question1Answer, String question2Answer, String question3Answer, ArrayList<Customer> customer, FileInputStream file, File file1) {

        new Thread(() -> {
        this.openConnection();

        String finalTitle = "";
        if (answerTitle.isEmpty()) {
            finalTitle = "NULL";
        } else {
            finalTitle = answerTitle;
        }

        String finalMiddile = "";
        if (answerMiddileName.isEmpty()) {
            finalMiddile = "NULL";
        } else {
            finalMiddile = answerMiddileName;
        }

        String finalSufix = "";
        if (answerSuffix.isEmpty()) {
            finalSufix = "NULL";
        } else {
            finalSufix = answerSuffix;
        }

        String finalAddress2 = "";
        if (answerAddress2.isEmpty()) {
            finalAddress2 = "NULL";
        } else {
            finalAddress2 = answerAddress2;
        }

        String finalAddress3 = "";
        if (answerAddress3.isEmpty()) {
            finalAddress3 = "NULL";
        } else {
            finalAddress3 = answerAddress3;
        }

        String finalEmail = "";
        if (answerEmail.isEmpty()) {
            finalEmail = "NULL";
        } else {
            finalEmail = answerEmail;
        }

        String finalPhone1 = "";
        if (answerPhone1.isEmpty()) {
            finalPhone1 = "NULL";
        } else {
            finalPhone1 = answerPhone1;
        }

        String finalPhone2 = "";
        if (answerPhone2.isEmpty()) {
            finalPhone2 = "NULL";
        } else {
            finalPhone2 = answerPhone2;
        }

        FileInputStream file2 = null;
        if (file == null) {
            file2 = null;
        } else {
            file2 = file;
        }

        customer.clear();
        Customer customer1 = new Customer("Customer", finalTitle, answerFirstName, finalMiddile, answerLastName, finalSufix, answerAddress1, finalAddress2, finalAddress3, answerCity, answerZip, answerState, finalEmail, finalPhone1, finalPhone2, answerUserName, answerPassword, question1, question2, question3, question1Answer, question2Answer, question3Answer);
        customer.add(customer1);
        String sql = "INSERT INTO Person (Title, NameFirst, NameMiddle, NameLast, Suffix, Address1, Address2, Address3, City, Zipcode, State, Email, PhonePrimary, PhoneSecondary, Image, PersonDeleted) VALUES(" + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "0" + ");";

        try (PreparedStatement statement = this.conection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);) {

            //String sql = "INSERT INTO Person VALUES(" + "Default" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "0" + ");";
            if (finalTitle.equals("NULL")) {
                statement.setNull(1, Types.VARCHAR);
            } else {
                statement.setString(1, finalTitle);
            }
            if (answerFirstName.equals("NULL")) {
                statement.setNull(2, Types.VARCHAR);
            } else {
                statement.setString(2, answerFirstName);
            }
            if (finalMiddile.equals("NULL")) {
                statement.setNull(3, Types.VARCHAR);
            } else {
                statement.setString(3, finalMiddile);
            }
            if (answerLastName.equals("NULL")) {
                statement.setNull(4, Types.VARCHAR);
            } else {
                statement.setString(4, answerLastName);
            }
            if (finalSufix.equals("NULL")) {
                statement.setNull(5, Types.VARCHAR);
            } else {
                statement.setString(5, finalSufix);
            }
            if (answerAddress1.equals("NULL")) {
                statement.setNull(6, Types.VARCHAR);
            } else {
                statement.setString(6, answerAddress1);
            }
            if (finalAddress2.equals("NULL")) {
                statement.setNull(7, Types.VARCHAR);
            } else {
                statement.setString(7, finalAddress2);
            }
            if (finalAddress3.equals("NULL")) {
                statement.setNull(8, Types.VARCHAR);
            } else {
                statement.setString(8, finalAddress3);
            }
            if (answerCity.equals("NULL")) {
                statement.setNull(9, Types.VARCHAR);
            } else {
                statement.setString(9, answerCity);
            }
            if (answerZip.equals("NULL")) {
                statement.setNull(10, Types.VARCHAR);
            } else {
                statement.setString(10, answerZip);
            }
            if (answerState.equals("NULL")) {
                statement.setNull(11, Types.VARCHAR);
            } else {
                statement.setString(11, answerState);
            }
            if (finalEmail.equals("NULL")) {
                statement.setNull(12, Types.VARCHAR);
            } else {
                statement.setString(12, finalEmail);
            }
            if (finalPhone1.equals("NULL")) {
                statement.setNull(13, Types.VARCHAR);
            } else {
                statement.setString(13, finalPhone1);
            }
            if (finalPhone2.equals("NULL")) {
                statement.setNull(14, Types.VARCHAR);
            } else {
                statement.setString(14, finalPhone2);
            }

            if (file2 == null) {
                statement.setNull(15, Types.BLOB);
            } else {
//                    statement.setBinaryStream(15, file2, file1.length());
                byte[] bytes = Files.readAllBytes(file1.toPath());
                statement.setBytes(15, bytes);
            }

            statement.executeUpdate();

            int personId = -1;
            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    personId = rs.getInt(1);
                }
            }

            //String sql2 = "INSERT INTO Logon VALUES(" + "Default" + ", " + personId + "," + "'" + answerUserName + "'" + "," + "'" + answerPassword + "'" + "," + customer.get(0).q1 + "," + "'" + customer.get(0).q1A + "'" + "," + customer.get(0).q2 + "," + "'" + customer.get(0).q2A + "'" + "," + customer.get(0).q3 + "," + "'" + customer.get(0).q3A + "'" + "," + "'" + "Customer" + "'" + "," + "0" + "," + "0" + ");";
            String sql2 = "INSERT INTO Logon (PersonID, LogonName, Password, FirstChallengeQuestion, FirstChallengeAnswer, SecondChallengeQuestion, SecondChallengeAnswer, ThirdChallengeQuestion, ThirdChallengeAnswer, PositionTitle, AccountDisabled, AccountDeleted) VALUES(" + personId + "," + "'" + answerUserName + "'" + "," + "'" + answerPassword + "'" + "," + customer.get(0).q1 + "," + "'" + customer.get(0).q1A + "'" + "," + customer.get(0).q2 + "," + "'" + customer.get(0).q2A + "'" + "," + customer.get(0).q3 + "," + "'" + customer.get(0).q3A + "'" + "," + "'" + "Customer" + "'" + "," + "0" + "," + "0" + ");";

            try (Statement statement2 = this.conection.createStatement();) {

                statement2.executeUpdate(sql2);

            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

        if (file == null) {

        } else {
            try {
                file.close();
            } catch (Exception x) {
                x.printStackTrace();
            }
        }

        }).start();
    }

    public void getInfo(ArrayList<Item> items) {

        Thread thread = new Thread(() -> {
        this.openConnection();

        items.clear();

        String categoryName;
        String categoryDescription;
        String itemName;
        String itemDescription;
        int categoryID;
        double retailPrice;
        double cost;
        int quantity;
        int restockThreshold;
        byte[] imageData;
        int available;
        String sql = "SELECT * FROM Inventory join Categories on Inventory.CategoryID = Categories.CategoryID;";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {
                categoryName = rs.getString("CategoryName");
                categoryDescription = rs.getString("CategoryDescription");
                itemName = rs.getString("ItemName");
                itemDescription = rs.getString("ItemDescription");
                categoryID = rs.getInt("CategoryID");
                retailPrice = rs.getDouble("RetailPrice");
                cost = rs.getDouble("Cost");
                quantity = rs.getInt("Quantity");
                restockThreshold = rs.getInt("RestockThreshold");
                imageData = rs.getBytes("ItemImage");
                available = rs.getInt("Discontinued");

                Item item1 = new Item(categoryName, categoryDescription, itemName, itemDescription, categoryID, retailPrice, cost, quantity, restockThreshold, imageData, available);

                items.add(item1);
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

        });

        thread.start();

        try {
            thread.join();
        } catch (Exception x) {
            x.printStackTrace();
        }
    }

    public void getDiscount(JTextField t, JLabel l, ArrayList<Discount> discountList) {

        this.openConnection();

        int dbItemIDFinal = 0;
        boolean mached = false;
        boolean cart = false;
        int id = 0;

        int discountLevel = 0;
        String name = "";
        double discount = 0;
        LocalDate start = null;
        LocalDate end = null;

        String code = "";

        int discountType = 0;
        double discountDollar = 0;

        int discountDisabled = 0;
        String sql = "SELECT DiscountID, DiscountCode, DiscountLevel, InventoryID, DiscountPercentage, DiscountDollarAmount, DiscountType, StartDate, ExpirationDate, DiscountDisabled FROM Discounts;";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                int iddb = rs.getInt("DiscountID");
                String codedb = rs.getString("DiscountCode");
                int itemIDdb = rs.getInt("InventoryID");
                double percentdb = rs.getDouble("DiscountPercentage");
                int level = rs.getInt("DiscountLevel");
                int discountTypeDb = rs.getInt("DiscountType");
                double discountDollarDb = rs.getDouble("DiscountDollarAmount");

                LocalDate startdb = rs.getDate("StartDate").toLocalDate();
                LocalDate endDatedb = rs.getDate("ExpirationDate").toLocalDate();

                int discountDisabledDb = rs.getInt("DiscountDisabled");

                if (t.getText().equalsIgnoreCase(codedb)) {

                    code = codedb;
                    id = iddb;
                    discountLevel = level;
                    dbItemIDFinal = itemIDdb;
                    discount = percentdb;
                    cart = true;
                    mached = true;
                    start = startdb;
                    end = endDatedb;
                    discountType = discountTypeDb;
                    discountDollar = discountDollarDb;
                    discountDisabled = discountDisabledDb;
                }
            }

            if (cart == true) {

                String sql2 = "SELECT InventoryID, ItemName FROM Inventory;";

                try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {

                    while (rs2.next()) {
                        int dbItemID = rs2.getInt("InventoryID");
                        String dbName = rs2.getString("ItemName");

                        if (dbItemIDFinal == dbItemID) {

                            name = dbName;

                        }
                    }
                } catch (Exception x) {
                    x.printStackTrace();
                }

            }

            if (mached == false) {
                l.setText("Discount code was not found!");
            } else {
                l.setText("");
            }

            Discount discountO = new Discount(id, code, discountLevel, name, discount, start, end, discountType, discountDollar, discountDisabled);

            discountList.add(discountO);

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    public String getAddress(String userName, String password) {

        this.openConnection();

        int personID = 0;
        String address = "";
        String sql = "SELECT PersonID, LogonName, Password, PositionTitle FROM Logon WHERE LogonName = '" + userName + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                personID = rs.getInt("PersonID");

                String dbuserName = rs.getString("LogonName");

                String dbUserNameEncrypted = rs.getString("Password");
                String dbDesipheredPassword = decipher(dbUserNameEncrypted);

                if (userName.equalsIgnoreCase(dbuserName) && dbDesipheredPassword.equals(password)) {

                    String sql2 = "SELECT PersonID, Address1 FROM Person WHERE PersonID = '" + personID + "';";

                    try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {
                        while (rs2.next()) {

                            int id = rs2.getInt("PersonID");
                            String dbAddress = rs2.getString("Address1");

                            if (personID == id) {

                                address = dbAddress;

                                return address;
                            }
                        }

                    } catch (Exception x) {
                        x.printStackTrace();
                    }

                }

            }

        } catch (Exception x) {
            x.printStackTrace();

        } finally {
            this.closeConnection();
        }

        return address;

    }

    public String getCity(String userName, String password) {

        this.openConnection();

        int personID = 0;
        String city = "";
        String sql = "SELECT PersonID, LogonName, Password, PositionTitle FROM Logon WHERE LogonName = '" + userName + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                personID = rs.getInt("PersonID");

                String dbuserName = rs.getString("LogonName");

                String dbUserNameEncrypted = rs.getString("Password");
                String dbDesipheredPassword = decipher(dbUserNameEncrypted);

                if (userName.equalsIgnoreCase(dbuserName) && dbDesipheredPassword.equals(password)) {

                    String sql2 = "SELECT PersonID, City FROM Person WHERE PersonID = '" + personID + "';";

                    try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {

                        while (rs2.next()) {

                            int id = rs2.getInt("PersonID");
                            String dbCity = rs2.getString("City");

                            if (personID == id) {

                                city = dbCity;

                                return city;
                            }
                        }

                    } catch (Exception x) {
                        x.printStackTrace();
                    }

                }

            }

        } catch (Exception x) {
            x.printStackTrace();

        } finally {
            this.closeConnection();
        }

        return city;

    }

    public String getState(String userName, String password) {

        this.openConnection();

        int personID = 0;
        String state = "";
        String sql = "SELECT PersonID, LogonName, Password, PositionTitle FROM Logon WHERE LogonName = '" + userName + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                personID = rs.getInt("PersonID");

                String dbuserName = rs.getString("LogonName");

                String dbUserNameEncrypted = rs.getString("Password");
                String dbDesipheredPassword = decipher(dbUserNameEncrypted);

                if (userName.equalsIgnoreCase(dbuserName) && dbDesipheredPassword.equals(password)) {

                    String sql2 = "SELECT PersonID, State FROM Person WHERE PersonID = '" + personID + "';";

                    try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {
                        while (rs2.next()) {

                            int id = rs2.getInt("PersonID");
                            String dbState = rs2.getString("State");

                            if (personID == id) {

                                state = dbState;

                                return state;
                            }
                        }
                    } catch (Exception x) {
                        x.printStackTrace();
                    }

                }

            }

        } catch (Exception x) {
            x.printStackTrace();

        } finally {
            this.closeConnection();
        }

        return state;

    }

    public String getZip(String userName, String password) {

        this.openConnection();

        int personID = 0;
        String zip = "";
        String sql = "SELECT PersonID, LogonName, Password, PositionTitle FROM Logon WHERE LogonName = '" + userName + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                personID = rs.getInt("PersonID");

                String dbuserName = rs.getString("LogonName");

                String dbUserNameEncrypted = rs.getString("Password");
                String dbDesipheredPassword = decipher(dbUserNameEncrypted);

                if (userName.equalsIgnoreCase(dbuserName) && dbDesipheredPassword.equals(password)) {

                    String sql2 = "SELECT PersonID, Zipcode FROM Person WHERE PersonID = '" + personID + "';";

                    try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {

                        while (rs2.next()) {

                            int id = rs2.getInt("PersonID");
                            String dbZip = rs2.getString("Zipcode");

                            if (personID == id) {

                                zip = dbZip;

                                return zip;
                            }
                        }
                    } catch (Exception x) {
                        x.printStackTrace();
                    }

                }

            }

        } catch (Exception x) {
            x.printStackTrace();

        } finally {
            this.closeConnection();
        }

        return zip;

    }

    /**
     * This method is in charge.
     * @param items
     * @param itemsChosen
     * @param discounts
     * @param userName
     * @param ccNumber
     * @param expDate
     * @param ccv 
     */
    public void confirmPurchase(ArrayList<Item> items, ArrayList<ItemsChosen> itemsChosen, ArrayList<Discount> discounts, String userName, JTextField ccNumber, JTextField expDate, JTextField ccv) {

        this.openConnection();

        for (int i = 0; i < itemsChosen.size(); i++) {

            for (int k = 0; k < items.size(); k++) {

                if (items.get(k).itemName.equals(itemsChosen.get(i).name)) {
                    String sql = "UPDATE Inventory SET Quantity = '" + items.get(k).quantity + "' WHERE ItemName = '" + itemsChosen.get(i).name + "';";

                    try (PreparedStatement statement = this.conection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);) {

                        statement.executeUpdate();

                    } catch (Exception x) {
                        x.printStackTrace();
                    }

                }

            }

        }

        String sql2 = "SELECT PersonID, LogonName FROM Logon WHERE LogonName = '" + userName + "';";

        try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {

            int personID = 0;
            LocalDate now = LocalDate.now();
            int inventoryID = 0;

            while (rs2.next()) {

                int dbPersonID = rs2.getInt("PersonID");
                String dbLogonName = rs2.getString("LogonName");

                if (dbLogonName.equalsIgnoreCase(userName)) {
                    personID = dbPersonID;
                }
            }

            String sql = "INSERT INTO Orders (DiscountID, PersonID, EmployeeID, OrderDate, CC_Number, ExpDate, CCV) VALUES(" + "?" + ", " + "?" + ", " + "NULL" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ");";

            try (PreparedStatement statement = this.conection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);) {

                for (int j = 0; j < discounts.size(); j++) {
                    if (discounts.get(j).level == 0) {
                        statement.setInt(1, discounts.get(j).discountid);
                        break;
                    }
                }
                boolean noCart = false;
                for (int j = 0; j < discounts.size(); j++) {
                    if (discounts.get(j).level == 0) {
                        noCart = true;
                    }
                }
                if (noCart == false) {
                    statement.setNull(1, Types.INTEGER);
                }

                statement.setInt(2, personID);

                statement.setDate(3, java.sql.Date.valueOf(now));

                statement.setString(4, ccNumber.getText());

                statement.setString(5, expDate.getText());

                statement.setString(6, ccv.getText());

                statement.executeUpdate();

                for (int i = 0; i < itemsChosen.size(); i++) {

                    String sql4 = "SELECT InventoryID, ItemName FROM Inventory WHERE ItemName = '" + itemsChosen.get(i).name + "';";
                    Statement statement4 = conection.createStatement();

                    ResultSet rs4 = statement4.executeQuery(sql4);

                    while (rs4.next()) {

                        int dbInventoryID = rs4.getInt("InventoryID");
                        String dbItemName = rs4.getString("ItemName");

                        if (itemsChosen.get(i).name.equals(dbItemName)) {
                            inventoryID = dbInventoryID;
                        }
                    }

                    int orderID = -1;
                    try (ResultSet rs = statement.getGeneratedKeys()) {
                        if (rs.next()) {
                            orderID = rs.getInt(1);
                        }
                    }

                    String sql3 = "INSERT INTO OrderDetails (OrderID, InventoryID, DiscountID, Quantity) VALUES(" + orderID + ", " + "?" + ", " + "?" + ", " + "?" + ");";

                    try (PreparedStatement statement3 = this.conection.prepareStatement(sql3, Statement.RETURN_GENERATED_KEYS);) {

                        statement3.setInt(1, inventoryID);

                        boolean itemFound = false;
                        for (int j = 0; j < discounts.size(); j++) {
                            if (discounts.get(j).level == 1 && discounts.get(j).name.equals(itemsChosen.get(i).name)) {
                                statement3.setInt(2, discounts.get(j).discountid);
                                itemFound = true;
                                break;
                            }
                        }

                        if (itemFound == false) {
                            statement3.setNull(2, Types.INTEGER);
                        }

                        statement3.setInt(3, itemsChosen.get(i).ammount);

                        statement3.executeUpdate();

                    } catch (Exception x) {
                        x.printStackTrace();
                    }

                }

            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
//            System.out.println("Sql Wrong.");
        } finally {
            this.closeConnection();
        }

    }

    public void k(JTextField itemName, JTextField description, JRadioButton marvel, JRadioButton dc, JTextField retailPrice,
            JTextField cost, JTextField quantity, JTextField restockThreshHold, FileInputStream fileInput, File file) {

        this.openConnection();
        String sql3 = "INSERT INTO Inventory (ItemName, ItemDescription, CategoryID, RetailPrice, Cost, Quantity, RestockThreshold, ItemImage, Discontinued) VALUES(" + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "0" + ");";

        try (PreparedStatement statement3 = conection.prepareStatement(sql3);) {

            statement3.setString(1, itemName.getText());

            statement3.setString(2, description.getText());

            int c = 0;
            if (marvel.isSelected()) {
                c = 1;
            } else {
                c = 2;
            }
            statement3.setInt(3, c);

            double retail = Double.parseDouble(retailPrice.getText());
            statement3.setDouble(4, retail);

            double costPars = Double.parseDouble(cost.getText());
            statement3.setDouble(5, costPars);

            int quantityPars = Integer.parseInt(quantity.getText());
            statement3.setInt(6, quantityPars);

            int restockPars = Integer.parseInt(restockThreshHold.getText());
            statement3.setInt(7, restockPars);

//                 statement3.setBinaryStream(8, fileInput, file.length());
            byte[] bytes = Files.readAllBytes(file.toPath());
            statement3.setBytes(8, bytes);

            statement3.executeUpdate();

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    /**
     * This removes and item from the database.
     * @param name
     * @param des 
     */
    public void removeItem(String name, String des) {

        this.openConnection();

        int id = 0;
        String sql = "SELECT InventoryID FROM Inventory WHERE ItemName = '" + name + "' AND ItemDescription = '" + des + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {
                id = rs.getInt("InventoryID");
            }

            String sql3 = "UPDATE Inventory SET Discontinued = 1 WHERE InventoryID = ?;";

            try (PreparedStatement statement3 = conection.prepareStatement(sql3);) {
                statement3.setInt(1, id);

                statement3.executeUpdate();
            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    /**
     * This makes sure to update the item purchased.
     * @param updateList
     * @param itemName
     * @param itemDescritpion
     * @param marvel
     * @param dc
     * @param retailPrice
     * @param cost
     * @param quantity
     * @param restockThreshold
     * @param file
     * @param FileInput
     * @param yes
     * @param no 
     */
    public void updateItem(ArrayList<UpdateItem> updateList, JTextField itemName, JTextField itemDescritpion,
            JRadioButton marvel, JRadioButton dc, JTextField retailPrice, JTextField cost, JTextField quantity,
            JTextField restockThreshold, File file, FileInputStream FileInput, JRadioButton yes, JRadioButton no) {

        this.openConnection();

        int id = 0;

        String itemName2 = "";
        String itemDescription2 = "";
        int categoryID2 = 0;
        double retailPrice2 = 0;
        double cost2 = 0;
        int quantity2 = 0;
        int restockThreshold2 = 0;
        byte[] imageData2 = null;
        int available2 = 0;

        String sql = "SELECT InventoryID FROM Inventory WHERE ItemName = '" + updateList.get(0).name + "' AND ItemDescription = '" + updateList.get(0).des + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {
                id = rs.getInt("InventoryID");
            }

            String sql2 = "SELECT * FROM Inventory WHERE ItemName = '" + updateList.get(0).name + "' AND ItemDescription = '" + updateList.get(0).des + "';";

            try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {

                while (rs2.next()) {

                    itemName2 = rs2.getString("ItemName");
                    itemDescription2 = rs2.getString("ItemDescription");
                    categoryID2 = rs2.getInt("CategoryID");
                    retailPrice2 = rs2.getDouble("RetailPrice");
                    cost2 = rs2.getDouble("Cost");
                    quantity2 = rs2.getInt("Quantity");
                    restockThreshold2 = rs2.getInt("RestockThreshold");
                    imageData2 = rs2.getBytes("ItemImage");
                    available2 = rs2.getInt("Discontinued");
                }

            } catch (Exception x) {
                x.printStackTrace();
            }

            String sql3 = "UPDATE Inventory SET ItemName = ?, ItemDescription = ?, CategoryID = ?, RetailPrice = ?, Cost = ?, Quantity = ?, RestockThreshold = ?, ItemImage = ?, Discontinued = ? WHERE ItemName = '" + updateList.get(0).name + "' AND ItemDescription = '" + updateList.get(0).des + "';";

            try (PreparedStatement statement3 = conection.prepareStatement(sql3);) {

                if (itemName.getText().isEmpty()) {
                    statement3.setString(1, itemName2);
                } else {
                    statement3.setString(1, itemName.getText());
                }

                if (itemDescritpion.getText().isEmpty()) {
                    statement3.setString(2, itemDescription2);
                } else {
                    statement3.setString(2, itemDescritpion.getText());
                }

                if (marvel.isSelected()) {
                    statement3.setInt(3, 1);
                } else if (dc.isSelected()) {
                    statement3.setInt(3, 2);
                } else {
                    statement3.setInt(3, categoryID2);
                }

                double retail = 0;
                if (!retailPrice.getText().isEmpty()) {
                    retail = Double.parseDouble(retailPrice.getText());
                }
                if (retailPrice.getText().isEmpty()) {
                    statement3.setDouble(4, retailPrice2);
                } else {
                    statement3.setDouble(4, retail);
                }

                double costd = 0;
                if (!cost.getText().isEmpty()) {
                    costd = Double.parseDouble(cost.getText());
                }
                if (cost.getText().isEmpty()) {
                    statement3.setDouble(5, cost2);
                } else {
                    statement3.setDouble(5, costd);
                }

                int quantityi = 0;
                if (!quantity.getText().isEmpty()) {
                    quantityi = Integer.parseInt(quantity.getText());
                }
                if (quantity.getText().isEmpty()) {
                    statement3.setInt(6, quantity2);
                } else {
                    statement3.setInt(6, quantityi);
                }

                int restock = 0;
                if (!restockThreshold.getText().isEmpty()) {
                    restock = Integer.parseInt(restockThreshold.getText());
                }
                if (restockThreshold.getText().isEmpty()) {
                    statement3.setInt(7, restockThreshold2);
                } else {
                    statement3.setInt(7, restock);
                }

                //the file is the fileinput file1 is the file 
                File temFile = File.createTempFile("imge", ".tmp");

                try (FileOutputStream fos = new FileOutputStream(temFile)) {
                    fos.write(imageData2);
                }

                FileInputStream fileInput1 = new FileInputStream(temFile);

                if (FileInput == null) {
                    statement3.setBinaryStream(8, fileInput1, temFile.length());
                } else {
                    statement3.setBinaryStream(8, FileInput, file.length());
                }

                if (yes.isSelected()) {
                    statement3.setInt(9, 0);
                } else if (no.isSelected()) {
                    statement3.setInt(9, 1);
                } else {
                    statement3.setInt(9, available2);
                }

                statement3.executeUpdate();

            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    public void getInfoEmployees(ArrayList<EmployeeGet> employeeList) {

       Thread thread = new Thread(() -> {
        this.openConnection();

        employeeList.clear();

        String position;
        String title;
        String firstName;
        String middileName;
        String lastName;
        String suffix;

        String address1;
        String address2;
        String address3;
        String city;
        String zipCode;
        String state;
        String email;
        String phonePrimary;
        String phoneSecondary;
        byte[] image;
        int personDeleted;

        String userName;
        int accountDisabled;
        int accountDeleted;
        String sql = "SELECT * FROM Person JOIN Logon ON Person.PersonID = Logon.PersonID;";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                position = rs.getString("PositionTitle");
                title = rs.getString("Title");
                firstName = rs.getString("NameFirst");
                middileName = rs.getString("NameMiddle");
                lastName = rs.getString("NameLast");
                suffix = rs.getString("Suffix");

                address1 = rs.getString("Address1");
                address2 = rs.getString("Address2");
                address3 = rs.getString("Address3");
                city = rs.getString("City");
                zipCode = rs.getString("ZipCode");
                state = rs.getString("State");
                email = rs.getString("Email");
                phonePrimary = rs.getString("PhonePrimary");
                phoneSecondary = rs.getString("PhoneSecondary");

                image = rs.getBytes("Image");

                personDeleted = rs.getInt("PersonDeleted");
                userName = rs.getString("LogonName");
                accountDisabled = rs.getInt("AccountDisabled");
                accountDeleted = rs.getInt("AccountDeleted");

//                      if(position.equals("Employee") || position.equals("Manager")){
                EmployeeGet employee = new EmployeeGet(position, title, firstName, middileName, lastName, suffix, address1, address2, address3, city, zipCode, state, email, phonePrimary, phoneSecondary, image, personDeleted, userName, accountDisabled, accountDeleted);
                employeeList.add(employee);
//                      } 
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

        });

        thread.start();

        try {
            thread.join();
        } catch (Exception x) {
            x.printStackTrace();
        }
    }

    /**
     * When this method is called it makes sure to add an employee.
     * @param answerTitle
     * @param answerFirstName
     * @param answerMiddileName
     * @param answerLastName
     * @param answerSuffix
     * @param answerAddress1
     * @param answerAddress2
     * @param answerAddress3
     * @param answerCity
     * @param answerZip
     * @param answerState
     * @param answerEmail
     * @param answerPhone1
     * @param answerPhone2
     * @param answerUserName
     * @param answerPassword
     * @param question1
     * @param question2
     * @param question3
     * @param question1Answer
     * @param question2Answer
     * @param question3Answer
     * @param customer
     * @param file
     * @param file1
     * @param positionString 
     */
    public void addEmployee(String answerTitle, String answerFirstName, String answerMiddileName,
            String answerLastName, String answerSuffix, String answerAddress1, String answerAddress2, String answerAddress3, String answerCity, String answerZip, String answerState, String answerEmail,
            String answerPhone1, String answerPhone2, String answerUserName, String answerPassword, int question1, int question2, int question3, String question1Answer, String question2Answer, String question3Answer, ArrayList<Customer> customer, FileInputStream file, File file1, String positionString) {

     Thread thread = new Thread(() -> {
        this.openConnection();

        String finalTitle = "";
        if (answerTitle.isEmpty()) {
            finalTitle = "NULL";
        } else {
            finalTitle = answerTitle;
        }

        String finalMiddile = "";
        if (answerMiddileName.isEmpty()) {
            finalMiddile = "NULL";
        } else {
            finalMiddile = answerMiddileName;
        }

        String finalSufix = "";
        if (answerSuffix.isEmpty()) {
            finalSufix = "NULL";
        } else {
            finalSufix = answerSuffix;
        }

        String finalAddress2 = "";
        if (answerAddress2.isEmpty()) {
            finalAddress2 = "NULL";
        } else {
            finalAddress2 = answerAddress2;
        }

        String finalAddress3 = "";
        if (answerAddress3.isEmpty()) {
            finalAddress3 = "NULL";
        } else {
            finalAddress3 = answerAddress3;
        }

        String finalEmail = "";
        if (answerEmail.isEmpty()) {
            finalEmail = "NULL";
        } else {
            finalEmail = answerEmail;
        }

        String finalPhone1 = "";
        if (answerPhone1.isEmpty()) {
            finalPhone1 = "NULL";
        } else {
            finalPhone1 = answerPhone1;
        }

        String finalPhone2 = "";
        if (answerPhone2.isEmpty()) {
            finalPhone2 = "NULL";
        } else {
            finalPhone2 = answerPhone2;
        }

        FileInputStream file2 = null;
        if (file == null) {
            file2 = null;
        } else {
            file2 = file;
        }

        customer.clear();
        Customer customer1 = new Customer("Customer", finalTitle, answerFirstName, finalMiddile, answerLastName, finalSufix, answerAddress1, finalAddress2, finalAddress3, answerCity, answerZip, answerState, finalEmail, finalPhone1, finalPhone2, answerUserName, answerPassword, question1, question2, question3, question1Answer, question2Answer, question3Answer);
        customer.add(customer1);
        String sql = "INSERT INTO Person (Title, NameFirst, NameMiddle, NameLast, Suffix, Address1, Address2,  Address3, City, Zipcode, State, Email, PhonePrimary, PhoneSecondary, Image, PersonDeleted) VALUES(" + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "0" + ");";

        try (PreparedStatement statement = this.conection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);) {

            if (finalTitle.equals("NULL")) {
                statement.setNull(1, Types.VARCHAR);
            } else {
                statement.setString(1, finalTitle);
            }
            if (answerFirstName.equals("NULL")) {
                statement.setNull(2, Types.VARCHAR);
            } else {
                statement.setString(2, answerFirstName);
            }
            if (finalMiddile.equals("NULL")) {
                statement.setNull(3, Types.VARCHAR);
            } else {
                statement.setString(3, finalMiddile);
            }
            if (answerLastName.equals("NULL")) {
                statement.setNull(4, Types.VARCHAR);
            } else {
                statement.setString(4, answerLastName);
            }
            if (finalSufix.equals("NULL")) {
                statement.setNull(5, Types.VARCHAR);
            } else {
                statement.setString(5, finalSufix);
            }
            if (answerAddress1.equals("NULL")) {
                statement.setNull(6, Types.VARCHAR);
            } else {
                statement.setString(6, answerAddress1);
            }
            if (finalAddress2.equals("NULL")) {
                statement.setNull(7, Types.VARCHAR);
            } else {
                statement.setString(7, finalAddress2);
            }
            if (finalAddress3.equals("NULL")) {
                statement.setNull(8, Types.VARCHAR);
            } else {
                statement.setString(8, finalAddress3);
            }
            if (answerCity.equals("NULL")) {
                statement.setNull(9, Types.VARCHAR);
            } else {
                statement.setString(9, answerCity);
            }
            if (answerZip.equals("NULL")) {
                statement.setNull(10, Types.VARCHAR);
            } else {
                statement.setString(10, answerZip);
            }
            if (answerState.equals("NULL")) {
                statement.setNull(11, Types.VARCHAR);
            } else {
                statement.setString(11, answerState);
            }
            if (finalEmail.equals("NULL")) {
                statement.setNull(12, Types.VARCHAR);
            } else {
                statement.setString(12, finalEmail);
            }
            if (finalPhone1.equals("NULL")) {
                statement.setNull(13, Types.VARCHAR);
            } else {
                statement.setString(13, finalPhone1);
            }
            if (finalPhone2.equals("NULL")) {
                statement.setNull(14, Types.VARCHAR);
            } else {
                statement.setString(14, finalPhone2);
            }

            if (file2 == null) {
                statement.setNull(15, Types.BLOB);
            } else {
//                    statement.setBinaryStream(15, file2, file1.length());
                byte[] bytes = Files.readAllBytes(file1.toPath());
                statement.setBytes(15, bytes);
            }

            statement.executeUpdate();

            int personId = -1;
            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    personId = rs.getInt(1);
                }
            }

            String sql2 = "INSERT INTO Logon (PersonID, LogonName, Password, FirstChallengeQuestion, FirstChallengeAnswer, SecondChallengeQuestion, SecondChallengeAnswer, ThirdChallengeQuestion, ThirdChallengeAnswer, PositionTitle, AccountDisabled, AccountDeleted) VALUES(" + personId + "," + "'" + answerUserName + "'" + "," + "'" + answerPassword + "'" + "," + customer.get(0).q1 + "," + "'" + customer.get(0).q1A + "'" + "," + customer.get(0).q2 + "," + "'" + customer.get(0).q2A + "'" + "," + customer.get(0).q3 + "," + "'" + customer.get(0).q3A + "'" + "," + "'" + positionString + "'" + "," + "0" + "," + "0" + ");";

            try (Statement statement2 = this.conection.createStatement();) {

                statement2.executeUpdate(sql2);

            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

        if (file == null) {

        } else {
            try {
                file.close();
            } catch (Exception x) {
                x.printStackTrace();
            }
        }

        });
        
        thread.start();

        try {
            thread.join();
        } catch (Exception x) {
            x.printStackTrace();
        }
    }

    /**
     * Updates the employees information.
     * @param updateList
     * @param title
     * @param firstName
     * @param middileName
     * @param lastName
     * @param suffix
     * @param address1
     * @param address2
     * @param address3
     * @param file4
     * @param fileInput4
     * @param accountDisabledString
     * @param city
     * @param zipCode
     * @param statePlace
     * @param email
     * @param primaryPhone
     * @param secondaryPhone
     * @param yes
     * @param no 
     */
    public void updateEmployee(ArrayList<UpdateItem> updateList, TextField title, JTextField firstName, JTextField middileName, JTextField lastName, JTextField suffix,
            JTextField address1, JTextField address2, JTextField address3, File file4, FileInputStream fileInput4, String accountDisabledString, JTextField city,
            JTextField zipCode, JTextField statePlace, JTextField email, JTextField primaryPhone, JTextField secondaryPhone, JRadioButton yes, JRadioButton no) {

        this.openConnection();

        int id = 0;

        String titleDb = "";
        String firstNameDb = "";
        String middileNameDb = "";
        String lastNameDb = "";
        String suffixDb = "";
        String address1Db = "";
        String address2Db = "";
        String address3Db = "";
        String cityDb = "";
        String zipCodeDb = "";
        String statePlaceDb = "";
        String emailDb = "";
        String primaryPhoneDb = "";
        String secondaryPhoneDb = "";
        byte[] imageDb = null;
        int accountDisabledDb = 0;

        byte[] image = null;

        String sql = "SELECT * FROM Person join Logon on Person.PersonID = Logon.PersonID WHERE NameFirst = '" + updateList.get(0).name + "' AND LogonName = '" + updateList.get(0).des + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {
                id = rs.getInt("PersonID");

            }

            String sql2 = "SELECT * FROM Person join Logon on Person.PersonID = Logon.PersonID WHERE LogonName = '" + updateList.get(0).des + "';";

            try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {

                while (rs2.next()) {

                    titleDb = rs2.getString("Title");
                    firstNameDb = rs2.getString("NameFirst");
                    middileNameDb = rs2.getString("NameMiddle");
                    lastNameDb = rs2.getString("NameLast");
                    suffixDb = rs2.getString("Suffix");
                    address1Db = rs2.getString("Address1");
                    address2Db = rs2.getString("Address2");
                    address3Db = rs2.getString("Address3");
                    cityDb = rs2.getString("City");
                    zipCodeDb = rs2.getString("ZipCode");
                    statePlaceDb = rs2.getString("State");
                    emailDb = rs2.getString("Email");
                    primaryPhoneDb = rs2.getString("PhonePrimary");
                    secondaryPhoneDb = rs2.getString("PhoneSecondary");
                    imageDb = rs2.getBytes("Image");
                    accountDisabledDb = rs2.getInt("AccountDisabled");

                }

            } catch (Exception x) {
                x.printStackTrace();
            }

            String sql3 = "UPDATE Person SET Title = ?, NameFirst = ?, NameMiddle = ?, NameLast = ?, Suffix = ?, Address1 = ?, Address2 = ?, Address3 = ?, City = ?, ZipCode = ?, State = ?, Email = ?, PhonePrimary = ?, PhoneSecondary = ?, Image = ? WHERE PersonID = " + id + ";";

            try (PreparedStatement statement3 = conection.prepareStatement(sql3);) {

                if (title.getText().isEmpty()) {
                    statement3.setString(1, titleDb);
                } else {
                    statement3.setString(1, title.getText());
                }

                if (firstName.getText().isEmpty()) {
                    statement3.setString(2, firstNameDb);
                } else {
                    statement3.setString(2, firstName.getText());
                }

                if (middileName.getText().isEmpty()) {
                    statement3.setString(3, middileNameDb);
                } else {
                    statement3.setString(3, middileName.getText());
                }

                if (lastName.getText().isEmpty()) {
                    statement3.setString(4, lastNameDb);
                } else {
                    statement3.setString(4, lastName.getText());
                }

                if (suffix.getText().isEmpty()) {
                    statement3.setString(5, suffixDb);
                } else {
                    statement3.setString(5, suffix.getText());
                }

                if (address1.getText().isEmpty()) {
                    statement3.setString(6, address1Db);
                } else {
                    statement3.setString(6, address1.getText());
                }

                if (address2.getText().isEmpty()) {
                    statement3.setString(7, address2Db);
                } else {
                    statement3.setString(7, address2.getText());
                }

                if (address3.getText().isEmpty()) {
                    statement3.setString(8, address3Db);
                } else {
                    statement3.setString(8, address3.getText());
                }

                if (city.getText().isEmpty()) {
                    statement3.setString(9, cityDb);
                } else {
                    statement3.setString(9, city.getText());
                }

                if (zipCode.getText().isEmpty()) {
                    statement3.setString(10, zipCodeDb);
                } else {
                    statement3.setString(10, zipCode.getText());
                }

                if (statePlace.getText().isEmpty()) {
                    statement3.setString(11, statePlaceDb);
                } else {
                    statement3.setString(11, statePlace.getText());
                }

                if (email.getText().isEmpty()) {
                    statement3.setString(12, emailDb);
                } else {
                    statement3.setString(12, email.getText());
                }

                if (primaryPhone.getText().isEmpty()) {
                    statement3.setString(13, primaryPhoneDb);
                } else {
                    statement3.setString(13, primaryPhone.getText());
                }

                if (secondaryPhone.getText().isEmpty()) {
                    statement3.setString(14, secondaryPhoneDb);
                } else {
                    statement3.setString(14, secondaryPhone.getText());
                }

                //the file is the fileinput file1 is the file 
                File temFile = File.createTempFile("imge", ".tmp");

                if (imageDb != null) {
                    try (FileOutputStream fos = new FileOutputStream(temFile)) {
                        fos.write(imageDb);
                    }
                }

                FileInputStream fileInput1 = new FileInputStream(temFile);

                if (fileInput4 != null) {

                    statement3.setBinaryStream(15, fileInput4, file4.length());

                } else if (imageDb != null) {

                    statement3.setBinaryStream(15, fileInput1, temFile.length());

                } else {

                    statement3.setNull(15, Types.BLOB);

                }

                statement3.executeUpdate();

            } catch (Exception x) {
                x.printStackTrace();
            }

            String sql4 = "UPDATE Logon SET AccountDisabled = ? WHERE PersonID = ? AND LogonName = '" + updateList.get(0).des + "';";

            try (PreparedStatement statement4 = conection.prepareStatement(sql4);) {

                if (yes.isSelected() && accountDisabledString.equals("Yes")) {
                    statement4.setInt(1, 1);
                } else if (no.isSelected() && accountDisabledString.equals("No")) {
                    statement4.setInt(1, 0);
                } else {
                    statement4.setInt(1, accountDisabledDb);
                }

                statement4.setInt(2, id);

                statement4.executeUpdate();

            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    public void updateEmployee2(ArrayList<UpdateItem> updateList, TextField title, JTextField firstName, JTextField middileName, JTextField lastName, JTextField suffix,
            JTextField address1, JTextField address2, JTextField address3, File file4, FileInputStream fileInput4, String accountDisabledString, JTextField city,
            JTextField zipCode, JTextField statePlace, JTextField email, JTextField primaryPhone, JTextField secondaryPhone, JRadioButton yes, JRadioButton no, String updateEmployeePosition) {

        this.openConnection();

        int id = 0;

        String titleDb = "";
        String firstNameDb = "";
        String middileNameDb = "";
        String lastNameDb = "";
        String suffixDb = "";
        String address1Db = "";
        String address2Db = "";
        String address3Db = "";
        String cityDb = "";
        String zipCodeDb = "";
        String statePlaceDb = "";
        String emailDb = "";
        String primaryPhoneDb = "";
        String secondaryPhoneDb = "";
        byte[] imageDb = null;
        int accountDisabledDb = 0;

        byte[] image = null;

        String positionDb = "";

        String sql = "SELECT * FROM Person join Logon on Person.PersonID = Logon.PersonID WHERE NameFirst = '" + updateList.get(0).name + "' AND LogonName = '" + updateList.get(0).des + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {
                id = rs.getInt("PersonID");

            }

            String sql2 = "SELECT * FROM Person join Logon on Person.PersonID = Logon.PersonID WHERE LogonName = '" + updateList.get(0).des + "';";

            try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {

                while (rs2.next()) {

                    titleDb = rs2.getString("Title");
                    firstNameDb = rs2.getString("NameFirst");
                    middileNameDb = rs2.getString("NameMiddle");
                    lastNameDb = rs2.getString("NameLast");
                    suffixDb = rs2.getString("Suffix");
                    address1Db = rs2.getString("Address1");
                    address2Db = rs2.getString("Address2");
                    address3Db = rs2.getString("Address3");
                    cityDb = rs2.getString("City");
                    zipCodeDb = rs2.getString("ZipCode");
                    statePlaceDb = rs2.getString("State");
                    emailDb = rs2.getString("Email");
                    primaryPhoneDb = rs2.getString("PhonePrimary");
                    secondaryPhoneDb = rs2.getString("PhoneSecondary");
                    imageDb = rs2.getBytes("Image");
                    accountDisabledDb = rs2.getInt("AccountDisabled");
                    positionDb = rs2.getString("PositionTitle");

                }

            } catch (Exception x) {
                x.printStackTrace();
            }

            String sql3 = "UPDATE Person SET Title = ?, NameFirst = ?, NameMiddle = ?, NameLast = ?, Suffix = ?, Address1 = ?, Address2 = ?, Address3 = ?, City = ?, ZipCode = ?, State = ?, Email = ?, PhonePrimary = ?, PhoneSecondary = ?, Image = ? WHERE PersonID = " + id + ";";

            try (PreparedStatement statement3 = conection.prepareStatement(sql3);) {
                if (title.getText().isEmpty()) {
                    statement3.setString(1, titleDb);
                } else {
                    statement3.setString(1, title.getText());
                }

                if (firstName.getText().isEmpty()) {
                    statement3.setString(2, firstNameDb);
                } else {
                    statement3.setString(2, firstName.getText());
                }

                if (middileName.getText().isEmpty()) {
                    statement3.setString(3, middileNameDb);
                } else {
                    statement3.setString(3, middileName.getText());
                }

                if (lastName.getText().isEmpty()) {
                    statement3.setString(4, lastNameDb);
                } else {
                    statement3.setString(4, lastName.getText());
                }

                if (suffix.getText().isEmpty()) {
                    statement3.setString(5, suffixDb);
                } else {
                    statement3.setString(5, suffix.getText());
                }

                if (address1.getText().isEmpty()) {
                    statement3.setString(6, address1Db);
                } else {
                    statement3.setString(6, address1.getText());
                }

                if (address2.getText().isEmpty()) {
                    statement3.setString(7, address2Db);
                } else {
                    statement3.setString(7, address2.getText());
                }

                if (address3.getText().isEmpty()) {
                    statement3.setString(8, address3Db);
                } else {
                    statement3.setString(8, address3.getText());
                }

                if (city.getText().isEmpty()) {
                    statement3.setString(9, cityDb);
                } else {
                    statement3.setString(9, city.getText());
                }

                if (zipCode.getText().isEmpty()) {
                    statement3.setString(10, zipCodeDb);
                } else {
                    statement3.setString(10, zipCode.getText());
                }

                if (statePlace.getText().isEmpty()) {
                    statement3.setString(11, statePlaceDb);
                } else {
                    statement3.setString(11, statePlace.getText());
                }

                if (email.getText().isEmpty()) {
                    statement3.setString(12, emailDb);
                } else {
                    statement3.setString(12, email.getText());
                }

                if (primaryPhone.getText().isEmpty()) {
                    statement3.setString(13, primaryPhoneDb);
                } else {
                    statement3.setString(13, primaryPhone.getText());
                }

                if (secondaryPhone.getText().isEmpty()) {
                    statement3.setString(14, secondaryPhoneDb);
                } else {
                    statement3.setString(14, secondaryPhone.getText());
                }

                //the file is the fileinput file1 is the file 
                File temFile = File.createTempFile("imge", ".tmp");

                if (imageDb != null) {
                    try (FileOutputStream fos = new FileOutputStream(temFile)) {
                        fos.write(imageDb);
                    }
                }

                FileInputStream fileInput1 = new FileInputStream(temFile);

                if (fileInput4 != null) {

                    statement3.setBinaryStream(15, fileInput4, file4.length());

                } else if (imageDb != null) {

                    statement3.setBinaryStream(15, fileInput1, temFile.length());

                } else {

                    statement3.setNull(15, Types.BLOB);

                }

                statement3.executeUpdate();
            } catch (Exception x) {
                x.printStackTrace();
            }

            String sql4 = "UPDATE Logon SET AccountDisabled = ?, PositionTitle = ? WHERE PersonID = ? AND LogonName = '" + updateList.get(0).des + "';";

            try (PreparedStatement statement4 = conection.prepareStatement(sql4);) {
                if (yes.isSelected() && accountDisabledString.equals("Yes")) {
                    statement4.setInt(1, 1);
                } else if (no.isSelected() && accountDisabledString.equals("No")) {
                    statement4.setInt(1, 0);
                } else {
                    statement4.setInt(1, accountDisabledDb);
                }

                if (updateEmployeePosition.equals("")) {
                    statement4.setString(2, positionDb);
                } else if (updateEmployeePosition.equals("Employee")) {
                    statement4.setString(2, "Employee");
                } else if (updateEmployeePosition.equals("Manager")) {
                    statement4.setString(2, "Manager");
                }

                statement4.setInt(3, id);

                statement4.executeUpdate();
            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    /**
     * This method is called when need to remove an employee.
     * @param firstName
     * @param userName 
     */
    public void removeEmployee(String firstName, String userName) {

        this.openConnection();

        int id = 0;
        String sql = "SELECT * FROM Person JOIN Logon ON Person.PersonID = Logon.PersonID WHERE NameFirst = '" + firstName + "' AND LogonName = '" + userName + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {
                id = rs.getInt("PersonID");
            }

            String sql3 = "UPDATE Person SET PersonDeleted = 1 WHERE PersonID = ?;";

            try (PreparedStatement statement3 = conection.prepareStatement(sql3);) {
                statement3.setInt(1, id);
                statement3.executeUpdate();
            } catch (Exception x) {
                x.printStackTrace();
            }

            String sql4 = "UPDATE Logon SET AccountDeleted = 1 WHERE LogonName = ?;";

            try (PreparedStatement statement4 = conection.prepareStatement(sql4);) {
                statement4.setString(1, userName);
                statement4.executeUpdate();
            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    public void addCustomer(String answerTitle, String answerFirstName, String answerMiddileName,
            String answerLastName, String answerSuffix, String answerAddress1, String answerAddress2, String answerAddress3, String answerCity, String answerZip, String answerState, String answerEmail,
            String answerPhone1, String answerPhone2, String answerUserName, String answerPassword, int question1, int question2, int question3, String question1Answer, String question2Answer, String question3Answer, ArrayList<Customer> customer, FileInputStream file, File file1, String positionString) {

     Thread thread = new Thread(() -> {
        this.openConnection();

        String finalTitle = "";
        if (answerTitle.isEmpty()) {
            finalTitle = "NULL";
        } else {
            finalTitle = answerTitle;
        }

        String finalMiddile = "";
        if (answerMiddileName.isEmpty()) {
            finalMiddile = "NULL";
        } else {
            finalMiddile = answerMiddileName;
        }

        String finalSufix = "";
        if (answerSuffix.isEmpty()) {
            finalSufix = "NULL";
        } else {
            finalSufix = answerSuffix;
        }

        String finalAddress2 = "";
        if (answerAddress2.isEmpty()) {
            finalAddress2 = "NULL";
        } else {
            finalAddress2 = answerAddress2;
        }

        String finalAddress3 = "";
        if (answerAddress3.isEmpty()) {
            finalAddress3 = "NULL";
        } else {
            finalAddress3 = answerAddress3;
        }

        String finalEmail = "";
        if (answerEmail.isEmpty()) {
            finalEmail = "NULL";
        } else {
            finalEmail = answerEmail;
        }

        String finalPhone1 = "";
        if (answerPhone1.isEmpty()) {
            finalPhone1 = "NULL";
        } else {
            finalPhone1 = answerPhone1;
        }

        String finalPhone2 = "";
        if (answerPhone2.isEmpty()) {
            finalPhone2 = "NULL";
        } else {
            finalPhone2 = answerPhone2;
        }

        FileInputStream file2 = null;
        if (file == null) {
            file2 = null;
        } else {
            file2 = file;
        }

        customer.clear();
        Customer customer1 = new Customer("Customer", finalTitle, answerFirstName, finalMiddile, answerLastName, finalSufix, answerAddress1, finalAddress2, finalAddress3, answerCity, answerZip, answerState, finalEmail, finalPhone1, finalPhone2, answerUserName, answerPassword, question1, question2, question3, question1Answer, question2Answer, question3Answer);
        customer.add(customer1);
        String sql = "INSERT INTO Person (Title, NameFirst, NameMiddle, NameLast, Suffix, Address1, Address2,  Address3, City, Zipcode, State, Email, PhonePrimary, PhoneSecondary, Image, PersonDeleted) VALUES(" + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "?" + ", " + "0" + ");";

        try (PreparedStatement statement = this.conection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);) {

            if (finalTitle.equals("NULL")) {
                statement.setNull(1, Types.VARCHAR);
            } else {
                statement.setString(1, finalTitle);
            }
            if (answerFirstName.equals("NULL")) {
                statement.setNull(2, Types.VARCHAR);
            } else {
                statement.setString(2, answerFirstName);
            }
            if (finalMiddile.equals("NULL")) {
                statement.setNull(3, Types.VARCHAR);
            } else {
                statement.setString(3, finalMiddile);
            }
            if (answerLastName.equals("NULL")) {
                statement.setNull(4, Types.VARCHAR);
            } else {
                statement.setString(4, answerLastName);
            }
            if (finalSufix.equals("NULL")) {
                statement.setNull(5, Types.VARCHAR);
            } else {
                statement.setString(5, finalSufix);
            }
            if (answerAddress1.equals("NULL")) {
                statement.setNull(6, Types.VARCHAR);
            } else {
                statement.setString(6, answerAddress1);
            }
            if (finalAddress2.equals("NULL")) {
                statement.setNull(7, Types.VARCHAR);
            } else {
                statement.setString(7, finalAddress2);
            }
            if (finalAddress3.equals("NULL")) {
                statement.setNull(8, Types.VARCHAR);
            } else {
                statement.setString(8, finalAddress3);
            }
            if (answerCity.equals("NULL")) {
                statement.setNull(9, Types.VARCHAR);
            } else {
                statement.setString(9, answerCity);
            }
            if (answerZip.equals("NULL")) {
                statement.setNull(10, Types.VARCHAR);
            } else {
                statement.setString(10, answerZip);
            }
            if (answerState.equals("NULL")) {
                statement.setNull(11, Types.VARCHAR);
            } else {
                statement.setString(11, answerState);
            }
            if (finalEmail.equals("NULL")) {
                statement.setNull(12, Types.VARCHAR);
            } else {
                statement.setString(12, finalEmail);
            }
            if (finalPhone1.equals("NULL")) {
                statement.setNull(13, Types.VARCHAR);
            } else {
                statement.setString(13, finalPhone1);
            }
            if (finalPhone2.equals("NULL")) {
                statement.setNull(14, Types.VARCHAR);
            } else {
                statement.setString(14, finalPhone2);
            }

            if (file2 == null) {
                statement.setNull(15, Types.BLOB);
            } else {
//                    statement.setBinaryStream(15, file2, file1.length());
                byte[] bytes = Files.readAllBytes(file1.toPath());
                statement.setBytes(15, bytes);
            }

            statement.executeUpdate();

            int personId = -1;
            try (ResultSet rs = statement.getGeneratedKeys()) {
                if (rs.next()) {
                    personId = rs.getInt(1);
                }
            }

            String sql2 = "INSERT INTO Logon (PersonID, LogonName, Password, FirstChallengeQuestion, FirstChallengeAnswer, SecondChallengeQuestion, SecondChallengeAnswer, ThirdChallengeQuestion, ThirdChallengeAnswer, PositionTitle, AccountDisabled, AccountDeleted) VALUES(" + personId + "," + "'" + answerUserName + "'" + "," + "'" + answerPassword + "'" + "," + customer.get(0).q1 + "," + "'" + customer.get(0).q1A + "'" + "," + customer.get(0).q2 + "," + "'" + customer.get(0).q2A + "'" + "," + customer.get(0).q3 + "," + "'" + customer.get(0).q3A + "'" + "," + "'" + "Customer" + "'" + "," + "0" + "," + "0" + ");";

            try (Statement statement2 = this.conection.createStatement();) {
                statement2.executeUpdate(sql2);
            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

        if (file == null) {

        } else {
            try {
                file.close();
            } catch (Exception x) {
                x.printStackTrace();
            }
        }

        });
        
        thread.start();

        try {
            thread.join();
        } catch (Exception x) {
            x.printStackTrace();
        }
    }

    public void getInfoDiscounts(ArrayList<DiscountsGet> discountList) {

       Thread thread = new Thread(() -> {
        this.openConnection();

        discountList.clear();

        int discountid;
        String code;
        String codeDes;
        int level;
        int inventoryID;
        int discountType;
        double discountPercent;
        double discountDollar;
        LocalDate start;
        LocalDate end;
        int disabled;
        String sql = "SELECT * FROM Discounts";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                discountid = rs.getInt("DiscountID");
                code = rs.getString("DiscountCode");
                codeDes = rs.getString("Description");
                level = rs.getInt("DiscountLevel");
                inventoryID = rs.getInt("InventoryID");
                discountType = rs.getInt("DiscountType");
                discountPercent = rs.getDouble("DiscountPercentage");
                discountDollar = rs.getDouble("DiscountDollarAmount");
                start = rs.getDate("StartDate").toLocalDate();
                end = rs.getDate("ExpirationDate").toLocalDate();
                disabled = rs.getInt("DiscountDisabled");

                DiscountsGet discount1 = new DiscountsGet(discountid, code, codeDes, level, inventoryID, discountType, discountPercent, discountDollar, start, end, disabled);
                discountList.add(discount1);

            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

        });

        thread.start();

        try {
            thread.join();
        } catch (Exception x) {
            x.printStackTrace();
        }
    }

    /**
     * This changes the information for the discounts.
     * @param discountCode
     * @param description
     * @param discountLevel
     * @param discountTypeBool
     * @param itemNameString
     * @param itemDesString
     * @param discountPercentage
     * @param discountDollar
     * @param startDate
     * @param endDate
     * @param group
     * @param yes
     * @param no 
     */
    public void updateDiscount(JTextField discountCode, JTextField description, boolean discountLevel, boolean discountTypeBool, String itemNameString, String itemDesString, JTextField discountPercentage, JTextField discountDollar, JTextField startDate, JTextField endDate, ButtonGroup group, JRadioButton yes, JRadioButton no) {

        this.openConnection();

        String discountCodeFinal = discountCode.getText();

        String descriptionFinal = description.getText();

        int discountLevelFinal = 0;
        if (discountLevel == true) {
            discountLevelFinal = 0;
        } else {
            discountLevelFinal = 1;
        }

        int discountTypeBoolFinal = 0;
        if (yes.isSelected()) {
            discountTypeBoolFinal = 0;
        } else if (no.isSelected()) {
            discountTypeBoolFinal = 1;
        }

        String itemNameStringFinal = itemNameString;
        String itemDesStringFinal = itemDesString;

        int inventoryID = 0;
        try {
            if (discountLevelFinal == 0) {
                inventoryID = 0;
            } else {
                String sql = "SELECT InventoryID FROM Inventory WHERE ItemName = '" + itemNameStringFinal + "' AND ItemDescription = '" + itemDesStringFinal + "';";

                try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {
                    while (rs.next()) {
                        inventoryID = rs.getInt("InventoryID");
                        break;
                    }
                } catch (Exception x) {
                    x.printStackTrace();
                }

            }

        } catch (Exception x) {
            x.printStackTrace();
        }

        double discountPercentageFinal = 0;
        if (!discountPercentage.getText().isEmpty()) {
            double temp = Double.parseDouble(discountPercentage.getText());
            discountPercentageFinal = temp / 100;
        }

        double discountDollarFinal = 0;
        if (!discountDollar.getText().isEmpty()) {
            discountDollarFinal = Double.parseDouble(discountDollar.getText());
        }

        String date1 = startDate.getText();
        LocalDate startDateFinal = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        try {
            startDateFinal = LocalDate.parse(date1, formatter);
        } catch (Exception x) {
            x.printStackTrace();
        }

        String date2 = endDate.getText();
        LocalDate endDateFinal = null;
        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        try {
            endDateFinal = LocalDate.parse(date2, formatter2);
        } catch (Exception x) {
            x.printStackTrace();
        }

        String sql4 = "INSERT INTO Discounts (DiscountCode, Description, DiscountLevel, InventoryID, DiscountType, DiscountPercentage, DiscountDollarAmount,  StartDate, ExpirationDate, DiscountDisabled) VALUES (? , ? , ? , ? , ? , ? , ? , ? , ?, 0);";

        try (PreparedStatement statement4 = conection.prepareStatement(sql4);) {

            statement4.setString(1, discountCodeFinal);

            statement4.setString(2, descriptionFinal);

            statement4.setInt(3, discountLevelFinal);

            if (inventoryID == 0) {
                statement4.setNull(4, Types.INTEGER);
            } else {
                statement4.setInt(4, inventoryID);
            }

            statement4.setInt(5, discountTypeBoolFinal);

            if (discountPercentageFinal == 0) {
                statement4.setNull(6, Types.DOUBLE);
            } else {
                statement4.setDouble(6, discountPercentageFinal);
            }

            if (discountDollarFinal == 0) {
                statement4.setNull(7, Types.DOUBLE);
            } else {
                statement4.setDouble(7, discountDollarFinal);
            }

            if (startDateFinal == null) {
                statement4.setNull(8, Types.DATE);
            } else {
                statement4.setDate(8, java.sql.Date.valueOf(startDateFinal));
            }

            statement4.setDate(9, java.sql.Date.valueOf(endDateFinal));

            statement4.executeUpdate();

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }
        
        

    }

    /**
     * This updates the discount information in the database.
     * @param discountCode
     * @param description
     * @param discountLevel
     * @param discountTypeBool
     * @param itemNameString
     * @param itemDesString
     * @param discountPercentage
     * @param discountDollar
     * @param startDate
     * @param endDate
     * @param discountLevel2
     * @param discountTypeBool2
     * @param itemNameForUpdate
     * @param itemDesForItem
     * @param discountDisabled
     * @param group
     * @param group3
     * @param group2
     * @param yes
     * @param no
     * @param yes3
     * @param no3
     * @param yes2
     * @param no2
     * @param discountID 
     */
    public void updateDiscountInfo(JTextField discountCode, JTextField description, boolean discountLevel, boolean discountTypeBool, String itemNameString, String itemDesString, JTextField discountPercentage, JTextField discountDollar, JTextField startDate, JTextField endDate, boolean discountLevel2, boolean discountTypeBool2, String itemNameForUpdate, String itemDesForItem, boolean discountDisabled, ButtonGroup group, ButtonGroup group3, ButtonGroup group2,
            JRadioButton yes, JRadioButton no, JRadioButton yes3, JRadioButton no3, JRadioButton yes2, JRadioButton no2, int discountID) {

        this.openConnection();

        int discountIdDb = 0;
        String codeDb = "";
        String codeDesDb = "";
        int levelDb = 0;
        int inventoryIDDb = 0;
        int discountTypeDb = 0;
        double discountPercentDb = 0;
        double discountDollarDb = 0;
        LocalDate startDb = null;
        LocalDate endDb = null;
        int disabledDb = 0;

        String sql = "SELECT * FROM Discounts WHERE DiscountID = " + discountID + ";";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                discountIdDb = rs.getInt("DiscountID");
                codeDb = rs.getString("DiscountCode");
                codeDesDb = rs.getString("Description");
                levelDb = rs.getInt("DiscountLevel");
                inventoryIDDb = rs.getInt("InventoryID");
                discountTypeDb = rs.getInt("DiscountType");
                discountPercentDb = rs.getDouble("DiscountPercentage");
                discountDollarDb = rs.getDouble("DiscountDollarAmount");
                startDb = rs.getDate("StartDate").toLocalDate();
                endDb = rs.getDate("ExpirationDate").toLocalDate();
                disabledDb = rs.getInt("DiscountDisabled");

            }

        } catch (Exception x) {
            x.printStackTrace();
        }

        String discountCodeFinal = "";
        if (discountCode.getText().isEmpty()) {
            discountCodeFinal = codeDb;
        } else {
            discountCodeFinal = discountCode.getText();
        }

        String descriptionFinal = "";
        if (description.getText().isEmpty()) {
            descriptionFinal = codeDesDb;
        } else {
            descriptionFinal = description.getText();
        }

        int discountLevelFinal = 0;
        if (!yes3.isSelected() && !no3.isSelected()) {
            discountLevelFinal = levelDb;
        } else if (discountLevel2 == true) {
            discountLevelFinal = 0;
        } else if (discountLevel2 == false) {
            discountLevelFinal = 1;
        }

        int discountTypeBoolFinal = 0;
        if (!yes2.isSelected() && !no2.isSelected()) {
            discountTypeBoolFinal = discountTypeDb;
        } else if (discountTypeBool2 == true) {
            discountTypeBoolFinal = 0;
        } else if (discountTypeBool2 == false) {
            discountTypeBoolFinal = 1;
        }

        String itemNameStringFinal = itemNameString;
        String itemDesStringFinal = itemDesString;

        int inventoryID = 0;

        try {
            if (itemNameStringFinal.isEmpty()) {
                inventoryID = inventoryIDDb;
            } else {
                String sql2 = "SELECT InventoryID FROM Inventory WHERE ItemName = '" + itemNameStringFinal + "' AND ItemDescription = '" + itemDesStringFinal + "';";

                try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql2);) {
                    while (rs.next()) {
                        inventoryID = rs.getInt("InventoryID");
                    }
                } catch (Exception x) {
                    x.printStackTrace();
                }

            }

        } catch (Exception x) {
            x.printStackTrace();
        }

        double discountPercentageFinal = 0;
        if (discountPercentage.getText().isEmpty()) {
            discountPercentageFinal = discountPercentDb;
        } else {
            double temp = Double.parseDouble(discountPercentage.getText());
            discountPercentageFinal = temp / 100;
        }

        double discountDollarFinal = 0;
        if (discountDollar.getText().isEmpty()) {
            discountDollarFinal = discountDollarDb;
        } else {
            discountDollarFinal = Double.parseDouble(discountDollar.getText());
        }

        String date1 = startDate.getText();
        LocalDate startDateFinal = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        if (startDate.getText().isEmpty()) {
            startDateFinal = startDb;
        } else {
            try {
                startDateFinal = LocalDate.parse(date1, formatter);
            } catch (Exception x) {
                x.printStackTrace();
            }
        }

        String date2 = endDate.getText();
        LocalDate endDateFinal = null;
        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        if (endDate.getText().isEmpty()) {
            endDateFinal = endDb;
        } else {
            try {
                endDateFinal = LocalDate.parse(date2, formatter2);
            } catch (Exception x) {
                x.printStackTrace();
            }
        }

        int deactivated = 0;
        if (!yes.isSelected() && !no.isSelected()) {
            deactivated = disabledDb;
        } else if (discountDisabled == true) {
            deactivated = 1;
        } else if (discountDisabled == false) {
            deactivated = 0;
        }

        String sql4 = "UPDATE Discounts SET DiscountCode = ?, Description = ?, DiscountLevel = ?, InventoryID = ?, DiscountType = ?, DiscountPercentage = ?, DiscountDollarAmount = ?, StartDate = ?, ExpirationDate = ?, DiscountDisabled = ? WHERE DiscountID = " + discountID + ";";

        try (PreparedStatement statement4 = conection.prepareStatement(sql4);) {

            statement4.setString(1, discountCodeFinal);

            statement4.setString(2, descriptionFinal);

            statement4.setInt(3, discountLevelFinal);

            if (inventoryID == 0) {
                statement4.setNull(4, Types.INTEGER);
            } else {
                statement4.setInt(4, inventoryID);
            }

            statement4.setInt(5, discountTypeBoolFinal);

            statement4.setDouble(6, discountPercentageFinal);

            statement4.setDouble(7, discountDollarFinal);

            statement4.setDate(8, java.sql.Date.valueOf(startDateFinal));

            statement4.setDate(9, java.sql.Date.valueOf(endDateFinal));

            statement4.setInt(10, deactivated);

            statement4.executeUpdate();

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    /**
     * This removes a selected discount.
     * @param discountID 
     */
    public void removeDiscount(int discountID) {

        this.openConnection();

        int id = discountID;
        String sql3 = "UPDATE Discounts SET DiscountDisabled = 1 WHERE DiscountID = ?;";

        try (PreparedStatement statement3 = conection.prepareStatement(sql3);) {

            statement3.setInt(1, id);
            statement3.executeUpdate();

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    /**
     * This method gets the sales total.
     * @param salesTotal
     * @param start
     * @param end 
     */
    public void getSalesTotal(ArrayList<SalesTotal> salesTotal, LocalDate start, LocalDate end) {

        this.openConnection();

        salesTotal.clear();

        String itemName;
        double itemPrice;
        int restock;
        int discontinued;

        int amount = 0;

        double total;
        double tax = 0.0825;
        String sql = "SELECT OrderDetails.InventoryID, OrderDetails.DiscountID, Orders.DiscountID, OrderDetails.Quantity, Inventory.ItemName, Inventory.RetailPrice, Inventory.Quantity, Inventory.RestockThreshold, Inventory.Discontinued, \n"
                + "Discounts.DiscountID, Discounts.DiscountLevel, Discounts.DiscountType, Discounts.DiscountPercentage, Discounts.DiscountDollarAmount\n"
                + "FROM Inventory JOIN OrderDetails ON Inventory.InventoryID = OrderDetails.InventoryID LEFT JOIN Orders ON OrderDetails.OrderID = Orders.OrderID LEFT JOIN Discounts ON OrderDetails.DiscountID = Discounts.DiscountID\n"
                + "WHERE Orders.OrderDate BETWEEN '" + start + "' AND '" + end + "';";
        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                itemName = rs.getString("Inventory.ItemName");
                itemPrice = rs.getDouble("Inventory.RetailPrice");
                restock = rs.getInt("Inventory.RestockThreshold");
                discontinued = rs.getInt("Inventory.Discontinued");
                amount = rs.getInt("OrderDetails.Quantity");

                int q = rs.getInt("OrderDetails.Quantity");
                double price = itemPrice * q;

                int orderDetailsDiscountItem = rs.getInt("OrderDetails.DiscountID");
                int orderDiscountIDCart = rs.getInt("Orders.DiscountID");

                String sql3 = "SELECT * FROM Discounts WHERE DiscountID = " + orderDetailsDiscountItem + ";";

                //this is for the item discount.
                try (Statement statement3 = conection.createStatement(); ResultSet rs3 = statement3.executeQuery(sql3);) {

                    while (rs3.next()) {

                        //ItemDiscount
                        int itemDiscType = rs3.getInt("DiscountType");
                        if (itemDiscType == 0) {
                            double discountP = rs3.getDouble("DiscountPercentage");
                            double amountD = price * discountP;
                            price = price - amountD;
                        } else {
                            price = price - rs3.getDouble("DiscountDollarAmount");
                        }

                        break;
                    }

                } catch (Exception x) {
                    x.printStackTrace();
                }

                String sql4 = "SELECT * FROM Discounts WHERE DiscountID = " + orderDiscountIDCart + ";";

                //this is for the cart.
                try (Statement statement4 = conection.createStatement(); ResultSet rs4 = statement4.executeQuery(sql4);) {

                    while (rs4.next()) {

                        //ItemDiscount
                        int itemDiscType = rs4.getInt("DiscountType");
                        if (itemDiscType == 0) {
                            double discountP = rs4.getDouble("DiscountPercentage");
                            double amountD = price * discountP;
                            price = price - amountD;

                        } else {
                            price = price - rs4.getDouble("DiscountDollarAmount");
                        }

                        break;
                    }

                } catch (Exception x) {
                    x.printStackTrace();
                }
 
                double taxA = price * tax;

                price = price + taxA;

                SalesTotal sales = new SalesTotal(itemName, itemPrice, restock, discontinued, amount, price);
                salesTotal.add(sales);
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    /**
     * Gets the customers sales total.
     * @param customerSales
     * @param start
     * @param end
     * @param userNameReportCustomerChoose 
     */
    public void getCustomerSalesTotal(ArrayList<CustomerSalesTotal> customerSales, LocalDate start, LocalDate end, String userNameReportCustomerChoose) {

        this.openConnection();

        customerSales.clear();

        String itemName;
        double itemPrice;
        int restock;
        int discontinued;

        int amount = 0;

        double total;
        double tax = 0.0825;

        int id = 0;
        String sql2 = "SELECT PersonID FROM Logon WHERE LogonName = '" + userNameReportCustomerChoose + "';";

        try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {

            while (rs2.next()) {
                id = rs2.getInt("PersonID");
            }

            String sql = "SELECT Orders.PersonID, OrderDetails.InventoryID, OrderDetails.DiscountID, Orders.DiscountID, OrderDetails.Quantity, Inventory.ItemName, Inventory.RetailPrice, Inventory.Quantity, Inventory.RestockThreshold, Inventory.Discontinued, \n"
                    + "Discounts.DiscountID, Discounts.DiscountLevel, Discounts.DiscountType, Discounts.DiscountPercentage, Discounts.DiscountDollarAmount\n"
                    + "FROM Inventory JOIN OrderDetails ON Inventory.InventoryID = OrderDetails.InventoryID LEFT JOIN Orders ON OrderDetails.OrderID = Orders.OrderID LEFT JOIN Discounts ON OrderDetails.DiscountID = Discounts.DiscountID\n"
                    + "WHERE Orders.OrderDate BETWEEN '" + start + "' AND '" + end + "' AND " + "Orders.PersonID = " + id + ";";

            try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

                while (rs.next()) {

                    itemName = rs.getString("Inventory.ItemName");
                    itemPrice = rs.getDouble("Inventory.RetailPrice");
                    restock = rs.getInt("Inventory.RestockThreshold");
                    discontinued = rs.getInt("Inventory.Discontinued");
                    amount = rs.getInt("OrderDetails.Quantity");

                    int q = rs.getInt("OrderDetails.Quantity");
                    double price = itemPrice * q;

                    int orderDetailsDiscountItem = rs.getInt("OrderDetails.DiscountID");
                    int orderDiscountIDCart = rs.getInt("Orders.DiscountID");

                    String sql3 = "SELECT * FROM Discounts WHERE DiscountID = " + orderDetailsDiscountItem + ";";

                    //this is for the item discount.
                    try (Statement statement3 = conection.createStatement(); ResultSet rs3 = statement3.executeQuery(sql3);) {

                        while (rs3.next()) {

                            //ItemDiscount
                            int itemDiscType = rs3.getInt("DiscountType");
                            if (itemDiscType == 0) {
                                double discountP = rs3.getDouble("DiscountPercentage");
                                double amountD = price * discountP;
                                price = price - amountD;
                            } else {
                                price = price - rs3.getDouble("DiscountDollarAmount");
                            }

                            break;
                        }

                    } catch (Exception x) {
                        x.printStackTrace();
                    }

                    String sql4 = "SELECT * FROM Discounts WHERE DiscountID = " + orderDiscountIDCart + ";";

                    //this is for the cart.
                    try (Statement statement4 = conection.createStatement(); ResultSet rs4 = statement4.executeQuery(sql4);) {

                        while (rs4.next()) {

                            //ItemDiscount
                            int itemDiscType = rs4.getInt("DiscountType");
                            if (itemDiscType == 0) {
                                double discountP = rs4.getDouble("DiscountPercentage");
                                double amountD = price * discountP;
                                price = price - amountD;

                            } else {
                                price = price - rs4.getDouble("DiscountDollarAmount");
                            }

                            break;
                        }

                    } catch (Exception x) {
                        x.printStackTrace();
                    }

                    double taxA = price * tax;

                    price = price + taxA;

                    CustomerSalesTotal sales = new CustomerSalesTotal(itemName, itemPrice, restock, discontinued, amount, price);
                    customerSales.add(sales);
                }

            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    /**
     * This method gets the inventory information and places it in a array list.
     * @param inventoryList 
     */
    public void getInventory(ArrayList<Inventory> inventoryList) {

        this.openConnection();

        inventoryList.clear();

        String itemName;
        int category;
        double retailPrice;
        int quantity;
        int restock;
        int discontinued;

        String sql = "SELECT * FROM Inventory WHERE Discontinued = 0;";
        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                itemName = rs.getString("ItemName");
                category = rs.getInt("CategoryID");
                retailPrice = rs.getDouble("RetailPrice");
                quantity = rs.getInt("Quantity");
                restock = rs.getInt("RestockThreshold");
                discontinued = rs.getInt("Discontinued");

                Inventory inventory = new Inventory(itemName, category, retailPrice, quantity, restock, discontinued);
                inventoryList.add(inventory);

            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    public void getInventory2(ArrayList<Inventory> inventoryList) {

        this.openConnection();

        inventoryList.clear();

        String itemName;
        int category;
        double retailPrice;
        int quantity;
        int restock;
        int discontinued;

        String sql = "SELECT * FROM Inventory WHERE Quantity <= RestockThreshold;";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                itemName = rs.getString("ItemName");
                category = rs.getInt("CategoryID");
                retailPrice = rs.getDouble("RetailPrice");
                quantity = rs.getInt("Quantity");
                restock = rs.getInt("RestockThreshold");
                discontinued = rs.getInt("Discontinued");

                Inventory inventory = new Inventory(itemName, category, retailPrice, quantity, restock, discontinued);
                inventoryList.add(inventory);

            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    public void getInventory3(ArrayList<Inventory> inventoryList) {

        this.openConnection();

        inventoryList.clear();

        String itemName;
        int category;
        double retailPrice;
        int quantity;
        int restock;
        int discontinued;

        String sql = "SELECT * FROM Inventory;";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {

                itemName = rs.getString("ItemName");
                category = rs.getInt("CategoryID");
                retailPrice = rs.getDouble("RetailPrice");
                quantity = rs.getInt("Quantity");
                restock = rs.getInt("RestockThreshold");
                discontinued = rs.getInt("Discontinued");

                Inventory inventory = new Inventory(itemName, category, retailPrice, quantity, restock, discontinued);
                inventoryList.add(inventory);

            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    /**
     * This adds items to the wish list to the database. 
     * @param userName
     * @param itemName
     * @param itemDes 
     */
    public void addWishlist(String userName, String itemName, String itemDes) {

        this.openConnection();

        int personIdDb = 0;
        int itemIdDb = 0;

        String sql = "SELECT PersonID FROM Logon WHERE LogonName = '" + userName + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {
                personIdDb = rs.getInt("PersonID");
            }

            String sql2 = "SELECT InventoryID FROM Inventory WHERE ItemName = '" + itemName + "' AND " + "ItemDescription = '" + itemDes + "';";
            try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {

                while (rs2.next()) {
                    itemIdDb = rs2.getInt("InventoryID");
                }

            } catch (Exception x) {
                x.printStackTrace();
            }

            int count = 0;
            String sql4 = "SELECT InventoryID FROM Wishlist WHERE PersonId = " + personIdDb + " AND " + "InventoryID = " + itemIdDb;
            try (Statement statement4 = conection.createStatement(); ResultSet rs4 = statement4.executeQuery(sql4);) {

                while (rs4.next()) {
                    count++;
                }

                if (count <= 0) {

                    String sql3 = "INSERT INTO Wishlist VALUES (?, ?)";
                    try (PreparedStatement statement3 = conection.prepareStatement(sql3);) {

                        statement3.setInt(1, personIdDb);

                        statement3.setInt(2, itemIdDb);

                        statement3.executeUpdate();

                    } catch (Exception x) {
                        x.printStackTrace();
                    }

                }

            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    public void getWishlist(ArrayList<Wishlist> wishList, String userName) {

        this.openConnection();

        wishList.clear();

        int personIdDb = 0;

        String categoryName;
        String categoryDescription;
        String itemNameG;
        String itemDescription;
        int categoryID;
        double retailPrice;
        double cost;
        int quantity;
        int restockThreshold;
        byte[] imageData;
        int available;

        String sql = "SELECT PersonID FROM Logon WHERE LogonName = '" + userName + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {
                personIdDb = rs.getInt("PersonID");
            }

            String sql2 = "SELECT InventoryID FROM Wishlist WHERE PersonID = " + personIdDb + ";";
            try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {

                while (rs2.next()) {

                    int itemIdDb = rs2.getInt("InventoryID");

//                  System.out.println(itemIdDb);
//                  String sql3 = "SELECT * FROM Inventory WHERE InventoryID = " + itemIdDb + ";";
                    String sql3 = "SELECT * FROM Inventory join Categories on Inventory.CategoryID = Categories.CategoryID WHERE InventoryID = " + itemIdDb + ";";
                    try (Statement statement3 = conection.createStatement(); ResultSet rs3 = statement3.executeQuery(sql3);) {

                        while (rs3.next()) {

                            categoryName = rs3.getString("CategoryName");
                            categoryDescription = rs3.getString("CategoryDescription");
                            itemNameG = rs3.getString("ItemName");
                            itemDescription = rs3.getString("ItemDescription");
                            categoryID = rs3.getInt("CategoryID");
                            retailPrice = rs3.getDouble("RetailPrice");
                            cost = rs3.getDouble("Cost");
                            quantity = rs3.getInt("Quantity");
                            restockThreshold = rs3.getInt("RestockThreshold");
                            imageData = rs3.getBytes("ItemImage");
                            available = rs3.getInt("Discontinued");

                            Wishlist inventory = new Wishlist(categoryName, categoryDescription, itemNameG, itemDescription, categoryID, retailPrice, cost, quantity, restockThreshold, imageData, available);
                            wishList.add(inventory);

                        }

                    } catch (Exception x) {
                        x.printStackTrace();
                    }

                }

            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    /**
     * This method is in charge of removing items in the wishList.
     * @param userName
     * @param itemName
     * @param itemDes 
     */
    public void removeWishlistItem(String userName, String itemName, String itemDes) {

        this.openConnection();

        int personIdDb = 0;
        int itemIdDb = 0;

        String sql = "SELECT PersonID FROM Logon WHERE LogonName = '" + userName + "';";

        try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {

            while (rs.next()) {
                personIdDb = rs.getInt("PersonID");
            }

            String sql2 = "SELECT InventoryID FROM Inventory WHERE ItemName = '" + itemName + "' AND ItemDescription = '" + itemDes + "';";
            try (Statement statement2 = conection.createStatement(); ResultSet rs2 = statement2.executeQuery(sql2);) {

                while (rs2.next()) {
                    itemIdDb = rs2.getInt("InventoryID");
                }

            } catch (Exception x) {
                x.printStackTrace();
            }

//            System.out.println(personIdDb);
//            System.out.println(itemIdDb);
            String sql3 = "DELETE FROM Wishlist WHERE PersonID = ? AND InventoryID = ?";
            try (PreparedStatement statement3 = conection.prepareStatement(sql3);) {

                statement3.setInt(1, personIdDb);

                statement3.setInt(2, itemIdDb);

                statement3.executeUpdate();

            } catch (Exception x) {
                x.printStackTrace();
            }

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

    public void updateDiscountWish(JTextField discountCode, JTextField description, boolean discountLevel, boolean discountTypeBool, String itemNameString, String itemDesString, JTextField discountPercentage, JTextField discountDollar, JTextField startDate, JTextField endDate, ButtonGroup group, JRadioButton yes, JRadioButton no) {

        this.openConnection();

        String discountCodeFinal = discountCode.getText();

        String descriptionFinal = description.getText();

        int discountLevelFinal = 0;
//        if (discountLevel == true) {
//            discountLevelFinal = 0;
//        } else {
        discountLevelFinal = 1;
//        }

        int discountTypeBoolFinal = 0;
        if (yes.isSelected()) {
            discountTypeBoolFinal = 0;
        } else if (no.isSelected()) {
            discountTypeBoolFinal = 1;
        }

        String itemNameStringFinal = itemNameString;
        String itemDesStringFinal = itemDesString;

        int inventoryID = 0;
        try {
            if (discountLevelFinal == 0) {
                inventoryID = 0;
            } else {
                String sql = "SELECT InventoryID FROM Inventory WHERE ItemName = '" + itemNameStringFinal + "' AND ItemDescription = '" + itemDesStringFinal + "';";

                try (Statement statement = conection.createStatement(); ResultSet rs = statement.executeQuery(sql);) {
                    while (rs.next()) {
                        inventoryID = rs.getInt("InventoryID");
                        break;
                    }
                } catch (Exception x) {
                    x.printStackTrace();
                }

            }

        } catch (Exception x) {
            x.printStackTrace();
        }

        double discountPercentageFinal = 0;
        if (!discountPercentage.getText().isEmpty()) {
            double temp = Double.parseDouble(discountPercentage.getText());
            discountPercentageFinal = temp / 100;
        }

        double discountDollarFinal = 0;
        if (!discountDollar.getText().isEmpty()) {
            discountDollarFinal = Double.parseDouble(discountDollar.getText());
        }

        String date1 = startDate.getText();
        LocalDate startDateFinal = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        try {
            startDateFinal = LocalDate.parse(date1, formatter);
        } catch (Exception x) {
            x.printStackTrace();
        }

        String date2 = endDate.getText();
        LocalDate endDateFinal = null;
        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        try {
            endDateFinal = LocalDate.parse(date2, formatter2);
        } catch (Exception x) {
            x.printStackTrace();
        }

        String sql4 = "INSERT INTO Discounts (DiscountCode, Description, DiscountLevel, InventoryID, DiscountType, DiscountPercentage, DiscountDollarAmount,  StartDate, ExpirationDate, DiscountDisabled) VALUES (? , ? , ? , ? , ? , ? , ? , ? , ?, 0);";

        try (PreparedStatement statement4 = conection.prepareStatement(sql4);) {

            statement4.setString(1, discountCodeFinal);

            statement4.setString(2, descriptionFinal);

            statement4.setInt(3, discountLevelFinal);

            if (inventoryID == 0) {
                statement4.setNull(4, Types.INTEGER);
            } else {
                statement4.setInt(4, inventoryID);
            }

            statement4.setInt(5, discountTypeBoolFinal);

            if (discountPercentageFinal == 0) {
                statement4.setNull(6, Types.DOUBLE);
            } else {
                statement4.setDouble(6, discountPercentageFinal);
            }

            if (discountDollarFinal == 0) {
                statement4.setNull(7, Types.DOUBLE);
            } else {
                statement4.setDouble(7, discountDollarFinal);
            }

            if (startDateFinal == null) {
                statement4.setNull(8, Types.DATE);
            } else {
                statement4.setDate(8, java.sql.Date.valueOf(startDateFinal));
            }

            statement4.setDate(9, java.sql.Date.valueOf(endDateFinal));

            statement4.executeUpdate();

        } catch (Exception x) {
            x.printStackTrace();
        } finally {
            this.closeConnection();
        }

    }

}
