package gstbilling.util;

import gstbilling.dao.GSTSummaryDAO;

public class GSTSummaryTest {

    public static void main(String[] args) {

        GSTSummaryDAO summary = new GSTSummaryDAO();

        summary.displayGSTSummary();
    }
}

