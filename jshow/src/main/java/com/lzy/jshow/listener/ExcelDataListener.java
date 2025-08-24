package com.lzy.jshow.listener;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import com.alibaba.excel.metadata.Cell;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.read.metadata.holder.ReadRowHolder;
import com.lzy.jshow.dto.ExcelData;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ExcelDataListener extends AnalysisEventListener<ExcelData> {
    private static final int BATCH_COUNT = 100;

    private final List<ExcelData> cachedDataList = new ArrayList<>(BATCH_COUNT);
    private final List<String> errors = new ArrayList<>();

    @Override
    public void invoke(ExcelData excelData, AnalysisContext analysisContext) {
        if (!handleExcelData(excelData,analysisContext)){
            cachedDataList.add(excelData);
        }
    }

    private boolean handleExcelData(ExcelData excelData, AnalysisContext analysisContext) {
        ReadRowHolder rowHolder = analysisContext.readRowHolder();
        Map<Integer, Cell> cellMap = rowHolder.getCellMap();

        for (Map.Entry<Integer, Cell> entry : cellMap.entrySet()) {
            Integer colIndex = entry.getKey();
            Cell cell = entry.getValue();

            if (cell instanceof ReadCellData) {
                ReadCellData<?> readCellData = (ReadCellData<?>) cell;
                System.out.println("单元格类型：" + readCellData.getType());
                System.out.println("原始字符串值：" + readCellData.getStringValue());
                System.out.println("原始数值：" + readCellData.getNumberValue());
                System.out.println("data 字段值：" + readCellData.getData());
            }
        }
        return true;
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
        cachedDataList.forEach(data -> System.out.println(data));
    }

    public List<String> getErrors() {
        return errors;
    }
}
