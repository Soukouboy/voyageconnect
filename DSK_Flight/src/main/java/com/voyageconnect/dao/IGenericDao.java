package com.voyageconnect.dao;

import java.util.List;
import java.util.Optional;

public interface IGenericDao  <T,ID>{

	public  T create(T entity);
	public Optional<T> FindById(ID id);
	public List<T> findAll();
	public T update(T entity);
	
	public boolean delete(ID id);
	  
	
}
