package com.allopts.ottapplication.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.allopts.ottapplication.content.Content;
import com.allopts.ottapplication.service.ContentService;

@RestController
@Component
@RequestMapping("/content")
public class ContentController {

	@Autowired
	private ContentService contentService;

	@GetMapping("/listContent")
	public ResponseEntity<?> getAll() {
		try {
			List<Content> contentList = contentService.getAllContent();

			if (contentList.isEmpty()) {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No content found");
			}
			return ResponseEntity.ok(contentList);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Something went wrong");
		}
	}

	@PostMapping("/saveContent")
	public ResponseEntity<?> saveContentDetails(@RequestBody Content content) {
		try {
			Content savedContent = contentService.saveContentDetails(content);
			return ResponseEntity.status(HttpStatus.CREATED).body(savedContent);

		} catch (IllegalArgumentException e) {
			return ResponseEntity.badRequest().body(e.getMessage());

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body("Something went wrong");
		}
	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteContent(@PathVariable("id") long id){
		contentService.deleteContent(id);
		return ResponseEntity.status(HttpStatus.OK).body("Successfully Deleted Content");
	}
}
