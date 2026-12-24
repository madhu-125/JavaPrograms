package JdbcMain;

import JdbcDataAccess.JdbcExample;
import Jdbc.Model.StudentData;

public class JdbcMainConnection {

	public static void main(String[] args) {

		JdbcExample jdbc = new JdbcExample();

		StudentData s = new StudentData();

//		s.setStid(5);
//		s.setName("Madhavi");
//		s.setMarks(100);
//		s.setMoblie(7337492377l);
//
//		jdbc.insert(s);
//		jdbc.selectData();
		jdbc.storeprocedure();
	}

}
