package com.product.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.product.Bean.ProductBean;

public class GetProductsDAO {

	public ArrayList<ProductBean> getProducts() {

		ArrayList<ProductBean> list = new ArrayList<>();
		try {

			Connection con = DbConnect.getCon();

			PreparedStatement ps = con.prepareStatement("SELECT * FROM PRODUCT");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				ProductBean pb = new ProductBean();

				pb.setCode(rs.getString(1));
				pb.setName(rs.getString(2));
				pb.setCompany(rs.getString(3));
				pb.setPrice(rs.getInt(4));
				pb.setQuantity(rs.getInt(5));

				list.add(pb);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

}
