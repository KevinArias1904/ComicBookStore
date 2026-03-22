/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Admin
 */
public class ManagerView {

    ClsSQL sql = new ClsSQL();
    ClsValidation validate = new ClsValidation();
    clsHTML html = new clsHTML();

    String firstName = "";
    String lastName = "";
    String title = "";
    String userNameEntered = "";
    JFileChooser fileChooser = new JFileChooser();
    JFileChooser fileChooser2 = new JFileChooser();
    JFileChooser fileChooser3 = new JFileChooser();
    JFileChooser fileChooser4 = new JFileChooser();
    JFileChooser fileChooser5 = new JFileChooser();
    JFileChooser fileChooser6 = new JFileChooser();

    File file;
    FileInputStream fileInput;

    File file2;
    FileInputStream fileInput2;

    File file3;
    FileInputStream fileInput3;

    File file4;
    FileInputStream fileInput4;

    File file5;
    FileInputStream fileInput5;

    File file6;
    FileInputStream fileInput6;

    ArrayList<Item> items2 = new ArrayList<>();
    ArrayList<Item> items = new ArrayList<>();
    ArrayList<UpdateItem> updateList = new ArrayList<>();
    ArrayList<EmployeeGet> employeeList = new ArrayList<>();
    ArrayList<DiscountsGet> discountList2 = new ArrayList<>();
    ArrayList<SalesTotal> salesTotal = new ArrayList<>();
    ArrayList<CustomerSalesTotal> customerTotal = new ArrayList<>();
    ArrayList<Inventory> inventoryList = new ArrayList<>();
    ArrayList<Discount> discountList = new ArrayList<>();

    boolean itemNameBool;
    boolean itemDescritpionBool;
    boolean categoryBool;
    boolean retailBool;
    boolean costBool;
    boolean quantityBool;
    boolean restockBool;
    boolean imageBool;

    boolean itemNameBool2;
    boolean itemDescritpionBool2;
    boolean categoryBool2;
    boolean retailBool2;
    boolean costBool2;
    boolean quantityBool2;
    boolean restockBool2;
    boolean imageBool2;
    boolean availableBool;
    boolean positionBool;

    boolean itemNameBool3;
    boolean itemDescritpionBool3;
    boolean categoryBool3;
    boolean retailBool3;
    boolean costBool3;
    boolean quantityBool3;
    boolean restockBool3;
    boolean imageBool3;
    boolean availableBool3;
    boolean positionBool3;

    String positionString = "";

    ArrayList<Customer> customer = new ArrayList<>();

    boolean passwordVisible;

    boolean titleBool = true;
    boolean firstNameBool = false;
    boolean middileNameBool = true;
    boolean lastNameBool = true;
    boolean suffixBool = true;
    boolean address1Bool = false;
    boolean address2Bool = true;
    boolean address3Bool = true;
    boolean cityBool = false;
    boolean zipCodeBool = false;
    boolean statePlaceBool = false;
    boolean emailBool = true;
    boolean primaryPhoneBool = true;
    boolean secondaryPhoneBool = true;

    String answerTitle = "";
    String answerFirstName = "";
    String answerMiddileName = "";
    String answerLastName = "";
    String answerSuffix = "";
    String answerAddress1 = "";
    String answerAddress2 = "";
    String answerAddress3 = "";
    String answerCity = "";
    String answerZip = "";
    String answerState = "";
    String answerEmail = "";
    String answerPhone1 = "";
    String answerPhone2 = "";

    String answerUserName = "";
    String answerPassword = "";

    int question1 = 0;
    int question2 = 0;
    int question3 = 0;

    String question1Answer = "";
    String question2Answer = "";
    String question3Answer = "";

    JLabel firstNameCheck = new JLabel();
    JLabel middileNameCheck = new JLabel();
    JLabel lastNameCheck = new JLabel();
    JLabel titleCheck = new JLabel();
    JLabel suffixCheck = new JLabel();
    JLabel addressCheck2 = new JLabel();
    JLabel addressCheck3 = new JLabel();
    JLabel enailCheck = new JLabel();
    JLabel phoneCheck1 = new JLabel();
    JLabel phoneCheck2 = new JLabel();
    JLabel addressCheck = new JLabel();
    JLabel cityCheck = new JLabel();
    JLabel zipCodeCheck = new JLabel();
    JLabel stateCheck = new JLabel();

    JLabel userNamePasswordCheck;
    JLabel passwordCheckNew;

    JLabel wrong;

    JLabel pfpImage = new JLabel();

    ClsValidation validation = new ClsValidation();

    boolean passwordVisible2;

    boolean titleBool2 = true;
    boolean firstNameBool2 = false;
    boolean middileNameBool2 = true;
    boolean lastNameBool2 = true;
    boolean suffixBool2 = true;
    boolean address1Bool2 = false;
    boolean address2Bool2 = true;
    boolean address3Bool2 = true;
    boolean cityBool2 = false;
    boolean zipCodeBool2 = false;
    boolean statePlaceBool2 = false;
    boolean emailBool2 = true;
    boolean primaryPhoneBool2 = true;
    boolean secondaryPhoneBool2 = true;

    String answerTitle2 = "";
    String answerFirstName2 = "";
    String answerMiddileName2 = "";
    String answerLastName2 = "";
    String answerSuffix2 = "";
    String answerAddress12 = "";
    String answerAddress22 = "";
    String answerAddress32 = "";
    String answerCity2 = "";
    String answerZip2 = "";
    String answerState2 = "";
    String answerEmail2 = "";
    String answerPhone12 = "";
    String answerPhone22 = "";

    String answerUserName2 = "";
    String answerPassword2 = "";

    int question12 = 0;
    int question22 = 0;
    int question32 = 0;

    String question1Answer2 = "";
    String question2Answer2 = "";
    String question3Answer2 = "";

    JLabel firstNameCheck2 = new JLabel();
    JLabel middileNameCheck2 = new JLabel();
    JLabel lastNameCheck2 = new JLabel();
    JLabel titleCheck2 = new JLabel();
    JLabel suffixCheck2 = new JLabel();
    JLabel addressCheck22 = new JLabel();
    JLabel addressCheck32 = new JLabel();
    JLabel enailCheck2 = new JLabel();
    JLabel phoneCheck12 = new JLabel();
    JLabel phoneCheck22 = new JLabel();
    JLabel cityCheck22 = new JLabel();
    JLabel zipCodeCheck22 = new JLabel();
    JLabel stateCheck22 = new JLabel();

    JLabel userNamePasswordCheck2;
    JLabel passwordCheckNew2;

    JLabel wrong2;

    JLabel pfpImage2 = new JLabel();

    String accountDisabledString = "";
    boolean accountDisabledBool;

    boolean passwordVisible3;

    boolean titleBool3 = true;
    boolean firstNameBool3 = false;
    boolean middileNameBool3 = true;
    boolean lastNameBool3 = true;
    boolean suffixBool3 = true;
    boolean address1Bool3 = false;
    boolean address2Bool3 = true;
    boolean address3Bool3 = true;
    boolean cityBool3 = false;
    boolean zipCodeBool3 = false;
    boolean statePlaceBool3 = false;
    boolean emailBool3 = true;
    boolean primaryPhoneBool3 = true;
    boolean secondaryPhoneBool3 = true;

    String answerTitle3 = "";
    String answerFirstName3 = "";
    String answerMiddileName3 = "";
    String answerLastName3 = "";
    String answerSuffix3 = "";
    String answerAddress13 = "";
    String answerAddress23 = "";
    String answerAddress33 = "";
    String answerCity3 = "";
    String answerZip3 = "";
    String answerState3 = "";
    String answerEmail3 = "";
    String answerPhone13 = "";
    String answerPhone23 = "";

    String answerUserName3 = "";
    String answerPassword3 = "";

    int question13 = 0;
    int question23 = 0;
    int question33 = 0;

    String question1Answer3 = "";
    String question2Answer3 = "";
    String question3Answer3 = "";

    JLabel firstNameCheck3 = new JLabel();
    JLabel middileNameCheck3 = new JLabel();
    JLabel lastNameCheck3 = new JLabel();
    JLabel titleCheck3 = new JLabel();
    JLabel suffixCheck3 = new JLabel();
    JLabel addressCheck23 = new JLabel();
    JLabel addressCheck33 = new JLabel();
    JLabel enailCheck3 = new JLabel();
    JLabel phoneCheck13 = new JLabel();
    JLabel phoneCheck23 = new JLabel();
    JLabel cityCheck3 = new JLabel();
    JLabel zipCodeCheck23 = new JLabel();
    JLabel stateCheck23 = new JLabel();

    JLabel userNamePasswordCheck3;
    JLabel passwordCheckNew3;

    JLabel wrong3;

    JLabel pfpImage3 = new JLabel();

    String accountDisabledString3 = "";
    boolean accountDisabledBool3;

    boolean passwordVisible4;

    boolean titleBool4 = true;
    boolean firstNameBool4 = false;
    boolean middileNameBool4 = true;
    boolean lastNameBool4 = true;
    boolean suffixBool4 = true;
    boolean address1Bool4 = false;
    boolean address2Bool4 = true;
    boolean address3Bool4 = true;
    boolean cityBool4 = false;
    boolean zipCodeBool4 = false;
    boolean statePlaceBool4 = false;
    boolean emailBool4 = true;
    boolean primaryPhoneBool4 = true;
    boolean secondaryPhoneBool4 = true;

    String answerTitle4 = "";
    String answerFirstName4 = "";
    String answerMiddileName4 = "";
    String answerLastName4 = "";
    String answerSuffix4 = "";
    String answerAddress14 = "";
    String answerAddress24 = "";
    String answerAddress34 = "";
    String answerCity4 = "";
    String answerZip4 = "";
    String answerState4 = "";
    String answerEmail4 = "";
    String answerPhone14 = "";
    String answerPhone24 = "";

    String answerUserName4 = "";
    String answerPassword4 = "";

    int question14 = 0;
    int question24 = 0;
    int question34 = 0;

    String question1Answer4 = "";
    String question2Answer4 = "";
    String question3Answer4 = "";

    JLabel firstNameCheck4 = new JLabel();
    JLabel middileNameCheck4 = new JLabel();
    JLabel lastNameCheck4 = new JLabel();
    JLabel titleCheck4 = new JLabel();
    JLabel suffixCheck4 = new JLabel();
    JLabel addressCheck24 = new JLabel();
    JLabel addressCheck34 = new JLabel();
    JLabel enailCheck4 = new JLabel();
    JLabel phoneCheck14 = new JLabel();
    JLabel phoneCheck24 = new JLabel();
    JLabel addressCheck4 = new JLabel();
    JLabel cityCheck4 = new JLabel();
    JLabel zipCodeCheck4 = new JLabel();
    JLabel stateCheck4 = new JLabel();

    JLabel userNamePasswordCheck4;
    JLabel passwordCheckNew4;

    JLabel wrong4;

    JLabel pfpImage4 = new JLabel();

    String accountDisabledString4 = "";
    boolean accountDisabledBool4;

    ArrayList<Wishlist> wishListItems = new ArrayList<>();

    /**
     * This is the constructor that is called when a employee is logged in.
     * Witch then the information to be displayed will be added.
     * @param state 
     */
    public ManagerView(ClassStates state) {

        state.loginButton.addActionListener((e -> {

            firstName = "";
            lastName = "";
            title = "";
            userNameEntered = "";

            state.firstname = "";
            state.lastName = "";
            state.title = "";

            state.loginValid = sql.loginButtonValid(state.userNameEntered, state.passwrodEntered);

            if (state.loginValid == true) {

                state.title = sql.getTitel(state.userNameEntered, state.passwrodEntered);

                if (state.title.equals("Employee") || state.title.equals("Manager")) {

                    sql.getInfo(items);
                    sql.getInfo(items2);
                    sql.getInfoEmployees(employeeList);
                    sql.getInfoDiscounts(discountList2);

                    state.firstname = sql.getNameFirst(state.userNameEntered, state.passwrodEntered);
                    state.lastName = sql.getNameLast(state.userNameEntered, state.passwrodEntered);

                    state.userName.setText("");
                    state.password.setText("");
                    state.wrong.setText("");

                    firstName = state.firstname;
                    lastName = state.lastName;
                    title = state.title;
                    userNameEntered = state.userNameEntered;

                    managerPanel(state);

                }

            } else {
                state.wrong.setText("UserName or Password was wrong try agian.");
            }

        }));

    }

    /**
     * This method will display the main panel witch will show the buttons that.
     * Will be able to click in order to change or manage panels.
     * The manager will be able to manage employees, discounts and customers.
     * @param state 
     */
    public void managerPanel(ClassStates state) {

        Label title2 = new Label("Management");

        //This is where the panel items be
        Button logout = new Button("Log Out");

        Button manageItems = new Button("Manage Items");
        Button manageEmployees = new Button("Manage Employees");
        Button manageCustomers = new Button("Manage Customers");
        Button manageDiscounts = new Button("Manage Discounts");
        Button reports = new Button("Reports");

        Button pos = new Button("POS");
        Button help = new Button("Help");
        Button manageWishlist = new Button("Manage Wishlist");

        if (title.equals("Employee")) {
            manageItems.setVisible(false);
            manageEmployees.setVisible(false);
            manageCustomers.setVisible(false);
            manageDiscounts.setVisible(false);
            reports.setVisible(false);
            pos.setVisible(true);
            manageWishlist.setVisible(false);
        } else {
            manageItems.setVisible(true);
            manageEmployees.setVisible(true);
            manageCustomers.setVisible(true);
            manageDiscounts.setVisible(true);
            reports.setVisible(true);
            pos.setVisible(true);
            manageWishlist.setVisible(true);
        }

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        JPanel itemsPanel2 = new JPanel();
        itemsPanel2.setLayout(new BoxLayout(itemsPanel2, BoxLayout.Y_AXIS));
        JScrollPane mainScroll2 = new JScrollPane(itemsPanel2);
        mainScroll2.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        manageWishlist.setBounds(20, 480, 215, 40);

        //this is the items info
        logout.setBounds(20, 620, 120, 40);
        help.setBounds(850, 600, 150, 60);
        mainScroll.setBounds(670, 65, 380, 500);
        mainScroll2.setBounds(280, 65, 380, 500);
        manageItems.setBounds(20, 20, 200, 40);
        manageEmployees.setBounds(20, 90, 215, 40);
        manageCustomers.setBounds(20, 165, 215, 40);
        manageDiscounts.setBounds(20, 250, 215, 40);
        title2.setBounds(500, 20, 200, 30);
        reports.setBounds(20, 320, 215, 40);
        pos.setBounds(20, 410, 215, 40);

        //the items added to the panel    
        state.managerPanel.add(logout);
        state.managerPanel.add(mainScroll);
        state.managerPanel.add(mainScroll2);
        state.managerPanel.add(manageItems);
        state.managerPanel.add(manageEmployees);
        state.managerPanel.add(manageCustomers);
        state.managerPanel.add(manageDiscounts);
        state.managerPanel.add(title2);
        state.managerPanel.add(help);
        state.managerPanel.add(reports);
        state.managerPanel.add(pos);
        state.managerPanel.add(manageWishlist);

        //adding the items to the scrollbar
        for (int i = 0; i < items2.size(); i++) {

            if (items2.get(i).available == 0) {
                itemsPanel.add(makeItem(items2.get(i).categoryName, items2.get(i).categoryDescription, items2.get(i).itemName, items2.get(i).itemDescription, items2.get(i).retailPrice, items2.get(i).quantity, items2.get(i).image, state, items2.get(i).restockThreshold));
                mainScroll.revalidate();
                mainScroll.repaint();
            }

        }
        mainScroll.revalidate();
        mainScroll.repaint();

        //adding the items to the scrollbar
        for (int i = 0; i < employeeList.size(); i++) {

            if (employeeList.get(i).position.equals("Manager") || employeeList.get(i).position.equals("Employee")) {
                itemsPanel2.add(makeEmployee(employeeList.get(i).position, employeeList.get(i).title, employeeList.get(i).firstName, employeeList.get(i).middileName, employeeList.get(i).lastName, employeeList.get(i).suffix, employeeList.get(i).address1, employeeList.get(i).address2, employeeList.get(i).address3, employeeList.get(i).city, employeeList.get(i).zipCode,
                        employeeList.get(i).state, employeeList.get(i).email, employeeList.get(i).phonePrimary, employeeList.get(i).phoneSecondary, employeeList.get(i).image, employeeList.get(i).personDeleted, employeeList.get(i).userName, employeeList.get(i).accountDisabled, employeeList.get(i).accountDeleted, state));
                mainScroll2.revalidate();
                mainScroll2.repaint();
            }

        }

        mainScroll2.revalidate();
        mainScroll2.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {

            //remove items
            //clear array lists
            state.userNameEntered = "";
            state.passwrodEntered = "";
            userNameEntered = "";

            state.managerPanel.removeAll();
            state.change("main");

        }));

        manageItems.addActionListener((e -> {

            state.managerPanel.removeAll();
            manageItems(state);

        }));

        manageEmployees.addActionListener((e -> {

            state.managerPanel.removeAll();
            manageEmployees(state);

        }));

        manageCustomers.addActionListener((e -> {

            state.managerPanel.removeAll();
            manageCustomer(state);

        }));

        manageDiscounts.addActionListener((e -> {

            state.managerPanel.removeAll();
            manageDiscounts(state);

        }));

        reports.addActionListener((e -> {

            state.managerPanel.removeAll();
            reportsPanel(state);

        }));

        pos.addActionListener((e -> {

            state.managerPanel.removeAll();
            posCustomerChoos(state);

        }));

        manageWishlist.addActionListener((e -> {
            state.managerPanel.removeAll();
            manageWishlist(state);
        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/ManagerView.pdf");
        }));

        state.change("manager");

    }

    /**
     * This panel is called when manager needs to manage a customers wish list.
     * A list of customers will show up and the manager will need to pick a customer.
     * @param state 
     */
    public void manageWishlist(ClassStates state) {
//      customer

        Button back = new Button("Back");
        Label title = new Label("Choose Customer");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //adding the items to the scrollbar
        for (int i = 0; i < employeeList.size(); i++) {

            if ((employeeList.get(i).position.equals("Customer"))) {
                itemsPanel.add(makeCustomerWishlist(employeeList.get(i).position, employeeList.get(i).title, employeeList.get(i).firstName, employeeList.get(i).middileName, employeeList.get(i).lastName, employeeList.get(i).suffix, employeeList.get(i).address1, employeeList.get(i).address2, employeeList.get(i).address3, employeeList.get(i).city, employeeList.get(i).zipCode,
                        employeeList.get(i).state, employeeList.get(i).email, employeeList.get(i).phonePrimary, employeeList.get(i).phoneSecondary, employeeList.get(i).image, employeeList.get(i).personDeleted, employeeList.get(i).userName, employeeList.get(i).accountDisabled, employeeList.get(i).accountDeleted, state));
                mainScroll.revalidate();
                mainScroll.repaint();
            }

        }

        mainScroll.revalidate();
        mainScroll.repaint();

        back.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(150, 90, 820, 500);
        title.setBounds(450, 20, 250, 30);

        state.manageWishlistPerson.add(title);
        state.manageWishlistPerson.add(mainScroll);
        state.manageWishlistPerson.add(back);

        back.addActionListener((e -> {
            state.manageWishlistPerson.removeAll();
            managerPanel(state);
        }));

        state.change("wishlistChoosePerson");

    }

    String userNameCustomerChooseWishlist = "";

    public JPanel makeCustomerWishlist(String position, String title, String firstName, String middileName, String lastName, String suffix, String address1, String address2, String address3, String city, String zipCode,
            String state, String email, String phonePrimary, String phoneSecondary, byte[] image, int personDeleted, String userName, int accountDisabled, int accountDeleted, ClassStates states) {

//        String color = "";
        String accountDisabledS = "";
        String accountDeletedS = "";

        if (accountDisabled == 1) {
            accountDisabledS = "Yes";
//           color = "#C23E34";
        }

        if (accountDeleted == 1) {
            accountDeletedS = "Yes";
//           color = "#C23E34";
        }

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel imageLabel = new JLabel();
        BufferedImage img = null;

        if (image != null) {
            try {
                img = ImageIO.read(new ByteArrayInputStream(image));
            } catch (Exception x) {
                x.printStackTrace();
            }
            imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));
        }

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Position: " + position));
        information.add(new JLabel("Name: " + firstName + " " + lastName));
        information.add(new JLabel("UserName: " + userName));
        information.add(new JLabel("Email: " + email));
        information.add(new JLabel("Phone: " + phonePrimary));

//        Color backGround = Color.decode(color);
        if (accountDisabled == 1) {
            information.add(new JLabel("AccountDisabled: " + accountDisabledS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDisabled: " + "No")).setForeground(Color.BLACK);
        }

        if (accountDeleted == 1) {
            information.add(new JLabel("AccountDeleted: " + accountDeletedS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDeleted: " + "No")).setForeground(Color.BLACK);
        }

        Button Select = new Button("Select");
        JPanel control = new JPanel();
        control.add(Select);

        Select.addActionListener((e -> {
//            UpdateItem item = new UpdateItem(firstName, userName); 
//            updateList.clear();
//            updateList.add(item); 
            userNameCustomerChooseWishlist = "";
            userNameCustomerChooseWishlist = userName;
//            states.updateCustomerPanel.removeAll();
//            updateCustomerFinal(states); 
//              wishListItems  

            states.manageWishlistPerson.removeAll();
            sql.getWishlist(wishListItems, userNameCustomerChooseWishlist);
            manageWishlistItems(states);

        }));

        employeeMade.add(imageLabel, BorderLayout.WEST);
        employeeMade.add(information, BorderLayout.CENTER);
        employeeMade.add(control, BorderLayout.EAST);

        return employeeMade;
    }

    /**
     * This is where the wish list items will be displayed.
     * @param state 
     */
    public void manageWishlistItems(ClassStates state) {
//      customer

        Button back = new Button("Back");
        Label title = new Label("Wishlist Items");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //adding the items to the scrollbar
        //if item is in the wishlist
        for (int i = 0; i < wishListItems.size(); i++) {
            if (wishListItems.get(i).available == 0 && !wishListItems.isEmpty()) {
                itemsPanel.add(makeWishlistItem(wishListItems.get(i).categoryName, wishListItems.get(i).categoryDescription, wishListItems.get(i).itemName, wishListItems.get(i).itemDescription, wishListItems.get(i).retailPrice, wishListItems.get(i).quantity, wishListItems.get(i).image, state));
                mainScroll.revalidate();
                mainScroll.repaint();
            }
        }

        mainScroll.revalidate();
        mainScroll.repaint();

        back.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(150, 90, 820, 500);
        title.setBounds(450, 20, 250, 30);

        state.manageWishlistItem.add(title);
        state.manageWishlistItem.add(mainScroll);
        state.manageWishlistItem.add(back);

        back.addActionListener((e -> {
            state.manageWishlistItem.removeAll();
            this.manageWishlist(state);
        }));

        state.change("wishlistChooseItem");

    }

    String itemNameWish = "";
    String itemDesWish = "";

    /**
     * This creates the and displays the items for the wish list.
     * @param categoryName
     * @param categoryDescription
     * @param itemName
     * @param itemDescription
     * @param retailPrice
     * @param quantity
     * @param imageData
     * @param state
     * @return 
     */
    public JPanel makeWishlistItem(String categoryName, String categoryDescription, String itemName, String itemDescription, double retailPrice, int quantity, byte[] imageData, ClassStates state) {

        JPanel itemMade = new JPanel(new BorderLayout(8, 0));
        itemMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        BufferedImage img = null;
        try {

            img = ImageIO.read(new ByteArrayInputStream(imageData));

        } catch (Exception x) {
            x.printStackTrace();
        }

        JLabel imageLabel = new JLabel();
        imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("ItemName: " + itemName));
        information.add(new JLabel("Price: " + retailPrice));

        JPanel control = new JPanel();
        JButton remove = new JButton("Add Discount");
        control.add(remove);

        remove.addActionListener((e -> {
            itemNameWish = "";
            itemDesWish = "";

            itemNameWish = itemName;
            itemDesWish = itemDescription;

            state.manageWishlistItem.removeAll();
            addDiscountWishlist(state);
        }));

        itemMade.add(imageLabel, BorderLayout.WEST);
        itemMade.add(information, BorderLayout.CENTER);
        itemMade.add(control, BorderLayout.EAST);

        return itemMade;
    }

    boolean discountLevel3;
    boolean discountTypeBool3;

    String discountTypeString3 = "";

    JLabel discountCodeCheck3 = new JLabel();
    JLabel descriptionCheck3 = new JLabel();
    JLabel discountLevelCheck3 = new JLabel();
    JLabel discountPercentageCheck3 = new JLabel();
    JLabel discountDollarCheck3 = new JLabel();
    JLabel startDateCheck3 = new JLabel();
    JLabel endDateCheck3 = new JLabel();
    JLabel discountTypeLabelCheck3 = new JLabel();

    boolean discountCodeBool3;
    boolean descriptionBool3;
    boolean discountPercentageBool3;
    boolean discountDollarBool3;
    boolean startDateBool3;
    boolean endDateBool3;

    public void addDiscountWishlist(ClassStates state) {

        discountPercentageBool3 = true;
        discountDollarBool3 = true;

        state.wrong.setText("");

        //textfields
        TextField discountCode = new TextField();
        TextField description = new TextField();

        TextField discountPercentage = new TextField();

        TextField discountDollar = new TextField();

        TextField startDate = new TextField();
        TextField endDate = new TextField();

        JRadioButton yes = new JRadioButton("Decimal");
        JRadioButton no = new JRadioButton("Dollar");

        JLabel radio = new JLabel("Select Discount Type");

        ButtonGroup group = new ButtonGroup();
        group.add(yes);
        group.add(no);

        radio.setBounds(150, 170, 150, 20);
        radio.setForeground(Color.WHITE);

        Font font1 = new Font("Arial", Font.PLAIN, 20);
        String color = "#262626";
        Color backGround = Color.decode(color);

        yes.setBounds(300, 170, 120, 40);
        yes.setFont(font1);
        yes.setForeground(Color.WHITE);
        yes.setBackground(backGround);

        no.setBounds(430, 170, 120, 40);
        no.setFont(font1);
        no.setForeground(Color.WHITE);
        no.setBackground(backGround);

        //labels
        Label discountCodeLabel = new Label("Code");
        Label descriptionLabel = new Label("Description");
//        Label discountLevelLabel = new Label("Discount Level");
//      Label inventoryID = new Label("Inventory ID");

        Label discountPercentageLabel = new Label("Discount Percent");
//        discountPercentageLabel.setVisible(false);
        Label discountDollarLabel = new Label("Discount Dollar");
//        discountDollarLabel.setVisible(false);

        Label startDateLabel = new Label("Start Date");

        Label endDateLabel = new Label("End Date");

        //labels
        //buttons
        Button back = new Button("Back");
        Button submit = new Button("Submit");

        Button help1 = new Button("Help");

        discountPercentage.setVisible(false);
        discountDollar.setVisible(false);
        discountPercentageCheck3.setVisible(false);
        discountDollarCheck3.setVisible(false);
        discountPercentageLabel.setVisible(false);
        discountDollarLabel.setVisible(false);

        back.setBounds(20, 620, 120, 40);
        submit.setBounds(170, 620, 120, 40);
        submit.setVisible(false);
        help1.setBounds(850, 600, 150, 60);

        discountCode.setBounds(300, 30, 210, 40);
        description.setBounds(300, 100, 210, 40);
//        discountLevel.setBounds(300, 170, 210, 40); 
        discountPercentage.setBounds(300, 240, 210, 40);
        discountDollar.setBounds(300, 315, 210, 40);
        startDate.setBounds(250, 390, 210, 40);
        endDate.setBounds(300, 470, 210, 40);

        //for the textfile labels
        discountCodeLabel.setBounds(100, 30, 280, 40);
        descriptionLabel.setBounds(100, 100, 280, 40);
//        discountLevelLabel.setBounds(100, 170, 280, 40);

        discountPercentageLabel.setBounds(100, 240, 280, 40);

        discountDollarLabel.setBounds(100, 315, 280, 40);

        startDateLabel.setBounds(100, 390, 280, 40);
        endDateLabel.setBounds(100, 470, 280, 40);

        discountTypeLabelCheck3.setBounds(550, 170, 20, 20);
        discountTypeLabelCheck3.setBackground(Color.red);
        discountTypeLabelCheck3.setOpaque(true);

        discountCodeCheck3.setBounds(520, 32, 20, 20);
        descriptionCheck3.setBounds(520, 100, 20, 20);
//        discountLevelCheck.setBounds(520, 170, 20, 20);
        discountPercentageCheck3.setBounds(520, 240, 20, 20);
        discountDollarCheck3.setBounds(520, 315, 20, 20);
        startDateCheck3.setBounds(520, 390, 20, 20);
        endDateCheck3.setBounds(520, 470, 20, 20);

        discountCodeCheck3.setBackground(Color.red);
        descriptionCheck3.setBackground(Color.red);
//        discountLevelCheck.setBackground(Color.red);
        discountPercentageCheck3.setBackground(Color.green);
        discountDollarCheck3.setBackground(Color.green);
        startDateCheck3.setBackground(Color.red);
        endDateCheck3.setBackground(Color.red);

        discountCodeCheck3.setOpaque(true);
        descriptionCheck3.setOpaque(true);
//        discountLevelCheck.setOpaque(true);
        discountPercentageCheck3.setOpaque(true);
        discountDollarCheck3.setOpaque(true);
        startDateCheck3.setOpaque(true);
        endDateCheck3.setOpaque(true);

        state.wishListPanelDiscount.add(help1);

        state.wishListPanelDiscount.add(discountCode);
        state.wishListPanelDiscount.add(description);
//        state.addDiscountsPanel.add(discountLevel);
        state.wishListPanelDiscount.add(discountPercentage);
        state.wishListPanelDiscount.add(discountDollar);
        state.wishListPanelDiscount.add(startDate);
        state.wishListPanelDiscount.add(endDate);

        state.wishListPanelDiscount.add(back);
        state.wishListPanelDiscount.add(submit);

        //this is the stuff for the user information 
        state.wishListPanelDiscount.add(discountCodeLabel);
        state.wishListPanelDiscount.add(descriptionLabel);
//        state.addDiscountsPanel.add(discountLevelLabel);

        state.wishListPanelDiscount.add(discountPercentageLabel);
        state.wishListPanelDiscount.add(discountDollarLabel);

        state.wishListPanelDiscount.add(startDateLabel);
        state.wishListPanelDiscount.add(endDateLabel);

        //this will be validater checkers 
        state.wishListPanelDiscount.add(discountCodeCheck3);
        state.wishListPanelDiscount.add(descriptionCheck3);
        state.wishListPanelDiscount.add(discountLevelCheck3);

        state.wishListPanelDiscount.add(discountPercentageCheck3);
        state.wishListPanelDiscount.add(discountDollarCheck3);

        state.wishListPanelDiscount.add(startDateCheck3);
        state.wishListPanelDiscount.add(endDateCheck3);

        state.wishListPanelDiscount.add(discountTypeLabelCheck3);
        state.wishListPanelDiscount.add(yes);
        state.wishListPanelDiscount.add(no);
        state.wishListPanelDiscount.add(radio);

//                discountPercentage.setVisible(false);
//        discountDollar.setVisible(false); 
//        discountPercentageCheck.setVisible(false); 
//        discountDollarCheck.setVisible(false);  
//        discountPercentageLabel.setVisible(false);
//        discountDollarLabel.setVisible(false);
        ActionListener listenButton = new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == yes) {
                    discountTypeBool3 = true;
                    discountTypeString3 = "True";
                    discountTypeLabelCheck3.setBackground(Color.GREEN);

                    discountPercentage.setVisible(true);
                    discountDollar.setVisible(false);
                    discountPercentageCheck3.setVisible(true);
                    discountDollarCheck3.setVisible(false);
                    discountPercentageLabel.setVisible(true);
                    discountDollarLabel.setVisible(false);

                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);
                } else if (e.getSource() == no) {
                    discountTypeBool3 = true;
                    discountTypeString3 = "False";
                    discountTypeLabelCheck3.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);
                    discountPercentage.setVisible(false);
                    discountDollar.setVisible(true);
                    discountPercentageCheck3.setVisible(false);
                    discountDollarCheck3.setVisible(true);
                    discountPercentageLabel.setVisible(false);
                    discountDollarLabel.setVisible(true);

                }

            }

        };

        yes.addActionListener(listenButton);
        no.addActionListener(listenButton);

        discountCode.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateCode(discountCode);

                if (valid == true) {
                    discountCodeBool3 = true;
                    discountCodeCheck3.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);

                } else {
                    discountCodeCheck3.setBackground(Color.RED);
                    discountCodeBool3 = false;
                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);
                }
            }
        });

        description.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateDes(description);

                if (valid == true) {
                    descriptionBool3 = true;
                    descriptionCheck3.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);

                } else {
                    descriptionBool3 = false;
                    descriptionCheck3.setBackground(Color.RED);
                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);

                }
            }
        });

        discountPercentage.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validatePercentage(discountPercentage);

                if (valid == true) {
                    discountPercentageBool3 = true;
                    discountPercentageCheck3.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);

                } else {
                    discountPercentageBool3 = false;
                    discountPercentageCheck3.setBackground(Color.RED);
                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);
                }
            }
        });

        discountDollar.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateDollar(discountDollar);

                if (valid == true) {
                    discountDollarBool3 = true;
                    discountDollarCheck3.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);

                } else {

                    discountDollarBool3 = false;
                    discountDollarCheck3.setBackground(Color.RED);
                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);
                }
            }
        });

        startDate.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateStartDate(startDate);

                if (valid == true) {
                    startDateBool3 = true;
                    startDateCheck3.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);

                } else {
                    startDateBool3 = false;
                    startDateCheck3.setBackground(Color.RED);
                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);
                }
            }
        });

        endDate.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateEndDate(endDate);

                if (valid == true) {
                    endDateBool3 = true;
                    endDateCheck3.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);

                } else {
                    endDateBool3 = false;
                    endDateCheck3.setBackground(Color.RED);
                    validate.validateSubmit(discountCodeBool3, descriptionBool3, discountPercentageBool3, discountDollarBool3, startDateBool3, endDateBool3, submit, discountTypeBool3, discountTypeString3);

                }
            }
        });

        submit.addActionListener((e -> {

            sql.updateDiscountWish(discountCode, description, discountLevel3, discountTypeBool3, itemNameWish, itemDesWish, discountPercentage, discountDollar, startDate, endDate, group, yes, no);
            sql.getInfoDiscounts(discountList2);

            state.wishListPanelDiscount.removeAll();
            manageWishlist(state);

        }));

        back.addActionListener((e -> {

            state.wishListPanelDiscount.removeAll();
            manageWishlistItems(state);

        }));

        help1.addActionListener((e -> {
            state.openPdf("app/Help_Files/AddDiscountPanel.pdf");
        }));

        state.change("wishlistAddDiscount");

    }

    /**
     * This method is called when you need to pick a customer to make a purchase for.
     * @param state 
     */
    public void posCustomerChoos(ClassStates state) {

//        Label title = new Label("Choose Customer");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");
        Button all = new Button("All");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        Label searchLabel = new Label("Search");
        JTextField search = new JTextField();

        Button searchSubmit = new Button("Search");

        searchLabel.setBounds(400, 20, 90, 30);
        search.setBounds(500, 20, 250, 30);
        searchSubmit.setBounds(790, 15, 120, 40);
        all.setBounds(30, 250, 150, 50);
        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(335, 65, 550, 500);
//        title.setBounds(400, 20, 270, 30); 
        help.setBounds(850, 620, 150, 40);

        //the items added to the panel  
        state.customerPanelChoose.add(logout);
        state.customerPanelChoose.add(mainScroll);
//        state.customerPanelChoose.add(title);
        state.customerPanelChoose.add(help);
        state.customerPanelChoose.add(searchLabel);
        state.customerPanelChoose.add(search);
        state.customerPanelChoose.add(searchSubmit);
        state.customerPanelChoose.add(all);

        //adding the items to the scrollbar
        for (int i = 0; i < employeeList.size(); i++) {

            if (employeeList.get(i).position.equals("Customer")) {
                itemsPanel.add(makeCustomerPos(employeeList.get(i).position, employeeList.get(i).title, employeeList.get(i).firstName, employeeList.get(i).middileName, employeeList.get(i).lastName, employeeList.get(i).suffix, employeeList.get(i).address1, employeeList.get(i).address2, employeeList.get(i).address3, employeeList.get(i).city, employeeList.get(i).zipCode,
                        employeeList.get(i).state, employeeList.get(i).email, employeeList.get(i).phonePrimary, employeeList.get(i).phoneSecondary, employeeList.get(i).image, employeeList.get(i).personDeleted, employeeList.get(i).userName, employeeList.get(i).accountDisabled, employeeList.get(i).accountDeleted, state));
                mainScroll.revalidate();
                mainScroll.repaint();
            }

        }

        mainScroll.revalidate();
        mainScroll.repaint();

        searchSubmit.addActionListener((e -> {

            if (!search.getText().isEmpty()) {

                for (int i = 0; i < employeeList.size(); i++) {
                    if (employeeList.get(i).firstName.equalsIgnoreCase(search.getText()) || employeeList.get(i).middileName.equalsIgnoreCase(search.getText()) || employeeList.get(i).lastName.equalsIgnoreCase(search.getText()) || employeeList.get(i).email.equalsIgnoreCase(search.getText()) || employeeList.get(i).phonePrimary.equalsIgnoreCase(search.getText())) {

                        if (employeeList.get(i).accountDisabled == 0 || employeeList.get(i).accountDeleted == 0) {
                            itemsPanel.removeAll();

                            itemsPanel.add(makeCustomerPos(employeeList.get(i).position, employeeList.get(i).title, employeeList.get(i).firstName, employeeList.get(i).middileName, employeeList.get(i).lastName, employeeList.get(i).suffix, employeeList.get(i).address1, employeeList.get(i).address2, employeeList.get(i).address3, employeeList.get(i).city, employeeList.get(i).zipCode,
                                    employeeList.get(i).state, employeeList.get(i).email, employeeList.get(i).phonePrimary, employeeList.get(i).phoneSecondary, employeeList.get(i).image, employeeList.get(i).personDeleted, employeeList.get(i).userName, employeeList.get(i).accountDisabled, employeeList.get(i).accountDeleted, state));
                            mainScroll.revalidate();
                            mainScroll.repaint();
                            search.setText("");
                            break;
                        }

                    } else if (search.getText().isEmpty()) {

                        if (employeeList.get(i).accountDisabled == 0 || employeeList.get(i).accountDeleted == 0) {
                            itemsPanel.removeAll();

                            itemsPanel.add(makeCustomerPos(employeeList.get(i).position, employeeList.get(i).title, employeeList.get(i).firstName, employeeList.get(i).middileName, employeeList.get(i).lastName, employeeList.get(i).suffix, employeeList.get(i).address1, employeeList.get(i).address2, employeeList.get(i).address3, employeeList.get(i).city, employeeList.get(i).zipCode,
                                    employeeList.get(i).state, employeeList.get(i).email, employeeList.get(i).phonePrimary, employeeList.get(i).phoneSecondary, employeeList.get(i).image, employeeList.get(i).personDeleted, employeeList.get(i).userName, employeeList.get(i).accountDisabled, employeeList.get(i).accountDeleted, state));
                            mainScroll.revalidate();
                            mainScroll.repaint();
                            search.setText("");
                            break;
                        }
                    }
                }
            }

        }));

        all.addActionListener((e -> {
            itemsPanel.removeAll();

            //adding the items to the scrollbar
            for (int i = 0; i < employeeList.size(); i++) {
                if (employeeList.get(i).position.equals("Customer")) {
                    itemsPanel.add(makeCustomerPos(employeeList.get(i).position, employeeList.get(i).title, employeeList.get(i).firstName, employeeList.get(i).middileName, employeeList.get(i).lastName, employeeList.get(i).suffix, employeeList.get(i).address1, employeeList.get(i).address2, employeeList.get(i).address3, employeeList.get(i).city, employeeList.get(i).zipCode,
                            employeeList.get(i).state, employeeList.get(i).email, employeeList.get(i).phonePrimary, employeeList.get(i).phoneSecondary, employeeList.get(i).image, employeeList.get(i).personDeleted, employeeList.get(i).userName, employeeList.get(i).accountDisabled, employeeList.get(i).accountDeleted, state));
                    mainScroll.revalidate();
                    mainScroll.repaint();
                }

            }

            mainScroll.revalidate();
            mainScroll.repaint();

        }));

        //this is where the listeners are   
        logout.addActionListener((e -> {
            state.customerPanelChoose.removeAll();
            managerPanel(state);
        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/PosCustomerChoose.pdf");
        }));

        state.change("customerPanelChoose");

    }

    String personPosition = "";
    String firstNamePerson = "";
    String lastNamePerson = "";
    String phonePerson = "";
    String address1Person;
    String cityPerson;
    String zipCodePerson;
    String statePerson;
    String userNamePerson;

    public JPanel makeCustomerPos(String position, String title, String firstName, String middileName, String lastName, String suffix, String address1, String address2, String address3, String city, String zipCode,
            String state, String email, String phonePrimary, String phoneSecondary, byte[] image, int personDeleted, String userName, int accountDisabled, int accountDeleted, ClassStates states) {

//        String color = "";
        String accountDisabledS = "";
        String accountDeletedS = "";

        if (accountDisabled == 1) {
            accountDisabledS = "Yes";
//           color = "#C23E34";
        }

        if (accountDeleted == 1) {
            accountDeletedS = "Yes";
//           color = "#C23E34";
        }

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel imageLabel = new JLabel();
        BufferedImage img = null;
        if (image != null) {
            try {
                img = ImageIO.read(new ByteArrayInputStream(image));
            } catch (Exception x) {
                x.printStackTrace();
            }
            imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));
        }

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Position: " + position));
        information.add(new JLabel("Name: " + firstName + " " + lastName));
        information.add(new JLabel("UserName: " + userName));
        information.add(new JLabel("Email: " + email));
        information.add(new JLabel("Phone: " + phonePrimary));

//        Color backGround = Color.decode(color);
        if (accountDisabled == 1) {
            information.add(new JLabel("AccountDisabled: " + accountDisabledS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDisabled: " + "No")).setForeground(Color.BLACK);
        }

        if (accountDeleted == 1) {
            information.add(new JLabel("AccountDeleted: " + accountDeletedS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDeleted: " + "No")).setForeground(Color.BLACK);
        }

        Button update = new Button("Choose");
        JPanel control = new JPanel();
        control.add(update);

        update.addActionListener((e -> {
            personPosition = "";
            firstNamePerson = "";
            lastNamePerson = "";
            phonePerson = "";

            address1Person = "";
            cityPerson = "";
            zipCodePerson = "";
            statePerson = "";

            userNamePerson = "";

            personPosition = position;
            firstNamePerson = firstName;
            lastNamePerson = lastName;
            phonePerson = phonePrimary;

            address1Person = address1;
            cityPerson = city;
            zipCodePerson = zipCode;
            statePerson = state;

            userNamePerson = userName;

            states.customerPanelChoose.removeAll();
            this.mainCustomerPanel(states);
        }));

        employeeMade.add(imageLabel, BorderLayout.WEST);
        employeeMade.add(information, BorderLayout.CENTER);
        employeeMade.add(control, BorderLayout.EAST);

        return employeeMade;
    }

    ArrayList<ItemsChosen> itemsChosen = new ArrayList<>();

    Label tableLabel = new Label("Cart is Empty");

    Button clear = new Button("Clear Cart");

    double total;
    double taxes = 0.0825;
    double grandTotal;

    boolean cardNumberBool;
    boolean cardExpDateBool;
    boolean cvvBool;

    double realTax;

    /**
     * This is the main customer panel where the manager will be able to navigate the items.
     * That are for sale and will be able to add items to the cart and make purchase.
     * @param state 
     */
    public void mainCustomerPanel(ClassStates state) {

        total = 0;
        grandTotal = 0;

        //this will be the items that i will add to the the panel
        Button logout = new Button("Back");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        Label categoryLabel = new Label("Category");
        Button categoryMarvel = new Button("Marvel");
        Button categoryDc = new Button("Dc");
        Button all = new Button("All");

        Label searchLabel = new Label("Search");
        JTextField search = new JTextField();

        Button searchSubmit = new Button("Search");

        Button cart = new Button("Cart");

        Button help = new Button("Help");

        //this section is for the boundries
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(200, 90, 820, 500);

        categoryLabel.setBounds(30, 50, 150, 25);

        categoryMarvel.setBounds(30, 100, 150, 50);
        categoryDc.setBounds(30, 170, 150, 50);
        all.setBounds(30, 250, 150, 50);

        searchLabel.setBounds(400, 20, 90, 30);
        search.setBounds(500, 20, 250, 30);
        searchSubmit.setBounds(790, 15, 120, 40);

        cart.setBounds(20, 550, 120, 40);

        help.setBounds(850, 600, 150, 60);

        //this section is to add items to the panel
        state.customerPanel2.add(logout);
        state.customerPanel2.add(mainScroll);

        state.customerPanel2.add(categoryLabel);
        state.customerPanel2.add(categoryMarvel);
        state.customerPanel2.add(categoryDc);
        state.customerPanel2.add(all);

        state.customerPanel2.add(searchLabel);
        state.customerPanel2.add(search);
        state.customerPanel2.add(searchSubmit);

        state.customerPanel2.add(cart);

        state.customerPanel2.add(help);

//        //adding the items to the scrollbar
//        for (int i = 0; i < items.size(); i++) {
//
//            if (items.get(i).available == 0) {
//                itemsPanel.add(makeItem(items.get(i).categoryName, items.get(i).categoryDescription, items.get(i).itemName, items.get(i).itemDescription, items.get(i).retailPrice, items.get(i).quantity, items.get(i).image, state));
//                mainScroll.revalidate();
//                mainScroll.repaint();
//            }
//
//        }

        for(Item item : items){
        
            if (item.available == 0) {
                itemsPanel.add(makeItem(item.categoryName, item.categoryDescription, item.itemName, item.itemDescription, item.retailPrice, item.quantity, item.image, state));
                mainScroll.revalidate();
                mainScroll.repaint();
            }
             
        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this section is for the action for the buttons or just any actions
        logout.addActionListener((e -> {

            state.customerPanel2.removeAll();
            state.cartPanel2.removeAll();

            itemsChosen.clear();
//            items.clear();

            discountList.clear();

            state.userNameEntered = "";
            state.passwrodEntered = "";

            userNameEntered = "";

            this.managerPanel(state);

        }));

//        if (state.hasAccount == false) {
//            cart.setVisible(false);
//        } else {
//            cart.setVisible(true);
//        }
        categoryMarvel.addActionListener((e -> {

            itemsPanel.removeAll();

            for (int i = 0; i < items.size(); i++) {

                if (items.get(i).categoryName.equals("Marvel")) {

                    if (items.get(i).available == 0) {
                        itemsPanel.add(makeItem(items.get(i).categoryName, items.get(i).categoryDescription, items.get(i).itemName, items.get(i).itemDescription, items.get(i).retailPrice, items.get(i).quantity, items.get(i).image, state));

                        mainScroll.revalidate();
                        mainScroll.repaint();
                    }

                }
            }

        }));

        categoryDc.addActionListener((e -> {

            itemsPanel.removeAll();

            for (int i = 0; i < items.size(); i++) {

                if (items.get(i).categoryName.equals("DC")) {

                    if (items.get(i).available == 0) {
                        itemsPanel.add(makeItem(items.get(i).categoryName, items.get(i).categoryDescription, items.get(i).itemName, items.get(i).itemDescription, items.get(i).retailPrice, items.get(i).quantity, items.get(i).image, state));

                        mainScroll.revalidate();
                        mainScroll.repaint();
                    }

                }
            }

        }));

        all.addActionListener((e -> {

            itemsPanel.removeAll();

            for (int i = 0; i < items.size(); i++) {

                if (items.get(i).available == 0) {
                    itemsPanel.add(makeItem(items.get(i).categoryName, items.get(i).categoryDescription, items.get(i).itemName, items.get(i).itemDescription, items.get(i).retailPrice, items.get(i).quantity, items.get(i).image, state));
                    mainScroll.revalidate();
                    mainScroll.repaint();
                }

            }

        }));

        searchSubmit.addActionListener((e -> {

            for (int i = 0; i < items.size(); i++) {
                if (items.get(i).itemName.equalsIgnoreCase(search.getText())) {

                    if (items.get(i).available == 0) {
                        itemsPanel.removeAll();
                        itemsPanel.add(makeItem(items.get(i).categoryName, items.get(i).categoryDescription, items.get(i).itemName, items.get(i).itemDescription, items.get(i).retailPrice, items.get(i).quantity, items.get(i).image, state));
                        mainScroll.revalidate();
                        mainScroll.repaint();
                        search.setText("");
                        break;
                    }

                } else if (search.getText().isEmpty()) {

                    if (items.get(i).available == 0) {
                        itemsPanel.removeAll();
                        itemsPanel.add(makeItem(items.get(i).categoryName, items.get(i).categoryDescription, items.get(i).itemName, items.get(i).itemDescription, items.get(i).retailPrice, items.get(i).quantity, items.get(i).image, state));
                        mainScroll.revalidate();
                        mainScroll.repaint();
                        search.setText("");
                        break;
                    }
                }
            }

        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/CustomerView.pdf");
        }));

        cart.addActionListener((e -> {

            if (itemsChosen.isEmpty()) {
                tableLabel.setVisible(true);
            } else {
                tableLabel.setVisible(false);
            }

            state.customerPanel2.removeAll();
            cartPanel(state);

        }));

        state.change("customerPanel2");
    }

    /**
     * This is the cart panel it will be the same for the manager as it is for the customer view.
     * @param state 
     */
    public void cartPanel(ClassStates state) {

        JLabel discountApplied = new JLabel("");
        Button checkout = new Button("Checkout");

        //any variables or information
        String[] columns2 = {"ItemName", "Item Price", "Ammount"};

        DefaultTableModel model2 = new DefaultTableModel(columns2, 0) {
            public boolean isCellEditable(int row, int column) {
                return column == 5 || column == 6;
            }
        };

        JTable table2 = new JTable(model2);
        table2.getTableHeader().setReorderingAllowed(false);

        JScrollPane tableScroll2 = new JScrollPane(table2);

        table2.removeAll();

        for (int i = 0; i < itemsChosen.size(); i++) {
            addItemToTabel(model2, itemsChosen.get(i).name, itemsChosen.get(i).price, itemsChosen.get(i).ammount);
        }

        Label totalLabel = new Label("");
        Button help1 = new Button("Help");
        Button help2 = new Button("Help");

        Label taxlabel = new Label("");
        Label grandTotalLabel = new Label("");

        //any variables or information
        String[] columns = {"ItemName", "Item Price", "Ammount", "Add", "Remove"};
        //adding the infromation controlls
        Button logout = new Button("back");
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int column) {
                return column == 5 || column == 6;
            }
        };

        JTable table = new JTable(model);
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane tableScroll = new JScrollPane(table);

        table.removeAll();

        for (int i = 0; i < itemsChosen.size(); i++) {
            addItemToTabel(model, itemsChosen.get(i).name, itemsChosen.get(i).price, itemsChosen.get(i).ammount);
        }

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {

                int row = table.rowAtPoint(e.getPoint());
                int col = table.columnAtPoint(e.getPoint());

                for (int i = 0; i < items.size(); i++) {

                    if (col == 3) {

                        String name = (String) model.getValueAt(row, 0);
                        int qty = (int) model.getValueAt(row, 2);

                        if (items.get(i).itemName.equals(name)) {

                            if (items.get(i).quantity > 0) {

                                items.get(i).quantity -= 1;
                                for (int j = 0; j < itemsChosen.size(); j++) {
                                    if (itemsChosen.get(j).name.equals(name)) {
                                        itemsChosen.get(j).ammount += 1;
                                        itemsChosen.get(j).total = itemsChosen.get(j).price * itemsChosen.get(j).ammount;
                                    }
                                }
                                model.setValueAt(qty += 1, row, 2);
                            }

                        }

                    } else if (col == 4) {

                        String name = (String) model.getValueAt(row, 0);
                        int qty = (int) model.getValueAt(row, 2);

                        if (items.get(i).itemName.equals(name)) {

                            if (items.get(i).quantity >= 0) {

                                items.get(i).quantity += 1;
                                for (int j = 0; j < itemsChosen.size(); j++) {
                                    if (itemsChosen.get(j).name.equals(name)) {
                                        itemsChosen.get(j).ammount -= 1;
                                        itemsChosen.get(j).total = itemsChosen.get(j).price * itemsChosen.get(j).ammount;
                                    }
                                }

                                model.setValueAt(qty -= 1, row, 2);

                                if (qty <= 0) {

                                    for (int l = 0; l < itemsChosen.size(); l++) {
                                        if (itemsChosen.get(l).name.equals(name)) {
                                            itemsChosen.remove(l);
                                        }
                                    }

                                    while (model.getRowCount() > 0) {
                                        model.removeRow(0);
                                    }
                                    for (int k = 0; k < itemsChosen.size(); k++) {
                                        addItemToTabel(model, itemsChosen.get(k).name, itemsChosen.get(k).price, itemsChosen.get(k).ammount);
                                    }

                                    if (itemsChosen.isEmpty()) {
                                        tableLabel.setVisible(true);
                                    } else {
                                        tableLabel.setVisible(false);
                                    }

                                    tableScroll.revalidate();
                                    tableScroll.repaint();

                                    if (itemsChosen.isEmpty()) {
                                        checkout.setVisible(false);
                                    } else {
                                        checkout.setVisible(true);
                                    }

                                    break;

                                }

                            }
                        }
                    }
                }

                tableScroll.revalidate();
                tableScroll.repaint();

                total = 0;

                for (int i = 0; i < itemsChosen.size(); i++) {

                    total += itemsChosen.get(i).total;

                }

                totalLabel.setText("");
                if (total == 0) {
                    totalLabel.setText("Total: $" + total + "0");
                } else {
                    totalLabel.setText(String.format("Total: $%.2f", total));
                }

                taxlabel.setText("");
                taxlabel.setText(String.format("Taxes: $%.2f", total * taxes));

                realTax = total * taxes;

                grandTotal = total + realTax;

                grandTotalLabel.setText("");
                grandTotalLabel.setText(String.format("GrandTotal: $%.2f", grandTotal));

            }
        });

        totalLabel.setText("");

        tableScroll.revalidate();
        tableScroll.repaint();

        for (int i = 0; i < itemsChosen.size(); i++) {

            total += itemsChosen.get(i).total;

        }

        if (total == 0) {
            totalLabel.setText("Total: $" + total + "0");
        } else {
            totalLabel.setText(String.format("Total: $%.2f", total));
        }

        //the counderies
        logout.setBounds(20, 620, 120, 40);

        help1.setBounds(155, 620, 120, 40);

        help2.setBounds(155, 620, 120, 40);
        help2.setVisible(false);

        tableScroll.setBounds(270, 50, 600, 500);

        tableScroll2.setVisible(false);

        tableLabel.setBounds(470, 10, 180, 30);

        totalLabel.setBounds(550, 560, 180, 30);

        checkout.setBounds(780, 600, 120, 40);
        if (itemsChosen.isEmpty()) {
            checkout.setVisible(false);
        } else {
            checkout.setVisible(true);
        }

        clear.setBounds(20, 560, 150, 40);
        if (itemsChosen.isEmpty()) {
            clear.setVisible(false);
        } else {
            clear.setVisible(true);
        }

        taxlabel.setBounds(550, 600, 180, 30);
        taxlabel.setVisible(false);

        grandTotalLabel.setBounds(550, 640, 260, 30);
        grandTotalLabel.setVisible(false);

        Button nextBack = new Button("Back");
        Button submit = new Button("Submit");

        Label cardLabel = new Label("CardNumber");
        JTextField cardNumber = new JTextField();

        Label experationDateLabel = new Label("ExpDate MM/YYYY or MM/YY");
        JTextField experationDate = new JTextField();

        Label cvvLabel = new Label("CVV");
        JTextField cvv = new JTextField();

        Label dicountLabel = new Label("Discount Code");
        JTextField discount = new JTextField();

        Button checkCode = new Button("Check code");

        JLabel cardNumberCheck = new JLabel();
        JLabel expDateCheck = new JLabel();
        JLabel cvvCheck = new JLabel();
//        JLabel discountCheck = new JLabel();

        JLabel cardWrong = new JLabel("");
        cardWrong.setForeground(Color.red);

        JLabel dateWrong = new JLabel("");
        dateWrong.setForeground(Color.red);

        JLabel cvvWrong = new JLabel("");
        cvvWrong.setForeground(Color.red);

        JLabel discountWrong = new JLabel("");
        discountWrong.setForeground(Color.red);

        nextBack.setBounds(20, 620, 120, 40);
        nextBack.setVisible(false);

        submit.setBounds(900, 600, 120, 40);
        submit.setVisible(false);

        cardLabel.setBounds(10, 50, 150, 30);
        cardLabel.setVisible(false);

        cardNumber.setBounds(190, 50, 200, 30);
        cardNumber.setVisible(false);

        experationDateLabel.setBounds(10, 100, 350, 30);
        experationDateLabel.setVisible(false);

        experationDate.setBounds(50, 130, 200, 30);
        experationDate.setVisible(false);

        cvvLabel.setBounds(10, 200, 60, 30);
        cvvLabel.setVisible(false);

        cvv.setBounds(80, 200, 200, 30);
        cvv.setVisible(false);

        dicountLabel.setBounds(10, 275, 180, 30);
        dicountLabel.setVisible(false);

        discount.setBounds(200, 275, 200, 30);
        discount.setVisible(false);

        checkCode.setBounds(60, 320, 150, 40);
        checkCode.setVisible(false);

        cardNumberCheck.setBounds(410, 50, 20, 20);
        cardNumberCheck.setBackground(Color.red);
        cardNumberCheck.setOpaque(true);
        cardNumberCheck.setVisible(false);

        expDateCheck.setBounds(270, 130, 20, 20);
        expDateCheck.setBackground(Color.red);
        expDateCheck.setOpaque(true);
        expDateCheck.setVisible(false);

        cvvCheck.setBounds(300, 200, 20, 20);
        cvvCheck.setBackground(Color.red);
        cvvCheck.setOpaque(true);
        cvvCheck.setVisible(false);

//        discountCheck.setBounds(420, 275, 20, 20);
//        discountCheck.setBackground(Color.red);
//        discountCheck.setOpaque(true);
//        discountCheck.setVisible(false);
        cardWrong.setBounds(30, 400, 500, 30);
        dateWrong.setBounds(30, 450, 500, 30);
        cvvWrong.setBounds(30, 500, 500, 30);
        discountWrong.setBounds(30, 550, 500, 30);

        //for dislay the users address and name
        Label displayName = new Label("");
        Label displayAddress = new Label("");
        Label displayCity = new Label("");
        Label displayState = new Label("");
        Label displayZip = new Label("");

        displayName.setText("");
        displayName.setText("Name: " + firstNamePerson + " " + lastNamePerson);
        displayName.setBounds(550, 280, 420, 35);
        displayName.setVisible(false);

        displayAddress.setText("");
        displayAddress.setText("Address: " + address1Person);
        displayAddress.setBounds(550, 320, 420, 35);
        displayAddress.setVisible(false);

        displayCity.setText("");
        displayCity.setText("City: " + cityPerson);
        displayCity.setBounds(550, 360, 420, 35);
        displayCity.setVisible(false);

        displayState.setText("");
        displayState.setText("State: " + statePerson);
        displayState.setBounds(550, 400, 420, 35);
        displayState.setVisible(false);

        displayZip.setText("");
        displayZip.setText("ZipCode: " + zipCodePerson);
        displayZip.setBounds(550, 440, 420, 35);
        displayZip.setVisible(false);

        discountApplied.setBounds(300, 621, 230, 35);
        discountApplied.setFont(new Font("Arial", Font.ITALIC, 20));
        discountApplied.setForeground(Color.WHITE);
        discountApplied.setText("");

        //adding the items to the customer panel  
        state.cartPanel2.add(discountApplied);
        state.cartPanel2.add(logout);
        state.cartPanel2.add(tableScroll, BorderLayout.CENTER);
        state.cartPanel2.add(tableLabel);
        state.cartPanel2.add(totalLabel);
        state.cartPanel2.add(checkout);
        state.cartPanel2.add(clear);

        state.cartPanel2.add(nextBack);
        state.cartPanel2.add(submit);

        state.cartPanel2.add(cardLabel);
        state.cartPanel2.add(cardNumber);
        state.cartPanel2.add(experationDateLabel);
        state.cartPanel2.add(experationDate);
        state.cartPanel2.add(cvvLabel);
        state.cartPanel2.add(cvv);
        state.cartPanel2.add(dicountLabel);
        state.cartPanel2.add(discount);
        state.cartPanel2.add(checkCode);

        state.cartPanel2.add(cardNumberCheck);
        state.cartPanel2.add(expDateCheck);
        state.cartPanel2.add(cvvCheck);
//      state.cartPanel.add(discountCheck);

        state.cartPanel2.add(cardWrong);
        state.cartPanel2.add(dateWrong);
        state.cartPanel2.add(cvvWrong);
        state.cartPanel2.add(discountWrong);

        state.cartPanel2.add(taxlabel);
        state.cartPanel2.add(grandTotalLabel);

        state.cartPanel2.add(help1);
        state.cartPanel2.add(help2);

        state.cartPanel2.add(displayName);
        state.cartPanel2.add(displayAddress);
        state.cartPanel2.add(displayCity);
        state.cartPanel2.add(displayState);
        state.cartPanel2.add(displayZip);

        state.cartPanel2.add(tableScroll2);

        help1.addActionListener((e -> {
            state.openPdf("app/Help_Files/Cart.pdf");
        }));

        help2.addActionListener((e -> {
            state.openPdf("app/Help_Files/Checkout.pdf");
        }));

        cardNumber.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateCreditCard(cardNumber, cardNumberCheck, cardWrong);

                if (valid == true) {
                    cardNumberBool = true;
                } else {
                    cardNumberBool = false;
                }
                validation.validateCartSubmit(cardNumberBool, cardExpDateBool, cvvBool, submit);
            }
        });

        experationDate.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateExDate(experationDate, expDateCheck, dateWrong);

                if (valid == true) {
                    expDateCheck.setBackground(Color.green);
                    cardExpDateBool = true;
                } else if (valid == false) {
                    expDateCheck.setBackground(Color.red);
                    cardExpDateBool = false;
                }
                validation.validateCartSubmit(cardNumberBool, cardExpDateBool, cvvBool, submit);
            }
        });

        cvv.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateCVV(cvv, cvvCheck, cvvWrong);

                if (valid == true) {
                    cvvBool = true;
                } else {
                    cvvBool = false;
                }

                validation.validateCartSubmit(cardNumberBool, cardExpDateBool, cvvBool, submit);
            }
        });

        checkCode.addActionListener((e -> {

            discountWrong.setText("");

            boolean used = false;
            if (!discountList.isEmpty()) {
                for (int i = 0; i < discountList.size(); i++) {
                    if (discount.getText().equalsIgnoreCase(discountList.get(i).code)) {
                        discountWrong.setText("Discount used already!");
                        used = true;
                        break;
                    }
                    used = false;
                    break;
                }
            }

            sql.getDiscount(discount, discountWrong, discountList);

            LocalDate today = LocalDate.now();

            boolean itemInCart = false;
            for (int i = 0; i < discountList.size(); i++) {

                for (int k = 0; k < itemsChosen.size(); k++) {

                    if (discountList.get(i).level == 1) {

                        if (discountList.get(i).name.equals(itemsChosen.get(k).name)) {
                            itemInCart = true;
                        }

                    }

                }
            }

            boolean validCode = false;
            for (int i = 0; i < discountList.size(); i++) {
                if (discount.getText().equalsIgnoreCase(discountList.get(i).code) && discountList.get(i).level == 0) {

                    validCode = true;

                }
            }

            if (used == false && itemInCart == true || used == false && validCode == true) {

                for (int i = 0; i < discountList.size(); i++) {

                    if (discount.getText().equalsIgnoreCase(discountList.get(i).code)) {

                        if ((today.isEqual(discountList.get(i).start) || today.isAfter(discountList.get(i).start))
                                && (today.isEqual(discountList.get(i).end) || today.isBefore(discountList.get(i).end))) {

                            if (discountList.get(i).level == 0 && discountList.get(i).discountDisabled == 0) {

                                double discountAmmount = 0;

                                if (discountList.get(i).discountType == 0) {
                                    discountAmmount = total * discountList.get(i).discount;
                                    total = total - discountAmmount;
                                } else {
                                    total = total - discountList.get(i).discountDollar;
                                }

                                totalLabel.setText(String.format("Total: $%.2f", total));

                                taxlabel.setText(String.format("Taxes: $%.2f", total * taxes));

                                realTax = 0;
                                realTax = total * taxes;

                                grandTotal = total + realTax;

                                grandTotalLabel.setText(String.format("GrandTotal: $%.2f", grandTotal));

                                discountWrong.setText("");

                                discountApplied.setText("");
                                discountApplied.setText("Cart Discount Applied.");

                            } else if (discountList.get(i).level == 1 && discountList.get(i).discountDisabled == 0) {
                                //the percent

//                                if(discountList.get(i).discountType == 0){
                                for (int k = 0; k < itemsChosen.size(); k++) {
                                    itemsChosen.get(k).total = itemsChosen.get(k).price * itemsChosen.get(k).ammount;
                                }

                                boolean found = false;
                                for (int k = 0; k < itemsChosen.size(); k++) {

                                    if (itemsChosen.get(k).name.equals(discountList.get(i).name)) {

                                        if (discountList.get(i).discountType == 0) {
                                            double ammount = itemsChosen.get(k).total * discountList.get(i).discount;
                                            itemsChosen.get(k).total = itemsChosen.get(k).total - ammount;
                                            found = true;
                                        } else {
                                            itemsChosen.get(k).total = itemsChosen.get(k).total - discountList.get(i).discountDollar;
                                            found = true;
                                        }
                                    }

                                }

                                if (found == true) {

                                    total = 0;

                                    for (int j = 0; j < itemsChosen.size(); j++) {
                                        total += itemsChosen.get(j).total;
                                    }

                                    for (int c = 0; c < discountList.size(); c++) {
                                        if (discountList.get(c).level == 0) {
                                            if (discountList.get(i).discountType == 0) {
                                                double ammount = total * discountList.get(c).discount;
                                                total -= ammount;
                                            } else {
                                                total -= discountList.get(c).discountDollar;
                                            }
                                        }
                                    }

                                    totalLabel.setText(String.format("Total: $%.2f", total));

                                    realTax = 0;
                                    realTax = total * taxes;

                                    taxlabel.setText(String.format("Taxes: $%.2f", realTax));

                                    grandTotal = total + realTax;

                                    grandTotalLabel.setText(String.format("GrandTotal: $%.2f", grandTotal));

                                    discountWrong.setText("");

                                    discountApplied.setText("");
                                    discountApplied.setText("Item Discount Applied.");

                                } else {
                                    discountWrong.setText("Discount code invalid.");
                                }
                            } else {

                                discountWrong.setText("Discount is expired! or invalid");

                            }

                        } else {

                            discountWrong.setText("Discount is expired! or invalid");

                        }
                    }

                }

            } else {
                discountWrong.setText("Discount is expired! or invalid");
            }

            for (int i = 0; i < discountList.size(); i++) {

                if (discountList.get(i).end.isBefore(today)) {
                    discountList.remove(i);
                }
            }

            removeDup(discountList);

            discount.setText("");

        }));

        submit.addActionListener((e -> {
            sql.confirmPurchase(items, itemsChosen, discountList, userNamePerson, cardNumber, experationDate, cvv);

            html.generateReceipt2(firstNamePerson, lastNamePerson, phonePerson, itemsChosen, discountList, total, realTax, grandTotal, title, firstName, lastName);

            itemsChosen.clear();
            discountList.clear();

            sql.getInfo(items);
            sql.getInfo(items2);

            state.cartPanel2.removeAll();

            discountApplied.setText("");

            this.managerPanel(state);

        }));

        checkout.addActionListener((e -> {

            while (model2.getRowCount() > 0) {
                model2.removeRow(0);
            }
            for (int k = 0; k < itemsChosen.size(); k++) {
                addItemToTabel(model2, itemsChosen.get(k).name, itemsChosen.get(k).price, itemsChosen.get(k).ammount);
            }
            tableScroll2.revalidate();
            tableScroll2.repaint();

            tableScroll2.setBounds(460, 20, 600, 220);

            tableScroll2.setVisible(true);

            tableScroll2.revalidate();
            tableScroll2.repaint();

            help1.setVisible(false);
            help2.setVisible(true);

            displayName.setVisible(true);
            displayAddress.setVisible(true);
            displayCity.setVisible(true);
            displayState.setVisible(true);
            displayZip.setVisible(true);

            logout.setVisible(false);
            tableLabel.setVisible(false);

            cardLabel.setVisible(true);
            cardNumber.setVisible(true);
            experationDateLabel.setVisible(true);
            experationDate.setVisible(true);
            cvvLabel.setVisible(true);
            cvv.setVisible(true);
            dicountLabel.setVisible(true);
            discount.setVisible(true);
            checkCode.setVisible(true);
            cardNumberCheck.setVisible(true);
            expDateCheck.setVisible(true);
            cvvCheck.setVisible(true);
//            discountCheck.setVisible(true);

            nextBack.setVisible(true);

            taxlabel.setVisible(true);
            grandTotalLabel.setVisible(true);

            taxlabel.setText(String.format("Taxes: $%.2f", total * taxes));

            realTax = total * taxes;

            grandTotal = total + realTax;

            grandTotalLabel.setText(String.format("GrandTotal: $%.2f", grandTotal));

            checkout.setVisible(false);

            tableScroll.setVisible(false);

            clear.setVisible(false);

        }));

        nextBack.addActionListener((e -> {

            submit.setVisible(false);

            cardWrong.setText("");
            dateWrong.setText("");
            cvvWrong.setText("");

            discountWrong.setText("");
            discountApplied.setText("");

            tableScroll2.setVisible(false);

            help1.setVisible(true);
            help2.setVisible(false);

            logout.setVisible(true);
            tableLabel.setVisible(true);

            displayName.setVisible(false);
            displayAddress.setVisible(false);
            displayCity.setVisible(false);
            displayState.setVisible(false);
            displayZip.setVisible(false);

            cardLabel.setVisible(false);
            cardNumber.setVisible(false);
            experationDateLabel.setVisible(false);
            experationDate.setVisible(false);
            cvvLabel.setVisible(false);
            cvv.setVisible(false);
            dicountLabel.setVisible(false);
            discount.setVisible(false);
            checkCode.setVisible(false);
            cardNumberCheck.setVisible(false);
            expDateCheck.setVisible(false);
            cvvCheck.setVisible(false);
//            discountCheck.setVisible(false);

            nextBack.setVisible(false);

            taxlabel.setVisible(false);
            grandTotalLabel.setVisible(false);

            checkout.setVisible(true);

            tableScroll.setVisible(true);

            clear.setVisible(true);

            discountList.clear();

            total = 0;

            for (int k = 0; k < itemsChosen.size(); k++) {
                total += itemsChosen.get(k).price * itemsChosen.get(k).ammount;
            }

            totalLabel.setText(String.format("Total: $%.2f", total));

            submit.setVisible(false);

        }));

        //for the action listeners
        logout.addActionListener((e -> {

            state.cartPanel2.removeAll();
//            state.change("customer");
            mainCustomerPanel(state);

            total = 0;

        }));

        clear.addActionListener((e -> {

            for (ItemsChosen chosen : itemsChosen) {

                for (Item item : items) {

                    if (item.itemName.equals(chosen.name)) {

                        item.quantity += chosen.ammount;

                    }

                }

            }

            itemsChosen.clear();
            while (model.getRowCount() > 0) {
                model.removeRow(0);
            }
            totalLabel.setText("Total: $0.00");

            if (itemsChosen.isEmpty()) {
                tableLabel.setVisible(true);
            } else {
                tableLabel.setVisible(false);
            }
//            //
//            discountList.clear();
//
//            total = 0;
//
//            for (int k = 0; k < itemsChosen.size(); k++) {
//                total += itemsChosen.get(k).price * itemsChosen.get(k).ammount;
//            }
//            //
            state.customerPanel2.removeAll();

        }));

        state.change("cartPanel2");
    }

    public JPanel makeItem(String categoryName, String categoryDescription, String itemName, String itemDescription, double retailPrice, int quantity, byte[] imageData, ClassStates state) {

        JPanel itemMade = new JPanel(new BorderLayout(8, 0));
        itemMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        BufferedImage img = null;
        try {

            img = ImageIO.read(new ByteArrayInputStream(imageData));

        } catch (Exception x) {
            x.printStackTrace();
        }

        JLabel imageLabel = new JLabel();
        imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("ItemName: " + itemName));
        information.add(new JLabel("Price: " + retailPrice));

        JPanel control = new JPanel();

        int max = Math.max(quantity, 1);

        SpinnerNumberModel model = new SpinnerNumberModel(1, 1, max, 1);
        JSpinner qty = new JSpinner(model);
        JButton add = new JButton("Add");
        control.add(new JLabel("Qty: "));
        control.add(qty);
        control.add(add);

        if (quantity <= 0) {
            qty.setEnabled(false);
            add.setEnabled(false);
        } else {
            qty.setEnabled(true);
            add.setEnabled(true);
        }

        add.addActionListener((e -> {

            boolean nameMatch = false;
            boolean run = false;
            int selected = (int) qty.getValue();

            if (itemsChosen.isEmpty()) {

                for (int i = 0; i < items.size(); i++) {

                    if (items.get(i).itemName.equals(itemName)) {

                        int q = Integer.parseInt(qty.getValue().toString());
                        double total = retailPrice * q;
                        ItemsChosen item1 = new ItemsChosen(itemName, retailPrice, q, items.get(i).quantity - q, total);

                        itemsChosen.add(item1);

                    }
                }

            } else {

                for (int i = 0; i < items.size(); i++) {

                    if (items.get(i).itemName.equals(itemName)) {

                        for (int k = 0; k < itemsChosen.size(); k++) {

                            if (itemsChosen.get(k).name.equals(itemName)) {

                                int q = Integer.parseInt(qty.getValue().toString());
                                double total = retailPrice * q;
                                itemsChosen.get(k).ammount += q;
//                                items.get(i).quantity -= q;
                                itemsChosen.get(k).total += total;

                                nameMatch = true;
                                run = false;

                                break;
                            }

                            run = true;
                            nameMatch = false;

                        }

                    }

                }

            }

            if (nameMatch == false && run == true) {
                for (int i = 0; i < items.size(); i++) {
                    if (items.get(i).itemName.equals(itemName)) {

                        int q = Integer.parseInt(qty.getValue().toString());
                        double total = retailPrice * q;
                        ItemsChosen item1 = new ItemsChosen(itemName, retailPrice, q, items.get(i).quantity - q, total);
                        itemsChosen.add(item1);
                    }
                }
            }

            for (int i = 0; i < items.size(); i++) {
                if (items.get(i).itemName.equals(itemName)) {

                    items.get(i).quantity -= selected;

                    if (items.get(i).quantity > 0) {
                        model.setMaximum(items.get(i).quantity);
                        qty.setValue(1);
                    } else {
                        qty.setEnabled(false);
                        add.setEnabled(false);
                    }
                }
            }

        }));

//        if (state.hasAccount == false) {
//            qty.setEnabled(false);
//            add.setEnabled(false);
//        }
        imageLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                moreInformation(categoryName, categoryDescription, itemName, itemDescription, retailPrice, quantity, imageData, state);
            }
        });

        itemMade.add(imageLabel, BorderLayout.WEST);
        itemMade.add(information, BorderLayout.CENTER);
        itemMade.add(control, BorderLayout.EAST);

        return itemMade;
    }

    public void moreInformation(String categoryName, String categoryDescription, String itemName, String itemDescription, double retailPrice, int quantity, byte[] imageData, ClassStates state) {

        JFrame frame = new JFrame("Comic Information");

        frame.setSize(600, 510);
        String color = "#3B3B3B";
        Color backGround = Color.decode(color);
        frame.getContentPane().setBackground(backGround);
        frame.setLayout(null);

        BufferedImage img = null;
        try {

            img = ImageIO.read(new ByteArrayInputStream(imageData));

        } catch (Exception x) {
            x.printStackTrace();
        }

        JLabel imageLabel = new JLabel();
        imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 240, 330)));

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Category: " + categoryName));
        information.add(new JLabel("CategoryDescription: " + categoryDescription));
        information.add(new JLabel("ItemName: " + itemName));
        information.add(new JLabel("<html><div style='width:150px;'>ItemDescription: " + itemDescription + "</div></html>"));
        information.add(new JLabel("Price: " + retailPrice));

        //add the bounds to the items
        imageLabel.setBounds(20, 50, 240, 330);
        information.setBounds(300, 120, 250, 260);

        //add the items to the frame
        frame.add(imageLabel);
        frame.add(information, BorderLayout.CENTER);

        //this is for the frame
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setVisible(true);

    }

    public void removeDup(ArrayList<Discount> discountList) {
        Set<String> seenCodes = new HashSet<>();
        Iterator<Discount> iterator = discountList.iterator();

        while (iterator.hasNext()) {
            Discount d = iterator.next();
            if (seenCodes.contains(d.code)) {
                iterator.remove();
            } else {
                seenCodes.add(d.code);
            }
        }
    }

    public void addItemToTabel(DefaultTableModel model, String name, double price, int amount) {
        model.addRow(new Object[]{name, price, amount, "+", "-"});
    }

    JComboBox<String> startMonth;
    JComboBox<Integer> startDay;
    JComboBox<Integer> startYear;

    JComboBox endMonth;
    JComboBox<Integer> endDay;
    JComboBox<Integer> endYear;

    JComboBox startMonth2;
    JComboBox<Integer> startDay2;
    JComboBox<Integer> startYear2;

    JComboBox startMonth3;
    JComboBox<Integer> startDay3;
    JComboBox<Integer> startYear3;

    String[] months = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

    /**
     * This method is for the reports.
     * @param state 
     */
    public void reportsPanel(ClassStates state) {

        Label title1 = new Label("Sales Total");
        Label title2 = new Label("Inventory");

        Button logout = new Button("Back");
        Button help = new Button("Help");

        Button weekly = new Button("Weekly");
        Button daily = new Button("Daily");
        Button monthly = new Button("Monthy");

        Button itemsAvailable = new Button("Currently Available");
        Button itemsNeedRestock = new Button("Need Restock");
        Button allItems = new Button("All Items");

        Label startLabel = new Label("Start Date");
        startLabel.setBounds(190, 50, 250, 25);

        Label startLabel2 = new Label("End Date");
        startLabel2.setBounds(190, 150, 250, 25);

        Label startLabel3 = new Label("start week");
        startLabel3.setBounds(200, 240, 250, 25);

        Button customerReports = new Button("Customer");

        logout.setBounds(20, 620, 120, 40);
        title1.setBounds(20, 30, 250, 25);
        title2.setBounds(600, 30, 250, 25);
        help.setBounds(850, 600, 150, 60);
        customerReports.setBounds(650, 600, 150, 60);

        daily.setBounds(20, 100, 120, 40);
        weekly.setBounds(20, 290, 120, 40);
        monthly.setBounds(20, 465, 120, 40);

        itemsAvailable.setBounds(580, 100, 210, 40);
        itemsNeedRestock.setBounds(580, 290, 180, 40);
        allItems.setBounds(580, 465, 120, 40);

        startMonth = new JComboBox(months);
        startDay = new JComboBox();
        startYear = new JComboBox();

        endMonth = new JComboBox(months);
        endDay = new JComboBox();
        endYear = new JComboBox();

        startMonth2 = new JComboBox(months);
        startDay2 = new JComboBox();
        startYear2 = new JComboBox();

        startMonth3 = new JComboBox(months);
        startDay3 = new JComboBox();
        startYear3 = new JComboBox();

        int year = Calendar.getInstance().get(Calendar.YEAR);
        for (int i = year; i <= year + 5; i++) {
            startYear.addItem(i);
            endYear.addItem(i);

            startYear2.addItem(i);
            startYear3.addItem(i);

        }

        startMonth.setBounds(180, 100, 70, 30);
        startDay.setBounds(270, 100, 70, 30);
        startYear.setBounds(360, 100, 70, 30);

        endMonth.setBounds(180, 200, 70, 30);
        endDay.setBounds(270, 200, 70, 30);
        endYear.setBounds(360, 200, 70, 30);

        startMonth2.setBounds(180, 290, 70, 30);
        startDay2.setBounds(270, 290, 70, 30);
        startYear2.setBounds(360, 290, 70, 30);

        startMonth3.setBounds(180, 465, 70, 30);
        startYear3.setBounds(270, 465, 70, 30);

        startMonth.addActionListener(
                (e) -> {
                    monthDays(startMonth, startDay, startYear);
                }
        );

        startYear.addActionListener(
                (e) -> {
                    monthDays(startMonth, startDay, startYear);
                }
        );

        endMonth.addActionListener(
                (e) -> {
                    monthDays(endMonth, endDay, endYear);
                }
        );

        endYear.addActionListener(
                (e) -> {
                    monthDays(endMonth, endDay, endYear);
                }
        );

        startMonth2.addActionListener(
                (e) -> {
                    monthDays(startMonth2, startDay2, startYear2);
                }
        );

        startYear2.addActionListener(
                (e) -> {
                    monthDays(startMonth2, startDay2, startYear2);
                }
        );

        startMonth3.addActionListener(
                (e) -> {
                    monthDays(startMonth3, startDay3, startYear3);
                }
        );

        startYear3.addActionListener(
                (e) -> {
                    monthDays(startMonth3, startDay3, startYear3);
                }
        );

        state.reportsPanel.add(startMonth);
        state.reportsPanel.add(startDay);
        state.reportsPanel.add(startYear);

        state.reportsPanel.add(endMonth);
        state.reportsPanel.add(endDay);
        state.reportsPanel.add(endYear);

        state.reportsPanel.add(startMonth2);
        state.reportsPanel.add(startDay2);
        state.reportsPanel.add(startYear2);

        state.reportsPanel.add(startMonth3);
        state.reportsPanel.add(startYear3);

        state.reportsPanel.add(startLabel2);
        state.reportsPanel.add(title2);
        state.reportsPanel.add(help);
        state.reportsPanel.add(title1);
        state.reportsPanel.add(logout);
        state.reportsPanel.add(startLabel);

        state.reportsPanel.add(startLabel3);
//        state.reportsPanel.add(startLabel4);

        state.reportsPanel.add(weekly);
        state.reportsPanel.add(daily);
        state.reportsPanel.add(monthly);

        state.reportsPanel.add(itemsAvailable);
        state.reportsPanel.add(itemsNeedRestock);
        state.reportsPanel.add(allItems);
        state.reportsPanel.add(customerReports);

        daily.addActionListener((e -> {

            try {

                int dayStart = (int) startDay.getSelectedItem();
                int monthStart = (int) startMonth.getSelectedIndex() + 1;
                int yearStart = (int) startYear.getSelectedItem();

                LocalDate picked1 = LocalDate.of(yearStart, monthStart, dayStart);

                int dayEnd = (int) endDay.getSelectedItem();
                int monthEnd = (int) endMonth.getSelectedIndex() + 1;
                int yearEnd = (int) endYear.getSelectedItem();

                LocalDate picked2 = LocalDate.of(yearEnd, monthEnd, dayEnd);

                sql.getSalesTotal(salesTotal, picked1, picked2);
                html.generateReport(salesTotal, title, firstName, lastName);

                state.reportsPanel.removeAll();
                this.reportsPanel(state);

            } catch (Exception x) {

                x.printStackTrace();

            }

        }));

        weekly.addActionListener((e -> {

            try {

                int dayStart = (int) startDay2.getSelectedItem();
                int monthStart = (int) startMonth2.getSelectedIndex() + 1;
                int yearStart = (int) startYear2.getSelectedItem();

                LocalDate picked1 = LocalDate.of(yearStart, monthStart, dayStart);

                LocalDate weekStart = picked1.with(DayOfWeek.MONDAY);
                LocalDate weekEnd = weekStart.plusDays(6);

                sql.getSalesTotal(salesTotal, weekStart, weekEnd);
                html.generateReport2(salesTotal, title, firstName, lastName);

                state.reportsPanel.removeAll();
                this.reportsPanel(state);

            } catch (Exception x) {

                x.printStackTrace();

            }

        }));

        monthly.addActionListener((e -> {

            try {

                int month3 = (int) startMonth3.getSelectedIndex() + 1;
                int year3 = (int) startYear3.getSelectedItem();

                YearMonth ym = YearMonth.of(year3, month3);

                LocalDate monthStart = ym.atDay(1);
                LocalDate monthEnd = ym.atEndOfMonth();

                sql.getSalesTotal(salesTotal, monthStart, monthEnd);
                html.generateReport3(salesTotal, title, firstName, lastName);

                state.reportsPanel.removeAll();
                this.reportsPanel(state);

            } catch (Exception x) {

                x.printStackTrace();

            }

        }));

        itemsAvailable.addActionListener((e -> {

            sql.getInventory(inventoryList);
            html.generateInventoryReport(inventoryList, title, firstName, lastName);

            state.reportsPanel.removeAll();
            this.reportsPanel(state);
        }));

        itemsNeedRestock.addActionListener((e -> {

            sql.getInventory2(inventoryList);
            html.generateInventoryReport2(inventoryList, title, firstName, lastName);

            state.reportsPanel.removeAll();
            this.reportsPanel(state);
        }));

        allItems.addActionListener((e -> {

            sql.getInventory3(inventoryList);
            html.generateInventoryReport3(inventoryList, title, firstName, lastName);

            state.reportsPanel.removeAll();
            this.reportsPanel(state);
        }));

        logout.addActionListener((e -> {
            state.reportsPanel.removeAll();
            managerPanel(state);
        }));

        customerReports.addActionListener((e -> {
            state.reportsPanel.removeAll();
            chooseEmployeeReport(state);
        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/ReportPanel.pdf");
        }));

        state.change("reportsPanel");

    }

    public void chooseEmployeeReport(ClassStates state) {

        Label title = new Label("Choose employee for report");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(335, 65, 550, 500);
        title.setBounds(500, 20, 450, 30);
        help.setBounds(850, 620, 150, 40);

        //the items added to the panel  
        state.reportsPanelChoose.add(logout);
        state.reportsPanelChoose.add(mainScroll);
        state.reportsPanelChoose.add(title);
        state.reportsPanelChoose.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < employeeList.size(); i++) {

            if (employeeList.get(i).position.equals("Customer")) {
                itemsPanel.add(makeCustomerReportsChoose(employeeList.get(i).position, employeeList.get(i).title, employeeList.get(i).firstName, employeeList.get(i).middileName, employeeList.get(i).lastName, employeeList.get(i).suffix, employeeList.get(i).address1, employeeList.get(i).address2, employeeList.get(i).address3, employeeList.get(i).city, employeeList.get(i).zipCode,
                        employeeList.get(i).state, employeeList.get(i).email, employeeList.get(i).phonePrimary, employeeList.get(i).phoneSecondary, employeeList.get(i).image, employeeList.get(i).personDeleted, employeeList.get(i).userName, employeeList.get(i).accountDisabled, employeeList.get(i).accountDeleted, state));
                mainScroll.revalidate();
                mainScroll.repaint();
            }

        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {
            state.reportsPanelChoose.removeAll();
            this.reportsPanel(state);

        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/ReportsCustomerChoose.pdf");
        }));

        state.change("reportsPanelChoose");
    }

    JComboBox<String> startMonth4;
    JComboBox<Integer> startDay4;
    JComboBox<Integer> startYear4;

    JComboBox endMonth4;
    JComboBox<Integer> endDay4;
    JComboBox<Integer> endYear4;

    JComboBox startMonth5;
    JComboBox<Integer> startDay5;
    JComboBox<Integer> startYear5;

    JComboBox startMonth6;
    JComboBox<Integer> startDay6;
    JComboBox<Integer> startYear6;

    String[] months2 = new String[]{"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};

    public void reportsCustomerPanel(ClassStates state) {

        Label title1 = new Label("Sales Total");

        Button logout = new Button("Back");
        Button help = new Button("Help");

        Button weekly = new Button("Weekly");
        Button daily = new Button("Daily");
        Button monthly = new Button("Monthy");

        Label startLabel = new Label("Start Date");
        startLabel.setBounds(190, 50, 250, 25);

        Label startLabel2 = new Label("End Date");
        startLabel2.setBounds(190, 150, 250, 25);

        Label startLabel3 = new Label("start week");
        startLabel3.setBounds(200, 240, 250, 25);

        logout.setBounds(20, 620, 120, 40);
        title1.setBounds(20, 30, 250, 25);

        help.setBounds(850, 600, 150, 60);

        daily.setBounds(20, 100, 120, 40);
        weekly.setBounds(20, 290, 120, 40);
        monthly.setBounds(20, 465, 120, 40);

        startMonth4 = new JComboBox(months2);
        startDay4 = new JComboBox();
        startYear4 = new JComboBox();

        endMonth4 = new JComboBox(months2);
        endDay4 = new JComboBox();
        endYear4 = new JComboBox();

        startMonth5 = new JComboBox(months2);
        startDay5 = new JComboBox();
        startYear5 = new JComboBox();

        startMonth6 = new JComboBox(months2);
        startDay6 = new JComboBox();
        startYear6 = new JComboBox();

        int year = Calendar.getInstance().get(Calendar.YEAR);
        for (int i = year; i <= year + 5; i++) {
            startYear4.addItem(i);
            endYear4.addItem(i);

            startYear5.addItem(i);
            startYear6.addItem(i);

        }

        startMonth4.setBounds(180, 100, 70, 30);
        startDay4.setBounds(270, 100, 70, 30);
        startYear4.setBounds(360, 100, 70, 30);

        endMonth4.setBounds(180, 200, 70, 30);
        endDay4.setBounds(270, 200, 70, 30);
        endYear4.setBounds(360, 200, 70, 30);

        startMonth5.setBounds(180, 290, 70, 30);
        startDay5.setBounds(270, 290, 70, 30);
        startYear5.setBounds(360, 290, 70, 30);

        startMonth6.setBounds(180, 465, 70, 30);
        startYear6.setBounds(270, 465, 70, 30);

        startMonth4.addActionListener(
                (e) -> {
                    monthDays(startMonth4, startDay4, startYear4);
                }
        );

        startYear4.addActionListener(
                (e) -> {
                    monthDays(startMonth4, startDay4, startYear4);
                }
        );

        endMonth4.addActionListener(
                (e) -> {
                    monthDays(endMonth4, endDay4, endYear4);
                }
        );

        endYear4.addActionListener(
                (e) -> {
                    monthDays(endMonth4, endDay4, endYear4);
                }
        );

        startMonth5.addActionListener(
                (e) -> {
                    monthDays(startMonth5, startDay5, startYear5);
                }
        );

        startYear5.addActionListener(
                (e) -> {
                    monthDays(startMonth5, startDay5, startYear5);
                }
        );

        startMonth6.addActionListener(
                (e) -> {
                    monthDays(startMonth6, startDay6, startYear6);
                }
        );

        startYear6.addActionListener(
                (e) -> {
                    monthDays(startMonth6, startDay6, startYear6);
                }
        );

        state.reportsPanelCustomer.add(startMonth4);
        state.reportsPanelCustomer.add(startDay4);
        state.reportsPanelCustomer.add(startYear4);

        state.reportsPanelCustomer.add(endMonth4);
        state.reportsPanelCustomer.add(endDay4);
        state.reportsPanelCustomer.add(endYear4);

        state.reportsPanelCustomer.add(startMonth5);
        state.reportsPanelCustomer.add(startDay5);
        state.reportsPanelCustomer.add(startYear5);

        state.reportsPanelCustomer.add(startMonth6);
        state.reportsPanelCustomer.add(startYear6);

        state.reportsPanelCustomer.add(startLabel2);

        state.reportsPanelCustomer.add(help);
        state.reportsPanelCustomer.add(title1);
        state.reportsPanelCustomer.add(logout);
        state.reportsPanelCustomer.add(startLabel);

        state.reportsPanelCustomer.add(startLabel3);
//        state.reportsPanel.add(startLabel4);

        state.reportsPanelCustomer.add(weekly);
        state.reportsPanelCustomer.add(daily);
        state.reportsPanelCustomer.add(monthly);

        daily.addActionListener((e -> {

            try {

                int dayStart = (int) startDay4.getSelectedItem();
                int monthStart = (int) startMonth4.getSelectedIndex() + 1;
                int yearStart = (int) startYear4.getSelectedItem();

                LocalDate picked1 = LocalDate.of(yearStart, monthStart, dayStart);

                int dayEnd = (int) endDay4.getSelectedItem();
                int monthEnd = (int) endMonth4.getSelectedIndex() + 1;
                int yearEnd = (int) endYear4.getSelectedItem();

                LocalDate picked2 = LocalDate.of(yearEnd, monthEnd, dayEnd);

                sql.getCustomerSalesTotal(customerTotal, picked1, picked2, userNameReportCustomerChoose);
                html.generateReportCustomers(customerTotal, title, firstName, lastName, customerPosition, customerReportFirstName, customerReportLastName);

                state.reportsPanelCustomer.removeAll();
                this.reportsCustomerPanel(state);

            } catch (Exception x) {

                x.printStackTrace();

            }

        }));

        weekly.addActionListener((e -> {

            try {

                int dayStart = (int) startDay5.getSelectedItem();
                int monthStart = (int) startMonth5.getSelectedIndex() + 1;
                int yearStart = (int) startYear5.getSelectedItem();

                LocalDate picked1 = LocalDate.of(yearStart, monthStart, dayStart);

                LocalDate weekStart = picked1.with(DayOfWeek.MONDAY);
                LocalDate weekEnd = weekStart.plusDays(6);

                sql.getCustomerSalesTotal(customerTotal, weekStart, weekEnd, userNameReportCustomerChoose);
                html.generateReportCustomers2(customerTotal, title, firstName, lastName, customerPosition, customerReportFirstName, customerReportLastName);
                state.reportsPanelCustomer.removeAll();
                this.reportsCustomerPanel(state);

            } catch (Exception x) {

                x.printStackTrace();

            }

        }));

        monthly.addActionListener((e -> {

            try {

                int month3 = (int) startMonth6.getSelectedIndex() + 1;
                int year3 = (int) startYear6.getSelectedItem();

                YearMonth ym = YearMonth.of(year3, month3);

                LocalDate monthStart = ym.atDay(1);
                LocalDate monthEnd = ym.atEndOfMonth();

                sql.getCustomerSalesTotal(customerTotal, monthStart, monthEnd, userNameReportCustomerChoose);
                html.generateReportCustomers3(customerTotal, title, firstName, lastName, customerPosition, customerReportFirstName, customerReportLastName);

                state.reportsPanelCustomer.removeAll();
                this.reportsCustomerPanel(state);

            } catch (Exception x) {

                x.printStackTrace();

            }

        }));

        logout.addActionListener((e -> {
            state.reportsPanelCustomer.removeAll();
            chooseEmployeeReport(state);
        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/ReportsCustomer.pdf");
        }));

        state.change("reportsPanelCustomer");

    }

    String userNameReportCustomerChoose = "";
    String customerPosition = "";
    String customerReportFirstName = "";
    String customerReportLastName = "";

    public JPanel makeCustomerReportsChoose(String position, String title, String firstName, String middileName, String lastName, String suffix, String address1, String address2, String address3, String city, String zipCode,
            String state, String email, String phonePrimary, String phoneSecondary, byte[] image, int personDeleted, String userName, int accountDisabled, int accountDeleted, ClassStates states) {

//        String color = "";
        String accountDisabledS = "";
        String accountDeletedS = "";

        if (accountDisabled == 1) {
            accountDisabledS = "Yes";
//           color = "#C23E34";
        }

        if (accountDeleted == 1) {
            accountDeletedS = "Yes";
//           color = "#C23E34";
        }

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel imageLabel = new JLabel();
        BufferedImage img = null;

        if (image != null) {
            try {
                img = ImageIO.read(new ByteArrayInputStream(image));
            } catch (Exception x) {
                x.printStackTrace();
            }
            imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));
        }

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Position: " + position));
        information.add(new JLabel("Name: " + firstName + " " + lastName));
        information.add(new JLabel("UserName: " + userName));

//        Color backGround = Color.decode(color);
        if (accountDisabled == 1) {
            information.add(new JLabel("AccountDisabled: " + accountDisabledS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDisabled: " + "No")).setForeground(Color.BLACK);
        }

        if (accountDeleted == 1) {
            information.add(new JLabel("AccountDeleted: " + accountDeletedS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDeleted: " + "No")).setForeground(Color.BLACK);
        }

        Button update = new Button("Choose");
        JPanel control = new JPanel();
        control.add(update);

        update.addActionListener((e -> {

//            UpdateItem item = new UpdateItem(firstName, userName);
//            
//            updateList.clear();
//            updateList.add(item);
            userNameReportCustomerChoose = "";
            userNameReportCustomerChoose = userName;

            customerPosition = "";
            customerPosition = position;

            customerReportFirstName = "";
            customerReportFirstName = firstName;

            customerReportLastName = "";
            customerReportLastName = lastName;

            states.reportsPanelChoose.removeAll();
            reportsCustomerPanel(states);

        }));

        employeeMade.add(imageLabel, BorderLayout.WEST);
        employeeMade.add(information, BorderLayout.CENTER);
        employeeMade.add(control, BorderLayout.EAST);

        return employeeMade;
    }

    public void monthDays(JComboBox<String> month, JComboBox<Integer> day, JComboBox<Integer> year) {

        int monthComboBox = month.getSelectedIndex();
        Integer selectedYear = (Integer) year.getSelectedItem();

        GregorianCalendar calendar = new GregorianCalendar(selectedYear, monthComboBox, 1);
        int monthDays = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);

        day.removeAll();
        for (int i = 1; i <= monthDays; i++) {
            day.addItem(i);
        }
    }

    public void manageDiscounts(ClassStates state) {

        Label title = new Label("Manage Discounts");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");
        Button updateCustomer = new Button("Update Discount");
        Button removeCustomer = new Button("Remove Discount");
        Button addCustomer = new Button("Add Discount");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(500, 65, 550, 500);

        updateCustomer.setBounds(20, 20, 200, 40);
        removeCustomer.setBounds(20, 90, 215, 40);
        addCustomer.setBounds(20, 165, 215, 40);

        title.setBounds(490, 20, 300, 30);

        help.setBounds(850, 600, 150, 60);

        //the items added to the panel  
        state.manageDiscountsPanel.add(logout);
        state.manageDiscountsPanel.add(mainScroll);
        state.manageDiscountsPanel.add(updateCustomer);
        state.manageDiscountsPanel.add(removeCustomer);
        state.manageDiscountsPanel.add(addCustomer);
        state.manageDiscountsPanel.add(title);
        state.manageDiscountsPanel.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < discountList2.size(); i++) {

//            if((employeeList.get(i).position.equals("Customer"))){
            itemsPanel.add(makeDiscount(discountList2.get(i).discountid, discountList2.get(i).code, discountList2.get(i).codeDes, discountList2.get(i).level, discountList2.get(i).inventoryID, discountList2.get(i).discountType,
                    discountList2.get(i).discountPercent, discountList2.get(i).discountDollar, discountList2.get(i).start, discountList2.get(i).end, discountList2.get(i).disabled));
            mainScroll.revalidate();
            mainScroll.repaint();
//            }

        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {
            state.manageDiscountsPanel.removeAll();
            managerPanel(state);
        }));

        updateCustomer.addActionListener((e -> {
            state.manageDiscountsPanel.removeAll();
            updateDscountItemChoose(state);
        }));
        removeCustomer.addActionListener((e -> {
            state.manageDiscountsPanel.removeAll();
            removeDiscount(state);
        }));
        addCustomer.addActionListener((e -> {
            state.manageDiscountsPanel.removeAll();
            addDiscountChoose(state);
        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/ManageDiscounts.pdf");
        }));

        state.change("manageDiscount");
    }

    public void removeDiscount(ClassStates state) {

        Label title = new Label("Remove Discount");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(335, 65, 550, 500);
        title.setBounds(400, 20, 270, 30);
        help.setBounds(850, 620, 150, 40);

        //the items added to the panel  
        state.removeDiscountsPanel.add(logout);
        state.removeDiscountsPanel.add(mainScroll);
        state.removeDiscountsPanel.add(title);
        state.removeDiscountsPanel.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < discountList2.size(); i++) {
            itemsPanel.add(makeDiscountRemove(discountList2.get(i).discountid, discountList2.get(i).code, discountList2.get(i).codeDes, discountList2.get(i).level, discountList2.get(i).inventoryID, discountList2.get(i).discountType,
                    discountList2.get(i).discountPercent, discountList2.get(i).discountDollar, discountList2.get(i).start, discountList2.get(i).end, state, discountList2.get(i).disabled));
            mainScroll.revalidate();
            mainScroll.repaint();
        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {
            state.removeDiscountsPanel.removeAll();
            manageDiscounts(state);
        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/RemoveDiscount.pdf");
        }));

        state.change("removeDiscount");

    }

    public JPanel makeDiscountRemove(int discountid, String code, String codeDes, int level, int inventoryID, int discountType, double discountPercent, double discountDollar, LocalDate start, LocalDate end, ClassStates state, int disabled) {

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        DateTimeFormatter formater = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String formattedStart = start.format(formater);
        String formattedEnd = end.format(formater);

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Code: " + code));
        information.add(new JLabel("Description: " + codeDes));
        information.add(new JLabel("Level: " + level));
        information.add(new JLabel("InventoryID: " + inventoryID));
        information.add(new JLabel("DiscountType: " + discountType));
        information.add(new JLabel("DiscountPercent: " + discountPercent));
        information.add(new JLabel("DiscountDollar: " + discountDollar));
        information.add(new JLabel("StartDate: " + formattedStart));
        information.add(new JLabel("EndDate: " + formattedEnd));

        if (disabled == 1) {
            information.add(new JLabel("DiscountDisabled: " + "Yes")).setForeground(Color.red);
        }

        Button add = new Button("Remove");
        JPanel control = new JPanel();
        control.add(add);

        add.addActionListener((e -> {

            sql.removeDiscount(discountid);
            sql.getInfoDiscounts(discountList2);

            state.removeDiscountsPanel.removeAll();
            this.removeDiscount(state);

        }));

        employeeMade.add(information, BorderLayout.CENTER);
        employeeMade.add(control, BorderLayout.EAST);

        return employeeMade;
    }

    public void updateDscountItemChoose2(ClassStates state, ButtonGroup button) {

        Label title = new Label("Choose Item to add discount");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(335, 65, 550, 500);
        title.setBounds(350, 20, 450, 30);
        help.setBounds(850, 620, 150, 40);

        //the items added to the panel  
        state.updateDiscountsChoosePanel2.add(logout);
        state.updateDiscountsChoosePanel2.add(mainScroll);
        state.updateDiscountsChoosePanel2.add(title);
        state.updateDiscountsChoosePanel2.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < items2.size(); i++) {
            itemsPanel.add(makeDiscountUpdateItem(items2.get(i).categoryName, items2.get(i).categoryDescription, items2.get(i).itemName, items2.get(i).itemDescription, items2.get(i).retailPrice, items2.get(i).quantity, items2.get(i).image, state, items2.get(i).restockThreshold));
            mainScroll.revalidate();
            mainScroll.repaint();
        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {
            button.clearSelection();
            state.updateDiscountsChoosePanel2.removeAll();
            state.change("updateDiscount");

        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/UpdateDiscount.pdf");
        }));

        state.change("updateDiscountChoose2");

    }

    public JPanel makeDiscountUpdateItem(String categoryName, String categoryDescription, String itemName, String itemDescription, double retailPrice, int quantity, byte[] imageData, ClassStates state, int quantityThreshold) {

        String needRestock = "";
        String color = "";

        if (quantity <= quantityThreshold) {
            needRestock = "Yes";
            color = "#C23E34";
        } else {
            needRestock = "No";
            color = "#0D0D0D";
        }

        JPanel itemMade = new JPanel(new BorderLayout(8, 0));
        itemMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        BufferedImage img = null;
        try {

            img = ImageIO.read(new ByteArrayInputStream(imageData));

        } catch (Exception x) {
            x.printStackTrace();
        }

        JLabel imageLabel = new JLabel();
        imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Category: " + categoryName));
        information.add(new JLabel("ItemName: " + itemName));
        information.add(new JLabel("<html><div style='width:150px;'>ItemDescription: " + itemDescription + "</div></html>"));
        information.add(new JLabel("Price: " + retailPrice));

        Color backGround = Color.decode(color);
        information.add(new JLabel("Need Restock: " + needRestock)).setForeground(backGround);

        Button add = new Button("Add");
        JPanel control = new JPanel();
        control.add(add);

        add.addActionListener((e -> {

            itemNameForUpdate = "";
            itemDesForItem = "";
            itemNameForUpdate = itemName;
            itemDesForItem = itemDescription;

            state.updateDiscountsChoosePanel2.removeAll();
            state.change("updateDiscount");

        }));

        itemMade.add(imageLabel, BorderLayout.WEST);
        itemMade.add(information, BorderLayout.CENTER);
        itemMade.add(control, BorderLayout.EAST);

        return itemMade;
    }

    int discountIDChoose = 0;

    public JPanel makeDiscountUpdate(int discountid, String code, String codeDes, int level, int inventoryID, int discountType, double discountPercent, double discountDollar, LocalDate start, LocalDate end, ClassStates state, int disabled) {

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        DateTimeFormatter formater = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String formattedStart = start.format(formater);
        String formattedEnd = end.format(formater);

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Code: " + code));
        information.add(new JLabel("Description: " + codeDes));
        information.add(new JLabel("Level: " + level));
        information.add(new JLabel("InventoryID: " + inventoryID));
        information.add(new JLabel("DiscountType: " + discountType));
        information.add(new JLabel("DiscountPercent: " + discountPercent));
        information.add(new JLabel("DiscountDollar: " + discountDollar));
        information.add(new JLabel("StartDate: " + formattedStart));
        information.add(new JLabel("EndDate: " + formattedEnd));

        if (disabled == 1) {
            information.add(new JLabel("DiscountDisabled: " + "Yes")).setForeground(Color.red);
        }

        Button add = new Button("Update");
        JPanel control = new JPanel();
        control.add(add);

        add.addActionListener((e -> {

            discountIDString = 0;
            discountIDString = discountid;
            discountIDChoose = 0;
            discountIDChoose = discountid;

            state.updateDiscountsChoosePanel.removeAll();
            addDiscountUpdate(state);

        }));

        employeeMade.add(information, BorderLayout.CENTER);
        employeeMade.add(control, BorderLayout.EAST);

        return employeeMade;
    }

    public JPanel makeDiscountUpdateChoose(int discountid, String code, String codeDes, int level, int inventoryID, int discountType, double discountPercent, double discountDollar, LocalDate start, LocalDate end, ClassStates state) {

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        DateTimeFormatter formater = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String formattedStart = start.format(formater);
        String formattedEnd = end.format(formater);

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Code: " + code));
        information.add(new JLabel("Description: " + codeDes));
        information.add(new JLabel("Level: " + level));
        information.add(new JLabel("InventoryID: " + inventoryID));
        information.add(new JLabel("DiscountType: " + discountType));
        information.add(new JLabel("DiscountPercent: " + discountPercent));
        information.add(new JLabel("DiscountDollar: " + discountDollar));
        information.add(new JLabel("StartDate: " + formattedStart));
        information.add(new JLabel("EndDate: " + formattedEnd));

        Button add = new Button("Choose");
        JPanel control = new JPanel();
        control.add(add);

        add.addActionListener((e -> {

//              discountIDString = 0;  
//              discountIDString = discountid;
//               
//              state.updateDiscountsChoosePanel.removeAll();
//              addDiscountUpdate(state);
        }));

        employeeMade.add(information, BorderLayout.CENTER);
        employeeMade.add(control, BorderLayout.EAST);

        return employeeMade;
    }

    public void updateDscountItemChoose(ClassStates state) {

        Label title = new Label("Choose discount to update");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(335, 65, 550, 500);
        title.setBounds(350, 20, 450, 30);
        help.setBounds(850, 620, 150, 40);

        //the items added to the panel  
        state.updateDiscountsChoosePanel.add(logout);
        state.updateDiscountsChoosePanel.add(mainScroll);
        state.updateDiscountsChoosePanel.add(title);
        state.updateDiscountsChoosePanel.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < discountList2.size(); i++) {
            itemsPanel.add(makeDiscountUpdate(discountList2.get(i).discountid, discountList2.get(i).code, discountList2.get(i).codeDes, discountList2.get(i).level, discountList2.get(i).inventoryID, discountList2.get(i).discountType,
                    discountList2.get(i).discountPercent, discountList2.get(i).discountDollar, discountList2.get(i).start, discountList2.get(i).end, state, discountList2.get(i).disabled));
            mainScroll.revalidate();
            mainScroll.repaint();
        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {

            state.updateDiscountsChoosePanel.removeAll();
            manageDiscounts(state);

        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/UpdateDiscountChoose.pdf");
        }));

        state.change("updateDiscountChoose");

    }

    JLabel discountCodeCheck2 = new JLabel();
    JLabel descriptionCheck2 = new JLabel();
    JLabel discountLevelCheck2 = new JLabel();
    JLabel discountPercentageCheck2 = new JLabel();
    JLabel discountDollarCheck2 = new JLabel();
    JLabel startDateCheck2 = new JLabel();
    JLabel endDateCheck2 = new JLabel();

    boolean discountCodeBool2;
    boolean descriptionBool2;
    boolean discountPercentageBool2;
    boolean discountDollarBool2;
    boolean startDateBool2;
    boolean endDateBool2;

    boolean discountLevel2;
    boolean discountTypeBool2;
    int discountIDString = 0;
    String itemNameForUpdate = "";
    String itemDesForItem = "";
    boolean discountDisabled;

    public void addDiscountUpdate(ClassStates state) {

        discountLevel2 = false;
        discountTypeBool2 = false;
        discountDisabled = false;

        state.wrong.setText("");

        //textfields
        TextField discountCode = new TextField();
        TextField description = new TextField();

        TextField discountPercentage = new TextField();

        TextField discountDollar = new TextField();

        TextField startDate = new TextField();
        TextField endDate = new TextField();

        //labels
        Label discountCodeLabel = new Label("Code");
        Label descriptionLabel = new Label("Description");
//        Label discountLevelLabel = new Label("Discount Level");
//      Label inventoryID = new Label("Inventory ID");

        Label discountPercentageLabel = new Label("Discount Percent");
//        discountPercentageLabel.setVisible(false);
        Label discountDollarLabel = new Label("Discount Dollar");
//        discountDollarLabel.setVisible(false);

        Label startDateLabel = new Label("Start Date");

        Label endDateLabel = new Label("End Date");

        for (int i = 0; i < discountList2.size(); i++) {
            if (discountList2.get(i).discountid == discountIDChoose) {

                discountCode.setText(discountList2.get(i).code);
                description.setText(discountList2.get(i).codeDes);
                discountPercentage.setText(Double.toString(discountList2.get(i).discountPercent * 100));
                discountDollar.setText(Double.toString(discountList2.get(i).discountDollar));

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

                String s = discountList2.get(i).start.format(formatter);
                String e = discountList2.get(i).end.format(formatter);

                startDate.setText(s);
                endDate.setText(e);

                break;
            }

        }

        //labels
        //buttons
        Button back = new Button("Back");
        Button submit = new Button("Submit");

        Button help1 = new Button("Help");

        discountPercentage.setVisible(false);
        discountDollar.setVisible(false);
        discountPercentageCheck2.setVisible(false);
        discountDollarCheck2.setVisible(false);
        discountPercentageLabel.setVisible(false);
        discountDollarLabel.setVisible(false);

        back.setBounds(20, 620, 120, 40);
        submit.setBounds(170, 620, 120, 40);
//        submit.setVisible(false); 
        help1.setBounds(850, 600, 150, 60);

        discountCode.setBounds(300, 30, 210, 40);
        description.setBounds(300, 100, 210, 40);
//        discountLevel.setBounds(300, 170, 210, 40); 
        discountPercentage.setBounds(300, 240, 210, 40);
        discountDollar.setBounds(300, 315, 210, 40);
        startDate.setBounds(250, 390, 210, 40);
        endDate.setBounds(300, 470, 210, 40);

        //for the textfile labels
        discountCodeLabel.setBounds(100, 30, 280, 40);
        descriptionLabel.setBounds(100, 100, 280, 40);
//        discountLevelLabel.setBounds(100, 170, 280, 40);
        discountPercentageLabel.setBounds(100, 240, 280, 40);
        discountDollarLabel.setBounds(100, 315, 280, 40);
        startDateLabel.setBounds(100, 390, 280, 40);
        endDateLabel.setBounds(100, 470, 280, 40);

        discountCodeCheck2.setBounds(520, 32, 20, 20);
        descriptionCheck2.setBounds(520, 100, 20, 20);
//        discountLevelCheck.setBounds(520, 170, 20, 20);
        discountPercentageCheck2.setBounds(520, 240, 20, 20);
        discountDollarCheck2.setBounds(520, 315, 20, 20);
        startDateCheck2.setBounds(520, 390, 20, 20);
        endDateCheck2.setBounds(520, 470, 20, 20);

        discountCodeCheck2.setBackground(Color.GREEN);
        descriptionCheck2.setBackground(Color.GREEN);
//        discountLevelCheck.setBackground(Color.red);
        discountPercentageCheck2.setBackground(Color.GREEN);
        discountDollarCheck2.setBackground(Color.GREEN);
        startDateCheck2.setBackground(Color.GREEN);
        endDateCheck2.setBackground(Color.GREEN);

        discountCodeCheck2.setOpaque(true);
        descriptionCheck2.setOpaque(true);
//        discountLevelCheck.setOpaque(true);
        discountPercentageCheck2.setOpaque(true);
        discountDollarCheck2.setOpaque(true);
        startDateCheck2.setOpaque(true);
        endDateCheck2.setOpaque(true);

        state.updateDiscountsPanel.add(help1);

        state.updateDiscountsPanel.add(discountCode);
        state.updateDiscountsPanel.add(description);
//        state.addDiscountsPanel.add(discountLevel);
        state.updateDiscountsPanel.add(discountPercentage);
        state.updateDiscountsPanel.add(discountDollar);
        state.updateDiscountsPanel.add(startDate);
        state.updateDiscountsPanel.add(endDate);

        state.updateDiscountsPanel.add(back);
        state.updateDiscountsPanel.add(submit);

        //this is the stuff for the user information 
        state.updateDiscountsPanel.add(discountCodeLabel);
        state.updateDiscountsPanel.add(descriptionLabel);
//        state.addDiscountsPanel.add(discountLevelLabel);
        state.updateDiscountsPanel.add(discountPercentageLabel);
        state.updateDiscountsPanel.add(discountDollarLabel);
        state.updateDiscountsPanel.add(startDateLabel);
        state.updateDiscountsPanel.add(endDateLabel);

        //this will be validater checkers 
        state.updateDiscountsPanel.add(discountCodeCheck2);
        state.updateDiscountsPanel.add(descriptionCheck2);
        state.updateDiscountsPanel.add(discountLevelCheck2);
        state.updateDiscountsPanel.add(discountPercentageCheck2);
        state.updateDiscountsPanel.add(discountDollarCheck2);
        state.updateDiscountsPanel.add(startDateCheck2);
        state.updateDiscountsPanel.add(endDateCheck2);

        discountCode.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateCode2(discountCode);

                if (valid == true) {
                    discountCodeBool2 = true;
                    discountCodeCheck2.setBackground(Color.GREEN);

                } else {
                    discountCodeCheck2.setBackground(Color.RED);
                    discountCodeBool2 = false;
                }
            }
        });

        description.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateDes2(description);

                if (valid == true) {
                    descriptionBool2 = true;
                    descriptionCheck2.setBackground(Color.GREEN);

                } else {
                    descriptionBool2 = false;
                    descriptionCheck2.setBackground(Color.RED);

                }
            }
        });

        discountPercentage.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validatePercentage2(discountPercentage);

                if (valid == true) {
                    discountPercentageBool2 = true;
                    discountPercentageCheck2.setBackground(Color.GREEN);

                } else {
                    discountPercentageBool2 = false;
                    discountPercentageCheck2.setBackground(Color.RED);
                }
            }
        });

        discountDollar.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateDollar2(discountDollar);

                if (valid == true) {
                    discountDollarBool2 = true;
                    discountDollarCheck2.setBackground(Color.GREEN);

                } else {

                    discountDollarBool2 = false;
                    discountDollarCheck2.setBackground(Color.RED);
                }
            }
        });

        startDate.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateStartDate2(startDate);

                if (valid == true) {
                    startDateBool2 = true;
                    startDateCheck2.setBackground(Color.GREEN);

                } else {
                    startDateBool2 = false;
                    startDateCheck2.setBackground(Color.RED);
                }
            }
        });

        endDate.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateEndDate2(endDate);

                if (valid == true) {
                    endDateBool2 = true;
                    endDateCheck2.setBackground(Color.GREEN);

                } else {
                    endDateBool2 = false;
                    endDateCheck2.setBackground(Color.RED);

                }
            }
        });

        Font font1 = new Font("Arial", Font.PLAIN, 20);
        String color = "#262626";
        Color backGround = Color.decode(color);

        JLabel positionWrong = new JLabel("");
        positionWrong.setText("Discount Disabled");
        positionWrong.setForeground(Color.WHITE);
        JRadioButton yes = new JRadioButton("Yes");
        JRadioButton no = new JRadioButton("No");

        ButtonGroup group = new ButtonGroup();
        group.add(yes);
        group.add(no);

        JLabel positionWrong3 = new JLabel("");
        positionWrong3.setText("Discount Level");
        positionWrong3.setForeground(Color.WHITE);
        JRadioButton yes3 = new JRadioButton("Cart");
        JRadioButton no3 = new JRadioButton("Item");

        ButtonGroup group3 = new ButtonGroup();
        group3.add(yes3);
        group3.add(no3);

        JLabel positionWrong2 = new JLabel("");
        positionWrong2.setText("Discount Type");
        positionWrong2.setForeground(Color.WHITE);
        JRadioButton yes2 = new JRadioButton("Percent");
        JRadioButton no2 = new JRadioButton("Dollar");

        ButtonGroup group2 = new ButtonGroup();
        group2.add(yes2);
        group2.add(no2);

        positionWrong.setBounds(370, 600, 150, 20);

        positionWrong3.setBounds(700, 5, 280, 40);

        positionWrong2.setBounds(700, 200, 150, 20);

        yes.setBounds(310, 620, 120, 40);
        yes.setFont(font1);
        yes.setForeground(Color.WHITE);
        yes.setBackground(backGround);

        no.setBounds(460, 620, 120, 40);
        no.setFont(font1);
        no.setForeground(Color.WHITE);
        no.setBackground(backGround);

        yes3.setBounds(670, 40, 120, 40);
        yes3.setFont(font1);
        yes3.setForeground(Color.WHITE);
        yes3.setBackground(backGround);

        no3.setBounds(800, 40, 120, 40);
        no3.setFont(font1);
        no3.setForeground(Color.WHITE);
        no3.setBackground(backGround);

        yes2.setBounds(670, 250, 120, 40);
        yes2.setFont(font1);
        yes2.setForeground(Color.WHITE);
        yes2.setBackground(backGround);

        no2.setBounds(800, 250, 120, 40);
        no2.setFont(font1);
        no2.setForeground(Color.WHITE);
        no2.setBackground(backGround);

        state.updateDiscountsPanel.add(yes);
        state.updateDiscountsPanel.add(no);
        state.updateDiscountsPanel.add(positionWrong);

        state.updateDiscountsPanel.add(positionWrong3);
        state.updateDiscountsPanel.add(yes3);
        state.updateDiscountsPanel.add(no3);

        state.updateDiscountsPanel.add(positionWrong2);
        state.updateDiscountsPanel.add(yes2);
        state.updateDiscountsPanel.add(no2);

        ActionListener listenButton = new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == yes) {
                    discountDisabled = true;
                } else if (e.getSource() == no) {
                    discountDisabled = false;
                }
            }
        };

        yes.addActionListener(listenButton);
        no.addActionListener(listenButton);

        ActionListener listenButton2 = new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == yes3) {
                    discountLevel2 = true;
                } else if (e.getSource() == no3) {
                    discountLevel2 = false;
                    updateDscountItemChoose2(state, group3);
                }
            }
        };

        yes3.addActionListener(listenButton2);
        no3.addActionListener(listenButton2);

        ActionListener listenButton3 = new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == yes2) {
                    discountTypeBool2 = true;

                    discountPercentage.setVisible(true);
                    discountDollar.setVisible(false);
                    discountPercentageCheck2.setVisible(true);
                    discountDollarCheck2.setVisible(false);
                    discountPercentageLabel.setVisible(true);
                    discountDollarLabel.setVisible(false);
                } else if (e.getSource() == no2) {
                    discountTypeBool2 = false;

                    discountPercentage.setVisible(false);
                    discountDollar.setVisible(true);
                    discountPercentageCheck2.setVisible(false);
                    discountDollarCheck2.setVisible(true);
                    discountPercentageLabel.setVisible(false);
                    discountDollarLabel.setVisible(true);
                }
            }
        };

        yes2.addActionListener(listenButton3);
        no2.addActionListener(listenButton3);

        submit.addActionListener((e -> {

            sql.updateDiscountInfo(discountCode, description, discountLevel, discountTypeBool, itemNameForUpdate, itemDesForItem, discountPercentage, discountDollar, startDate, endDate, discountLevel2, discountTypeBool2, itemNameForUpdate, itemDesForItem, discountDisabled, group, group3, group2, yes, no, yes3, no3, yes2, no2, discountIDString);
            sql.getInfoDiscounts(discountList2);

            state.updateDiscountsPanel.removeAll();
            manageDiscounts(state);

        }));

        back.addActionListener((e -> {

            state.updateDiscountsPanel.removeAll();
            this.manageDiscounts(state);

        }));

        help1.addActionListener((e -> {
            state.openPdf("app/Help_Files/UpdatePanleDiscount.pdf");
        }));

        state.change("updateDiscount");

    }

    boolean discountLevel;
    boolean discountTypeBool;
    String itemNameString = "";
    String itemDesString = "";
    String discountTypeString = "";

    public void addDiscountChoose(ClassStates state) {

        discountLevel = false;
        discountTypeBool = false;

        Label title = new Label("Choose discount level");

        Button cart = new Button("Cart");
        Button item = new Button("Item");
        Button logout = new Button("Back");

        cart.setBounds(460, 250, 160, 60);
        item.setBounds(460, 420, 160, 60);
        logout.setBounds(20, 620, 120, 40);
        title.setBounds(370, 100, 450, 30);

        state.addDiscountsChoosePanel.add(cart);
        state.addDiscountsChoosePanel.add(item);
        state.addDiscountsChoosePanel.add(logout);
        state.addDiscountsChoosePanel.add(title);

        Button help = new Button("Help");
        help.setBounds(850, 600, 150, 60);
        state.addDiscountsChoosePanel.add(help);

//      this is where the listeners are   
        logout.addActionListener((e -> {
            state.addDiscountsChoosePanel.removeAll();
            manageDiscounts(state);
        }));

        cart.addActionListener((e -> {
            discountLevel = true;
            discountTypeBool = true;
            state.addDiscountsChoosePanel.removeAll();
            addDiscount(state);
        }));

        item.addActionListener((e -> {
            discountLevel = false;
            discountTypeBool = false;
            state.addDiscountsChoosePanel.removeAll();
            addDscountItemChoose(state);
        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/DiscountAddLevel.pdf");
        }));

        state.change("addDiscountChoose");
    }

    JLabel discountCodeCheck = new JLabel();
    JLabel descriptionCheck = new JLabel();
    JLabel discountLevelCheck = new JLabel();
    JLabel discountPercentageCheck = new JLabel();
    JLabel discountDollarCheck = new JLabel();
    JLabel startDateCheck = new JLabel();
    JLabel endDateCheck = new JLabel();
    JLabel discountTypeLabelCheck = new JLabel();

    boolean discountCodeBool;
    boolean descriptionBool;
    boolean discountPercentageBool;
    boolean discountDollarBool;
    boolean startDateBool;
    boolean endDateBool;

    /**
     * This method is for adding a discounts.
     * @param state 
     */
    public void addDiscount(ClassStates state) {

        discountPercentageBool = true;
        discountDollarBool = true;

        state.wrong.setText("");

        //textfields
        TextField discountCode = new TextField();
        TextField description = new TextField();

        TextField discountPercentage = new TextField();

        TextField discountDollar = new TextField();

        TextField startDate = new TextField();
        TextField endDate = new TextField();

        JRadioButton yes = new JRadioButton("Decimal");
        JRadioButton no = new JRadioButton("Dollar");

        JLabel radio = new JLabel("Select Discount Type");

        ButtonGroup group = new ButtonGroup();
        group.add(yes);
        group.add(no);

        radio.setBounds(150, 170, 150, 20);
        radio.setForeground(Color.WHITE);

        Font font1 = new Font("Arial", Font.PLAIN, 20);
        String color = "#262626";
        Color backGround = Color.decode(color);

        yes.setBounds(300, 170, 120, 40);
        yes.setFont(font1);
        yes.setForeground(Color.WHITE);
        yes.setBackground(backGround);

        no.setBounds(430, 170, 120, 40);
        no.setFont(font1);
        no.setForeground(Color.WHITE);
        no.setBackground(backGround);

        //labels
        Label discountCodeLabel = new Label("Code");
        Label descriptionLabel = new Label("Description");
//        Label discountLevelLabel = new Label("Discount Level");
//      Label inventoryID = new Label("Inventory ID");

        Label discountPercentageLabel = new Label("Discount Percent");
//        discountPercentageLabel.setVisible(false);
        Label discountDollarLabel = new Label("Discount Dollar");
//        discountDollarLabel.setVisible(false);

        Label startDateLabel = new Label("Start Date");

        Label endDateLabel = new Label("End Date");

        //labels
        //buttons
        Button back = new Button("Back");
        Button submit = new Button("Submit");

        Button help1 = new Button("Help");

        discountPercentage.setVisible(false);
        discountDollar.setVisible(false);
        discountPercentageCheck.setVisible(false);
        discountDollarCheck.setVisible(false);
        discountPercentageLabel.setVisible(false);
        discountDollarLabel.setVisible(false);

        back.setBounds(20, 620, 120, 40);
        submit.setBounds(170, 620, 120, 40);
        submit.setVisible(false);
        help1.setBounds(850, 600, 150, 60);

        discountCode.setBounds(300, 30, 210, 40);
        description.setBounds(300, 100, 210, 40);
//        discountLevel.setBounds(300, 170, 210, 40); 
        discountPercentage.setBounds(300, 240, 210, 40);
        discountDollar.setBounds(300, 315, 210, 40);
        startDate.setBounds(250, 390, 210, 40);
        endDate.setBounds(300, 470, 210, 40);

        //for the textfile labels
        discountCodeLabel.setBounds(100, 30, 280, 40);
        descriptionLabel.setBounds(100, 100, 280, 40);
//        discountLevelLabel.setBounds(100, 170, 280, 40);

        discountPercentageLabel.setBounds(100, 240, 280, 40);

        discountDollarLabel.setBounds(100, 315, 280, 40);

        startDateLabel.setBounds(100, 390, 280, 40);
        endDateLabel.setBounds(100, 470, 280, 40);

        discountTypeLabelCheck.setBounds(550, 170, 20, 20);
        discountTypeLabelCheck.setBackground(Color.red);
        discountTypeLabelCheck.setOpaque(true);

        discountCodeCheck.setBounds(520, 32, 20, 20);
        descriptionCheck.setBounds(520, 100, 20, 20);
//        discountLevelCheck.setBounds(520, 170, 20, 20);
        discountPercentageCheck.setBounds(520, 240, 20, 20);
        discountDollarCheck.setBounds(520, 315, 20, 20);
        startDateCheck.setBounds(520, 390, 20, 20);
        endDateCheck.setBounds(520, 470, 20, 20);

        discountCodeCheck.setBackground(Color.red);
        descriptionCheck.setBackground(Color.red);
//        discountLevelCheck.setBackground(Color.red);
        discountPercentageCheck.setBackground(Color.green);
        discountDollarCheck.setBackground(Color.green);
        startDateCheck.setBackground(Color.red);
        endDateCheck.setBackground(Color.red);

        discountCodeCheck.setOpaque(true);
        descriptionCheck.setOpaque(true);
//        discountLevelCheck.setOpaque(true);
        discountPercentageCheck.setOpaque(true);
        discountDollarCheck.setOpaque(true);
        startDateCheck.setOpaque(true);
        endDateCheck.setOpaque(true);

        state.addDiscountsPanel.add(help1);

        state.addDiscountsPanel.add(discountCode);
        state.addDiscountsPanel.add(description);
//        state.addDiscountsPanel.add(discountLevel);
        state.addDiscountsPanel.add(discountPercentage);
        state.addDiscountsPanel.add(discountDollar);
        state.addDiscountsPanel.add(startDate);
        state.addDiscountsPanel.add(endDate);

        state.addDiscountsPanel.add(back);
        state.addDiscountsPanel.add(submit);

        //this is the stuff for the user information 
        state.addDiscountsPanel.add(discountCodeLabel);
        state.addDiscountsPanel.add(descriptionLabel);
//        state.addDiscountsPanel.add(discountLevelLabel);

        state.addDiscountsPanel.add(discountPercentageLabel);
        state.addDiscountsPanel.add(discountDollarLabel);

        state.addDiscountsPanel.add(startDateLabel);
        state.addDiscountsPanel.add(endDateLabel);

        //this will be validater checkers 
        state.addDiscountsPanel.add(discountCodeCheck);
        state.addDiscountsPanel.add(descriptionCheck);
        state.addDiscountsPanel.add(discountLevelCheck);

        state.addDiscountsPanel.add(discountPercentageCheck);
        state.addDiscountsPanel.add(discountDollarCheck);

        state.addDiscountsPanel.add(startDateCheck);
        state.addDiscountsPanel.add(endDateCheck);

        state.addDiscountsPanel.add(discountTypeLabelCheck);
        state.addDiscountsPanel.add(yes);
        state.addDiscountsPanel.add(no);
        state.addDiscountsPanel.add(radio);

//                discountPercentage.setVisible(false);
//        discountDollar.setVisible(false); 
//        discountPercentageCheck.setVisible(false); 
//        discountDollarCheck.setVisible(false);  
//        discountPercentageLabel.setVisible(false);
//        discountDollarLabel.setVisible(false);
        ActionListener listenButton = new ActionListener() {

            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == yes) {
                    discountTypeBool = true;
                    discountTypeString = "True";
                    discountTypeLabelCheck.setBackground(Color.GREEN);

                    discountPercentage.setVisible(true);
                    discountDollar.setVisible(false);
                    discountPercentageCheck.setVisible(true);
                    discountDollarCheck.setVisible(false);
                    discountPercentageLabel.setVisible(true);
                    discountDollarLabel.setVisible(false);

                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);
                } else if (e.getSource() == no) {
                    discountTypeBool = true;
                    discountTypeString = "False";
                    discountTypeLabelCheck.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);
                    discountPercentage.setVisible(false);
                    discountDollar.setVisible(true);
                    discountPercentageCheck.setVisible(false);
                    discountDollarCheck.setVisible(true);
                    discountPercentageLabel.setVisible(false);
                    discountDollarLabel.setVisible(true);

                }

            }

        };

        yes.addActionListener(listenButton);
        no.addActionListener(listenButton);

        discountCode.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateCode(discountCode);

                if (valid == true) {
                    discountCodeBool = true;
                    discountCodeCheck.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);

                } else {
                    discountCodeCheck.setBackground(Color.RED);
                    discountCodeBool = false;
                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);
                }
            }
        });

        description.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateDes(description);

                if (valid == true) {
                    descriptionBool = true;
                    descriptionCheck.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);

                } else {
                    descriptionBool = false;
                    descriptionCheck.setBackground(Color.RED);
                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);

                }
            }
        });

        discountPercentage.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validatePercentage(discountPercentage);

                if (valid == true) {
                    discountPercentageBool = true;
                    discountPercentageCheck.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);

                } else {
                    discountPercentageBool = false;
                    discountPercentageCheck.setBackground(Color.RED);
                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);
                }
            }
        });

        discountDollar.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateDollar(discountDollar);

                if (valid == true) {
                    discountDollarBool = true;
                    discountDollarCheck.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);

                } else {

                    discountDollarBool = false;
                    discountDollarCheck.setBackground(Color.RED);
                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);
                }
            }
        });

        startDate.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateStartDate(startDate);

                if (valid == true) {
                    startDateBool = true;
                    startDateCheck.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);

                } else {
                    startDateBool = false;
                    startDateCheck.setBackground(Color.RED);
                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);
                }
            }
        });

        endDate.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateEndDate(endDate);

                if (valid == true) {
                    endDateBool = true;
                    endDateCheck.setBackground(Color.GREEN);
                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);

                } else {
                    endDateBool = false;
                    endDateCheck.setBackground(Color.RED);
                    validate.validateSubmit(discountCodeBool, descriptionBool, discountPercentageBool, discountDollarBool, startDateBool, endDateBool, submit, discountTypeBool, discountTypeString);

                }
            }
        });

        submit.addActionListener((e -> {

            sql.updateDiscount(discountCode, description, discountLevel, discountTypeBool, itemNameString, itemDesString, discountPercentage, discountDollar, startDate, endDate, group, yes, no);
            sql.getInfoDiscounts(discountList2);

            state.addDiscountsPanel.removeAll();
            manageDiscounts(state);

        }));

        back.addActionListener((e -> {

            state.addDiscountsPanel.removeAll();
            this.manageDiscounts(state);

        }));

        help1.addActionListener((e -> {
            state.openPdf("app/Help_Files/AddDiscountPanel.pdf");
        }));

        state.change("addDiscount");

    }

    public void addDscountItemChoose(ClassStates state) {

        Label title = new Label("Choose Item to add discount");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(335, 65, 550, 500);
        title.setBounds(350, 20, 450, 30);
        help.setBounds(850, 620, 150, 40);

        //the items added to the panel  
        state.addDiscountsChooseItemPanel.add(logout);
        state.addDiscountsChooseItemPanel.add(mainScroll);
        state.addDiscountsChooseItemPanel.add(title);
        state.addDiscountsChooseItemPanel.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < items2.size(); i++) {
            itemsPanel.add(makeDiscountAdd(items2.get(i).categoryName, items2.get(i).categoryDescription, items2.get(i).itemName, items2.get(i).itemDescription, items2.get(i).retailPrice, items2.get(i).quantity, items2.get(i).image, state, items2.get(i).restockThreshold));
            mainScroll.revalidate();
            mainScroll.repaint();
        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {

            state.addDiscountsChooseItemPanel.removeAll();
            manageDiscounts(state);

        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/AddDiscountChooseItem.pdf");
        }));

        state.change("addDiscountChooseItem");

    }

    public JPanel makeDiscountAdd(String categoryName, String categoryDescription, String itemName, String itemDescription, double retailPrice, int quantity, byte[] imageData, ClassStates state, int quantityThreshold) {

        String needRestock = "";
        String color = "";

        if (quantity <= quantityThreshold) {
            needRestock = "Yes";
            color = "#C23E34";
        } else {
            needRestock = "No";
            color = "#0D0D0D";
        }

        JPanel itemMade = new JPanel(new BorderLayout(8, 0));
        itemMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        BufferedImage img = null;
        try {

            img = ImageIO.read(new ByteArrayInputStream(imageData));

        } catch (Exception x) {
            x.printStackTrace();
        }

        JLabel imageLabel = new JLabel();
        imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Category: " + categoryName));
        information.add(new JLabel("ItemName: " + itemName));
        information.add(new JLabel("<html><div style='width:150px;'>ItemDescription: " + itemDescription + "</div></html>"));
        information.add(new JLabel("Price: " + retailPrice));

        Color backGround = Color.decode(color);
        information.add(new JLabel("Need Restock: " + needRestock)).setForeground(backGround);

        Button add = new Button("Add");
        JPanel control = new JPanel();
        control.add(add);

        add.addActionListener((e -> {
//            sql.removeItem(itemName, itemDescription); 
//            sql.getInfo(items); 
//            state.removeItemPanel.removeAll(); 
//            removeItem(state);

            itemNameString = "";
            itemDesString = "";
            itemNameString = itemName;
            itemDesString = itemDescription;

            state.addDiscountsChooseItemPanel.removeAll();
            addDiscount(state);

        }));

        itemMade.add(imageLabel, BorderLayout.WEST);
        itemMade.add(information, BorderLayout.CENTER);
        itemMade.add(control, BorderLayout.EAST);

        return itemMade;
    }

    public JPanel makeDiscount(int discountid, String code, String codeDes, int level, int inventoryID, int discountType, double discountPercent, double discountDollar, LocalDate start, LocalDate end, int discountDisabled) {

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        DateTimeFormatter formater = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String formattedStart = start.format(formater);
        String formattedEnd = end.format(formater);

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Code: " + code));
        information.add(new JLabel("Description: " + codeDes));
        information.add(new JLabel("Level: " + level));
        information.add(new JLabel("InventoryID: " + inventoryID));
        information.add(new JLabel("DiscountType: " + discountType));
        information.add(new JLabel("DiscountPercent: " + discountPercent));
        information.add(new JLabel("DiscountDollar: " + discountDollar));
        information.add(new JLabel("StartDate: " + formattedStart));
        information.add(new JLabel("EndDate: " + formattedEnd));

        if (discountDisabled == 1) {
            information.add(new JLabel("DiscountDisabled: " + "Yes")).setForeground(Color.red);
        }

        employeeMade.add(information, BorderLayout.CENTER);

        return employeeMade;
    }

    /**
     * This method displays the manage customer panel.
     * Where the manager will be able to manage the customers.
     * @param state 
     */
    public void manageCustomer(ClassStates state) {

        Label title = new Label("Manage Customers");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");
        Button updateCustomer = new Button("Update Customer");
        Button removeCustomer = new Button("Remove Customer");
        Button addCustomer = new Button("Add Customer");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(500, 65, 550, 500);

        updateCustomer.setBounds(20, 20, 200, 40);
        removeCustomer.setBounds(20, 90, 215, 40);
        addCustomer.setBounds(20, 165, 215, 40);

        title.setBounds(490, 20, 300, 30);

        help.setBounds(850, 600, 150, 60);

        //the items added to the panel  
        state.manageCustomerPanel.add(logout);
        state.manageCustomerPanel.add(mainScroll);
        state.manageCustomerPanel.add(updateCustomer);
        state.manageCustomerPanel.add(removeCustomer);
        state.manageCustomerPanel.add(addCustomer);
        state.manageCustomerPanel.add(title);
        state.manageCustomerPanel.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < employeeList.size(); i++) {

            if ((employeeList.get(i).position.equals("Customer"))) {
                itemsPanel.add(makeCustomer(employeeList.get(i).position, employeeList.get(i).title, employeeList.get(i).firstName, employeeList.get(i).middileName, employeeList.get(i).lastName, employeeList.get(i).suffix, employeeList.get(i).address1, employeeList.get(i).address2, employeeList.get(i).address3, employeeList.get(i).city, employeeList.get(i).zipCode,
                        employeeList.get(i).state, employeeList.get(i).email, employeeList.get(i).phonePrimary, employeeList.get(i).phoneSecondary, employeeList.get(i).image, employeeList.get(i).personDeleted, employeeList.get(i).userName, employeeList.get(i).accountDisabled, employeeList.get(i).accountDeleted));
                mainScroll.revalidate();
                mainScroll.repaint();
            }

        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {
            state.manageCustomerPanel.removeAll();
            managerPanel(state);
        }));

        updateCustomer.addActionListener((e -> {
            state.manageCustomerPanel.removeAll();
            updateCustomerPanel(state);
        }));
        removeCustomer.addActionListener((e -> {
            state.manageCustomerPanel.removeAll();
            removeCustomer(state);
        }));
        addCustomer.addActionListener((e -> {
            state.manageCustomerPanel.removeAll();
            addCustomer(state);
        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/ManageCustomer.pdf");
        }));

        state.change("manageCustomer");

    }

    public void removeCustomer(ClassStates state) {

        Label title = new Label("Remove Customer");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(335, 65, 550, 500);
        title.setBounds(400, 20, 270, 30);
        help.setBounds(850, 620, 150, 40);

        //the items added to the panel  
        state.removeCustomerPanel.add(logout);
        state.removeCustomerPanel.add(mainScroll);
        state.removeCustomerPanel.add(title);
        state.removeCustomerPanel.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < employeeList.size(); i++) {

            if (employeeList.get(i).position.equals("Customer")) {
                itemsPanel.add(makeCustomerRemove(employeeList.get(i).position, employeeList.get(i).title, employeeList.get(i).firstName, employeeList.get(i).middileName, employeeList.get(i).lastName, employeeList.get(i).suffix, employeeList.get(i).address1, employeeList.get(i).address2, employeeList.get(i).address3, employeeList.get(i).city, employeeList.get(i).zipCode,
                        employeeList.get(i).state, employeeList.get(i).email, employeeList.get(i).phonePrimary, employeeList.get(i).phoneSecondary, employeeList.get(i).image, employeeList.get(i).personDeleted, employeeList.get(i).userName, employeeList.get(i).accountDisabled, employeeList.get(i).accountDeleted, state));
                mainScroll.revalidate();
                mainScroll.repaint();
            }

        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {
            state.removeCustomerPanel.removeAll();
            manageCustomer(state);
        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/RemoveCustomer.pdf");
        }));

        state.change("removeCustomer");

    }

    public JPanel makeCustomerRemove(String position, String title, String firstName, String middileName, String lastName, String suffix, String address1, String address2, String address3, String city, String zipCode,
            String state, String email, String phonePrimary, String phoneSecondary, byte[] image, int personDeleted, String userName, int accountDisabled, int accountDeleted, ClassStates states) {

//        String color = "";
        String accountDisabledS = "";
        String accountDeletedS = "";

        if (accountDisabled == 1) {
            accountDisabledS = "Yes";
//           color = "#C23E34";
        }

        if (accountDeleted == 1) {
            accountDeletedS = "Yes";
//           color = "#C23E34";
        }

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel imageLabel = new JLabel();
        BufferedImage img = null;
        if (image != null) {
            try {
                img = ImageIO.read(new ByteArrayInputStream(image));
            } catch (Exception x) {
                x.printStackTrace();
            }
            imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));
        }

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Position: " + position));
        information.add(new JLabel("Name: " + firstName + " " + lastName));
        information.add(new JLabel("UserName: " + userName));
        information.add(new JLabel("Email: " + email));
        information.add(new JLabel("Phone: " + phonePrimary));

//        Color backGround = Color.decode(color);
        if (accountDisabled == 1) {
            information.add(new JLabel("AccountDisabled: " + accountDisabledS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDisabled: " + "No")).setForeground(Color.BLACK);
        }

        if (accountDeleted == 1) {
            information.add(new JLabel("AccountDeleted: " + accountDeletedS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDeleted: " + "No")).setForeground(Color.BLACK);
        }

        Button update = new Button("Remove");
        JPanel control = new JPanel();
        control.add(update);

        update.addActionListener((e -> {
            UpdateItem item = new UpdateItem(firstName, userName);
            updateList.clear();
            updateList.add(item);

            sql.removeEmployee(firstName, userName);
            sql.getInfoEmployees(employeeList);

            states.removeCustomerPanel.removeAll();
            this.removeCustomer(states);
        }));

        employeeMade.add(imageLabel, BorderLayout.WEST);
        employeeMade.add(information, BorderLayout.CENTER);
        employeeMade.add(control, BorderLayout.EAST);

        return employeeMade;
    }

    public void updateCustomerPanel(ClassStates state) {

        Label title = new Label("Choose Customer to update");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(335, 65, 550, 500);
        title.setBounds(330, 20, 450, 30);
        help.setBounds(850, 620, 150, 40);

        //the items added to the panel  
        state.updateCustomerPanel.add(logout);
        state.updateCustomerPanel.add(mainScroll);
        state.updateCustomerPanel.add(title);
        state.updateCustomerPanel.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < employeeList.size(); i++) {

            if (employeeList.get(i).position.equals("Customer")) {
                itemsPanel.add(makeCustomerUpdate(employeeList.get(i).position, employeeList.get(i).title, employeeList.get(i).firstName, employeeList.get(i).middileName, employeeList.get(i).lastName, employeeList.get(i).suffix, employeeList.get(i).address1, employeeList.get(i).address2, employeeList.get(i).address3, employeeList.get(i).city, employeeList.get(i).zipCode,
                        employeeList.get(i).state, employeeList.get(i).email, employeeList.get(i).phonePrimary, employeeList.get(i).phoneSecondary, employeeList.get(i).image, employeeList.get(i).personDeleted, employeeList.get(i).userName, employeeList.get(i).accountDisabled, employeeList.get(i).accountDeleted, state));
                mainScroll.revalidate();
                mainScroll.repaint();
            }

        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {
            state.updateCustomerPanel.removeAll();
            manageCustomer(state);

        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/UpdateCustomer.pdf");
        }));

        state.change("updateCustomer");
    }

    public void updateCustomerFinal(ClassStates state) {

        fileInput6 = null;
        file6 = null;
        passwordVisible4 = false;

        state.wrong.setText("");

        //textfields
        TextField title = new TextField();
        TextField firstName = new TextField();
        TextField middileName = new TextField();
        TextField lastName = new TextField();
        TextField suffix = new TextField();
        TextField address1 = new TextField();
        TextField address2 = new TextField();
        TextField address3 = new TextField();
        TextField city = new TextField();
        TextField zipCode = new TextField();
        TextField statePlace = new TextField();
        TextField email = new TextField();
        TextField primaryPhone = new TextField();
        TextField secondaryPhone = new TextField();

        for (int i = 0; i < employeeList.size(); i++) {
            if (employeeList.get(i).userName.equals(userNameCustomerChoose) && employeeList.get(i).position.equals("Customer")) {

                title.setText(employeeList.get(i).title);
                firstName.setText(employeeList.get(i).firstName);
                middileName.setText(employeeList.get(i).middileName);
                lastName.setText(employeeList.get(i).lastName);
                suffix.setText(employeeList.get(i).suffix);
                address1.setText(employeeList.get(i).address1);
                address2.setText(employeeList.get(i).address2);
                address3.setText(employeeList.get(i).address3);
                city.setText(employeeList.get(i).city);
                zipCode.setText(employeeList.get(i).zipCode);
                statePlace.setText(employeeList.get(i).state);
                email.setText(employeeList.get(i).email);
                primaryPhone.setText(employeeList.get(i).phonePrimary);
                secondaryPhone.setText(employeeList.get(i).phoneSecondary);

                break;
            }
        }

        //labels
        Label titleLabel = new Label("Title if any Mr. Ms. Etc...");
        Label firstNameLabel = new Label("First Name");
        Label middileLabel = new Label("Middile Name");
        Label lastNameLabel = new Label("Last Name");
        Label suffixLabel = new Label("Suffix");
        Label address1Label = new Label("Address 1");
        Label address2Label = new Label("Address 2");
        Label address3Label = new Label("Address 3");
        Label cityLabel = new Label("City");
        Label zipCodeLabel = new Label("Zip Code");
        Label statePlaceLabel = new Label("State Ex: Tx");
        Label emailLabel = new Label("Email");
        Label primaryPhoneLabel = new Label("Primary Phone");
        Label secondaryPhoneLabel = new Label("Secondary Phone");

        Font font = new Font("Arial", Font.PLAIN, 25);

        wrong4 = new JLabel("");

        wrong4.setBounds(370, 390, 400, 30);
        wrong4.setForeground(Color.RED);
        wrong4.setFont(font);

        Font font1 = new Font("Arial", Font.PLAIN, 20);
        String color = "#262626";
        Color backGround = Color.decode(color);

        //labels
        //buttons
        Button back = new Button("Back");
        Button submit = new Button("Submit");
        Button next = new Button("Submit");
        Button nextBack = new Button("Back");
        Button checkUserNameAndPassword = new Button("check");
        Button help1 = new Button("Help");
        Button help2 = new Button("Help");
        Button help3 = new Button("Help");
        Button showPassword = new Button("Show");
        Button hidePassword = new Button("Hide");

        showPassword.setBounds(810, 250, 180, 40);
        showPassword.setVisible(false);
        hidePassword.setBounds(810, 250, 180, 40);
        hidePassword.setVisible(false);

        state.updateCustomerFinal.add(showPassword);
        state.updateCustomerFinal.add(hidePassword);

        state.updateCustomerFinal.add(nextBack);
        state.updateCustomerFinal.add(checkUserNameAndPassword);

        checkUserNameAndPassword.setBounds(170, 620, 120, 40);
        checkUserNameAndPassword.setVisible(false);

        back.setBounds(20, 620, 120, 40);
        submit.setBounds(170, 620, 120, 40);
        submit.setVisible(false);
        next.setBounds(170, 620, 120, 40);

        nextBack.setBounds(20, 620, 120, 40);
        nextBack.setVisible(false);
        help1.setBounds(790, 620, 120, 40);
        help2.setVisible(true);

        help2.setBounds(790, 620, 120, 40);
        help2.setVisible(false);

        help3.setBounds(790, 620, 120, 40);
        help3.setVisible(false);

        title.setBounds(300, 30, 210, 40);
        firstName.setBounds(300, 100, 210, 40);
        middileName.setBounds(300, 170, 210, 40);
        lastName.setBounds(300, 240, 210, 40);
        suffix.setBounds(300, 315, 210, 40);
        address1.setBounds(250, 390, 210, 40);
        address2.setBounds(300, 470, 210, 40);
        address3.setBounds(300, 540, 210, 40);
        city.setBounds(750, 30, 210, 40);
        zipCode.setBounds(750, 100, 210, 40);
        statePlace.setBounds(750, 170, 210, 40);
        email.setBounds(750, 240, 210, 40);
        primaryPhone.setBounds(750, 315, 210, 40);
        secondaryPhone.setBounds(750, 390, 210, 40);

        //for the textfile labels
        titleLabel.setBounds(10, 30, 280, 40);
        firstNameLabel.setBounds(100, 100, 280, 40);
        middileLabel.setBounds(100, 170, 280, 40);
        lastNameLabel.setBounds(100, 240, 280, 40);
        suffixLabel.setBounds(100, 315, 280, 40);
        address1Label.setBounds(100, 390, 280, 40);
        address2Label.setBounds(100, 470, 280, 40);
        address3Label.setBounds(100, 540, 280, 40);
        cityLabel.setBounds(610, 30, 280, 40);
        zipCodeLabel.setBounds(640, 100, 280, 40);
        statePlaceLabel.setBounds(600, 170, 280, 40);
        emailLabel.setBounds(670, 240, 280, 40);
        primaryPhoneLabel.setBounds(580, 315, 280, 40);
        secondaryPhoneLabel.setBounds(540, 390, 280, 40);

        pfpImage4.setBounds(590, 450, 150, 200);
        pfpImage4.setOpaque(true);
        pfpImage4.setVisible(true);

        Button addImage = new Button("Add Image");

        addImage.setBounds(790, 530, 150, 60);
        state.updateCustomerFinal.add(addImage);

        firstNameCheck4.setBounds(520, 110, 20, 20);
        lastNameCheck4.setBounds(520, 250, 20, 20);
        addressCheck24.setBounds(490, 400, 20, 20);
        cityCheck4.setBounds(980, 40, 20, 20);
        zipCodeCheck4.setBounds(980, 110, 20, 20);
        stateCheck4.setBounds(980, 180, 20, 20);

        titleCheck4.setBounds(520, 35, 20, 20);
        middileNameCheck4.setBounds(520, 175, 20, 20);
        suffixCheck4.setBounds(520, 325, 20, 20);
        addressCheck24.setBounds(520, 475, 20, 20);
        addressCheck34.setBounds(520, 545, 20, 20);
        enailCheck4.setBounds(980, 240, 20, 20);
        phoneCheck14.setBounds(980, 315, 20, 20);
        phoneCheck24.setBounds(980, 390, 20, 20);

        firstNameCheck4.setBackground(Color.GREEN);
        lastNameCheck4.setBackground(Color.GREEN);
        addressCheck24.setBackground(Color.GREEN);
        cityCheck4.setBackground(Color.GREEN);
        zipCodeCheck4.setBackground(Color.GREEN);
        stateCheck4.setBackground(Color.GREEN);

        suffixCheck4.setBackground(Color.GREEN);
        addressCheck24.setBackground(Color.GREEN);
        addressCheck34.setBackground(Color.GREEN);
        enailCheck4.setBackground(Color.GREEN);
        phoneCheck14.setBackground(Color.GREEN);
        phoneCheck24.setBackground(Color.GREEN);

        titleCheck4.setBackground(Color.GREEN);
        middileNameCheck4.setBackground(Color.GREEN);
        firstNameCheck4.setOpaque(true);
        lastNameCheck4.setOpaque(true);
        addressCheck24.setOpaque(true);
        cityCheck4.setOpaque(true);
        zipCodeCheck4.setOpaque(true);
        stateCheck4.setOpaque(true);

        suffixCheck4.setOpaque(true);
        addressCheck24.setOpaque(true);
        addressCheck34.setOpaque(true);
        enailCheck4.setOpaque(true);
        phoneCheck14.setOpaque(true);
        phoneCheck24.setOpaque(true);

        titleCheck4.setOpaque(true);
        middileNameCheck4.setOpaque(true);

        addressCheck4.setBounds(490, 400, 20, 20);

        addressCheck4.setBackground(Color.GREEN);

        addressCheck4.setOpaque(true);

        state.updateCustomerFinal.add(help1);
        state.updateCustomerFinal.add(help2);
        state.updateCustomerFinal.add(help3);
        state.updateCustomerFinal.add(titleCheck4);
        state.updateCustomerFinal.add(middileNameCheck4);
        state.updateCustomerFinal.add(suffixCheck4);
        state.updateCustomerFinal.add(addressCheck24);
        state.updateCustomerFinal.add(addressCheck34);
        state.updateCustomerFinal.add(enailCheck4);
        state.updateCustomerFinal.add(phoneCheck14);
        state.updateCustomerFinal.add(phoneCheck24);

        state.updateCustomerFinal.add(back);
        state.updateCustomerFinal.add(submit);
        state.updateCustomerFinal.add(next);
        //this is the stuff for the user information
        state.updateCustomerFinal.add(title);
        state.updateCustomerFinal.add(firstName);
        state.updateCustomerFinal.add(middileName);
        state.updateCustomerFinal.add(lastName);
        state.updateCustomerFinal.add(suffix);
        state.updateCustomerFinal.add(address1);
        state.updateCustomerFinal.add(address2);
        state.updateCustomerFinal.add(address3);
        state.updateCustomerFinal.add(city);
        state.updateCustomerFinal.add(zipCode);
        state.updateCustomerFinal.add(statePlace);
        state.updateCustomerFinal.add(email);
        state.updateCustomerFinal.add(primaryPhone);
        state.updateCustomerFinal.add(secondaryPhone);
        state.updateCustomerFinal.add(titleLabel);
        state.updateCustomerFinal.add(firstNameLabel);
        state.updateCustomerFinal.add(middileLabel);
        state.updateCustomerFinal.add(lastNameLabel);
        state.updateCustomerFinal.add(suffixLabel);
        state.updateCustomerFinal.add(address1Label);
        state.updateCustomerFinal.add(address2Label);
        state.updateCustomerFinal.add(address3Label);
        state.updateCustomerFinal.add(cityLabel);
        state.updateCustomerFinal.add(zipCodeLabel);
        state.updateCustomerFinal.add(statePlaceLabel);
        state.updateCustomerFinal.add(emailLabel);
        state.updateCustomerFinal.add(primaryPhoneLabel);
        state.updateCustomerFinal.add(secondaryPhoneLabel);
        state.updateCustomerFinal.add(pfpImage4);
        //this will be validater checkers
        state.updateCustomerFinal.add(firstNameCheck4);
        state.updateCustomerFinal.add(lastNameCheck4);
        state.updateCustomerFinal.add(addressCheck4);
        state.updateCustomerFinal.add(cityCheck4);
        state.updateCustomerFinal.add(zipCodeCheck4);
        state.updateCustomerFinal.add(stateCheck4);

        accountDisabledBool4 = false;

        JLabel positionWrong = new JLabel("");
        positionWrong.setText("Account Disabled");
        JRadioButton yes = new JRadioButton("Yes");
        JRadioButton no = new JRadioButton("No");

        positionWrong.setBounds(370, 600, 150, 20);
        positionWrong.setForeground(Color.RED);

        ButtonGroup group = new ButtonGroup();
        group.add(yes);
        group.add(no);

        yes.setBounds(300, 620, 120, 40);
        yes.setFont(font1);
        yes.setForeground(Color.WHITE);
        yes.setBackground(backGround);

        no.setBounds(460, 620, 120, 40);
        no.setFont(font1);
        no.setForeground(Color.WHITE);
        no.setBackground(backGround);

        state.updateCustomerFinal.add(yes);
        state.updateCustomerFinal.add(no);
        state.updateCustomerFinal.add(positionWrong);

        addImage.addActionListener((e -> {

            fileChooser6.setDialogTitle("Select Images");
            fileChooser6.setMultiSelectionEnabled(true);
            fileChooser6.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "jpeg", "png"));

            int r = fileChooser6.showOpenDialog(null);
            if (r == JFileChooser.APPROVE_OPTION) {

                try {

                    //this is the file chosen from the file chooser
                    file6 = fileChooser6.getSelectedFile();

                    //to display the image in the pfp label
                    BufferedImage bufferedImage = ImageIO.read(file6);
                    Image pfpIcon = bufferedImage;

                    Image img = createHighQualityScaledImage(pfpIcon, 150, 200);

                    pfpImage4.setIcon(new ImageIcon(img));

                    fileInput6 = new FileInputStream(file6);

                } catch (Exception x) {
                    x.printStackTrace();
                }

            }
        }));

        title.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.titleIsValid(title);

                if (valid == true) {
                    titleBool4 = true;
                    titleCheck4.setBackground(Color.GREEN);

                } else {
                    titleCheck4.setBackground(Color.RED);
                    titleBool4 = false;
                }
            }
        });

        firstName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.nameIsValid2(firstName);

                if (valid == true) {
                    firstNameBool4 = true;
                    firstNameCheck4.setBackground(Color.GREEN);

                } else {
                    firstNameBool4 = false;
                    firstNameCheck4.setBackground(Color.RED);
                }
            }
        });

        middileName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.middileNameIsValid(middileName);

                if (valid == true) {
                    middileNameBool4 = true;
                    middileNameCheck4.setBackground(Color.GREEN);
                } else {
                    middileNameBool4 = false;
                    middileNameCheck4.setBackground(Color.RED);
                }
            }
        });

        lastName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.nameIsValid2(lastName);

                if (valid == true) {
                    lastNameBool4 = true;
                    lastNameCheck4.setBackground(Color.GREEN);

                } else {

                    lastNameBool4 = false;
                    lastNameCheck4.setBackground(Color.RED);
                }
            }
        });

        address1.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateAddress2(address1);

                if (valid == true) {
                    address1Bool4 = true;
                    addressCheck4.setBackground(Color.GREEN);
                } else {
                    address1Bool4 = false;
                    addressCheck4.setBackground(Color.RED);
                }
            }
        });

        address2.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateAddress2(address2);

                if (valid == true) {
                    address2Bool4 = true;
                    addressCheck24.setBackground(Color.GREEN);

                } else {
                    address2Bool4 = false;
                    addressCheck24.setBackground(Color.RED);
                }
            }
        });

        address3.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateAddress2(address3);

                if (valid == true) {
                    address3Bool4 = true;
                    addressCheck34.setBackground(Color.GREEN);

                } else {
                    address3Bool4 = false;
                    addressCheck34.setBackground(Color.RED);
                }
            }
        });

        city.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateCity2(city);

                if (valid == true) {
                    cityBool4 = true;
                    cityCheck4.setBackground(Color.GREEN);

                } else {
                    cityBool4 = false;
                    cityCheck4.setBackground(Color.RED);
                }
            }
        });

        zipCode.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateZipCode2(zipCode);

                if (valid == true) {
                    zipCodeBool4 = true;
                    zipCodeCheck4.setBackground(Color.GREEN);

                } else {
                    zipCodeBool4 = false;
                    zipCodeCheck4.setBackground(Color.RED);
                }
            }
        });

        statePlace.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validState2(statePlace);

                if (valid == true) {
                    statePlaceBool4 = true;
                    stateCheck4.setBackground(Color.GREEN);

                } else {
                    statePlaceBool4 = false;
                    stateCheck4.setBackground(Color.RED);
                }
            }
        });

        email.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateEmail(email);

                if (valid == true || email.getText().isEmpty()) {
                    emailBool4 = true;
                    enailCheck4.setBackground(Color.GREEN);

                } else {
                    emailBool4 = false;
                    enailCheck4.setBackground(Color.RED);
                }
            }
        });

        primaryPhone.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validatePhone(primaryPhone);

                if (valid == true || primaryPhone.getText().isEmpty()) {
                    primaryPhoneBool4 = true;
                    phoneCheck14.setBackground(Color.GREEN);

                } else {
                    primaryPhoneBool4 = false;
                    phoneCheck14.setBackground(Color.RED);
                }
            }
        });

        secondaryPhone.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validatePhone(secondaryPhone);

                if (valid == true || primaryPhone.getText().isEmpty()) {
                    secondaryPhoneBool4 = true;
                    phoneCheck24.setBackground(Color.GREEN);

                } else {
                    secondaryPhoneBool4 = false;
                    phoneCheck24.setBackground(Color.RED);
                }
            }
        });

        ActionListener listenButton = new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == yes) {
                    accountDisabledString4 = "Yes";
                } else if (e.getSource() == no) {
                    accountDisabledString4 = "No";
                }

            }

        };

        yes.addActionListener(listenButton);
        no.addActionListener(listenButton);

        next.addActionListener((e -> {

            sql.updateEmployee(updateList, title, firstName, middileName, lastName, suffix,
                    address1, address2, address3, file6, fileInput6, accountDisabledString4, city,
                    zipCode, statePlace, email, primaryPhone, secondaryPhone, yes, no);

            fileInput6 = null;
            sql.getInfoEmployees(employeeList);
            pfpImage4.setIcon(null);
            state.updateCustomerFinal.removeAll();
            updateCustomerPanel(state);

        }));

        back.addActionListener((e -> {

            pfpImage4.setIcon(null);

            if (fileInput6 == null) {

            } else {
                try {
                    fileInput6.close();

                } catch (Exception x) {
                    x.printStackTrace();
                }
            }

            help1.setVisible(true);
            help2.setVisible(false);
            help3.setVisible(false);

            next.setVisible(false);
            back.setVisible(false);
            nextBack.setVisible(true);

            state.updateCustomerFinal.removeAll();

            fileInput6 = null;

            firstNameCheck4.setVisible(true);
            lastNameCheck4.setVisible(true);
            addressCheck24.setVisible(true);
            cityCheck4.setVisible(true);
            zipCodeCheck4.setVisible(true);
            stateCheck4.setVisible(true);
            addressCheck4.setVisible(true);

            addressCheck24.setVisible(true);
            addressCheck34.setVisible(true);
            enailCheck4.setVisible(true);

            middileNameCheck4.setVisible(true);
            titleCheck4.setVisible(true);
            suffixCheck4.setVisible(true);
            phoneCheck14.setVisible(true);
            phoneCheck24.setVisible(true);

            titleBool4 = true;
            firstNameBool4 = false;
            middileNameBool4 = true;
            lastNameBool4 = true;
            suffixBool4 = true;
            address1Bool4 = false;
            address2Bool4 = true;
            address3Bool4 = true;
            cityBool4 = false;
            zipCodeBool4 = false;
            statePlaceBool4 = false;
            emailBool4 = true;
            primaryPhoneBool4 = true;
            secondaryPhoneBool4 = true;

            showPassword.setVisible(false);
            hidePassword.setVisible(false);

            updateCustomerPanel(state);

        }));

        help1.addActionListener((e -> {
            state.openPdf("app/Help_Files/CreateAccount.pdf");
        }));
        help2.addActionListener((e -> {
            state.openPdf("app/Help_Files/CreateAccountUsernamePassword.pdf");
        }));
        help3.addActionListener((e -> {
            state.openPdf("app/Help_Files/CreateAccountQuestions.pdf");
        }));

        state.change("updateCustomerFinal");

    }

    String userNameCustomerChoose = "";

    public JPanel makeCustomerUpdate(String position, String title, String firstName, String middileName, String lastName, String suffix, String address1, String address2, String address3, String city, String zipCode,
            String state, String email, String phonePrimary, String phoneSecondary, byte[] image, int personDeleted, String userName, int accountDisabled, int accountDeleted, ClassStates states) {

//        String color = "";
        String accountDisabledS = "";
        String accountDeletedS = "";

        if (accountDisabled == 1) {
            accountDisabledS = "Yes";
//           color = "#C23E34";
        }

        if (accountDeleted == 1) {
            accountDeletedS = "Yes";
//           color = "#C23E34";
        }

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel imageLabel = new JLabel();
        BufferedImage img = null;

        if (image != null) {
            try {
                img = ImageIO.read(new ByteArrayInputStream(image));
            } catch (Exception x) {
                x.printStackTrace();
            }
            imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));
        }

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Position: " + position));
        information.add(new JLabel("Name: " + firstName + " " + lastName));
        information.add(new JLabel("UserName: " + userName));
        information.add(new JLabel("Email: " + email));
        information.add(new JLabel("Phone: " + phonePrimary));

//        Color backGround = Color.decode(color);
        if (accountDisabled == 1) {
            information.add(new JLabel("AccountDisabled: " + accountDisabledS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDisabled: " + "No")).setForeground(Color.BLACK);
        }

        if (accountDeleted == 1) {
            information.add(new JLabel("AccountDeleted: " + accountDeletedS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDeleted: " + "No")).setForeground(Color.BLACK);
        }

        Button update = new Button("Update");
        JPanel control = new JPanel();
        control.add(update);

        update.addActionListener((e -> {

            UpdateItem item = new UpdateItem(firstName, userName);

            updateList.clear();
            updateList.add(item);

            userNameCustomerChoose = "";
            userNameCustomerChoose = userName;

            states.updateCustomerPanel.removeAll();
            updateCustomerFinal(states);

        }));

        employeeMade.add(imageLabel, BorderLayout.WEST);
        employeeMade.add(information, BorderLayout.CENTER);
        employeeMade.add(control, BorderLayout.EAST);

        return employeeMade;
    }

    public void addCustomer(ClassStates state) {

        fileInput5 = null;
        file5 = null;
        passwordVisible3 = false;

        state.wrong.setText("");

        //textfields
        TextField title = new TextField();
        TextField firstName = new TextField();
        TextField middileName = new TextField();
        TextField lastName = new TextField();
        TextField suffix = new TextField();
        TextField address1 = new TextField();
        TextField address2 = new TextField();
        TextField address3 = new TextField();
        TextField city = new TextField();
        TextField zipCode = new TextField();
        TextField statePlace = new TextField();
        TextField email = new TextField();
        TextField primaryPhone = new TextField();
        TextField secondaryPhone = new TextField();

        //labels
        Label titleLabel = new Label("Title if any Mr. Ms. Etc...");
        Label firstNameLabel = new Label("First Name");
        Label middileLabel = new Label("Middile Name");
        Label lastNameLabel = new Label("Last Name");
        Label suffixLabel = new Label("Suffix");
        Label address1Label = new Label("Address 1");
        Label address2Label = new Label("Address 2");
        Label address3Label = new Label("Address 3");
        Label cityLabel = new Label("City");
        Label zipCodeLabel = new Label("Zip Code");
        Label statePlaceLabel = new Label("State Ex: Tx");
        Label emailLabel = new Label("Email");
        Label primaryPhoneLabel = new Label("Primary Phone");
        Label secondaryPhoneLabel = new Label("Secondary Phone");

        Font font = new Font("Arial", Font.PLAIN, 25);

        //textfield
        JTextField userName = new JTextField();
        JPasswordField password = new JPasswordField();

        Label userNameLable = new Label("Enter a UserName:");
        Label passwordLable = new Label("Enter a Password:");

        userName.setFont(font);
        password.setFont(font);
        userName.setBounds(500, 105, 300, 40);
        password.setBounds(500, 250, 300, 40);
        userName.setVisible(false);
        password.setVisible(false);

        //for the labels
        userNameLable.setFont(new Font("Italic", Font.ITALIC, 25));
        userNameLable.setForeground(Color.WHITE);
        userNameLable.setBounds(250, 100, 220, 40);
//        userNameLable.setOpaque(true);

        passwordLable.setFont(new Font("Italic", Font.ITALIC, 25));
        passwordLable.setForeground(Color.WHITE);
        passwordLable.setBounds(250, 250, 220, 40);
//        passwordLable.setOpaque(true);

        userNameLable.setVisible(false);
        passwordLable.setVisible(false);

        wrong3 = new JLabel("");

        wrong3.setBounds(370, 390, 400, 30);
        wrong3.setForeground(Color.RED);
        wrong3.setFont(font);

        JRadioButton set1Q1 = new JRadioButton("What is your favorite Color?");
        JRadioButton set1Q2 = new JRadioButton("Your favorite Toy''s name?");
        JRadioButton set1Q3 = new JRadioButton("Your Pet''s name?");

        ButtonGroup group1 = new ButtonGroup();
        group1.add(set1Q1);
        group1.add(set1Q2);
        group1.add(set1Q3);

        JRadioButton set2Q1 = new JRadioButton("Your Home Town name?");
        JRadioButton set2Q2 = new JRadioButton("Your mother''s first name?");
        JRadioButton set2Q3 = new JRadioButton("Your favorite Football Team?");

        ButtonGroup group2 = new ButtonGroup();
        group2.add(set2Q1);
        group2.add(set2Q2);
        group2.add(set2Q3);

        JRadioButton set3Q1 = new JRadioButton("What is your favorite food?");
        JRadioButton set3Q2 = new JRadioButton("Favorite place to vacation?");
        JRadioButton set3Q3 = new JRadioButton("Name of your favorite book?");

        ButtonGroup group3 = new ButtonGroup();
        group3.add(set3Q1);
        group3.add(set3Q2);
        group3.add(set3Q3);

        Font font1 = new Font("Arial", Font.PLAIN, 20);
        String color = "#262626";
        Color backGround = Color.decode(color);

        set1Q1.setBounds(100, 250, 350, 30);
        set1Q1.setFont(font1);
        set1Q1.setForeground(Color.WHITE);
        set1Q1.setBackground(backGround);

        set1Q2.setBounds(100, 300, 350, 30);
        set1Q2.setFont(font1);
        set1Q2.setForeground(Color.WHITE);
        set1Q2.setBackground(backGround);

        set1Q3.setBounds(100, 350, 350, 30);
        set1Q3.setFont(font1);
        set1Q3.setForeground(Color.WHITE);
        set1Q3.setBackground(backGround);

        set2Q1.setBounds(100, 250, 350, 30);
        set2Q1.setFont(font1);
        set2Q1.setForeground(Color.WHITE);
        set2Q1.setBackground(backGround);

        set2Q2.setBounds(100, 300, 350, 30);
        set2Q2.setFont(font1);
        set2Q2.setForeground(Color.WHITE);
        set2Q2.setBackground(backGround);

        set2Q3.setBounds(100, 350, 350, 30);
        set2Q3.setFont(font1);
        set2Q3.setForeground(Color.WHITE);
        set2Q3.setBackground(backGround);

        set3Q1.setBounds(100, 250, 350, 30);
        set3Q1.setFont(font1);
        set3Q1.setForeground(Color.WHITE);
        set3Q1.setBackground(backGround);

        set3Q2.setBounds(100, 300, 350, 30);
        set3Q2.setFont(font1);
        set3Q2.setForeground(Color.WHITE);
        set3Q2.setBackground(backGround);

        set3Q3.setBounds(100, 350, 350, 30);
        set3Q3.setFont(font1);
        set3Q3.setForeground(Color.WHITE);
        set3Q3.setBackground(backGround);

        set1Q1.setVisible(false);
        set1Q2.setVisible(false);
        set1Q3.setVisible(false);

        set2Q1.setVisible(false);
        set2Q2.setVisible(false);
        set2Q3.setVisible(false);

        set3Q1.setVisible(false);
        set3Q2.setVisible(false);
        set3Q3.setVisible(false);

        state.addCustomerPanel.add(userNameLable);
        state.addCustomerPanel.add(passwordLable);
        state.addCustomerPanel.add(userName);
        state.addCustomerPanel.add(password);

        userNamePasswordCheck3 = new JLabel("");
        passwordCheckNew3 = new JLabel("");

        userNamePasswordCheck3.setBounds(230, 390, 725, 30);
        userNamePasswordCheck3.setForeground(Color.RED);
        userNamePasswordCheck3.setFont(font);

        passwordCheckNew3.setBounds(230, 450, 600, 30);
        passwordCheckNew3.setForeground(Color.RED);
        passwordCheckNew3.setFont(font);

        state.addCustomerPanel.add(wrong3);

        state.addCustomerPanel.add(set1Q1);
        state.addCustomerPanel.add(set1Q2);
        state.addCustomerPanel.add(set1Q3);

        state.addCustomerPanel.add(set2Q1);
        state.addCustomerPanel.add(set2Q2);
        state.addCustomerPanel.add(set2Q3);

        state.addCustomerPanel.add(set3Q1);
        state.addCustomerPanel.add(set3Q2);
        state.addCustomerPanel.add(set3Q3);

        Label instructionsQ = new Label("Select a security question then answer. Click next when done.");

        instructionsQ.setBounds(250, 100, 710, 40);
        instructionsQ.setVisible(false);

        TextField answer = new TextField();

        answer.setBounds(550, 350, 350, 40);
        answer.setVisible(false);

        Button nextQuestion = new Button("next Question");
        nextQuestion.setBounds(170, 620, 180, 40);
        nextQuestion.setVisible(false);

        state.addCustomerPanel.add(answer);
        state.addCustomerPanel.add(instructionsQ);
        state.addCustomerPanel.add(nextQuestion);

        //labels
        //buttons
        Button back = new Button("Back");
        Button submit = new Button("Submit");
        Button next = new Button("Next");
        Button nextBack = new Button("Back");
        Button checkUserNameAndPassword = new Button("check");
        Button help1 = new Button("Help");
        Button help2 = new Button("Help");
        Button help3 = new Button("Help");
        Button showPassword = new Button("Show");
        Button hidePassword = new Button("Hide");

        showPassword.setBounds(810, 250, 180, 40);
        showPassword.setVisible(false);
        hidePassword.setBounds(810, 250, 180, 40);
        hidePassword.setVisible(false);

        state.addCustomerPanel.add(showPassword);
        state.addCustomerPanel.add(hidePassword);

        state.addCustomerPanel.add(nextBack);
        state.addCustomerPanel.add(checkUserNameAndPassword);

        checkUserNameAndPassword.setBounds(170, 620, 120, 40);
        checkUserNameAndPassword.setVisible(false);

        back.setBounds(20, 620, 120, 40);
        submit.setBounds(170, 620, 120, 40);
        submit.setVisible(false);
        next.setBounds(170, 620, 120, 40);
        next.setVisible(false);
        nextBack.setBounds(20, 620, 120, 40);
        nextBack.setVisible(false);
        help1.setBounds(790, 620, 120, 40);
        help2.setVisible(true);

        help2.setBounds(790, 620, 120, 40);
        help2.setVisible(false);

        help3.setBounds(790, 620, 120, 40);
        help3.setVisible(false);

        title.setBounds(300, 30, 210, 40);
        firstName.setBounds(300, 100, 210, 40);
        middileName.setBounds(300, 170, 210, 40);
        lastName.setBounds(300, 240, 210, 40);
        suffix.setBounds(300, 315, 210, 40);
        address1.setBounds(250, 390, 210, 40);
        address2.setBounds(300, 470, 210, 40);
        address3.setBounds(300, 540, 210, 40);
        city.setBounds(750, 30, 210, 40);
        zipCode.setBounds(750, 100, 210, 40);
        statePlace.setBounds(750, 170, 210, 40);
        email.setBounds(750, 240, 210, 40);
        primaryPhone.setBounds(750, 315, 210, 40);
        secondaryPhone.setBounds(750, 390, 210, 40);

        //for the textfile labels
        titleLabel.setBounds(10, 30, 280, 40);
        firstNameLabel.setBounds(100, 100, 280, 40);
        middileLabel.setBounds(100, 170, 280, 40);
        lastNameLabel.setBounds(100, 240, 280, 40);
        suffixLabel.setBounds(100, 315, 280, 40);
        address1Label.setBounds(100, 390, 280, 40);
        address2Label.setBounds(100, 470, 280, 40);
        address3Label.setBounds(100, 540, 280, 40);
        cityLabel.setBounds(610, 30, 280, 40);
        zipCodeLabel.setBounds(640, 100, 280, 40);
        statePlaceLabel.setBounds(600, 170, 280, 40);
        emailLabel.setBounds(670, 240, 280, 40);
        primaryPhoneLabel.setBounds(580, 315, 280, 40);
        secondaryPhoneLabel.setBounds(540, 390, 280, 40);

        pfpImage3.setBounds(590, 450, 150, 200);
        pfpImage3.setOpaque(true);
        pfpImage3.setVisible(true);

        Button addImage = new Button("Add Image");

        addImage.setBounds(790, 530, 150, 60);
        state.addCustomerPanel.add(addImage);

        firstNameCheck3.setBounds(520, 110, 20, 20);
        lastNameCheck3.setBounds(520, 250, 20, 20);
        addressCheck3.setBounds(490, 400, 20, 20);
        cityCheck3.setBounds(980, 40, 20, 20);
        zipCodeCheck23.setBounds(980, 110, 20, 20);
        stateCheck23.setBounds(980, 180, 20, 20);

        titleCheck3.setBounds(520, 35, 20, 20);
        middileNameCheck3.setBounds(520, 175, 20, 20);
        suffixCheck3.setBounds(520, 325, 20, 20);
        addressCheck23.setBounds(520, 475, 20, 20);
        addressCheck33.setBounds(520, 545, 20, 20);
        enailCheck3.setBounds(980, 240, 20, 20);
        phoneCheck13.setBounds(980, 315, 20, 20);
        phoneCheck23.setBounds(980, 390, 20, 20);

        firstNameCheck3.setBackground(Color.red);
        lastNameCheck3.setBackground(Color.red);
        addressCheck3.setBackground(Color.red);
        cityCheck3.setBackground(Color.red);
        zipCodeCheck23.setBackground(Color.red);
        stateCheck23.setBackground(Color.red);

        suffixCheck3.setBackground(Color.GREEN);
        addressCheck23.setBackground(Color.GREEN);
        addressCheck33.setBackground(Color.GREEN);
        enailCheck3.setBackground(Color.GREEN);
        phoneCheck13.setBackground(Color.GREEN);
        phoneCheck23.setBackground(Color.GREEN);

        titleCheck3.setBackground(Color.GREEN);
        middileNameCheck3.setBackground(Color.GREEN);
        firstNameCheck3.setOpaque(true);
        lastNameCheck3.setOpaque(true);
        addressCheck3.setOpaque(true);
        cityCheck3.setOpaque(true);
        zipCodeCheck23.setOpaque(true);
        stateCheck23.setOpaque(true);

        suffixCheck3.setOpaque(true);
        addressCheck23.setOpaque(true);
        addressCheck33.setOpaque(true);
        enailCheck3.setOpaque(true);
        phoneCheck13.setOpaque(true);
        phoneCheck23.setOpaque(true);

        titleCheck3.setOpaque(true);
        middileNameCheck3.setOpaque(true);

        state.addCustomerPanel.add(help1);
        state.addCustomerPanel.add(help2);
        state.addCustomerPanel.add(help3);
        state.addCustomerPanel.add(titleCheck3);
        state.addCustomerPanel.add(middileNameCheck3);
        state.addCustomerPanel.add(suffixCheck3);
        state.addCustomerPanel.add(addressCheck23);
        state.addCustomerPanel.add(addressCheck33);
        state.addCustomerPanel.add(enailCheck3);
        state.addCustomerPanel.add(phoneCheck13);
        state.addCustomerPanel.add(phoneCheck23);

        state.addCustomerPanel.add(back);
        state.addCustomerPanel.add(submit);
        state.addCustomerPanel.add(next);
        //this is the stuff for the user information
        state.addCustomerPanel.add(title);
        state.addCustomerPanel.add(firstName);
        state.addCustomerPanel.add(middileName);
        state.addCustomerPanel.add(lastName);
        state.addCustomerPanel.add(suffix);
        state.addCustomerPanel.add(address1);
        state.addCustomerPanel.add(address2);
        state.addCustomerPanel.add(address3);
        state.addCustomerPanel.add(city);
        state.addCustomerPanel.add(zipCode);
        state.addCustomerPanel.add(statePlace);
        state.addCustomerPanel.add(email);
        state.addCustomerPanel.add(primaryPhone);
        state.addCustomerPanel.add(secondaryPhone);
        state.addCustomerPanel.add(titleLabel);
        state.addCustomerPanel.add(firstNameLabel);
        state.addCustomerPanel.add(middileLabel);
        state.addCustomerPanel.add(lastNameLabel);
        state.addCustomerPanel.add(suffixLabel);
        state.addCustomerPanel.add(address1Label);
        state.addCustomerPanel.add(address2Label);
        state.addCustomerPanel.add(address3Label);
        state.addCustomerPanel.add(cityLabel);
        state.addCustomerPanel.add(zipCodeLabel);
        state.addCustomerPanel.add(statePlaceLabel);
        state.addCustomerPanel.add(emailLabel);
        state.addCustomerPanel.add(primaryPhoneLabel);
        state.addCustomerPanel.add(secondaryPhoneLabel);
        state.addCustomerPanel.add(pfpImage3);
        //this will be validater checkers
        state.addCustomerPanel.add(firstNameCheck3);
        state.addCustomerPanel.add(lastNameCheck3);
        state.addCustomerPanel.add(addressCheck3);
        state.addCustomerPanel.add(cityCheck3);
        state.addCustomerPanel.add(zipCodeCheck23);
        state.addCustomerPanel.add(stateCheck23);
        state.addCustomerPanel.add(userNamePasswordCheck3);
        state.addCustomerPanel.add(passwordCheckNew3);

//        positionBool3 = false;
//        
//        JLabel positionWrong = new JLabel("");
//        positionWrong.setText("Account Disabled");
//        JRadioButton yes = new JRadioButton("Yes");
//        JRadioButton no = new JRadioButton("No");
//        
//        positionWrong.setBounds(370, 600, 150, 20); 
//        positionWrong.setForeground(Color.RED);
//         
//        
//        ButtonGroup group = new ButtonGroup();
//        group.add(yes);
//        group.add(no);
//        
//        yes.setBounds(300, 620, 120, 40);
//        yes.setFont(font1);
//        yes.setForeground(Color.WHITE);
//        yes.setBackground(backGround);
//        
//        
//        no.setBounds(460, 620, 120, 40);
//        no.setFont(font1);
//        no.setForeground(Color.WHITE);
//        no.setBackground(backGround);
//         
//        state.addCustomerPanel.add(yes);
//        state.addCustomerPanel.add(no);
//        state.addCustomerPanel.add(positionWrong);
        addImage.addActionListener((e -> {
            fileChooser5.setDialogTitle("Select Images");
            fileChooser5.setMultiSelectionEnabled(true);
            fileChooser5.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "jpeg", "png"));

            int r = fileChooser5.showOpenDialog(null);
            if (r == JFileChooser.APPROVE_OPTION) {

                try {

                    //this is the file chosen from the file chooser
//                    file = null;
                    file5 = fileChooser5.getSelectedFile();

                    //to display the image in the pfp label
                    BufferedImage bufferedImage = ImageIO.read(file5);
                    Image pfpIcon = bufferedImage;

                    Image img = createHighQualityScaledImage(pfpIcon, 150, 200);

                    pfpImage3.setIcon(new ImageIcon(img));

//                   fileInput = null;
                    fileInput5 = new FileInputStream(file5);

//                    byte[] byt = fileInput3.readAllBytes();
                } catch (Exception x) {
                    x.printStackTrace();
                }

            }
        }));

        showPassword.addActionListener((e -> {

            passwordVisible3 = true;

            if (passwordVisible3) {

                password.setEchoChar((char) 0);

            }
            showPassword.setVisible(false);
            hidePassword.setVisible(true);

        }));

        hidePassword.addActionListener((e -> {

            passwordVisible3 = false;

            if (passwordVisible3 == false) {

                password.setEchoChar('*');

            }
            showPassword.setVisible(true);
            hidePassword.setVisible(false);

        }));

        next.addActionListener((e -> {

            help1.setVisible(false);
            help2.setVisible(true);
            help3.setVisible(false);

////            yes.setVisible(false);
////            no.setVisible(false);
            showPassword.setVisible(true);
            hidePassword.setVisible(false);

            //for the textfile labels
            titleLabel.setVisible(false);
            firstNameLabel.setVisible(false);
            middileLabel.setVisible(false);
            lastNameLabel.setVisible(false);
            suffixLabel.setVisible(false);
            address1Label.setVisible(false);
            address2Label.setVisible(false);
            address3Label.setVisible(false);
            cityLabel.setVisible(false);
            zipCodeLabel.setVisible(false);
            statePlaceLabel.setVisible(false);
            emailLabel.setVisible(false);
            primaryPhoneLabel.setVisible(false);
            secondaryPhoneLabel.setVisible(false);
            //for the textfields
            title.setVisible(false);
            firstName.setVisible(false);
            middileName.setVisible(false);
            lastName.setVisible(false);
            suffix.setVisible(false);
            address1.setVisible(false);
            address2.setVisible(false);
            address3.setVisible(false);
            city.setVisible(false);
            zipCode.setVisible(false);
            statePlace.setVisible(false);
            email.setVisible(false);
            primaryPhone.setVisible(false);
            secondaryPhone.setVisible(false);
            //the file chooser         
            pfpImage3.setVisible(false);
            addImage.setVisible(false);

            userName.setVisible(true);
            password.setVisible(true);

            userNameLable.setVisible(true);
            passwordLable.setVisible(true);

            checkUserNameAndPassword.setVisible(true);

            firstNameCheck3.setVisible(false);
            lastNameCheck3.setVisible(false);
            addressCheck3.setVisible(false);
            cityCheck3.setVisible(false);
            zipCodeCheck23.setVisible(false);
            stateCheck23.setVisible(false);

            addressCheck23.setVisible(false);
            addressCheck33.setVisible(false);
            enailCheck3.setVisible(false);

            middileNameCheck3.setVisible(false);
            titleCheck3.setVisible(false);
            suffixCheck3.setVisible(false);
            phoneCheck13.setVisible(false);
            phoneCheck23.setVisible(false);

            next.setVisible(false);
            back.setVisible(false);
            nextBack.setVisible(true);

            state.addCustomerPanel.add(userName);
            state.addCustomerPanel.add(password);

            state.addCustomerPanel.add(userNamePasswordCheck3);
            state.addCustomerPanel.add(passwordCheckNew3);

        }));

        nextBack.addActionListener((e -> {

            userNamePasswordCheck3.setText("");
            passwordCheckNew3.setText("");

//            yes.setVisible(true);
//            no.setVisible(true);
            showPassword.setVisible(false);
            hidePassword.setVisible(false);

            help1.setVisible(true);
            help2.setVisible(false);
            help3.setVisible(false);

            //for the textfile labels
            titleLabel.setVisible(true);
            firstNameLabel.setVisible(true);
            middileLabel.setVisible(true);
            lastNameLabel.setVisible(true);
            suffixLabel.setVisible(true);
            address1Label.setVisible(true);
            address2Label.setVisible(true);
            address3Label.setVisible(true);
            cityLabel.setVisible(true);
            zipCodeLabel.setVisible(true);
            statePlaceLabel.setVisible(true);
            emailLabel.setVisible(true);
            primaryPhoneLabel.setVisible(true);
            secondaryPhoneLabel.setVisible(true);
            //for the textfields
            title.setVisible(true);
            firstName.setVisible(true);
            middileName.setVisible(true);
            lastName.setVisible(true);
            suffix.setVisible(true);
            address1.setVisible(true);
            address2.setVisible(true);
            address3.setVisible(true);
            city.setVisible(true);
            zipCode.setVisible(true);
            statePlace.setVisible(true);
            email.setVisible(true);
            primaryPhone.setVisible(true);
            secondaryPhone.setVisible(true);
            //the file chooser         
            pfpImage.setVisible(true);
            addImage.setVisible(true);

            userName.setVisible(false);
            password.setVisible(false);
            state.addCustomerPanel.remove(userName);
            state.addCustomerPanel.remove(password);

            userNameLable.setVisible(false);
            passwordLable.setVisible(false);

            firstNameCheck3.setVisible(true);
            lastNameCheck3.setVisible(true);
            addressCheck3.setVisible(true);
            cityCheck3.setVisible(true);
            zipCodeCheck23.setVisible(true);
            stateCheck23.setVisible(true);

            addressCheck23.setVisible(true);
            addressCheck33.setVisible(true);
            enailCheck3.setVisible(true);

            middileNameCheck3.setVisible(true);
            titleCheck3.setVisible(true);
            suffixCheck3.setVisible(true);
            phoneCheck13.setVisible(true);
            phoneCheck23.setVisible(true);

            nextBack.setVisible(false);
            next.setVisible(true);
            back.setVisible(true);

            checkUserNameAndPassword.setVisible(false);

            state.addCustomerPanel.remove(userNamePasswordCheck3);
            state.addCustomerPanel.remove(passwordCheckNew3);

            instructionsQ.setVisible(false);
            answer.setVisible(false);
            nextQuestion.setVisible(false);
            submit.setVisible(false);

            set1Q1.setVisible(false);
            set1Q2.setVisible(false);
            set1Q3.setVisible(false);

            set2Q1.setVisible(false);
            set2Q2.setVisible(false);
            set2Q3.setVisible(false);

            set3Q1.setVisible(false);
            set3Q2.setVisible(false);
            set3Q3.setVisible(false);

        }));

        title.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.titleIsValid(title);

                if (valid == true) {
                    titleBool3 = true;
                    titleCheck3.setBackground(Color.GREEN);
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);

                    answerTitle3 = "";

                    answerTitle3 = title.getText();

                } else {
                    titleCheck3.setBackground(Color.RED);
                    titleBool3 = false;
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                }
            }
        });

        firstName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.nameIsValid(firstName);

                if (valid == true) {
                    firstNameBool3 = true;
                    firstNameCheck3.setBackground(Color.GREEN);
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                    answerFirstName3 = "";

                    answerFirstName3 = firstName.getText();

                } else {
                    firstNameBool3 = false;
                    firstNameCheck3.setBackground(Color.RED);

                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                }
            }
        });

        middileName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.middileNameIsValid(middileName);

                if (valid == true) {
                    middileNameBool3 = true;
                    middileNameCheck3.setBackground(Color.GREEN);

                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);

                    answerMiddileName3 = "";

                    answerMiddileName3 = middileName.getText();

                } else {
                    middileNameBool3 = false;
                    middileNameCheck3.setBackground(Color.RED);

                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                }
            }
        });

        lastName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.nameIsValid(lastName);

                if (valid == true) {
                    lastNameBool3 = true;
                    lastNameCheck3.setBackground(Color.GREEN);
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);

                    answerLastName3 = "";

                    answerLastName3 = lastName.getText();

                } else {

                    lastNameBool3 = false;
                    lastNameCheck3.setBackground(Color.RED);
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                }
            }
        });

        address1.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateAddress(address1);

                if (valid == true) {
                    address1Bool3 = true;
                    addressCheck3.setBackground(Color.GREEN);
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);

                    answerAddress13 = "";

                    answerAddress13 = address1.getText();

                } else {
                    address1Bool3 = false;
                    addressCheck3.setBackground(Color.RED);

                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                }
            }
        });

        address2.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateAddress(address2);

                if (valid == true) {
                    address2Bool3 = true;
                    addressCheck23.setBackground(Color.GREEN);
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);

                    answerAddress23 = "";

                    answerAddress23 = address2.getText();

                } else {
                    address2Bool3 = false;
                    addressCheck23.setBackground(Color.RED);

                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                }
            }
        });

        address3.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateAddress(address3);

                if (valid == true) {
                    address3Bool3 = true;
                    addressCheck33.setBackground(Color.GREEN);
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);

                    answerAddress33 = "";

                    answerAddress33 = address3.getText();

                } else {
                    address3Bool3 = false;
                    addressCheck33.setBackground(Color.RED);

                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                }
            }
        });

        city.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateCity(city);

                if (valid == true) {
                    cityBool3 = true;
                    cityCheck3.setBackground(Color.GREEN);
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);

                    answerCity3 = "";

                    answerCity3 = city.getText();

                } else {
                    cityBool3 = false;
                    cityCheck3.setBackground(Color.RED);

                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                }
            }
        });

        zipCode.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateZipCode(zipCode);

                if (valid == true) {
                    zipCodeBool3 = true;
                    zipCodeCheck23.setBackground(Color.GREEN);
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);

                    answerZip3 = "";

                    answerZip3 = zipCode.getText();

                } else {
                    zipCodeBool3 = false;
                    zipCodeCheck23.setBackground(Color.RED);

                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                }
            }
        });

        statePlace.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validState(statePlace);

                if (valid == true) {
                    statePlaceBool3 = true;
                    stateCheck23.setBackground(Color.GREEN);
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);

                    answerState3 = "";

                    answerState3 = statePlace.getText();

                } else {
                    statePlaceBool3 = false;
                    stateCheck23.setBackground(Color.RED);

                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                }
            }
        });

        email.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateEmail(email);

                if (valid == true || email.getText().isEmpty()) {
                    emailBool3 = true;
                    enailCheck3.setBackground(Color.GREEN);
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);

                    answerEmail3 = "";

                    answerEmail3 = email.getText();

                } else {
                    emailBool3 = false;
                    enailCheck3.setBackground(Color.RED);

                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                }
            }
        });

        primaryPhone.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validatePhone(primaryPhone);

                if (valid == true || primaryPhone.getText().isEmpty()) {
                    primaryPhoneBool3 = true;
                    phoneCheck13.setBackground(Color.GREEN);
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);

                    answerPhone13 = "";

                    answerPhone13 = primaryPhone.getText();

                } else {
                    primaryPhoneBool3 = false;
                    phoneCheck13.setBackground(Color.RED);

                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                }
            }
        });

        secondaryPhone.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validatePhone(secondaryPhone);

                if (valid == true || primaryPhone.getText().isEmpty()) {
                    secondaryPhoneBool3 = true;
                    phoneCheck23.setBackground(Color.GREEN);
                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);

                    answerPhone23 = "";

                    answerPhone23 = secondaryPhone.getText();

                } else {
                    secondaryPhoneBool3 = false;
                    phoneCheck23.setBackground(Color.RED);

                    validation.validateButton(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next);
                }
            }
        });

//        ActionListener listenButton = new ActionListener() {
//
//            public void actionPerformed(ActionEvent e) {
////                    String accountDisabledString3 = "";
////                    boolean accountDisabledBool3;
//                if (e.getSource() == yes) {
//                    accountDisabledBool3 = true;
//                    positionWrong.setText("");
//                    accountDisabledString3 = "Yes";
//                    validation.validateButton2(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
//                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next, positionBool3);
//                } else if (e.getSource() == no) {
//                    accountDisabledBool3 = true;
//                    positionWrong.setText("");
//                    accountDisabledString3 = "No";
//                    validation.validateButton2(titleBool3, firstNameBool3, middileNameBool3, lastNameBool3, suffixBool3, address1Bool3, address2Bool3, address3Bool3, cityBool3, zipCodeBool3,
//                            statePlaceBool3, emailBool3, primaryPhoneBool3, secondaryPhoneBool3, next, accountDisabledBool3);
//                }
//
//            }
//
//        };
//        
//        yes.addActionListener(listenButton);
//        no.addActionListener(listenButton);
        checkUserNameAndPassword.addActionListener((e -> {

            boolean valid;
            boolean validatePassword;

            char[] passwordChars = password.getPassword();
            String charPassword = new String(passwordChars);

// System.out.println("userNameEntered: " + userName.getText());
            valid = validation.validateUsername(userNamePasswordCheck3, userName);

            validatePassword = validation.validatePassword(charPassword, passwordCheckNew3);

            //to clear the char array
            for (int i = 0; i < passwordChars.length; i++) {
                passwordChars[i] = 0;
            }

            boolean userNameUsed = sql.userNameDup(userName);

            if (userNameUsed == true) {
                userNamePasswordCheck3.setText("Username is being used.");
            }

//             System.out.println("finalCheck: " + userNameUsed);
            if (valid == true && validatePassword == true && userNameUsed == false) {

//                System.out.println("it Worked");
                char[] passwordCh = password.getPassword();
                String characterPassword = new String(passwordCh);

                answerUserName3 = "";
                answerUserName3 = userName.getText();

                String encrypt = encryptPassword(characterPassword);

                answerPassword3 = "";
                answerPassword3 = encrypt;

                checkUserNameAndPassword.setVisible(false);

                userName.setVisible(false);
                password.setVisible(false);

                userNameLable.setVisible(false);
                passwordLable.setVisible(false);

                checkUserNameAndPassword.setVisible(false);

                answer.setVisible(true);
                instructionsQ.setVisible(true);
                nextQuestion.setVisible(true);

                set1Q1.setVisible(true);
                set1Q2.setVisible(true);
                set1Q3.setVisible(true);

                //to clear the char array
                for (int i = 0; i < passwordCh.length; i++) {
                    passwordCh[i] = 0;
                }

                help1.setVisible(false);
                help2.setVisible(false);
                help3.setVisible(true);

                showPassword.setVisible(false);
                hidePassword.setVisible(false);
                passwordVisible = false;

            }

        }));

        nextQuestion.addActionListener((e -> {

            //this is the question for the first set.
            if (set1Q1.isSelected() && !answer.getText().isEmpty()) {

                set1Q1.setVisible(false);
                set1Q2.setVisible(false);
                set1Q3.setVisible(false);

                set2Q1.setVisible(true);
                set2Q2.setVisible(true);
                set2Q3.setVisible(true);

                question13 = 0;

                question13 = 1;

                question1Answer3 = "";
                question1Answer3 = answer.getText();

                answer.setText("");

                group1.clearSelection();

            } else if (set1Q2.isSelected() && !answer.getText().isEmpty()) {

                set1Q1.setVisible(false);
                set1Q2.setVisible(false);
                set1Q3.setVisible(false);

                set2Q1.setVisible(true);
                set2Q2.setVisible(true);
                set2Q3.setVisible(true);
                question13 = 0;

                question13 = 2;

                question1Answer3 = "";
                question1Answer3 = answer.getText();
                answer.setText("");

                group1.clearSelection();
            } else if (set1Q3.isSelected() && !answer.getText().isEmpty()) {

                set1Q1.setVisible(false);
                set1Q2.setVisible(false);
                set1Q3.setVisible(false);

                set2Q1.setVisible(true);
                set2Q2.setVisible(true);
                set2Q3.setVisible(true);
                question13 = 0;

                question13 = 3;

                question1Answer3 = "";
                question1Answer3 = answer.getText();
                answer.setText("");

                group1.clearSelection();
            }

            //this is for the question shosen
            if (set2Q1.isSelected() && !answer.getText().isEmpty()) {

                set1Q1.setVisible(false);
                set1Q2.setVisible(false);
                set1Q3.setVisible(false);

                set2Q1.setVisible(false);
                set2Q2.setVisible(false);
                set2Q3.setVisible(false);

                set3Q1.setVisible(true);
                set3Q2.setVisible(true);
                set3Q3.setVisible(true);
                question23 = 0;

                question23 = 4;

                question2Answer3 = "";
                question2Answer3 = answer.getText();
                answer.setText("");

                group2.clearSelection();
            } else if (set2Q2.isSelected() && !answer.getText().isEmpty()) {

                set1Q1.setVisible(false);
                set1Q2.setVisible(false);
                set1Q3.setVisible(false);

                set2Q1.setVisible(false);
                set2Q2.setVisible(false);
                set2Q3.setVisible(false);

                set3Q1.setVisible(true);
                set3Q2.setVisible(true);
                set3Q3.setVisible(true);
                question23 = 0;

                question23 = 5;
                question2Answer3 = "";
                question2Answer3 = answer.getText();

                answer.setText("");

                group2.clearSelection();
            } else if (set2Q3.isSelected() && !answer.getText().isEmpty()) {

                set1Q1.setVisible(false);
                set1Q2.setVisible(false);
                set1Q3.setVisible(false);

                set2Q1.setVisible(false);
                set2Q2.setVisible(false);
                set2Q3.setVisible(false);

                set3Q1.setVisible(true);
                set3Q2.setVisible(true);
                set3Q3.setVisible(true);
                question2Answer3 = "";
                question2Answer3 = answer.getText();

                question23 = 0;

                question23 = 6;

                answer.setText("");

                group2.clearSelection();
            }

            //this is for the question shosen
            if (set3Q1.isSelected() && !answer.getText().isEmpty()) {

                question33 = 0;

                question33 = 7;

                question3Answer3 = "";
                question3Answer3 = answer.getText();

                submit.setVisible(true);
                nextQuestion.setVisible(false);

                set3Q1.setVisible(false);
                set3Q2.setVisible(false);
                set3Q3.setVisible(false);

                group3.clearSelection();
                answer.setText("");
                answer.setVisible(false);
                instructionsQ.setText("You can click Submit now.");
                help1.setVisible(false);
                help2.setVisible(false);
                help3.setVisible(false);

            } else if (set3Q2.isSelected() && !answer.getText().isEmpty()) {

                question33 = 0;

                question33 = 8;

                question3Answer3 = "";
                question3Answer3 = answer.getText();

                submit.setVisible(true);
                nextQuestion.setVisible(false);

                set3Q1.setVisible(false);
                set3Q2.setVisible(false);
                set3Q3.setVisible(false);

                answer.setVisible(false);
                group3.clearSelection();
                answer.setText("");
                instructionsQ.setText("You can click Submit now.");
                help1.setVisible(false);
                help2.setVisible(false);
                help3.setVisible(false);

            } else if (set3Q3.isSelected() && !answer.getText().isEmpty()) {

                question33 = 0;

                question33 = 9;

                question3Answer3 = "";
                question3Answer3 = answer.getText();

                submit.setVisible(true);
                nextQuestion.setVisible(false);
                set3Q1.setVisible(false);
                set3Q2.setVisible(false);
                set3Q3.setVisible(false);

                answer.setVisible(false);

                group3.clearSelection();
                answer.setText("");

                instructionsQ.setText("You can click Submit now.");

                help1.setVisible(false);
                help2.setVisible(false);
                help3.setVisible(false);
            }

        }));

        submit.addActionListener((e -> {

            sql.addCustomer(answerTitle3, answerFirstName3, answerMiddileName3,
                    answerLastName3, answerSuffix3, answerAddress13, answerAddress23, answerAddress33, answerCity3, answerZip3, answerState3, answerEmail3,
                    answerPhone13, answerPhone23, answerUserName3, answerPassword3, question13, question23, question33, question1Answer3, question2Answer3, question3Answer3, customer, fileInput5, file5, accountDisabledString3);

            back.setVisible(true);
            nextBack.setVisible(false);
            submit.setVisible(false);

            instructionsQ.setText("Account Created Thank You! You can click the back button.");

            fileInput5 = null;
            pfpImage3.setIcon(null);

        }));

        back.addActionListener((e -> {

            sql.getInfoEmployees(employeeList);

            if (fileInput5 == null) {

            } else {
                try {
                    fileInput5.close();

                } catch (Exception x) {
                    x.printStackTrace();
                }
            }

            help1.setVisible(true);
            help2.setVisible(false);
            help3.setVisible(false);

            userNameLable.setVisible(false);
            passwordLable.setVisible(false);

            next.setVisible(false);
            back.setVisible(false);
            nextBack.setVisible(true);

            userNamePasswordCheck3.setText("");
            passwordCheckNew3.setText("");

            state.addCustomerPanel.removeAll();

            fileInput5 = null;

            pfpImage3.setIcon(null);

            firstNameCheck3.setVisible(true);
            lastNameCheck3.setVisible(true);
            addressCheck3.setVisible(true);
            cityCheck3.setVisible(true);
            zipCodeCheck23.setVisible(true);
            stateCheck23.setVisible(true);

            addressCheck23.setVisible(true);
            addressCheck33.setVisible(true);
            enailCheck3.setVisible(true);

            middileNameCheck3.setVisible(true);
            titleCheck3.setVisible(true);
            suffixCheck3.setVisible(true);
            phoneCheck13.setVisible(true);
            phoneCheck23.setVisible(true);

            titleBool3 = true;
            firstNameBool3 = false;
            middileNameBool3 = true;
            lastNameBool3 = true;
            suffixBool3 = true;
            address1Bool3 = false;
            address2Bool3 = true;
            address3Bool3 = true;
            cityBool3 = false;
            zipCodeBool3 = false;
            statePlaceBool3 = false;
            emailBool3 = true;
            primaryPhoneBool3 = true;
            secondaryPhoneBool3 = true;

            showPassword.setVisible(false);
            hidePassword.setVisible(false);

            this.manageCustomer(state);

        }));

        help1.addActionListener((e -> {
            state.openPdf("app/Help_Files/CreateAccount.pdf");
        }));
        help2.addActionListener((e -> {
            state.openPdf("app/Help_Files/CreateAccountUsernamePassword.pdf");
        }));
        help3.addActionListener((e -> {
            state.openPdf("app/Help_Files/CreateAccountQuestions.pdf");
        }));

        state.change("addCustomer");
    }

    public JPanel makeCustomer(String position, String title, String firstName, String middileName, String lastName, String suffix, String address1, String address2, String address3, String city, String zipCode,
            String state, String email, String phonePrimary, String phoneSecondary, byte[] image, int personDeleted, String userName, int accountDisabled, int accountDeleted) {

//        String color = "";
        String accountDisabledS = "";
        String accountDeletedS = "";

        if (accountDisabled == 1) {
            accountDisabledS = "Yes";
//           color = "#C23E34";
        }

        if (accountDeleted == 1) {
            accountDeletedS = "Yes";
//           color = "#C23E34";
        }

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel imageLabel = new JLabel();
        BufferedImage img = null;
        if (image != null) {
            try {
                img = ImageIO.read(new ByteArrayInputStream(image));
            } catch (Exception x) {
                x.printStackTrace();
            }
            imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));
        }

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Position: " + position));
        information.add(new JLabel("Name: " + firstName + " " + lastName));
        information.add(new JLabel("UserName: " + userName));

//        Color backGround = Color.decode(color);
        if (accountDisabled == 1) {
            information.add(new JLabel("AccountDisabled: " + accountDisabledS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDisabled: " + "No")).setForeground(Color.BLACK);
        }

        if (accountDeleted == 1) {
            information.add(new JLabel("AccountDeleted: " + accountDeletedS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDeleted: " + "No")).setForeground(Color.BLACK);
        }

//        Button update = new Button("Update");
//        JPanel control = new JPanel(); 
//        control.add(update);
//        update.addActionListener((e -> { 
//              
//            UpdateItem item = new UpdateItem(itemName, itemDescription);
//            
//            updateList.clear();
//            updateList.add(item);
//            
//            state.updateItemPanel.removeAll();
//            updateItemFinal(state);
//  
//        }));
        employeeMade.add(imageLabel, BorderLayout.WEST);
        employeeMade.add(information, BorderLayout.CENTER);
//        itemMade.add(control, BorderLayout.EAST);

        return employeeMade;
    }

    /**
     * This is for the manage employee panel.
     * It will display all the information to manage employees.
     * @param state 
     */
    public void manageEmployees(ClassStates state) {

        Label title = new Label("Manage Employees");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");
        Button updateEmployee = new Button("Update Employee");
        Button removeEmployee = new Button("Remove Employee");
        Button addEmployee = new Button("Add Employee");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(500, 65, 550, 500);

        updateEmployee.setBounds(20, 20, 200, 40);
        removeEmployee.setBounds(20, 90, 215, 40);
        addEmployee.setBounds(20, 165, 215, 40);

        title.setBounds(490, 20, 300, 30);

        help.setBounds(850, 600, 150, 60);

        //the items added to the panel  
        state.manageEmployeesPanel.add(logout);
        state.manageEmployeesPanel.add(mainScroll);
        state.manageEmployeesPanel.add(updateEmployee);
        state.manageEmployeesPanel.add(removeEmployee);
        state.manageEmployeesPanel.add(addEmployee);
        state.manageEmployeesPanel.add(title);
        state.manageEmployeesPanel.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < employeeList.size(); i++) {

            if ((employeeList.get(i).position.equals("Manager") || employeeList.get(i).position.equals("Employee"))) {
                itemsPanel.add(makeEmployee(employeeList.get(i).position, employeeList.get(i).title, employeeList.get(i).firstName, employeeList.get(i).middileName, employeeList.get(i).lastName, employeeList.get(i).suffix, employeeList.get(i).address1, employeeList.get(i).address2, employeeList.get(i).address3, employeeList.get(i).city, employeeList.get(i).zipCode,
                        employeeList.get(i).state, employeeList.get(i).email, employeeList.get(i).phonePrimary, employeeList.get(i).phoneSecondary, employeeList.get(i).image, employeeList.get(i).personDeleted, employeeList.get(i).userName, employeeList.get(i).accountDisabled, employeeList.get(i).accountDeleted));
                mainScroll.revalidate();
                mainScroll.repaint();
            }

        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {
            state.manageEmployeesPanel.removeAll();
            managerPanel(state);
        }));

        updateEmployee.addActionListener((e -> {
            state.manageEmployeesPanel.removeAll();
            updateEmployeePanel(state);
        }));
        removeEmployee.addActionListener((e -> {
            state.manageEmployeesPanel.removeAll();
            removeEmployee(state);
        }));
        addEmployee.addActionListener((e -> {
            state.manageEmployeesPanel.removeAll();
            CreateAccount(state);
        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/ManageEmployees.pdf");
        }));

        state.change("manageEmployees");

    }

    public void removeEmployee(ClassStates state) {

        Label title = new Label("Remove Employee");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(335, 65, 550, 500);
        title.setBounds(400, 20, 270, 30);
        help.setBounds(850, 620, 150, 40);

        //the items added to the panel  
        state.removeEmployeePanel.add(logout);
        state.removeEmployeePanel.add(mainScroll);
        state.removeEmployeePanel.add(title);
        state.removeEmployeePanel.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < employeeList.size(); i++) {

            if ((employeeList.get(i).position.equals("Manager") || employeeList.get(i).position.equals("Employee"))) {
                itemsPanel.add(makeEmployeeRemove(employeeList.get(i).position, employeeList.get(i).title, employeeList.get(i).firstName, employeeList.get(i).middileName, employeeList.get(i).lastName, employeeList.get(i).suffix, employeeList.get(i).address1, employeeList.get(i).address2, employeeList.get(i).address3, employeeList.get(i).city, employeeList.get(i).zipCode,
                        employeeList.get(i).state, employeeList.get(i).email, employeeList.get(i).phonePrimary, employeeList.get(i).phoneSecondary, employeeList.get(i).image, employeeList.get(i).personDeleted, employeeList.get(i).userName, employeeList.get(i).accountDisabled, employeeList.get(i).accountDeleted, state));
                mainScroll.revalidate();
                mainScroll.repaint();
            }

        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {
            state.removeEmployeePanel.removeAll();
            manageEmployees(state);
        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/RemoveEmplyee.pdf");
        }));

        state.change("removeEmployee");

    }

    public JPanel makeEmployeeRemove(String position, String title, String firstName, String middileName, String lastName, String suffix, String address1, String address2, String address3, String city, String zipCode,
            String state, String email, String phonePrimary, String phoneSecondary, byte[] image, int personDeleted, String userName, int accountDisabled, int accountDeleted, ClassStates states) {

//        String color = "";
        String accountDisabledS = "";
        String accountDeletedS = "";

        if (accountDisabled == 1) {
            accountDisabledS = "Yes";
//           color = "#C23E34";
        }

        if (accountDeleted == 1) {
            accountDeletedS = "Yes";
//           color = "#C23E34";
        }

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel imageLabel = new JLabel();
        BufferedImage img = null;
        if (image != null) {
            try {
                img = ImageIO.read(new ByteArrayInputStream(image));
            } catch (Exception x) {
                x.printStackTrace();
            }
            imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));
        }

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Position: " + position));
        information.add(new JLabel("Name: " + firstName + " " + lastName));
        information.add(new JLabel("UserName: " + userName));

//        Color backGround = Color.decode(color);
        if (accountDisabled == 1) {
            information.add(new JLabel("AccountDisabled: " + accountDisabledS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDisabled: " + "No")).setForeground(Color.BLACK);
        }

        if (accountDeleted == 1) {
            information.add(new JLabel("AccountDeleted: " + accountDeletedS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDeleted: " + "No")).setForeground(Color.BLACK);
        }

        Button update = new Button("Remove");
        JPanel control = new JPanel();
        control.add(update);

        update.addActionListener((e -> {
            UpdateItem item = new UpdateItem(firstName, userName);
            updateList.clear();
            updateList.add(item);

            sql.removeEmployee(firstName, userName);
            sql.getInfoEmployees(employeeList);

            states.removeEmployeePanel.removeAll();
            removeEmployee(states);
        }));

        employeeMade.add(imageLabel, BorderLayout.WEST);
        employeeMade.add(information, BorderLayout.CENTER);
        employeeMade.add(control, BorderLayout.EAST);

        return employeeMade;
    }

    public void updateEmployeePanel(ClassStates state) {

        Label title = new Label("Choose Employee to update");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(335, 65, 550, 500);
        title.setBounds(330, 20, 450, 30);
        help.setBounds(850, 620, 150, 40);

        //the items added to the panel  
        state.updateEmployeePanel.add(logout);
        state.updateEmployeePanel.add(mainScroll);
        state.updateEmployeePanel.add(title);
        state.updateEmployeePanel.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < employeeList.size(); i++) {

            if (employeeList.get(i).position.equals("Manager") || employeeList.get(i).position.equals("Employee")) {
                itemsPanel.add(makeEmployeeUpdate(employeeList.get(i).position, employeeList.get(i).title, employeeList.get(i).firstName, employeeList.get(i).middileName, employeeList.get(i).lastName, employeeList.get(i).suffix, employeeList.get(i).address1, employeeList.get(i).address2, employeeList.get(i).address3, employeeList.get(i).city, employeeList.get(i).zipCode,
                        employeeList.get(i).state, employeeList.get(i).email, employeeList.get(i).phonePrimary, employeeList.get(i).phoneSecondary, employeeList.get(i).image, employeeList.get(i).personDeleted, employeeList.get(i).userName, employeeList.get(i).accountDisabled, employeeList.get(i).accountDeleted, state));
                mainScroll.revalidate();
                mainScroll.repaint();
            }

        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {
            state.updateEmployeePanel.removeAll();
            this.manageEmployees(state);

        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/UpdateEmployee.pdf");
        }));

        state.change("updateEmployee");
    }

    String updatePositionBool = "";

    public void updateEmployeeFinal(ClassStates state) {

        fileInput4 = null;
        file4 = null;
        passwordVisible2 = false;
        updatePositionBool = "";

        state.wrong.setText("");

        //textfields
        TextField title = new TextField();
        TextField firstName = new TextField();
        TextField middileName = new TextField();
        TextField lastName = new TextField();
        TextField suffix = new TextField();
        TextField address1 = new TextField();
        TextField address2 = new TextField();
        TextField address3 = new TextField();
        TextField city = new TextField();
        TextField zipCode = new TextField();
        TextField statePlace = new TextField();
        TextField email = new TextField();
        TextField primaryPhone = new TextField();
        TextField secondaryPhone = new TextField();

        for (int i = 0; i < employeeList.size(); i++) {
            if ((employeeList.get(i).userName.equals(userNameUpdateChoose) && employeeList.get(i).position.equals("Employee")) || (employeeList.get(i).userName.equals(userNameUpdateChoose) && employeeList.get(i).position.equals("Manager"))) {

                title.setText(employeeList.get(i).title);
                firstName.setText(employeeList.get(i).firstName);
                middileName.setText(employeeList.get(i).middileName);
                lastName.setText(employeeList.get(i).lastName);
                suffix.setText(employeeList.get(i).suffix);
                address1.setText(employeeList.get(i).address1);
                address2.setText(employeeList.get(i).address2);
                address3.setText(employeeList.get(i).address3);
                city.setText(employeeList.get(i).city);
                zipCode.setText(employeeList.get(i).zipCode);
                statePlace.setText(employeeList.get(i).state);
                email.setText(employeeList.get(i).email);
                primaryPhone.setText(employeeList.get(i).phonePrimary);
                secondaryPhone.setText(employeeList.get(i).phoneSecondary);

                break;
            }
        }

        //labels
        Label titleLabel = new Label("Title if any Mr. Ms. Etc...");
        Label firstNameLabel = new Label("First Name");
        Label middileLabel = new Label("Middile Name");
        Label lastNameLabel = new Label("Last Name");
        Label suffixLabel = new Label("Suffix");
        Label address1Label = new Label("Address 1");
        Label address2Label = new Label("Address 2");
        Label address3Label = new Label("Address 3");
        Label cityLabel = new Label("City");
        Label zipCodeLabel = new Label("Zip Code");
        Label statePlaceLabel = new Label("State Ex: Tx");
        Label emailLabel = new Label("Email");
        Label primaryPhoneLabel = new Label("Primary Phone");
        Label secondaryPhoneLabel = new Label("Secondary Phone");

        Font font = new Font("Arial", Font.PLAIN, 25);

        wrong2 = new JLabel("");

        wrong2.setBounds(370, 390, 400, 30);
        wrong2.setForeground(Color.RED);
        wrong2.setFont(font);

        Font font1 = new Font("Arial", Font.PLAIN, 20);
        String color = "#262626";
        Color backGround = Color.decode(color);

        //labels
        //buttons
        Button back = new Button("Back");
        Button submit = new Button("Submit");
        Button next = new Button("Submit");
        Button nextBack = new Button("Back");
        Button checkUserNameAndPassword = new Button("check");
        Button help1 = new Button("Help");
        Button help2 = new Button("Help");
        Button help3 = new Button("Help");
        Button showPassword = new Button("Show");
        Button hidePassword = new Button("Hide");

        showPassword.setBounds(810, 250, 180, 40);
        showPassword.setVisible(false);
        hidePassword.setBounds(810, 250, 180, 40);
        hidePassword.setVisible(false);

        state.updateEmployeeFinal.add(showPassword);
        state.updateEmployeeFinal.add(hidePassword);

        state.updateEmployeeFinal.add(nextBack);
        state.updateEmployeeFinal.add(checkUserNameAndPassword);

        checkUserNameAndPassword.setBounds(170, 620, 120, 40);
        checkUserNameAndPassword.setVisible(false);

        back.setBounds(20, 620, 120, 40);
        submit.setBounds(170, 620, 120, 40);
        submit.setVisible(false);
        next.setBounds(170, 620, 120, 40);

        nextBack.setBounds(20, 620, 120, 40);
        nextBack.setVisible(false);
        help1.setBounds(790, 620, 120, 40);
        help2.setVisible(true);

        help2.setBounds(790, 620, 120, 40);
        help2.setVisible(false);

        help3.setBounds(790, 620, 120, 40);
        help3.setVisible(false);

        title.setBounds(300, 30, 210, 40);
        firstName.setBounds(300, 100, 210, 40);
        middileName.setBounds(300, 170, 210, 40);
        lastName.setBounds(300, 240, 210, 40);
        suffix.setBounds(300, 315, 210, 40);
        address1.setBounds(250, 390, 210, 40);
        address2.setBounds(300, 470, 210, 40);
        address3.setBounds(300, 540, 210, 40);
        city.setBounds(750, 30, 210, 40);
        zipCode.setBounds(750, 100, 210, 40);
        statePlace.setBounds(750, 170, 210, 40);
        email.setBounds(750, 240, 210, 40);
        primaryPhone.setBounds(750, 315, 210, 40);
        secondaryPhone.setBounds(750, 390, 210, 40);

        //for the textfile labels
        titleLabel.setBounds(10, 30, 280, 40);
        firstNameLabel.setBounds(100, 100, 280, 40);
        middileLabel.setBounds(100, 170, 280, 40);
        lastNameLabel.setBounds(100, 240, 280, 40);
        suffixLabel.setBounds(100, 315, 280, 40);
        address1Label.setBounds(100, 390, 280, 40);
        address2Label.setBounds(100, 470, 280, 40);
        address3Label.setBounds(100, 540, 280, 40);
        cityLabel.setBounds(610, 30, 280, 40);
        zipCodeLabel.setBounds(640, 100, 280, 40);
        statePlaceLabel.setBounds(600, 170, 280, 40);
        emailLabel.setBounds(670, 240, 280, 40);
        primaryPhoneLabel.setBounds(580, 315, 280, 40);
        secondaryPhoneLabel.setBounds(540, 390, 280, 40);

        pfpImage2.setBounds(590, 450, 150, 200);
        pfpImage2.setOpaque(true);
        pfpImage2.setVisible(true);

        Button addImage = new Button("Add Image");

        addImage.setBounds(790, 530, 150, 60);
        state.updateEmployeeFinal.add(addImage);

        firstNameCheck2.setBounds(520, 110, 20, 20);
        lastNameCheck2.setBounds(520, 250, 20, 20);
        addressCheck2.setBounds(490, 400, 20, 20);
        cityCheck22.setBounds(980, 40, 20, 20);
        zipCodeCheck22.setBounds(980, 110, 20, 20);
        stateCheck22.setBounds(980, 180, 20, 20);

        titleCheck2.setBounds(520, 35, 20, 20);
        middileNameCheck2.setBounds(520, 175, 20, 20);
        suffixCheck2.setBounds(520, 325, 20, 20);
        addressCheck22.setBounds(520, 475, 20, 20);
        addressCheck32.setBounds(520, 545, 20, 20);
        enailCheck2.setBounds(980, 240, 20, 20);
        phoneCheck12.setBounds(980, 315, 20, 20);
        phoneCheck22.setBounds(980, 390, 20, 20);

        firstNameCheck2.setBackground(Color.GREEN);
        lastNameCheck2.setBackground(Color.GREEN);
        addressCheck2.setBackground(Color.GREEN);
        cityCheck22.setBackground(Color.GREEN);
        zipCodeCheck22.setBackground(Color.GREEN);
        stateCheck22.setBackground(Color.GREEN);

        suffixCheck2.setBackground(Color.GREEN);
        addressCheck22.setBackground(Color.GREEN);
        addressCheck32.setBackground(Color.GREEN);
        enailCheck2.setBackground(Color.GREEN);
        phoneCheck12.setBackground(Color.GREEN);
        phoneCheck22.setBackground(Color.GREEN);

        titleCheck2.setBackground(Color.GREEN);
        middileNameCheck2.setBackground(Color.GREEN);
        firstNameCheck2.setOpaque(true);
        lastNameCheck2.setOpaque(true);
        addressCheck2.setOpaque(true);
        cityCheck22.setOpaque(true);
        zipCodeCheck22.setOpaque(true);
        stateCheck22.setOpaque(true);

        suffixCheck2.setOpaque(true);
        addressCheck22.setOpaque(true);
        addressCheck32.setOpaque(true);
        enailCheck2.setOpaque(true);
        phoneCheck12.setOpaque(true);
        phoneCheck22.setOpaque(true);

        titleCheck2.setOpaque(true);
        middileNameCheck2.setOpaque(true);

        state.updateEmployeeFinal.add(help1);
        state.updateEmployeeFinal.add(help2);
        state.updateEmployeeFinal.add(help3);
        state.updateEmployeeFinal.add(titleCheck2);
        state.updateEmployeeFinal.add(middileNameCheck2);
        state.updateEmployeeFinal.add(suffixCheck2);
        state.updateEmployeeFinal.add(addressCheck22);
        state.updateEmployeeFinal.add(addressCheck32);
        state.updateEmployeeFinal.add(enailCheck2);
        state.updateEmployeeFinal.add(phoneCheck12);
        state.updateEmployeeFinal.add(phoneCheck22);

        state.updateEmployeeFinal.add(back);
        state.updateEmployeeFinal.add(submit);
        state.updateEmployeeFinal.add(next);
        //this is the stuff for the user information
        state.updateEmployeeFinal.add(title);
        state.updateEmployeeFinal.add(firstName);
        state.updateEmployeeFinal.add(middileName);
        state.updateEmployeeFinal.add(lastName);
        state.updateEmployeeFinal.add(suffix);
        state.updateEmployeeFinal.add(address1);
        state.updateEmployeeFinal.add(address2);
        state.updateEmployeeFinal.add(address3);
        state.updateEmployeeFinal.add(city);
        state.updateEmployeeFinal.add(zipCode);
        state.updateEmployeeFinal.add(statePlace);
        state.updateEmployeeFinal.add(email);
        state.updateEmployeeFinal.add(primaryPhone);
        state.updateEmployeeFinal.add(secondaryPhone);
        state.updateEmployeeFinal.add(titleLabel);
        state.updateEmployeeFinal.add(firstNameLabel);
        state.updateEmployeeFinal.add(middileLabel);
        state.updateEmployeeFinal.add(lastNameLabel);
        state.updateEmployeeFinal.add(suffixLabel);
        state.updateEmployeeFinal.add(address1Label);
        state.updateEmployeeFinal.add(address2Label);
        state.updateEmployeeFinal.add(address3Label);
        state.updateEmployeeFinal.add(cityLabel);
        state.updateEmployeeFinal.add(zipCodeLabel);
        state.updateEmployeeFinal.add(statePlaceLabel);
        state.updateEmployeeFinal.add(emailLabel);
        state.updateEmployeeFinal.add(primaryPhoneLabel);
        state.updateEmployeeFinal.add(secondaryPhoneLabel);
        state.updateEmployeeFinal.add(pfpImage2);
        //this will be validater checkers
        state.updateEmployeeFinal.add(firstNameCheck2);
        state.updateEmployeeFinal.add(lastNameCheck2);
        state.updateEmployeeFinal.add(addressCheck2);
        state.updateEmployeeFinal.add(cityCheck22);
        state.updateEmployeeFinal.add(zipCodeCheck22);
        state.updateEmployeeFinal.add(stateCheck22);

        accountDisabledBool = false;

        JLabel positionWrong = new JLabel("");
        positionWrong.setText("Account Disabled");
        JRadioButton yes = new JRadioButton("Yes");
        JRadioButton no = new JRadioButton("No");

        positionWrong.setBounds(370, 600, 150, 20);
        positionWrong.setForeground(Color.RED);

        ButtonGroup group = new ButtonGroup();
        group.add(yes);
        group.add(no);

        yes.setBounds(300, 620, 120, 40);
        yes.setFont(font1);
        yes.setForeground(Color.WHITE);
        yes.setBackground(backGround);

        no.setBounds(460, 620, 120, 40);
        no.setFont(font1);
        no.setForeground(Color.WHITE);
        no.setBackground(backGround);

        state.updateEmployeeFinal.add(yes);
        state.updateEmployeeFinal.add(no);
        state.updateEmployeeFinal.add(positionWrong);

        addImage.addActionListener((e -> {

            fileChooser4.setDialogTitle("Select Images");
            fileChooser4.setMultiSelectionEnabled(true);
            fileChooser4.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "jpeg", "png"));

            int r = fileChooser4.showOpenDialog(null);
            if (r == JFileChooser.APPROVE_OPTION) {

                try {

                    //this is the file chosen from the file chooser
                    file4 = fileChooser4.getSelectedFile();

                    //to display the image in the pfp label
                    BufferedImage bufferedImage = ImageIO.read(file4);
                    Image pfpIcon = bufferedImage;

                    Image img = createHighQualityScaledImage(pfpIcon, 150, 200);

                    pfpImage2.setIcon(new ImageIcon(img));

                    fileInput4 = new FileInputStream(file4);

                } catch (Exception x) {
                    x.printStackTrace();
                }

            }
        }));

        title.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.titleIsValid(title);

                if (valid == true) {
                    titleBool2 = true;
                    titleCheck2.setBackground(Color.GREEN);

                } else {
                    titleCheck2.setBackground(Color.RED);
                    titleBool2 = false;
                }
            }
        });

        firstName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.nameIsValid2(firstName);

                if (valid == true) {
                    firstNameBool2 = true;
                    firstNameCheck2.setBackground(Color.GREEN);

                } else {
                    firstNameBool2 = false;
                    firstNameCheck2.setBackground(Color.RED);
                }
            }
        });

        middileName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.middileNameIsValid(middileName);

                if (valid == true) {
                    middileNameBool2 = true;
                    middileNameCheck2.setBackground(Color.GREEN);
                } else {
                    middileNameBool2 = false;
                    middileNameCheck2.setBackground(Color.RED);
                }
            }
        });

        lastName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.nameIsValid2(lastName);

                if (valid == true) {
                    lastNameBool2 = true;
                    lastNameCheck2.setBackground(Color.GREEN);

                } else {

                    lastNameBool2 = false;
                    lastNameCheck2.setBackground(Color.RED);
                }
            }
        });

        address1.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateAddress2(address1);

                if (valid == true) {
                    address1Bool2 = true;
                    addressCheck2.setBackground(Color.GREEN);
                } else {
                    address1Bool2 = false;
                    addressCheck2.setBackground(Color.RED);
                }
            }
        });

        address2.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateAddress2(address2);

                if (valid == true) {
                    address2Bool2 = true;
                    addressCheck22.setBackground(Color.GREEN);

                } else {
                    address2Bool = false;
                    addressCheck22.setBackground(Color.RED);
                }
            }
        });

        address3.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateAddress2(address3);

                if (valid == true) {
                    address3Bool2 = true;
                    addressCheck32.setBackground(Color.GREEN);

                } else {
                    address3Bool2 = false;
                    addressCheck32.setBackground(Color.RED);
                }
            }
        });

        city.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateCity2(city);

                if (valid == true) {
                    cityBool2 = true;
                    cityCheck22.setBackground(Color.GREEN);

                } else {
                    cityBool2 = false;
                    cityCheck22.setBackground(Color.RED);
                }
            }
        });

        zipCode.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateZipCode2(zipCode);

                if (valid == true) {
                    zipCodeBool2 = true;
                    zipCodeCheck22.setBackground(Color.GREEN);

                } else {
                    zipCodeBool2 = false;
                    zipCodeCheck22.setBackground(Color.RED);
                }
            }
        });

        statePlace.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validState2(statePlace);

                if (valid == true) {
                    statePlaceBool2 = true;
                    stateCheck22.setBackground(Color.GREEN);

                } else {
                    statePlaceBool2 = false;
                    stateCheck22.setBackground(Color.RED);
                }
            }
        });

        email.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateEmail(email);

                if (valid == true || email.getText().isEmpty()) {
                    emailBool2 = true;
                    enailCheck2.setBackground(Color.GREEN);

                } else {
                    emailBool2 = false;
                    enailCheck2.setBackground(Color.RED);
                }
            }
        });

        primaryPhone.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validatePhone(primaryPhone);

                if (valid == true || primaryPhone.getText().isEmpty()) {
                    primaryPhoneBool2 = true;
                    phoneCheck12.setBackground(Color.GREEN);

                } else {
                    primaryPhoneBool2 = false;
                    phoneCheck12.setBackground(Color.RED);
                }
            }
        });

        secondaryPhone.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validatePhone(secondaryPhone);

                if (valid == true || primaryPhone.getText().isEmpty()) {
                    secondaryPhoneBool2 = true;
                    phoneCheck22.setBackground(Color.GREEN);

                } else {
                    secondaryPhoneBool2 = false;
                    phoneCheck22.setBackground(Color.RED);
                }
            }
        });

        ActionListener listenButton = new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == yes) {
                    accountDisabledString = "Yes";
                } else if (e.getSource() == no) {
                    accountDisabledString = "No";
                }

            }

        };

        yes.addActionListener(listenButton);
        no.addActionListener(listenButton);

        JLabel positionWrong2 = new JLabel("");
        positionWrong2.setText("Select a position.");

        JRadioButton employee = new JRadioButton("Employee");
        JRadioButton manager = new JRadioButton("Manager");

        positionWrong2.setBounds(820, 450, 150, 20);
        positionWrong2.setForeground(Color.RED);

        ButtonGroup group2 = new ButtonGroup();
        group.add(employee);
        group.add(manager);

        employee.setBounds(755, 480, 120, 40);
        employee.setFont(font1);
        employee.setForeground(Color.WHITE);
        employee.setBackground(backGround);

        manager.setBounds(890, 480, 120, 40);
        manager.setFont(font1);
        manager.setForeground(Color.WHITE);
        manager.setBackground(backGround);

        state.updateEmployeeFinal.add(positionWrong2);
        state.updateEmployeeFinal.add(employee);
        state.updateEmployeeFinal.add(manager);

        ActionListener listenButton2 = new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == employee) {
                    updatePositionBool = "Employee";

                } else if (e.getSource() == manager) {
                    updatePositionBool = "Manager";

                }

            }

        };

        employee.addActionListener(listenButton2);
        manager.addActionListener(listenButton2);

        next.addActionListener((e -> {

            sql.updateEmployee2(updateList, title, firstName, middileName, lastName, suffix,
                    address1, address2, address3, file4, fileInput4, accountDisabledString, city,
                    zipCode, statePlace, email, primaryPhone, secondaryPhone, yes, no, updatePositionBool);

            fileInput4 = null;
            sql.getInfoEmployees(employeeList);
            pfpImage2.setIcon(null);
            state.updateEmployeeFinal.removeAll();
            updateEmployeePanel(state);

        }));

        back.addActionListener((e -> {

            pfpImage2.setIcon(null);

            if (fileInput4 == null) {

            } else {
                try {
                    fileInput4.close();

                } catch (Exception x) {
                    x.printStackTrace();
                }
            }

            help1.setVisible(true);
            help2.setVisible(false);
            help3.setVisible(false);

            next.setVisible(false);
            back.setVisible(false);
            nextBack.setVisible(true);

            state.updateEmployeeFinal.removeAll();

            fileInput4 = null;

            firstNameCheck2.setVisible(true);
            lastNameCheck2.setVisible(true);
            addressCheck2.setVisible(true);
            cityCheck22.setVisible(true);
            zipCodeCheck22.setVisible(true);
            stateCheck22.setVisible(true);

            addressCheck22.setVisible(true);
            addressCheck32.setVisible(true);
            enailCheck2.setVisible(true);

            middileNameCheck2.setVisible(true);
            titleCheck2.setVisible(true);
            suffixCheck2.setVisible(true);
            phoneCheck12.setVisible(true);
            phoneCheck22.setVisible(true);

            titleBool2 = true;
            firstNameBool2 = false;
            middileNameBool2 = true;
            lastNameBool2 = true;
            suffixBool2 = true;
            address1Bool2 = false;
            address2Bool2 = true;
            address3Bool2 = true;
            cityBool2 = false;
            zipCodeBool2 = false;
            statePlaceBool2 = false;
            emailBool2 = true;
            primaryPhoneBool2 = true;
            secondaryPhoneBool2 = true;

            showPassword.setVisible(false);
            hidePassword.setVisible(false);

            updateEmployeePanel(state);

        }));

        help1.addActionListener((e -> {
            state.openPdf("app/Help_Files/UpdateEmployeeFinal.pdf");
        }));
//        help2.addActionListener((e -> {
//            state.openPdf("app/Help_Files/");
//        }));
//        help3.addActionListener((e -> {
//            state.openPdf("app/Help_Files/");
//        }));

        state.change("updateEmployeeFinal");

    }

    public JPanel makeEmployee(String position, String title, String firstName, String middileName, String lastName, String suffix, String address1, String address2, String address3, String city, String zipCode,
            String state, String email, String phonePrimary, String phoneSecondary, byte[] image, int personDeleted, String userName, int accountDisabled, int accountDeleted, ClassStates states) {

//        String color = "";
        String accountDisabledS = "";
        String accountDeletedS = "";

        if (accountDisabled == 1) {
            accountDisabledS = "Yes";
//           color = "#C23E34";
        }

        if (accountDeleted == 1) {
            accountDeletedS = "Yes";
//           color = "#C23E34";
        }

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel imageLabel = new JLabel();
        BufferedImage img = null;
        if (image != null) {
            try {
                img = ImageIO.read(new ByteArrayInputStream(image));
            } catch (Exception x) {
                x.printStackTrace();
            }
            imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));
        }

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Position: " + position));
        information.add(new JLabel("Name: " + firstName + " " + lastName));
        information.add(new JLabel("ItemName: " + userName));

//        Color backGround = Color.decode(color);
        if (accountDisabled == 1) {
            information.add(new JLabel("AccountDisabled: " + accountDisabledS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDisabled: " + "No")).setForeground(Color.BLACK);
        }

        if (accountDeleted == 1) {
            information.add(new JLabel("AccountDeleted: " + accountDeletedS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDeleted: " + "No")).setForeground(Color.BLACK);
        }

//        Button update = new Button("Update");
//        JPanel control = new JPanel(); 
//        control.add(update);
//        update.addActionListener((e -> { 
//              
//            UpdateItem item = new UpdateItem(firstName, userName);
//            
//            updateList.clear();
//            updateList.add(item);
//            
//            states.updateEmployeePanel.removeAll();
//            updateEmployeeFinal(states);
//  
//        }));
//         
        employeeMade.add(imageLabel, BorderLayout.WEST);
        employeeMade.add(information, BorderLayout.CENTER);
//        employeeMade.add(control, BorderLayout.EAST);
//
        return employeeMade;
    }

    String userNameUpdateChoose = "";

    public JPanel makeEmployeeUpdate(String position, String title, String firstName, String middileName, String lastName, String suffix, String address1, String address2, String address3, String city, String zipCode,
            String state, String email, String phonePrimary, String phoneSecondary, byte[] image, int personDeleted, String userName, int accountDisabled, int accountDeleted, ClassStates states) {

//        String color = "";
        String accountDisabledS = "";
        String accountDeletedS = "";

        if (accountDisabled == 1) {
            accountDisabledS = "Yes";
//           color = "#C23E34";
        }

        if (accountDeleted == 1) {
            accountDeletedS = "Yes";
//           color = "#C23E34";
        }

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel imageLabel = new JLabel();
        BufferedImage img = null;

        if (image != null) {
            try {
                img = ImageIO.read(new ByteArrayInputStream(image));
            } catch (Exception x) {
                x.printStackTrace();
            }
            imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));
        }

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Position: " + position));
        information.add(new JLabel("Name: " + firstName + " " + lastName));
        information.add(new JLabel("UserName: " + userName));

//        Color backGround = Color.decode(color);
        if (accountDisabled == 1) {
            information.add(new JLabel("AccountDisabled: " + accountDisabledS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDisabled: " + "No")).setForeground(Color.BLACK);
        }

        if (accountDeleted == 1) {
            information.add(new JLabel("AccountDeleted: " + accountDeletedS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDeleted: " + "No")).setForeground(Color.BLACK);
        }

        Button update = new Button("Update");
        JPanel control = new JPanel();
        control.add(update);

        update.addActionListener((e -> {

            UpdateItem item = new UpdateItem(firstName, userName);

            updateList.clear();
            updateList.add(item);

            userNameUpdateChoose = "";
            userNameUpdateChoose = userName;

            states.updateEmployeePanel.removeAll();
            updateEmployeeFinal(states);

        }));

        employeeMade.add(imageLabel, BorderLayout.WEST);
        employeeMade.add(information, BorderLayout.CENTER);
        employeeMade.add(control, BorderLayout.EAST);

        return employeeMade;
    }

    public void CreateAccount(ClassStates state) {

        fileInput3 = null;
        file3 = null;
        passwordVisible = false;

        state.wrong.setText("");

        //textfields
        TextField title = new TextField();
        TextField firstName = new TextField();
        TextField middileName = new TextField();
        TextField lastName = new TextField();
        TextField suffix = new TextField();
        TextField address1 = new TextField();
        TextField address2 = new TextField();
        TextField address3 = new TextField();
        TextField city = new TextField();
        TextField zipCode = new TextField();
        TextField statePlace = new TextField();
        TextField email = new TextField();
        TextField primaryPhone = new TextField();
        TextField secondaryPhone = new TextField();

        //labels
        Label titleLabel = new Label("Title if any Mr. Ms. Etc...");
        Label firstNameLabel = new Label("First Name");
        Label middileLabel = new Label("Middile Name");
        Label lastNameLabel = new Label("Last Name");
        Label suffixLabel = new Label("Suffix");
        Label address1Label = new Label("Address 1");
        Label address2Label = new Label("Address 2");
        Label address3Label = new Label("Address 3");
        Label cityLabel = new Label("City");
        Label zipCodeLabel = new Label("Zip Code");
        Label statePlaceLabel = new Label("State Ex: Tx");
        Label emailLabel = new Label("Email");
        Label primaryPhoneLabel = new Label("Primary Phone");
        Label secondaryPhoneLabel = new Label("Secondary Phone");

        Font font = new Font("Arial", Font.PLAIN, 25);

        //textfield
        JTextField userName = new JTextField();
        JPasswordField password = new JPasswordField();

        Label userNameLable = new Label("Enter a UserName:");
        Label passwordLable = new Label("Enter a Password:");

        userName.setFont(font);
        password.setFont(font);
        userName.setBounds(500, 105, 300, 40);
        password.setBounds(500, 250, 300, 40);
        userName.setVisible(false);
        password.setVisible(false);

        //for the labels
        userNameLable.setFont(new Font("Italic", Font.ITALIC, 25));
        userNameLable.setForeground(Color.WHITE);
        userNameLable.setBounds(250, 100, 220, 40);
//        userNameLable.setOpaque(true);

        passwordLable.setFont(new Font("Italic", Font.ITALIC, 25));
        passwordLable.setForeground(Color.WHITE);
        passwordLable.setBounds(250, 250, 220, 40);
//        passwordLable.setOpaque(true);

        userNameLable.setVisible(false);
        passwordLable.setVisible(false);

        wrong = new JLabel("");

        wrong.setBounds(370, 390, 400, 30);
        wrong.setForeground(Color.RED);
        wrong.setFont(font);

        JRadioButton set1Q1 = new JRadioButton("What is your favorite Color?");
        JRadioButton set1Q2 = new JRadioButton("Your favorite Toy''s name?");
        JRadioButton set1Q3 = new JRadioButton("Your Pet''s name?");

        ButtonGroup group1 = new ButtonGroup();
        group1.add(set1Q1);
        group1.add(set1Q2);
        group1.add(set1Q3);

        JRadioButton set2Q1 = new JRadioButton("Your Home Town name?");
        JRadioButton set2Q2 = new JRadioButton("Your mother''s first name?");
        JRadioButton set2Q3 = new JRadioButton("Your favorite Football Team?");

        ButtonGroup group2 = new ButtonGroup();
        group2.add(set2Q1);
        group2.add(set2Q2);
        group2.add(set2Q3);

        JRadioButton set3Q1 = new JRadioButton("What is your favorite food?");
        JRadioButton set3Q2 = new JRadioButton("Favorite place to vacation?");
        JRadioButton set3Q3 = new JRadioButton("Name of your favorite book?");

        ButtonGroup group3 = new ButtonGroup();
        group3.add(set3Q1);
        group3.add(set3Q2);
        group3.add(set3Q3);

        Font font1 = new Font("Arial", Font.PLAIN, 20);
        String color = "#262626";
        Color backGround = Color.decode(color);

        set1Q1.setBounds(100, 250, 350, 30);
        set1Q1.setFont(font1);
        set1Q1.setForeground(Color.WHITE);
        set1Q1.setBackground(backGround);

        set1Q2.setBounds(100, 300, 350, 30);
        set1Q2.setFont(font1);
        set1Q2.setForeground(Color.WHITE);
        set1Q2.setBackground(backGround);

        set1Q3.setBounds(100, 350, 350, 30);
        set1Q3.setFont(font1);
        set1Q3.setForeground(Color.WHITE);
        set1Q3.setBackground(backGround);

        set2Q1.setBounds(100, 250, 350, 30);
        set2Q1.setFont(font1);
        set2Q1.setForeground(Color.WHITE);
        set2Q1.setBackground(backGround);

        set2Q2.setBounds(100, 300, 350, 30);
        set2Q2.setFont(font1);
        set2Q2.setForeground(Color.WHITE);
        set2Q2.setBackground(backGround);

        set2Q3.setBounds(100, 350, 350, 30);
        set2Q3.setFont(font1);
        set2Q3.setForeground(Color.WHITE);
        set2Q3.setBackground(backGround);

        set3Q1.setBounds(100, 250, 350, 30);
        set3Q1.setFont(font1);
        set3Q1.setForeground(Color.WHITE);
        set3Q1.setBackground(backGround);

        set3Q2.setBounds(100, 300, 350, 30);
        set3Q2.setFont(font1);
        set3Q2.setForeground(Color.WHITE);
        set3Q2.setBackground(backGround);

        set3Q3.setBounds(100, 350, 350, 30);
        set3Q3.setFont(font1);
        set3Q3.setForeground(Color.WHITE);
        set3Q3.setBackground(backGround);

        set1Q1.setVisible(false);
        set1Q2.setVisible(false);
        set1Q3.setVisible(false);

        set2Q1.setVisible(false);
        set2Q2.setVisible(false);
        set2Q3.setVisible(false);

        set3Q1.setVisible(false);
        set3Q2.setVisible(false);
        set3Q3.setVisible(false);

        state.addEmployeePanel.add(userNameLable);
        state.addEmployeePanel.add(passwordLable);
        state.addEmployeePanel.add(userName);
        state.addEmployeePanel.add(password);

        userNamePasswordCheck = new JLabel("");
        passwordCheckNew = new JLabel("");

        userNamePasswordCheck.setBounds(230, 390, 725, 30);
        userNamePasswordCheck.setForeground(Color.RED);
        userNamePasswordCheck.setFont(font);

        passwordCheckNew.setBounds(230, 450, 600, 30);
        passwordCheckNew.setForeground(Color.RED);
        passwordCheckNew.setFont(font);

        state.addEmployeePanel.add(wrong);

        state.addEmployeePanel.add(set1Q1);
        state.addEmployeePanel.add(set1Q2);
        state.addEmployeePanel.add(set1Q3);

        state.addEmployeePanel.add(set2Q1);
        state.addEmployeePanel.add(set2Q2);
        state.addEmployeePanel.add(set2Q3);

        state.addEmployeePanel.add(set3Q1);
        state.addEmployeePanel.add(set3Q2);
        state.addEmployeePanel.add(set3Q3);

        Label instructionsQ = new Label("Select a security question then answer. Click next when done.");

        instructionsQ.setBounds(250, 100, 710, 40);
        instructionsQ.setVisible(false);

        TextField answer = new TextField();

        answer.setBounds(550, 350, 350, 40);
        answer.setVisible(false);

        Button nextQuestion = new Button("next Question");
        nextQuestion.setBounds(170, 620, 180, 40);
        nextQuestion.setVisible(false);

        state.addEmployeePanel.add(answer);
        state.addEmployeePanel.add(instructionsQ);
        state.addEmployeePanel.add(nextQuestion);

        //labels
        //buttons
        Button back = new Button("Back");
        Button submit = new Button("Submit");
        Button next = new Button("Next");
        Button nextBack = new Button("Back");
        Button checkUserNameAndPassword = new Button("check");
        Button help1 = new Button("Help");
        Button help2 = new Button("Help");
        Button help3 = new Button("Help");
        Button showPassword = new Button("Show");
        Button hidePassword = new Button("Hide");

        showPassword.setBounds(810, 250, 180, 40);
        showPassword.setVisible(false);
        hidePassword.setBounds(810, 250, 180, 40);
        hidePassword.setVisible(false);

        state.addEmployeePanel.add(showPassword);
        state.addEmployeePanel.add(hidePassword);

        state.addEmployeePanel.add(nextBack);
        state.addEmployeePanel.add(checkUserNameAndPassword);

        checkUserNameAndPassword.setBounds(170, 620, 120, 40);
        checkUserNameAndPassword.setVisible(false);

        back.setBounds(20, 620, 120, 40);
        submit.setBounds(170, 620, 120, 40);
        submit.setVisible(false);
        next.setBounds(170, 620, 120, 40);
        next.setVisible(false);
        nextBack.setBounds(20, 620, 120, 40);
        nextBack.setVisible(false);
        help1.setBounds(790, 620, 120, 40);
        help2.setVisible(true);

        help2.setBounds(790, 620, 120, 40);
        help2.setVisible(false);

        help3.setBounds(790, 620, 120, 40);
        help3.setVisible(false);

        title.setBounds(300, 30, 210, 40);
        firstName.setBounds(300, 100, 210, 40);
        middileName.setBounds(300, 170, 210, 40);
        lastName.setBounds(300, 240, 210, 40);
        suffix.setBounds(300, 315, 210, 40);
        address1.setBounds(250, 390, 210, 40);
        address2.setBounds(300, 470, 210, 40);
        address3.setBounds(300, 540, 210, 40);
        city.setBounds(750, 30, 210, 40);
        zipCode.setBounds(750, 100, 210, 40);
        statePlace.setBounds(750, 170, 210, 40);
        email.setBounds(750, 240, 210, 40);
        primaryPhone.setBounds(750, 315, 210, 40);
        secondaryPhone.setBounds(750, 390, 210, 40);

        //for the textfile labels
        titleLabel.setBounds(10, 30, 280, 40);
        firstNameLabel.setBounds(100, 100, 280, 40);
        middileLabel.setBounds(100, 170, 280, 40);
        lastNameLabel.setBounds(100, 240, 280, 40);
        suffixLabel.setBounds(100, 315, 280, 40);
        address1Label.setBounds(100, 390, 280, 40);
        address2Label.setBounds(100, 470, 280, 40);
        address3Label.setBounds(100, 540, 280, 40);
        cityLabel.setBounds(610, 30, 280, 40);
        zipCodeLabel.setBounds(640, 100, 280, 40);
        statePlaceLabel.setBounds(600, 170, 280, 40);
        emailLabel.setBounds(670, 240, 280, 40);
        primaryPhoneLabel.setBounds(580, 315, 280, 40);
        secondaryPhoneLabel.setBounds(540, 390, 280, 40);

        pfpImage.setBounds(590, 450, 150, 200);
        pfpImage.setOpaque(true);
        pfpImage.setVisible(true);

        Button addImage = new Button("Add Image");

        addImage.setBounds(790, 530, 150, 60);
        state.addEmployeePanel.add(addImage);

        firstNameCheck.setBounds(520, 110, 20, 20);
        lastNameCheck.setBounds(520, 250, 20, 20);
        addressCheck.setBounds(490, 400, 20, 20);
        cityCheck.setBounds(980, 40, 20, 20);
        zipCodeCheck.setBounds(980, 110, 20, 20);
        stateCheck.setBounds(980, 180, 20, 20);

        titleCheck.setBounds(520, 35, 20, 20);
        middileNameCheck.setBounds(520, 175, 20, 20);
        suffixCheck.setBounds(520, 325, 20, 20);
        addressCheck2.setBounds(520, 475, 20, 20);
        addressCheck3.setBounds(520, 545, 20, 20);
        enailCheck.setBounds(980, 240, 20, 20);
        phoneCheck1.setBounds(980, 315, 20, 20);
        phoneCheck2.setBounds(980, 390, 20, 20);

        firstNameCheck.setBackground(Color.red);
        lastNameCheck.setBackground(Color.red);
        addressCheck.setBackground(Color.red);
        cityCheck.setBackground(Color.red);
        zipCodeCheck.setBackground(Color.red);
        stateCheck.setBackground(Color.red);

        suffixCheck.setBackground(Color.GREEN);
        addressCheck2.setBackground(Color.GREEN);
        addressCheck3.setBackground(Color.GREEN);
        enailCheck.setBackground(Color.GREEN);
        phoneCheck1.setBackground(Color.GREEN);
        phoneCheck2.setBackground(Color.GREEN);

        titleCheck.setBackground(Color.GREEN);
        middileNameCheck.setBackground(Color.GREEN);
        firstNameCheck.setOpaque(true);
        lastNameCheck.setOpaque(true);
        addressCheck.setOpaque(true);
        cityCheck.setOpaque(true);
        zipCodeCheck.setOpaque(true);
        stateCheck.setOpaque(true);

        suffixCheck.setOpaque(true);
        addressCheck2.setOpaque(true);
        addressCheck3.setOpaque(true);
        enailCheck.setOpaque(true);
        phoneCheck1.setOpaque(true);
        phoneCheck2.setOpaque(true);

        titleCheck.setOpaque(true);
        middileNameCheck.setOpaque(true);

        state.addEmployeePanel.add(help1);
        state.addEmployeePanel.add(help2);
        state.addEmployeePanel.add(help3);
        state.addEmployeePanel.add(titleCheck);
        state.addEmployeePanel.add(middileNameCheck);
        state.addEmployeePanel.add(suffixCheck);
        state.addEmployeePanel.add(addressCheck2);
        state.addEmployeePanel.add(addressCheck3);
        state.addEmployeePanel.add(enailCheck);
        state.addEmployeePanel.add(phoneCheck1);
        state.addEmployeePanel.add(phoneCheck2);

        state.addEmployeePanel.add(back);
        state.addEmployeePanel.add(submit);
        state.addEmployeePanel.add(next);
        //this is the stuff for the user information
        state.addEmployeePanel.add(title);
        state.addEmployeePanel.add(firstName);
        state.addEmployeePanel.add(middileName);
        state.addEmployeePanel.add(lastName);
        state.addEmployeePanel.add(suffix);
        state.addEmployeePanel.add(address1);
        state.addEmployeePanel.add(address2);
        state.addEmployeePanel.add(address3);
        state.addEmployeePanel.add(city);
        state.addEmployeePanel.add(zipCode);
        state.addEmployeePanel.add(statePlace);
        state.addEmployeePanel.add(email);
        state.addEmployeePanel.add(primaryPhone);
        state.addEmployeePanel.add(secondaryPhone);
        state.addEmployeePanel.add(titleLabel);
        state.addEmployeePanel.add(firstNameLabel);
        state.addEmployeePanel.add(middileLabel);
        state.addEmployeePanel.add(lastNameLabel);
        state.addEmployeePanel.add(suffixLabel);
        state.addEmployeePanel.add(address1Label);
        state.addEmployeePanel.add(address2Label);
        state.addEmployeePanel.add(address3Label);
        state.addEmployeePanel.add(cityLabel);
        state.addEmployeePanel.add(zipCodeLabel);
        state.addEmployeePanel.add(statePlaceLabel);
        state.addEmployeePanel.add(emailLabel);
        state.addEmployeePanel.add(primaryPhoneLabel);
        state.addEmployeePanel.add(secondaryPhoneLabel);
        state.addEmployeePanel.add(pfpImage);
        //this will be validater checkers
        state.addEmployeePanel.add(firstNameCheck);
        state.addEmployeePanel.add(lastNameCheck);
        state.addEmployeePanel.add(addressCheck);
        state.addEmployeePanel.add(cityCheck);
        state.addEmployeePanel.add(zipCodeCheck);
        state.addEmployeePanel.add(stateCheck);
        state.addEmployeePanel.add(userNamePasswordCheck);
        state.addEmployeePanel.add(passwordCheckNew);

        positionBool = false;

        JLabel positionWrong = new JLabel("");
        positionWrong.setText("Select a position.");
        JRadioButton yes = new JRadioButton("Employee");
        JRadioButton no = new JRadioButton("Manager");

        positionWrong.setBounds(370, 600, 150, 20);
        positionWrong.setForeground(Color.RED);

        ButtonGroup group = new ButtonGroup();
        group.add(yes);
        group.add(no);

        yes.setBounds(300, 620, 120, 40);
        yes.setFont(font1);
        yes.setForeground(Color.WHITE);
        yes.setBackground(backGround);

        no.setBounds(460, 620, 120, 40);
        no.setFont(font1);
        no.setForeground(Color.WHITE);
        no.setBackground(backGround);

        state.addEmployeePanel.add(yes);
        state.addEmployeePanel.add(no);
        state.addEmployeePanel.add(positionWrong);

        addImage.addActionListener((e -> {
            fileChooser3.setDialogTitle("Select Images");
            fileChooser3.setMultiSelectionEnabled(true);
            fileChooser3.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "jpeg", "png"));

            int r = fileChooser3.showOpenDialog(null);
            if (r == JFileChooser.APPROVE_OPTION) {

                try {

                    //this is the file chosen from the file chooser
//                    file = null;
                    file3 = fileChooser3.getSelectedFile();

                    //to display the image in the pfp label
                    BufferedImage bufferedImage = ImageIO.read(file3);
                    Image pfpIcon = bufferedImage;

                    Image img = createHighQualityScaledImage(pfpIcon, 150, 200);

                    pfpImage.setIcon(new ImageIcon(img));

//                   fileInput = null;
                    fileInput3 = new FileInputStream(file3);

//                    byte[] byt = fileInput3.readAllBytes();
                } catch (Exception x) {
                    x.printStackTrace();
                }

            }
        }));

        showPassword.addActionListener((e -> {

            passwordVisible = true;

            if (passwordVisible) {

                password.setEchoChar((char) 0);

            }
            showPassword.setVisible(false);
            hidePassword.setVisible(true);

        }));

        hidePassword.addActionListener((e -> {

            passwordVisible = false;

            if (passwordVisible == false) {

                password.setEchoChar('*');

            }
            showPassword.setVisible(true);
            hidePassword.setVisible(false);

        }));

        next.addActionListener((e -> {

            help1.setVisible(false);
            help2.setVisible(true);
            help3.setVisible(false);

            yes.setVisible(false);
            no.setVisible(false);

            showPassword.setVisible(true);
            hidePassword.setVisible(false);

            //for the textfile labels
            titleLabel.setVisible(false);
            firstNameLabel.setVisible(false);
            middileLabel.setVisible(false);
            lastNameLabel.setVisible(false);
            suffixLabel.setVisible(false);
            address1Label.setVisible(false);
            address2Label.setVisible(false);
            address3Label.setVisible(false);
            cityLabel.setVisible(false);
            zipCodeLabel.setVisible(false);
            statePlaceLabel.setVisible(false);
            emailLabel.setVisible(false);
            primaryPhoneLabel.setVisible(false);
            secondaryPhoneLabel.setVisible(false);
            //for the textfields
            title.setVisible(false);
            firstName.setVisible(false);
            middileName.setVisible(false);
            lastName.setVisible(false);
            suffix.setVisible(false);
            address1.setVisible(false);
            address2.setVisible(false);
            address3.setVisible(false);
            city.setVisible(false);
            zipCode.setVisible(false);
            statePlace.setVisible(false);
            email.setVisible(false);
            primaryPhone.setVisible(false);
            secondaryPhone.setVisible(false);
            //the file chooser         
            pfpImage.setVisible(false);
            addImage.setVisible(false);

            userName.setVisible(true);
            password.setVisible(true);

            userNameLable.setVisible(true);
            passwordLable.setVisible(true);

            checkUserNameAndPassword.setVisible(true);

            firstNameCheck.setVisible(false);
            lastNameCheck.setVisible(false);
            addressCheck.setVisible(false);
            cityCheck.setVisible(false);
            zipCodeCheck.setVisible(false);
            stateCheck.setVisible(false);

            addressCheck2.setVisible(false);
            addressCheck3.setVisible(false);
            enailCheck.setVisible(false);

            middileNameCheck.setVisible(false);
            titleCheck.setVisible(false);
            suffixCheck.setVisible(false);
            phoneCheck1.setVisible(false);
            phoneCheck2.setVisible(false);

            next.setVisible(false);
            back.setVisible(false);
            nextBack.setVisible(true);

            state.addEmployeePanel.add(userName);
            state.addEmployeePanel.add(password);

            state.addEmployeePanel.add(userNamePasswordCheck);
            state.addEmployeePanel.add(passwordCheckNew);

        }));

        nextBack.addActionListener((e -> {

            userNamePasswordCheck.setText("");
            passwordCheckNew.setText("");

            yes.setVisible(true);
            no.setVisible(true);

            showPassword.setVisible(false);
            hidePassword.setVisible(false);

            help1.setVisible(true);
            help2.setVisible(false);
            help3.setVisible(false);

            //for the textfile labels
            titleLabel.setVisible(true);
            firstNameLabel.setVisible(true);
            middileLabel.setVisible(true);
            lastNameLabel.setVisible(true);
            suffixLabel.setVisible(true);
            address1Label.setVisible(true);
            address2Label.setVisible(true);
            address3Label.setVisible(true);
            cityLabel.setVisible(true);
            zipCodeLabel.setVisible(true);
            statePlaceLabel.setVisible(true);
            emailLabel.setVisible(true);
            primaryPhoneLabel.setVisible(true);
            secondaryPhoneLabel.setVisible(true);
            //for the textfields
            title.setVisible(true);
            firstName.setVisible(true);
            middileName.setVisible(true);
            lastName.setVisible(true);
            suffix.setVisible(true);
            address1.setVisible(true);
            address2.setVisible(true);
            address3.setVisible(true);
            city.setVisible(true);
            zipCode.setVisible(true);
            statePlace.setVisible(true);
            email.setVisible(true);
            primaryPhone.setVisible(true);
            secondaryPhone.setVisible(true);
            //the file chooser         
            pfpImage.setVisible(true);
            addImage.setVisible(true);

            userName.setVisible(false);
            password.setVisible(false);
            state.addEmployeePanel.remove(userName);
            state.addEmployeePanel.remove(password);

            userNameLable.setVisible(false);
            passwordLable.setVisible(false);

            firstNameCheck.setVisible(true);
            lastNameCheck.setVisible(true);
            addressCheck.setVisible(true);
            cityCheck.setVisible(true);
            zipCodeCheck.setVisible(true);
            stateCheck.setVisible(true);

            addressCheck2.setVisible(true);
            addressCheck3.setVisible(true);
            enailCheck.setVisible(true);

            middileNameCheck.setVisible(true);
            titleCheck.setVisible(true);
            suffixCheck.setVisible(true);
            phoneCheck1.setVisible(true);
            phoneCheck2.setVisible(true);

            nextBack.setVisible(false);
            next.setVisible(true);
            back.setVisible(true);

            checkUserNameAndPassword.setVisible(false);

            state.createAccount.remove(userNamePasswordCheck);
            state.createAccount.remove(passwordCheckNew);

            instructionsQ.setVisible(false);
            answer.setVisible(false);
            nextQuestion.setVisible(false);
            submit.setVisible(false);

            set1Q1.setVisible(false);
            set1Q2.setVisible(false);
            set1Q3.setVisible(false);

            set2Q1.setVisible(false);
            set2Q2.setVisible(false);
            set2Q3.setVisible(false);

            set3Q1.setVisible(false);
            set3Q2.setVisible(false);
            set3Q3.setVisible(false);

        }));

        title.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.titleIsValid(title);

                if (valid == true) {
                    titleBool = true;
                    titleCheck.setBackground(Color.GREEN);
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);

                    answerTitle = "";

                    answerTitle = title.getText();

                } else {
                    titleCheck.setBackground(Color.RED);
                    titleBool = false;
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }
            }
        });

        firstName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.nameIsValid(firstName);

                if (valid == true) {
                    firstNameBool = true;
                    firstNameCheck.setBackground(Color.GREEN);
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);

                    answerFirstName = "";

                    answerFirstName = firstName.getText();

                } else {
                    firstNameBool = false;
                    firstNameCheck.setBackground(Color.RED);

                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }
            }
        });

        middileName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.middileNameIsValid(middileName);

                if (valid == true) {
                    middileNameBool = true;
                    middileNameCheck.setBackground(Color.GREEN);

                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);

                    answerMiddileName = "";

                    answerMiddileName = middileName.getText();

                } else {
                    middileNameBool = false;
                    middileNameCheck.setBackground(Color.RED);

                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }
            }
        });

        lastName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.nameIsValid(lastName);

                if (valid == true) {
                    lastNameBool = true;
                    lastNameCheck.setBackground(Color.GREEN);
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);

                    answerLastName = "";

                    answerLastName = lastName.getText();

                } else {

                    lastNameBool = false;
                    lastNameCheck.setBackground(Color.RED);
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }
            }
        });

        address1.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateAddress(address1);

                if (valid == true) {
                    address1Bool = true;
                    addressCheck.setBackground(Color.GREEN);
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);

                    answerAddress1 = "";

                    answerAddress1 = address1.getText();

                } else {
                    address1Bool = false;
                    addressCheck.setBackground(Color.RED);

                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }
            }
        });

        address2.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateAddress(address2);

                if (valid == true) {
                    address2Bool = true;
                    addressCheck2.setBackground(Color.GREEN);
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);

                    answerAddress2 = "";

                    answerAddress2 = address2.getText();

                } else {
                    address2Bool = false;
                    addressCheck2.setBackground(Color.RED);

                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }
            }
        });

        address3.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateAddress(address3);

                if (valid == true) {
                    address3Bool = true;
                    addressCheck3.setBackground(Color.GREEN);
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);

                    answerAddress3 = "";

                    answerAddress3 = address3.getText();

                } else {
                    address3Bool = false;
                    addressCheck3.setBackground(Color.RED);

                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }
            }
        });

        city.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateCity(city);

                if (valid == true) {
                    cityBool = true;
                    cityCheck.setBackground(Color.GREEN);
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);

                    answerCity = "";

                    answerCity = city.getText();

                } else {
                    cityBool = false;
                    cityCheck.setBackground(Color.RED);

                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }
            }
        });

        zipCode.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateZipCode(zipCode);

                if (valid == true) {
                    zipCodeBool = true;
                    zipCodeCheck.setBackground(Color.GREEN);
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);

                    answerZip = "";

                    answerZip = zipCode.getText();

                } else {
                    zipCodeBool = false;
                    zipCodeCheck.setBackground(Color.RED);

                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }
            }
        });

        statePlace.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validState(statePlace);

                if (valid == true) {
                    statePlaceBool = true;
                    stateCheck.setBackground(Color.GREEN);
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);

                    answerState = "";

                    answerState = statePlace.getText();

                } else {
                    statePlaceBool = false;
                    stateCheck.setBackground(Color.RED);

                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }
            }
        });

        email.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validateEmail(email);

                if (valid == true || email.getText().isEmpty()) {
                    emailBool = true;
                    enailCheck.setBackground(Color.GREEN);
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);

                    answerEmail = "";

                    answerEmail = email.getText();

                } else {
                    emailBool = false;
                    enailCheck.setBackground(Color.RED);

                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }
            }
        });

        primaryPhone.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validatePhone(primaryPhone);

                if (valid == true || primaryPhone.getText().isEmpty()) {
                    primaryPhoneBool = true;
                    phoneCheck1.setBackground(Color.GREEN);
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);

                    answerPhone1 = "";

                    answerPhone1 = primaryPhone.getText();

                } else {
                    primaryPhoneBool = false;
                    phoneCheck1.setBackground(Color.RED);

                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }
            }
        });

        secondaryPhone.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validation.validatePhone(secondaryPhone);

                if (valid == true || primaryPhone.getText().isEmpty()) {
                    secondaryPhoneBool = true;
                    phoneCheck2.setBackground(Color.GREEN);
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);

                    answerPhone2 = "";

                    answerPhone2 = secondaryPhone.getText();

                } else {
                    secondaryPhoneBool = false;
                    phoneCheck2.setBackground(Color.RED);

                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }
            }
        });

        ActionListener listenButton = new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == yes) {
                    positionBool = true;
                    positionWrong.setText("");
                    positionString = "Employee";
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                } else if (e.getSource() == no) {
                    positionBool = true;
                    positionWrong.setText("");
                    positionString = "Manager";
                    validation.validateButton2(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next, positionBool);
                }

            }

        };

        yes.addActionListener(listenButton);
        no.addActionListener(listenButton);

        checkUserNameAndPassword.addActionListener((e -> {

            boolean valid;
            boolean validatePassword;

            char[] passwordChars = password.getPassword();
            String charPassword = new String(passwordChars);

// System.out.println("userNameEntered: " + userName.getText());
            valid = validation.validateUsername(userNamePasswordCheck, userName);

            validatePassword = validation.validatePassword(charPassword, passwordCheckNew);

            //to clear the char array
            for (int i = 0; i < passwordChars.length; i++) {
                passwordChars[i] = 0;
            }

            boolean userNameUsed = sql.userNameDup(userName);

            if (userNameUsed == true) {
                userNamePasswordCheck.setText("Username is being used.");
            }

//             System.out.println("finalCheck: " + userNameUsed);
            if (valid == true && validatePassword == true && userNameUsed == false) {

//                System.out.println("it Worked");
                char[] passwordCh = password.getPassword();
                String characterPassword = new String(passwordCh);

                answerUserName = "";
                answerUserName = userName.getText();

                String encrypt = encryptPassword(characterPassword);

                answerPassword = "";
                answerPassword = encrypt;

                checkUserNameAndPassword.setVisible(false);

                userName.setVisible(false);
                password.setVisible(false);

                userNameLable.setVisible(false);
                passwordLable.setVisible(false);

                checkUserNameAndPassword.setVisible(false);

                answer.setVisible(true);
                instructionsQ.setVisible(true);
                nextQuestion.setVisible(true);

                set1Q1.setVisible(true);
                set1Q2.setVisible(true);
                set1Q3.setVisible(true);

                //to clear the char array
                for (int i = 0; i < passwordCh.length; i++) {
                    passwordCh[i] = 0;
                }

                help1.setVisible(false);
                help2.setVisible(false);
                help3.setVisible(true);

                showPassword.setVisible(false);
                hidePassword.setVisible(false);
                passwordVisible = false;

            }

        }));

        nextQuestion.addActionListener((e -> {

            //this is the question for the first set.
            if (set1Q1.isSelected() && !answer.getText().isEmpty()) {

                set1Q1.setVisible(false);
                set1Q2.setVisible(false);
                set1Q3.setVisible(false);

                set2Q1.setVisible(true);
                set2Q2.setVisible(true);
                set2Q3.setVisible(true);

                question1 = 0;

                question1 = 1;

                question1Answer = "";
                question1Answer = answer.getText();

                answer.setText("");

                group1.clearSelection();

            } else if (set1Q2.isSelected() && !answer.getText().isEmpty()) {

                set1Q1.setVisible(false);
                set1Q2.setVisible(false);
                set1Q3.setVisible(false);

                set2Q1.setVisible(true);
                set2Q2.setVisible(true);
                set2Q3.setVisible(true);
                question1 = 0;

                question1 = 2;

                question1Answer = "";
                question1Answer = answer.getText();
                answer.setText("");

                group1.clearSelection();
            } else if (set1Q3.isSelected() && !answer.getText().isEmpty()) {

                set1Q1.setVisible(false);
                set1Q2.setVisible(false);
                set1Q3.setVisible(false);

                set2Q1.setVisible(true);
                set2Q2.setVisible(true);
                set2Q3.setVisible(true);
                question1 = 0;

                question1 = 3;

                question1Answer = "";
                question1Answer = answer.getText();
                answer.setText("");

                group1.clearSelection();
            }

            //this is for the question shosen
            if (set2Q1.isSelected() && !answer.getText().isEmpty()) {

                set1Q1.setVisible(false);
                set1Q2.setVisible(false);
                set1Q3.setVisible(false);

                set2Q1.setVisible(false);
                set2Q2.setVisible(false);
                set2Q3.setVisible(false);

                set3Q1.setVisible(true);
                set3Q2.setVisible(true);
                set3Q3.setVisible(true);
                question2 = 0;

                question2 = 4;

                question2Answer = "";
                question2Answer = answer.getText();
                answer.setText("");

                group2.clearSelection();
            } else if (set2Q2.isSelected() && !answer.getText().isEmpty()) {

                set1Q1.setVisible(false);
                set1Q2.setVisible(false);
                set1Q3.setVisible(false);

                set2Q1.setVisible(false);
                set2Q2.setVisible(false);
                set2Q3.setVisible(false);

                set3Q1.setVisible(true);
                set3Q2.setVisible(true);
                set3Q3.setVisible(true);
                question2 = 0;

                question2 = 5;
                question2Answer = "";
                question2Answer = answer.getText();

                answer.setText("");

                group2.clearSelection();
            } else if (set2Q3.isSelected() && !answer.getText().isEmpty()) {

                set1Q1.setVisible(false);
                set1Q2.setVisible(false);
                set1Q3.setVisible(false);

                set2Q1.setVisible(false);
                set2Q2.setVisible(false);
                set2Q3.setVisible(false);

                set3Q1.setVisible(true);
                set3Q2.setVisible(true);
                set3Q3.setVisible(true);
                question2Answer = "";
                question2Answer = answer.getText();

                question2 = 0;

                question2 = 6;

                answer.setText("");

                group2.clearSelection();
            }

            //this is for the question shosen
            if (set3Q1.isSelected() && !answer.getText().isEmpty()) {

                question3 = 0;

                question3 = 7;

                question3Answer = "";
                question3Answer = answer.getText();

                submit.setVisible(true);
                nextQuestion.setVisible(false);

                set3Q1.setVisible(false);
                set3Q2.setVisible(false);
                set3Q3.setVisible(false);

                group3.clearSelection();
                answer.setText("");
                answer.setVisible(false);
                instructionsQ.setText("You can click Submit now.");
                help1.setVisible(false);
                help2.setVisible(false);
                help3.setVisible(false);

            } else if (set3Q2.isSelected() && !answer.getText().isEmpty()) {

                question3 = 0;

                question3 = 8;

                question3Answer = "";
                question3Answer = answer.getText();

                submit.setVisible(true);
                nextQuestion.setVisible(false);

                set3Q1.setVisible(false);
                set3Q2.setVisible(false);
                set3Q3.setVisible(false);

                answer.setVisible(false);
                group3.clearSelection();
                answer.setText("");
                instructionsQ.setText("You can click Submit now.");
                help1.setVisible(false);
                help2.setVisible(false);
                help3.setVisible(false);

            } else if (set3Q3.isSelected() && !answer.getText().isEmpty()) {

                question3 = 0;

                question3 = 9;

                question3Answer = "";
                question3Answer = answer.getText();

                submit.setVisible(true);
                nextQuestion.setVisible(false);
                set3Q1.setVisible(false);
                set3Q2.setVisible(false);
                set3Q3.setVisible(false);

                answer.setVisible(false);

                group3.clearSelection();
                answer.setText("");

                instructionsQ.setText("You can click Submit now.");

                help1.setVisible(false);
                help2.setVisible(false);
                help3.setVisible(false);
            }

        }));

        submit.addActionListener((e -> {

            sql.addEmployee(answerTitle, answerFirstName, answerMiddileName,
                    answerLastName, answerSuffix, answerAddress1, answerAddress2, answerAddress3, answerCity, answerZip, answerState, answerEmail,
                    answerPhone1, answerPhone2, answerUserName, answerPassword, question1, question2, question3, question1Answer, question2Answer, question3Answer, customer, fileInput3, file3, positionString);

            back.setVisible(true);
            nextBack.setVisible(false);
            submit.setVisible(false);

            instructionsQ.setText("Account Created Thank You! You can click the back button.");

            fileInput3 = null;
            pfpImage.setIcon(null);

        }));

        back.addActionListener((e -> {

            sql.getInfoEmployees(employeeList);

            if (fileInput3 == null) {

            } else {
                try {
                    fileInput3.close();

                } catch (Exception x) {
                    x.printStackTrace();
                }
            }

            help1.setVisible(true);
            help2.setVisible(false);
            help3.setVisible(false);

            userNameLable.setVisible(false);
            passwordLable.setVisible(false);

            next.setVisible(false);
            back.setVisible(false);
            nextBack.setVisible(true);

            userNamePasswordCheck.setText("");
            passwordCheckNew.setText("");

            state.addEmployeePanel.removeAll();

            fileInput3 = null;

            pfpImage.setIcon(null);

            firstNameCheck.setVisible(true);
            lastNameCheck.setVisible(true);
            addressCheck.setVisible(true);
            cityCheck.setVisible(true);
            zipCodeCheck.setVisible(true);
            stateCheck.setVisible(true);

            addressCheck2.setVisible(true);
            addressCheck3.setVisible(true);
            enailCheck.setVisible(true);

            middileNameCheck.setVisible(true);
            titleCheck.setVisible(true);
            suffixCheck.setVisible(true);
            phoneCheck1.setVisible(true);
            phoneCheck2.setVisible(true);

            titleBool = true;
            firstNameBool = false;
            middileNameBool = true;
            lastNameBool = true;
            suffixBool = true;
            address1Bool = false;
            address2Bool = true;
            address3Bool = true;
            cityBool = false;
            zipCodeBool = false;
            statePlaceBool = false;
            emailBool = true;
            primaryPhoneBool = true;
            secondaryPhoneBool = true;

            showPassword.setVisible(false);
            hidePassword.setVisible(false);

            manageEmployees(state);

        }));

        help1.addActionListener((e -> {
            state.openPdf("app/Help_Files/CreateAccount.pdf");
        }));
        help2.addActionListener((e -> {
            state.openPdf("app/Help_Files/CreateAccountUsernamePassword.pdf");
        }));
        help3.addActionListener((e -> {
            state.openPdf("app/Help_Files/CreateAccountQuestions.pdf");
        }));

        state.change("addEmployee");
    }

    public JPanel makeEmployee(String position, String title, String firstName, String middileName, String lastName, String suffix, String address1, String address2, String address3, String city, String zipCode,
            String state, String email, String phonePrimary, String phoneSecondary, byte[] image, int personDeleted, String userName, int accountDisabled, int accountDeleted) {

//        String color = "";
        String accountDisabledS = "";
        String accountDeletedS = "";

        if (accountDisabled == 1) {
            accountDisabledS = "Yes";
//           color = "#C23E34";
        }

        if (accountDeleted == 1) {
            accountDeletedS = "Yes";
//           color = "#C23E34";
        }

        JPanel employeeMade = new JPanel(new BorderLayout(8, 0));
        employeeMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        JLabel imageLabel = new JLabel();
        BufferedImage img = null;
        if (image != null) {
            try {
                img = ImageIO.read(new ByteArrayInputStream(image));
            } catch (Exception x) {
                x.printStackTrace();
            }
            imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));
        }

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Position: " + position));
        information.add(new JLabel("Name: " + firstName + " " + lastName));
        information.add(new JLabel("UserName: " + userName));

//        Color backGround = Color.decode(color);
        if (accountDisabled == 1) {
            information.add(new JLabel("AccountDisabled: " + accountDisabledS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDisabled: " + "No")).setForeground(Color.BLACK);
        }

        if (accountDeleted == 1) {
            information.add(new JLabel("AccountDeleted: " + accountDeletedS)).setForeground(Color.RED);
        } else {
            information.add(new JLabel("AccountDeleted: " + "No")).setForeground(Color.BLACK);
        }

//        Button update = new Button("Update");
//        JPanel control = new JPanel(); 
//        control.add(update);
//        update.addActionListener((e -> { 
//              
//            UpdateItem item = new UpdateItem(itemName, itemDescription);
//            
//            updateList.clear();
//            updateList.add(item);
//            
//            state.updateItemPanel.removeAll();
//            updateItemFinal(state);
//  
//        }));
        employeeMade.add(imageLabel, BorderLayout.WEST);
        employeeMade.add(information, BorderLayout.CENTER);
//        itemMade.add(control, BorderLayout.EAST);

        return employeeMade;
    }

    /**
     * This panel will be used to manage the items.
     * @param state 
     */
    public void manageItems(ClassStates state) {

        Label title = new Label("Manage Items");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");
        Button updateItem = new Button("Update Item");
        Button removeItem = new Button("Remove Item");
        Button addItem = new Button("Add Item");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(500, 65, 550, 500);

        updateItem.setBounds(20, 20, 200, 40);
        removeItem.setBounds(20, 90, 215, 40);
        addItem.setBounds(20, 165, 215, 40);

        title.setBounds(500, 20, 200, 30);

        help.setBounds(850, 600, 150, 60);

        //the items added to the panel  
        state.manageItemsPanel.add(logout);
        state.manageItemsPanel.add(mainScroll);
        state.manageItemsPanel.add(updateItem);
        state.manageItemsPanel.add(removeItem);
        state.manageItemsPanel.add(addItem);
        state.manageItemsPanel.add(title);
        state.manageItemsPanel.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < items2.size(); i++) {

            if (items2.get(i).available == 0) {

                itemsPanel.add(makeItem(items2.get(i).categoryName, items2.get(i).categoryDescription, items2.get(i).itemName, items2.get(i).itemDescription, items2.get(i).retailPrice, items2.get(i).quantity, items2.get(i).image, state, items2.get(i).restockThreshold));
                mainScroll.revalidate();
                mainScroll.repaint();
            }

        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {

            state.manageItemsPanel.removeAll();
            managerPanel(state);

        }));
        updateItem.addActionListener((e -> {
            state.manageItemsPanel.removeAll();
            updateItemChoose(state);
        }));
        removeItem.addActionListener((e -> {

            state.manageItemsPanel.removeAll();
            removeItem(state);

        }));
        addItem.addActionListener((e -> {

            state.manageItemsPanel.removeAll();
            addItemToDatabase(state);

        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/ManageItems.pdf");
        }));

        state.change("manageItems");

    }

    public void updateItemChoose(ClassStates state) {

        Label title = new Label("Choose item to update");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(335, 65, 550, 500);
        title.setBounds(460, 20, 250, 30);
        help.setBounds(850, 620, 150, 40);

        //the items added to the panel  
        state.updateItemPanel.add(logout);
        state.updateItemPanel.add(mainScroll);
        state.updateItemPanel.add(title);
        state.updateItemPanel.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < items2.size(); i++) {
            itemsPanel.add(makeItemUpdate(items2.get(i).categoryName, items2.get(i).categoryDescription, items2.get(i).itemName, items2.get(i).itemDescription, items2.get(i).retailPrice, items2.get(i).quantity, items2.get(i).image, state, items2.get(i).restockThreshold, items2.get(i).available));
            mainScroll.revalidate();
            mainScroll.repaint();
        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {

            state.updateItemPanel.removeAll();
            manageItems(state);

        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/ChooseItemUpdate.pdf");
        }));

        state.change("updateItem");

    }

    public void updateItemFinal(ClassStates state) {

        //add item label
        Label title = new Label("Write new information where you want to change");

        //This is where the panel items be
        Button logout = new Button("Back");
        Button help = new Button("Help");
        Button addImage = new Button("Add Image");
        Button submit = new Button("Submit");

        JTextField itemName = new JTextField();
        JTextField itemDescritpion = new JTextField();

        JRadioButton marvel = new JRadioButton("Marvel");
        JRadioButton dc = new JRadioButton("dc");

        ButtonGroup group = new ButtonGroup();
        group.add(marvel);
        group.add(dc);

        JTextField retailPrice = new JTextField();
        JTextField cost = new JTextField();
        JTextField quantity = new JTextField();
        JTextField restockThreshold = new JTextField();

        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).itemName.equals(itemNameUpdate) && items.get(i).itemDescription.equals(itemDesUpdate)) {
                itemName.setText(items.get(i).itemName);
                itemDescritpion.setText(items.get(i).itemDescription);
                retailPrice.setText(Double.toString(items.get(i).retailPrice));
                cost.setText(Double.toString(items.get(i).cost));
                quantity.setText(Integer.toString(items.get(i).quantity));
                restockThreshold.setText(Integer.toString(items.get(i).restockThreshold));
                break;
            }
        }

        JRadioButton yes = new JRadioButton("Yes");
        JRadioButton no = new JRadioButton("No");

        ButtonGroup group2 = new ButtonGroup();
        group2.add(yes);
        group2.add(no);

        //the new item information
        Label itemNameLabelLabel = new Label("Item Name");
        Label itemDescritpionLabel = new Label("Descritpion");
        Label categoryLabel = new Label("Category");
        Label retailPriceLabel = new Label("Retail Price");
        Label costLabel = new Label("Cost");
        Label quantityLabel = new Label("Quantity");
        Label restockThresholdLabel = new Label("Restock Threshold");
        //the new item information

        JLabel itemNameLabelWrong = new JLabel("");
        JLabel itemDescritpionWrong = new JLabel("");
        JLabel categoryWrong = new JLabel("");
        JLabel retailPriceWrong = new JLabel("");
        JLabel costWrong = new JLabel("");
        JLabel quantityWrong = new JLabel("");
        JLabel restockThresholdWrong = new JLabel("");
        JLabel addImageWrong = new JLabel("");

        itemNameLabelWrong.setBounds(200, 495, 360, 20);
        itemNameLabelWrong.setForeground(Color.red);
//        itemNameLabelWrong.setOpaque(true);

        itemDescritpionWrong.setBounds(200, 520, 360, 20);
        itemDescritpionWrong.setForeground(Color.red);
//        itemDescritpionWrong.setOpaque(true);

        categoryWrong.setBounds(200, 545, 360, 20);
        categoryWrong.setForeground(Color.red);
//        categoryWrong.setOpaque(true);

        retailPriceWrong.setBounds(200, 575, 360, 20);
        retailPriceWrong.setForeground(Color.red);
//        retailPriceWrong.setOpaque(true);

        costWrong.setBounds(200, 600, 360, 20);
        costWrong.setForeground(Color.red);
//        costWrong.setOpaque(true);

        quantityWrong.setBounds(200, 630, 360, 20);
        quantityWrong.setForeground(Color.red);
//        quantityWrong.setOpaque(true);

        restockThresholdWrong.setBounds(200, 655, 360, 20);
        restockThresholdWrong.setForeground(Color.red);
//        restockThresholdWrong.setOpaque(true);

        addImageWrong.setBounds(350, 430, 300, 20);
        addImageWrong.setForeground(Color.red);
//        addImageWrong.setOpaque(true);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        addImage.setBounds(670, 530, 150, 40);
        help.setBounds(670, 600, 150, 60);
        submit.setBounds(850, 600, 120, 40);
//        submit.setVisible(false);
        title.setBounds(250, 20, 550, 30);

        //for the item information
        itemName.setBounds(50, 100, 250, 30);
        itemDescritpion.setBounds(50, 200, 200, 30);

        Font font1 = new Font("Arial", Font.PLAIN, 20);
        String color = "#262626";
        Color backGround = Color.decode(color);

        marvel.setBounds(50, 300, 350, 30);
        marvel.setFont(font1);
        marvel.setForeground(Color.WHITE);
        marvel.setBackground(backGround);

        dc.setBounds(50, 340, 350, 30);
        dc.setFont(font1);
        dc.setForeground(Color.WHITE);
        dc.setBackground(backGround);

        yes.setBounds(670, 425, 350, 30);
        yes.setFont(font1);
        yes.setForeground(Color.WHITE);
        yes.setBackground(backGround);

        no.setBounds(670, 465, 350, 30);
        no.setFont(font1);
        no.setForeground(Color.WHITE);
        no.setBackground(backGround);

        Label availableLabel = new Label("Available");

        JLabel availableWrong = new JLabel("");

        availableLabel.setBounds(670, 400, 250, 20);

        availableWrong.setBounds(330, 400, 300, 20);
        availableWrong.setForeground(Color.red);

        retailPrice.setBounds(50, 450, 250, 30);
        cost.setBounds(670, 100, 250, 30);
        quantity.setBounds(670, 210, 250, 30);
        restockThreshold.setBounds(670, 330, 250, 30);

        itemNameLabelLabel.setBounds(65, 70, 250, 30);
        itemDescritpionLabel.setBounds(65, 170, 200, 30);

        categoryLabel.setBounds(65, 265, 350, 30);

        retailPriceLabel.setBounds(65, 415, 250, 30);

        costLabel.setBounds(670, 70, 250, 30);
        quantityLabel.setBounds(670, 180, 250, 30);

        restockThresholdLabel.setBounds(670, 290, 250, 30);

        //the items added to the panel  
        state.updateItemFinal.add(logout);
        state.updateItemFinal.add(help);
        state.updateItemFinal.add(title);

        state.updateItemFinal.add(itemName);
        state.updateItemFinal.add(itemDescritpion);
        state.updateItemFinal.add(marvel);
        state.updateItemFinal.add(dc);
        state.updateItemFinal.add(retailPrice);
        state.updateItemFinal.add(cost);
        state.updateItemFinal.add(quantity);
        state.updateItemFinal.add(restockThreshold);
        state.updateItemFinal.add(addImage);

        state.updateItemFinal.add(yes);
        state.updateItemFinal.add(no);
        state.updateItemFinal.add(availableLabel);
        state.updateItemFinal.add(availableWrong);

        state.updateItemFinal.add(submit);

        state.updateItemFinal.add(itemNameLabelLabel);
        state.updateItemFinal.add(itemDescritpionLabel);
        state.updateItemFinal.add(categoryLabel);
        state.updateItemFinal.add(retailPriceLabel);
        state.updateItemFinal.add(costLabel);
        state.updateItemFinal.add(quantityLabel);
        state.updateItemFinal.add(restockThresholdLabel);

        state.updateItemFinal.add(itemNameLabelWrong);
        state.updateItemFinal.add(itemDescritpionWrong);
        state.updateItemFinal.add(categoryWrong);
        state.updateItemFinal.add(retailPriceWrong);
        state.updateItemFinal.add(costWrong);
        state.updateItemFinal.add(quantityWrong);
        state.updateItemFinal.add(restockThresholdWrong);
        state.updateItemFinal.add(addImageWrong);

        addImage.addActionListener((e -> {

            fileChooser2.setDialogTitle("Select Images");
            fileChooser2.setMultiSelectionEnabled(true);
            fileChooser2.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "jpeg", "png"));

            int r = fileChooser2.showOpenDialog(null);
            if (r == JFileChooser.APPROVE_OPTION) {

                try {

                    file2 = fileChooser2.getSelectedFile();

                    fileInput2 = new FileInputStream(file2);

                } catch (Exception x) {
                    x.printStackTrace();
                }

            }
        }));

        itemName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validate.validateNewItemName(itemName, itemNameLabelWrong);

                if (valid == true) {
                    itemNameBool2 = true;
                } else {
                    itemNameBool2 = false;
                }

            }
        });

        itemDescritpion.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validate.validateNewItemDes(itemDescritpion, itemDescritpionWrong);

                if (valid == true) {
                    itemDescritpionBool2 = true;
                } else {
                    itemDescritpionBool2 = false;
                }

            }
        });

        retailPrice.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validate.validateNewItemRetail(retailPrice, retailPriceWrong);

                if (valid == true) {
                    retailBool2 = true;
                } else {
                    retailBool2 = false;
                }

            }
        });

        cost.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validate.validateNewItemCost(cost, costWrong);

                if (valid == true) {
                    costBool2 = true;
                } else {
                    costBool2 = false;
                }

            }
        });

        quantity.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validate.validateNewItemQuantity(quantity, quantityWrong);

                if (valid == true) {
                    quantityBool2 = true;
                } else {
                    quantityBool2 = false;
                }

            }
        });

        restockThreshold.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validate.validateNewItemRestock(restockThreshold, restockThresholdWrong);

                if (valid == true) {
                    restockBool2 = true;
                } else {
                    restockBool2 = false;
                }

            }
        });

        submit.addActionListener((e -> {

            sql.updateItem(updateList, itemName, itemDescritpion, marvel, dc, retailPrice, cost, quantity, restockThreshold, file2, fileInput2, yes, no);
            fileInput2 = null;
            sql.getInfo(items2);
            sql.getInfo(items);
            state.updateItemFinal.removeAll();
            updateItemChoose(state);

        }));

        logout.addActionListener((e -> {

            state.updateItemFinal.removeAll();
            fileInput2 = null;
            updateItemChoose(state);

        }));

        state.change("updateItemFinal");

    }

    public void removeItem(ClassStates state) {

        Label title = new Label("Remove Item");
        Button help = new Button("Help");

        //This is where the panel items be
        Button logout = new Button("Back");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(335, 65, 550, 500);
        title.setBounds(500, 20, 200, 30);
        help.setBounds(850, 620, 150, 40);

        //the items added to the panel  
        state.removeItemPanel.add(logout);
        state.removeItemPanel.add(mainScroll);
        state.removeItemPanel.add(title);
        state.removeItemPanel.add(help);

        //adding the items to the scrollbar
        for (int i = 0; i < items2.size(); i++) {

            if (items2.get(i).available == 0) {
                itemsPanel.add(makeItemRemove(items2.get(i).categoryName, items2.get(i).categoryDescription, items2.get(i).itemName, items2.get(i).itemDescription, items2.get(i).retailPrice, items2.get(i).quantity, items2.get(i).image, state, items2.get(i).restockThreshold));
                mainScroll.revalidate();
                mainScroll.repaint();
            }

        }

        mainScroll.revalidate();
        mainScroll.repaint();

        //this is where the listeners are   
        logout.addActionListener((e -> {

            state.removeItemPanel.removeAll();
            manageItems(state);

        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/RemoveItem.pdf");
        }));

        state.change("removeItem");

    }

    public void addItemToDatabase(ClassStates state) {

        //add item label
        Label title = new Label("Add Item");

        //This is where the panel items be
        Button logout = new Button("Back");
        Button help = new Button("Help");
        Button addImage = new Button("Add Image");
        Button submit = new Button("Submit");

        JTextField itemName = new JTextField();
        JTextField itemDescritpion = new JTextField();

        JRadioButton marvel = new JRadioButton("Marvel");
        JRadioButton dc = new JRadioButton("dc");

        ButtonGroup group = new ButtonGroup();
        group.add(marvel);
        group.add(dc);

        JTextField retailPrice = new JTextField();
        JTextField cost = new JTextField();
        JTextField quantity = new JTextField();

        JTextField restockThreshold = new JTextField();

        //the new item information
        Label itemNameLabelLabel = new Label("Item Name");
        Label itemDescritpionLabel = new Label("Descritpion");

        Label categoryLabel = new Label("Category");

        Label retailPriceLabel = new Label("Retail Price");
        Label costLabel = new Label("Cost");
        Label quantityLabel = new Label("Quantity");

        Label restockThresholdLabel = new Label("Restock Threshold");
        //the new item information

        JLabel itemNameLabelWrong = new JLabel("");
        JLabel itemDescritpionWrong = new JLabel("");
        JLabel categoryWrong = new JLabel("");
        JLabel retailPriceWrong = new JLabel("");
        JLabel costWrong = new JLabel("");
        JLabel quantityWrong = new JLabel("");
        JLabel restockThresholdWrong = new JLabel("");
        JLabel addImageWrong = new JLabel("");

        itemNameLabelWrong.setBounds(200, 495, 360, 20);
        itemNameLabelWrong.setForeground(Color.red);
//        itemNameLabelWrong.setOpaque(true);

        itemDescritpionWrong.setBounds(200, 520, 360, 20);
        itemDescritpionWrong.setForeground(Color.red);
//        itemDescritpionWrong.setOpaque(true);

        categoryWrong.setBounds(200, 545, 360, 20);
        categoryWrong.setForeground(Color.red);
//        categoryWrong.setOpaque(true);

        retailPriceWrong.setBounds(200, 575, 360, 20);
        retailPriceWrong.setForeground(Color.red);
//        retailPriceWrong.setOpaque(true);

        costWrong.setBounds(200, 600, 360, 20);
        costWrong.setForeground(Color.red);
//        costWrong.setOpaque(true);

        quantityWrong.setBounds(200, 630, 360, 20);
        quantityWrong.setForeground(Color.red);
//        quantityWrong.setOpaque(true);

        restockThresholdWrong.setBounds(200, 655, 360, 20);
        restockThresholdWrong.setForeground(Color.red);
//        restockThresholdWrong.setOpaque(true);

        addImageWrong.setBounds(350, 430, 300, 20);
        addImageWrong.setForeground(Color.red);
//        addImageWrong.setOpaque(true);

        //the items bounds
        logout.setBounds(20, 620, 120, 40);
        addImage.setBounds(670, 450, 150, 40);
        help.setBounds(670, 600, 150, 60);
        submit.setBounds(850, 600, 120, 40);
//        submit.setVisible(false);
        title.setBounds(500, 20, 200, 30);

        //for the item information
        itemName.setBounds(50, 100, 250, 30);
        itemDescritpion.setBounds(50, 200, 200, 30);

        Font font1 = new Font("Arial", Font.PLAIN, 20);
        String color = "#262626";
        Color backGround = Color.decode(color);

        marvel.setBounds(50, 300, 350, 30);
        marvel.setFont(font1);
        marvel.setForeground(Color.WHITE);
        marvel.setBackground(backGround);

        dc.setBounds(50, 340, 350, 30);
        dc.setFont(font1);
        dc.setForeground(Color.WHITE);
        dc.setBackground(backGround);

        retailPrice.setBounds(50, 450, 250, 30);
        cost.setBounds(670, 100, 250, 30);
        quantity.setBounds(670, 210, 250, 30);
        restockThreshold.setBounds(670, 330, 250, 30);

        itemNameLabelLabel.setBounds(65, 70, 250, 30);
        itemDescritpionLabel.setBounds(65, 170, 200, 30);

        categoryLabel.setBounds(65, 265, 350, 30);

        retailPriceLabel.setBounds(65, 415, 250, 30);

        costLabel.setBounds(670, 70, 250, 30);
        quantityLabel.setBounds(670, 180, 250, 30);

        restockThresholdLabel.setBounds(670, 290, 250, 30);

        //the items added to the panel  
        state.addItemPanel.add(logout);
        state.addItemPanel.add(help);
        state.addItemPanel.add(title);

        state.addItemPanel.add(itemName);
        state.addItemPanel.add(itemDescritpion);
        state.addItemPanel.add(marvel);
        state.addItemPanel.add(dc);
        state.addItemPanel.add(retailPrice);
        state.addItemPanel.add(cost);
        state.addItemPanel.add(quantity);
        state.addItemPanel.add(restockThreshold);
        state.addItemPanel.add(addImage);

        state.addItemPanel.add(submit);

        state.addItemPanel.add(itemNameLabelLabel);
        state.addItemPanel.add(itemDescritpionLabel);
        state.addItemPanel.add(categoryLabel);
        state.addItemPanel.add(retailPriceLabel);
        state.addItemPanel.add(costLabel);
        state.addItemPanel.add(quantityLabel);
        state.addItemPanel.add(restockThresholdLabel);

        state.addItemPanel.add(itemNameLabelWrong);
        state.addItemPanel.add(itemDescritpionWrong);
        state.addItemPanel.add(categoryWrong);
        state.addItemPanel.add(retailPriceWrong);
        state.addItemPanel.add(costWrong);
        state.addItemPanel.add(quantityWrong);
        state.addItemPanel.add(restockThresholdWrong);
        state.addItemPanel.add(addImageWrong);

        addImage.addActionListener((e -> {

            fileChooser.setDialogTitle("Select Images");
            fileChooser.setMultiSelectionEnabled(true);
            fileChooser.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "jpeg", "png"));

            int r = fileChooser.showOpenDialog(null);
            if (r == JFileChooser.APPROVE_OPTION) {

                try {

                    file = fileChooser.getSelectedFile();

                    fileInput = new FileInputStream(file);

                } catch (Exception x) {
                    x.printStackTrace();
                }

            }
        }));

        itemName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validate.validateNewItemName(itemName, itemNameLabelWrong);

                if (valid == true) {
                    itemNameBool = true;
                } else {
                    itemNameBool = false;
                }

            }
        });

        itemDescritpion.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validate.validateNewItemDes(itemDescritpion, itemDescritpionWrong);

                if (valid == true) {
                    itemDescritpionBool = true;
                } else {
                    itemDescritpionBool = false;
                }

            }
        });

        retailPrice.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validate.validateNewItemRetail(retailPrice, retailPriceWrong);

                if (valid == true) {
                    retailBool = true;
                } else {
                    retailBool = false;
                }

            }
        });

        cost.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validate.validateNewItemCost(cost, costWrong);

                if (valid == true) {
                    costBool = true;
                } else {
                    costBool = false;
                }

            }
        });

        quantity.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validate.validateNewItemQuantity(quantity, quantityWrong);

                if (valid == true) {
                    quantityBool = true;
                } else {
                    quantityBool = false;
                }

            }
        });

        restockThreshold.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean valid = validate.validateNewItemRestock(restockThreshold, restockThresholdWrong);

                if (valid == true) {
                    restockBool = true;
                } else {
                    restockBool = false;
                }

            }
        });

        submit.addActionListener((e -> {

            if (fileInput == null) {
                addImageWrong.setText("Add an image.");
                imageBool = false;
            } else {
                addImageWrong.setText("");
                imageBool = true;
            }

            if (!marvel.isSelected() && !dc.isSelected()) {
                categoryWrong.setText("Select a category.");
                categoryBool = false;
            } else {
                categoryWrong.setText("");
                categoryBool = true;
            }

            boolean valid = validate.validateSubmitNewItem(itemNameBool, itemDescritpionBool, categoryBool, retailBool, costBool, quantityBool, restockBool, imageBool);

            if (valid == true) {

                sql.k(itemName, itemDescritpion, marvel, dc, retailPrice, cost, quantity, restockThreshold, fileInput, file);

                items2.clear();
                sql.getInfo(items2);
                sql.getInfo(items);
                fileInput = null;
                state.addItemPanel.removeAll();
                this.manageItems(state);

            }

        }));

        logout.addActionListener((e -> {

            state.addItemPanel.removeAll();
            fileInput = null;
            this.manageItems(state);

        }));

        help.addActionListener((e -> {
            state.openPdf("app/Help_Files/AddItemsPanel.pdf");
        }));

        state.change("addItem");

    }

    public JPanel makeItem(String categoryName, String categoryDescription, String itemName, String itemDescription, double retailPrice, int quantity, byte[] imageData, ClassStates state, int quantityThreshold) {

        String needRestock = "";
        String color = "";

        if (quantity <= quantityThreshold) {
            needRestock = "Yes";
            color = "#C23E34";
        } else {
            needRestock = "No";
            color = "#0D0D0D";
        }

        JPanel itemMade = new JPanel(new BorderLayout(8, 0));
        itemMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        BufferedImage img = null;
        try {

            img = ImageIO.read(new ByteArrayInputStream(imageData));

        } catch (Exception x) {
            x.printStackTrace();
        }

        JLabel imageLabel = new JLabel();
        imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Category: " + categoryName));
        information.add(new JLabel("ItemName: " + itemName));
        information.add(new JLabel("<html><div style='width:150px;'>ItemDescription: " + itemDescription + "</div></html>"));
        information.add(new JLabel("Price: " + retailPrice));

        Color backGround = Color.decode(color);
        information.add(new JLabel("Need Restock: " + needRestock)).setForeground(backGround);

        itemMade.add(imageLabel, BorderLayout.WEST);
        itemMade.add(information, BorderLayout.CENTER);

        return itemMade;
    }

    public JPanel makeItemRemove(String categoryName, String categoryDescription, String itemName, String itemDescription, double retailPrice, int quantity, byte[] imageData, ClassStates state, int quantityThreshold) {

        String needRestock = "";
        String color = "";

        if (quantity <= quantityThreshold) {
            needRestock = "Yes";
            color = "#C23E34";
        } else {
            needRestock = "No";
            color = "#0D0D0D";
        }

        JPanel itemMade = new JPanel(new BorderLayout(8, 0));
        itemMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        BufferedImage img = null;
        try {

            img = ImageIO.read(new ByteArrayInputStream(imageData));

        } catch (Exception x) {
            x.printStackTrace();
        }

        JLabel imageLabel = new JLabel();
        imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Category: " + categoryName));
        information.add(new JLabel("ItemName: " + itemName));
        information.add(new JLabel("<html><div style='width:150px;'>ItemDescription: " + itemDescription + "</div></html>"));
        information.add(new JLabel("Price: " + retailPrice));

        Color backGround = Color.decode(color);
        information.add(new JLabel("Need Restock: " + needRestock)).setForeground(backGround);

        Button remove = new Button("Remove");
        JPanel control = new JPanel();
        control.add(remove);

        remove.addActionListener((e -> {
            sql.removeItem(itemName, itemDescription);
            sql.getInfo(items2);
            sql.getInfo(items);
            state.removeItemPanel.removeAll();
            removeItem(state);

        }));

        itemMade.add(imageLabel, BorderLayout.WEST);
        itemMade.add(information, BorderLayout.CENTER);
        itemMade.add(control, BorderLayout.EAST);

        return itemMade;
    }

    String itemNameUpdate = "";
    String itemDesUpdate = "";

    public JPanel makeItemUpdate(String categoryName, String categoryDescription, String itemName, String itemDescription, double retailPrice, int quantity, byte[] imageData, ClassStates state, int quantityThreshold, int available) {

        String needRestock = "";
        String color = "";
        String availableString = "";

        if (quantity <= quantityThreshold) {
            needRestock = "Yes";
            color = "#C23E34";
        } else {
            needRestock = "No";
            color = "#0D0D0D";
        }

        if (available == 1) {
            availableString = "No";
            color = "#C23E34";
        }

        JPanel itemMade = new JPanel(new BorderLayout(8, 0));
        itemMade.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        BufferedImage img = null;
        try {

            img = ImageIO.read(new ByteArrayInputStream(imageData));

        } catch (Exception x) {
            x.printStackTrace();
        }

        JLabel imageLabel = new JLabel();
        imageLabel.setIcon(new ImageIcon(createHighQualityScaledImage(img, 130, 175)));

        JPanel information = new JPanel();
        information.setLayout(new BoxLayout(information, BoxLayout.Y_AXIS));
        information.add(new JLabel("Category: " + categoryName));
        information.add(new JLabel("ItemName: " + itemName));
        information.add(new JLabel("<html><div style='width:150px;'>ItemDescription: " + itemDescription + "</div></html>"));
        information.add(new JLabel("Price: " + retailPrice));

        Color backGround = Color.decode(color);
        information.add(new JLabel("Need Restock: " + needRestock)).setForeground(backGround);

        if (available == 1) {

            information.add(new JLabel("Available: " + availableString)).setForeground(backGround);

        }

        Button update = new Button("Update");
        JPanel control = new JPanel();
        control.add(update);

        update.addActionListener((e -> {

            UpdateItem item = new UpdateItem(itemName, itemDescription);

            updateList.clear();
            updateList.add(item);

            itemNameUpdate = "";
            itemDesUpdate = "";
            itemNameUpdate = itemName;
            itemDesUpdate = itemDescription;

            state.updateItemPanel.removeAll();
            updateItemFinal(state);

        }));

        itemMade.add(imageLabel, BorderLayout.WEST);
        itemMade.add(information, BorderLayout.CENTER);
        itemMade.add(control, BorderLayout.EAST);

        return itemMade;
    }

    public Image createHighQualityScaledImage(Image srcImg, int targetWidth, int targetHeight) {
        // Create a new blank image with the target dimensions
        BufferedImage resizedImg = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_ARGB);

        // Get the graphics context of the new image
        Graphics2D g2d = resizedImg.createGraphics();

        // Set rendering hints to prioritize quality
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Draw the source image onto the new, resized image
        g2d.drawImage(srcImg, 0, 0, targetWidth, targetHeight, null);

        // Clean up resources
        g2d.dispose();

        // Return the high-quality scaled image
        return resizedImg;
    }

    public String encryptPassword(String password) {

        //this is the decryption using the string builder
        StringBuilder encryptedPassword = new StringBuilder();

        //this is the math operation
        for (int i = 0; i < password.length(); i++) {
            char character = password.charAt(i);
            encryptedPassword.append((char) (character + 2));
        }

        String swappedPassword = "";
        for (int i = encryptedPassword.length() - 1; i >= 0; i--) {
            char character = encryptedPassword.charAt(i);
            swappedPassword += character;
        }
        encryptedPassword.replace(0, encryptedPassword.length(), swappedPassword);

        //distracter Character
        //this adds the distracter character to the string builder
        encryptedPassword.append("@");

        return encryptedPassword.toString();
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

}
