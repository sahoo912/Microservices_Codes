package com.examples.security.entity;

import jakarta.persistence.*;
//import lombok.*;
 
@Entity
@Table(name = "user_authority")

public class UserAuthority {
	
	public UserAuthority() {
		
	}
	
	
    public UserAuthority(Long id, String authority, UserAccount user) {
		super();
		this.id = id;
		this.authority = authority;
		this.user = user;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAuthority() {
		return authority;
	}

	public void setAuthority(String authority) {
		this.authority = authority;
	}

	public UserAccount getUser() {
		return user;
	}

	public void setUser(UserAccount user) {
		this.user = user;
	}


	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    // e.g., ROLE_USER, ROLE_ADMIN
    @Column(nullable=false, length=100)
    private String authority;
 
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable=false)
    private UserAccount user;
}
