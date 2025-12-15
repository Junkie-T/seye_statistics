package test.seye.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import seye.repository.GroupDirectoryTableRepository;
import seye.table.GroupDirectoryTable;
import seye.table.TRecord;

class GroupDirectoryTableRepositoryTest {

	@Test
	void test() {
		GroupDirectoryTableRepository rep = new GroupDirectoryTableRepository();
		GroupDirectoryTable table = rep.get();
		List<TRecord> records = table.getRecord();
		
		for(TRecord record : records) {
			System.out.println(record.toString());
		}
	}

}
