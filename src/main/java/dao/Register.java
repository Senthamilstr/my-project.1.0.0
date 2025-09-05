package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

import domain.Users;

public class Register {
	public void registerUser() {
		int registered = 0;
		try {
			Connection con_obj = DBConn.getConnection();
			Users user = new Users();
			Scanner sc = new Scanner(System.in);

			System.out.print("Username" + " ");
			user.setUsername(sc.next());
			System.out.print("name" + " ");
			user.setName(sc.next());
			System.out.print("password" + " ");
			user.setPassword(sc.next());
			System.out.print("city" + " ");
			user.setCity(sc.next());
			System.out.print("email" + " ");
			user.setEmail(sc.next());
			System.out.print("contactnumber" + " ");
			user.setContactNumber(sc.next());
			String insert_cmd = "insert into users(username,namee,passcode,city,email,phnumber) values(?,?,?,?,?,?)";
			PreparedStatement pre_stm = con_obj.prepareStatement(insert_cmd);
			pre_stm.setString(1, user.getUsername());
			pre_stm.setString(2, user.getName());
			pre_stm.setString(3, user.getPassword());
			pre_stm.setString(4, user.getCity());
			pre_stm.setString(5, user.getEmail());
			pre_stm.setString(6, user.getContactNumber());
			registered = pre_stm.executeUpdate();
			if (registered == 1) {
				System.out.println("user registered successfully!!!");
			} else {
				System.out.println("error occured while registering ");
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
	}
}