package default_package;
import java.util.List;
import java.util.Scanner;

import com.tap.dao.ordItemdao;
import com.tap.devps.ordItemdao_impl;
import com.tap.model.OrderItem;

public class LauchordItem {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter OrderItemId");
	    int orderItemId=sc.nextInt();
//		System.out.println("Enter orderId");
//		int orderID=sc.nextInt();
//		System.out.println("Enter menuId");
//    	int menuId=sc.nextInt();
//    	System.out.println("Enter Quantity");
//		int quantity=sc.nextInt();
//    	System.out.println("Enter TotalPrice");
//		int totalPrice=sc.nextInt();
//
//		
//		OrderItem ot=new OrderItem(orderItemId,orderID,menuId,quantity,totalPrice);//add
	    ordItemdao im= new ordItemdao_impl();
	    im.deleteOrderItem(orderItemId);
	    
//	    im.addOrderItem(ot);
//	    OrderItem ot=im.getOrderItem(orderItemId);//getuser
//		System.out.println(ot);
//		System.out.println(ot);//common
//		ot.setQuantity(1000);//update
//		im.updateOrderItem(ot);
//	 	List<OrderItem>list=im.getAllOrderItems();//alluser
//         for(OrderItem item : list)//alluser
//        {
//       	 System.out.println(item);
//       }
	}

}
