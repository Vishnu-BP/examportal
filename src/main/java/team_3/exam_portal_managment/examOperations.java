package team_3.exam_portal_managment;

import java.sql.SQLException;

public interface examOperations {
	
	
	void addExamDetails() throws ClassNotFoundException, SQLException;
	void getResult() throws ClassNotFoundException, SQLException;
	void search (int exid) throws SQLException, ClassNotFoundException;
	void deleteStd(int exid) throws ClassNotFoundException, SQLException;
	void updateStd() throws ClassNotFoundException, SQLException;

}
