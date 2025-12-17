package com.mkonnect.facebookproject.dto;

public class CommonDto {
	
	private String id;
	private String message;
	private String total_like_count;
	private String reaction;
	private String commentFrom;
	
	public String getCommentFrom() {
		return commentFrom;
	}
	public void setCommentFrom(String commentFrom) {
		this.commentFrom = commentFrom;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getTotal_like_count() {
		return total_like_count;
	}
	public void setTotal_like_count(String total_like_count) {
		this.total_like_count = total_like_count;
	}
	public String getReaction() {
		return reaction;
	}
	public void setReaction(String reaction) {
		this.reaction = reaction;
	}
	@Override
	public String toString() {
		return "CommonDto [id=" + id + ", message=" + message + ", total_like_count=" + total_like_count + ", reaction="
				+ reaction + "]";
	}
	
	

}
