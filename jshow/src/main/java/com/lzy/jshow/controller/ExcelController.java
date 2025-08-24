package com.lzy.jshow.controller;

import com.lzy.jshow.constants.ResponseCode;
import com.lzy.jshow.constants.ResultCode;
import com.lzy.jshow.serivce.impl.ExcelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/excel")
public class ExcelController {
    @Autowired
    private ExcelService excelService;


    @GetMapping("/readExcel1")
    public ResponseEntity<ResponseCode> readExcel1(MultipartFile file) throws Exception{
        return ResponseEntity.ok().cacheControl(CacheControl.noCache())
                .body(excelService.readExcel1(file));
    }
}
