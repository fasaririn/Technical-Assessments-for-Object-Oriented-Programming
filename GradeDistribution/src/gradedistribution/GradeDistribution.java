package gradedistribution;
public class GradeDistribution {
    private int aCount, bCount, cCount, dCount, fCount;

    // Constructor
    public GradeDistribution(int a, int b, int c, int d, int f) {
        setGrades(a, b, c, d, f);
    }

    // setting grades
    public void setGrades(int a, int b, int c, int d, int f) {
        this.aCount = a;
        this.bCount = b;
        this.cCount = c;
        this.dCount = d;
        this.fCount = f;
    }
    // Total grades
    public int getTotal() {
    int total = aCount + bCount + cCount + dCount + fCount;
    return total;
}
    // getting percent
    private int getPercent(int count) {
    int total = getTotal();

    if (total == 0) {
        return 0; 
    }
    int percent = (count * 100) / total; 
    return percent;
}


    // Print graph
    public void drawGraph() {
        System.out.println("10 20 30 40 50 60 70 80 90 100");
        System.out.println("***************************************************");

        printRow("A", getPercent(aCount));
        printRow("B", getPercent(bCount));
        printRow("C", getPercent(cCount));
        printRow("D", getPercent(dCount));
        printRow("F", getPercent(fCount));
    }

    //printing the rows
    private void printRow(String grade, int percent) {
    int stars = Math.round(percent / 2.0f); // each * = 2%
    // printing stars
    for (int i = 0; i < stars; i++) {
        System.out.print("*");
    }
    // print grade 
    System.out.println(" " + grade);
}

    public static void main(String[] args) {
        GradeDistribution grades = new GradeDistribution(1, 4, 6, 2, 1);
        // the values used are given in the problem 
        grades.drawGraph();
    }
}
