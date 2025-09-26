package in.ashokit.exception;

import java.sql.SQLException;
import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice           //represent our class is a global exception handler - applicable for all the exception occur in the project & it is used for restAPI. if we use @ControllerAdvice then we get UI page as a response,it is for web based application & will not get response in json format
public class GlobalExHandler {  //keep all handler in restControllerAdvice bcz this represent our class as a global exception handler

	//if u write below handler method inside particular class that will become class based exception handler.
	//or if u write below method inside @RestControllerAdvice then it become global exception handler
	
	//when dedicated handler is not available then below super() class handler will be execute
	@ExceptionHandler(exception=Exception.class)  //@ExceptionHandler used to represent our method is a exception handler method, when particular exception occur this method executed & it will be represented by @ExceptionHandler //'Exception' is a global exception which is parent class of all the exception occur in application. //means whenever in this restController class exception occur then this handler method should be executed
	public ResponseEntity<ExInfo> handleEx(Exception e){ 
		
		ExInfo exInfo=new ExInfo();           
		
		exInfo.setExCode("Ex001");            
		exInfo.setMsg(e.getMessage());
		exInfo.setExDate(LocalDateTime.now());
		
		return new ResponseEntity<ExInfo>(exInfo, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	
	//for user defined exception, this method will be executed - 1st it will check particular exception handler if not available then it go for super() class exception
	@ExceptionHandler(exception=UserNotFoundException.class)          
	public ResponseEntity<ExInfo> handleUserNotFoundEx(UserNotFoundException e){ 
		
		ExInfo exInfo=new ExInfo();           
		
		exInfo.setExCode("Ex002");            
		exInfo.setMsg(e.getMessage());
		exInfo.setExDate(LocalDateTime.now());
		
		return new ResponseEntity<ExInfo>(exInfo, HttpStatus.BAD_REQUEST);  
	}
	
	@ExceptionHandler(exception=SQLException.class)          
	public ResponseEntity<ExInfo> handleSqlEx(SQLException e){ 
		
		ExInfo exInfo=new ExInfo();           
		
		exInfo.setExCode("Ex003");            
		exInfo.setMsg(e.getMessage());
		exInfo.setExDate(LocalDateTime.now());
		
		return new ResponseEntity<ExInfo>(exInfo, HttpStatus.INTERNAL_SERVER_ERROR);  
	}
	///By above ways u can create multiple handler exception according to project requirement
	
}
