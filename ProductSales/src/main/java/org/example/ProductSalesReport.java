package org.example;

public class ProductSalesReport {
    public static void main(String[] args) {

        //Initialize product sales and data
        int[] []productSales ={
                            {300,150,700},
                            {250,200, 600}
            };
        //productSales instance
        productSales salesCalculator = new productSales();

        //Calculate ProductSales instance
        int totalSales = salesCalculator.TotalSales(productSales);
        double averageSales= salesCalculator.AverageSales(productSales);
        int maxSales = salesCalculator.MaxSale(productSales);
        int minSales = salesCalculator.MinSale(productSales);

        //Display Report
        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("----------------------------");
        System.out.println("Total sales: " + totalSales);
        System.out.println("Average sales: " + averageSales);
        System.out.println("Maximum sale: " + maxSales);
        System.out.println("Minimum sale: " + minSales);
        System.out.println("-----------------------------");
        }
    }

