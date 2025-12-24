package com.example.duckduckgo.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@JsonIgnoreProperties(ignoreUnknown = true)
public class SearchResponse {
    @JsonProperty("Abstract")
    private String abstractText;

    @JsonProperty("AbstractSource")
    private String abstractSource;

    @JsonProperty("AbstractText")
    private String abstractTextFull;

    @JsonProperty("AbstractURL")
    private String abstractUrl;

    @JsonProperty("Answer")
    private String answer;

    @JsonProperty("AnswerType")
    private String answerType;

    @JsonProperty("Definition")
    private String definition;

    @JsonProperty("DefinitionSource")
    private String definitionSource;

    @JsonProperty("DefinitionURL")
    private String definitionUrl;

    @JsonProperty("Entity")
    private String entity;

    @JsonProperty("Heading")
    private String heading;

    @JsonProperty("Image")
    private String image;

    @JsonProperty("ImageHeight")
    private Integer imageHeight;

    @JsonProperty("ImageIsLogo")
    private Integer imageIsLogo;

    @JsonProperty("ImageWidth")
    private Integer imageWidth;

    @JsonProperty("Infobox")
    private Object infobox;

    @JsonProperty("Redirect")
    private String redirect;

    @JsonProperty("RelatedTopics")
    private List<RelatedTopicDto> relatedTopics;

    @JsonProperty("Results")
    private List<Map<String, Object>> results;

    @JsonProperty("Type")
    private String type;

    @JsonProperty("meta")
    private Map<String, Object> meta;

    public SearchResponse() {}

    // Getters and Setters
    public String getAbstractText() {
        return abstractText;
    }

    public void setAbstractText(String abstractText) {
        this.abstractText = abstractText;
    }

    public String getAbstractSource() {
        return abstractSource;
    }

    public void setAbstractSource(String abstractSource) {
        this.abstractSource = abstractSource;
    }

    public String getAbstractTextFull() {
        return abstractTextFull;
    }

    public void setAbstractTextFull(String abstractTextFull) {
        this.abstractTextFull = abstractTextFull;
    }

    public String getAbstractUrl() {
        return abstractUrl;
    }

    public void setAbstractUrl(String abstractUrl) {
        this.abstractUrl = abstractUrl;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getAnswerType() {
        return answerType;
    }

    public void setAnswerType(String answerType) {
        this.answerType = answerType;
    }

    public String getDefinition() {
        return definition;
    }

    public void setDefinition(String definition) {
        this.definition = definition;
    }

    public String getDefinitionSource() {
        return definitionSource;
    }

    public void setDefinitionSource(String definitionSource) {
        this.definitionSource = definitionSource;
    }

    public String getDefinitionUrl() {
        return definitionUrl;
    }

    public void setDefinitionUrl(String definitionUrl) {
        this.definitionUrl = definitionUrl;
    }

    public String getEntity() {
        return entity;
    }

    public void setEntity(String entity) {
        this.entity = entity;
    }

    public String getHeading() {
        return heading;
    }

    public void setHeading(String heading) {
        this.heading = heading;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Integer getImageHeight() {
        return imageHeight;
    }

    public void setImageHeight(Integer imageHeight) {
        this.imageHeight = imageHeight;
    }

    public Integer getImageIsLogo() {
        return imageIsLogo;
    }

    public void setImageIsLogo(Integer imageIsLogo) {
        this.imageIsLogo = imageIsLogo;
    }

    public Integer getImageWidth() {
        return imageWidth;
    }

    public void setImageWidth(Integer imageWidth) {
        this.imageWidth = imageWidth;
    }

    public Object getInfobox() {
        return infobox;
    }

    public void setInfobox(Object infobox) {
        this.infobox = infobox;
    }

    public String getRedirect() {
        return redirect;
    }

    public void setRedirect(String redirect) {
        this.redirect = redirect;
    }

    public List<RelatedTopicDto> getRelatedTopics() {
        return relatedTopics;
    }

    public void setRelatedTopics(List<RelatedTopicDto> relatedTopics) {
        this.relatedTopics = relatedTopics;
    }

    public List<Map<String, Object>> getResults() {
        return results;
    }

    public void setResults(List<Map<String, Object>> results) {
        this.results = results;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Map<String, Object> getMeta() {
        return meta;
    }

    public void setMeta(Map<String, Object> meta) {
        this.meta = meta;
    }
}
