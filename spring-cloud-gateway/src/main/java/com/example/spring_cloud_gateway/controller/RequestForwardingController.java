package com.example.spring_cloud_gateway.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/client")
public class RequestForwardingController {

    private final RestTemplate restTemplate;

    @Value("${courseraclone.service.url}")
    private String courseraCloneUrl;

    public RequestForwardingController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    // ---------- STUDENT APIs ----------

    @PostMapping("/addStudent")
    public ResponseEntity<?> addStudent(@RequestBody Object student) {
        String url = courseraCloneUrl + "/addStudent";
        return restTemplate.postForEntity(url, student, Object.class);
    }

    @PostMapping("/addStudents")
    public ResponseEntity<?> addStudents(@RequestBody List<Object> students) {
        String url = courseraCloneUrl + "/addStudents";
        return restTemplate.postForEntity(url, students, Object.class);
    }

    @GetMapping("/students")
    public ResponseEntity<?> getAllStudents() {
        String url = courseraCloneUrl + "/students";
        return restTemplate.getForEntity(url, Object.class);
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable int id) {
        String url = courseraCloneUrl + "/student/" + id;
        return restTemplate.getForEntity(url, Object.class);
    }

    @PutMapping("/updatestudent")
    public ResponseEntity<?> updateStudent(@RequestBody Object student) {
        String url = courseraCloneUrl + "/updatestudent";
        restTemplate.put(url, student);
        return ResponseEntity.ok("Student updated successfully");
    }

    @PutMapping("/student/{id}/assignCourses")
    public ResponseEntity<?> assignCourses(@PathVariable int id, @RequestBody Set<Integer> courseIds) {
        String url = courseraCloneUrl + "/student/" + id + "/assignCourses";
        restTemplate.put(url, courseIds);
        return ResponseEntity.ok("Courses assigned successfully");
    }

    @DeleteMapping("/student/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable int id) {
        String url = courseraCloneUrl + "/student/" + id;
        restTemplate.delete(url);
        return ResponseEntity.ok("Student deleted successfully");
    }

    // ---------- COURSE APIs ----------

    @PostMapping("/addCourse")
    public ResponseEntity<?> addCourse(@RequestBody Object course) {
        String url = courseraCloneUrl + "/addCourse";
        return restTemplate.postForEntity(url, course, Object.class);
    }

    @PostMapping("/addCourses")
    public ResponseEntity<?> addCourses(@RequestBody List<Object> courses) {
        String url = courseraCloneUrl + "/addCourses";
        return restTemplate.postForEntity(url, courses, Object.class);
    }

    @GetMapping("/courses")
    public ResponseEntity<?> getAllCourses() {
        String url = courseraCloneUrl + "/courses";
        return restTemplate.getForEntity(url, Object.class);
    }
}
