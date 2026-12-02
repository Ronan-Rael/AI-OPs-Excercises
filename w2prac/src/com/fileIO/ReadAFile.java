package com.fileIO;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class ReadAFile {
	public static void main() throws IOException {
		try (FileInputStream fis = new FileInputStream("testfile.txt");
				BufferedInputStream bis = new BufferedInputStream(fis);) {
			while(bis.available() > 0) {
				System.out.print((char) bis.read());
			}
		} catch (FileNotFoundException e) {
			System.out.println("File not found");
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
}
