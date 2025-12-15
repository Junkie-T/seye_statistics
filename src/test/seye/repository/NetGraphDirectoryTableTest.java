package test.seye.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import seye.repository.NetGraphDirectoryTableRepository;
import seye.table.NetGraphDirectoryTable;
import seye.table.TRecord;

class NetGraphDirectoryTableTest {
	@Test
	void test() {
		NetGraphDirectoryTableRepository rep = new NetGraphDirectoryTableRepository();
		NetGraphDirectoryTable table = rep.get();
		
		List<TRecord> records = table.getRecord();
		for(TRecord record : records) {
			System.out.println(record.toString());
		}
	}

}
