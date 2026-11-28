import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        // multiplesCount[f] = total number of items whose factor is a multiple of f
        int[] multiplesCount = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            if (freq[f] == 0) continue;
            for (int m = f; m <= n; m += f) {
                multiplesCount[f] += freq[m];
            }
        }

        // Sort items by price ascending to greedily buy the cheapest 2-for-1 bundles
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long remBudget = budget;
        long totalCopies = 0;

        for (int[] item : items) {
            long price = item[1];
            // Only buy 2-item bundles if they are strictly cheaper than buying 2 single cheapest items
            if (price >= 2 * minPrice) {
                break;
            }

            long maxBundles = multiplesCount[item[0]] - 1;
            if (maxBundles <= 0) continue;

            long canBuy = Math.min(maxBundles, remBudget / price);
            totalCopies += canBuy * 2;
            remBudget -= canBuy * price;

            if (remBudget < price) {
                // Since items are sorted by price, no further 2-item bundle can be afforded
                break;
            }
        }

        // Spend all remaining budget on the single globally cheapest item (1 copy each)
        totalCopies += remBudget / minPrice;

        return (int) totalCopies;
    }
}