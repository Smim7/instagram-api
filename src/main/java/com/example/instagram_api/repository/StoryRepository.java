package com.example.instagram_api.repository;

import com.example.instagram_api.model.Story;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StoryRepository extends JpaRepository <Story,Integer>{
}
