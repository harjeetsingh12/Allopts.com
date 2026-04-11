package com.allopts.ottapplication.content;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "content")
public class Content {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String title;
	private String description;
	private String genre;
	private String videoUrl;
	private String thumbnailUrl;

	public Content(String title, String description, String genre, String videoUrl, String thumbnailUrl) {
		super();
		this.title = title;
		this.description = description;
		this.genre = genre;
		this.videoUrl = videoUrl;
		this.thumbnailUrl = thumbnailUrl;
	}

	public Content() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getGenre() {
		return genre;
	}

	public void setGenre(String genre) {
		this.genre = genre;
	}

	public String getVideoUrl() {
		return videoUrl;
	}

	public void setVideoUrl(String videoUrl) {
		this.videoUrl = videoUrl;
	}

	public String getThumbnailUrl() {
		return thumbnailUrl;
	}

	public void setThumbnailUrl(String thumbnailUrl) {
		this.thumbnailUrl = thumbnailUrl;
	}

	@Override
	public String toString() {
		return "Content [id=" + id + ", title=" + title + ", description=" + description + ", genre=" + genre
				+ ", videoUrl=" + videoUrl + ", thumbnailUrl=" + thumbnailUrl + "]";
	}




}
