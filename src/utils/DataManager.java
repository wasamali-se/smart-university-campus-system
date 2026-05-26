package utils;

import java.io.*;

public class DataManager {

    public static void save(String filename,
                            Object data)
            throws IOException {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(
                             new FileOutputStream(filename))) {

            oos.writeObject(data);
        }
    }

    @SuppressWarnings("unchecked")

    public static <T> T load(String filename)
            throws IOException,
            ClassNotFoundException {

        try (ObjectInputStream ois =
                     new ObjectInputStream(
                             new FileInputStream(filename))) {

            return (T) ois.readObject();
        }
    }
}