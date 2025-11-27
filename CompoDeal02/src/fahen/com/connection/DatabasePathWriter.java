package fahen.com.connection;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;

public class DatabasePathWriter {
	private static final String FILE_NAME = "db_path.txt";
	private static final String FILE_DIR = "config";
	
	public DatabasePathWriter(String dbPath) {
		File dir = new File(FILE_DIR);
		if(!dir.exists()) dir.mkdir();
		
		File file = new File(dir, FILE_NAME);
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))){
			writer.write(dbPath);
		}catch(Exception e) {
			System.out.println("Erro ao criar arquivo de conexão principal\n" + e.getMessage());
		}//end try/catch resourced
	}//end of main constructor
}//end of class