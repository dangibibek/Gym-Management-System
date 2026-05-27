//importing required packages
import java.awt.*;
import javax.swing.*;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class GymGUI{
    //making instance variables 
    private ArrayList<GymMember> member=new ArrayList<GymMember>();
    private JLabel id, name,gender, location,phone,email,DOB,membershipStartDate,referralSource,paidAmount , removalReason,trainersName, plan, regularPlanPrice, premiumPlanPrice, discountAmount;

    private JTextField idTxt,nameTxt, locationTxt, phoneTxt,emailTxt, referralSourceTxt,paidAmountTxt , removalReasonTxt, trainersNameTxt,membershipStartDateTxt, discountAmountTxt, regularPlanPriceTxt, premiumPlanPriceTxt;
    private JComboBox dateBox,monthBox, yearBox, membershipYear,membershipMonth, membershipDate, planBox;
    private JRadioButton maleRadioButton,femaleRadioButton;
    private JButton addRegularMember, addPremiumMember, activateMembership, deactivateMembership, markAttendance, upgradePlan, calculateDiscount, revertRegularMember,revertPremiumMember,payDueAmount, display, clear,saveToFile, readFromFile;
    private JFrame frame;
    private JTextArea area;
    private JCheckBox online, cash;
    private JScrollPane regularScroll,premiumScroll;

    //constructor

    public GymGUI(){ 
        //implementation
        frame=new JFrame("24046366 Bibek Dangi");
        frame.setSize(1200,800);
        frame.setResizable(true);
        frame.setLayout(null);
        
        

        //setting label 
        id=new JLabel("ID ");
        id.setBounds(20,20,100,20);

        name=new JLabel("Name ");
        name.setBounds(20,50,100,20);

        gender=new JLabel("Gender ");
        gender.setBounds(20,80,100,20);

        DOB=new JLabel("DOB");
        DOB.setBounds(20,110,100,20);

        email=new JLabel("Email");
        email.setBounds(20,140,100,20);

        location=new JLabel("Location");
        location.setBounds(20,170,100,20);

        plan=new JLabel("Plan");
        plan.setBounds(20,200,100,20);

        discountAmount=new JLabel("Discount Amount");
        discountAmount.setBounds(20,230,100,20);

        trainersName=new JLabel("Trainer's name");
        trainersName.setBounds(660,20,100,20);

        referralSource=new JLabel("Referral source");
        referralSource.setBounds(660,50,100,20);

        phone=new JLabel("Phone no.");
        phone.setBounds(660,80,100,20);

        membershipStartDate=new JLabel("Membership start date");
        membershipStartDate.setBounds(660,110,150,20);

        paidAmount=new JLabel("Paid amount");
        paidAmount.setBounds(660,140,100,20);

        removalReason=new JLabel("Removal reason");
        removalReason.setBounds(660,170,100,20);

        regularPlanPrice=new JLabel("Regular plan price");
        regularPlanPrice.setBounds(660,200,150,20);

        premiumPlanPrice=new JLabel("Premium plan price");
        premiumPlanPrice.setBounds(660,230,150,20);

        //adding radio button 
        JRadioButton maleRadio= new JRadioButton("Male");
        JRadioButton femaleRadio= new JRadioButton("Female");                         
        ButtonGroup genderGroup= new ButtonGroup();

        maleRadio.setBounds(160,80,80,20);
        femaleRadio.setBounds(240,80,100,20);

        genderGroup.add(maleRadio);
        genderGroup.add(femaleRadio);

        //adding textfield 
        idTxt=new JTextField(50);
        idTxt.setBounds(160,20,242,20);

        nameTxt=new JTextField(50);
        nameTxt.setBounds(160,50,242,20);

        emailTxt=new JTextField(50);
        emailTxt.setBounds(160,140,242,20);

        locationTxt=new JTextField(50);
        locationTxt.setBounds(160,170,242,20);

        discountAmountTxt=new JTextField(50);
        discountAmountTxt.setBounds(160,230,242,20);
        discountAmountTxt.setEditable(false);

        trainersNameTxt=new JTextField(50);
        trainersNameTxt.setBounds(910,20,242,20);

        referralSourceTxt=new JTextField(50);
        referralSourceTxt.setBounds(910,50,242,20);

        phoneTxt=new JTextField(50);
        phoneTxt.setBounds(910,80,242,20);

        paidAmountTxt=new JTextField(50);
        paidAmountTxt.setBounds(910,140,242,20);

        removalReasonTxt=new JTextField(50);
        removalReasonTxt.setBounds(910,170,242,20);

        regularPlanPriceTxt=new JTextField(50);
        regularPlanPriceTxt.setBounds(910,200,242,20);
        regularPlanPriceTxt.setEditable(false);
        regularPlanPriceTxt.setText("6500");

        premiumPlanPriceTxt=new JTextField(50);
        premiumPlanPriceTxt.setBounds(910,230,242,20);
        premiumPlanPriceTxt.setEditable(false);
        premiumPlanPriceTxt.setText("50000");

        //DOB combobox
        Integer[] years = new Integer[76];
        for (int i = 0; i < 76; i++) {
            years[i] = 1950 + i;
        }
        JComboBox<Integer> yearBox = new JComboBox<>(years);
        yearBox.setBounds(320,110,80,20);

        String[] months = {"January", "February", "March", "April", "May", "June", "July","August", "September", "October", "November", "December"};
        JComboBox<String> monthBox = new JComboBox<>(months);
        monthBox.setBounds(240,110,80,20);

        Integer[] dates = new Integer[31];
        for (int i = 0; i < 31; i++) {
            dates[i] = i + 1;
        }
        JComboBox<Integer> dateBox = new JComboBox<>(dates);
        dateBox.setBounds(160,110,80,20);

        //membership start date comboBox
        Integer[] year = new Integer[36];
        for (int i = 0; i < 36; i++) {
            years[i] = 1990 + i;
        }
        JComboBox<Integer> membershipYear = new JComboBox<>(years);
        membershipYear.setBounds(1070,110,80,20);

        String[] month = {"January", "February", "March", "April", "May", "June", "July","August", "September", "October", "November", "December"};
        JComboBox<String> membershipMonth = new JComboBox<>(months);
        membershipMonth.setBounds(990,110,80,20);

        Integer[] date = new Integer[31];
        for (int i = 0; i < 31; i++) {
            dates[i] = i + 1;
        }
        JComboBox<Integer> membershipDate= new JComboBox<>(dates);
        membershipDate.setBounds(910,110,80,20);

        //comboBox for plan
        String[] plans={"Basic","Standard","Deluxe"};
        JComboBox<String> planBox=new JComboBox<>(plans);
        planBox.setBounds(160,200,242,20);

        //buttons
        addRegularMember=new JButton("Add regular member");
        addRegularMember.setBounds(20,650,180,25);
        addRegularMember.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    try{
                        int id=Integer.parseInt(idTxt.getText());
                        String name=nameTxt.getText();
                        String location=locationTxt.getText();
                        String phone=phoneTxt.getText();
                        String email=emailTxt.getText();
                        String gender=maleRadio.isSelected() ? "Male":"Female";
                        String dob=yearBox.getSelectedItem()+"-"+ monthBox.getSelectedItem()+"-"+ dateBox.getSelectedItem();
                        String mStart=membershipYear.getSelectedItem()+"-"+membershipMonth.getSelectedItem()+"-"+membershipDate.getSelectedItem();
                        String referralSource=referralSourceTxt.getText();

                        if (idTxt.getText().isEmpty()||name.isEmpty()||location.isEmpty()||phone.isEmpty()||email.isEmpty()||referralSource.isEmpty()){
                            JOptionPane.showMessageDialog(frame,"Please fill all the required fields ","Incomplete information",JOptionPane.WARNING_MESSAGE);
                            return;
                        }

                        for(GymMember members:member){
                            if(members.getId()==id){
                                JOptionPane.showMessageDialog(frame, "ID already exists. Please enter a unique ID.", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                        }
                        RegularMember members=new RegularMember(id,name,location,phone,email,gender,dob,mStart,referralSource);
                        member.add(members);

                        String message="Regular member has been added sucessfully!\n\n"+"ID:"+id+"\n"+"Name:"+name+"\n"+"Location:"+location+"\n"+"Phone:"+phone+"\n"+"Email:"+email+"\n"+"Gender:"+gender+"\n"+"Date of Birth:"+dob+"\n"+"Membership Start Date:"+mStart+"\n"+"Referral Source:"+referralSource;
                        JOptionPane.showMessageDialog(frame,message,"Sucessfully added",JOptionPane.INFORMATION_MESSAGE);

                    }
                    catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(frame,"Please enter a numeric ID","Invalid ID",JOptionPane.WARNING_MESSAGE);
                    }

                }
            });

        addPremiumMember=new JButton("Add premium member");
        addPremiumMember.setBounds(20,690,180,25);
        addPremiumMember.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    try{
                        int id=Integer.parseInt(idTxt.getText());//here, Integer is a wrapper class
                        String name=nameTxt.getText();
                        String location=locationTxt.getText();
                        String phone=locationTxt.getText();
                        String email=emailTxt.getText();
                        String trainersName=trainersNameTxt.getText();
                        String gender=maleRadio.isSelected() ? "Male": femaleRadio.isSelected() ? "Female": "";
                        String dob=dateBox.getSelectedItem()+ "-" + monthBox.getSelectedItem() + "-" + yearBox.getSelectedItem();
                        String mStart=membershipYear.getSelectedItem()+ "-" + membershipMonth.getSelectedItem() + "-" + membershipDate.getSelectedItem(); 

                        //validation for empty fields and agreement checkbox
                        if(idTxt.getText().isEmpty() || name.isEmpty() || location.isEmpty() || phone.isEmpty() || email.isEmpty() || trainersName.isEmpty() || gender.isEmpty() ){
                            JOptionPane.showMessageDialog(frame,"Please fill all the required fields.","Incomplete information",JOptionPane.WARNING_MESSAGE);
                            return;
                        }              
                        /* else{
                        JOptionPane.showMessageDialog(frame,"Registration was successfull","Inforation success",JOptionPane.INFORMATION_MESSAGE);
                        return; }   */

                        for(GymMember members:member){
                            if(members.getId()==id){
                                JOptionPane.showMessageDialog(frame, "ID already exists. Please enter a unique ID.", "Duplicate ID", JOptionPane.ERROR_MESSAGE);
                                return;
                            }
                        }
                        PremiumMember members=new PremiumMember(id,name,location,phone,email,gender,dob,mStart,trainersName);
                        member.add(members);
                        String message="Premium member has been added sucessfully!\n\n"+"ID:"+id+"\n"+"Name:"+name+"\n"+"Location:"+location+"\n"+"Phone:"+phone+"\n"+"Email:"+email+"\n"+"Gender:"+gender+"\n"+"Date of Birth:"+dob+"\n"+"Membership Start Date:"+mStart+"\n"+"Trainer's Name:"+trainersName;
                        JOptionPane.showMessageDialog(frame,message,"Sucessfully added",JOptionPane.INFORMATION_MESSAGE);

                    } 

                    catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(frame,"Please enter a numeric ID","Invalid ID", JOptionPane.WARNING_MESSAGE);
                    }
                }
            });

        // Activate Membership button
        activateMembership=new JButton("Activate membership");
        activateMembership.setBounds(210,650,180,25);  
        activateMembership.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    try{
                        int id = Integer.parseInt(idTxt.getText());
                        boolean found=false;
                        for(GymMember members:member){
                            if(members.getId()==id){
                                members.activeMembership();
                                JOptionPane.showMessageDialog(frame,"Membership activated for ID:"+id+"\n");
                                found=true;
                                break;
                            }
                        }
                        if(!found){
                            JOptionPane.showMessageDialog(frame,"Member not found","Error",JOptionPane.ERROR_MESSAGE);

                        }
                    }
                    catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(frame,"Please enter a valid numeric ID.","Invalid ID",JOptionPane.ERROR_MESSAGE);
                    }
                }

            });

        // Deactivate Membership button  
        deactivateMembership=new JButton("Deactivate membership");
        deactivateMembership.setBounds(210,690,180,25);
        deactivateMembership.addActionListener(new ActionListener(){
                @Override
                public void actionPerformed(ActionEvent e){
                    try{
                        int id = Integer.parseInt(idTxt.getText());

                        // Check if ID is empty
                        if(idTxt.getText().isEmpty()){
                            JOptionPane.showMessageDialog(frame, "Please enter a Member ID.", "Missing ID", JOptionPane.WARNING_MESSAGE);
                            return;
                        }

                        JOptionPane.showMessageDialog(frame, "Membership deactivated successfully", "Deactivation successful", JOptionPane.INFORMATION_MESSAGE);
                    }
                    catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(frame, "Please enter a numeric ID", "Invalid ID", JOptionPane.WARNING_MESSAGE);
                    }
                }
            });

        markAttendance=new JButton("Mark Attendance");
        markAttendance.setBounds(400,650,180,25);
        markAttendance.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    try{
                        int id=Integer.parseInt(idTxt.getText());
                        boolean found=false;
                        for(GymMember members:member){
                            if(members.getId()==id){
                                if(!members.activeStatus()){
                                    JOptionPane.showMessageDialog(frame,"Membership is not active","Error",JOptionPane.ERROR_MESSAGE);
                                    return;
                                }
                                members.markAttendance();
                                JOptionPane.showMessageDialog(frame,
                                    "Attendance marked for ID:"+id+"\nAttendance:"+members.getAttendance()+"\nCurrent Loyalty Points:"+ members.getLoyaltyPoints(),
                                    "Sucess",
                                    JOptionPane.INFORMATION_MESSAGE);
                                found=true;
                                break;
                            }
                        }
                        if(!found){
                            JOptionPane.showMessageDialog(frame,"Member not found.","Error",JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(frame,"Please enter a valid numeric ID.","Input Error",JOptionPane.ERROR_MESSAGE);
                    }
                }

            });

        upgradePlan=new JButton("Upgrade Plan");
        upgradePlan.setBounds(400,690,180,25);
        upgradePlan.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        if (idTxt.getText().isEmpty()) {
                            JOptionPane.showMessageDialog(frame,
                                "Please enter Member ID to upgrade plan.", "Input Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        int memberId = Integer.parseInt(idTxt.getText());
                        String newPlan = planBox.getSelectedItem().toString();
                        boolean found = false;
                        for (GymMember members : member) {
                            if (members.getId() == memberId && members instanceof RegularMember) {
                                RegularMember regular = (RegularMember) members;
                                String msg = regular.upgradePlan(newPlan);
                                double price = 6500;
                                if (newPlan.equalsIgnoreCase("standard")) {
                                    price = 12500;
                                } else if (newPlan.equalsIgnoreCase("deluxe")) {
                                    price = 18500;
                                }
                                regularPlanPriceTxt.setText(String.valueOf(price));
                                JOptionPane.showMessageDialog(frame,msg, "Upgrade Plan", JOptionPane.INFORMATION_MESSAGE);
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            JOptionPane.showMessageDialog(frame,
                                "Regular member not found.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame,
                            "Please enter a valid numeric ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

        calculateDiscount=new JButton("Calculate discount");
        calculateDiscount.setBounds(590,650,180,25);
        calculateDiscount.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        if (idTxt.getText().isEmpty()) {
                            JOptionPane.showMessageDialog(frame,
                                "Please enter Member ID to calculate discount.", "Input Error", JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        int memberId = Integer.parseInt(idTxt.getText());
                        boolean found = false;
                        for (GymMember members : member) {
                            if (members.getId() == memberId && members instanceof PremiumMember) {
                                PremiumMember premium = (PremiumMember) members;
                                String msg = premium.calculateDiscount();
                                discountAmountTxt.setText(String.valueOf(premium.getDiscountAmount()));
                                JOptionPane.showMessageDialog(frame,
                                    msg, "Calculate Discount", JOptionPane.INFORMATION_MESSAGE);
                                found = true;
                                break;
                            }
                        }
                        if (!found) {
                            JOptionPane.showMessageDialog(frame,
                                "Premium member not found.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame,
                            "Please enter a valid numeric ID.", "Input Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

        revertRegularMember=new JButton("Revert regular member");
        revertRegularMember.setBounds(590,690,180,25);
        revertRegularMember.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    try{
                        int memberId=Integer.parseInt(idTxt.getText());
                        String removalReason=removalReasonTxt.getText();
                        boolean memberFound=false;
                        if(idTxt.getText().isEmpty()||removalReason.isEmpty()){
                            JOptionPane.showMessageDialog(frame,"Please enter Member ID and Removal Reason to revert Regular Member","Incomplete Input",JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        for(GymMember members:member){
                            if(members.getId()== memberId && members instanceof RegularMember){
                                RegularMember regular=(RegularMember)members;
                                String reason=removalReasonTxt.getText();
                                regular.revertRegularMember(reason);
                                JOptionPane.showMessageDialog(frame,"Regular member reverted for ID:"+memberId,"Revert Member",JOptionPane.INFORMATION_MESSAGE);
                                memberFound=true;
                                break;
                            }
                        }
                        if(!memberFound){
                            JOptionPane.showMessageDialog(frame,"Regular Member not found.","Input Error",JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(frame,"Please enter a valid numeric ID.","Input Error",JOptionPane.ERROR_MESSAGE);
                    }
                }

            });

        readFromFile=new JButton("Read From File");
        readFromFile.setBounds(590,730,180,25);
        readFromFile.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    try {
                        // Create a file reader
                        FileReader fileReader = new FileReader("MemberDetails.txt");
                        BufferedReader bufferedReader = new BufferedReader(fileReader);

                        // Create a new frame for display
                        JFrame displayFrame = new JFrame("Member Details from File");
                        displayFrame.setSize(800, 400);
                        displayFrame.setLayout(new BorderLayout());

                        // Create a text area for display
                        JTextArea textArea = new JTextArea();
                        textArea.setEditable(false);

                        // Add scroll pane
                        JScrollPane scrollPane = new JScrollPane(textArea);
                        displayFrame.add(scrollPane, BorderLayout.CENTER);

                        // Read and display file contents
                        StringBuilder sb = new StringBuilder();
                        String line;
                        while ((line = bufferedReader.readLine()) != null) {
                            sb.append(line).append("\n");
                        }

                        // Set the text
                        textArea.setText(sb.toString());

                        // Close reader
                        bufferedReader.close();
                        fileReader.close();

                        // Display the frame
                        displayFrame.setVisible(true);
                    } catch (FileNotFoundException ex) {
                        JOptionPane.showMessageDialog(frame, "File not found: MemberDetails.txt", "Error", JOptionPane.ERROR_MESSAGE);
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame, "Error reading from file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }

            });

        revertPremiumMember=new JButton("Revert premium member");
        revertPremiumMember.setBounds(400,730,180,25);
        revertPremiumMember.addActionListener(new ActionListener(){
                public void actionPerformed(ActionEvent e){
                    try{
                        int memberId=Integer.parseInt(idTxt.getText());
                        boolean memberFound=false;
                        if(idTxt.getText().isEmpty()){
                            JOptionPane.showMessageDialog(frame,"Please enter Member ID to revert Premium Member","Invalid Input",JOptionPane.ERROR_MESSAGE);
                            return;
                        }
                        for(GymMember members:member){
                            if(members.getId()== memberId && members instanceof PremiumMember){
                                PremiumMember premium=(PremiumMember)members;
                                premium.revertPremiumMember();
                                JOptionPane.showMessageDialog(frame,"Premium member reverted for ID:"+memberId,"Revert Member",JOptionPane.INFORMATION_MESSAGE);
                                memberFound=true;
                                break;
                            }
                        }
                        if(!memberFound){
                            JOptionPane.showMessageDialog(frame,"Regular Member not found.","Input Error",JOptionPane.ERROR_MESSAGE);
                        }
                    }
                    catch(NumberFormatException ex){
                        JOptionPane.showMessageDialog(frame,"Please enter a valid numeric ID.","Input Error",JOptionPane.ERROR_MESSAGE);
                    }
                }

            });

        payDueAmount=new JButton("Pay due amount");
        payDueAmount.setBounds(780,650,180,25);
        payDueAmount.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        int id = Integer.parseInt(idTxt.getText());

                        // Check if ID and amount are provided
                        if (idTxt.getText().isEmpty()) {
                            JOptionPane.showMessageDialog(frame, "Please enter a Member ID.", "Missing ID", JOptionPane.WARNING_MESSAGE);
                            return;
                        }

                        if (paidAmountTxt.getText().isEmpty()) {
                            JOptionPane.showMessageDialog(frame, "Please enter an amount to pay.", "Missing Amount", JOptionPane.WARNING_MESSAGE);
                            return;
                        }

                        double amount = Double.parseDouble(paidAmountTxt.getText());
                        boolean found = false;

                        for (GymMember members : member) {
                            if (members.getId() == id) {
                                found = true;

                                // Check if member is valid and exists
                                if (members instanceof PremiumMember) {
                                    PremiumMember premMember = (PremiumMember) members;
                                    String paymentResult = premMember.payDueAmount(amount);
                                    JOptionPane.showMessageDialog(frame, paymentResult, "Payment Status", JOptionPane.INFORMATION_MESSAGE);
                                } else {
                                    JOptionPane.showMessageDialog(frame, 
                                        "This feature is only available for Premium Members.", 
                                        "Member Type Error", 
                                        JOptionPane.ERROR_MESSAGE);
                                }
                                break;
                            }
                        }

                        if (!found) {
                            JOptionPane.showMessageDialog(frame, "Member not found.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(frame, "Please enter valid numeric values.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

        display=new JButton("Display");
        display.setBounds(780,690,180,25);
        display.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (member.isEmpty()) {
                        area.setText("No members to display.");
                        return;
                    }

                    StringBuilder displayText = new StringBuilder();
                    displayText.append("=== Gym Membership System - Members List ===\n\n");

                    // Display Regular Members
                    displayText.append("=== REGULAR MEMBERS ===\n");
                    boolean hasRegularMembers = false;
                    for (GymMember members : member) {
                        if (members instanceof RegularMember) {
                            hasRegularMembers = true;
                            RegularMember regMember = (RegularMember) members;
                            displayText.append("ID: ").append(regMember.getId()).append("\n");
                            displayText.append("Name: ").append(regMember.getName()).append("\n");
                            displayText.append("Gender: ").append(regMember.getGender()).append("\n");
                            displayText.append("Email: ").append(regMember.getEmail()).append("\n");
                            displayText.append("Phone: ").append(regMember.getPhone()).append("\n");
                            displayText.append("Location: ").append(regMember.getLocation()).append("\n");
                            displayText.append("DOB: ").append(regMember.getDOB()).append("\n");
                            displayText.append("Membership Start: ").append(regMember.getMembershipStartDate()).append("\n");
                            displayText.append("Active Status: ").append(regMember.activeStatus()).append("\n");
                            displayText.append("Plan: ").append(regMember.getPlan()).append("\n");
                            displayText.append("Price: ").append(regMember.getPrice()).append("\n");
                            displayText.append("Attendance: ").append(regMember.getAttendance()).append("\n");
                            displayText.append("Eligible for Upgrade: ").append(regMember.getIsEligibleForUpgrade()).append("\n");
                            displayText.append("Referral Source: ").append(regMember.getReferralSource()).append("\n");
                            if (!regMember.getRemovalReason().isEmpty()) {
                                displayText.append("Removal Reason: ").append(regMember.getRemovalReason()).append("\n");
                            }
                            displayText.append("--------------------------------\n");
                        }
                    }
                    if (!hasRegularMembers) {
                        displayText.append("No regular members found.\n");
                    }

                    // Display Premium Members
                    displayText.append("\n=== PREMIUM MEMBERS ===\n");
                    boolean hasPremiumMembers = false;
                    for (GymMember members : member) {
                        if (members instanceof PremiumMember) {
                            hasPremiumMembers = true;
                            PremiumMember premMember = (PremiumMember) members;
                            displayText.append("ID: ").append(premMember.getId()).append("\n");
                            displayText.append("Name: ").append(premMember.getName()).append("\n");
                            displayText.append("Gender: ").append(premMember.getGender()).append("\n");
                            displayText.append("Email: ").append(premMember.getEmail()).append("\n");
                            displayText.append("Phone: ").append(premMember.getPhone()).append("\n");
                            displayText.append("Location: ").append(premMember.getLocation()).append("\n");
                            displayText.append("DOB: ").append(premMember.getDOB()).append("\n");
                            displayText.append("Membership Start: ").append(premMember.getMembershipStartDate()).append("\n");
                            displayText.append("Active Status: ").append(premMember.activeStatus()).append("\n");
                            displayText.append("Personal Trainer: ").append(premMember.getPersonalTrainer()).append("\n");
                            displayText.append("Premium Charge: ").append(premMember.getPremiumCharge()).append("\n");
                            displayText.append("Paid Amount: ").append(premMember.getPaidAmount()).append("\n");
                            displayText.append("Full Payment: ").append(premMember.isFullPayment()).append("\n");
                            displayText.append("Remaining Amount: ").append(premMember.getPremiumCharge() - premMember.getPaidAmount()).append("\n");
                            displayText.append("Attendance: ").append(premMember.getAttendance()).append("\n");
                            displayText.append("Loyalty Points: ").append(premMember.getLoyaltyPoints()).append("\n");
                            if (premMember.isFullPayment()) {
                                displayText.append("Discount Amount: ").append(premMember.getDiscountAmount()).append("\n");
                            }
                            displayText.append("--------------------------------\n");
                        }
                    }
                    if (!hasPremiumMembers) {
                        displayText.append("No premium members found.\n");
                    }

                    area.setText(displayText.toString());
                }
            });

        clear=new JButton("Clear");
        clear.setBounds(970,650,180,25);
        clear.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // Clear all text fields
                    idTxt.setText("");
                    nameTxt.setText("");
                    emailTxt.setText("");
                    locationTxt.setText("");
                    discountAmountTxt.setText("");
                    trainersNameTxt.setText("");
                    referralSourceTxt.setText("");
                    phoneTxt.setText("");
                    membershipStartDateTxt.setText("");
                    paidAmountTxt.setText("");
                    removalReasonTxt.setText("");
                    regularPlanPriceTxt.setText("5000");
                    premiumPlanPriceTxt.setText("8000");

                    // Reset radio buttons and checkboxes
                    ButtonGroup genderGroup = new ButtonGroup();
                    genderGroup.add(maleRadio);
                    genderGroup.add(femaleRadio);
                    genderGroup.clearSelection();

                    online.setSelected(false);
                    cash.setSelected(false);

                    // Reset date boxes to first values
                    dateBox.setSelectedIndex(0);
                    monthBox.setSelectedIndex(0);
                    yearBox.setSelectedIndex(0);
                    membershipDate.setSelectedIndex(0);
                    membershipMonth.setSelectedIndex(0);
                    membershipYear.setSelectedIndex(0);
                    planBox.setSelectedIndex(0);

                    // Clear the text area
                    area.setText("");

                    JOptionPane.showMessageDialog(frame, "All fields have been cleared.", "Clear Complete", JOptionPane.INFORMATION_MESSAGE);
                }
            });

        saveToFile=new JButton("Save to file");
        saveToFile.setBounds(970,690,180,25);
        saveToFile.addActionListener(new ActionListener() {
                public void actionPerformed(ActionEvent e) {
                    try {
                        // Check if there is at least one member
                        if (member.isEmpty()) {
                            JOptionPane.showMessageDialog(frame, "No members to save!", "Warning", JOptionPane.WARNING_MESSAGE);
                            return;
                        }
                        // Create a file writer
                        FileWriter fileWriter = new FileWriter("MemberDetails.txt");
                        PrintWriter printWriter = new PrintWriter(fileWriter);

                        // Write header
                        printWriter.printf("%-5s %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10s %-15s %-10s %-15s %-15s %-15s\n",
                            "ID", "Name", "Location", "Phone", "Email", "Membership Start Date", "Plan",
                            "Price", "Attendance", "Loyalty Points", "Active Status", "Full Payment",
                            "Discount Amount", "Net Amount Paid");

                        // Write member details
                        for (GymMember members : member) {
                            if (members instanceof RegularMember) {
                                RegularMember regularMember = (RegularMember) members;
                                printWriter.printf("%-5d %-15s %-15s %-15s %-25s %-20s %-10s %-10.2f %-10d %-15.2f %-10b %-15s %-15s %-15s\n",
                                    regularMember.getId(), regularMember.getName(), regularMember.getLocation(),
                                    regularMember.getPhone(), regularMember.getEmail(), regularMember.getMembershipStartDate(),
                                    regularMember.getPlan(), regularMember.getPrice(), regularMember.getAttendance(),
                                    regularMember.getLoyaltyPoints(), regularMember.activeStatus(), "-", "-", "-");
                            } else if (members instanceof PremiumMember) {
                                PremiumMember premiumMember = (PremiumMember) members;
                                printWriter.printf("%-5d %-15s %-15s %-15s %-25s %-20s %-10s %-10s %-10d %-15.2f %-10b %-15b %-15.2f %-15.2f\n",
                                    premiumMember.getId(), premiumMember.getName(), premiumMember.getLocation(),
                                    premiumMember.getPhone(), premiumMember.getEmail(), premiumMember.getMembershipStartDate(),
                                    "Premium", "50000.0", premiumMember.getAttendance(),
                                    premiumMember.getLoyaltyPoints(), premiumMember.activeStatus(),
                                    premiumMember.isFullPayment(), premiumMember.getDiscountAmount(), premiumMember.getPaidAmount());
                            }
                        }

                        // Close writers
                        printWriter.close();
                        fileWriter.close();

                        // Show success message
                        JOptionPane.showMessageDialog(frame, "Member details saved to file successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(frame, "Error saving to file: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });

        //adding text area
        area=new JTextArea("This is a text area");
        area.setBounds(20,350,1130,270);
        
        

        // JCheckBox
        online=new JCheckBox("Online payment");
        online.setBounds(400,310,140,20);

        cash=new JCheckBox("Cash payment");
        cash.setBounds(540,310,140,20);

        //adding the components
        
        frame.add(id);
        frame.add(name);
        frame.add(email);
        frame.add(location);
        frame.add(plan);
        frame.add(discountAmount);
        frame.add(trainersName);
        frame.add(referralSource);
        frame.add(phone);
        frame.add(membershipStartDate);
        frame.add(paidAmount);
        frame.add(removalReason);
        frame.add(regularPlanPrice);
        frame.add(premiumPlanPrice);

        frame.add(idTxt);
        frame.add(nameTxt);
        frame.add(emailTxt);
        frame.add(locationTxt);
        frame.add(discountAmountTxt);
        frame.add(trainersNameTxt);
        frame.add(referralSourceTxt);
        frame.add(phoneTxt);
        frame.add(paidAmountTxt);
        frame.add(removalReasonTxt);
        frame.add(regularPlanPriceTxt);
        frame.add(premiumPlanPriceTxt);

        frame.add(gender);
        frame.add(maleRadio);
        frame.add(femaleRadio);

        frame.add(DOB);
        frame.add(dateBox);
        frame.add(monthBox);
        frame.add(yearBox);

        frame.add(addRegularMember);
        frame.add(addPremiumMember);
        frame.add(activateMembership);
        frame.add(deactivateMembership);
        frame.add(markAttendance);
        frame.add(upgradePlan);
        frame.add(calculateDiscount);
        frame.add(revertRegularMember);
        frame.add(revertPremiumMember);
        frame.add(readFromFile);
        frame.add(payDueAmount);
        frame.add(display);
        frame.add(clear);
        frame.add(saveToFile);
        frame.add(area);
        frame.add(online);

        frame.add(cash);

        frame.add(membershipYear);
        frame.add(membershipMonth);
        frame.add(membershipDate);
        frame.add(planBox);

        frame.setVisible(true);
    }
    // main method
    public static void main(String[] args){
        GymGUI gym=new GymGUI();

    }

}