package exerciseResolution;

import exerciseResolution.Model.TreeFilesShower;
import java.io.File;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        File directory = new File(TreeFilesShower.scanner());
        try{
            TreeFilesShower.openWriter();

            TreeFilesShower.show(directory);
        }
        catch(IOException e){
            System.out.println(e.getMessage());
        }
        TreeFilesShower.closeWriter();
    }
}