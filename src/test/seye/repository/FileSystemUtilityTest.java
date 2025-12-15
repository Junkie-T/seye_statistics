package test.seye.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

import seye.repository.FileSystemUtility;

class FileSystemUtilityTest {

	@Test
	void testFindChildDirectories() {
		File file = new File("C:\\development\\seye_test");
		List<File> childfiles = FileSystemUtility.findChildDirectories(file);
		
		Set<File> set = new HashSet<>(childfiles);
		
		Set<File> set2= new HashSet<>();
		set2.add(new File("C:\\\\development\\\\seye_test\\\\A"));
		set2.add(new File("C:\\\\development\\\\seye_test\\\\B"));
		set2.add(new File("C:\\\\development\\\\seye_test\\\\A\\\\C"));
		
		assertTrue(set.equals(set2),"OK!");
	}
	
	@Test
	void testFindFilesWithEx() {
		File file = new File("C:\\development\\seye_test");
		List<File> childfiles = FileSystemUtility.findFilesWithEx(file, "txt");
		
		Set<File> set = new HashSet<>(childfiles);
		
		Set<File> set2= new HashSet<>();
		set2.add(new File("C:\\\\development\\\\seye_test\\\\a.txt"));
		set2.add(new File("C:\\\\development\\\\seye_test\\\\b.txt"));
		
		assertTrue(set.equals(set2),"OK!");
	}
	
	@Test
	void testFindFilesRecursivelyWithEx() {
		File file = new File("C:\\development\\seye_test");
		List<File> childfiles = FileSystemUtility.findFilesRecursivelyWithEx(file, "txt");
		
		Set<File> set = new HashSet<>(childfiles);
		
		Set<File> set2= new HashSet<>();
		set2.add(new File("C:\\\\development\\\\seye_test\\\\a.txt"));
		set2.add(new File("C:\\\\development\\\\seye_test\\\\b.txt"));
		set2.add(new File("C:\\\\development\\\\seye_test\\\\A\\\\C\\\\c.txt"));
		
		assertTrue(set.equals(set2),"OK!");
	}
	
}
