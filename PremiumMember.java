//creating class PremiumMember that extends GymMember
public class PremiumMember extends GymMember{
    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;
    
    //making constructor
    public PremiumMember(int id,String name,String location,String phone,String email,String gender,String DOB,String membershipStartDate,String personalTrainer){
        super(id,name,location,phone,email,gender,DOB,membershipStartDate);
        
        this.premiumCharge=50000;//intializing the premiumCharge to 50000
        this.paidAmount=0;
        this.isFullPayment=false;
        this.discountAmount=0;//initializing the discountAmount to 0
        this.personalTrainer=personalTrainer;
    }
    
    //accessor methods
     public double getPremiumCharge() {
        return premiumCharge;
    }
    public String getPersonalTrainer() {
        return personalTrainer;
    }
    public boolean isFullPayment() {
        return isFullPayment;
    }
    public double getPaidAmount() {
        return paidAmount;
    }
    public double getDiscountAmount() {
        return discountAmount;
    }
    
    //implementing the abstract method markAttendance
    @Override
    public void markAttendance(){
        this.attendance +=1;
        this.loyaltyPoints +=10;
    }
    
    //creating method for due amount payment
    public String payDueAmount(double paidAmount){
        if(this.isFullPayment){
            return"Payment is already done.";
        }
        else if(this.paidAmount+paidAmount>premiumCharge){
            return"Payment exceeds the premium charge.";
        }
        this.paidAmount+=paidAmount;
        if(this.paidAmount==premiumCharge){
            this.isFullPayment=true;
            return"Full payment is successful.";
        }
        else{
            this.isFullPayment=false;
            return"Payment is not completed and your remaining amount to be paid will be: "+(premiumCharge-this.paidAmount);
        }
    }
    
    //creating method to calculate discount amount
    public String calculateDiscount(){
        if(this.isFullPayment){
            //this calculates 10% discount
            this.discountAmount=premiumCharge*0.1;
            return"The discount amount is: "+discountAmount;
        }
        else{
            return"No discount is available .";
        }
        
    }
    
    //creating method with class superclass resetMember() method which reverts member to default state
    public void revertPremiumMember(){
        super.resetMember();
        this.personalTrainer="";
        this.isFullPayment=false;
        this.paidAmount=0;
        this.discountAmount=0;
    }
    
    //creating method to display details
    @Override
    public void display(){
        super.display();
        System.out.println("Personal Trainer: "+personalTrainer);
        System.out.println("Paid Amount: "+paidAmount);
        System.out.println("Full Payment: "+isFullPayment);
        System.out.println("Remaining Amount: "+(premiumCharge-paidAmount));
        
        //displays disccount amount if payment is completed
        if(isFullPayment){
            System.out.println("Discount Amount: "+discountAmount);
        }
    }
}