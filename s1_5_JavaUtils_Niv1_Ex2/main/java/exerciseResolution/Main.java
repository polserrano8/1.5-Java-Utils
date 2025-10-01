package exerciseResolution;

import exerciseResolution.Model.TreeFilesShower;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        File directory = new File(TreeFilesShower.scanner());
        TreeFilesShower.show(directory);
    }
}