package com.cars.decision;

import com.cars.model.Algorithm;
import com.cars.model.ProblemModel;

public class ReasonGenerator {

    public String generateReason(Algorithm algo, ProblemModel model) {

        if (model.getAllConstraints().isEmpty()) {
        return "No constraints detected. Recommendation is based on general problem type.";
        }

        StringBuilder reason = new StringBuilder();

        Long n = model.getConstraint("N");
        Long v = model.getConstraint("V");
        Long e = model.getConstraint("E");

        reason.append("=== Complexity Analysis ===\n");

        // ARRAY CASE
        if (n != null) {

            reason.append("\nInput Size:\n");
            reason.append("N = ").append(n).append("\n");

            long nSquared = n * n;
            long nLogN = (long) (n * (Math.log(n) / Math.log(2)));

            reason.append("\nFeasibility Check:\n");
            reason.append("------------------\n");

            reason.append("O(N^2) -> ").append(formatNumber(nSquared))
                  .append(" operations (Too slow)\n");

            reason.append("O(N log N) -> ").append(formatNumber(nLogN))
                  .append(" operations (Acceptable)\n");
        }

        // GRAPH CASE
        if (v != null && e != null) {

            reason.append("\nGraph Constraints:\n");
            reason.append("V = ").append(v).append(", E = ").append(e).append("\n");

            long ve = v * e;
            long eLogV = (long) (e * (Math.log(v) / Math.log(2)));

            reason.append("\nFeasibility Check:\n");
            reason.append("------------------\n");

            reason.append("O(VE) -> ").append(formatNumber(ve))
                  .append(" operations (Too slow)\n");

            reason.append("O(E log V) -> ").append(formatNumber(eLogV))
                  .append(" operations (Acceptable)\n");
        }

        reason.append("\nFinal Recommendation:\n");
        reason.append("---------------------\n");
        reason.append("Algorithm: ").append(algo.getName()).append("\n");
        reason.append("Time Complexity: ").append(algo.getTimeComplexity()).append("\n");

        return reason.toString();
    }

    private String formatNumber(long num) {
        if (num >= 1_000_000_000) {
            return String.format("%.1f x 10^9", num / 1e9);
        } else if (num >= 1_000_000) {
            return String.format("%.1f x 10^6", num / 1e6);
        } else if (num >= 1_000) {
            return String.format("%.1f x 10^3", num / 1e3);
        } else {
            return String.valueOf(num);
        }
    }
}