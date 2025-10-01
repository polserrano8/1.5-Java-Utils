package exerciseResolution.Model;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;


public class FileOrganizer {
    private String directory;
    public FileOrganizer(){

        this.directory = FileOrganizer.scanner();
    }

    public void getFiles() {
        File directory = new File(this.directory);
        ArrayList<String> files = new ArrayList<>();
        if (directory.exists() && directory.isDirectory()) {
            File[] archives = directory.listFiles();

            if (archives != null) {
                for (File archive : archives) {
                    if (archive.isFile()|| archive.isDirectory()) {
                        files.add(archive.getName());
                        Collections.sort(files);


                    }
                }

            }
        }
        FileOrganizer.printFiles(files);
    }
    private static void printFiles(ArrayList<String> files){
        System.out.println("The directories ordered are the following:");
        for(String fileName:files){
            System.out.println(fileName);
        };
    }
    private static String scanner(){
        System.out.println("Give me a directory to extract the name of the files inside:");
        Scanner pathdetector = new Scanner(System.in);
        return pathdetector.nextLine();
    }
}
