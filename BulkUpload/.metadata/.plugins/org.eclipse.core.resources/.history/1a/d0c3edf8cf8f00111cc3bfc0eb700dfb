package com.bulk.BulkUpload.Service.Imp;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.bulk.BulkUpload.Entity.Employee;
import com.bulk.BulkUpload.Repository.EmployeeRepository;
import com.bulk.BulkUpload.Service.ExcelUploadService;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

@Service
public class ExcelUploadServiceImpl implements ExcelUploadService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public String uploadExcel(MultipartFile file) {

        validateFile(file);

        List<Employee> employees = new ArrayList<>();

        try (InputStream is = file.getInputStream();
                Workbook workbook = WorkbookFactory.create(is)) {

            Sheet sheet = workbook.getSheetAt(0);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);
                if (row == null) continue;

                String name    = getString(row, 0);
                Integer age    = getInteger(row, 1);
                String mobile  = getString(row, 2);
                String email   = getString(row, 3);
                String gender  = getString(row, 4);
                String city    = getString(row, 5);
                Double salary  = getDouble(row, 6);

                boolean rowIsCompletelyEmpty =
                        (name == null || name.isEmpty()) &&
                        age == null &&
                        (mobile == null || mobile.isEmpty()) &&
                        (email == null || email.isEmpty()) &&
                        (gender == null || gender.isEmpty()) &&
                        (city == null || city.isEmpty()) &&
                        salary == null;

                if (rowIsCompletelyEmpty) {
                    continue;
                }

                employees.add(new Employee(name, age, mobile, email, gender, city, salary));
            }

        } catch (Exception e) {
            throw new RuntimeException("Unable to read Excel file: " + e.getMessage());
        }

        try {
            employeeRepository.saveAll(employees);
            employeeRepository.flush();
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException(
                "One or more rows have missing or invalid required fields (Name, Age, Mobile, Email, Gender, City, Salary must all be filled in).");
        }

        return employees.size() + " row(s) uploaded successfully";
    }

    private void validateFile(MultipartFile file) {

        if (file == null || file.isEmpty()) {
            throw new RuntimeException("Please select an Excel file.");
        }

        String fileName = file.getOriginalFilename();

        if (fileName == null ||
                !(fileName.endsWith(".xlsx") || fileName.endsWith(".xls"))) {
            throw new RuntimeException("Only Excel files are allowed.");
        }

        long maxSize = 5 * 1024 * 1024;

        if (file.getSize() > maxSize) {
            throw new RuntimeException("Maximum file size is 5 MB.");
        }
    }

    @SuppressWarnings("deprecation")
	private String getString(Row row, int col) {
        Cell cell = row.getCell(col);
        if (cell == null) return null;

        if (cell.getCellType() == CellType.NUMERIC) {
            return String.valueOf((long) cell.getNumericCellValue());
        }

        cell.setCellType(CellType.STRING);
        String v = cell.getStringCellValue();
        return v == null ? null : v.trim();
    }

    private Integer getInteger(Row row, int col) {
        Cell cell = row.getCell(col);
        if (cell == null) return null;

        try {
            if (cell.getCellType() == CellType.NUMERIC) {
                return (int) cell.getNumericCellValue();
            }
            return Integer.parseInt(cell.getStringCellValue().trim());
        } catch (Exception e) {
            return null;
        }
    }

    private Double getDouble(Row row, int col) {
        Cell cell = row.getCell(col);
        if (cell == null) return null;

        try {
            if (cell.getCellType() == CellType.NUMERIC) {
                return cell.getNumericCellValue();
            }
            return Double.parseDouble(cell.getStringCellValue().trim());
        } catch (Exception e) {
            return null;
        }
    }
}