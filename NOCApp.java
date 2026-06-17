import java.util.ArrayList;

public class NOCApp {

    private static ArrayList<LPGCylinder> bookingList = new ArrayList<LPGCylinder>();

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("  NEPAL OIL CORPORATION - LPG BOOKING SYSTEM ");
        System.out.println("  Milestone 1 Console Demo                    ");
        System.out.println("==============================================");

        System.out.println("\n>>> Adding domestic bookings");
        addBooking("BK-001", "NOC-001", "Domestic LPG", 1450.00, 14.2, "2026-06", 200.00, "123456789012", "", 0);
        addBooking("BK-002", "NOC-002", "Domestic LPG", 1450.00, 14.2, "2026-06", 150.00, "123456789012", "", 0);

        System.out.println("\n>>> Testing quota - third booking same person same month");
        addBooking("BK-003", "NOC-003", "Domestic LPG", 1450.00, 14.2, "2026-06", 100.00, "123456789012", "", 0);

        System.out.println("\n>>> Adding commercial bookings");
        addBooking("BK-004", "NOC-004", "Commercial LPG", 2000.00, 47.5, "2026-06", 0.0, "", "BIZ-001", 3);
        addBooking("BK-005", "NOC-005", "Commercial LPG", 2000.00, 47.5, "2026-06", 0.0, "", "BIZ-002", 7);
        addBooking("BK-006", "NOC-006", "Commercial LPG", 2000.00, 47.5, "2026-06", 0.0, "", "BIZ-003", 12);

        System.out.println("\n>>> Testing duplicate booking ID");
        addBooking("BK-001", "NOC-007", "Domestic LPG", 1450.00, 14.2, "2026-06", 100.00, "999988887777", "", 0);

        System.out.println("\n>>> Testing duplicate cylinder ID");
        addBooking("BK-099", "NOC-001", "Domestic LPG", 1450.00, 14.2, "2026-06", 100.00, "999988887777", "", 0);

        System.out.println("\n>>> Testing invalid citizenship number");
        addBooking("BK-010", "NOC-010", "Domestic LPG", 1450.00, 14.2, "2026-06", 100.00, "12345ABC", "", 0);

        System.out.println("\n>>> Testing negative base price");
        addBooking("BK-011", "NOC-011", "Domestic LPG", -500.00, 14.2, "2026-06", 0.00, "111122223333", "", 0);

        System.out.println("\n>>> Testing zero weight");
        addBooking("BK-012", "NOC-012", "Commercial LPG", 2000.00, 0.0, "2026-06", 0.0, "", "BIZ-004", 5);

        System.out.println("\n>>> Testing subsidy more than base price");
        addBooking("BK-013", "NOC-013", "Domestic LPG", 1450.00, 14.2, "2026-06", 9999.00, "444455556666", "", 0);

        System.out.println("\n>>> Testing negative quantity");
        addBooking("BK-014", "NOC-014", "Commercial LPG", 2000.00, 47.5, "2026-06", 0.0, "", "BIZ-005", -3);

        System.out.println("\n>>> Testing wrong cylinder ID format");
        addBooking("BK-015", "CYL-999", "Domestic LPG", 1450.00, 14.2, "2026-06", 100.00, "777788889999", "", 0);

        System.out.println("\n==============================================");
        System.out.println("  ALL BOOKINGS VIA PARENT TYPE REFERENCE     ");
        System.out.println("==============================================");
        for (LPGCylinder c : bookingList) {
            c.display();
        }

        System.out.println("\n==============================================");
        System.out.println("  FINAL PRICE SUMMARY                        ");
        System.out.println("==============================================");
        for (LPGCylinder c : bookingList) {
            System.out.printf("  %-8s | %-8s | Final Price NPR %.2f%n",
                c.getBookingId(), c.getCylinderId(), c.calculateFinalPrice());
        }
        System.out.println("  Total bookings: " + bookingList.size());
        System.out.println("==============================================");
    }

    
    private static void addBooking(String bookingId, String cylinderId,
            String cylinderType, double basePrice, double weight,
            String bookingMonth, double subsidyAmount, String citizenshipNumber,
            String businessLicense, int quantity) {
        try {
            if (bookingIdExists(bookingId)) {
                System.out.println("  [REJECTED] Booking ID already exists: " + bookingId);
                return;
            }
            if (cylinderIdExists(cylinderId)) {
                System.out.println("  [REJECTED] Cylinder ID already exists: " + cylinderId);
                return;
            }

    
            if (!citizenshipNumber.isEmpty()) {
                if (quotaFull(citizenshipNumber, bookingMonth)) {
                    System.out.println("  [REJECTED] This person already has 2 bookings in " + bookingMonth);
                    return;
                }
                DomesticCylinder dc = new DomesticCylinder(bookingId, cylinderId,
                    cylinderType, basePrice, weight, bookingMonth, subsidyAmount, citizenshipNumber);
                bookingList.add(dc);
                System.out.println("  [ACCEPTED] Domestic booking saved: " + bookingId + " " + cylinderId);
            } else {
                CommercialCylinder cc = new CommercialCylinder(bookingId, cylinderId,
                    cylinderType, basePrice, weight, bookingMonth, businessLicense, quantity);
                bookingList.add(cc);
                System.out.println("  [ACCEPTED] Commercial booking saved: " + bookingId + " " + cylinderId + " qty " + quantity);
            }

        } catch (IllegalArgumentException e) {
            System.out.println("  [REJECTED] " + e.getMessage());
        }
    }

    private static boolean bookingIdExists(String bookingId) {
        for (LPGCylinder c : bookingList) {
            if (c.getBookingId().equalsIgnoreCase(bookingId)) return true;
        }
        return false;
    }

    private static boolean cylinderIdExists(String cylinderId) {
        for (LPGCylinder c : bookingList) {
            if (c.getCylinderId().equalsIgnoreCase(cylinderId)) return true;
        }
        return false;
    }

    private static boolean quotaFull(String citizenshipNumber, String bookingMonth) {
        int count = 0;
        for (LPGCylinder c : bookingList) {
            if (c instanceof DomesticCylinder) {
                DomesticCylinder dc = (DomesticCylinder) c;
                if (dc.getCitizenshipNumber().equals(citizenshipNumber) &&
                    dc.getBookingMonth().equals(bookingMonth)) {
                    count++;
                }
            }
        }
        return count >= 2;
    }
}