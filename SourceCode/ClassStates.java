/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kevin.s.comics;

/**
 *
 * @author Admin
 */
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.time.LocalDate;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class ClassStates {

    JFileChooser fileChooser = new JFileChooser();

    FileInputStream fileInput;
    File file;

    public static JFrame frame = new JFrame("Kevins Comics");

    public CardLayout cardLayout;
    public JPanel containerPanel;
    public Panel mainPanel;

    Button loginButton = new Button("Login");
    Button registerButton = new Button("Create Account");
    Button forgotPassword = new Button("Forgot Password!");

    //labels
    Label userNameLable = new Label("Username:");
    Label passwordLable = new Label("Password:");
    JLabel wrong;

    //textfield
    JTextField userName = new JTextField();
    JPasswordField password = new JPasswordField();

    Panel createAccount = new Panel();
    Panel forgotPasswordPanel = new Panel();
    Panel employeePanel = new Panel();

    Panel customerPanel = new Panel();
    Panel cartPanel = new Panel();
    Panel checkoutPanel = new Panel();

    Panel managerPanel = new Panel();
    Panel manageItemsPanel = new Panel();

    Panel updateItemPanel = new Panel();
    Panel updateItemFinal = new Panel();
    Panel removeItemPanel = new Panel();
    Panel addItemPanel = new Panel();

    Panel manageEmployeesPanel = new Panel();
    Panel updateEmployeePanel = new Panel();
    Panel updateEmployeeFinal = new Panel();
    Panel removeEmployeePanel = new Panel();
    Panel addEmployeePanel = new Panel();

    Panel manageCustomerPanel = new Panel();
    Panel updateCustomerPanel = new Panel();
    Panel updateCustomerFinal = new Panel();
    Panel removeCustomerPanel = new Panel();
    Panel addCustomerPanel = new Panel();

    Panel manageDiscountsPanel = new Panel();

    Panel updateDiscountsChoosePanel = new Panel();
    Panel updateDiscountsChoosePanel2 = new Panel();
    Panel updateDiscountsPanel = new Panel();

    Panel removeDiscountsPanel = new Panel();
    Panel addDiscountsChoosePanel = new Panel();
    Panel addDiscountsChooseItemPanel = new Panel();
    Panel addDiscountsPanel = new Panel();

    Panel reportsPanel = new Panel();

    Panel customerPanelChoose = new Panel();

    Panel customerPanel2 = new Panel();
    Panel cartPanel2 = new Panel();
    Panel checkoutPanel2 = new Panel();

    Panel reportsPanelChoose = new Panel();

    Panel reportsPanelCustomer = new Panel();

    Panel wishListPanel = new Panel();

    Panel manageWishlistPerson = new Panel();
    Panel manageWishlistItem = new Panel();
    Panel wishListPanelDiscount = new Panel();

    public boolean passwordVisible = false;

    public String userNameEntered = "";
    public String passwrodEntered = "";
    public String firstname = "";
    public String lastName = "";
    public String title = "";
    public String phone = "";
    public String address = "";
    public String city = "";
    public String state = "";
    public String zip = "";
    public boolean isCustomer = false;
    public boolean isEmployee = false;
    public boolean isManager = false;
    public boolean loginValid = false;

    Button help = new Button("Help");
    Button guest = new Button("Guest");
    boolean hasAccount;

    /**
     * This class creates the frame and manage the panels.
     * And will is used to change panels.
     */
    public ClassStates() {

        frame.setSize(1080, 720);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        ImageIcon icon = new ImageIcon("Icon/Logo.png");

        LoginView login = new LoginView(this);
//        ClsSQL sql = new ClsSQL();
        CustomerView customer = new CustomerView(this);
        ManagerView manager = new ManagerView(this);

//      sql.getInfo(customer.items);
        frame.setIconImage(icon.getImage());

        cardLayout = new CardLayout();
        containerPanel = new JPanel(cardLayout);
        mainPanel = new Panel();

        wrong = new JLabel("");

        Button showPassword = new Button("Show Password");
        Button hidePassword = new Button("Hide Button");

//         Button d = new Button("add");
//         d.setBounds(50, 50, 150, 60);
//         mainPanel.add(d);
//         d.addActionListener((e -> {
//            sql.k();
//         }));
        showPassword.setBounds(810, 250, 180, 40);
        hidePassword.setBounds(810, 250, 180, 40);
        hidePassword.setVisible(false);

        mainPanel.add(showPassword);

        mainPanel.add(hidePassword);

        Font font = new Font("Arial", Font.PLAIN, 25);
        wrong.setBounds(300, 390, 500, 30);
        wrong.setForeground(Color.RED);
        wrong.setFont(font);

        loginButton.setBounds(250, 500, 150, 60);
        registerButton.setBounds(450, 500, 190, 60);
        forgotPassword.setBounds(690, 500, 200, 60);

        //for the textfields   
        userName.setFont(font);
        password.setFont(font);
        userName.setBounds(430, 105, 300, 40);
        password.setBounds(430, 250, 300, 40);

        help.setBounds(30, 600, 150, 60);
        guest.setBounds(890, 600, 150, 60);

        //for the labels
        userNameLable.setFont(new Font("Italic", Font.ITALIC, 25));
        userNameLable.setForeground(Color.WHITE);
        userNameLable.setBounds(260, 100, 140, 40);

        passwordLable.setFont(new Font("Italic", Font.ITALIC, 25));
        passwordLable.setForeground(Color.WHITE);
        passwordLable.setBounds(260, 250, 140, 40);

        help.addActionListener((e -> {
            this.openPdf("app/Help_Files/LogonView.pdf");
        }));

        userName.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                userNameEntered = "";
                userNameEntered = userName.getText();

            }
        });

        password.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                passwrodEntered = "";

                char[] passwordChars = password.getPassword();
                String passwordEntered = new String(passwordChars);

                passwrodEntered = passwordEntered;

            }
        });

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

        mainPanel.add(loginButton);
        mainPanel.add(registerButton);
        mainPanel.add(userNameLable);
        mainPanel.add(passwordLable);
        mainPanel.add(userName);
        mainPanel.add(password);
        mainPanel.add(forgotPassword);
        mainPanel.add(wrong);
        mainPanel.add(help);
        mainPanel.add(guest);

        containerPanel.add(mainPanel, "main");
        containerPanel.add(createAccount, "createAccount");
        containerPanel.add(forgotPasswordPanel, "forgotPassword");
        containerPanel.add(customerPanel, "customer");
        containerPanel.add(employeePanel, "employee");
        containerPanel.add(cartPanel, "cart");
        containerPanel.add(checkoutPanel, "checkout");
        containerPanel.add(managerPanel, "manager");
        containerPanel.add(manageItemsPanel, "manageItems");

        containerPanel.add(updateItemPanel, "updateItem");
        containerPanel.add(updateItemFinal, "updateItemFinal");
        containerPanel.add(removeItemPanel, "removeItem");
        containerPanel.add(addItemPanel, "addItem");

        containerPanel.add(manageEmployeesPanel, "manageEmployees");
        containerPanel.add(updateEmployeePanel, "updateEmployee");
        containerPanel.add(updateEmployeeFinal, "updateEmployeeFinal");
        containerPanel.add(removeEmployeePanel, "removeEmployee");
        containerPanel.add(addEmployeePanel, "addEmployee");

        containerPanel.add(manageCustomerPanel, "manageCustomer");
        containerPanel.add(updateCustomerPanel, "updateCustomer");
        containerPanel.add(updateCustomerFinal, "updateCustomerFinal");
        containerPanel.add(removeCustomerPanel, "removeCustomer");
        containerPanel.add(addCustomerPanel, "addCustomer");

        containerPanel.add(manageDiscountsPanel, "manageDiscount");
        containerPanel.add(updateDiscountsChoosePanel, "updateDiscountChoose");
        containerPanel.add(updateDiscountsChoosePanel2, "updateDiscountChoose2");
        containerPanel.add(updateDiscountsPanel, "updateDiscount");
        containerPanel.add(removeDiscountsPanel, "removeDiscount");
        containerPanel.add(addDiscountsChoosePanel, "addDiscountChoose");
        containerPanel.add(addDiscountsChooseItemPanel, "addDiscountChooseItem");
        containerPanel.add(addDiscountsPanel, "addDiscount");

        containerPanel.add(reportsPanel, "reportsPanel");

        containerPanel.add(customerPanelChoose, "customerPanelChoose");
        containerPanel.add(customerPanel2, "customerPanel2");
        containerPanel.add(cartPanel2, "cartPanel2");
        containerPanel.add(checkoutPanel2, "checkoutPanel2");

        containerPanel.add(reportsPanelChoose, "reportsPanelChoose");
        containerPanel.add(reportsPanelCustomer, "reportsPanelCustomer");

        containerPanel.add(wishListPanel, "wishList");

        containerPanel.add(manageWishlistPerson, "wishlistChoosePerson");
        containerPanel.add(manageWishlistItem, "wishlistChooseItem");
        containerPanel.add(wishListPanelDiscount, "wishlistAddDiscount");

        frame.setLocationRelativeTo(null);
        frame.add(containerPanel);
        frame.setResizable(false);
        frame.setVisible(true);

    }

    /**
     * This method is called when adding a new panel.
     * You need to add the name of the panel.
     * @param panel
     * @param name 
     */
    public void addPanel(JPanel panel, String name) {
        containerPanel.add(panel, name);

    }
    
    /**
     * this method is called when you need to change the panel to be displayed.
     * @param name 
     */
    public void change(String name) {
        cardLayout.show(containerPanel, name);
    }

    /**
     * this method is called when the application needs to open a file.
     * @param filePath 
     */
    public void openPdf(String filePath) {
        try {

            File pdfFile = new File(filePath);

            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(pdfFile);
            }
        } catch (Exception x) {
            x.printStackTrace();
        }

    }

}
