package utilities;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CSVUtils {

	private CSVUtils() {
	}

	public static void writeFooterLinks(List<String> footerLinks, String filePath) {

		try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

			writer.write("S.No,Footer Hyperlink");
			writer.newLine();

			int serialNumber = 1;

			for (String link : footerLinks) {

				writer.write(serialNumber + "," + escapeCsv(link));
				writer.newLine();

				serialNumber++;
			}

			System.out.println("CSV file created successfully: " + filePath);

		} catch (IOException exception) {

			throw new RuntimeException("Failed to write footer links into CSV file", exception);
		}
	}

	private static String escapeCsv(String value) {

		if (value == null) {
			return "";
		}

		String escapedValue = value.replace("\"", "\"\"");

		return "\"" + escapedValue + "\"";
	}
}
