package com.allopts.ottapplication.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.allopts.ottapplication.content.Content;

public interface ContentRepository extends JpaRepository<Content, Long>{

}
