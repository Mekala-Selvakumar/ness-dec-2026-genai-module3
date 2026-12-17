package com.learn.genaispringdemo.dto;

import java.util.List;

public class TopicResponse {
    private String title;
    private List<String> points;
    
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public List<String> getPoints() {
		return points;
	}
	public void setPoints(List<String> points) {
		this.points = points;
	}
	@Override
	public String toString() {
		return "TopicResponse [title=" + title + ", points=" + points + "]";
	}
    

}
