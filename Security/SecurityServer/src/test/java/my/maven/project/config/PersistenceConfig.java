package my.maven.project.config;

import java.sql.SQLException;
import java.util.Properties;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.dao.annotation.PersistenceExceptionTranslationPostProcessor;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.hibernate5.HibernateExceptionTranslator;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.Database;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * PER CONFIGURARE UN DATASOURCE CON HIBERNATE SERVONO LE SEGUENTI DIPENDENZE:
 * 
 * 		<dependency>
 *			<groupId>javax.persistence</groupId>
 *			<artifactId>javax.persistence-api</artifactId>
 *			<version>2.2</version>
 * 			<scope>compile</scope> OK, ANCHE SENZA
 * 			<scope>provided</scope> java.lang.ClassNotFoundException: javax.persistence.EntityManagerFactory
 *		</dependency>
 *		
 *		<dependency>
 *		    <groupId>org.hibernate</groupId>
 *		    <artifactId>hibernate-core</artifactId>
 *		    <version>${hibernate.version}</version>
 * 			<scope>compile o runtime</scope> OK, ANCHE SENZA
 * 			<scope>provided</scope> java.lang.ClassNotFoundException: org.hibernate.HibernateException
 *		</dependency>
 *		
 * @author andrea
 *
 */
@Configuration
@EnableJpaRepositories(basePackages = "my.maven.project.repository")
@EnableTransactionManagement
public class PersistenceConfig  {
	
	@Autowired
	private DataSource dataSource;

    @Bean
    public Properties hibernateProperties() {
        Properties hibernateProp = new Properties();
        hibernateProp.put("hibernate.transaction.factory_class", "org.hibernate.transaction.JTATransactionFactory");
//        hibernateProp.put("hibernate.transaction.jta.platform", "org.hibernate.service.jta.platform.internal.WeblogicJtaPlatform");
        // required by Hibernate 5
//        hibernateProp.put("hibernate.transaction.coordinator_class", "jta");
        hibernateProp.put("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
        // this will work only if users/schemas are created first, // use ddl.sql script for this
        hibernateProp.put("hibernate.hbm2ddl.auto", "create"/*"create-drop"*/); //non serve per weblogic
        hibernateProp.put("spring.jpa.hibernate.ddl-auto", "create"/*"create-drop"*/);
//        hibernateProp.put("hibernate.show_sql", true);
//        hibernateProp.put("hibernate.format_sql", true);
//        hibernateProp.put("hibernate.use_sql_comments", true);
        hibernateProp.put("hibernate.max_fetch_depth", 3);
        hibernateProp.put("hibernate.jdbc.batch_size", 10);
        hibernateProp.put("hibernate.jdbc.fetch_size", 50);

//hibernateProp.put("spring.jpa.show_sql", true);
//hibernateProp.put("spring.jpa.properties.hibernate.format_sql", true);

        return hibernateProp;
    }

    @Bean
    public EntityManagerFactory entityManagerFactory() throws SQLException {
    			
		HibernateJpaVendorAdapter vendorAdapter = new HibernateJpaVendorAdapter();
		vendorAdapter.setDatabase(Database.H2);
		vendorAdapter.setGenerateDdl(true); // GENERA ED ESEGUE GLI SCRIPT DI CREAZIONE DATABASE
		vendorAdapter.setShowSql(true);		
		vendorAdapter.setPrepareConnection(true);
		
        LocalContainerEntityManagerFactoryBean factoryBean = new LocalContainerEntityManagerFactoryBean();
        factoryBean.setPackagesToScan("my.maven.project.entity");
        factoryBean.setDataSource(dataSource);
        factoryBean.setJpaVendorAdapter( vendorAdapter );
        factoryBean.setJpaProperties(hibernateProperties());
        factoryBean.setPersistenceUnitName("emf");
        factoryBean.afterPropertiesSet();

        return factoryBean.getObject();
    }

    @Bean
    public PlatformTransactionManager transactionManager() throws SQLException {
        return new JpaTransactionManager(entityManagerFactory());
    }
    
	@Bean
	public EntityManager entityManager(EntityManagerFactory entityManagerFactory) {
		return entityManagerFactory.createEntityManager();
	}
    
	@Bean
	public HibernateExceptionTranslator hibernateExceptionTranslator() {
		return new HibernateExceptionTranslator();
	}

    @Bean
    public PersistenceExceptionTranslationPostProcessor exceptionTranslation(){
        return new PersistenceExceptionTranslationPostProcessor();
    }

}
