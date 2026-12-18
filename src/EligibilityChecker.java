public class EligibilityChecker {
    EligibilityRule[] rules;

    public EligibilityChecker() {
        rules = new EligibilityRule[] {
                new PercentageRule(),
                new BacklogRule(),
                new GraduationYearRule(),
                new SkillsRule()
        };
    }

    public boolean evaluate(Candidate candidate, Job job) {
        boolean eligible = true;
        for (int i = 0; i < rules.length; i++) {
            boolean isPass = rules[i].check(candidate, job);
            System.out.println(rules[i].getRuleName() + " : " + (isPass ? "PASS" : "Fail"));
            if (!isPass) {
                eligible = false;

            }

        }
        return eligible;
    }

}
