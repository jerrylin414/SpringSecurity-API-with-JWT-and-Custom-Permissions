package com.lzy.jshow.controller;

import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.enums.WriteDirectionEnum;
import com.alibaba.excel.write.builder.ExcelWriterBuilder;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.fill.FillConfig;
import com.alibaba.excel.write.metadata.fill.FillWrapper;
import com.lzy.jshow.constants.ResponseCode;
import com.lzy.jshow.constants.ResultCode;
import com.lzy.jshow.dto.FillData;
import com.lzy.jshow.entity.AppUser;
import com.lzy.jshow.serivce.impl.AppUserServiceImpl;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.StreamingResponseBody;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.*;

@RequestMapping("/api/usr")
@RestController
public class LoginController {
    @Autowired
    private AppUserServiceImpl appUserService;

    @PostMapping("/login")
    public ResponseEntity<ResponseCode> login(@RequestBody AppUser appUser,
                                              HttpServletRequest request, HttpServletResponse response) {
        return ResponseEntity.ok().cacheControl(CacheControl.noCache())
                .body(new ResponseCode(ResultCode.SUCCESS, appUserService.login(appUser)));
    }

    @GetMapping("/export")
    public ResponseEntity<StreamingResponseBody> export() {
        StreamingResponseBody body = null;
        return ResponseEntity.ok()
                .cacheControl(CacheControl.noCache())
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"integrityLetter.pdf\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(body);
    }

    @GetMapping("/fillExcel")
    public ResponseEntity<byte[]> fillExcel() {
        InputStream templateStream = getClass().getResourceAsStream("/templates/test_excel.xlsx");
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        try (ExcelWriter excelWriter = EasyExcel.write(outputStream).withTemplate(templateStream).build()) {
            WriteSheet writeSheet = EasyExcel.writerSheet().build();
            FillConfig fillConfig = FillConfig.builder().direction(WriteDirectionEnum.HORIZONTAL).build();

            List<FillData> rowList = getDataList1();
            List<FillData> row3List = getDataList3();
            List<FillData> dataList2 = getDataList2();
            excelWriter.fill(new FillWrapper("data2", rowList), fillConfig, writeSheet);
            excelWriter.fill(new FillWrapper("data2", rowList), fillConfig, writeSheet);
            excelWriter.fill(new FillWrapper("data3", row3List), fillConfig, writeSheet);

            excelWriter.fill(new FillWrapper("data1", dataList2), writeSheet);
            excelWriter.fill(new FillWrapper("data1", dataList2), writeSheet);
            excelWriter.fill(new FillWrapper("data1", dataList2), writeSheet);

            Map<String, Object> map = new HashMap<>();
            map.put("date", new Date());
            excelWriter.fill(map, writeSheet);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

        return ResponseEntity.ok()
                .cacheControl(CacheControl.noCache())
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + URLEncoder.encode("internal_users.xlsx", StandardCharsets.UTF_8) + "\"")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(outputStream.toByteArray());
    }

    private List<FillData> getDataList1() {
        List<FillData> dataList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            FillData fillData = new FillData();
            fillData.setName("USER_DATA_NAME:" + i);
            fillData.setNumber("USER_NUMBER_DATA:" + i);
            fillData.setTotal("TOTAL_DATA:" + i);
            dataList.add(fillData);
        }
        return dataList;
    }

    private List<FillData> getDataList2() {
        List<FillData> dataList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            FillData fillData = new FillData();
            fillData.setName("竖直名字" + i);
            fillData.setNumber("竖直Number" + i);
            fillData.setTotal("竖直total" + i);
            dataList.add(fillData);
        }
        return dataList;
    }

    private List<FillData> getDataList3() {
        List<FillData> dataList = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            FillData fillData = new FillData();
            fillData.setName("LIN_" + i);
            dataList.add(fillData);
        }
        return dataList;
    }


}
