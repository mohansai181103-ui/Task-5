🎯 Objective
Enhance CSV reading and filtering by adding robust exception handling.

⚙️ Features
- Read data from products.csv
- Filter products with price > 1000
- Handle FileNotFoundException if file is missing
- Catch NumberFormatException for invalid prices
- Throw and catch a custom InvalidProductDataException for bad rows
- Use finally block to close resources safely

🛠️ Tech Stack
- Java
- File Handling (BufferedReader, FileWriter)
- Custom Exception

🖥️ Sample Input (products.csv)
Laptop,1500
Phone,abc
TV,1200
InvalidRow
Headphones,500
WashingMachine,2200
