package pr5.io.app;

import java.io.*;
import java.util.*;

public class SensorApp {
    public static void main(String[] args) {

        // WRITE
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream("sensor.bin"))) {
            Scanner sc = new Scanner(new File("sensor.txt"));

            while (sc.hasNextDouble()) {
                dos.writeDouble(sc.nextDouble());
            }
            sc.close();

        } 
        catch (FileNotFoundException fnfe) {
        	fnfe.printStackTrace();
        }
        catch (IOException ioe) {
            ioe.printStackTrace();
        }

        // PATCH
        try (RandomAccessFile raf = new RandomAccessFile("sensor.bin", "rw")) {
            raf.seek(29 * 8);
            raf.writeDouble(999.9);
        }
        catch (FileNotFoundException fnfe) {
        	fnfe.printStackTrace();
        }
        catch (IOException ioe) {
            ioe.printStackTrace();
        }

        // READ
        double sum = 0, max = Double.MIN_VALUE;
        int count = 0;

        try (DataInputStream dis = new DataInputStream(new FileInputStream("sensor.bin"))) {
            while (dis.available() > 0) {
                double val = dis.readDouble();
                sum += val;
                if (val > max) max = val;
                count++;
            }

            System.out.println("Average: " + sum / count);
            System.out.println("Max: " + max);

        }
        catch (IOException ioe) {
            ioe.printStackTrace();
        }
    }
}