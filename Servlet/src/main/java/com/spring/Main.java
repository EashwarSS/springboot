package com.spring;

import com.spring.ServLet;
import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.connector.Connector;
import org.apache.catalina.startup.Tomcat;

public class Main
{
    public static void main( String[] args ) throws LifecycleException
    {
        System.out.println( "Hello World!" );

        Tomcat tomcat=new Tomcat();
        tomcat.setPort(8080);


        Context context=tomcat.addContext("", null);
        Tomcat.addServlet(context,"HelloServlet",new ServLet());
        context.addServletMappingDecoded("/hello", "HelloServlet");

        tomcat.getConnector()
        tomcat.start();
        tomcat.getServer().await();
    }
}