package com.example.JB_IOC_PTHB260515_DinhQuangHung.Service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.lang.reflect.MalformedParameterizedTypeException;
import java.util.Map;

@Service
public class CloudinaryService {
    @Autowired
    private Cloudinary cloudinary;

    public String uploadImage(MultipartFile file,String folderName) {
        try{
            Map result=cloudinary.uploader().upload(file.getInputStream(),
                    ObjectUtils.asMap("folder",folderName));
            return result.get("secure_url").toString();
        }catch (Exception e){
            throw new RuntimeException("Lỗi upload ảnh lên Cloudinary: "+e.getMessage());
        }
    }

}
