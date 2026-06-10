FROM absolutapps/oracle-12c-ee
#FROM absolutapps/oracle-12c-ee-base
#FROM truevoly/oracle-12c

MAINTAINER Andrea

ENV INIT_MEM_PST 40
ENV SW_ONLY false
ENV TERM dumb

#ADD entrypoint.sh /entrypoint.sh

EXPOSE 1521
EXPOSE 8080
#EXPOSE 5500

#VOLUME ["~/oradata","/u01/app/oracle"]
VOLUME "~/oradata" "/u01/app/oracle"
#VOLUME . /usr/src/app

#sudo docker run --name oracle --privileged -v ~/oradata:/u01/app/oracle -p 8080:8080 -p 1521:1521 absolutapps/oracle-12c-ee

#sudo docker build --tag=oracle .
#sudo docker run -ti oracle

