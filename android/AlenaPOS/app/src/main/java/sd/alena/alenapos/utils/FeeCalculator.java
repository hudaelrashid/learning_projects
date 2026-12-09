package sd.alena.alenapos.utils;

import java.util.List;

import sd.alena.alenapos.data.local.entity.FeesEntity;

public class FeeCalculator {
    public static double calculateFee(double amount, List<FeesEntity> feesList) {
        if (feesList == null || feesList.isEmpty()) {
            return 0;
        }
        for (FeesEntity fee : feesList) {
            double start = fee.FeesStartLimit;
            double end = fee.FeesEndLimit;
            if (amount >= start && amount <= end) {
                return fee.FeesValue;
            }
        }
        return 0;
    }
}
