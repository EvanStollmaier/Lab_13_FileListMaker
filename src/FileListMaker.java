import javax.swing.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.Path;

import static java.nio.file.StandardOpenOption.CREATE;

public class FileListMaker
{

    private static ArrayList<String> userList = new ArrayList<>();

    public static void main(String[] args)
    {

        Scanner input = new Scanner(System.in);
        String menuSelection;
        String fileName = "";
        JFileChooser fileChooser = new JFileChooser();
        boolean isDone = false;
        boolean needsToBeSaved = false;
        Exception e;

        do
        {
            boolean saveConfirmation = true;
            printList();
            System.out.print("\n");
            SafeInput.prettyHeader(80, "A-Add D-Delete I-Insert M-Move V-View O-Open S-Save C-Clear Q-Quit");
            menuSelection = SafeInput.getRegExString(input, "Please pick a menu option", "[AaDdIiVvQqMmSsOoCc]");
            menuSelection = menuSelection.toUpperCase();
            System.out.print("\n");

            if (!userList.isEmpty())
            {
                switch (menuSelection)
                {
                    case "A":
                        addToList(input);
                        needsToBeSaved = true;
                        break;
                    case "D":
                        deleteFromList(input);
                        needsToBeSaved = true;
                        break;
                    case "I":
                        insertIntoList(input);
                        needsToBeSaved = true;
                        break;
                    case "M":
                        moveOnList(input);
                        needsToBeSaved = true;
                        break;
                    case "V":
                        menuPrint();
                        break;
                    case "O":
                        if (!needsToBeSaved)
                        {
                            openList(fileName);
                        }
                        else
                        {
                            saveConfirmation = SafeInput.getYesNoConfirm(input, "Would you like to save the file?");
                            if (saveConfirmation)
                            {
                                System.out.print("\nPlease save the file from the menu.\n");
                                break;
                            }
                            else
                            {
                                openList(fileName);
                            }
                        }
                        break;
                    case "S":
                        saveList(input, fileName);
                        needsToBeSaved = false;
                        break;
                    case "C":
                        if (!needsToBeSaved)
                        {
                            userList.clear();
                        }
                        else
                        {
                            saveConfirmation = SafeInput.getYesNoConfirm(input, "Would you like to save the file?");
                            if (saveConfirmation)
                            {
                                System.out.print("\nPlease save the file from the menu.\n");
                                break;
                            }
                            else
                            {
                                userList.clear();
                            }
                        }
                    case "Q":
                        if (!needsToBeSaved)
                        {
                            isDone = quitList(input);
                        }
                        else
                        {
                            saveConfirmation = SafeInput.getYesNoConfirm(input, "Would you like to save the file?");
                            if (saveConfirmation)
                            {
                                System.out.print("\nPlease save the file from the menu.\n");
                                break;
                            }
                            else
                            {
                                isDone = quitList(input);
                            }
                        }
                        break;
                }
            }
            else
            {
                switch (menuSelection) {
                    case "A":
                        addToList(input);
                        needsToBeSaved = true;
                        break;
                    case "D":
                    case "I":
                    case "M":
                    case "V":
                    case "C":
                        System.out.println("The list is empty, please select Add to start list.\n");
                        break;
                    case "O":
                        openList(fileName);
                        break;
                    case "S":
                        saveList(input, fileName);
                        needsToBeSaved = false;
                        break;
                    case "Q":
                        isDone = quitList(input);
                        break;
                }
            }
        }
        while (!isDone);


    }

    private static void addToList(Scanner input)
    {
        String userAdd;

        userAdd = SafeInput.getNonZeroLenString(input,"Please enter the data you would like to add");
        userList.add(userAdd);
        System.out.print("\nThe data has been added.\n\n");

    }

    private static void deleteFromList(Scanner input)
    {
        int userDelete;

        userDelete = SafeInput.getRangedInt(input,"Please enter the index number of the item you want to delete",1,userList.size());
        userList.remove(userDelete - 1);

        System.out.print("\nThe data has been removed.\n\n");


    }

    private static void insertIntoList(Scanner input)
    {
        String userInsert;
        int userInsertIndex;
        String replacedData;

        userInsert = SafeInput.getNonZeroLenString(input,"Please enter the data you would like to insert");
        userInsertIndex = SafeInput.getRangedInt(input,"Please enter the index you would like to add at", 1,userList.size());

        replacedData = userList.getLast();
        for(int x = userList.size() - 1; x >= userInsertIndex; x--)
        {
            userList.set(x, userList.get(x - 1));
        }
        userList.set(userInsertIndex - 1, userInsert);
        userList.add(replacedData);
        System.out.print("\nThe data has been added.\n\n");

    }

    private static void moveOnList(Scanner input)
    {
        String userMove;
        int originalIndex;
        int moveToIndex;
        String replacedData;

        originalIndex = SafeInput.getRangedInt(input,"Please enter the data you would like to move", 1, userList.size());
        userMove = userList.get((originalIndex - 1));
        moveToIndex = SafeInput.getRangedInt(input,"Please enter the index you would like to move to", 1,userList.size());
        replacedData = userList.getLast();
        for(int x = userList.size() - 1; x >= moveToIndex - 1; x--)
        {
            userList.set(x, userList.get(x - 1));
        }
        userList.set(moveToIndex - 1, userMove);
        userList.add(replacedData);
        userList.remove(originalIndex);

        System.out.print("\nThe data has been moved.\n\n");


    }

    private static void printList()
    {
        if(!userList.isEmpty())
        {
            for (int x = 0; x < userList.size(); x++)
            {
                System.out.println((x + 1) + ": " + userList.get(x));
            }
        }
        else
        {
            System.out.println("List is empty.");
        }
    }

    private static void menuPrint()
    {
        if(!userList.isEmpty())
        {
            for (int x = 0; x < userList.size(); x++)
            {
                System.out.println(userList.get(x));
            }
            System.out.print("\n\n\n");
        }
        else
        {
            System.out.println("List is empty.");
        }
    }

    private static boolean quitList(Scanner input)
    {
        boolean quit;
        quit = SafeInput.getYesNoConfirm(input, "Are you sure you want to quit?");

        return quit;

    }

    private static void saveList(Scanner input, String name)
    {
        if(name.isEmpty())
        {
            name = SafeInput.getRegExString(input,"Please enter a name for the file", "^[a-zA-Z0-9]+");

            saveFile(name);

        }
        else
        {
            saveFile(name);
        }

    }

    public static void saveFile(String name) {

        try
        {

            File workingDirectory = new File(System.getProperty("user.dir"));
            Path file = Paths.get(workingDirectory.getPath() + "\\src\\" + name + ".txt");


            OutputStream out = new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));
            for (String rec : userList) {
                writer.write(rec, 0, rec.length());
                writer.newLine();
            }
            writer.close();
            System.out.println("Data File Written Successfully.");
        }

        catch (IOException e)
        {
            e.printStackTrace();
        }
    }

    public static String openList(String name)
    {
        try {
            JFileChooser chooser = new JFileChooser();
            String readData = "";
            File selectedFile;


            File workingDirectory = new File(System.getProperty("user.dir"));
            File subFolder = new File(workingDirectory, "src");
            chooser.setCurrentDirectory(subFolder);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
            {
                selectedFile = chooser.getSelectedFile();
                Path file = selectedFile.toPath();
                name = selectedFile.toString();
                InputStream in = new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                while (reader.ready()) {
                    readData = reader.readLine();
                    userList.add(readData);
                }
                reader.close();

            }
            else
            {
                System.out.println("No file chosen, please choose a file to process. \nPlease run the program again!\n");
            }
        }
        catch(IOException e)
        {
            e.printStackTrace();

        }
        return name;

    }

}