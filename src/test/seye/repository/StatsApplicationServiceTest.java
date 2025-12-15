package test.seye.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;

import seye.application.StatsApplicationService;
import seye.repository.CellTableCSVRepository;
import seye.repository.CellTableDrawioRepository;
import seye.repository.GroupDirectoryTableRepository;
import seye.table.CellTable;
import seye.table.TRecord;

class StatsApplicationServiceTest {

	@Test
	void test() {
		StatsApplicationService sas = new StatsApplicationService();
		Map<String,List<String>> _fa = sas.getGroupNetSetMap();
		
		GroupDirectoryTableRepository rep = new GroupDirectoryTableRepository();
		
		CellTableDrawioRepository drep = new CellTableDrawioRepository(rep.getRootDirectory());
		CellTableCSVRepository crep = new CellTableCSVRepository();
		
		CellTable newct = drep.get();
		CellTable oldct = crep.get();
		
		sas.writeAllGroupStats(newct, oldct);
	}
}
