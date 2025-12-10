package com.wipro.cris.util;

import com.wipro.cris.entity.*;
import com.wipro.cris.service.CitizenRecordService;
import java.lang.Exception;

public class InvalidCitizenOperationException extends Exception{

	public InvalidCitizenOperationException(String message) {
		super(message);
	}
	

}
