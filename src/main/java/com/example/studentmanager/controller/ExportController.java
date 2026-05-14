package com.example.studentmanager.controller;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/export")
@CrossOrigin
public class ExportController {
    
    @GetMapping("/students")
    public void exportStudents(HttpServletResponse response) throws IOException {
        // 模拟学生数据（实际应该从数据库获取）
        List<Map<String, Object>> students = List.of(
            createStudent(1001, "张三", 18, "男", "13812345678", "计算机1班", "张伟"),
            createStudent(1002, "李四", 19, "女", "13987654321", "软件2班", "李娜"),
            createStudent(1003, "王五", 18, "男", "13654321678", "网络1班", "王强"),
            createStudent(1004, "赵六", 19, "女", "13765432189", "计算机2班", "赵敏"),
            createStudent(1005, "钱七", 18, "男", "13543218901", "软件1班", "刘洋")
        );
        
        exportToExcel(response, "学生信息", 
            new String[]{"学号", "姓名", "年龄", "性别", "电话", "班级", "班主任"},
            students);
    }
    
    @GetMapping("/classes")
    public void exportClasses(HttpServletResponse response) throws IOException {
        List<Map<String, Object>> classes = List.of(
            createClass(1, "计算机1班", "张伟", 2),
            createClass(2, "软件2班", "李娜", 2),
            createClass(3, "网络1班", "王强", 2),
            createClass(4, "计算机2班", "赵敏", 2),
            createClass(5, "软件1班", "刘洋", 1)
        );
        
        exportToExcel(response, "班级信息", 
            new String[]{"班级ID", "班级名称", "班主任", "学生人数"},
            classes);
    }
    
    @GetMapping("/grades")
    public void exportGrades(HttpServletResponse response) throws IOException {
        List<Map<String, Object>> grades = List.of(
            createGrade("张三", "Java程序设计", 92, "优秀"),
            createGrade("李四", "数据结构", 85, "良好"),
            createGrade("王五", "Web开发", 76, "中等"),
            createGrade("赵六", "Java程序设计", 95, "优秀"),
            createGrade("钱七", "数据结构", 88, "良好")
        );
        
        exportToExcel(response, "成绩信息", 
            new String[]{"学生姓名", "科目", "分数", "等级"},
            grades);
    }
    
    private Map<String, Object> createStudent(Integer sid, String sname, Integer age, String sex, 
                                               String phone, String className, String teacher) {
        Map<String, Object> student = new HashMap<>();
        student.put("sid", sid);
        student.put("sname", sname);
        student.put("age", age);
        student.put("sex", sex);
        student.put("phone", phone);
        student.put("className", className);
        student.put("teacher", teacher);
        return student;
    }
    
    private Map<String, Object> createClass(Integer cid, String className, String teacher, Integer count) {
        Map<String, Object> cls = new HashMap<>();
        cls.put("cid", cid);
        cls.put("className", className);
        cls.put("teacher", teacher);
        cls.put("studentCount", count);
        return cls;
    }
    
    private Map<String, Object> createGrade(String name, String subject, Integer score, String level) {
        Map<String, Object> grade = new HashMap<>();
        grade.put("name", name);
        grade.put("subject", subject);
        grade.put("score", score);
        grade.put("level", level);
        return grade;
    }
    
    private void exportToExcel(HttpServletResponse response, String fileName, 
                               String[] headers, List<Map<String, Object>> data) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet(fileName);
        
        // 创建标题行样式
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerFont.setFontHeightInPoints((short) 12);
        headerStyle.setFont(headerFont);
        headerStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerStyle.setBorderBottom(BorderStyle.THIN);
        headerStyle.setBorderTop(BorderStyle.THIN);
        headerStyle.setBorderLeft(BorderStyle.THIN);
        headerStyle.setBorderRight(BorderStyle.THIN);
        
        // 创建数据行样式
        CellStyle dataStyle = workbook.createCellStyle();
        dataStyle.setBorderBottom(BorderStyle.THIN);
        dataStyle.setBorderTop(BorderStyle.THIN);
        dataStyle.setBorderLeft(BorderStyle.THIN);
        dataStyle.setBorderRight(BorderStyle.THIN);
        
        // 创建标题行
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
            sheet.setColumnWidth(i, 20 * 256); // 设置列宽
        }
        
        // 填充数据
        int rowNum = 1;
        for (Map<String, Object> item : data) {
            Row row = sheet.createRow(rowNum++);
            int colNum = 0;
            for (String key : item.keySet()) {
                Cell cell = row.createCell(colNum++);
                Object value = item.get(key);
                if (value instanceof String) {
                    cell.setCellValue((String) value);
                } else if (value instanceof Integer) {
                    cell.setCellValue((Integer) value);
                } else if (value != null) {
                    cell.setCellValue(value.toString());
                }
                cell.setCellStyle(dataStyle);
            }
        }
        
        // 设置响应头
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String encodedFileName = URLEncoder.encode(fileName + ".xlsx", StandardCharsets.UTF_8).replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + encodedFileName);
        
        // 写入响应
        workbook.write(response.getOutputStream());
        workbook.close();
    }
}
