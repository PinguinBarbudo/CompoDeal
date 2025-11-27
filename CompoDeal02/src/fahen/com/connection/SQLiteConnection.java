package fahen.com.connection;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLiteConnection {
	/*
	 * Versão 01
	 * 251125
	/*
	private static final String DB_PATH = "jdbc:sqlite:compodeal.db"; // ou caminho absoluto se preferir

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_PATH);
    }
    //fim da versão 01
	*/
	
	private static final String FILE_NAME = "db_path.txt";
	private static final String FILE_DIR = "config";
	
	private static String loadDbPath() {
		File file = new File(FILE_DIR, FILE_NAME);
		try(BufferedReader reader = new BufferedReader(new FileReader(file))){
			return reader.readLine();
		}catch(Exception e) {
			//System.out.println("Erro na leitura do db_path\n" + e.getMessage());
			throw new RuntimeException("Erro na leitura do db_path\n" + e);
		}//end of try/catch
	}//end of loadDbPath
	
	public static Connection connect() throws SQLException {
		String dbPath = loadDbPath();
		return DriverManager.getConnection(dbPath);
	}//end of main constructor
	
}//end of class