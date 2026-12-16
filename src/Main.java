import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        double percentage = sc.nextDouble();
        int backlogs = sc.nextInt();
        int graduationYear = sc.nextInt();

        Candidate candidate = new Candidate(name, percentage, backlogs, graduationYear);
        Job job = new Job("Infosys", "Java Developer", 65.0, 0, 2026);
        boolean percentagePass = candidate.getPercentage() >= job.getMinimumPercentage();
        boolean backlogPass = candidate.getBacklogs() <= job.getMaximumBacklogs();
        boolean yearPass = candidate.getGraduationYear() == job.getRequiredGraduationYear();
        boolean eligible = percentagePass && backlogPass && yearPass;

        System.out.println("===========================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("===========================");
        System.err.println();

        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + job.getCompany());
        System.out.println("Role: " + job.getRole());
        System.out.println();
        String res = "";
        res = percentagePass ? "PASS" : "FAIL";
        System.out.println("percentage : " + res);
        res = backlogPass ? "PASS" : "FAIL";
        System.out.println("Backlogs : " + res);
        res = yearPass ? "PASS" : "FAIL";
        System.out.println("graduation Year : " + res);
        System.out.println();

        System.out.println("Final Result : " + (eligible ? "ELIGIBLE" : "NOT ELIGIBLE"));
        System.out.println("===========================");

        sc.close();

    }
}
