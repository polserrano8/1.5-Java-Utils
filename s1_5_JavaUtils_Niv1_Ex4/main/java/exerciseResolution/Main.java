package exerciseResolution;

import exerciseResolution.Model.TreeFilesShow;

import java.io.File;
import java.io.IOException;


public class Main {
    public static void main(String[] args) {
        File directory = new File(TreeFilesShow.scanner());
        try{
            TreeFilesShow.openWriter();
            TreeFilesShow.show(directory);
            TreeFilesShow.closeWriter();}
        catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}