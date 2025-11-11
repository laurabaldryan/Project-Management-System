package org.example.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "documents")
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long documentId;  // SERIAL PRIMARY KEY

    @ManyToOne
    @JoinColumn(name = "project_id", referencedColumnName = "project_id")
    private Project project;  // FK to Projects (nullable)

    @ManyToOne
    @JoinColumn(name = "task_id", referencedColumnName = "task_id")
    private Task task;        // FK to Tasks (nullable)

    @ManyToOne
    @JoinColumn(name = "uploaded_by", referencedColumnName = "user_id")
    private User uploadedBy;  // FK to Users (nullable)

    @Column(length = 255)
    private String fileName;  // VARCHAR(255)

    @Column(length = 50)
    private String fileType;  // VARCHAR(50)

    private Integer fileSize; // INT

    @Column(columnDefinition = "TEXT")
    private String filePath;  // TEXT

    @Column(columnDefinition = "TEXT")
    private String description; // TEXT

    private LocalDateTime uploadedAt = LocalDateTime.now(); // TIMESTAMP DEFAULT CURRENT_TIMESTAMP

    // No-args constructor
    public Document() {
    }

    // All-args constructor
    public Document(Long documentId, Project project, Task task, User uploadedBy,
                    String fileName, String fileType, Integer fileSize, String filePath,
                    String description, LocalDateTime uploadedAt) {
        this.documentId = documentId;
        this.project = project;
        this.task = task;
        this.uploadedBy = uploadedBy;
        this.fileName = fileName;
        this.fileType = fileType;
        this.fileSize = fileSize;
        this.filePath = filePath;
        this.description = description;
        this.uploadedAt = uploadedAt;
    }

    // Getters and Setters

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public Task getTask() {
        return task;
    }

    public void setTask(Task task) {
        this.task = task;
    }

    public User getUploadedBy() {
        return uploadedBy;
    }

    public void setUploadedBy(User uploadedBy) {
        this.uploadedBy = uploadedBy;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public Integer getFileSize() {
        return fileSize;
    }

    public void setFileSize(Integer fileSize) {
        this.fileSize = fileSize;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt) {
        this.uploadedAt = uploadedAt;
    }
}
