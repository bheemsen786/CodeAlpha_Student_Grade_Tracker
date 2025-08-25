
import java.util.*;


class Student {
    private String name;
    private int rollNo;
    private ArrayList<Integer> marks;

    // Constructor
    public Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = new ArrayList<>();
    }

    public void addMark(int mark) {
        marks.add(mark);
    }

    public int getTotal() {
        int total = 0;
        for (int m : marks) total += m;
        return total;
    }

    public double getAverage() {
        return marks.size() > 0 ? (double) getTotal() / marks.size() : 0;
    }

    public int getHighest() {
        int max = Integer.MIN_VALUE;
        for (int m : marks) if (m > max) max = m;
        return max;
    }

    public int getLowest() {
        int min = Integer.MAX_VALUE;
        for (int m : marks) if (m < min) min = m;
        return min;
    }

    public void displayReport() {
        System.out.println("------------------------------------------------");
        System.out.println("Roll No: " + rollNo + " | Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Total: " + getTotal());
        System.out.println("Average: " + getAverage());
        System.out.println("Highest: " + getHighest());
        System.out.println("Lowest: " + getLowest());
    }
}