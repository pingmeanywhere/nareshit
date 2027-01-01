package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.Bean.ProductBean;

public class ViewProductAdminDAO {

	private ArrayList<ProductBean> list = new ArrayList<ProductBean>();

	public ArrayList<ProductBean> reteriveProducts() {
		try {

			Connection con = DbConnect.getCon();

			PreparedStatement ps = con.prepareStatement("SELECT  * FROM NPRODUCT");

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				ProductBean product = new ProductBean();
				product.setPcode(rs.getInt(1));
				product.setPname(rs.getString(2));
				product.setPcompany(rs.getString(3));
				product.setPprice(rs.getInt(4));
				product.setPqty(rs.getInt(5));

				list.add(product);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return list;
	}

}
