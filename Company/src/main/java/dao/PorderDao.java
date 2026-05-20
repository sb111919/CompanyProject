package dao;

import java.util.List;

import entity.Porder;

public interface PorderDao {
	void addPorder(Porder porder);
	
	List <Porder> allPorder();
	List <Porder> selectByName(String name);
 }
