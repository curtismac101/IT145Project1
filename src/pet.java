public class pet {
    private String petType;  //tracks pet type. cat or dog
    private String petName; // tracks pet name
    private int petAge; // tracks pet age
    private int dogSpaces; // tracks spaces for dogs
    private int catSpaces; // tracks spaces for cats
    private int daysStay; // tracks days pet is staying
    private double amountDue; // tracks amount due for services
        // construcor to with all perameters
    public pet(String petType, String petName, int petAge, int dogSpaces, int catSpaces, int daysStay, double amountDue) {
        this.petType = petType;
        this.petName = petName;
        this.petAge = petAge;
        this.dogSpaces = dogSpaces;
        this.catSpaces = catSpaces;
        this.daysStay = daysStay;
        this.amountDue = amountDue;

    }

    public pet() {

    }

    // returns type of pet
    public String getPetType() {
        return petType;
    }
    // sets pet type
    public void setPetType(String petType) {
        this.petType = petType;
    }
    // returns pet name
    public String getPetName() {
        return petName;
    }
    // sets pet name
    public void setPetName(String petName) {
        this.petName = petName;
    }
    // returns pet age
    public int getPetAge() {
        return petAge;
    }
    // sets pet age
    public void setPetAge(int petAge) {
        this.petAge = petAge;
    }
    // returns number of dog spaces
    public int getDogSpaces() {
        return dogSpaces;
    }
    // sets number of dog spaces.
    public void setDogSpaces(int dogSpaces) {
        this.dogSpaces = dogSpaces;
    }
    // returns number of cat spaces
    public int getCatSpaces() {
        return catSpaces;
    }
    // sets number of cat spaces
    public void setCatSpaces(int catSpaces) {
        this.catSpaces = catSpaces;
    }
    // returns the length of pet stay in days
    public int getDaysStay() {
        return daysStay;
    }
    // sets length of stay in days
    public void setDaysStay(int daysStay) {
        this.daysStay = daysStay;
    }
    // returns the amount due for pet stay and/or grooming
    public double getAmountDue() {
        return amountDue;
    }
    // sets the amount due for pet stay and/or grooming
    public void setAmountDue(double amountDue) {
        this.amountDue = amountDue;
    }
}
