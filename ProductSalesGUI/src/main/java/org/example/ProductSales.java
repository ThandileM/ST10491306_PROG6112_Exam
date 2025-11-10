package org.example;

public abstract class ProductSales implements IProductSales {
    private int[][] productSales;
    private final int SALES_LIMIT = 500;

    // Default constructor with sample data
    public ProductSales() {
        this.productSales = new int[][] {
                {300, 150, 700}, // Year 1: Microphone, Speakers, Talking Device
                {250, 200, 600} // Year 2: Microphone, Speakers, Talking Device
        };
    }

    // Constructor with custom sales data
    public ProductSales(int[][] salesData) {
        if (salesData == null) {
            throw new IllegalArgumentException("Sales data cannot be null");
        }
        this.productSales = salesData;
    }

    @Override
    public int[][] GetProductSales() {
// Return a copy to prevent external modification
        int[][] copy = new int[productSales.length][];
        for (int i = 0; i < productSales.length; i++) {
            copy[i] = productSales[i].clone();
        }
        return copy;
    }

    @Override
    public int GetTotalSales() {
        int total = 0;
        for (int i = 0; i < productSales.length; i++) {
            for (int j = 0; j < productSales[i].length; j++) {
                total += productSales[i][j];
            }
        }
        return total;
    }

    @Override
    public int GetSalesOverLimit() {
        int count = 0;
        for (int i = 0; i < productSales.length; i++) {
            for (int j = 0; j < productSales[i].length; j++) {
                if (productSales[i][j] > SALES_LIMIT) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public int GetSalesUnderLimit() {
        int count = 0;
        for (int i = 0; i < productSales.length; i++) {
            for (int j = 0; j < productSales[i].length; j++) {
                if (productSales[i][j] <= SALES_LIMIT) {
                    count++;
                }
            }
        }
        return count;
    }

    @Override
    public int GetProductsProcessed() {
        return productSales.length; // Returns number of years
    }

    @Override
    public double GetAverageSales() {
        int total = GetTotalSales();
        int count = GetTotalNumberOfSales();

        return count > 0 ? (double) total / count : 0.0;
    }

    // Helper method to get total number of sales entries
    private int GetTotalNumberOfSales() {
        int count = 0;
        for (int i = 0; i < productSales.length; i++) {
            count += productSales[i].length;
        }
        return count;
    }

// Additional utility methods

    /**
     * Updates the product sales data
     * @param productSales new sales data array
     */
    public void setProductSales(int[][] productSales) {
        if (productSales == null) {
            throw new IllegalArgumentException("Sales data cannot be null");
        }
        this.productSales = productSales;
    }

    /**
     * Gets the sales limit value
     * @return the sales limit (500)
     */
    public int getSalesLimit() {
        return SALES_LIMIT;
    }

    public int[] getSalesForYear(int yearIndex) {
        if (yearIndex < 0 || yearIndex >= productSales.length) {
            throw new IllegalArgumentException("Invalid year index: " + yearIndex);
        }
        return productSales[yearIndex].clone();
    }

    public int getNumberOfProducts() {
        return productSales.length > 0 ? productSales[0].length : 0;
    }

    public int getMaxSales() {
        if (productSales.length == 0) return 0;

        int max = productSales[0][0];
        for (int i = 0; i < productSales.length; i++) {
            for (int j = 0; j < productSales[i].length; j++) {
                if (productSales[i][j] > max) {
                    max = productSales[i][j];
                }
            }
        }
        return max;
    }


    public int getMinSales() {
        if (productSales.length == 0) return 0;

        int min = productSales[0][0];
        for (int i = 0; i < productSales.length; i++) {
            for (int j = 0; j < productSales[i].length; j++) {
                if (productSales[i][j] < min) {
                    min = productSales[i][j];
                }
            }
        }
        return min;
    }


    public String getFormattedSalesData() {
        StringBuilder sb = new StringBuilder();
        String[] products = {"Microphone", "Speakers", "Talking Device"};
        String[] years = {"Sales for year 1", "Sales for year 2"};

// Create header
        sb.append(String.format("%-15s", ""));
        for (String product : products) {
            sb.append(String.format("%-15s", product));
        }
        sb.append("\n");

// Add sales data
        for (int i = 0; i < productSales.length; i++) {
            sb.append(String.format("%-15s", years[i]));
            for (int j = 0; j < productSales[i].length; j++) {
                sb.append(String.format("%-15d", productSales[i][j]));
            }
            sb.append("\n");
        }

        return sb.toString();
    }


    public String getSalesSummary() {
        return String.format(
                "PRODUCT SALES SUMMARY\n" +
                        "Total Sales: %d\n" +
                        "Average Sales: %.0f\n" +
                        "Sales over limit (%d): %d\n" +
                        "Sales under limit: %d\n" +
                        "Years Processed: %d\n" +
                        "Maximum Sale: %d\n" +
                        "Minimum Sale: %d",
                GetTotalSales(),
                GetAverageSales(),
                SALES_LIMIT,
                GetSalesOverLimit(),
                GetSalesUnderLimit(),
                GetProductsProcessed(),
                getMaxSales(),
                getMinSales()
        );
    }

    @Override
    public String toString() {
        return "ProductSales[Years=" + GetProductsProcessed() +
                ", TotalSales=" + GetTotalSales() +
                ", AverageSales=" + String.format("%.2f", GetAverageSales()) + "]";
    }
}
