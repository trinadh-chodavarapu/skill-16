package com.example.studentcrud.controller;

import com.example.studentcrud.exception.ErrorResponse;
import com.example.studentcrud.model.Student;
import com.example.studentcrud.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@Tag(name = "Student Controller", description = "CRUD operations for managing student records")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // ==========================================
    // POST /students → Add a new student
    // ==========================================
    @Operation(
            summary = "Add a new student",
            description = "Creates a new student record in the database. All fields (name, email, course) are required."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "201",
                    description = "Student created successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class),
                            examples = @ExampleObject(
                                    name = "Created Student",
                                    value = "{\"id\": 1, \"name\": \"John Doe\", \"email\": \"john.doe@example.com\", \"course\": \"Computer Science\"}"
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error — invalid or missing fields",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class),
                            examples = @ExampleObject(
                                    name = "Validation Error",
                                    value = "{\"status\": 400, \"message\": \"Validation failed\", \"timestamp\": \"2026-03-18T08:30:00\", \"errors\": {\"name\": \"Name is required\", \"email\": \"Email should be valid\"}}"
                            )
                    )
            )
    })
    @PostMapping
    public ResponseEntity<Student> createStudent(
            @Valid @RequestBody Student student) {
        Student createdStudent = studentService.createStudent(student);
        return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);
    }

    // ==========================================
    // GET /students → Retrieve all students
    // ==========================================
    @Operation(
            summary = "Retrieve all students",
            description = "Fetches a list of all student records from the database."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Successfully retrieved list of students",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class),
                            examples = @ExampleObject(
                                    name = "Student List",
                                    value = "[{\"id\": 1, \"name\": \"John Doe\", \"email\": \"john.doe@example.com\", \"course\": \"Computer Science\"}, {\"id\": 2, \"name\": \"Jane Smith\", \"email\": \"jane.smith@example.com\", \"course\": \"Mathematics\"}]"
                            )
                    )
            )
    })
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }

    // ==========================================
    // GET /students/{id} → Retrieve student by ID
    // ==========================================
    @Operation(
            summary = "Retrieve a student by ID",
            description = "Fetches a single student record by their unique ID."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Student found successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Student not found with the given ID",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class),
                            examples = @ExampleObject(
                                    name = "Not Found Error",
                                    value = "{\"status\": 404, \"message\": \"Student not found with id: 999\", \"timestamp\": \"2026-03-18T08:30:00\"}"
                            )
                    )
            )
    })
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(
            @Parameter(description = "ID of the student to retrieve", required = true, example = "1")
            @PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    // ==========================================
    // PUT /students/{id} → Update a student
    // ==========================================
    @Operation(
            summary = "Update a student",
            description = "Updates an existing student record identified by their ID. All fields (name, email, course) are required."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Student updated successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = Student.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Student not found with the given ID",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation error — invalid or missing fields",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(
            @Parameter(description = "ID of the student to update", required = true, example = "1")
            @PathVariable Long id,
            @Valid @RequestBody Student studentDetails) {
        Student updatedStudent = studentService.updateStudent(id, studentDetails);
        return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
    }

    // ==========================================
    // DELETE /students/{id} → Delete a student
    // ==========================================
    @Operation(
            summary = "Delete a student",
            description = "Deletes a student record identified by their ID from the database."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Student deleted successfully",
                    content = @Content(
                            mediaType = "application/json",
                            examples = @ExampleObject(
                                    name = "Delete Success",
                                    value = "\"Student deleted successfully with id: 1\""
                            )
                    )
            ),
            @ApiResponse(
                    responseCode = "404",
                    description = "Student not found with the given ID",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class),
                            examples = @ExampleObject(
                                    name = "Not Found Error",
                                    value = "{\"status\": 404, \"message\": \"Student not found with id: 999\", \"timestamp\": \"2026-03-18T08:30:00\"}"
                            )
                    )
            )
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(
            @Parameter(description = "ID of the student to delete", required = true, example = "1")
            @PathVariable Long id) {
        studentService.deleteStudent(id);
        return new ResponseEntity<>("Student deleted successfully with id: " + id, HttpStatus.OK);
    }
}
