package com.example.ofs;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/files")
public class FileController {	
    private final FileService fileService;

    public FileController(FileService fileService) {
        this.fileService = fileService;
    }

    @PostMapping("/upload")
    public ResponseEntity<Long> uploadFile(@RequestParam("file") MultipartFile file,@RequestParam(value = "isPublic", defaultValue = "false") boolean isPublic,@RequestParam(value = "allowedUsers", required = false) List<String> allowedUsers) throws Exception {

    	String filename = file.getOriginalFilename();
    	String filetype = file.getContentType();
    	byte[] data = file.getBytes();

    	FileEntity saved = fileService.storeFile(filename, filetype, data, isPublic, allowedUsers);
    	return ResponseEntity.ok(saved.getId());
}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFile(
            @PathVariable Long id,
            @RequestParam(value = "email", required = false) String email) {

        fileService.deleteFile(id, email);
        return ResponseEntity.ok("File with id " + id + " deleted successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getFile(@PathVariable Long id,@RequestParam String mail) {
        FileEntity fileEntity = fileService.getFile(id,mail);
        if (fileEntity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok()
                .header("Content-Type", fileEntity.getFileType())
                .header("Content-Disposition", "attachment; filename=\"" + fileEntity.getFileName() + "\"")
                .body(fileEntity.getData());
    }
 // In FileController
    @GetMapping("/{id}/meta")
    public ResponseEntity<FileEntity> getFileMetadata(@PathVariable Long id) {
        FileEntity fileEntity = fileService.getFileById(id);
        if (fileEntity == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(fileEntity);
    }

}
