package org.example;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ReadFile {
    private ArrayList<String> paragraphs;
    public ArrayList<String> getParagraphs() { return paragraphs; }
    public Boolean doReadFile(String fname) {
        paragraphs = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fname))) {
            String line;
            String paragraph;
            while ((line = reader.readLine()) != null) {
                if(line.trim().isEmpty()){
                    paragraphs.add(paragraph);
                }
                else {
                    paragraph = line + "\n";
                }
            }
            return true;
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return false;
    }
    private ReadFile() {}
    public ReadFile(String fname) throws FileNotFoundException {
        if (!doReadFile(fname)) {
            throw new FileNotFoundException("Error reading file: " + fname);
        }
    }
}