 package com.Mobile.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Mobile.Entity.MobileEntity;

										
public interface MobileRepository extends JpaRepository <MobileEntity,Integer> {     //JPQL = Java Persistence Query Language
																					//JPA = Java Persistence API

@Query(value = "select max(price) from mobile_table",nativeQuery = true)     
	public Integer getMaxValue();

@Query(value = "select * from mobile_table where brand =?1", nativeQuery=true)
public List< MobileEntity >getBrand( String a);

@Query(value = "select * from mobile_table where price =?1", nativeQuery=true)
public List< MobileEntity >getPrice( Integer a);

	
@Query(value = "select * from mobile_table where price between ?1 and ?2", nativeQuery=true)
public List< MobileEntity >getPriceBetween( Integer a,Integer b);
	
@Query(value = "select e from MobileEntity e where e.brand =?1")
public List< MobileEntity >getBrandJpa( String a);

@Query(value = "select b from MobileEntity b where b.brand between ?1 and ?2")
public List< MobileEntity >getPriceBetweenJpa( Integer a,Integer b);

@Query(value = "select e from MobileEntity e where e.brand = ?1")
public List<MobileEntity> getExceptionBrand(String a);


@Query(value = "select e from MobileEntity e where e.price = ?1")
public List<MobileEntity> getExceptionPrice(Integer a);

}