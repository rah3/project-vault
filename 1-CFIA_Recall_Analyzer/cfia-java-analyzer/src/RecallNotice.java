public class RecallNotice implements Comparable<RecallNotice> {
    private String date;
    private String title;
    private String category;
    private String hazard;
    private String province;
    private int riskWeight;

    private int parseRiskWeight(String recallClass) {
        boolean isClassOne = recallClass.contains("1") || recallClass.contains("I");

        if (isClassOne) {
            riskWeight = 3;
            return riskWeight;
        }

        boolean isClassTwo = recallClass.contains("2") || recallClass.contains("II");

        if (isClassTwo) {
            riskWeight = 2;
            return riskWeight;
        }

        riskWeight = 1;
        return riskWeight;
    }

    public RecallNotice(String date, String title, String category, String hazard, String province,
            String recallClass) {
        this.date = date;
        this.title = title;
        this.category = category;
        this.hazard = hazard;
        this.province = province;
        this.riskWeight = parseRiskWeight(recallClass);
    }

    // Getters
    public String getDate() {
        return date;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public String getHazard() {
        return hazard;
    }

    public String getProvince() {
        return province;
    }

    public int getRiskWeight() {
        return riskWeight;
    }

    @Override
    public int compareTo(RecallNotice other) {
        int riskComparison = Integer.compare(other.riskWeight, this.riskWeight);
        return riskComparison;
    }
}