package com.jsp.exceptionClasses;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class ResourceNotFoundException extends RuntimeException {
	private String resourceName;
	private String message;

	@Override
	public String getMessage() {
		return message;
	}

	public String getResourceName() {
		return resourceName;
	}

}
