package exerciseResolution.model;

import java.io.*;
import java.util.Optional;


public class ObjectSerialize {
    public static void objectSerialize(Object object, String file) {
        try (ObjectOutputStream serialized = new ObjectOutputStream(new FileOutputStream(file))) {
            serialized.writeObject(object);
            System.out.println("Object serialized correctly in: " + file);
        } catch (IOException i) {
            System.err.println(i.getMessage());
        }
    }

    public static Object objectDeSerialize(String file) {
        try (ObjectInputStream deSerialize = new ObjectInputStream(new FileInputStream(file))) {

            System.out.println("Object deserialized in: " + file);
            return (Object) deSerialize.readObject();


        } catch (IOException | ClassNotFoundException e) {
            System.err.println(e.getMessage());
        }
        return null;
    }

}
