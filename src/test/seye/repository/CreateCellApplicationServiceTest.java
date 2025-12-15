package test.seye.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import seye.application.CreateCellApplicationService;

class CreateCellApplicationServiceTest {

	@Test
	void test() {
		CreateCellApplicationService cca = new CreateCellApplicationService();
		cca.main();
	}
}
