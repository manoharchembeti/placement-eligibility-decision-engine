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
        int jobCount = sc.nextInt();
        Job[] jobs = new Job[jobCount];

        Candidate candidate = new Candidate(name, percentage, backlogs, graduationYear, skills);

        for (int i = 0; i < jobCount; i++) {
            String company = sc.next();
            String role = sc.next();
            double minimumPercentage = sc.nextDouble();
            int maximumBacklogs = sc.nextInt();
            int requiredGraduationYear = sc.nextInt();
            int requiredskillCount = sc.nextInt();
            String[] requiredSkills = new String[requiredskillCount];
            for (int j = 0; j < requiredskillCount; j++) {
                requiredSkills[j] = sc.next();
            }
            jobs[i] = new Job(company, role, minimumPercentage, maximumBacklogs, requiredGraduationYear,
                    requiredSkills);

        }
        System.out.println("AVAILABLE JOBS");
        for (int i = 0; i < jobCount; i++) {
            System.out.println(i + 1 + ". " + jobs[i].getCompany() + " - " + jobs[i].getRole());
        }
        System.out.println();

        Job selectedJob = jobs[sc.nextInt() - 1];

        System.out.println("Candidate: " + candidate.getName());
        System.out.println("Company: " + selectedJob.getCompany());
        System.out.println("Role: " + selectedJob.getRole());
        System.out.println();
        EligibilityChecker checker = new EligibilityChecker();
        boolean eligible = checker.evaluate(candidate, selectedJob);

        System.out.println("Final Result : " + (eligible ? "ELIGIBLE" : "NOT ELIGIBLE"));
        System.out.println("===========================");

        sc.close();

    }
}
