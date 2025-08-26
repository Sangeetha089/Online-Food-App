package default_package;

import java.util.List;
import java.util.Scanner;

import com.tap.dao.menudao;
import com.tap.devps.menudao_impl;
import com.tap.model.menu;

public class LaunchMenu {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
    	System.out.println("Enter MenuId");
	    int menuId=sc.nextInt();
//		System.out.println("Enter restaurantId");
//		int restaurantId =sc.nextInt();
//		System.out.println("Enter ItemNames");
//		String itemName=sc.next();
//		System.out.println("Enter description");
//		String description=sc.next();
//		System.out.println("Enter price");
//		int price=sc.nextInt();
//		System.out.println("Enter ratings");
//		int ratings=sc.nextInt();
//		System.out.println("Enter IsAvailable");
//		String isAvailable=sc.next();
//		System.out.println("Enter imagePath");
//		String imagePath=sc.next();
		
	
	//	menu m=new menu(menuId,restaurantId,itemName,description,price,ratings,isAvailable,imagePath);
		menudao im=new menudao_impl();
	//	im.deleteMenu(menuId);
//		List<menu>list=im.getAllMenus();
//		for(menu menu : list)
//		{
//			System.out.println(menu);
//		}
		menu menu=im.getmenu(menuId);
		
		System.out.println(menu);
		menu.setIsAvailable("no");//update
		im.updateMenu(menu);
	//	im.addMenu(m);
		
	}

}
