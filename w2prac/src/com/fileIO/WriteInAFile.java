package com.fileIO;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class WriteInAFile {

	public static void main(String[] args) throws IOException {
		FileOutputStream fos = null;
		try {
			// Creates in project folder by default
			fos = new FileOutputStream("testfile.txt");
			String toWrite = "The quick red fox jumped over the lazy dog.";
			fos.write(toWrite.getBytes());
			System.out.println("Content has been written.");
		} catch (FileNotFoundException e) {
			System.out.println("File is not available.");
		} catch (IOException e) {
			System.out.println();
		} finally {
			fos.close();
			System.out.println("File closed.");
		}
		
	}

}
