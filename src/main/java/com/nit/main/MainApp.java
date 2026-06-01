package com.nit.main;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nit.config.Appconfig;
import com.nit.sbean.ServiceClass;
 
public class MainApp 
{
    public static void main( String[] args )
    {
    	ApplicationContext ctx = new AnnotationConfigApplicationContext(Appconfig.class);
    	ServiceClass sc = ctx.getBean("serviceClass", ServiceClass.class);
    	sc.PrintAppDetails();
    }
}
