package com.trasng.aiinsights.dto;
import java.util.List;
public class InsightsResponse {
    private String module;
    private List<String> bullets;
    private List<String> suggestions;
    public InsightsResponse() {}
    public InsightsResponse(String module, List<String> bullets, List<String> suggestions) {
        this.module = module;
        this.bullets = bullets;
        this.suggestions = suggestions;
    }
    public String getModule() { return module; }
    public void setModule(String module) { this.module = module; }
    public List<String> getBullets() { return bullets; }
    public void setBullets(List<String> bullets) { this.bullets = bullets; }
    public List<String> getSuggestions() { return suggestions; }
    public void setSuggestions(List<String> suggestions) { this.suggestions = suggestions; }
}




