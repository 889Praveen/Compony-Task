package com.bulk.BulkUpload.RestController;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import com.bulk.BulkUpload.Service.ExcelUploadService;

@RestController
@RequestMapping("/excel")

public class ExcelUploadRestController {

    @Autowired
    private ExcelUploadService excelUploadService;

    @PostMapping("/upload")	
    public ResponseEntity<?> uploadExcel(@RequestParam("file") MultipartFile file) {
        try {
            String result = excelUploadService.uploadExcel(file);
          
            return ResponseEntity.ok(result);
            
            
        } catch (RuntimeException e) {
        
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
}