package com.wipro.cris.util;

import com.wipro.cris.entity.*;
import com.wipro.cris.service.CitizenRecordService;
import java.lang.Exception;

public class DuplicateCitizenException extends Exception {
	public DuplicateCitizenException(String message) {
		super(message);
	}
	

}
