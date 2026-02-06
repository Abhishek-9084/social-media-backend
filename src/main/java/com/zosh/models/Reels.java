package com.zosh.models;

import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;


@Entity
public class Reels {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	
	private String title;
	
	private String vidoe;
	
	@ManyToOne
	private User user;
	
	

	public Reels() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

	public Reels(Integer id, String title, String vidoe, User user) {
		super();
		this.id = id;
		this.title = title;
		this.vidoe = vidoe;
		this.user = user;
	}



	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getVideo() {
		return vidoe;
	}

	public void setVideo(String vidoe) {
		this.vidoe = vidoe;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}


	
	
	

}
