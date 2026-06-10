package my.maven.project.config;

import javax.sql.DataSource;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseBuilder;
import org.springframework.jdbc.datasource.embedded.EmbeddedDatabaseType;

/**
 * VEDERE QUESTO SITO: https://www.mkyong.com/spring-mvc/spring-mvc-form-handling-example/
 * 
 * @author andrea
 *
 */
@Configuration // CON QUESTA ANNOTATION ESEGUE DUE VOLTE I SCRIPT ANDANDO IN SQLEXCEPTION DI CHIAVE PRIMARIA VIOLATA, CON SPRING BOOT NON ACCADE
public class DatasourceConfig {
	
	@Bean
	public DataSource dataSource() {
		EmbeddedDatabaseBuilder builder = new EmbeddedDatabaseBuilder();
		builder
			.setType(EmbeddedDatabaseType.H2)
			.addScript("classpath:schema.sql")
			.addScript("classpath:data.sql")
		;
		return builder.build();
	}

}
