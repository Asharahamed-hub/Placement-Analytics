import java.util.*;
class Main {

    public static void main(String[] args) {

        String[] names = {"Arun", "Priya", "Rahul", "Divya", "Kiran"};
        String[] companies = {"TCS", "Infosys", "TCS", "Wipro", "Not Placed"};
        double[] packages = {4.5, 5.2, 6.8, 4.0, 0.0};

        int placed = 0;
        double totalPackage = 0;
        double highestPackage = 0;
        String topper = "";

        int tcs = 0, infosys = 0, wipro = 0;

        for (int i = 0; i < names.length; i++) {

            if (!companies[i].equals("Not Placed")) {
                placed++;
                totalPackage += packages[i];

                if (packages[i] > highestPackage) {
                    highestPackage = packages[i];
                    topper = names[i];
                }

                if (companies[i].equals("TCS"))
                    tcs++;
                else if (companies[i].equals("Infosys"))
                    infosys++;
                else if (companies[i].equals("Wipro"))
                    wipro++;
            }
        }

        double placementPercentage = (placed * 100.0) / names.length;
        double averagePackage = totalPackage / placed;

        System.out.println("===== College Placement Analytics =====");
        System.out.println("Total Students      : " + names.length);
        System.out.println("Placed Students     : " + placed);
        System.out.println("Placement Percentage: " + placementPercentage + "%");
        System.out.println("Average Package     : " + averagePackage + " LPA");
        System.out.println("Highest Package     : " + highestPackage + " LPA");
        System.out.println("Top Placed Student  : " + topper);

        System.out.println("\nCompany-wise Hiring");
        System.out.println("TCS      : " + tcs);
        System.out.println("Infosys  : " + infosys);
        System.out.println("Wipro    : " + wipro);
    }
}