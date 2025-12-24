package com.example.duckduckgo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class RelatedTopicDto {
    @JsonProperty("FirstURL")
    private String firstUrl;

    @JsonProperty("Icon")
    private IconDto icon;

    @JsonProperty("Result")
    private String result;

    @JsonProperty("Text")
    private String text;

    @JsonProperty("Name")
    private String name;

    @JsonProperty("Topics")
    private List<RelatedTopicDto> topics;

    public RelatedTopicDto() {}

    public String getFirstUrl() {
        return firstUrl;
    }

    public void setFirstUrl(String firstUrl) {
        this.firstUrl = firstUrl;
    }

    public IconDto getIcon() {
        return icon;
    }

    public void setIcon(IconDto icon) {
        this.icon = icon;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<RelatedTopicDto> getTopics() {
        return topics;
    }

    public void setTopics(List<RelatedTopicDto> topics) {
        this.topics = topics;
    }
}
