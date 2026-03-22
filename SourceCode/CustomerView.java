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
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Admin
 */
public class CustomerView {

    ClsSQL sql = new ClsSQL();
    ClsValidation validation = new ClsValidation();

    String firstName = "";
    String lastName = "";
    String title = "";
    String userNameEntered = "";
    String phone = "";

    String address = "";
    String city = "";
    String states = "";
    String zip = "";

    ArrayList<Item> items = new ArrayList<>();
    ArrayList<ItemsChosen> itemsChosen = new ArrayList<>();
    ArrayList<Wishlist> wishListItems = new ArrayList<>();

    Label tableLabel = new Label("Cart is Empty");

    Button clear = new Button("Clear Cart");

    double total;
    double taxes = 0.0825;
    double grandTotal;

    boolean cardNumberBool;
    boolean cardExpDateBool;
    boolean cvvBool;

    double realTax;

    ArrayList<Discount> discountList = new ArrayList<>();

    clsHTML html = new clsHTML();
    
    /**
     * This constructor is called when the customer view is needed.
     * It also checks if the customer or employee is login in.
     * Making sure if they are a customer or a employee.
     * @param state 
     */
    public CustomerView(ClassStates state) {

        state.guest.addActionListener((e -> {

            state.hasAccount = false;

            sql.getInfo(items);

            mainCustomerPanel(state);

        }));

        state.loginButton.addActionListener((e -> {

            firstName = "";
            lastName = "";
            title = "";
            userNameEntered = "";
            phone = "";
            address = "";
            city = "";
            states = "";
            zip = "";

            state.firstname = "";
            state.lastName = "";
            state.title = "";
            state.phone = "";
            state.address = "";
            state.city = "";
            state.state = "";
            state.zip = "";

            state.loginValid = sql.loginButtonValid(state.userNameEntered, state.passwrodEntered);

            if (state.loginValid == true) {

                state.title = sql.getTitel(state.userNameEntered, state.passwrodEntered);

                if (state.title.equals("Customer")) {

                    sql.getInfo(items);
                    sql.getWishlist(wishListItems, state.userNameEntered);

                    state.firstname = sql.getNameFirst(state.userNameEntered, state.passwrodEntered);
                    state.lastName = sql.getNameLast(state.userNameEntered, state.passwrodEntered);
                    state.phone = sql.getPhoneNumber(state.userNameEntered, state.passwrodEntered);
                    state.address = sql.getAddress(state.userNameEntered, state.passwrodEntered);
                    state.city = sql.getCity(state.userNameEntered, state.passwrodEntered);
                    state.state = sql.getState(state.userNameEntered, state.passwrodEntered);
                    state.zip = sql.getZip(state.userNameEntered, state.passwrodEntered);

                    state.userName.setText("");
                    state.password.setText("");
                    state.wrong.setText("");

                    firstName = state.firstname;
                    lastName = state.lastName;
                    title = state.title;
                    userNameEntered = state.userNameEntered;
                    phone = state.phone;

                    address = state.address;
                    city = state.city;
                    states = state.state;
                    zip = state.zip;

                    state.hasAccount = true;

                    mainCustomerPanel(state);

                }

            } else {
                state.wrong.setText("UserName or Password was wrong try agian.");
            }

        }));

    }

    /**
     * This method is the customer main panel it has all the items information
     * Where the user will be able to navigate the app.
     * @param state 
     */
    public void mainCustomerPanel(ClassStates state) {

        total = 0;
        grandTotal = 0;

        //this will be the items that i will add to the the panel
        Button logout = new Button("Log Out");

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

        Button wishListButton = new Button("Wishlist");

        wishListButton.setBounds(30, 350, 150, 50);

        //this section is to add items to the panel
        state.customerPanel.add(logout);
        state.customerPanel.add(mainScroll);

        state.customerPanel.add(categoryLabel);
        state.customerPanel.add(categoryMarvel);
        state.customerPanel.add(categoryDc);
        state.customerPanel.add(all);

        state.customerPanel.add(searchLabel);
        state.customerPanel.add(search);
        state.customerPanel.add(searchSubmit);
        state.customerPanel.add(cart);
        state.customerPanel.add(help);

        state.customerPanel.add(wishListButton);

        wishListButton.addActionListener((e -> {
            state.customerPanel.removeAll();
            wishListPanelMain(state);
        }));
 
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

            state.hasAccount = false;

            state.customerPanel.removeAll();
            state.cartPanel.removeAll();
            itemsChosen.clear();
            items.clear();

            discountList.clear();

            state.userNameEntered = "";
            state.passwrodEntered = "";

            userNameEntered = "";

            state.change("main");

        }));

        if (state.hasAccount == false) {
            cart.setVisible(false);
        } else {
            cart.setVisible(true);
        }

        if (state.hasAccount == false) {
            wishListButton.setVisible(false);
        } else {
            wishListButton.setVisible(true);
        }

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

            state.customerPanel.removeAll();
            cartPanel(state);

        }));

        state.change("customer");
    }

    /**
     * This is the customer panel where all the items added to it will be calculated.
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
        displayName.setText("Name: " + firstName + " " + lastName);
        displayName.setBounds(550, 280, 420, 35);
        displayName.setVisible(false);

        displayAddress.setText("");
        displayAddress.setText("Address: " + address);
        displayAddress.setBounds(550, 320, 420, 35);
        displayAddress.setVisible(false);

        displayCity.setText("");
        displayCity.setText("City: " + city);
        displayCity.setBounds(550, 360, 420, 35);
        displayCity.setVisible(false);

        displayState.setText("");
        displayState.setText("State: " + states);
        displayState.setBounds(550, 400, 420, 35);
        displayState.setVisible(false);

        displayZip.setText("");
        displayZip.setText("ZipCode: " + zip);
        displayZip.setBounds(550, 440, 420, 35);
        displayZip.setVisible(false);

        discountApplied.setBounds(300, 621, 230, 35);
        discountApplied.setFont(new Font("Arial", Font.ITALIC, 20));
        discountApplied.setForeground(Color.WHITE);
        discountApplied.setText("");

        //adding the items to the customer panel  
        state.cartPanel.add(discountApplied);
        state.cartPanel.add(logout);
        state.cartPanel.add(tableScroll, BorderLayout.CENTER);
        state.cartPanel.add(tableLabel);
        state.cartPanel.add(totalLabel);
        state.cartPanel.add(checkout);
        state.cartPanel.add(clear);

        state.cartPanel.add(nextBack);
        state.cartPanel.add(submit);

        state.cartPanel.add(cardLabel);
        state.cartPanel.add(cardNumber);
        state.cartPanel.add(experationDateLabel);
        state.cartPanel.add(experationDate);
        state.cartPanel.add(cvvLabel);
        state.cartPanel.add(cvv);
        state.cartPanel.add(dicountLabel);
        state.cartPanel.add(discount);
        state.cartPanel.add(checkCode);

        state.cartPanel.add(cardNumberCheck);
        state.cartPanel.add(expDateCheck);
        state.cartPanel.add(cvvCheck);
//      state.cartPanel.add(discountCheck);

        state.cartPanel.add(cardWrong);
        state.cartPanel.add(dateWrong);
        state.cartPanel.add(cvvWrong);
        state.cartPanel.add(discountWrong);

        state.cartPanel.add(taxlabel);
        state.cartPanel.add(grandTotalLabel);

        state.cartPanel.add(help1);
        state.cartPanel.add(help2);

        state.cartPanel.add(displayName);
        state.cartPanel.add(displayAddress);
        state.cartPanel.add(displayCity);
        state.cartPanel.add(displayState);
        state.cartPanel.add(displayZip);

        state.cartPanel.add(tableScroll2);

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
                            discountList.remove(i);
                        }

                    }

                }

            } else {
                discountWrong.setText("Discount is expired! or invalid");
                for (int i = 0; i < discountList.size(); i++) {
                    if (discount.getText().equalsIgnoreCase(discountList.get(i).code)) {
                        discountList.remove(i);
                    }
                }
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

            sql.confirmPurchase(items, itemsChosen, discountList, userNameEntered, cardNumber, experationDate, cvv);

            html.generateReceipt(firstName, lastName, phone, itemsChosen, discountList, total, realTax, grandTotal);

            itemsChosen.clear();
            discountList.clear();

            sql.getInfo(items);

            state.cartPanel.removeAll();

            discountApplied.setText("");

            this.mainCustomerPanel(state);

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

            state.cartPanel.removeAll();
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
 
            state.customerPanel.removeAll();

        }));

        state.change("cart");
    }

    /**
     * This is the wish list panel where all items added to it will be displayed.
     * The user will also be able to add items to the cart through here.
     * @param state 
     */
    public void wishListPanelMain(ClassStates state) {

        Label title = new Label("Wishlist");

        Button back = new Button("Back");

        JPanel itemsPanel = new JPanel();
        itemsPanel.setLayout(new BoxLayout(itemsPanel, BoxLayout.Y_AXIS));
        JScrollPane mainScroll = new JScrollPane(itemsPanel);
        mainScroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        title.setBounds(500, 20, 90, 30);
        back.setBounds(20, 620, 120, 40);
        mainScroll.setBounds(150, 90, 820, 500);

        state.wishListPanel.add(title);
        state.wishListPanel.add(back);
        state.wishListPanel.add(mainScroll);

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

        back.addActionListener((e -> {
            state.wishListPanel.removeAll();
            mainCustomerPanel(state);
        }));

        state.change("wishList");
    }

    /**
     * This method is what makes and displays the items to the wish list.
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

        int max = Math.max(quantity, 1);

        SpinnerNumberModel model = new SpinnerNumberModel(1, 1, max, 1);
        JSpinner qty = new JSpinner(model);
        JButton add = new JButton("Add");
        JButton remove = new JButton("Remove");
        control.add(new JLabel("Qty: "));
        control.add(qty);
        control.add(add);
        control.add(remove);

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

        remove.addActionListener((e -> {
            sql.removeWishlistItem(state.userNameEntered, itemName, itemDescription);
            sql.getWishlist(wishListItems, state.userNameEntered);
            state.wishListPanel.removeAll();
            wishListPanelMain(state);
        }));

        if (state.hasAccount == false) {
            qty.setEnabled(false);
            add.setEnabled(false);
        }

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

    /**
     * This method is in charge of removing duplicated items in the discount array list.
     * @param discountList 
     */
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

    /**
     * This adds items to the table model for the cart.
     * @param model
     * @param name
     * @param price
     * @param amount 
     */
    public void addItemToTabel(DefaultTableModel model, String name, double price, int amount) {
        model.addRow(new Object[]{name, price, amount, "+", "-"});
    }

    /**
     * This adds and displays the items that are for sale.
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
        JButton addWishlist = new JButton("Add To Wishlist");
        control.add(new JLabel("Qty: "));
        control.add(qty);
        control.add(add);
        control.add(addWishlist);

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

        addWishlist.addActionListener((e -> {

            sql.addWishlist(state.userNameEntered, itemName, itemDescription);
            sql.getWishlist(wishListItems, state.userNameEntered);

        }));

        if (state.hasAccount == false) {
            qty.setEnabled(false);
            add.setEnabled(false);
        }

        if (state.hasAccount == false) {
            addWishlist.setEnabled(false);
        }
         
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

    /**
     * This method is in charge of making the images used look good.
     * @param srcImg
     * @param targetWidth
     * @param targetHeight
     * @return 
     */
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

    /**
     * This method displays more information on items when image is clicked.
     * @param categoryName
     * @param categoryDescription
     * @param itemName
     * @param itemDescription
     * @param retailPrice
     * @param quantity
     * @param imageData
     * @param state 
     */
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

}
