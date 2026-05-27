//abstract class representing gym member with basic attributes
public abstract class GymMember{
    //creating attributes
    protected int id;
    protected String name;
    protected String location;
    protected String phone;
    protected String email;
    protected String gender;
    protected String DOB;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activeStatus;
    
    //creating constructor
    public GymMember(int id,String name,String location,String phone,String email,
    String gender,String DOB,String membershipStartDate){
        this.id=id;
        this.name=name;
        this.location=location;
        this.phone=phone;
        this.email=email;
        this.gender=gender;
        this.DOB=DOB;
        this.membershipStartDate=membershipStartDate;
        this.attendance=0;//initializing with default value  as 0
        this.loyaltyPoints=0.0;//initializing with default value  as 0.0
        this.activeStatus=false;//initializing with default value as false
    }  
    
        //making accessor method
        public int getId(){
        return id;
    }
    public String getName(){ 
        return name; 
        }
    public String getLocation(){
        return location;
    }
    public String getPhone(){ 
        return phone;
    }
    public String getEmail(){ 
        return email;
    }
    public String getGender(){
        return gender;
    }
    public String getDOB(){
        return DOB;
    }
    public String getMembershipStartDate(){
        return membershipStartDate;
    }
    public int getAttendance(){
        return attendance;
    }
    public double getLoyaltyPoints(){
        return loyaltyPoints;
    }
    public boolean activeStatus(){
        return activeStatus;
    }
    
    //creating abstract method to track attendance of the member
    public abstract void markAttendance();
    
    
    //activates the membership status
    public void activeMembership(){
        activeStatus=true;
    }
    
    //deactivates the membership status
    public void deactivateMembership(){
        if(this.activeStatus){
        this.activeStatus=false;}
        else{
            System.out.println("Membership is already inactive.");
        }
    }
    
    //creating method resetMember which resets member data
    public void resetMember(){
        activeStatus=false;
        attendance=0;
        loyaltyPoints=0.0;
    }
    //creating display method to display member details
    public void display(){
        System.out.println("Member ID: " + id);
        System.out.println("Member Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Phone number: " + phone);
        System.out.println("Email: " + email);
        System.out.println("Gender: " + gender);
        System.out.println("Date of birth: " + DOB);
        System.out.println("Membership Start Date: " + membershipStartDate);
        System.out.println("Attendance: " + attendance);
        System.out.println("Loyalty Points: " + loyaltyPoints);
        System.out.println("Active Status: " + activeStatus);  
    }
    
   
    


}