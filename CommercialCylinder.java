public class CommercialCylinder extends LPGCylinder {

    
    private String businessLicense;
    private int quantity;


    public CommercialCylinder(String bookingId, String cylinderId, String cylinderType,
                               double basePrice, double weight, String bookingMonth,
                               String businessLicense, int quantity) {
        super(bookingId, cylinderId, cylinderType, basePrice, weight, bookingMonth);
        setBusinessLicense(businessLicense);
        setQuantity(quantity);
    }
    
    public String getBusinessLicense() {
        return businessLicense;
    }

    public int getQuantity() {
        return quantity;
    }

    
    public void setBusinessLicense(String businessLicense) {
        if (businessLicense == null || businessLicense.trim().isEmpty()) {
            System.out.println("Business license cannot be empty");
        }
        this.businessLicense = businessLicense.trim();
    }


    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be at least 1. You entered: " + quantity);
        }
        this.quantity = quantity;
    }


    public double getDiscountRate() {
        if (quantity >= 10) {
            return 5.0;
        } else if (quantity >= 5) {
            return 3.0;
        } else {
            return 0.0;
        }
    }

    public double calculateFinalPrice() {
        double total = getBasePrice() * quantity;
        double discount = total * (getDiscountRate() / 100);
        return total - discount;
    }


    public void display() {
        System.out.println("  COMMERCIAL CYLINDER BOOKING");
        System.out.println("  Booking ID        : " + getBookingId());
        System.out.println("  Cylinder ID       : " + getCylinderId());
        System.out.println("  Cylinder Type     : " + getCylinderType());
        System.out.println("  Booking Month     : " + getBookingMonth());
        System.out.println("  Weight kg         : " + getWeight());
        System.out.println("  Base Price NPR    : " + getBasePrice());
        System.out.println("  Business License  : " + businessLicense);
        System.out.println("  Quantity          : " + quantity);
        System.out.println("  Discount Rate     : " + getDiscountRate() + "%");
        System.out.println("  Final Price NPR   : " + calculateFinalPrice());
    }
}