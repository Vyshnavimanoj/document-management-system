package file_service.service;

import file_service.model.FileEntity;
import file_service.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.*;
import java.util.List;

@Service
public class FileService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    @Autowired
    private FileRepository fileRepository;

    public FileEntity storeFile(MultipartFile file, Long userId) {
        try {
            Path dir = Paths.get(uploadDir);
            Files.createDirectories(dir);
            String filename = System.currentTimeMillis()
                    + "_" + file.getOriginalFilename();
            Path filePath = dir.resolve(filename);
            Files.copy(file.getInputStream(), filePath);
            FileEntity entity = new FileEntity();
            entity.setFilename(filename);
            entity.setFilepath(filePath.toString());
            entity.setUserId(userId);
            return fileRepository.save(entity);
        } catch (Exception e) {
            throw new RuntimeException("Could not store file: "
                    + e.getMessage());
        }
    }

    public ResponseEntity<Resource> getFileAsResource(Long id) {
        FileEntity f = fileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found"));
        Resource resource = new FileSystemResource(f.getFilepath());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + f.getFilename() + "\"")
                .body(resource);
    }

    public List<FileEntity> getFilesByUser(Long userId) {
        return fileRepository.findByUserId(userId);
    }
}