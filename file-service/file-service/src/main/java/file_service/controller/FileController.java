package file_service.controller;

import file_service.model.FileEntity;
import file_service.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
@RequestMapping("/files")
public class FileController {

    @Autowired
    private FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<FileEntity> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("userId") Long userId) {
        return ResponseEntity.ok(fileService.storeFile(file, userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resource> downloadFile(@PathVariable Long id) {
        return fileService.getFileAsResource(id);
    }

    @GetMapping("/user/{userId}")
    public List<FileEntity> getFilesByUser(@PathVariable Long userId) {
        return fileService.getFilesByUser(userId);
    }
}