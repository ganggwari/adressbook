package com.mbc.addr.dao;

public interface AddressBookInterface_T {
	public void insert();
	public void delete();
	public void update();
	
	public void selectName();
	public void selectMemo();
	
	public int search(String name);
	void allprint();

	void fileSave();
	void fileLoad();
	
	
}
