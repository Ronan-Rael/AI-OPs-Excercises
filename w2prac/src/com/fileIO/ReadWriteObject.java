package com.fileIO;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class ReadWriteObject {

	public static void main(String[] args) {
		Employee e1 = new Employee(001, "Marisa", 300000);
		Employee e2 = null;
		
		try (FileOutputStream fos = new FileOutputStream("emp.txt"); 
				ObjectOutputStream oos = new ObjectOutputStream(fos);
				FileInputStream fis = new FileInputStream("emp.txt");
				ObjectInputStream ois = new ObjectInputStream(fis);) {
			// Code for writing
			oos.writeObject(e1);
			
			// Code for reading
			e2 = (Employee) ois.readObject();
			System.out.println(e2);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
