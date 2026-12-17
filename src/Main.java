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
        EligibilityRule[] rules = { new PercentageRule(), new BacklogRule(), new GraduationYearRule() };

        System.out.println("===========================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("===========================");
        System.err.println();

        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + job.getCompany());
        System.out.println("Role: " + job.getRole());
        System.out.println();
        boolean eligible = true;
        for (int i = 0; i < rules.length; i++) {
            boolean isPass = rules[i].check(candidate, job);
            System.out.println(rules[i].getRuleName() + " : " + (isPass ? "PASS" : "Fail"));
            if (!isPass) {
                eligible = false;

            }

        }

        System.out.println("Final Result : " + (eligible ? "ELIGIBLE" : "NOT ELIGIBLE"));
        System.out.println("===========================");

        sc.close();

    }
}
