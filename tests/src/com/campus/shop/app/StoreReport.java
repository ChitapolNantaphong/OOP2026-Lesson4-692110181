// Lab 3 - Task 4: move this file to src/com/campus/shop/app/
package com.campus.shop.app;

import com.campus.shop.model.Date;

public class StoreReport {
    String storeName;
    Date saleDay;                        // OUR Date
    static int reportsPrinted = 0;

    public StoreReport(String storeName, Date saleDay) {
        this.storeName = storeName;
        this.saleDay = saleDay;
    }

    public void printHeader() {
        System.out.println("=== " + storeName + " (" + saleDay + ") ===");
        reportsPrinted++;
    }

    public void printFooter() {
        System.out.println("Reports printed: " + reportsPrinted);
    }

    public long printedAtMillis() {
        return new java.util.Date().getTime();   // Java's Date, full name
    }

    public static int getReportsPrinted() {
        return reportsPrinted;
    }
}