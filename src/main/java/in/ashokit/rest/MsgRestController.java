package in.ashokit.rest;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ashokit.exception.ExInfo;

@RestController
public class MsgRestController {

	@GetMapping("/welcome")
	public ResponseEntity<String> getWelcomeMsg(){
		
		String msg="Welcome to Ashok IT...";
		
		int i=10/0;
		
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}
	
	@GetMapping("/greet")
	public ResponseEntity<String> greetMsg(){
		
		String msg="Good Morning..!!";
		
		String s=null;  //when ever we perform any operation on null value then it give null pointer exception.
		s.length();
		
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}
	
	//@ExceptionHandler - represent for which exception this method should be executed. used to represent our method as a exception handler method.
	//this is global exception handler for this class only
	//@ExceptionHandler - internally boot is going to check wherever exception occur is there any handler available & what is the handler is that applicable for all the exception then execute below logic accordingly.
//	@ExceptionHandler(exception=Exception.class)   //'Exception' is a global exception which is parent class of all the exception occur in application. //means whenever in this restController class wherever exception occur then this handler method should be executed
//	public ResponseEntity<ExInfo> handleEx(Exception e){  //whenever exception occur execute this method
//		
//		ExInfo exInfo=new ExInfo();   //whenever exception occur i want to send below data to consumer
//		
//		exInfo.setExCode("Ex001");            //for every exception some code will be available in the respective project.
//		exInfo.setMsg(e.getMessage());
//		exInfo.setExDate(LocalDateTime.now());
//		
//		return new ResponseEntity<ExInfo>(exInfo, HttpStatus.INTERNAL_SERVER_ERROR);
//	}
	
	
//	@ExceptionHandler(exception=NullPointerException.class)
//	public ResponseEntity<ExInfo> handleEx(NullPointerException e){  //whenever null pointer exception occur in any method then only this handler will be executed
}

//class level exception we have to keep in controller / restController as it is a web api so not keep in service class.