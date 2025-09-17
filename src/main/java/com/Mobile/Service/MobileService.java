package com.Mobile.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GlobalExceptionHandle.NameNotFoundException;
import com.Mobile.Dao.MobileDao;
import com.Mobile.Entity.MobileEntity;


@Service
public class MobileService {
	@Autowired
	MobileDao md;
	public String postAll(List<MobileEntity> a) {
		return md.postAll(a);
	}
	public List<MobileEntity>getAll(){
		return md.getAll();
	}
	public Optional<MobileEntity>getIds(Integer id) {
		return md.getIds(id);
	}
	public MobileEntity getId(Integer id) {
		return md.getId(id);
	}
	public String putValue(MobileEntity m,Integer a) {
		return md.putValue(m,a);
	}
	public String changeValue(MobileEntity m, Integer c) {
		return md.changeValue(m,c);
	}

	public String deleteId(MobileEntity m, Integer d) {
		return md.deleteId(m,d);
	}
	public String deleteAll() {
		return md.deleteAlls();
	}
	public MobileEntity getMax() {
		List <MobileEntity> x = md.getAll();
		return x.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
	}
	public List<MobileEntity> getBrandSort() {
		List <MobileEntity> x = md.getAll();
		return x.stream().sorted(Comparator.comparing(MobileEntity::getBrand)).collect(Collectors.toList());
	}
	public Long getColorCount() {
		List<MobileEntity> m=md.getAll(); 
		return m.stream().map(x-> x.getColor()).distinct().count();
	}
	public Integer getMaxValue() {
		return md.getMax();
	}
	public List< MobileEntity> getBrand(String a) {
		return md.getBrand(a);
	}
	public List< MobileEntity> getPrice(Integer a) {
		return md.getPrice(a);
	}
	
	public List< MobileEntity> getPriceBetween(Integer a,Integer b) {
		return md.getPriceBetween(a,b);

	}
	
	public List< MobileEntity> getBrandJpa(String a) {
		return md.getBrandJpa(a);
	}
	
	public List< MobileEntity> getPriceBetweenJpa(Integer a,Integer b) {
		return md.getPriceBetweenJpa(a,b);

	}
	public List<MobileEntity> getExceptionBrand(String a) throws NameNotFoundException {
		List<MobileEntity> x = md.getExceptionBrand(a);
			if(x.isEmpty()) {
				throw new NameNotFoundException(" Name Not Found");
			}
			else {
				return md.getExceptionBrand(a);
			}
	}
	
	public List<MobileEntity> getExceptionPrice(Integer a) throws NameNotFoundException {
		List<MobileEntity> x = md.getExceptionPrice(a);
			if(x.isEmpty()) {
				throw new NameNotFoundException(" Price Not Found");
			}
			else {
				return md.getExceptionPrice(a);
			}
	}
}
