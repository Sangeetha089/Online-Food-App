package default_package;
import java.util.Scanner;

import com.tap.dao.userdao;
import com.tap.devps.userdao_impl;
import com.tap.model.user;

public class Launch {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter userId");
	    int userId=sc.nextInt();
		System.out.println("Enter username");
		String username=sc.next();
		System.out.println("Enter password");
		String password=sc.next();
		System.out.println("Enter email");
		String email=sc.next();
		System.out.println("Enter address");
		String address=sc.next();
		System.out.println("Enter phone");
		String phone=sc.next();	
		System.out.println("Enter role");
		String role=sc.next();
		
		user u=new user(userId,username,password,email,address,phone,role);//add
		userdao im=new userdao_impl();//common
//		im.deleteuser(userId);//delete
		im.adduser(u);//add
//		user user=im.getuser(userId);//getuser
//		System.out.println(user);//common
//		user.setAddress("TNagar");//update
//		im.updateuser(user);//update
        // List<user>list=im.getAllusers();//alluser
        // for(user user : list)//alluser
         //{
       // 	 System.out.println(user);
        // }
		
	}

}
