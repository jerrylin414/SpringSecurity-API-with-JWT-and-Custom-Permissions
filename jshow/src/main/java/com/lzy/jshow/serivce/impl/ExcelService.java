package com.lzy.jshow.serivce.impl;

import com.alibaba.excel.EasyExcel;
import com.lzy.jshow.constants.ResponseCode;
import com.lzy.jshow.constants.ResultCode;
import com.lzy.jshow.dto.ExcelData;
import com.lzy.jshow.listener.ExcelDataListener;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class ExcelService extends BaseService{

    public ResponseCode readExcel1(MultipartFile file) throws Exception {
        ExcelDataListener listener = new ExcelDataListener();
        EasyExcel.read(file.getInputStream(),ExcelData.class, listener).sheet().doRead();
        return new ResponseCode(ResultCode.SUCCESS);
    }

}
