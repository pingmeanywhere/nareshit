package com.product.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.product.Bean.ProductBean;

public class InsertProductDAO {

	public int insertProduct(ProductBean pb) {

		int rowCount = 0;

		try {

			Connection con = DbConnect.getCon();

			PreparedStatement ps = con.prepareStatement("INSERT INTO PRODUCT  VALUES (?, ?, ?, ?, ?)");
			ps.setString(1, pb.getCode());
			ps.setString(2, pb.getName());
			ps.setString(3, pb.getCompany());
			ps.setInt(4, pb.getPrice());
			ps.setInt(5, pb.getQuantity());

			rowCount = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rowCount;
	}

}
