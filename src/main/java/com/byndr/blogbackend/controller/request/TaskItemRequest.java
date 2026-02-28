package com.byndr.blogbackend.controller.request;


import com.byndr.blogbackend.enums.TaskIdentity;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TaskItemRequest {

    private TaskIdentity identity;

    private String dynamicTarget;

    private String contentUrl;

    private String description;
}
