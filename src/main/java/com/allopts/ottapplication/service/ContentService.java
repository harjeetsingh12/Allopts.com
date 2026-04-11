package com.allopts.ottapplication.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.allopts.ottapplication.content.Content;
import com.allopts.ottapplication.repository.ContentRepository;

@Service
public class ContentService {
	@Autowired
	private ContentRepository contentRepository;

	public List<Content> getAllContent(){
		return contentRepository.findAll();
	}

	public Content saveContentDetails(Content content) {
		//		if (content.getTitle() == null || content.getTitle().isBlank()) {
		//	        throw new IllegalArgumentException("Title is required");
		//	    }
		//  if(content.getTitle() == null || content.getTitle().isBlank()) throw new IllegalArgumentException("")
		Content newContent = new Content();
		newContent.setTitle(content.getTitle());
		newContent.setGenre(content.getGenre());
		newContent.setDescription(content.getDescription());
		newContent.setVideoUrl(content.getVideoUrl());
		newContent.setThumbnailUrl(content.getThumbnailUrl());

		return contentRepository.save(newContent);
	}

	public void deleteContent(long id) {
		contentRepository.deleteById(id);
	}
}
