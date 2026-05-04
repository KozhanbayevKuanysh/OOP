package pr5.io.app;

import pr5.io.model.Book;
import java.io.*;
import java.util.*;

public class LibraryApp {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("library.dat"))) {
            books = (List<Book>) ois.readObject();
        }
        catch (FileNotFoundException fnfe) {
        	fnfe.printStackTrace();
        }
        catch (Exception e) {
            System.out.println("No previous data");
        }

        while (true) {
            System.out.println("(A)dd, (L)ist, (Q)uit:");
            String choice = sc.nextLine();

            if (choice.equalsIgnoreCase("A")) {
                System.out.print("Title: ");
                String t = sc.nextLine();
                System.out.print("Author: ");
                String a = sc.nextLine();

                books.add(new Book(t, a));

            } else if (choice.equalsIgnoreCase("L")) {
                for (Book b : books) {
                    b.visit();
                    System.out.println(b);
                }

            } else if (choice.equalsIgnoreCase("Q")) {
                break;
            }
        }

        // SAVE
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("library.dat"))) {
            oos.writeObject(books);
        }
        catch (IOException ioe) {
            ioe.printStackTrace();
        }
        sc.close();
    }
}