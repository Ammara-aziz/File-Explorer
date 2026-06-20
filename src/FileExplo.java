// Importing utility package to use ArrayList and Scanner
import java.util.*;

// Class representing a Folder (node in tree structure)
class Folder {
    // Stores the name of the folder
    String name;

// List to store file names inside this folder
    List<String> files;

// List to store sub folders (recursive structure)
    List<Folder> subfolders;


    // Constructor to initialize a folder object
    Folder(String name) {
        // Assign folder name
        this.name = name;

// Initialize empty list for files
        files = new ArrayList<>();


        // Initialize empty list for subfolders
        subfolders = new ArrayList<>();

    }
}

public class FileExplo {
    static Scanner sc = new Scanner(System.in);
        // Scanner object to take user input from keyboard

        // -------- RECURSIVE FOLDER CREATION FUNCTION --------
    public static Folder createFolder() {
// Ask user to enter folder name
        System.out.print("Enter folder name: ");

// Read folder name from user input
        String name = sc.nextLine();

// Create new Folder object with given name
        Folder folder = new Folder(name);

// Ask how many files in this folder
        System.out.print("Enter number of files: ");

        // Read number of files and convert from String to int
        int fileCount = Integer.parseInt(sc.nextLine());

        // Loop to take file names one by one
        for (int i = 0; i < fileCount; i++) {

            // Ask for file name
            System.out.print("Enter file " + (i + 1) + ": ");

            // Add file name into files list
            folder.files.add(sc.nextLine());

            }

            System.out.print("Enter number of subfolders: ");
            // Ask how many subfolders inside this folder

            int subCount = Integer.parseInt(sc.nextLine());
            // Read number of subfolders

            for (int i = 0; i < subCount; i++) {
                // Loop for each subfolder

                System.out.println("\nCreating subfolder " + (i + 1));
                // Display which subfolder is being created

                folder.subfolders.add(createFolder());
                // RECURSION:
                // Call same function again to create nested folder
                // Add returned folder into subfolder list
            }

            return folder;
            // Return fully constructed folder object
        }

        // -------- RECURSIVE DISPLAY FUNCTION --------
    public static void display(Folder folder, String indent) {

        System.out.println(indent + folder.name);
            // Print folder name with indentation (for hierarchy view)

        for (String file : folder.files) {
                // Loop through all files in current folder

            System.out.println(indent + "--> " + file);
                // Print each file under folder
            }

        for (Folder sub : folder.subfolders) {
                // Loop through all subfolders

            display(sub, indent + "   ");
                // RECURSION:
                // Call display again for each subfolder
                // Increase indentation for tree structure effect
            }
        }

        // -------- RECURSIVE FILE COUNT FUNCTION --------
    public static int countFiles(Folder folder) {

        int count = folder.files.size();
            // Start count with number of files in current folder

        for (Folder sub : folder.subfolders) {
                // Loop through subfolders

            count += countFiles(sub);
                // RECURSION:
                // Add files from each subfolder
            }

        return count;
            // Return total file count
        }

        // -------- RECURSIVE FOLDER COUNT FUNCTION --------
    public static int countFolders(Folder folder) {

        int count = 1;
            // Count current folder itself

        for (Folder sub : folder.subfolders) {
                // Loop through subfolders

            count += countFolders(sub);
                // RECURSION:
                // Add all nested folders count
            }

        return count;
            // Return total folder count
        }

        // -------- MAIN FUNCTION --------
    public static void main(String[] args) {

       System.out.println("=== File Explorer System ===");
            // Program title

       System.out.print("Enter root folder name: ");
            // Ask for root folder name

       String rootName = sc.nextLine();
            // Read root folder name

       Folder root = new Folder(rootName);
            // Create root folder object

       System.out.print("Enter number of files: ");
            // Ask number of files in root folder

       int fileCount = Integer.parseInt(sc.nextLine());
            // Read file count

       for (int i = 0; i < fileCount; i++) {
                // Loop for root files

            System.out.print("Enter file " + (i + 1) + ": ");
                // Ask file name

            root.files.add(sc.nextLine());
                // Store file in root folder
            }

       System.out.print("Enter number of subfolders: ");
            // Ask number of subfolders in root

       int subCount = Integer.parseInt(sc.nextLine());
            // Read subfolder count

       for (int i = 0; i < subCount; i++) {
                // Loop through each subfolder

            System.out.println("\nCreating subfolder " + (i + 1));
                // Show creation progress

            root.subfolders.add(createFolder());
                // RECURSION:
                // Build entire subfolder tree
            }

            // -------- OUTPUT SECTION --------
       System.out.println("\n===== Folder Structure =====");
            // Heading for output

       display(root, "");
            // Print full folder tree starting from root

       System.out.println("\nTotal Folders = " + countFolders(root));
            // Print total number of folders

       System.out.println("Total Files = " + countFiles(root));
            // Print total number of files
        }
    }

