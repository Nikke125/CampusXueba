package com.xueba.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

@RestController
public class QuestionController {

    @GetMapping("/api/questions")
    public List<Map<String, String>> getQuestions() {
        List<Map<String, String>> list = new ArrayList<>();
        list.add(makeItem("1", "【高数】2025期末真题卷", "难度：⭐⭐⭐⭐ | 积分+5"));
        list.add(makeItem("2", "【思修】重点背诵简单版", "难度：⭐⭐ | 积分+2"));
        list.add(makeItem("3", "【C语言】指针专项练习", "难度：⭐⭐⭐ | 积分+3"));
        list.add(makeItem("4", "【大物】实验报告数据处理", "难度：⭐⭐ | 积分+2"));
        return list;
    }

    @GetMapping("/api/courses")
    public List<Map<String, String>> getCourses() {
        List<Map<String, String>> list = new ArrayList<>();
        list.add(makeItem("101", "张宇高数基础班-第一讲", "时长：45分钟 | 播放：1.2w"));
        list.add(makeItem("102", "英语四级听力突击训练", "时长：30分钟 | 播放：8k"));
        list.add(makeItem("103", "计算机二级Office速成", "时长：60分钟 | 播放：5k"));
        return list;
    }

    private Map<String, String> makeItem(String id, String title, String desc) {
        Map<String, String> map = new HashMap<>();
        map.put("id", id);
        map.put("title", title);
        map.put("desc", desc);
        return map;
    }
}