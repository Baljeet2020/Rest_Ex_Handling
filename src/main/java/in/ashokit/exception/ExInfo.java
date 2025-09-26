package in.ashokit.exception;

import java.time.LocalDateTime;

import lombok.Data;

@Data     
public class ExInfo { //this class represent exception details - whenever some exception occurs in application then it send exception details to consumer/client in understandable format(json).a kind of dto class
	private String exCode;
	private String msg;
	private LocalDateTime exDate;
}
