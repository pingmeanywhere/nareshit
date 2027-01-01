package com.Bean;

import java.io.Serializable;

public class AdminBean implements Serializable {

	private String uname;
	private String pwrod;
	private String fname;
	private String lanme;
	private String addr;
	private String mid;
	private String phno;

	public AdminBean() {

	}

	public String getUname() {
		return uname;
	}

	public void setUname(String uname) {
		this.uname = uname;
	}

	public String getPwrod() {
		return pwrod;
	}

	public void setPwrod(String pwrod) {
		this.pwrod = pwrod;
	}

	public String getFname() {
		return fname;
	}

	public void setFname(String fname) {
		this.fname = fname;
	}

	public String getLanme() {
		return lanme;
	}

	public void setLanme(String lanme) {
		this.lanme = lanme;
	}

	public String getAddr() {
		return addr;
	}

	public void setAddr(String addr) {
		this.addr = addr;
	}

	public String getMid() {
		return mid;
	}

	public void setMid(String mid) {
		this.mid = mid;
	}

	public String getPhno() {
		return phno;
	}

	public void setPhno(String phno) {
		this.phno = phno;
	}

}
