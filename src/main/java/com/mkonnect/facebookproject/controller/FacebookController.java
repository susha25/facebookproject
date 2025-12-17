package com.mkonnect.facebookproject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.mkonnect.facebookproject.dto.CommonDto;
import com.mkonnect.facebookproject.service.FacebookService;

@RestController
@RequestMapping("/api/facebook")
public class FacebookController {
	
	@Autowired
    private FacebookService fbService;

    @PostMapping("/post")
    public String createPost(@RequestParam String message) {
        return fbService.createPost(message);
    }

    @GetMapping("/comments")
    public List<CommonDto> getComments(@RequestParam String postId) {
        return fbService.getComments(postId);
    }
    
    @PostMapping("/uploadImage")
    public String uploadImage(@RequestParam("image") MultipartFile image,
                              @RequestParam(required = false) String caption) {

        return fbService.uploadImage(image, caption);
    }

    @GetMapping("/likes")
    public List<CommonDto> getLikes(@RequestParam String postId) {
        return fbService.getLikes(postId);

    }
}
