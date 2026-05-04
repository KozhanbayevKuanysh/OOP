package pr5.io.app;

import java.io.*;
import java.util.*;

public class ExpressionParser {
    public static void main(String[] args) {

        try (
            BufferedReader br = new BufferedReader(new FileReader("expressions.txt"));
            PrintWriter result = new PrintWriter("results.txt");
            PrintWriter log = new PrintWriter("log.txt")
        ) {
            String line;

            while ((line = br.readLine()) != null) {
                try {
                    StringTokenizer st = new StringTokenizer(line, "+-*/", true);

                    double a = Double.parseDouble(st.nextToken());
                    String op = st.nextToken();
                    double b = Double.parseDouble(st.nextToken());

                    double res;

                    switch (op) {
                        case "+": res = a + b; break;
                        case "-": res = a - b; break;
                        case "*": res = a * b; break;
                        case "/": res = a / b; break;
                        default:
                            throw new UnsupportedOperationException();
                    }

                    result.println(line + " = " + res);

                }
                catch (NoSuchElementException nsee) {
                    log.println("Missing operand: " + line);
                }
                catch (NumberFormatException nfe) {
                    log.println("Invalid number: " + line);
                }
                catch (UnsupportedOperationException uoe) {
                    log.println("Invalid operator: " + line);
                }
            }

        } 
        catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }
}