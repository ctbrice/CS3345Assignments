
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Main class for Lazy Binary Search Tree
 * 
 * @author cooper brice ctb220006
 */
public class Main {
    
    /**
     * Main method to run LazyBinarySearchTree
     * Takes in name of input file and name of output file
     * Reads input file line by line to perform commands. Prints results of commands to output file.
     * 
     * @param args
     */
    public static void main(String args[])
    {
        LazyBinarySearchTree lazyBST = new LazyBinarySearchTree();
        String inputFile = args[0];
        String outputFile = args[1];
        
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(inputFile));
        } catch (FileNotFoundException ex) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        BufferedWriter writer = null;
        try {
            writer = new BufferedWriter(new FileWriter(outputFile));
            String line = "";
            while((line = reader.readLine()) != null)
            {
                String[] words = line.split(":");
                switch(words[0])
                {
                    case "Insert":
                        if(words.length != 2)
                        {
                            writer.write("Error in Line: " + line + "\n");
                            break;
                        }
                        int key = 0;
                        try
                        {
                            key = Integer.parseInt(words[1]);
                            writer.write(lazyBST.insert(key) + "\n");
                        }
                        catch(NumberFormatException e)
                        {
                            writer.write("Error in Insert: " + line + "\n");
                        }
                        catch(IllegalArgumentException iAE)
                        {
                            writer.write("Error in Insert: IllegalArgumentException raised\n");
                        }
                        break;
                    case "Delete":
                        if(words.length != 2)
                        {
                            writer.write("Error in Line: " + line + "\n");
                            break;
                        }
                        int key2 = 0;
                        try
                        {
                            key2 = Integer.parseInt(words[1]);
                            writer.write(lazyBST.delete(key2) + "\n");
                        }
                        catch(NumberFormatException e)
                        {
                            writer.write("Error in Delete: " + line + "\n");
                        }
                        catch(IllegalArgumentException iAE)
                        {
                            writer.write("Error in Delete: IllegalArgumentException raised\n");
                        }
                        break;
                    case "Contains":
                        if(words.length != 2)
                        {
                            writer.write("Error in Line: " + line + "\n");
                            break;
                        }
                        int key3 = 0;
                        try
                        {
                            key3 = Integer.parseInt(words[1]);
                            writer.write(lazyBST.contains(key3) + "\n");
                        }
                        catch(NumberFormatException e)
                        {
                            writer.write("Error in Contains: " + line + "\n");
                        }
                        catch(IllegalArgumentException iAE)
                        {
                            writer.write("Error in Contains: IllegalArgumentException raised\n");
                        }
                        break;
                    case "PrintTree":
                        if(words.length != 1)
                        {
                            writer.write("Error in Line: " + line + "\n");
                            break;
                        }
                        writer.write(lazyBST.toString() + "\n");
                        break;
                    case "FindMin":
                        if(words.length != 1)
                        {
                            writer.write("Error in Line: " + line + "\n");
                            break;
                        }
                        writer.write(lazyBST.findMin() + "\n");
                        break;
                    case "FindMax":
                        if(words.length != 1)
                        {
                            writer.write("Error in Line: " + line + "\n");
                            break;
                        }
                        writer.write(lazyBST.findMax() + "\n");
                        break;
                    case "Height":
                        if(words.length != 1)
                        {
                            writer.write("Error in Line: " + line + "\n");
                            break;
                        }
                        writer.write(lazyBST.height() + "\n");
                        break;
                    case "Size":
                        if(words.length != 1)
                        {
                            writer.write("Error in Line: " + line + "\n");
                            break;
                        }
                        writer.write(lazyBST.size() + "\n");
                        break;
                    default:
                        writer.write("Error in Line: " + line + "\n");
                        break;
                        
                }
            }
        } catch (IOException ex) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            try {
                writer.close();
            } catch (IOException ex) {
                Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
}
