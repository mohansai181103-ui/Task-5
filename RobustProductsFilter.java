package Task5;

import java.io.*;

public class RobustProductsFilter {
    @SuppressWarnings("resource")
	public static void main(String[] args) {
        String inputFile = "products.csv";
        String outputFile = "filtered_products.csv";
        BufferedReader br = null;
        FileWriter fw = null;
        try {
            br = new BufferedReader(new FileReader(inputFile));
            fw = new FileWriter(outputFile);
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length != 2) {
                    throw new InvalidProductDataException("Invalid row: " + line);
                }
                try {
                    double price = Double.parseDouble(parts[1].trim());
                    if (price > 1000) {
                        fw.write(line + System.lineSeparator());
                    }
                } catch (NumberFormatException e) {
                    throw new InvalidProductDataException("Invalid price format: " + line);
                }
            }
            System.out.println("Filtered products written to " + outputFile);
        } catch (FileNotFoundException e) {
            System.out.println("Input file not found: " + e.getMessage());
        } catch (InvalidProductDataException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O Error: " + e.getMessage());
        } finally {
            try {
                if (br != null) br.close();
                if (fw != null) fw.close();
            } catch (IOException e) {
                System.out.println("Error closing resources: " + e.getMessage());
            }
        }
    }
}
