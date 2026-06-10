#!/bin/bash
#
# Script di test su Collaudo MDM
#
# Author:       Andrea Zaccanti

#CURL_OPTS='-s -i -LOk -f --location -o /dev/null -w "%{http_code}\n"'
#CURL_OPTS='-k -s -i -o test/ -w "%{http_code}\n"'
CURL_OPTS='-k -w "%{http_code}\n"'
#CURL_OPTS='-s -o /dev/null -w "%{http_code}\n"' # SOLO HTTP STATUS, NO RESPONSE
# -k: Allows to make insecure connections, that is curl does not verify the certificate ( Anomalia: (60) SSL certificate problem ) - UGUARE ALL'OPZIONE --insecure
# -u: -u username:username
# -I: to get http headers to find http status code
# -i, --include : Include protocol headers in the output (H/F) : % Total    % Received % Xferd  Average Speed   Time    Time     Time  Current Dload  Upload   Total   Spent    Left  Speed
# -D- : To get both (header and body) es: curl -sSD/dev/stderr http://localhost:1231/foo | jq .
# -D/dev/stderr : But as jq doesn't expect a HTTP header, the trick is to print headers to stderr using -D/dev/stderr
# -o - :  to use - for the output to get the output to stdout.
# -o /dev/null -s -w "%{http_code}\n" : To get the response with just the http return code
# --cacert: --cacert /etc/ssl/certs/ca-certificates.crt
# --verbose, -v : some additional info 
# -sS (--silent, --show-errors) : to suppress the progress meter (because we write to a pipe).
# -s -o response.txt -w "%{http_code}" : You can print the HTTP status code to std out and write the contents to another file
# curl -s -i https://www.google.com | head -1 : to get the status-code, with head -2 give the time as well
# curl -sSi $URL | head -2 | tr -d '\r' | tr '\n' ' '; echo; will make it a one-liner output.
# -w, --write-out : send code to stderr - will get the comma separated body and status; you can split them to get them out.
# -o -I -L -s -w "%{http_code}" : to print the status code without any other output. Additionally, it will only perform a HEAD request and follow the redirection (respectively -I and -L)
# curl -X GET -w "%{stderr}{\"status\": \"%{http_code}\", \"body\":\"%{stdout}\"}"  -s -o - “https://github.com” 2>&1
# sh -c '[ $(curl -o -I -L -s -w "%{http_code}" http://localhost) -eq 200 ]'
# curl -kv https://www.example.org 2>&1 | grep -i 'HTTP/1.1 ' | awk '{print $3}'| sed -e 's/^[ \t]*//'
#2>&1: error is stored in output for parsing
#grep: filter the response code line from output
#awk: filters out the response code from response code line
#sed: removes any leading white spaces

# --silent: Don't show progress bar when using pipe
# head -n 1: Only show the first line
# -F' ': separate text by columns using separator space
# '{print $2}': show the second column
# curl -Uri 'google.com' | select-object StatusCode

#Note that without the -f flag, curl won't return non-zero error codes when the server returns an abnormal HTTP response code i.e. >=400, and with the -f flag, server output is suppresses on error, making use of this flag for error-detection and processing unattractive.
# curl -f http://localhost:1234/foo || exit 1

#    code=0
    # Run curl in a separate command, capturing output of -w "%{http_code}" into statuscode
    # and sending the content to a file with -o >(cat >/tmp/curl_body)
#    statuscode=$(curl -w "%{http_code}" \
#        -o >(cat >/tmp/curl_body) \
#        "$@"
#    ) || code="$?"
#
#    body="$(cat /tmp/curl_body)"
#    echo "statuscode : $statuscode"
#    echo "exitcode : $code"
#    echo "body : $body"

#URL=http://192.168.49.2 # PER TEST MINIKUBE
URL=http://172.22.0.12 # PER TEST DOCKER
#URL=http://127.0.0.1 # PER TEST DEV

#PORT=30000 # PER TEST MINIKUBE
PORT=8080 # PER TEST DOCKER
#PORT=8082 # PER TEST DEV

CONTEXT='/TemplateAPI' # PER TEST DOCKER E MINIKUBE
#CONTEXT='' # PER TEST DEV

echo 'Richiesta token:'

#ACCESS_TOKEN=$(curl -k -L -X POST --user 'system:system' -d 'grant_type=password&username=andrea.zaccanti@linearsystem.it&password=user1' http://192.168.49.2:8081/security-server/oauth/token | jq -r '.access_token') # PER TEST MINIKUBE DIRECT TO SECURITY
ACCESS_TOKEN=$(curl -k -L -X POST --user 'system:system' -d 'grant_type=password&username=andrea.zaccanti@linearsystem.it&password=user1' ${URL}:${PORT}/SecurityAPI/security-server/oauth/token | jq -r '.access_token') # PER TEST MINIKUBE APIGATEWAY TO SECURITY

#ACCESS_TOKEN=$(curl -k -L -X POST -d 'grant_type=password&client_id=mdm-dashboard-col&username=admintest&password=test' https://104.196.36.251:8443/auth/realms/linearsystem/protocol/openid-connect/token | jq -r '.access_token') # PER TEST REMOTO KEYCLOCK
#ACCESS_TOKEN=$(curl -k -L -X POST -d 'grant_type=password&client_id=mdm-dashboard-col&username=admintest&password=test' http://10.142.0.2:8180/auth/realms/linearsystem/protocol/openid-connect/token | jq -r '.access_token') # PER TEST LOCALHOST KEYCLOCK
#ACCESS_TOKEN=$(curl -k -L -X POST --user 'fooClientIdPassword:secret' -d 'grant_type=password&username=user1&password=user1' http://172.22.0.15:8081/spring-security-oauth-server/oauth/token | jq -r '.access_token') # PER TEST DOCKER DIRECT TO SECURITY
##ACCESS_TOKEN=$(curl -k -L -X POST --user 'fooClientIdPassword:secret' -d 'grant_type=password&username=andrea.zaccanti@linearsystem.it&password=user1' http://127.0.0.1:8081/spring-security-oauth-server/oauth/token | jq -r '.access_token') # PER TEST DOCKER DIRECT TO SECURITY
#ACCESS_TOKEN=$(curl -k -L -X POST --user 'fooClientIdPassword:secret' -d 'grant_type=password&username=user1&password=user1' ${URL}:8080/SecurityAPI/spring-security-oauth-server/oauth/token | jq -r '.access_token') # PER TEST DOCKER APIGATEWAY TO SECURITY ( grant_type=password OK, grant_type=client_credentials OK, grant_type=authorization_code NOK, grant_type=refresh_token NOK )

echo 'TOKEN: '$ACCESS_TOKEN

#CURL_HEADER="-H 'Authorization: Bearer ${ACCESS_TOKEN}' -H 'Accept: */*' -H 'Content-Type: application/json'"
CURL_HEADER="-H 'Authorization: Bearer ${ACCESS_TOKEN}' -H 'Accept: application/json' -H 'Content-Type: application/json'"

CURL_HEADER_UPLOAD_FORMDATA="-H 'Authorization: Bearer ${ACCESS_TOKEN}' -H 'accept: */*' -H 'Content-Type: multipart/form-data'"
CURL_HEADER_UPLOAD_STREAM="-H 'Authorization: Bearer ${ACCESS_TOKEN}' -H 'accept: */*' -H 'Content-Type: application/octet-stream'"

echo 'Test to '$URL

echo '**************************** TEST SPRINGBOOT - TEMPLATE ******************************************'
#CON -d '{\"id\":1}' ANZICHE -F 'id=1': You can only select one HTTP request method! You asked for both POST Warning: (-d, --data) and multipart formpost (-F, --form)
#echo 'SLEEP 20'; /bin/sleep 20;

echo -n 'FIND ALL '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/template/findAllUsers" # 200 OK

echo -n 'FIND ALL '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:8082/Template/template/findAllUsers" # 200 OK

echo -n 'FIND ALL '200-; sh -c "curl ${CURL_OPTS} -u 'admin:admin' -X GET ${URL}:8082/Template/template/findAllUsers" # 200 OK

#echo 'SLEEP 20'; /bin/sleep 20;

echo -n 'FIND ALL PAGINATA NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findAllUsersPaginated" # 400 OK
echo -n 'FIND ALL PAGINATA NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findAllUsersPaginated -d '{}' " # 400 OK
echo -n 'FIND ALL PAGINATA NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findAllUsersPaginated -d '{\"page_size\": 5}' " # 400 OK
echo -n 'FIND ALL PAGINATA NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findAllUsersPaginated -d '{\"from_value\": 0}' " # 400 OK
echo -n 'FIND ALL PAGINATA '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findAllUsersPaginated -d '{\"from_value\": 0,\"page_size\": 5}' " # 200 OK

echo -n 'FIND BY ID NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/template/findUserById" # 400 OK
echo -n 'FIND BY ID NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/template/findUserById -d '{}'" # 400 OK
echo -n 'FIND BY ID 123 '404-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/template/findUserById -d '{\"user_id\":123}'" # 404 OK
echo -n 'FIND BY ID 1 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/template/findUserById -d '{\"user_id\":1}'" # 200 OK

echo -n 'FIND BY ID FALLBACK NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUserByIdFallback" # 400 OK
echo -n 'FIND BY ID FALLBACK NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUserByIdFallback -d '{}'" # 400 OK
echo -n 'FIND BY ID FALLBACK 123 '404-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUserByIdFallback -d '{\"user_id\":123}'" # 404 OK
echo -n 'FIND BY ID FALLBACK 1 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUserByIdFallback -d '{\"user_id\":1}'" # 200 OK

echo -n 'FIND BY USR/PWD NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByUsernameAndPassword" # 400 OK
echo -n 'FIND BY USR/PWD NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByUsernameAndPassword -d '{}'" # 400 OK
echo -n 'FIND BY USR/PWD 1 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByUsernameAndPassword -d '{\"username\":\"123\"}'"
echo -n 'FIND BY USR/PWD 2 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByUsernameAndPassword -d '{\"password\":\"123\"}'"
echo -n 'FIND BY USR/PWD 3 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByUsernameAndPassword -d '{\"username\":\"Pippo\"}'"
echo -n 'FIND BY USR/PWD 4 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByUsernameAndPassword -d '{\"password\":\"Pluto\"}'"
echo -n 'FIND BY USR/PWD 5 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByUsernameAndPassword -d '{\"username\":\"123\", \"password\":\"123\"}'"
echo -n 'FIND BY USR/PWD 6 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByUsernameAndPassword -d '{\"username\":\"Pippo\", \"password\":\"Pluto\"}'"
echo -n 'FIND BY USR/PWD 7 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByUsernameAndPassword -d '{\"username\":\"\", \"password\":\"\"}'"

echo -n 'FIND BY FILTER NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByFilter" # 400 OK
echo -n 'FIND BY FILTER NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByFilter -d '{}'" # 400 OK
echo -n 'FIND BY FILTER 1 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByFilter -d '{\"expression\":\"Pippo\"}'" # 200 OK
echo -n 'FIND BY FILTER 2 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByFilter -d '{\"expression\":\"Pluto\"}'" # 200 OK
echo -n 'FIND BY FILTER 3 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByFilter -d '{\"expression\":\"Pip\"}'" # 200 OK
echo -n 'FIND BY FILTER 4 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByFilter -d '{\"expression\":\"Plu\"}'" # 200 OK
echo -n 'FIND BY FILTER 5 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByFilter -d '{\"expression\":\"po\"}'" # 200 OK
echo -n 'FIND BY FILTER 6 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByFilter -d '{\"expression\":\"to\"}'" # 200 OK
echo -n 'FIND BY FILTER 7 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByFilter -d '{\"expression\":\"123\"}'" # 200 OK
echo -n 'FIND BY FILTER 8 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/findUsersByFilter -d '{\"expression\":\"\"}'" # 200 OK

echo -n 'CREATE NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser" # 400 OK
echo -n 'CREATE NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{}'" # 400 OK
echo -n 'CREATE NOK 1 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 400 OK
echo -n 'CREATE NOK 2 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 400 OK
echo -n 'CREATE NOK 3 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 400 OK
echo -n 'CREATE NOK 4 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 400 OK
echo -n 'CREATE NOK 5 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1}'" # 400 OK
echo -n 'CREATE NOK 6 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{}}'" # 400 OK
echo -n 'CREATE NOK 7 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 400 OK
echo -n 'CREATE NOK 8 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 400 OK
echo -n 'CREATE NOK 9 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 400 OK
echo -n 'CREATE NOK 10 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 400 OK
echo -n 'CREATE NOK 11 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 400 OK
echo -n 'CREATE NOK 12 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 400 OK
echo -n 'CREATE NOK 13 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 400 OK
echo -n 'CREATE NOK 14 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"email\":\"qwerty@asdfgh.com\"}}'" # 400 OK
echo -n 'CREATE NOK 15 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\"}}'" # 400 OK
echo -n 'CREATE NOK 16 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"email\"}}'" # 400 OK
echo -n 'CREATE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 200 OK

echo -n 'CREATE DUPLEX '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUser -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 200 OK RECORD DUPLICATO

echo -n 'CREATE USER TO APPROVAZIONI '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/createUserToApprovazioni -d '{\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 200 OK

#echo -n 'FIND ALL APPROVAZIONI '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}/ApprovazioniAPI/Approvazioni/approvazioni/findAllApprovazioni" # 200 OK

echo -n 'FIND APPROVAZIONE BY ID '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}/ApprovazioniAPI/Approvazioni/approvazioni/findApprovazioneById -d '{\"id\":1, \"status\":\"DONE\"}'" # 200 OK

echo -n 'CONFERMA APPROVAZIONE BY ID DONE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}/ApprovazioniAPI/Approvazioni/approvazioni/confermaApprovazione -d '{\"id\":1, \"status\":\"DONE\"}'" # 200 OK DELETE APPLICAZIONE

echo -n 'CONFERMA APPROVAZIONE BY ID DONE TO TEMPLATE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -XPOST http://172.22.0.18:8082/Template/template/createUserPostApprovazioneReserved -d '{\"id\":1,\"username\":\"Pippo\",\"password\":\"Pluto\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"Pippo\",\"cognome\":\"Pippo\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'"

echo -n 'UPDATE NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Template/template/updateUser" # 400 OK
echo -n 'UPDATE NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Template/template/updateUser -d '{}'" # 400 OK
echo -n 'UPDATE NO ID '404-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Template/template/updateUser -d '{\"user_id\":123,\"username\":\"PippoUPD\",\"password\":\"PlutoUPD\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"PippoUPD\",\"cognome\":\"PippoUPD\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 404 OK
echo -n 'UPDATE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Template/template/updateUser -d '{\"user_id\":1,\"username\":\"PippoUPD\",\"password\":\"PlutoUPD\",\"enable\":true,\"group_id\":1,\"details\":{\"nome\":\"PippoUPD\",\"cognome\":\"PippoUPD\",\"data_nascita\":\"2022-10-30T14:46:26.923Z\",\"eta\":30,\"sesso\":\"M\",\"cf\":\"ZCCNDR75D04H501V\",\"indirizzo\":\"Indirizzo di Pippo, 10\",\"numero_telefono\":\"0123456789\",\"email\":\"qwerty@asdfgh.com\"}}'" # 200 OK

#echo 'SLEEP 20'; /bin/sleep 20;

echo -n 'DELETE NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X DELETE ${URL}:${PORT}${CONTEXT}/Template/template/deleteUser" # 400 OK
echo -n 'DELETE NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X DELETE ${URL}:${PORT}${CONTEXT}/Template/template/deleteUser -d '{}'" # 400 OK
echo -n 'DELETE NOK ID '404-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X DELETE ${URL}:${PORT}${CONTEXT}/Template/template/deleteUser -d '{\"user_id\":123}'" # 404 OK
echo -n 'DELETE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X DELETE ${URL}:${PORT}${CONTEXT}/Template/template/deleteUser -d '{\"user_id\":3}'" # 200 OK

echo -n 'CALL PROCEDURE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/template/callProcedure" # 200 OK

echo -n 'UPLOAD FILE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER_UPLOAD_FORMDATA} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/uploadFile --form 'file=@/media/veracrypt1/workspaceJ2EE/Spring/SpringBootTemplate/file/firma.jpg'"
echo -n 'UPLOAD MULTI FILE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER_UPLOAD_FORMDATA} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/uploadMultiFile -F 'files=@/media/veracrypt1/workspaceJ2EE/Spring/SpringBootTemplate/file/firma.jpg'  -F 'files=@/media/veracrypt1/workspaceJ2EE/Spring/SpringBootTemplate/file/Handclap9.mp4'"
echo -n 'DOWNLOAD FILE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/downloadFileByFilename -d '{\"filename\":\"/media/veracrypt1/workspaceJ2EE/Spring/SpringBootTemplate/file/firma.jpg\"}' --output firma.jpg " # Warning: Binary output can mess up your terminal. Use "--output -" to tell
echo -n 'DOWNLOAD FILE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/template/downloadData --output firma2.jpg "

echo -n 'EXPORT USER NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/exportUser"
echo -n 'EXPORT USER NOK '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/exportUser -d '{}'"
echo -n 'EXPORT USER 123 '404-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/exportUser -d '{\"user_id\": 123}'"
echo -n 'EXPORT USER '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/exportUser -d '{\"user_id\": 1}' --output userExported.json"

echo -n 'IMPORT USER '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER_UPLOAD_FORMDATA} -X POST ${URL}:${PORT}${CONTEXT}/Template/template/importUser -F 'file=@userExported.json'"

echo -n 'FIND BY ENABLE /Template/rest '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/rest" # 200 OK
echo -n 'FIND ALL /Template/rest/groups '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/rest/groups" # 200 OK
echo -n 'FIND ALL ORD /Template/rest/groups?page=0&size=5&sort=code,desc '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/rest/groups?sort=code,desc" # 200 OK MA TUTTI E 3 I CRITERI SFORMATTA L'OUTPUT
echo -n 'FIND BY ID /Template/rest/groups/1 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/rest/groups/1" # 200 OK
echo -n 'FIND BY ID /Template/rest/groups/2 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/rest/groups/2" # 200 OK

echo -n 'FIND CUSTOM /Template/rest/groups/search '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/rest/groups/search" # 200 OK
echo -n 'FIND BY ENABLE /Template/rest/groups/search/findByEnable '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/rest/groups/search/findByEnable" # 200 OK
echo -n 'FIND BY ENABLE /Template/rest/groups/search/findByEnable?enable=1 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/rest/groups/search/findByEnable?enable=1" # 200 OK
echo -n 'FIND BY ENABLE /Template/rest/groups/search/findByEnable?enable=0 '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/rest/groups/search/findByEnable?enable=0" # 200 OK
echo -n 'FIND BY ENABLE /Template/rest/groups/search/findByEnable?enable=true '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Template/rest/groups/search/findByEnable?enable=true" # 200 OK

#echo -n 'MODIFY POST /Template/rest/groups/ '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/rest/groups -d '{\"id\": 1, \"code\": 1, \"description\": \"Group Desc\", \"enable\": false, \"role\": { \"id\": 1, \"code\": 1, \"description\": \"Role Desc\", \"enable\": false, \"grants\": [{ \"id\": 1, \"code\": 1, \"description\": \"Grant Desc\", \"enable\": false }] }}'" # 200 OK

echo -n 'MODIFY POST /Template/rest/groups/ '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Template/rest/groups -d '{\"code\": 3, \"description\": \"Group Desc3\", \"enable\": true}'" # 200 OK

echo -n 'MODIFY PUT /Template/rest/groups/ '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Template/rest/groups/2 -d '{\"code\": 2, \"description\": \"Group Desc2\", \"enable\": false}'" # 200 OK

echo -n 'MODIFY DELETE /Template/rest/groups/ '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X DELETE ${URL}:${PORT}${CONTEXT}/Template/rest/groups/3" # 200 OK

#curl -v -X GET -H "Content-type:application/json" -H "Authorization: Bearer xxxx" --data '{"userId":"1"}' http://localhost:8080/DME_Template/template/findUserByIdFallback

#echo '******************************************************************************'


#curl -X POST --user 'fooClientIdPassword:secret' -d 'grant_type=password&username=user1&password=user1' http://localhost:8081/spring-security-oauth-server/oauth/token
#curl -X POST --user 'fooClientIdPassword:secret' -d 'grant_type=authorization_code&username=user1&password=user1' http://localhost:8081/spring-security-oauth-server/oauth/token
#curl -X POST --user 'fooClientIdPassword:secret' -d 'grant_type=refresh_token&username=user1&password=user1' http://localhost:8081/spring-security-oauth-server/oauth/token
#curl -X POST --user 'fooClientIdPassword:secret' -d 'grant_type=client_credentials&username=user1&password=user1' http://localhost:8081/spring-security-oauth-server/oauth/token

#curl -X POST --user 'system:system' -d 'grant_type=password&username=user1&password=user1' http://localhost:8081/spring-security-oauth-server/oauth/token

#curl -X POST --user 'fooClientIdPassword:secret' -d "code=jUXPwY&grant_type=authorization_code&redirect_uri=http%3A%2F%2Flocalhost%3A8081%2Flogin&scope=read" -H "content-type: application/x-www-form-urlencoded" http://localhost:8081/spring-security-oauth-server/oauth/token
#curl -X POST --user 'fooClientIdPassword:secret' -d "code=jUXPwY&grant_type=authorization_code&redirect_uri=http://localhost:8081/login&scope=read" -H "content-type: application/x-www-form-urlencoded" http://localhost:8081/spring-security-oauth-server/oauth/token


#curl -i -H "Accept: application/json" -H "Authorization: Bearer 5b620ebf-b995-4f6e-85ac-a5c0c3bc43b5" -X GET http://localhost:8081/spring-security-oauth-server/user/me
#curl -i -H "Accept: application/json" -X GET http://localhost:8081/spring-security-oauth-server/user/me
#curl -i -H "Accept: application/json" -H "Authorization: Bearer " -X GET http://localhost:8081/spring-security-oauth-server/api/user/me

#curl -i -H "Accept: application/json" -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyX25hbWUiOiJ1c2VyMSIsInNjb3BlIjpbImZvbyIsInJlYWQiLCJ3cml0ZSJdLCJvcmdhbml6YXRpb24iOiJ1c2VyMXFOdlEiLCJleHAiOjE1ODk1NDQ0NjYsImF1dGhvcml0aWVzIjpbIlJPTEVfVVNFUiJdLCJqdGkiOiI1NzI2M2EzZC1mOTFiLTQyYjMtODVmOS1iNjBlYWI5ZmNhNzYiLCJjbGllbnRfaWQiOiJmb29DbGllbnRJZFBhc3N3b3JkIn0.NrnozT_N1zXuG6V-bGsQsd4KIdqHDGbluLO6xiaGq-I" -X GET http://localhost:8081/spring-security-oauth-server/user/me
#curl -i -H "Accept: application/json" -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyX25hbWUiOiJ1c2VyMSIsInNjb3BlIjpbImZvbyIsInJlYWQiLCJ3cml0ZSJdLCJvcmdhbml6YXRpb24iOiJ1c2VyMXFOdlEiLCJleHAiOjE1ODk1NDQ0NjYsImF1dGhvcml0aWVzIjpbIlJPTEVfVVNFUiJdLCJqdGkiOiI1NzI2M2EzZC1mOTFiLTQyYjMtODVmOS1iNjBlYWI5ZmNhNzYiLCJjbGllbnRfaWQiOiJmb29DbGllbnRJZFBhc3N3b3JkIn0.NrnozT_N1zXuG6V-bGsQsd4KIdqHDGbluLO6xiaGq-I" -X GET http://localhost:8081/spring-security-oauth-server/users/extra
#curl -i -H "Accept: application/json" -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJ1c2VyX25hbWUiOiJ1c2VyMSIsInNjb3BlIjpbImZvbyIsInJlYWQiLCJ3cml0ZSJdLCJvcmdhbml6YXRpb24iOiJ1c2VyMXdHb1MiLCJhdGkiOiJlZjU0OGVhNy04Yjk4LTRkYTktODg1Yy02MWRhZDhkZjdlZmMiLCJleHAiOjE1OTE5NjY3NDgsImF1dGhvcml0aWVzIjpbIlJPTEVfVVNFUiJdLCJqdGkiOiJhNzFmMzNhNS0zZTRmLTQ0MDEtYjdjYS0xOGMzMmU4MDU0NGEiLCJjbGllbnRfaWQiOiJmb29DbGllbnRJZFBhc3N3b3JkIn0.a9klgW1b4d7eP2sCmsKUeDAwjlUXWd81mDPzBjpnQDY" -X GET http://localhost:8081/spring-security-oauth-server/user/me
#curl -i -H "Accept: application/json" -H "Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJhdWQiOlsib2F1dGgyLXJlc291cmNlIl0sInVzZXJfbmFtZSI6InVzZXIxIiwic2NvcGUiOlsicmVhZCJdLCJvcmdhbml6YXRpb24iOiJ1c2VyMXllZGciLCJleHAiOjE1ODk1NTcwOTEsImF1dGhvcml0aWVzIjpbIlJPTEVfVVNFUiJdLCJqdGkiOiI3Nzc0Mjg3OC1kMmViLTRiYTctYmQyOS04ZTY3MGI3MzhkMzgiLCJjbGllbnRfaWQiOiJmb29DbGllbnRJZFBhc3N3b3JkIn0.-mous229PmWjek9Rd-vl2aHHzJt47zXHOI7hv903VIA" -X GET http://localhost:8081/spring-security-oauth-server/api/user/me
