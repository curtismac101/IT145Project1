public class cat {
    // tracks space number assigned to cat
    private int catSpaceNumber;
    // constructor to initialize cat
    public cat(int catSpaceNumber) {
        this.catSpaceNumber = catSpaceNumber;
        catSpaceNumber = 0;

    }
    // returns space number that got assigned to cat
    public int getCatSpaceNumber() {
        return catSpaceNumber;
    }
    //sets space number assigned to cat
    public void setCatSpaceNumber(int catSpaceNumber) {
        this.catSpaceNumber = catSpaceNumber;
    }
}
