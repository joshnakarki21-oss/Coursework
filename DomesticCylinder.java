public class DomesticCylinder extends LPGCylinder {

    
    private double subsidyAmount;
    private String citizenshipNumber;

    
    public DomesticCylinder(String bookingId, String cylinderId, String cylinderType,
                             double basePrice, double weight, String bookingMonth,
                             double subsidyAmount, String citizenshipNumber) {
        super(bookingId, cylinderId, cylinderType, basePrice, weight, bookingMonth);
        setCitizenshipNumber(citizenshipNumber);
        setSubsidyAmount(subsidyAmount);
    }

    public double getSubsidyAmount() {
        return subsidyAmount;
    }

    public String getCitizenshipNumber() {
        return citizenshipNumber;
    }

    
    public void setCitizenshipNumber(String citizenshipNumber) {
        if (citizenshipNumber == null || !citizenshipNumber.matches("\\d{12}")) {
            System.out.println("Citizenship number must be 12 digits only. You entered: " + citizenshipNumber);
        }
        this.citizenshipNumber = citizenshipNumber;
    }

    public void setSubsidyAmount(double subsidyAmount) {
        if (subsidyAmount < 0) {
            System.out.println("Subsidy cannot be negative. You entered: " + subsidyAmount);
        }
        if (subsidyAmount > getBasePrice()) {
            System.out.println("Subsidy cannot be more than base price. Subsidy: " + subsidyAmount + " Base price: " + getBasePrice());
        }
        this.subsidyAmount = subsidyAmount;
    }

    
    public double calculateFinalPrice() {
        double result = getBasePrice() - subsidyAmount;
        if (result < 0) {
            return 0;
        }
        return result;
    }

    
    
    public void display() {
        System.out.println("  DOMESTIC CYLINDER BOOKING");
        System.out.println("  Booking ID        : " + getBookingId());
        System.out.println("  Cylinder ID       : " + getCylinderId());
        System.out.println("  Cylinder Type     : " + getCylinderType());
        System.out.println("  Booking Month     : " + getBookingMonth());
        System.out.println("  Weight kg         : " + getWeight());
        System.out.println("  Base Price NPR    : " + getBasePrice());
        System.out.println("  Subsidy NPR       : " + subsidyAmount);
        System.out.println("  Citizenship No    : " + citizenshipNumber);
        System.out.println("  Final Price NPR   : " + calculateFinalPrice());
    }
}