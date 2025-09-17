package com;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller { //use website or postman(GET) =  http://localhost:8080/get
	@GetMapping(value = "/get")
	public String getHello() {
		return "Hello MUTHARASU";
	}
	@GetMapping(value = "/getNum/{a}")    //http://localhost:8080/getNum/45
	public Integer getNum(@PathVariable Integer a) {
		return a;
	}
	
	@GetMapping(value = "/get1/{a}") //use website or postman(GET) = http://localhost:8080/get1/HONEST
	public String getHello1(@PathVariable String a) {
		return a;
	}
	
	@GetMapping(value = "/get2") // use website or postman(GET) = http://localhost:8080/get2?a=MOM SUMATHI
	public String getHello2(@RequestParam String a) {
		return a;
	}

	
	@GetMapping(value = "/getRP")   //use website or postman(GET) = http://localhost:8080/getRP?m=PEARL GOVT
	public String getRP(@RequestParam String m) {
		return "M45 =>"+" "+m;
	}

	@GetMapping(value = "/getName/{a}") //use website or postman(GET) =  http://localhost:8080/getName/PEARL GOVT
	public String getName(@PathVariable String a) {
		return "MUTHARASU" + " " + a;
	}

	@GetMapping(value = "/getlogin") // use website = http://localhost:8080/getlogin?username=OneSoft&password=9040
	public String getLogin(@RequestParam String username, @RequestParam String password) {
		if (username.equals("OneSoft") && password.equals("9040")) {
			return "Login Successfull";
		} else {
			return "Access Denied";
		}
	}
	
	@GetMapping(value = "/getlogin1/{username}") // use website or postman(GET) = http://localhost:8080/getlogin1/OneSoft?password=9040
	public String getLogin1(@PathVariable String username, @RequestParam String password) {
		if (username.equals("OneSoft") && password.equals("9040")) {
			return "Login Successfull";
		} else {
			return "Access Denied";
		}
	}

	@GetMapping(value = "/getMax/{a}/{b}") //use website =  http://localhost:8080/getMax/1500/2000
	public int getMax(@PathVariable int a, @PathVariable int b) {
		if (a > b) {
			return a;
		} else {
			return b;
		}
	}

	@GetMapping(value = "/getEmp") //use postman =  http://localhost:8080/getEmp
	public Employee getEmpObj(@RequestBody Employee a) {
		return a;
	}

	@GetMapping(value = "/getEmpList") //use postman =  http://localhost:8080/getEmpList
	public List<Employee> getEmpObjList(@RequestBody List<Employee> a) {
		return a;
	}

	@GetMapping(value = "/getEmpListSum") //use postman =  http://localhost:8080/getEmpListSum?a=5,4,1,2,8,20
	public Integer getEmpObjListSum(@RequestParam List<Integer> a) {
		Integer sum = 0;
		for (int i = 0; i < a.size(); i++) {
			sum = sum + a.get(i);
		}
		return sum;
	}

	@GetMapping(value = "/getEmpListMax") //use postman =  http://localhost:8080/getEmpListMax?a=1,2,3,4,5,6,7
	public Integer getEmpObjListMax(@RequestParam List<Integer> a) {
		Integer max = 0;
		for (int i = 0; i < a.size(); i++) {
			if (a.get(i) > max) {
				max = a.get(i);
			}
		}
		return max;
	}

	@GetMapping(value = "/getEmpListSalary") //use postman =  http://localhost:8080/getEmpListSalary
	public Employee getEmpObjListSalary(@RequestBody List<Employee> a) {
		return a.stream().max(Comparator.comparing(Employee::getSalary)).get();
	}

	@GetMapping(value = "/getEmpListSalaryM") // use postman = http://localhost:8080/getEmpListSalaryM 
	public List<Employee> getEmpObjListSalaryM(@RequestBody List<Employee> a) {
		return a.stream().filter(x -> x.getSalary() > 30000).collect(Collectors.toList());
	}

	@GetMapping(value = "/getName") //use postman =  http http://localhost:8080/getName?a=MUTHARASUM
	public String getLetter(@RequestParam String a) {
		if (a.charAt(0) == a.charAt(a.length() - 1)) {
			return "First&Last Same";
		} else {
			return "Not Same";
		}
	}
}