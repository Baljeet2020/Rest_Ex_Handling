package in.ashokit.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

public class ProductRestController {

	@GetMapping("/product")
	public ResponseEntity<String> getProductMsg(){
		
		String msg="Iphone cost is 80,000";
		
		int i=10/0;
		
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}
}
