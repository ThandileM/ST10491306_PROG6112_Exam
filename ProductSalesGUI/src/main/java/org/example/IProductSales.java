package org.example;

public interface IProductSales {
    int[][] GetProductSales();
    int GetTotalSales();
    int GetSalesOverLimit();
    int GetSalesUnderLimit();
    int GetProductProcessed();

    int GetProductsProcessed();

    double GetAverageSales();
}
