package test.seye.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import seye.repository.PortTableRepository;
import seye.table.PortTable;
import seye.table.TRecord;

class PortTableRepositoryTest {
	@Test
	void test() {
		PortTableRepository rep = new PortTableRepository();
		PortTable p_table = rep.get();
		List<TRecord> records = p_table.getRecord();
		
		for(TRecord rec : records) {
			System.out.println(rec.FIELDS[1]);
		}
	}

}
