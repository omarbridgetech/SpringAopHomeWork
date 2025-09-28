package com.mst;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

import com.mst.model.Customer;

@Configuration
@EnableAspectJAutoProxy
@ComponentScan({"com.mst"})
public class SpringMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(SpringMain.class);
		
		Customer customer = context.getBean(Customer.class);
		
		
		customer.addCustomerReturnValue();
		
		try {
			customer.addCustomerThrwException();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		customer.addCustomerAround("Hello John");
		
		context.close();

	}

}
