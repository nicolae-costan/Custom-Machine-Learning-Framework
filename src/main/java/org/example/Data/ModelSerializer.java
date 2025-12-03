package org.example.Data;

import org.example.Core.Model;

import java.io.*;

public class ModelSerializer {

    public static void saveModel(Model<?,?> model, String filePath){
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filePath))){
            oos.writeObject(model);
            System.out.println("Model saved to "+filePath);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static Model<?,?> loadModel(String filePath){
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filePath))){
            return (Model<?, ?>) ois.readObject();

        }catch (IOException|ClassNotFoundException e){
            e.printStackTrace();
            return null;
        }
    }
}
