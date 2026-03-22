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
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

public class LoginView {

    ClsSQL sql = new ClsSQL();

    //imagepro
    JLabel pfpImage = new JLabel();
//    labels to validate the users information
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
    //for the file chooser if added an image
    JFileChooser fileChooser = new JFileChooser();
    JLabel wrong;
    JLabel userNamePasswordCheck;
    JLabel passwordCheckNew;
//    JLabel userNameResetCheck;
    ClsValidation validation = new ClsValidation();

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

    ArrayList<Customer> customer = new ArrayList<>();
    ArrayList<Employee> employee = new ArrayList<>();

    ArrayList<String> questions = new ArrayList<>();
    ArrayList<String> answers = new ArrayList<>();

    int id = 0;

    FileInputStream fileInput;
    File file;

    String userNameUsed = "";

    boolean passwordVisible;

    LoginView(ClassStates state) {

        state.registerButton.addActionListener((e -> {
            CreateAccount(state);
        }));

        state.forgotPassword.addActionListener((e -> {
            forgotPasswordPanel(state);
        }));

    }

    public void CreateAccount(ClassStates state) {

        fileInput = null;
        file = null;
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

        state.createAccount.add(userNameLable);
        state.createAccount.add(passwordLable);
        state.createAccount.add(userName);
        state.createAccount.add(password);

        userNamePasswordCheck = new JLabel("");
        passwordCheckNew = new JLabel("");

        userNamePasswordCheck.setBounds(230, 390, 725, 30);
        userNamePasswordCheck.setForeground(Color.RED);
        userNamePasswordCheck.setFont(font);

        passwordCheckNew.setBounds(230, 450, 600, 30);
        passwordCheckNew.setForeground(Color.RED);
        passwordCheckNew.setFont(font);

        state.createAccount.add(wrong);

        state.createAccount.add(set1Q1);
        state.createAccount.add(set1Q2);
        state.createAccount.add(set1Q3);

        state.createAccount.add(set2Q1);
        state.createAccount.add(set2Q2);
        state.createAccount.add(set2Q3);

        state.createAccount.add(set3Q1);
        state.createAccount.add(set3Q2);
        state.createAccount.add(set3Q3);

        Label instructionsQ = new Label("Select a security question then answer. Click next when done.");

        instructionsQ.setBounds(250, 100, 710, 40);
        instructionsQ.setVisible(false);

        TextField answer = new TextField();

        answer.setBounds(550, 350, 350, 40);
        answer.setVisible(false);

        Button nextQuestion = new Button("next Question");
        nextQuestion.setBounds(170, 620, 180, 40);
        nextQuestion.setVisible(false);

        state.createAccount.add(answer);
        state.createAccount.add(instructionsQ);
        state.createAccount.add(nextQuestion);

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

        state.createAccount.add(showPassword);
        state.createAccount.add(hidePassword);

        state.createAccount.add(nextBack);
        state.createAccount.add(checkUserNameAndPassword);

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
        state.createAccount.add(addImage);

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

        state.createAccount.add(help1);
        state.createAccount.add(help2);
        state.createAccount.add(help3);
        state.createAccount.add(titleCheck);
        state.createAccount.add(middileNameCheck);
        state.createAccount.add(suffixCheck);
        state.createAccount.add(addressCheck2);
        state.createAccount.add(addressCheck3);
        state.createAccount.add(enailCheck);
        state.createAccount.add(phoneCheck1);
        state.createAccount.add(phoneCheck2);

        state.createAccount.add(back);
        state.createAccount.add(submit);
        state.createAccount.add(next);
        //this is the stuff for the user information
        state.createAccount.add(title);
        state.createAccount.add(firstName);
        state.createAccount.add(middileName);
        state.createAccount.add(lastName);
        state.createAccount.add(suffix);
        state.createAccount.add(address1);
        state.createAccount.add(address2);
        state.createAccount.add(address3);
        state.createAccount.add(city);
        state.createAccount.add(zipCode);
        state.createAccount.add(statePlace);
        state.createAccount.add(email);
        state.createAccount.add(primaryPhone);
        state.createAccount.add(secondaryPhone);
        state.createAccount.add(titleLabel);
        state.createAccount.add(firstNameLabel);
        state.createAccount.add(middileLabel);
        state.createAccount.add(lastNameLabel);
        state.createAccount.add(suffixLabel);
        state.createAccount.add(address1Label);
        state.createAccount.add(address2Label);
        state.createAccount.add(address3Label);
        state.createAccount.add(cityLabel);
        state.createAccount.add(zipCodeLabel);
        state.createAccount.add(statePlaceLabel);
        state.createAccount.add(emailLabel);
        state.createAccount.add(primaryPhoneLabel);
        state.createAccount.add(secondaryPhoneLabel);
        state.createAccount.add(pfpImage);
        //this will be validater checkers
        state.createAccount.add(firstNameCheck);
        state.createAccount.add(lastNameCheck);
        state.createAccount.add(addressCheck);
        state.createAccount.add(cityCheck);
        state.createAccount.add(zipCodeCheck);
        state.createAccount.add(stateCheck);
        state.createAccount.add(userNamePasswordCheck);
        state.createAccount.add(passwordCheckNew);

        addImage.addActionListener((e -> {
            fileChooser.setDialogTitle("Select Images");
            fileChooser.setMultiSelectionEnabled(true);
            fileChooser.setFileFilter(new FileNameExtensionFilter("Image Files", "jpg", "jpeg", "png"));

            int r = fileChooser.showOpenDialog(null);
            if (r == JFileChooser.APPROVE_OPTION) {

                try {

                    //this is the file chosen from the file chooser
//                    file = null;
                    file = fileChooser.getSelectedFile();

                    //to display the image in the pfp label
                    BufferedImage bufferedImage = ImageIO.read(file);
                    Image pfpIcon = bufferedImage;

                    Image img = createHighQualityScaledImage(pfpIcon, 150, 200);

                    pfpImage.setIcon(new ImageIcon(img));

//                   fileInput = null;
                    fileInput = new FileInputStream(file);

                    byte[] byt = fileInput.readAllBytes();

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

            state.createAccount.add(userName);
            state.createAccount.add(password);

            state.createAccount.add(userNamePasswordCheck);
            state.createAccount.add(passwordCheckNew);

        }));

        nextBack.addActionListener((e -> {

            userNamePasswordCheck.setText("");
            passwordCheckNew.setText("");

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
            state.createAccount.remove(userName);
            state.createAccount.remove(password);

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
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);

                    answerTitle = "";

                    answerTitle = title.getText();

                } else {
                    titleCheck.setBackground(Color.RED);
                    titleBool = false;
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);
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
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);

                    answerFirstName = "";

                    answerFirstName = firstName.getText();

                } else {
                    firstNameBool = false;
                    firstNameCheck.setBackground(Color.RED);

                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);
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

                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);

                    answerMiddileName = "";

                    answerMiddileName = middileName.getText();

                } else {
                    middileNameBool = false;
                    middileNameCheck.setBackground(Color.RED);

                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);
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
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);

                    answerLastName = "";

                    answerLastName = lastName.getText();

                } else {

                    lastNameBool = false;
                    lastNameCheck.setBackground(Color.RED);
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);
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
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);

                    answerAddress1 = "";

                    answerAddress1 = address1.getText();

                } else {
                    address1Bool = false;
                    addressCheck.setBackground(Color.RED);

                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);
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
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);

                    answerAddress2 = "";

                    answerAddress2 = address2.getText();

                } else {
                    address2Bool = false;
                    addressCheck2.setBackground(Color.RED);

                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);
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
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);

                    answerAddress3 = "";

                    answerAddress3 = address3.getText();

                } else {
                    address3Bool = false;
                    addressCheck3.setBackground(Color.RED);

                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);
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
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);

                    answerCity = "";

                    answerCity = city.getText();

                } else {
                    cityBool = false;
                    cityCheck.setBackground(Color.RED);

                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);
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
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);

                    answerZip = "";

                    answerZip = zipCode.getText();

                } else {
                    zipCodeBool = false;
                    zipCodeCheck.setBackground(Color.RED);

                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);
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
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);

                    answerState = "";

                    answerState = statePlace.getText();

                } else {
                    statePlaceBool = false;
                    stateCheck.setBackground(Color.RED);

                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);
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
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);

                    answerEmail = "";

                    answerEmail = email.getText();

                } else {
                    emailBool = false;
                    enailCheck.setBackground(Color.RED);

                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);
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
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);

                    answerPhone1 = "";

                    answerPhone1 = primaryPhone.getText();

                } else {
                    primaryPhoneBool = false;
                    phoneCheck1.setBackground(Color.RED);

                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);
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
                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);

                    answerPhone2 = "";

                    answerPhone2 = secondaryPhone.getText();

                } else {
                    secondaryPhoneBool = false;
                    phoneCheck2.setBackground(Color.RED);

                    validation.validateButton(titleBool, firstNameBool, middileNameBool, lastNameBool, suffixBool, address1Bool, address2Bool, address3Bool, cityBool, zipCodeBool,
                            statePlaceBool, emailBool, primaryPhoneBool, secondaryPhoneBool, next);
                }
            }
        });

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

            sql.addCustomer(answerTitle, answerFirstName, answerMiddileName,
                    answerLastName, answerSuffix, answerAddress1, answerAddress2, answerAddress3, answerCity, answerZip, answerState, answerEmail,
                    answerPhone1, answerPhone2, answerUserName, answerPassword, question1, question2, question3, question1Answer, question2Answer, question3Answer, customer, fileInput, file);

            back.setVisible(true);
            nextBack.setVisible(false);
            submit.setVisible(false);

            instructionsQ.setText("Account Created Thank You! You can click the back button.");

//            state.createAccount.remove(pfpImage);
            pfpImage.setIcon(null);

        }));

        back.addActionListener((e -> {

            if (fileInput == null) {

            } else {
                try {
                    fileInput.close();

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

            state.createAccount.remove(titleLabel);
            state.createAccount.remove(firstNameLabel);
            state.createAccount.remove(middileLabel);
            state.createAccount.remove(lastNameLabel);
            state.createAccount.remove(suffixLabel);
            state.createAccount.remove(address1Label);
            state.createAccount.remove(address2Label);
            state.createAccount.remove(address3Label);

            state.createAccount.remove(cityLabel);
            state.createAccount.remove(zipCodeLabel);
            state.createAccount.remove(statePlaceLabel);
            state.createAccount.remove(emailLabel);
            state.createAccount.remove(primaryPhoneLabel);
            state.createAccount.remove(secondaryPhoneLabel);

            state.createAccount.remove(title);
            state.createAccount.remove(firstName);
            state.createAccount.remove(middileName);
            state.createAccount.remove(lastName);
            state.createAccount.remove(suffix);

            state.createAccount.remove(address1);
            state.createAccount.remove(address2);
            state.createAccount.remove(address3);
            state.createAccount.remove(city);
            state.createAccount.remove(zipCode);

            state.createAccount.remove(statePlace);
            state.createAccount.remove(email);
            state.createAccount.remove(primaryPhone);
            state.createAccount.remove(secondaryPhone);
            state.createAccount.remove(pfpImage);

            state.createAccount.remove(addImage);
//            state.createAccount.remove(userName);
//            state.createAccount.remove(password);

            state.createAccount.remove(userNameLable);
            state.createAccount.remove(passwordLable);
            state.createAccount.remove(next);
            state.createAccount.remove(back);
            state.createAccount.remove(nextBack);

//            state.createAccount.remove(firstNameCheck);
//            state.createAccount.remove(lastNameCheck);
//            state.createAccount.remove(addressCheck);
//            state.createAccount.remove(cityCheck);
//            state.createAccount.remove(zipCodeCheck);
//            state.createAccount.remove(stateCheck);
//
//            state.createAccount.remove(middileNameCheck);
//            state.createAccount.remove(titleCheck);
//            state.createAccount.remove(suffixCheck);
//            state.createAccount.remove(phoneCheck1);
//            state.createAccount.remove(phoneCheck2);
//
//            state.createAccount.remove(addressCheck2);
//            state.createAccount.remove(addressCheck3);
//            state.createAccount.remove(enailCheck);
            ////////
//              state.createAccount.add(firstNameCheck);
//            state.createAccount.add(lastNameCheck);
//            state.createAccount.add(addressCheck);
//            state.createAccount.add(cityCheck);
//            state.createAccount.add(zipCodeCheck);
//            state.createAccount.add(stateCheck);
//
//            state.createAccount.add(middileNameCheck);
//            state.createAccount.add(titleCheck);
//            state.createAccount.add(suffixCheck);
//            state.createAccount.add(phoneCheck1);
//            state.createAccount.add(phoneCheck2);
//
//            state.createAccount.add(addressCheck2);
//            state.createAccount.add(addressCheck3);
//            state.createAccount.add(enailCheck);
            state.createAccount.remove(userNamePasswordCheck);
            state.createAccount.remove(passwordCheckNew);
            state.createAccount.remove(answer);

            state.createAccount.remove(set1Q1);
            state.createAccount.remove(set1Q2);
            state.createAccount.remove(set1Q3);

            state.createAccount.remove(set2Q1);
            state.createAccount.remove(set2Q2);
            state.createAccount.remove(set2Q3);

            state.createAccount.remove(set3Q1);
            state.createAccount.remove(set3Q2);
            state.createAccount.remove(set3Q3);

            state.createAccount.remove(checkUserNameAndPassword);
            state.createAccount.remove(instructionsQ);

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

            state.change("main");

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

        state.change("createAccount");
    }

    public void forgotPasswordPanel(ClassStates state) {

        state.wrong.setText("");

        //buttons
        Button back = new Button("Back");
        Button next = new Button("Next");
        Button nextQuestion = new Button("Next");
        Button submit = new Button("Submit");
        Button nextNext = new Button("Next");
        Button help1 = new Button("help");
        Button help2 = new Button("help");
        Button help3 = new Button("help");

        help1.setBounds(820, 620, 150, 40);
        help1.setVisible(true);
        help2.setBounds(820, 620, 150, 40);
        help2.setVisible(false);
        help3.setBounds(820, 620, 150, 40);
        help3.setVisible(false);

        Label questionsTotal = new Label("Question 1/3");
        JTextField questionAnswer = new JTextField();
        Label question = new Label("");

        questionsTotal.setVisible(false);
        questionAnswer.setVisible(false);

        questionsTotal.setBounds(480, 100, 250, 30);
        question.setBounds(220, 170, 650, 40);
        questionAnswer.setBounds(390, 300, 350, 40);

        Font font = new Font("Arial", Font.PLAIN, 25);

        //textfield
        JTextField userNameReset = new JTextField();
        Label userNameResetLable = new Label("Enter UserName:");

        userNameReset.setFont(font);
        userNameReset.setBounds(500, 270, 300, 40);

        //for the labels
        userNameResetLable.setFont(new Font("Italic", Font.ITALIC, 25));
        userNameResetLable.setForeground(Color.WHITE);
        userNameResetLable.setBounds(250, 266, 220, 40);

//        userNameResetCheck = new JLabel("");
//
//        userNameResetCheck.setBounds(370, 400, 400, 30);
//        userNameResetCheck.setForeground(Color.RED);
//        userNameResetCheck.setFont(font);
        Label newPasswordLabel = new Label("Enter New Password");
        TextField newPassword = new TextField();

        newPasswordLabel.setBounds(230, 266, 250, 40);

        newPassword.setBounds(500, 270, 300, 40);

        newPasswordLabel.setVisible(false);
        newPassword.setVisible(false);

        nextQuestion.setBounds(170, 620, 120, 40);
        back.setBounds(20, 620, 120, 40);
        nextNext.setBounds(170, 620, 120, 40);

        next.setBounds(170, 620, 120, 40);
        submit.setBounds(170, 620, 120, 40);

        submit.setVisible(false);
        next.setVisible(false);
        nextQuestion.setVisible(false);
        nextNext.setVisible(false);

        state.forgotPasswordPanel.add(nextNext);
        state.forgotPasswordPanel.add(back);
        state.forgotPasswordPanel.add(userNameReset);
        state.forgotPasswordPanel.add(userNameResetLable);
//        state.forgotPasswordPanel.add(userNameResetCheck);
        state.forgotPasswordPanel.add(next);
        state.forgotPasswordPanel.add(questionsTotal);
        state.forgotPasswordPanel.add(questionAnswer);
        state.forgotPasswordPanel.add(question);
        state.forgotPasswordPanel.add(nextQuestion);
        state.forgotPasswordPanel.add(submit);
        state.forgotPasswordPanel.add(help1);
        state.forgotPasswordPanel.add(help2);
        state.forgotPasswordPanel.add(help3);

        state.forgotPasswordPanel.add(newPasswordLabel);
        state.forgotPasswordPanel.add(newPassword);

        Label wrongLabel = new Label("");
        wrongLabel.setFont(new Font("Italic", Font.ITALIC, 25));
        wrongLabel.setBounds(350, 150, 550, 40);

        Label wrongQuestion = new Label("");
        wrongQuestion.setFont(new Font("Italic", Font.ITALIC, 25));
        wrongQuestion.setBounds(420, 450, 550, 40);
        wrongQuestion.setForeground(Color.red);

        state.forgotPasswordPanel.add(wrongQuestion);

        wrongLabel.setForeground(Color.RED);

        Label questionsLabel = new Label("");
        questionsLabel.setFont(new Font("Italic", Font.ITALIC, 25));
        questionsLabel.setBounds(300, 150, 550, 40);

        state.forgotPasswordPanel.add(questionsLabel);
        state.forgotPasswordPanel.add(wrongLabel);

        Button check = new Button("Check");
        check.setBounds(170, 620, 120, 40);

        state.forgotPasswordPanel.add(check);

//        Button back = new Button("Back");
//        Button next = new Button("Next");
//        Button nextQuestion = new Button("Next");
//        Button submit = new Button("Submit");
//
//        Label questionsTotal = new Label("Question 1/3");
//        JTextField questionAnswer = new JTextField();
//
//        JTextField userNameReset = new JTextField();
//        Label userNameResetLable = new Label("Enter UserName:");
        check.addActionListener((e -> {

            sql.checkUserName(userNameReset, questions, answers);

            userNameUsed = "";
            userNameUsed = userNameReset.getText();

            if (!questions.isEmpty() && !answers.isEmpty()) {

                userNameReset.setText("");
                wrongLabel.setText("");
                userNameReset.setVisible(false);
                userNameResetLable.setVisible(false);

                questionsTotal.setVisible(true);
                questionAnswer.setVisible(true);

                check.setVisible(false);

                questionsLabel.setText(questions.get(0).toString());
                questionsLabel.setText(questions.get(0).toString());
                questionsLabel.setText(questions.get(0).toString());

                help1.setVisible(false);
                help2.setVisible(true);

                next.setVisible(true);

            } else {

                wrongLabel.setText("Username was not found try again.");

            }

        }));

//        questionAnswer.addKeyListener(new KeyListener() {
//
//            public void keyPressed(KeyEvent e) {
//            }
//
//            public void keyTyped(KeyEvent e) {
//            }
//
//            public void keyReleased(KeyEvent e) {
//
//                if (questionAnswer.getText().equalsIgnoreCase(answers.get(0))) {
//                    next.setVisible(true);
//                } else {
//                    next.setVisible(false);
//                }
//
//                if (questionAnswer.getText().equalsIgnoreCase(answers.get(1))) {
//                    nextQuestion.setVisible(true);
//                } else {
//                    nextQuestion.setVisible(false);
//                }
//
//                if (questionAnswer.getText().equalsIgnoreCase(answers.get(2))) {
//                    nextNext.setVisible(true);
//                } else {
//                    nextNext.setVisible(false);
//                }
//
//            }
//        });
        newPassword.addKeyListener(new KeyListener() {

            public void keyPressed(KeyEvent e) {
            }

            public void keyTyped(KeyEvent e) {
            }

            public void keyReleased(KeyEvent e) {

                boolean newPasswordBool = validation.validatePassword(newPassword.getText(), wrongLabel);

                if (newPasswordBool == true) {

                    submit.setVisible(true);

                } else {

                    submit.setVisible(false);

                }

            }
        });

        help1.addActionListener((e -> {
            state.openPdf("app/Help_Files/ForgotPasswordView.pdf");
        }));
        help2.addActionListener((e -> {
            state.openPdf("app/Help_Files/SecurityQuestions.pdf");
        }));
        help3.addActionListener((e -> {
            state.openPdf("app/Help_Files/NewPassword.pdf");
        }));

        submit.addActionListener((e -> {

            String p = encryptPassword(newPassword.getText());

            sql.changePassword(p, userNameUsed);

            questionsLabel.setText("Password has been changed. Thank You!");

            submit.setVisible(false);

            userNameReset.setVisible(false);
//               userNameResetLable.setVisible(false);
            userNameReset.setText("");
            newPassword.setText("");
            newPassword.setVisible(false);

            newPasswordLabel.setVisible(false);

            help1.setVisible(false);
            help2.setVisible(false);
            help3.setVisible(false);
        }));

        nextNext.addActionListener((e -> {

            if (questionAnswer.getText().equalsIgnoreCase(answers.get(2))) {

                wrongQuestion.setText("");

                next.setVisible(false);
                nextQuestion.setVisible(false);
                nextNext.setVisible(false);

                userNameReset.setText("");
                userNameReset.setVisible(false);
                userNameResetLable.setVisible(false);

                questionsTotal.setText("");
                questionsTotal.setVisible(true);
                questionAnswer.setVisible(false);

                questionAnswer.setText("");
                newPasswordLabel.setVisible(true);

                newPassword.setVisible(true);
                questionsLabel.setText("");

                nextQuestion.setVisible(false);
                nextNext.setVisible(false);

                help3.setVisible(true);
                help2.setVisible(false);

            } else {

                wrongQuestion.setText("Answer was wrong. try again!");

                next.setVisible(false);
                nextQuestion.setVisible(false);
                nextNext.setVisible(true);

            }
        }));

        nextQuestion.addActionListener((e -> {

            if (questionAnswer.getText().equalsIgnoreCase(answers.get(1))) {

                wrongQuestion.setText("");

                next.setVisible(false);
                nextQuestion.setVisible(false);
                nextNext.setVisible(true);

                userNameReset.setText("");
                userNameReset.setVisible(false);
                userNameResetLable.setVisible(false);

                questionsTotal.setText("Question 3/3");
                questionsTotal.setVisible(true);
                questionAnswer.setVisible(true);

                questionsLabel.setText(questions.get(2).toString());

                questionAnswer.setText("");

            } else {

                wrongQuestion.setText("Answer was wrong. try again!");

                next.setVisible(false);
                nextQuestion.setVisible(true);
                nextNext.setVisible(false);

            }

//            nextQuestion.setVisible(false);
        }));

        next.addActionListener((e -> {

            if (questionAnswer.getText().equalsIgnoreCase(answers.get(0))) {
                wrongQuestion.setText("");

                next.setVisible(false);
                nextQuestion.setVisible(true);
                nextNext.setVisible(false);

                userNameReset.setText("");
                userNameReset.setVisible(false);
                userNameResetLable.setVisible(false);

                questionsTotal.setText("Question 2/3");
                questionsTotal.setVisible(true);
                questionAnswer.setVisible(true);

                questionAnswer.setText("");

                questionsLabel.setText(questions.get(1).toString());
            } else {

                wrongQuestion.setText("Answer was wrong. try again!");

                next.setVisible(true);
                nextQuestion.setVisible(false);
                nextNext.setVisible(false);

            }
//            next.setVisible(false); 
        }));

        back.addActionListener((e -> {

//            state.forgotPasswordPanel.remove(userNameReset);
//            state.forgotPasswordPanel.remove(userNameResetLable);
//            state.forgotPasswordPanel.remove(questionsTotal);
//            state.forgotPasswordPanel.remove(questionAnswer);
//            state.forgotPasswordPanel.remove(next);
//            state.forgotPasswordPanel.remove(nextQuestion);
//            state.forgotPasswordPanel.remove(submit);
//            state.forgotPasswordPanel.remove(newPasswordLabel);
//            state.forgotPasswordPanel.remove(newPassword);
//            state.forgotPasswordPanel.remove(nextNext);
            state.forgotPasswordPanel.removeAll();

            questionsLabel.setText("");
            wrongLabel.setText("");
            questionAnswer.setText("");

            help1.setVisible(false);
            help2.setVisible(false);

            wrongQuestion.setText("");

            questionsTotal.setVisible(false);
            questionAnswer.setVisible(false);
            next.setVisible(false);
            nextQuestion.setVisible(false);
            nextNext.setVisible(false);
            submit.setVisible(false);
            help2.setVisible(false);

            state.change("main");
        }));

        state.change("forgotPassword");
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
