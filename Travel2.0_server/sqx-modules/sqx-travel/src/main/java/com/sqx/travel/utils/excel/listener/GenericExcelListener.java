package com.sqx.travel.utils.excel.listener;

import cn.idev.excel.context.AnalysisContext;
import cn.idev.excel.read.listener.ReadListener;
import lombok.extern.slf4j.Slf4j;

import java.util.function.Consumer;

/**
 * @author chengming
 * @since 2025/10/31
 */
@Slf4j
public class GenericExcelListener<T> implements ReadListener<T> {

    private final Consumer<T> rowHandler;
    private final Runnable onComplete;

    public GenericExcelListener(Consumer<T> rowHandler) {
        this(rowHandler, null);
    }

    public GenericExcelListener(Consumer<T> rowHandler, Runnable onComplete) {
        this.rowHandler = rowHandler;
        this.onComplete = onComplete;
    }

    @Override
    public void invoke(T data, AnalysisContext analysisContext) {
        if (rowHandler != null) {
            rowHandler.accept(data);
        }
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext analysisContext) {
        if (onComplete != null) {
            onComplete.run();
        }
    }
}
