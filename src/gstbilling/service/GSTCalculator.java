package gstbilling.service;

import java.util.HashMap;

public class GSTCalculator {

    public static HashMap<String, Double> calculateGST(
            double taxableAmount,
            double gstRate,
            String sellerStateCode,
            String buyerStateCode) {

        HashMap<String, Double> taxDetails = new HashMap<>();

        double totalGST = taxableAmount * gstRate / 100;

        if (sellerStateCode.equals(buyerStateCode)) {

            double cgst = totalGST / 2;
            double sgst = totalGST / 2;

            taxDetails.put("CGST", cgst);
            taxDetails.put("SGST", sgst);
            taxDetails.put("IGST", 0.0);

        } else {

            taxDetails.put("CGST", 0.0);
            taxDetails.put("SGST", 0.0);
            taxDetails.put("IGST", totalGST);
        }

        taxDetails.put("Total GST", totalGST);

        return taxDetails;
    }
}


