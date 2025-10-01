package exerciseResolution.Model;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class TreeFilesShower {

    public static final SimpleDateFormat DATEFORM = new SimpleDateFormat("dd/MM/yyyy");
    public static void show(File directory) {


        File[] listFile = directory.listFiles();
        if (listFile != null) {
            for (File file : listFile) {
                if (file.isDirectory()) {
                    System.out.println("D: " + file.getName() + " , last modification: " + (DATEFORM.format(new Date(file.lastModified()))));

                    show(file);
                } else if (file.isFile()) {
                    System.out.println("F: " + file.getName() + " , last modification: " + (DATEFORM.format(new Date(file.lastModified()))));
                }

            }
        }

    }
    public static String scanner(){
        System.out.println("Give me a directory to extract all the tree directory:");
        Scanner pathdetector = new Scanner(System.in);
        return pathdetector.nextLine();
    }

}
