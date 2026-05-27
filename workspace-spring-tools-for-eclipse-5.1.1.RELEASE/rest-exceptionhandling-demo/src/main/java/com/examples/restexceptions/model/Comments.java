package com.examples.restexceptions.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
@Entity
@Table(name="comments")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Comments {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // Add this line!
	@NotNull(message = "Cid is primary key, it should not be null")
	private int cid;
	
	@NotEmpty(message = "Comment is mandatory")
	private String comment;
	
	@NotEmpty(message = "Commenter is mandatory")
	private String commenter;
	
	// Removed @NotEmpty here as it doesn't work on int
	@Min(value = 1002, message = "pid must be greater than 1001") 
	private int pid;

	public Comments() {
		
	}
	public int getCid() {
		return cid;
	}

	public Comments(@NotEmpty(message = "Cid is primary key, it should not be null") int cid,
			@NotEmpty(message = "Comment is mandatory") String comment,
			@NotEmpty(message = "Commenter is mandatory") String commenter,
			@NotEmpty(message = " pid must be provided") @Min(value = 1001, message = "postid must be greater than 1001") int pid) {
		super();
		this.cid = cid;
		this.comment = comment;
		this.commenter = commenter;
		this.pid = pid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public String getCommenter() {
		return commenter;
	}

	public void setCommenter(String commenter) {
		this.commenter = commenter;
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}
 
}