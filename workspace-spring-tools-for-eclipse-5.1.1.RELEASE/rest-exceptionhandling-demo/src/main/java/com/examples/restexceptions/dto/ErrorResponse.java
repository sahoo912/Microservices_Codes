package com.examples.restexceptions.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorResponse {
	
	String error;
	LocalDateTime datetime;
	
	public ErrorResponse() {
		
	}
	public String getError() {
		return error;
	}
	public void setError(String error) {
		this.error = error;
	}
	public LocalDateTime getDatetime() {
		return datetime;
	}
	public void setDatetime(LocalDateTime datetime) {
		this.datetime = datetime;
	}
	public ErrorResponse(String error, LocalDateTime datetime) {
		super();
		this.error = error;
		this.datetime = datetime;
	}
 
}