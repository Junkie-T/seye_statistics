package test.seye.table;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import seye.table.CellTable;
import seye.table.TRecord;

class CellTableTest {
	String[] arr(String setid,String netid,String cellid,String value) {
		String [] fields = new String[4];
		fields[0] = setid;
		fields[1] = netid;
		fields[2] = cellid;
		fields[3] = value;
		return fields;
		
	}
	
	@Test
	void test() {
		ArrayList<TRecord> a = new ArrayList<>();
		a.add(new TRecord(arr("setid","X","A","1")));
		a.add(new TRecord(arr("setid","X","B","1")));
		a.add(new TRecord(arr("setid","X","C","1")));
		a.add(new TRecord(arr("setid","Y","D","1")));
		a.add(new TRecord(arr("setid","Y","E","1")));
		CellTable table_a = new CellTable(a);
		
		ArrayList<TRecord> b = new ArrayList<>();
		b.add(new TRecord(arr("setid","X","A","1")));
		b.add(new TRecord(arr("setid","X","B","1")));
		b.add(new TRecord(arr("setid","X","C","1")));
		b.add(new TRecord(arr("setid","Z","F","1")));
		b.add(new TRecord(arr("setid","Z","G","1")));
		CellTable table_b = new CellTable(b);
		
		CellTable newcell_table = table_a.getUpdatedCell(table_b);
		newcell_table.show();
	}
	
	@Test
	void test3() {
		ArrayList<TRecord> a = new ArrayList<>();
		a.add(new TRecord(arr("set1","X","A","1")));
		a.add(new TRecord(arr("set1","X","B","1")));
		a.add(new TRecord(arr("set1","X","C","1")));
		a.add(new TRecord(arr("set1","Y","D","1")));
		a.add(new TRecord(arr("set2","D","E","1")));
		a.add(new TRecord(arr("set3","D","D","1")));
		a.add(new TRecord(arr("set3","D","E","1")));
		CellTable table_a = new CellTable(a);
		
		ArrayList<String> xxx = new ArrayList<>();
		xxx.add("set1");
		xxx.add("set3");
		
		
		CellTable newcell_table = table_a.selectByNetgraphSetID(xxx);
		newcell_table.show();
	}
	
	@Test
	void test4() {
		ArrayList<TRecord> a = new ArrayList<>();
		a.add(new TRecord(arr("set1","X","A","1")));
		a.add(new TRecord(arr("set1","X","B","1")));
		a.add(new TRecord(arr("set1","X","C","1")));
		a.add(new TRecord(arr("set1","Y","D","1")));
		a.add(new TRecord(arr("set2","D","E","1")));
		a.add(new TRecord(arr("set3","D","D","1")));
		a.add(new TRecord(arr("set3","D","E","1")));
		CellTable table_a = new CellTable(a);
		
		ArrayList<TRecord> b = new ArrayList<>();
		b.add(new TRecord(arr("setid","X","A","1")));
		b.add(new TRecord(arr("setid","X","B","1")));
		b.add(new TRecord(arr("setid","X","C","1")));
		b.add(new TRecord(arr("setid","Z","F","1")));
		b.add(new TRecord(arr("setid","Z","G","1")));
		CellTable table_b = new CellTable(b);
		
		
		System.out.println(table_a.amountOfIncreasedCell(table_b));
	}
}
