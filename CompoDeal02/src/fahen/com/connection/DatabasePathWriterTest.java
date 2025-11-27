package fahen.com.connection;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.sql.Connection;

public class DatabasePathWriterTest {
	
	public static void testaConnection() {
		try(Connection conn = SQLiteConnection.connect()){
			if((conn != null) && (!conn.isClosed())) {
				System.out.println("Conexão estabelecida com sucesso!");
			}else {
				System.out.println("Conexão falhou");
			}//end of if/else
		}catch (Exception e) {
			System.out.println("Erro ao conectar: " + e.getMessage());
		}//end of try/catch
	}//end of testaConnection
	
	public static void main(String[] args) {
		String expectedPath = "jdbc:sqlite:test.db";
		new DatabasePathWriter(expectedPath);
		
		File file = new File("config/db_path.txt");
		if(!file.exists()) {
			System.out.println("O arquivo não foi criado!");
			return;
		}
		
		try(BufferedReader reader = new BufferedReader(new FileReader(file))){
			String actualPath = reader.readLine();
			if(expectedPath.equals(actualPath)) {
				System.out.println("Teste DatabasePathWriter passou!");
				testaConnection();
			}else {
				System.out.println("Conteúdo diferente" + actualPath);
			}
		}catch(Exception e) {
			System.out.println("Erro ao ler arquivo: " + e.getMessage());
		}
	}//end of main
}//end of class