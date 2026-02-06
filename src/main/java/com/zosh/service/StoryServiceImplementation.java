package com.zosh.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zosh.models.Story;
import com.zosh.models.User;
import com.zosh.repository.StoryRepository;
@Service
public class StoryServiceImplementation implements StoryService {
	@Autowired
	private StoryRepository storyRepository;
	@Autowired
	private UserService userService;
	

	@Override
	public Story createStory(Story story, User user) {
		// TODO Auto-generated method stub
		Story createdStory = new Story();
		
		createdStory.setImage(story.getImage());
		createdStory.setCaptions(story.getCaptions());
		createdStory.setUser(user);
		createdStory.setTimestamp(LocalDateTime.now());
	
		return storyRepository.save(createdStory);
	}

	@Override
	public List<Story> findStoryByUserId(Integer userId) throws Exception {
		// TODO Auto-generated method stub
		User user = userService.findUserById(userId);
		
		
		return storyRepository.findByUserId(userId);
	}

}
