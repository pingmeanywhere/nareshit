package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.Bean.ProductBean;

public class AddProductDAO {

	public int insertProductData(ProductBean product) {

		int rowCount = 0;

		try {

			Connection con = DbConnect.getCon();
			PreparedStatement ps = con.prepareStatement("INSERT INTO NPRODUCT VALUES(?, ?, ?, ?, ?)");
			ps.setInt(1, product.getPcode());
			ps.setString(2, product.getPname());
			ps.setString(3, product.getPcompany());
			ps.setInt(4, product.getPprice());
			ps.setInt(5, product.getPqty());

			rowCount = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rowCount;

	}

}
