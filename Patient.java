660610850 สรัล เเก้วเต็ม
public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height; // in centimeters
    private double weight; // in kilograms
    private String bloodGroup;
    private String phoneNumber;

    // Base constructor (chaining target)
    public Patient(int id, String name, int birthYear, double height, double weight) {
        this(id, name, birthYear, height, weight, "Unknown", "N/A");
    }

    // Full constructor with validation
    public Patient(
            int id,
            String name,
            int birthYear,
            double height,
            double weight,
            String bloodGroup,
            String phoneNumber) {
        if (id <= 0) {
            throw new IllegalArgumentException("Patient ID must be positive.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Patient name cannot be blank.");
        }
        if (birthYear < 1900 || birthYear > java.time.Year.now().getValue()) {
            throw new IllegalArgumentException("Invalid birth year.");
        }
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be greater than 0 cm.");
        }
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be greater than 0 kg.");
        }

        this.id = id;
        this.name = name.trim();
        this.birthYear = birthYear;
        this.height = height;
        this.weight = weight;
        this.bloodGroup = (bloodGroup == null || bloodGroup.isBlank()) ? "Unknown" : bloodGroup.trim();
        this.phoneNumber = (phoneNumber == null || phoneNumber.isBlank()) ? "N/A" : phoneNumber.trim();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = (bloodGroup == null || bloodGroup.isBlank()) ? "Unknown" : bloodGroup.trim();
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = (phoneNumber == null || phoneNumber.isBlank()) ? "N/A" : phoneNumber.trim();
    }

    /**
     * Calculates Body Mass Index (BMI) using:
     * BMI = weight (kg) / (height (m))^2
     */
    public double getBMI() {
        double heightInMeters = height / 100.0;
        return weight / (heightInMeters * heightInMeters);
    }

    @Override
    public String toString() {
        return String.format(
                "Patient{id=%d, name='%s', birthYear=%d, height=%.1f cm, weight=%.1f kg, bloodGroup='%s', phoneNumber='%s', bmi=%.2f}",
                id, name, birthYear, height, weight, bloodGroup, phoneNumber, getBMI());
    }
}
