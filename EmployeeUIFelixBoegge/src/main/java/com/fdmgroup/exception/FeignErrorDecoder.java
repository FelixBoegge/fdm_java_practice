package com.fdmgroup.exception;

import java.io.IOException;

import org.springframework.stereotype.Component;

import feign.Response;
import feign.Util;
import feign.codec.ErrorDecoder;

@Component
public class FeignErrorDecoder implements ErrorDecoder {
	private ErrorDecoder errorDecoder = new Default();

	@Override
	public Exception decode(String methodKey, Response response) {
		String message = extractErrorMessage(response.body());
				
		switch (response.status()) {
		// 400_BAD_REQUEST
		case 400:
			return new InvalidEmployeeException(message);
		// 404_NOT_FOUND
		case 404:
			return new EmployeeException(message, Integer.toString(response.status()) + "_NOT_FOUND");
		// 409_CONFLICT
		case 409:
			return new EmployeeException(message, Integer.toString(response.status()) + "_CONFLICT");
		default:
			return errorDecoder.decode(methodKey, response);
		}
	}

	
	@SuppressWarnings("deprecation")
	private String extractErrorMessage(Response.Body body) {
		String responseBody = null;
		
		try {
            responseBody = Util.toString(body.asReader());
        } catch (IOException e) {
            e.printStackTrace();
        }
		return responseBody;
	}

}
