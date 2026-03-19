package com.example.schema.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "file_import_log",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = "file_hash")
        }
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FileImportLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "file_hash", nullable = false, length = 64)
    private String fileHash;

    @Column(name = "file_name")
    private String fileName;

    @Column(name = "imported_at")
    private LocalDateTime importedAt = LocalDateTime.now();

    public FileImportLog(String fileHash, String fileName) {
        this.fileHash = fileHash;
        this.fileName = fileName;
        this.importedAt = LocalDateTime.now();
    }
}
