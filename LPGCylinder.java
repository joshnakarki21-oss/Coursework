public abstract class LPGCylinder {


    private String bookingId;
    private String cylinderId;
    private String cylinderType;
    private double basePrice;
    private double weight;
    private String bookingMonth;

    
    public LPGCylinder(String bookingId, String cylinderId, String cylinderType,
                       double basePrice, double weight, String bookingMonth) {
        setBookingId(bookingId);
        setCylinderId(cylinderId);
        setCylinderType(cylinderType);
        setBasePrice(basePrice);
        setWeight(weight);
        setBookingMonth(bookingMonth);
    }

    
    public abstract double calculateFinalPrice();
    public abstract void display();


    public String getBookingId() {
        return bookingId;
    }


    public String getCylinderId() {
        return cylinderId;
    }


    public String getCylinderType() {
        return cylinderType;
    }

    
    public double getBasePrice() {
        return basePrice;
    }


    public double getWeight() {
        return weight;
    }

    public String getBookingMonth() {
        return bookingMonth;
    }

    
    public void setBookingId(String bookingId) {
        if (bookingId == null || bookingId.trim().isEmpty()) {
            System.out.println("Booking ID cannot be empty");
        }
        this.bookingId = bookingId.trim();
    }

    
    public void setCylinderId(String cylinderId) {
        if (cylinderId == null || !cylinderId.matches("NOC-\\d+")) {
            System.out.println("Cylinder ID must be like NOC-001. You entered: " + cylinderId);
        }
        this.cylinderId = cylinderId;
    }

    
    public void setCylinderType(String cylinderType) {
        if (cylinderType == null || cylinderType.trim().isEmpty()) {
            System.out.println("Cylinder type cannot be empty");
        }
        this.cylinderType = cylinderType.trim();
    }

    
    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) {
            System.out.println("Price must be more than zero. You entered: " + basePrice);
        }
        this.basePrice = basePrice;
    }

    
    public void setWeight(double weight) {
        if (weight <= 0) {
            System.out.println("Weight must be more than zero. You entered: " + weight);
        }
        this.weight = weight;
    }


    public void setBookingMonth(String bookingMonth) {
        if (bookingMonth == null || bookingMonth.trim().isEmpty()) {
            System.out.println("Booking month cannot be empty");
        }
        this.bookingMonth = bookingMonth.trim();
    }
}