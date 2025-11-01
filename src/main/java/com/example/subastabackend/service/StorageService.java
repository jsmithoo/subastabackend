package com.example.subastabackend.service;

import com.example.subastabackend.exception.UploadFileException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class StorageService {

    private static final String IMAGE_PATH = "D:\\UDEMY\\subastareact\\public";

    public String uploadFile(MultipartFile multipartFile){
        UUID uuid = UUID.randomUUID();
        String fileName = uuid.toString().substring(0,6) + "-" + multipartFile.getOriginalFilename();
        if (!multipartFile.isEmpty()){
            try {
                byte[] bytes = multipartFile.getBytes();
                Path rutaAbsoluta = Paths.get(IMAGE_PATH + "//" + fileName);
                Files.write(rutaAbsoluta, bytes);
                return fileName;
            }catch (Exception e) {
                throw new UploadFileException("Error subiendo imagen");
            }
        }
        throw new UploadFileException("La imagen está vacía");
    }

    public void updateImage(MultipartFile newImage) {
        File file = new File(IMAGE_PATH + "//" + newImage.getOriginalFilename());
        if (file.exists()) {
            try {
                if (file.delete()) {
                    Files.write(file.toPath(), newImage.getBytes());
                } else {
                    throw new UploadFileException("No se pudo eliminar el archivo");
                }
            } catch (IOException e) {
                throw new UploadFileException("Error al guardar la nueva imagen");
            }
        } else {
            throw new UploadFileException("El archivo no existe");
        }
    }

    public boolean removeImage(String fileName){
        File file =new File(IMAGE_PATH + "//" + fileName);
        if (file.exists()){
           return file.delete();
        }
        throw new UploadFileException("El archivo está vacío");
    }
}
