package in.ashokit.exception;

public class UserNotFoundException extends RuntimeException{  //this is user defined exception class- create own exception in java by extending runtimeException & then u can write one constructor
	
	public UserNotFoundException(String msg) { //constructor of this user defined exception & take some msg & pass to super() class.
		super(msg);
	}

}
//this is called used defined exception in java. depends on requirement sometimes we get predefined exception & sometime we through user defined exception.