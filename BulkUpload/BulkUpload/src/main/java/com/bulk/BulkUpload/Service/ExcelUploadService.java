package com.bulk.BulkUpload.Service;


import org.springframework.web.multipart.MultipartFile;


public interface ExcelUploadService {


    String uploadExcel(MultipartFile file);


}