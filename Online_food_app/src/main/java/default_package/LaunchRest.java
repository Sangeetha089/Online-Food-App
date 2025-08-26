package default_package;
import java.util.List;
import java.util.Scanner;

import com.tap.dao.restaurantdao;
import com.tap.devps.restaurantdao_imp;
import com.tap.model.Restaurant;

public class LaunchRest {

	private static Restaurant restaurant;

	public static void main(String[] args) {
		
	Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter RestaurentId");
		int restaurantId=sc.nextInt();
		System.out.println("Enter Name");
		String name=sc.next();
		System.out.println("Enter Address");
		String address=sc.next();
		System.out.println("Enter Phone");
		String phone=sc.next();
		System.out.println("Enter Ratings");
		int ratings=sc.nextInt();
		System.out.println("Enter Cusinetype");
		String cusineType=sc.next();
		System.out.println("Enter Active");
		String isActive=sc.next();
		System.out.println("Enter Eta");
		String eta=sc.next();
		System.out.println("Enter AdminUserId");
		int adminUserId=sc.nextInt();
		System.out.println("Enter imagePath");
		String imagePath=sc.next();
		
		Restaurant r=new Restaurant(restaurantId,name,address,phone,ratings,cusineType,isActive,eta,adminUserId,imagePath);//add
		restaurantdao im=new restaurantdao_imp();//Common
//		im.deleteRestaurant(restaurantId);//delete
//		Restaurant restaurant=im.getRestaurant(restaurantId);//get//update
		im.addRestaurant(r);//add
//		System.out.println(restaurant);//common
//		restaurant.setIsActive("yes");//update
//      im.updateRestaurant(restaurant);//update
//		List<Restaurant>list = im.getAllRestaurants();//getall
//			for(Restaurant r : list)
//			{
//				System.out.println(r);
	//		}
	}

}
