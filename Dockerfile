
FROM tomcat:9.0-jdk11-temurin

# Configure Tomcat to use Render's port
RUN sed -i 's/port="8080"/port="10000"/' /usr/local/tomcat/conf/server.xml

# Remove default Tomcat applications
RUN rm -rf /usr/local/tomcat/webapps/*

# Copy project source and web files
COPY src/ /tmp/project/src/
COPY web/ /tmp/project/web/

# Create application classes directory
RUN mkdir -p /usr/local/tomcat/webapps/ROOT/WEB-INF/classes

# Compile Java Servlet files
RUN javac -cp "/usr/local/tomcat/lib/*:/tmp/project/web/WEB-INF/lib/*" \
    -d /usr/local/tomcat/webapps/ROOT/WEB-INF/classes \
    $(find /tmp/project/src -name "*.java")

# Copy HTML, CSS and WEB-INF files
COPY web/ /usr/local/tomcat/webapps/ROOT/

# Expose Render port
EXPOSE 10000

# Start Tomcat
CMD ["catalina.sh", "run"]
