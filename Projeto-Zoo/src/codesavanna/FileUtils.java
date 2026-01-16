package codesavanna;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileUtils {

    /**
     * Returns the file path for a given logical file name.
     * @param fileName logical name of the file (e.g. "animais", "clientes")
     * @return relative path to the file or empty string if name is unknown
     */
    public static String getFilePath(String fileName){
        switch (fileName){
            case "animais":
                return "files/animais.csv";
            case "clientes":
                return "files/clientes.csv";
            case "interacoes":
                return "files/interacoes.csv";
            default:
                return "";
        }
    }

    /**
     * Prints all lines of a file to the console.
     * @param path path to the file
     * @throws FileNotFoundException if the file does not exist
     */
    public static void printFile(String path) throws FileNotFoundException {
        File file = new File(path);

        Scanner sc = new Scanner(file);

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            System.out.println(line);
        }
    }

    /**
     * Counts the number of lines in a file.
     * @param path path to the file
     * @return number of lines in the file
     * @throws FileNotFoundException if the file does not exist
     */
    public static int countFileLines(String path) throws FileNotFoundException {

        File file = new File(path);
        Scanner sc = new Scanner(file);

        int lineCounter = 0;

        while (sc.hasNextLine()) {
            lineCounter++;
            sc.nextLine();
        }

        return lineCounter;
    }

    /**
     * Counts the number of columns in the first data line of a CSV file.
     * Columns are separated by ';'.
     * @param path path to the file
     * @return number of columns
     * @throws FileNotFoundException if the file does not exist
     */
    public static int countFileCols(String path) throws FileNotFoundException {

        File file = new File(path);
        Scanner sc = new Scanner(file);

        int colCounter = 0;
        String line;

        if (sc.hasNext()) {
            line = sc.nextLine();
            String[] lineItems = line.split(";");
            colCounter= lineItems.length;
        }

        return colCounter;
    }

    /**
     * Reads a CSV file into a 2D String array (matrix).
     * The first line is considered a header and is skipped.
     * @param path path to the file
     * @return matrix with all data lines and columns
     * @throws FileNotFoundException if the file does not exist
     */
    public static String[][] fileToMatrix(String path) throws FileNotFoundException {
        File file = new File(path);
        Scanner sc = new Scanner(file);

        int currentLine = 0;

        int lineCounter = countFileLines(path) - 1; // ignore header line
        int colCounter = countFileCols(path);
        String[][] fullMatrix = new String[lineCounter][colCounter];

        // read and skip header line
        String line = sc.nextLine();

        while (sc.hasNextLine()) {
            line = sc.nextLine();
            String[] splitLine = line.split(";");

            for (int col = 0; col < fullMatrix[0].length; col++) {
                fullMatrix[currentLine][col] = splitLine[col];
            }

            currentLine++;
        }

        return fullMatrix;
    }
}
