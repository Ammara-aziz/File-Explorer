import  java.io.*;
import java.util.*;

public class FileExplorer{
    public static void main(String[] args){
        try{
            // Recursive method
            System.out.println("Welcome to Ammar File Explorer :)");
            System.out.println("Enter root Folder Name: ");
            Scanner sc = new Scanner(System.in);
            String folderName = sc.nextLine();

            File f = new File(folderName);
            if(f.mkdir()){
                System.out.println("Folder created: "+f.getName());
                System.out.println("How many Files are in this Folder? ");
                int fileNumber = sc.nextInt();

                sc.nextInt();

                for (int i = 1; i <= fileNumber ; i++) {
                    System.out.println("Enter file name for file " + i + ": "+f.getName());

                    File s = new File(f,sc.nextLine());
                    s.createNewFile();
                    System.out.println(s.getPath());

                }
                // Ask number of subfolders
                System.out.println("Enter Number of SubFolders that Exists inside this Folder?");
                int subFolders = sc.nextInt();
                for (int i = 0; i < subFolders; i++) {
                    System.out.println("SubFolders: ");

                }


            }
            else{
                System.out.println("Folder with this name Exists Already.");
            }


        } catch(Exception i){
            System.out.println("Handled..");
        }
    }
}
