# SpringBootTemplate 2.0.0 (Spring Boot 2.7.0 - Spring Cloud 2021.0.4)

Dalla versione di Spring Boot 2.4.0 Zuul Apigateway non è più supportato, e per continuare ad utilizzarlo è stato necessario impostarlo in modalità diretta tramite URL, in quanto non riesce più a risolvere tramite Eureka Server il Service Name.
Inoltre è stato necessario aggiungere una classe di Configuration per risolvere l'errore a runtime: java.lang.NoSuchMethodError: org.springframework.boot.web.servlet.error.ErrorController.getErrorPath()Ljava/lang/String;

Per far girare correttamente i test unitari, bisogna assicurarsi che tutte le entity siano corrette ed il package pulito, in quanto la roba sporca viene presa dai test e visualizza errori strani, tipo il campo mancante USER_ID nella UsersOLD che non doveva essere considerata:
- INSERT INTO USERS - NULL not allowed for column "USER_ID", COLUMN DETAILS.DATA_DAL not found CON spring.jpa.hibernate.ddl-auto = create-drop
