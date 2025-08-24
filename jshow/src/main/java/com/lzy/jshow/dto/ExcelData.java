package com.lzy.jshow.dto;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

@Data
public class ExcelData {
    // index=1 → 对应 Excel 第 2 列（索引从 0 开始）
    @ExcelProperty(index = 1)
    private String col1;

    // index=2 → 对应 Excel 第 3 列
    @ExcelProperty(index = 2)
    private String col2;

    // index=3 → 对应 Excel   第 4 列
    @ExcelProperty(index = 3)
    private String col3;

    // index=4 → 对应 Excel 第 5 列
    @ExcelProperty(index = 4)
    private String col4;

    // index=5 → 对应 Excel 第 6 列
    @ExcelProperty(index = 5)
    private String col5;

    // index=6 → 对应 Excel 第 7 列
    @ExcelProperty(index = 6)
    private String col6;

    // 继续扩展至 col22（index=22 → 对应 Excel 第 23 列）
    @ExcelProperty(index = 7)
    private String col7;

    @ExcelProperty(index = 8)
    private String col8;

    @ExcelProperty(index = 9)
    private String col9;

    @ExcelProperty(index = 10)
    private String col10;

    @ExcelProperty(index = 11)
    private String col11;

    @ExcelProperty(index = 12)
    private String col12;

    @ExcelProperty(index = 13)
    private String col13;

    @ExcelProperty(index = 14)
    private String col14;

    @ExcelProperty(index = 15)
    private String col15;

    @ExcelProperty(index = 16)
    private String col16;

    @ExcelProperty(index = 17)
    private String col17;

    @ExcelProperty(index = 18)
    private String col18;

    @ExcelProperty(index = 19)
    private String col19;

    @ExcelProperty(index = 20)
    private String col20;

    @ExcelProperty(index = 21)
    private String col21;

    @ExcelProperty(index = 22)
    private String col22;
}

