package com.sqx.travel.utils.excel.listener;

import cn.idev.excel.context.AnalysisContext;
import cn.idev.excel.read.listener.ReadListener;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * @author chengming
 * @since 2025/10/29
 *
 * 批量处理数据
 */
@Slf4j
public class BatchExcelListener<T> implements ReadListener<T> {

    private final int batchSize;
    private final Consumer<List<T>> batchHandler;
    private List<T> buffer;

    public BatchExcelListener(int batchSize, Consumer<List<T>> batchHandler) {
        if (batchSize <= 0) {
            throw new IllegalArgumentException("batchSize不能小于0");
        }

        if (batchHandler == null) {
            throw new IllegalArgumentException("batchHandler不能为空");
        }

        this.batchSize = batchSize;
        this.batchHandler = batchHandler;
        // 预分配容量，避免扩容
        this.buffer = new ArrayList<>(batchSize);
    }

    @Override
    public void invoke(T data, AnalysisContext analysisContext) {
        buffer.add(data);
        if (buffer.size() >= batchSize) {
            flush();
            this.buffer = new ArrayList<>(batchSize);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
        flush(); // 处理剩余数据
        log.info("Excel 解析完成");
    }

    private void flush() {
        if (!buffer.isEmpty()) {
            batchHandler.accept(new ArrayList<>(buffer));
        }
    }
}
