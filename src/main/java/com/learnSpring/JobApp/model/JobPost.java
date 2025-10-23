package com.learnSpring.JobApp.model;
//package com.learnSpring.JobApp.model;
//import jakarta.persistence.Entity;
//import lombok.*;
//import org.springframework.boot.autoconfigure.domain.EntityScan;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//@Component
//@Getter
//@Setter
//@Entity
//
//public class JobPost {
//    private int postId;
//    private String postProfile;
//    private String postDesc;
//    private int reqExperience;
//    private List<String> postTechStack;
//}
import java.util.List;
import jakarta.persistence.Entity;
import org.springframework.stereotype.Component;

@Entity
@Component
public class JobPost {
    private int postId;
    private String postProfile;
    private String postDesc;
    private int reqExperience;
    private List<String> postTechStack;

    // No-args constructor (from @NoArgsConstructor)
    public JobPost() {
    }

    // All-args constructor (from @AllArgsConstructor)
    public JobPost(int postId, String postProfile, String postDesc, int reqExperience, List<String> postTechStack) {
        this.postId = postId;
        this.postProfile = postProfile;
        this.postDesc = postDesc;
        this.reqExperience = reqExperience;
        this.postTechStack = postTechStack;
    }

    // --- Getters (from @Getter or @Data) ---

    public int getPostId() {
        return postId;
    }

    public String getPostProfile() {
        return postProfile;
    }

    public String getPostDesc() {
        return postDesc;
    }

    public int getReqExperience() {
        return reqExperience;
    }

    public List<String> getPostTechStack() {
        return postTechStack;
    }

    // --- Setters (from @Setter or @Data) ---

    public void setPostId(int postId) {
        this.postId = postId;
    }

    public void setPostProfile(String postProfile) {
        this.postProfile = postProfile;
    }

    public void setPostDesc(String postDesc) {
        this.postDesc = postDesc;
    }

    public void setReqExperience(int reqExperience) {
        this.reqExperience = reqExperience;
    }

    public void setPostTechStack(List<String> postTechStack) {
        this.postTechStack = postTechStack;
    }

    // @Data also generates equals(), hashCode(), and toString()
}