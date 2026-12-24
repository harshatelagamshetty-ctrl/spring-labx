package com.demo.Spring.AI.structured;

import com.google.common.eventbus.AllowConcurrentEvents;

import java.util.List;


public class CourseSummary {
    public String title;
    public String level;
    int estimatedHrs;
    List<String> learningOutcomes;

    public CourseSummary(String title, int estimatedHrs, String level, List<String> learningOutcomes) {
        this.title = title;
        this.estimatedHrs = estimatedHrs;
        this.level = level;
        this.learningOutcomes = learningOutcomes;
    }
}
