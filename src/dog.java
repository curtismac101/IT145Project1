public class dog extends pet{
    // tracks dogs assigned space number
    private int dogSpaceNumber;
    // tracks dogs weight
    private int dogWeight;
    // tracks if dog is to be groomed.
    private boolean grooming;


    public dog(int dogSpaceNumber) {
        super();
        this.dogSpaceNumber = dogSpaceNumber;
        dogSpaceNumber = 0;
    }
    //returns space number assigned to dog
    public int getDogSpaceNumber() {
        return dogSpaceNumber;
    }
    // assigns space number to dog
    public void setDogSpaceNumber(int dogSpaceNumber) {
        this.dogSpaceNumber = dogSpaceNumber;
    }
    //returns dogs weight
    public int getDogWeight() {
        return dogWeight;
    }
    //sets weight for dog
    public void setDogWeight(int dogWeight) {
        this.dogWeight = dogWeight;
    }
    // returns grooming True or False. depending on if dog is to be groomed.
    public boolean isGrooming() {
        return grooming;
    }
    // sets grooming true or false
    public void setGrooming(boolean grooming) {
        this.grooming = grooming;
    }
}
