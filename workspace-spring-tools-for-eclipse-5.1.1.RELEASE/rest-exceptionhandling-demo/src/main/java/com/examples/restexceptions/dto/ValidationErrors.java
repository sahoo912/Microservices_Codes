package com.examples.restexceptions.dto;

import java.time.LocalDateTime;
import java.util.Map;
 
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ValidationErrors {
	
	Map<String,String> error;
	LocalDateTime localDateTime;
	
	public ValidationErrors() {
		
	}
	public Map<String, String> getError() {
		return error;
	}
	public void setError(Map<String, String> error) {
		this.error = error;
	}
	public LocalDateTime getLocalDateTime() {
		return localDateTime;
	}
	public void setLocalDateTime(LocalDateTime localDateTime) {
		this.localDateTime = localDateTime;
	}
	public ValidationErrors(Map<String, String> error, LocalDateTime localDateTime) {
		super();
		this.error = error;
		this.localDateTime = localDateTime;
	}
 
}