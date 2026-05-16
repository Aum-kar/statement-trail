package io.github.aumkar.statementtrail.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class UploadedDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "uploadedDocument", cascade = CascadeType.ALL)
    private List<Transaction> transactions = new ArrayList<>();

    @Lob
    private byte[] originalFile;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String contentType;
    private String originalFileName;

    @Column(unique = true, nullable = false)
    private String fileHash;

    @PrePersist
    private void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    private void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
