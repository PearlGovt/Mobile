package com.Mobile.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GlobalExceptionHandle.NameNotFoundException;
import com.Mobile.Entity.MobileEntity;
import com.Mobile.Service.MobileService;

@RestController     //@RestController = A special controller in Spring Boot that handles HTTP requests (GET, POST, PUT, DELETE) and returns data (like JSON or String) directly to the client.
@RequestMapping(value = "/mob/api")   // url end point
public class MobileController {
	@Autowired
	MobileService ms;
    // call Method use endpoint name set
	@PostMapping(value = "/postValue")      // use(POST) postman ,mysql = http://localhost:8787/mob/api/postValue
	public String postAll(@RequestBody List<MobileEntity> a) {
		return ms.postAll(a);
	}

	@GetMapping(value = "/getValue")       //use (GET) post = http://localhost:8787/mob/api/getValue
	public List<MobileEntity> getAll() {
		return ms.getAll();
	}

	@GetMapping(value = "/optionalGet/{id}") // use (GET) postman (only one id detail print) = http://localhost:8787/mob/api/optionalGet/47
	public Optional<MobileEntity> getIds(@PathVariable Integer id) {
		return ms.getIds(id);
	}

	@GetMapping(value = "/getValue/{id}") // use (GET) postman (only one id detail print) = http://localhost:8787/mob/api/getValue/45
	public MobileEntity getId(@PathVariable Integer id) {
		return ms.getId(id);
	}

	@PutMapping(value = "/putObj/{a}") // use (PUT)postman,sql = one object or one object value change
	
	public String putValue(@RequestBody MobileEntity m, @PathVariable Integer a) {
		return ms.putValue(m, a);
	}

	@PutMapping(value = "/changeValue/{c}") // use (PUT)postman,sql = object inside one value change
	public String changeValue(@RequestBody MobileEntity m, @PathVariable Integer c) {
		return ms.changeValue(m, c);
	}
	@PutMapping(value = "/")

	@DeleteMapping(value = "/deleteId/{d}") // use(DELETE)postman,sql = one id delete
	public String deleteId(@RequestBody MobileEntity m, @PathVariable Integer d) {
		return ms.deleteId(m, d);
	}
	@DeleteMapping(value = "/deleteAllId")     //use (DELETE) postman,sql = delete All object data
	public String deleteAll() {
		return ms.deleteAll();
	}
	@GetMapping(value = "/getMax")
	public MobileEntity getMax() {
		return ms.getMax();
	}
	@GetMapping(value = "/getBrandSort")
	public List<MobileEntity> getBrandSort() {
		return ms.getBrandSort();
	}

	@GetMapping(value = "/getColorCount")
	public Long getColorCount() {
		return ms.getColorCount();
	}
	@GetMapping(value = "/getMaxValue")
	public Integer getMaxValue() {
		return ms.getMaxValue();
	}
	@GetMapping(value = "/getBrand/{a}")   //http:// use postman = localhost:8787/mob/api/getBrand/oppo
	public List<MobileEntity> getBrand(@PathVariable String a) {
		return ms.getBrand(a);
	}
	
	@GetMapping(value = "/getPrice/{a}")   // use postman = http://localhost:8787/mob/api/getPrice/70000
	public List<MobileEntity> getPrice(@PathVariable Integer a) {
		return ms.getPrice(a);
	}

	
	@GetMapping(value = "/getPriceBetween/{a}/{b}")  //use postman = http://localhost:8787/mob/api/getPriceBetween/30000/50000
	public List<MobileEntity> getPriceBetween(@PathVariable Integer a,@PathVariable Integer b) {
		return ms.getPriceBetween(a,b);
	}
	
	@GetMapping(value = "/getBrandJpa/{a}")   //use postman = http://localhost:8787/mob/api/getBrandJpa/vivo
	public List<MobileEntity> getBrandJpa(@PathVariable String a) {
		return ms.getBrandJpa(a);
	}
	
	@GetMapping(value = "/getPriceBetweenJpa/{a}/{b}")  //use postman =  
	public List<MobileEntity> getPriceBetweenJpa(@PathVariable Integer a,@PathVariable Integer b) {
		return ms.getPriceBetween(a,b);
	}
	@GetMapping(value ="/getExceptionBrand/{a}")   //use(GET) postman = http://localhost:8787/mob/api/getExceptionBrand/onePlus
	public List <MobileEntity> getExceptionBrand(@PathVariable String a) throws NameNotFoundException {
		return ms.getExceptionBrand(a);
	}
	
	@GetMapping(value ="/getExceptionPrice/{a}")    // use(GET) postman = http://localhost:8787/mob/api/getExceptionPrice/70000
	public List <MobileEntity> getExceptionPrice(@PathVariable Integer a) throws NameNotFoundException {
		return ms.getExceptionPrice(a);
	}
 

}
