//creating a class RegularMember which extends GymMember
public class RegularMember extends GymMember{
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;
    
    //making constructor for RegularMember
    public RegularMember(int id,String name,String location,String phone,String email,
    String gender,String DOB,String membershipStartDate,String referralSource){
        super(id,name,location,phone,email,gender,DOB,membershipStartDate);
        this.referralSource=referralSource;
        this.isEligibleForUpgrade=false;
        this.attendanceLimit=30;
        this.plan="basic";// initializing the value
        this.price= 6500;
        this.removalReason="";
    }
    
    //accessor method
    public int getAttendanceLimit(){
        return attendanceLimit;
    }
    public boolean getIsEligibleForUpgrade(){
        return isEligibleForUpgrade;
    }
    public String getRemovalReason(){
        return removalReason;
    } 
     public String getReferralSource(){
        return referralSource;
    } 
    public String getPlan(){
        return plan;
    } 
    public double getPrice(){
        return price;
    } 
    
    //implementing the abstract method markAttendance
    @Override
    public void markAttendance(){
        this.attendance +=1;
        this.loyaltyPoints +=5;
        
        if(this.attendance>=attendanceLimit){
            this.isEligibleForUpgrade=true;
        }
        
    }
    
    //creating method getPlanPrice to get the price for a specified plan
    public double getPlanPrice(String plan){
        switch(plan.toLowerCase()){
            case"basic":return 6500;
            case"standard":return 12500;
            case"deluxe":return 18500;
            default:return -1;
        }
    }
    
    
    
    //creating method to upgrade plan if eligible
    public String upgradePlan(String plan){
        if (this.isEligibleForUpgrade) {
            double newPrice = getPlanPrice(plan);
            if (newPrice == -1) {
                return "Invalid plan has been selected.";
            } else if (plan.equalsIgnoreCase(this.plan)) {
                return "You are already on the " + plan + " plan.";
            } else {
                this.plan = plan;
                this.price = newPrice;
                return "Plan upgraded to " + plan + ". New price: " + newPrice;
            }
        } else {
            return "You are not eligible for the upgrade.";
        }
    }
    
    //creating method to revert to basic plan and record reason for removal
    public void revertRegularMember(String removalReason){
        //calls superclass resetMember
        super.resetMember();
        this.isEligibleForUpgrade=false;
        this.plan="basic";//resets plan to basic
        this.price=6500;// resets price to 6500
        this.removalReason=removalReason;
    }
    
    //method to display details
    @Override
    public void display(){
        super.display();
        System.out.println("Plan: "+plan);
        System.out.println("Price:"+price);
        if(!removalReason.isEmpty()){
            System.out.println("Removal Reason: "+removalReason);
        }
    }
}