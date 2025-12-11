package com.RestApi.CustomException;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;

public class ProductNotFoundException extends RuntimeException {
	
	
		
		private HttpStatus status;
		private LocalDateTime timestamp;
		private String message;
		
		
		public ProductNotFoundException(String message) {
	        super(message);
	        this.message = message;
	        this.status = HttpStatus.NOT_FOUND; // Default to 404
	        this.timestamp = LocalDateTime.now(); // Set time immediately when error occurs
	    }
		
		

	    // Constructor that allows custom Status Code (optional)
	    public ProductNotFoundException(String message, HttpStatus status) {
	        super(message);
	        this.message = message;
	        this.status = status;
	        this.timestamp = LocalDateTime.now();
	    }
	    
	    
	    

		public HttpStatus getStatus() {
			return status;
		}

		public void setStatus(HttpStatus status) {
			this.status = status;
		}

		public LocalDateTime getTimestamp() {
			return timestamp;
		}

		public void setTimestamp(LocalDateTime timestamp) {
			this.timestamp = timestamp;
		}

		public String getMessage() {
			return message;
		}

		public void setMessage(String message) {
			this.message = message;
		}

		@Override
		public String toString() {
			return "ProductNotFoundException [status=" + status + ", timestamp=" + timestamp + ", message=" + message
					+ "]";
		}
		
		
		
		
		
		
		
		
		
		
		
		

}
