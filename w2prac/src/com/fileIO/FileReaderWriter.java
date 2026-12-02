package com.fileIO;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileReaderWriter {

	public static void main(String[] args) {
		try (FileWriter fw = new FileWriter("writtenfile.txt");
				FileReader fr = new FileReader("writtenfile.txt");) {
			fw.write("Hello!");
			fw.close();
			// Only one can be working on the file at a time
			int i = fr.read();
			while(i != -1) {
				System.out.print((char) i);
				i = fr.read();
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
