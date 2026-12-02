import java.util.Scanner;
import java.util.Stack;
import java.io.FileNotFoundException;

/*
 * Name: Luis Daniel Reyes Arias
 * Project: Project 1 - Matching Delimiters
 * Date: June 13, 2026
 * Description: Main class containing the main method. It prompts the user for a 
 * file name and uses a Stack to validate the code's delimiters.
 */
public class Project1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Stack<Character> delimiterStack = new Stack<>();
        CodeReader reader = null;
        
        // Â¡NUEVO!: Ciclo que se repite hasta que el archivo se abre correctamente
        while (true) {
            System.out.print("Enter the Java source file name to evaluate: ");
            String fileName = input.nextLine();

            try {
                reader = new CodeReader(fileName);
                System.out.println("Success! The file was found and opened.");
                break; // Rompemos el ciclo infinito porque ya encontramos el archivo
            } catch (FileNotFoundException e) {
                System.out.println("Error: File not found. Please try again.\n");
            }
        }
        
        boolean isBalanced = true;
        char ch;
        
        // Continuamos leyendo hasta que el lector devuelva el caracter nulo '\0'
        while ((ch = reader.getNextChar()) != '\0') {
            
            // Si es un delimitador de apertura, lo empujamos a la pila
            if (ch == '(' || ch == '{' || ch == '[') {
                delimiterStack.push(ch);
            } 
            // Si es un delimitador de cierre, revisamos la pila
            else if (ch == ')' || ch == '}' || ch == ']') {
                
                // Si la pila estÃ¡ vacÃ­a, hay un sÃ­mbolo de cierre de mÃ¡s
                if (delimiterStack.isEmpty()) {
                    System.out.println("Error: Extra closing delimiter '" + ch + "' found at " + reader.getPosition());
                    isBalanced = false;
                    break;
                }
                
                char top = delimiterStack.pop();
                
                // Comparamos para asegurar que hagan pareja
                if ((ch == ')' && top != '(') || 
                    (ch == '}' && top != '{') || 
                    (ch == ']' && top != '[')) {
                    System.out.println("Error: Mismatched delimiter. Found '" + ch + "' but expected matching delimiter for '" + top + "' at " + reader.getPosition());
                    isBalanced = false;
                    break;
                }
            }
        }
        
        // Al terminar de leer el archivo, la pila debe estar completamente vacÃ­a
        if (isBalanced) {
            if (!delimiterStack.isEmpty()) {
                System.out.println("Error: Missing closing delimiter for '" + delimiterStack.peek() + "' at end of file.");
            } else {
                System.out.println("Great job! All delimiters are perfectly balanced.");
            }
        }

        input.close();
    }
}
