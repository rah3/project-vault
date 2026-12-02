import java.util.*;
import java.util.Map.*;
import java.util.function.Function;

public class RiskEngine {
    private List<RecallNotice> allRecalls;
    private Map<String, List<RecallNotice>> byProvince;

    public List<RecallNotice> loopEngine(List<RecallNotice> recalls) {
        Function<String, List<RecallNotice>> emptyRecallList = k -> new ArrayList<>();

        for (RecallNotice r : recalls) {
            String provinceUpper = r.getProvince().toUpperCase();
            List<RecallNotice> recallsByProvince = byProvince.computeIfAbsent(provinceUpper, emptyRecallList);

            recallsByProvince.add(r);
        }

        return recalls;
    }

    public RiskEngine(List<RecallNotice> recalls) {
        this.allRecalls = recalls;
        this.byProvince = new HashMap<String, List<RecallNotice>>();
    }

    // Getters
    public List<RecallNotice> getRecalls() {
        return allRecalls;
    }

    public Map<String, List<RecallNotice>> getMapByProvince() {
        return byProvince;
    }

    // Utilty methods
    public List<RecallNotice> getTopRisksByProvince(String province, int limit) {
        String provinceUpper = province.toUpperCase();
        List<RecallNotice> emptyRecallList = Collections.emptyList();

        List<RecallNotice> list = byProvince.getOrDefault(provinceUpper, emptyRecallList);
        PriorityQueue<RecallNotice> maxRecallNotices = new PriorityQueue<>(list);

        List<RecallNotice> top = new ArrayList<>();
        boolean hasMoreRecalls = !maxRecallNotices.isEmpty();
        boolean isBelowLimit = top.size() < limit;
        boolean shouldAddAnotherRecall = hasMoreRecalls && isBelowLimit;

        while (shouldAddAnotherRecall) {
            RecallNotice topKRecalls = maxRecallNotices.poll();
            top.add(topKRecalls);
        }

        return top;
    }

    public void printMathSummary() {
        Map<String, Integer> counts = new HashMap<>();
        double sumWeights = 0;

        for (RecallNotice r : allRecalls) {
            String category = r.getCategory();
            int currentCategoryCount = counts.getOrDefault(category, 0);
            int categoryCount = currentCategoryCount + 1;

            counts.put(category, categoryCount);
            sumWeights += r.getRiskWeight();
        }

        int recallCount = allRecalls.size();
        double meanRisk = sumWeights / recallCount;
        double variance = 0;

        for (RecallNotice r : allRecalls) {
            int riskWeight = r.getRiskWeight();
            variance += Math.pow(riskWeight - meanRisk, 2);
        }
        double standardDeviation = Math.sqrt(variance / recallCount);

        String riskSummaryFormat = "\n--- CFIA Statistical Risk Summary (N = %d) ---\n";
        System.out.printf(riskSummaryFormat, recallCount);

        String meanScoreFormat = "Mean Severity Score: %.2f / 3.00 | Standard Deviation: %.2f\n";
        System.out.printf(meanScoreFormat, meanRisk, standardDeviation);

        String categoryDistributionHeadFormat = "Category Distribution:";
        System.out.println(categoryDistributionHeadFormat);

        Set<Entry<String, Integer>> categoryCountsSet = counts.entrySet();
        for (Map.Entry<String, Integer> entry : categoryCountsSet) {
            Integer entryValue = entry.getValue();
            String entryKey = entry.getKey();
            double percentage = entryValue * 100.0;
            double categoryPercentage = percentage / recallCount;
            String categoryDistributionFormat = "- %-25s : %4d (%.1f%%)%n";
            System.out.printf(categoryDistributionFormat, entryKey, entryValue, categoryPercentage);
        }
    }
}