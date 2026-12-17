import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        double percentage = sc.nextDouble();
        int backlogs = sc.nextInt();
        int graduationYear = sc.nextInt();
        int skillCount = sc.nextInt();
        String[] skills = new String[skillCount];
        for (int i = 0; i < skills.length; i++) {
            skills[i] = sc.next();
        }

        Candidate candidate = new Candidate(name, percentage, backlogs, graduationYear, skills);
        String[] requiredSkills = {
                "JAVA",
                "SQL"
        };
        Job job = new Job("Infosys", "Java Developer", 65.0, 0, 2026, requiredSkills);

        System.out.println("===========================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("===========================");
        System.err.println();

        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + job.getCompany());
        System.out.println("Role: " + job.getRole());
        System.out.println();
        EligibilityChecker checker = new EligibilityChecker();
        boolean eligible = checker.evaluate(candidate, job);

        System.out.println("Final Result : " + (eligible ? "ELIGIBLE" : "NOT ELIGIBLE"));
        System.out.println("===========================");

        sc.close();

    }
}
