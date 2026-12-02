package com.gyojincompany.home.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Board {
	
	private Long id;
	
	private String title;
	
	private String content;
	
	@ManyToOne
	private SiteUser author;

}
