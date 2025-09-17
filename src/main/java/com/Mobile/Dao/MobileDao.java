package com.Mobile.Dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Mobile.Entity.MobileEntity;
import com.Mobile.Repository.MobileRepository;

@Repository
public class MobileDao {
	@Autowired
	MobileRepository mr;

	public String postAll(List<MobileEntity> a) {
		mr.saveAll(a);
		return "PostAll Saved Successfull";
	}

	public List<MobileEntity> getAll() {
		return mr.findAll();
	}

	public Optional<MobileEntity> getIds(Integer id) {
		return mr.findById(id);
	}

	public MobileEntity getId(Integer id) {
		return mr.findById(id).orElse(null);
	}

	public String putValue(MobileEntity m, Integer a) {
		MobileEntity x = mr.findById(a).get();
		x.setBrand(m.getBrand());
		x.setPrice(m.getPrice());
		x.setSize(m.getSize());
		x.setColor(m.getColor());
		mr.save(x);
		return "Updated Successfully";
	}

	public String changeValue(MobileEntity m, Integer c) {
		MobileEntity x = mr.findById(c).get();
		x.setSize(m.getSize());
		mr.save(x);
		return "Change Value Successfull";
	}

	public String deleteId(MobileEntity m, Integer d) {
		mr.deleteById(d);
		return "DeletedId Successfull";

	}
	public String deleteAlls() {
		mr.deleteAll();
		return "DeleteAll SuccessFull";
	}
	public Integer getMax() {
		return mr.getMaxValue();
	}
	public List<MobileEntity> getBrand(String a) {
		return mr.getBrand(a);
	}
	public List<MobileEntity> getPrice(Integer a) {
		return mr.getPrice(a);
	}
	
	public List<MobileEntity> getPriceBetween(Integer a,Integer b) {
		return mr.getPriceBetween(a,b);
}
	
	public List<MobileEntity> getBrandJpa(String a) {
		return mr.getBrandJpa(a);
	}
	
	public List<MobileEntity> getPriceBetweenJpa(Integer a,Integer b) {
		return mr.getPriceBetweenJpa(a,b);
}
	public List<MobileEntity> getExceptionBrand(String a) {
		return mr.getExceptionBrand(a);
	}
	
	public List<MobileEntity> getExceptionPrice(Integer a) {
		return mr.getExceptionPrice(a);
	}
	
	}
