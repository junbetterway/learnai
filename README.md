# Getting Started
A Spring Boot + Maven application built on Java 21 and LangChain4J. This project showcases AI-driven tech-support system,
including ticket categorization, prioritization and escalation assistance. Instructions for building and running the app are 
included below.

## Libraries/Tools Used
* Java 21
* [LangChain4J](https://docs.langchain4j.dev/) for AI integrations
* TalkJS for chat-based user interactions. Sign-up for free: https://talkjs.com/
* Qdrant Vector Database hosted in the cloud. Sign-up for free: https://qdrant.tech/
* OpenAI for embedding and language models. Sign-up: https://platform.openai.com/signup
* [Spring Boot](https://spring.io/projects/spring-boot) with the following components:
   * Spring Web
   * Spring Data JPA
   * Spring Thymeleaf (server-side rendering)
* PostgreSQL RDBMS using [Docker](https://www.docker.com/) (see `docker-compose.yml`)
* [Lombok](https://projectlombok.org/)
* [Mapstruct](https://mapstruct.org/)
* Maven

### Setup Java 21 SDK in WSL and Run Application in IntelliJ IDEA
If you're currently using a different JVM version (e.g., for another project), follow these steps to install Java 21 in WSL:
1. Install `openjdk-21-jdk` in WSL:
   Update your package list and install the OpenJDK 21 SDK:
   ```
   sudo apt update
   sudo apt install openjdk-21-jdk
   ```
2. Activate this project-specific Java 21 Version.
   From the project root directory, source the existing `.java-version` file to set up Java 21 only for this project (without changing your system’s default JDK):
      ```
      source .java-version
      ```
3. Now run the local maven wrapper included in this project to build the project and download dependencies:
   ```
   ./mvnw clean install -DskipTests
   ```
4. In you IDE, make sure to update project/module settings to use Java 21 SDK
5. Now Run (or Debug) the main application class using your IDE

### Configure SSL for 3rd Party API Integrations
If you are behind a corporate proxy like Zscaler, import its root certificate into the JVM to trust all APIs;
otherwise, import certificates individually per API integration.

When calling APIs without proper trust, your application may throw errors like:
```
javax.net.ssl.SSLHandshakeException: PKIX path building failed: 
sun.security.provider.certpath.SunCertPathBuilderException: 
unable to find valid certification path to requested target
```
This can happen whether you are behind a corporate proxy (e.g., Zscaler) or using direct connections
without the API certificates imported.

#### Option A: Corporate Proxy (e.g., Zscaler)
1. Locate the Zscaler root certificate in WSL:
```
ls /etc/ssl/certs | grep -i zscaler
```
2. Import the root certificate into the JVM truststore. For example, if step#1 output is `zscaler_root_ca.pem`, run:
```
sudo keytool -import -trustcacerts -alias zscaler-root \
    -file /etc/ssl/certs/zscaler_root_ca.pem \
    -cacerts -storepass changeit
```
3. Verify the import:
```agsl
sudo keytool -list -cacerts -storepass changeit | grep -i zscaler
```
4. Restart IntelliJ IDEA and your Spring Boot application.

#### Option B: No Corporate Proxy - Manual per API (e.g., OpenAI, Qdrant, TalkJS)

1. Export OpenAI certificate
```
echo | openssl s_client -connect api.openai.com:443 | openssl x509 > learnai-openai.crt
```
2. Export Qdrant certificate
```
echo | openssl s_client -connect CHANGEME_QDRANT_ENDPOINT:6334 | openssl x509 > learnai-qdrant.crt
```
3. Export TalKJS certificate
```
echo | openssl s_client -connect api.talkjs.com:443 | openssl x509 > learnai-talkjs.crt
```
4. Create a consolidated truststore: `learnai-truststore.jks`. Note: When prompted “Trust this certificate?”, type "yes".
   1. Import OpenAI certificate:
   ```
   keytool -import -trustcacerts -alias openai -file learnai-openai.crt -keystore learnai-truststore.jks -storepass changeit
   ```
   2. Import Qdrant certificate:
   ```
   keytool -import -trustcacerts -alias qdrant -file learnai-qdrant.crt -keystore learnai-truststore.jks -storepass changeit
   ```
    3. Import TalkJS certificate:
   ```
   keytool -import -trustcacerts -alias talkjs -file learnai-talkjs.crt -keystore learnai-truststore.jks -storepass changeit
   ```
5. You should now have the following files in your project root:
   - learnai-openai.crt
   - learnai-qdrant.crt
   - learnai-truststore.jks
6. Run the Spring Boot application via IDEA using VM options:
   1. Open IDEA > Run > Edit Configurations. 
   2. In the left panel, select the target application configuration.
   3. In the Configuration main panel, click Modify Options > Add VM options
   4. Then add the following to your existing VM options:
   ```
   -Djavax.net.ssl.trustStore=./learnai-truststore.jks
   -Djavax.net.ssl.trustStorePassword=changeit
   ```
   5. Click Apply then OK to save the changes. 


