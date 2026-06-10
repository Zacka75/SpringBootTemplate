#!/bin/bash
#
# Script di test su Collaudo MDM
#
# Author:       Andrea Zaccanti

#CURL_OPTS='-s -i -LOk -f --location -o /dev/null -w "%{http_code}\n"'
#CURL_OPTS='-k -s -i -o test/ -w "%{http_code}\n"'
CURL_OPTS='-k -w "%{http_code}\n"'
# -k: Allows to make insecure connections, that is curl does not verify the certificate ( Anomalia: (60) SSL certificate problem )
# -u: -u username:username
# -I: to get http headers to find http status code
# -i, --include : Include protocol headers in the output (H/F)
# --silent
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


#curl -k -X POST http://127.0.0.1:8087/configurazioni/findDevicesByIdList -d '{"applicazioniId":[0],"clusterId":0,"configurazioneId":0,"dispositiviId":["1234520"]}' -H 'Authorization: Bearer eyJhbGciOiJSUzI1NiIsInR5cCIgOiAiSldUIiwia2lkIiA6ICJaMFBFOWpvV3pUcWhtUTU2aVlKeVhnS0MxT1JoWTdDMWU4U190M09URk53In0.eyJleHAiOjE2NDkxNjcyMjYsImlhdCI6MTY0OTE2NjkyNiwianRpIjoiYTU0NThlNDUtMTAwZi00Y2M4LWJhZTctNWM2YWYzODgwNzA1IiwiaXNzIjoiaHR0cDovLzEwLjE0Mi4wLjI6ODE4MC9hdXRoL3JlYWxtcy9saW5lYXJzeXN0ZW0iLCJhdWQiOlsic3ByaW5nYm9vdC1tYy1kZXYiLCJyZWFsbS1tYW5hZ2VtZW50Iiwic3ByaW5nYm9vdC1tYyIsImFjY291bnQiXSwic3ViIjoiNDRkZmM5ZWQtZDBhOC00ODMzLWJjMmMtOTZlMzIwZGUwNTJkIiwidHlwIjoiQmVhcmVyIiwiYXpwIjoibWRtLWRhc2hib2FyZC1jb2wiLCJzZXNzaW9uX3N0YXRlIjoiMGVmZTE5NmEtZDY0ZC00ODdmLThkNWQtMjdhOTQwMTJmMDFjIiwiYWNyIjoiMSIsImFsbG93ZWQtb3JpZ2lucyI6WyIqIl0sInJlYWxtX2FjY2VzcyI6eyJyb2xlcyI6WyJvZmZsaW5lX2FjY2VzcyIsInVtYV9hdXRob3JpemF0aW9uIiwibG90dG8tYWRtaW4iXX0sInJlc291cmNlX2FjY2VzcyI6eyJzcHJpbmdib290LW1jLWRldiI6eyJyb2xlcyI6WyJ2aWV3ZXIiLCJhZHZhbmNlZCIsImFkbWluIiwib3BlcmF0b3IiXX0sInJlYWxtLW1hbmFnZW1lbnQiOnsicm9sZXMiOlsidmlldy1yZWFsbSIsImltcGVyc29uYXRpb24iLCJ2aWV3LWV2ZW50cyIsIm1hbmFnZS11c2VycyIsInF1ZXJ5LXJlYWxtcyIsInZpZXctdXNlcnMiLCJ2aWV3LWNsaWVudHMiLCJ2aWV3LWF1dGhvcml6YXRpb24iLCJxdWVyeS1jbGllbnRzIiwicXVlcnktZ3JvdXBzIiwicXVlcnktdXNlcnMiXX0sInNwcmluZ2Jvb3QtbWMiOnsicm9sZXMiOlsidmlld2VyIiwiYWR2YW5jZWQiLCJhZG1pbiIsIm9wZXJhdG9yIl19LCJhY2NvdW50Ijp7InJvbGVzIjpbIm1hbmFnZS1hY2NvdW50Iiwidmlldy1jb25zZW50IiwibWFuYWdlLWFjY291bnQtbGlua3MiLCJtYW5hZ2UtY29uc2VudCIsInZpZXctcHJvZmlsZSJdfX0sInNjb3BlIjoicHJvZmlsZSBlbWFpbCIsImVtYWlsX3ZlcmlmaWVkIjpmYWxzZSwicHJlZmVycmVkX3VzZXJuYW1lIjoiYWRtaW50ZXN0In0.UytnIBORnpPkTG-zbputFQO9g_4tQBho5kpFD-ABYI68SxAK-NyBDhKasxzFMD_IXiyDfX7F5jzgi5ixFaKLfAR7-y22KDGhHOmMCFngMho6Y7DUxVDc9Ve08pd0izCSPwXciKx5xoV8N3J-fXL_iqn4SQ1PKjRE4wdgDps04jeTAdmxQT47Z7HmG94sB9y-khKZwidQABIvwqEsect8DU7ayDR7LasinlPMDr-JwiJbKgDbedt83qq9AoR1MD1prvfSWm8E8ZRkutx5mskopHISXrCU-Vr02nY0pInKGgzucMQvffYROqv7hQk_yJbm7aKyufz5DxSUMWabsUuzcQ' -H 'Accept: application/json' -H 'Content-Type: application/json'

#URL=http://10.142.0.2 # PER TEST DOCKER
URL=http://127.0.0.1 # PER TEST DEV

#PORT=8080 # PER TEST DOCKER
PORT=8083 # PER TEST DEV

#CONTEXT='/ApprovazioniAPI' # PER TEST DOCKER
CONTEXT='/' # PER TEST DEV

echo 'Richiesta token:'

#ACCESS_TOKEN=$(curl -k -L -X POST -d 'grant_type=password&client_id=mdm-dashboard-col&username=admintest&password=test' https://104.196.36.251:8443/auth/realms/linearsystem/protocol/openid-connect/token | jq -r '.access_token') # PER TEST REMOTO KEYCLOCK
#ACCESS_TOKEN=$(curl -k -L -X POST -d 'grant_type=password&client_id=mdm-dashboard-col&username=admintest&password=test' http://10.142.0.2:8180/auth/realms/linearsystem/protocol/openid-connect/token | jq -r '.access_token') # PER TEST LOCALHOST KEYCLOCK
#ACCESS_TOKEN=$(curl -k -L -X POST --user 'fooClientIdPassword:secret' -d 'grant_type=password&username=user1&password=user1' ${URL}:8081/spring-security-oauth-server/oauth/token | jq -r '.access_token') # PER TEST DOCKER DIRECT TO SECURITY
ACCESS_TOKEN=$(curl -k -L -X POST --user 'fooClientIdPassword:secret' -d 'grant_type=password&username=user1&password=user1' ${URL}:8080/SecurityAPI/spring-security-oauth-server/oauth/token | jq -r '.access_token') # PER TEST DOCKER APIGATEWAY TO SECURITY

echo 'TOKEN: '$ACCESS_TOKEN

#CURL_HEADER="-H 'Accept: application/json' -H 'Content-Type: application/json'"
CURL_HEADER="-H 'Authorization: Bearer ${ACCESS_TOKEN}' -H 'Accept: application/json' -H 'Content-Type: application/json'"
#CURL_HEADER='-H "Authorization: Bearer $ACCESS_TOKEN" -H "Accept: */*"' # NOK

#CURL_HEADER_UPLOAD_FORMDATA="-H 'accept: */*' -H 'Content-Type: multipart/form-data'"
CURL_HEADER_UPLOAD_FORMDATA="-H 'Authorization: Bearer ${ACCESS_TOKEN}' -H 'accept: */*' -H 'Content-Type: multipart/form-data'"
CURL_HEADER_UPLOAD_STREAM="-H 'accept: */*' -H 'Content-Type: application/octet-stream'"

echo 'Test to '$URL

echo '**************************** TEST APPROVAZIONI ******************************************'

echo -n 'CREATE APPROVAZIONE NOK1 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione" # 400 OK SENZA MEX
echo -n 'CREATE APPROVAZIONE NOK2 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{}'" # 400 OK
echo -n 'CREATE APPROVAZIONE NO_RIC_USR '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"operation\": \"A\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{}\"}'" # 400 OK
echo -n 'CREATE APPROVAZIONE NO_OP '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"request_user\":\"AndreaTest\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{}\"}'" # 400 OK
echo -n 'CREATE APPROVAZIONE NO_RIC_DT '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"request_user\":\"AndreaTest\", \"operation\": \"A\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{}\"}'" # 400OK
echo -n 'CREATE APPROVAZIONE NO_RES_DT '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"request_user\":\"AndreaTest\", \"operation\": \"A\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{}\"}'" # 400 OK
echo -n 'CREATE APPROVAZIONE NO_STATUS '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"request_user\":\"AndreaTest\", \"operation\": \"C\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"info\": \"{}\"}'" # 400 OK
echo -n 'CREATE APPROVAZIONE NO_INFO '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"request_user\":\"AndreaTest\", \"operation\": \"C\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\"}'" # 400 OK
echo -n 'CREATE APPROVAZIONE OP=B '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"request_user\":\"AndreaTest\", \"operation\": \"B\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{}\"}'" # 400 OK
echo -n 'CREATE APPROVAZIONE STAT NO '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"request_user\":\"AndreaTest\", \"operation\": \"C\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"STAT\", \"info\": \"{}\"}'"  # 400 OK PER CAMPO STATUS NON CONFORME 
echo -n 'CREATE APPROVAZIONE CREATE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"request_user\":\"AndreaTest\", \"operation\": \"C\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{ 'username':'Pippo','password':'Pluto','enable':true,'group_id':1 }\"}'" # 200 OK
echo -n 'CREATE APPROVAZIONE CREATE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"request_user\":\"AndreaTest\", \"operation\": \"C\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{\'username\':\'Piip\'}\"}'" # 200 OK
echo -n 'CREATE APPROVAZIONE CREATE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"request_user\":\"AndreaTest\", \"operation\": \"C\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{  'id':40,'appName':'DuckDuckGo','versionName':'5.85.3','versionCode':58503,'path':'DuckDuckGo/16/5.85.3/DuckDuckGo.apk','packageName':'com.duckduckgo.mobile.android','terminalTypeId':16,'icon':[],'md5':'a8d95fd0f7e8df7a3d2b3db0ffe27923','status':'CONFERMATO'  }\"}'" # 200 OK DELETE APPLICAZIONE  {\"id\":40,\"appName\":\"DuckDuckGo\",\"versionName\":\"5.85.3\",\"versionCode\":58503,\"path\":\"DuckDuckGo/16/5.85.3/DuckDuckGo.apk\",\"packageName\":\"com.duckduckgo.mobile.android\",\"terminalTypeId\":16,\"icon\":[],\"md5\":\"a8d95fd0f7e8df7a3d2b3db0ffe27923\",\"status\":\"CONFERMATO\"}
echo -n 'CREATE APPROVAZIONE CRE CONF '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"request_user\":\"AndreaTest\", \"operation\": \"C\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{  'nome':'AndreaFinal_Test','release':1,'terminalTypeId':16,'distributed':false,'componente':{'audioStatus':false,'audioVolume':0,'bthCfgDevname':'','bthCfgVisible':false,'bthStatus':false,'cameraStatus':false,'gpsStatus':false,'navBarBack':false,'navBarHome':false,'navBarRecent':false,'nfcStatus':false,'notificationBar':false,'wifiCfgPass':'','wifiCfgSsid':'','wifiStatus':true,'screensaverStatus':false,'blockscreenTimeout':0,'timezone':2,'locale':1},'applicazioneConfiguraziones':[{'applicazioneId':20,'flagAutostart':false,'flagPermission':false,'operation':'I','ordineApplicazioni':-1,'ordineStrumenti':0,'visible':false},{'applicazioneId':19,'operation':'D'}]  }\"}'"  # 200 OK CREATE CONFIGURAZIONE {\"id\":213,\"dataOperazione\":\"Oct 12, 2022 7:42:02 PM\",\"confInfo\":\"{\"nome\":\"AndreaFinal_Test\",\"release\":1,\"terminalTypeId\":16,\"distributed\":false,\"componente\":{\"audioStatus\":false,\"audioVolume\":0,\"bthCfgDevname\":\"\",\"bthCfgVisible\":false,\"bthStatus\":false,\"cameraStatus\":false,\"gpsStatus\":false,\"navBarBack\":false,\"navBarHome\":false,\"navBarRecent\":false,\"nfcStatus\":false,\"notificationBar\":false,\"wifiCfgPass\":\"\",\"wifiCfgSsid\":\"\",\"wifiStatus\":true,\"screensaverStatus\":false,\"blockscreenTimeout\":0,\"timezone\":2,\"locale\":1},\"applicazioneConfiguraziones\":[{\"applicazioneId\":24,\"flagAutostart\":false,\"flagPermission\":false,\"operation\":\"I\",\"ordineApplicazioni\":0,\"ordineStrumenti\":-1,\"visible\":false},{\"applicazioneId\":20,\"flagAutostart\":false,\"flagPermission\":false,\"operation\":\"I\",\"ordineApplicazioni\":-1,\"ordineStrumenti\":0,\"visible\":false},{\"applicazioneId\":19,\"operation\":\"D\"},{\"applicazioneId\":22,\"operation\":\"D\"},{\"applicazioneId\":8,\"operation\":\"D\"},{\"applicazioneId\":9,\"operation\":\"D\"},{\"applicazioneId\":11,\"operation\":\"D\"}]}\",\"motivazione\":\"CONFIGURAZIONE DA APPROVARE\",\"utente\":\"andreaz_advanced\",\"operation\":\"C\"}
echo -n 'CREATE APPROVAZIONE UPD CONF '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"request_user\":\"AndreaTest\", \"operation\": \"E\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{  'nome':'AndreaFinal_Test','release':1,'terminalTypeId':16,'distributed':false,'componente':{'audioStatus':false,'audioVolume':0,'bthCfgDevname':'','bthCfgVisible':false,'bthStatus':false,'cameraStatus':false,'gpsStatus':false,'navBarBack':false,'navBarHome':false,'navBarRecent':false,'nfcStatus':false,'notificationBar':false,'wifiCfgPass':'','wifiCfgSsid':'','wifiStatus':true,'screensaverStatus':false,'blockscreenTimeout':0,'timezone':2,'locale':1},'applicazioneConfiguraziones':[{'applicazioneId':20,'flagAutostart':false,'flagPermission':false,'operation':'I','ordineApplicazioni':-1,'ordineStrumenti':0,'visible':false},{'applicazioneId':19,'operation':'D'}]  }\"}'"  # 200 OK UPDATE CONFIGURAZIONE 
#echo -n 'CREATE APPROVAZIONE UPD DIST '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/createApprovazione -d '{\"request_user\":\"AndreaTest\", \"operation\": \"D\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{  'id':148,'configurazioneId':1,'terminalTypeId':16,'dataCreazione':'Jun 10, 2022 4:46:26 PM','dataAggiornamento':'Jun 19, 2022 4:46:26 PM','dataAttivazione':'Oct 14, 2022 12:00:00 AM','dataConclusione':'Oct 31, 2022 11:59:59 PM','distribuzioneClusters':[{'clusterId':1,'nomeCluster':'AndreaCluster_TestUPD'}]}  }\"}'"  # 200 OK UPDATE DISTRIBUZIONE \"id\":148,\"configurazioneId\":1,\"terminalTypeId\":16,\"dataCreazione\":\"Jun 10, 2022 4:46:26 PM\",\"dataAggiornamento\":\"Jun 19, 2022 4:46:26 PM\",\"dataAttivazione\":\"Oct 14, 2022 12:00:00 AM\",\"dataConclusione\":\"Oct 31, 2022 11:59:59 PM\",\"distribuzioneClusters\":[{\"clusterId\":45,\"nomeCluster\":\"AndreaCluster_Test\"},{\"clusterId\":1,\"nomeCluster\":\"AndreaCluster_TestUPD\"},{\"clusterId\":4,\"nomeCluster\":\"AndreaClusterOKFile_Test\"}]}

echo -n 'CONFERMA APPROVAZIONE BY ID NOK1 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/confermaApprovazione" # 400
echo -n 'CONFERMA APPROVAZIONE BY ID NOK2 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/confermaApprovazione -d '{}'" # 400
echo -n 'CONFERMA APPROVAZIONE BY ID STATUS '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/confermaApprovazione -d '{\"id\":123}'" # 400 OK
echo -n 'CONFERMA APPROVAZIONE BY ID ID '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/confermaApprovazione -d '{\"status\":2}'" # 400 OK
echo -n 'CONFERMA APPROVAZIONE BY ID 123 5 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/confermaApprovazione -d '{\"id\":123, \"status\":5}'" # 400 NO MESSAGE
echo -n 'CONFERMA APPROVAZIONE BY ID 123 DONE '404-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/confermaApprovazione -d '{\"id\":123, \"status\":\"DONE\"}'" # 404
echo -n 'CONFERMA APPROVAZIONE BY ID 123 2 '404-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/confermaApprovazione -d '{\"id\":123, \"status\":2}'" # 404
echo -n 'CONFERMA APPROVAZIONE BY ID DONE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/confermaApprovazione -d '{\"id\":1, \"status\":\"DONE\"}'" # 200 OK DELETE APPLICAZIONE

echo -n 'FIND ALL APPROVAZIONI '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/findAllApprovazioni" # 200 OK

echo -n 'FIND ALL STORICO APPROVAZIONI '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X GET ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/findAllStoricoApprovazioni" # 200 OK

echo -n 'FIND APPROVAZIONE BY ID NOK1 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/findApprovazioneById" # 400
echo -n 'FIND APPROVAZIONE BY ID NOK2 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/findApprovazioneById -d '{}'" # 400
echo -n 'FIND APPROVAZIONE BY ID 123 '404-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/findApprovazioneById -d '{\"id\":123}'" # 404
echo -n 'FIND APPROVAZIONE BY ID '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X POST ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/findApprovazioneById -d '{\"id\":1}'" # 200 OK

echo -n 'UPDATE APPROVAZIONE NOK1 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/updateApprovazione" # 400 OK SENZA MEX
echo -n 'UPDATE APPROVAZIONE NOK2 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/updateApprovazione -d '{}'" # 400 OK
echo -n 'UPDATE APPROVAZIONE NO_ID '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/updateApprovazione -d '{\"request_user\":\"AndreaTest\", \"operation\": \"C\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{}\"}'"  # 400 OK
echo -n 'UPDATE APPROVAZIONE NO_RIC_USR '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/updateApprovazione -d '{\"id\": 1, \"operation\": \"A\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{}\"}'" # 400 OK
echo -n 'UPDATE APPROVAZIONE NO_OP '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/updateApprovazione -d '{\"id\": 1, \"request_user\":\"AndreaTest\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{}\"}'" # 400 OK
echo -n 'UPDATE APPROVAZIONE NO_RIC_DT '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/updateApprovazione -d '{\"id\": 1, \"request_user\":\"AndreaTest\", \"operation\": \"A\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{}\"}'" # 400OK
echo -n 'UPDATE APPROVAZIONE NO_RES_DT '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/updateApprovazione -d '{\"id\": 1, \"request_user\":\"AndreaTest\", \"operation\": \"A\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{}\"}'" # 400 OK
echo -n 'UPDATE APPROVAZIONE NO_STATUS '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/updateApprovazione -d '{\"id\": 1, \"request_user\":\"AndreaTest\", \"operation\": \"C\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"info\": \"{}\"}'" # 400 OK
echo -n 'UPDATE APPROVAZIONE NO_INFO '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/updateApprovazione -d '{\"id\": 1, \"request_user\":\"AndreaTest\", \"operation\": \"C\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\"}'" # 400 OK
echo -n 'UPDATE APPROVAZIONE OP=B '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/updateApprovazione -d '{\"id\": 1, \"request_user\":\"AndreaTest\", \"operation\": \"F\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{}\"}'" # 400 OK
echo -n 'UPDATE APPROVAZIONE '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/updateApprovazione -d '{\"id\": 9, \"request_user\":\"AndreaTest\", \"operation\": \"C\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"PENDING\", \"info\": \"{}\"}'" # 200 OK
echo -n 'UPDATE APPROVAZIONE '409-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X PUT ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/updateApprovazione -d '{\"id\": 9, \"request_user\":\"AndreaTest\", \"operation\": \"D\", \"request_date\":\"2022-10-07T13:50:53.271Z\", \"result_date\":\"2022-10-07T13:50:53.271Z\", \"status\": \"STAT\", \"info\": \"{}\"}'"  # 409 OK PER CAMPO STATUS A NULL 

echo -n 'DELETE APPROVAZIONE BY ID NOK1 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X DELETE ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/deleteApprovazioneById" # 400
echo -n 'DELETE APPROVAZIONE BY ID NOK2 '400-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X DELETE ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/deleteApprovazioneById -d '{}'" # 400
echo -n 'DELETE APPROVAZIONE BY ID 123 '404-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X DELETE ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/deleteApprovazioneById -d '{\"id\":123}'" # 404
echo -n 'DELETE APPROVAZIONE BY ID '200-; sh -c "curl ${CURL_OPTS} ${CURL_HEADER} -X DELETE ${URL}:${PORT}${CONTEXT}/Approvazioni/approvazioni/deleteApprovazioneById -d '{\"id\":10}'" # 200 OK

#echo '******************************************************************************'

