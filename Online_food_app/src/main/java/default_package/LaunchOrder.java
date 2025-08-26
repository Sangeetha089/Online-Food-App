package default_package;
import java.util.List;
import java.util.Scanner;

import com.tap.dao.orderdao;
import com.tap.devps.orderdao_impl;
import com.tap.model.Order;


public class LaunchOrder {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		
     	System.out.println("Enter orderId");
	    int orderId=sc.nextInt();
//		System.out.println("Enter userId");
//    	int userId=sc.nextInt();
//		System.out.println("Enter restaurantId");
//    	int restaurantId=sc.nextInt();
//    	System.out.println("Enter totalAmount");
//		int totalAmount=sc.nextInt();
//		System.out.println("Enter status");
//		String status=sc.next();
//		System.out.println("Enter paymentMode");
//		String paymentMode=sc.next();
//		
//		Order ord=new Order(orderId,userId,restaurantId,totalAmount,status,paymentMode);
		orderdao im=new orderdao_impl();
		im.deleteOrders(orderId);
//		im.addOrders(ord);
	//	Order ord=im.getOrders(orderId);//getuser
	//	System.out.println(ord);
	//	ord.setStatus("pending");//update
	//	im.updateOrders(ord);//update
//		List<Order>list=im.getAllOrders();//alluser
//        for(Order ord : list)//alluser
//        {
//        	 System.out.println(ord);
//        }
//			
	}

}
