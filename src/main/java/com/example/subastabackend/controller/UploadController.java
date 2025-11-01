package com.example.subastabackend.controller;

import com.example.subastabackend.exception.UploadFileException;
import com.example.subastabackend.service.StorageService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@CrossOrigin(value = "*")
@RequestMapping(value = "/api/v1.0/storage")
public class UploadController {

    public final StorageService storageService;

    public UploadController(StorageService storageService) {
        this.storageService = storageService;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> upload(@RequestParam(value = "file") MultipartFile multipartFile){
        if (multipartFile.isEmpty()){
            throw new UploadFileException("Archivo requerido");
        }
       return new ResponseEntity<>(storageService.uploadFile(multipartFile), HttpStatus.OK);
    }

    @PutMapping("/update/{file}")
    public ResponseEntity<String> updateImage(@RequestParam("file") MultipartFile file) {
        try {
            storageService.updateImage(file);
            return ResponseEntity.ok(file.getOriginalFilename());
        } catch (UploadFileException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @DeleteMapping("/{filename}")
    public ResponseEntity<Boolean> deleteFile(@PathVariable(value = "filename") String fileName){
        return ResponseEntity.ok(storageService.removeImage(fileName));
    }
}
