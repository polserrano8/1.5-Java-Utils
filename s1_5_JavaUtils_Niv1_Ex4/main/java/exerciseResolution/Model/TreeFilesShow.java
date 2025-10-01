package exerciseResolution.Model;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TreeFilesShow {

    private static BufferedWriter writerText;
    private static BufferedReader txtReader;

    public static final SimpleDateFormat DATEFORM = new SimpleDateFormat("dd/MM/yyyy");

    public static void openWriter() throws IOException {
        TreeFilesShow.writerText = new BufferedWriter(new FileWriter(".\\DirectoryList.txt"));
        writerText.write("The content of the directory selected is the following: \n");
    }
    public static void show(File directory) throws IOException {

        File[] listFile = directory.listFiles();

        if (listFile != null) {
            for (File file : listFile) {
                if (file.isDirectory()) {
                    writerText.write("D: " + file.getName() + " , last modification: " + (DATEFORM.format(new Date(file.lastModified()))));
                    show(file);
                } else if (file.isFile()) {
                    if (file.getName().endsWith(".txt")) {
                        TreeFilesShow.txtReader = new BufferedReader(new FileReader(file));
                        try {
                            String linea;
                            while ((linea = txtReader.readLine()) != null) {
                                System.out.println(linea);
                            }
                        } catch (IOException e) {
                            System.err.println("Error al leer el archivo: " + e.getMessage());
                        }
                    } else {
                        writerText.write("F: " + file.getName() + " , last modification: " + (DATEFORM.format(new Date(file.lastModified()))));
                    }
                }

            }
        }

    }
    public static void closeWriter() throws IOException {
        TreeFilesShow.writerText.close();
        TreeFilesShow.txtReader.close();
    }
    public static String scanner(){
        System.out.println("Give me a directory to extract the name of the files inside:");
        Scanner pathdetector = new Scanner(System.in);
        return pathdetector.nextLine();
    }

}
