package com.mkonnect.facebookproject.service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

import org.apache.catalina.mapper.Mapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriComponentsBuilder;

import com.mkonnect.facebookproject.dto.CommonDto;
import com.mkonnect.facebookproject.util.MultipartInputStreamFileResource;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.util.UriComponentsBuilder;

@Service
public class FacebookService {

	@Value("${facebook.page.id}")
	private String pageId;

	@Value("${facebook.page.token}")
	private String accessToken;

	@Value("${facebook.graph.url}")
	private String graphApi;

	private final RestTemplate restTemplate = new RestTemplate();
	private final ObjectMapper mapper = new ObjectMapper();
	private final CommonDto dto = new CommonDto();

	public String createPost(String message) {
		String url = graphApi + "/" + pageId + "/feed?message=" + message + "&access_token=" + accessToken;
		String response = restTemplate.postForObject(url, null, String.class);

		 try {
		        JsonNode root = mapper.readTree(response);
		        JsonNode idNode = root.path("id");

		        if (!idNode.isMissingNode() && !idNode.asText().isEmpty()) {
		            return "Post created successfully with ID: " + idNode.asText();
		        } else {
		            return "Failed to create post: ID not returned";
		        }
		    } catch (Exception ex) {
		        return "Failed to create post: " + ex.getMessage();
		    }
	}
	
	public List<CommonDto> getComments(String postId) {
		
		String url = graphApi + "/" +postId +"/comments?fields=id,message,from&access_token="+accessToken;
		String response = restTemplate.getForObject(url, String.class);

		List<CommonDto> list = new ArrayList<>();

        try {
            JsonNode root = mapper.readTree(response);
            JsonNode data = root.path("data");

            if (data.isArray()) {
                for (JsonNode node : data) {
                    dto.setId(node.path("id").asText());
                    dto.setMessage(node.path("message").asText()); 
                    dto.setCommentFrom(node.path("from").path("name").asText());
                    list.add(dto);
                }
            }
        } catch (Exception ex) {
            throw new RuntimeException("Error parsing Facebook response", ex);
        }

        return list;
	}
	
	
	
	
	public String uploadImage(MultipartFile image, String caption) {
        try {
            String url = graphApi + "/" + pageId + "/photos";

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.MULTIPART_FORM_DATA);

            MultiValueMap<String, Object> body = new LinkedMultiValueMap<>();
            body.add("source", new MultipartInputStreamFileResource(image.getInputStream(), image.getOriginalFilename()));
            if (caption != null) body.add("caption", caption);
            body.add("access_token", accessToken);

            HttpEntity<MultiValueMap<String, Object>> request = new HttpEntity<>(body, headers);

            return restTemplate.postForObject(url, request, String.class);

        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }        
        
    }

	public List<CommonDto> getLikes(String postId) {
		String url = graphApi + "/" + postId + "?fields=reactions.summary(true)&access_token=" + accessToken;
		String response =  restTemplate.getForObject(url, String.class);
		List<CommonDto> list = new ArrayList<>();

        try {
            JsonNode root = mapper.readTree(response);
            JsonNode data = root.path("reactions").path("data");
            JsonNode summery = root.path("reactions").path("summary");
              
                    dto.setTotal_like_count((summery.path("total_count").asText()));
                    if (data.isArray()) {
                        for (JsonNode node : data) {
                        	 dto.setReaction(node.path("type").asText()); 
                        }
                    }
                        
                    list.add(dto);
       
        } catch (Exception ex) {
            throw new RuntimeException("Error parsing Facebook response", ex);
        }

        return list;
	}
}
