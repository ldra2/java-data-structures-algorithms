import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/*
 * Name: Luis Daniel Reyes Arias
 * Project: Project 1 - Matching Delimiters
 * Date: June 13, 2026
 * Description: This class encapsulates the input Java source file. It reads 
 * characters while ignoring comments and literals, and tracks the current position.
 */
public class CodeReader {
    
    private Scanner fileScanner;
    private String currentLine;
    private int lineNumber;
    private int charPosition;
    private boolean inBlockComment;

    public CodeReader(String fileName) throws FileNotFoundException {
        File file = new File(fileName);
        this.fileScanner = new Scanner(file); 
        this.lineNumber = 0;
        this.charPosition = 0;
        this.currentLine = "";
        this.inBlockComment = false;
    }

    public char getNextChar() {
        while (true) {
            // Read the next line if the current one has ended or is empty
            if (currentLine == null || charPosition >= currentLine.length()) {
                if (fileScanner.hasNextLine()) {
                    currentLine = fileScanner.nextLine() + "\n";
                    lineNumber++;
                    charPosition = 0;
                } else {
                    return '\0'; // End of file
                }
            }

            char c = currentLine.charAt(charPosition);
            
            // Ignore everything if we are currently inside a block comment /* ... */
            if (inBlockComment) {
                if (c == '*' && charPosition + 1 < currentLine.length() && currentLine.charAt(charPosition + 1) == '/') {
                    inBlockComment = false;
                    charPosition += 2;
                } else {
                    charPosition++;
                }
                continue;
            }

            // Detect the start of new comments
            if (c == '/' && charPosition + 1 < currentLine.length()) {
                char next = currentLine.charAt(charPosition + 1);
                if (next == '/') {
                    charPosition = currentLine.length(); // Ignore the rest of the line
                    continue;
                } else if (next == '*') {
                    inBlockComment = true;
                    charPosition += 2;
                    continue;
                }
            }

            // Ignore string or character literals enclosed in quotes " " or ' '
            if (c == '"' || c == '\'') {
                char quote = c;
                charPosition++;
                while (charPosition < currentLine.length()) {
                    if (currentLine.charAt(charPosition) == '\\') {
                        charPosition += 2; // Ignore escape characters (e.g., \")
                    } else if (currentLine.charAt(charPosition) == quote) {
                        charPosition++;
                        break;
                    } else {
                        charPosition++;
                    }
                }
                continue;
            }

            charPosition++;
            return c;
        }
    }

    public String getPosition() {
        return "Line " + lineNumber + ", Character " + charPosition;
    }
}
