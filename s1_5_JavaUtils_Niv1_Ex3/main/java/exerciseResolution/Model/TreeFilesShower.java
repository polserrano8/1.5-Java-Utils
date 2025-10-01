package exerciseResolution.Model;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TreeFilesShower {

    public static final SimpleDateFormat DATEFORM = new SimpleDateFormat("dd/MM/yyyy");
    private static BufferedWriter writerText;

    public static void openWriter() throws IOException {
        TreeFilesShower.writerText = new BufferedWriter(new FileWriter(".\\DirectoryList.txt"));
        writerText.write("The content of the directory selected is the following: \n");
    }

    public static void show(File directory) throws IOException {

        File[] listFile = directory.listFiles();

        if (listFile != null) {
            for (File file : listFile) {
                if (file.isDirectory()) {
                    writerText.write("D: " + file.getName() + ", last modification: " + (DATEFORM.format(new Date(file.lastModified()))) + "\n");
                    show(file);
                } else if (file.isFile()) {
                    writerText.write("F: " + file.getName() + ", last modification: " + (DATEFORM.format(new Date(file.lastModified()))) + "\n");
                }
            }

        }
    }
    public static void closeWriter() throws IOException {
        TreeFilesShower.writerText.close();
    }
    public static String scanner(){
        System.out.println("Give me a directory to extract the name of the files inside:");
        Scanner pathdetector = new Scanner(System.in);
        return pathdetector.nextLine();
    }

}
