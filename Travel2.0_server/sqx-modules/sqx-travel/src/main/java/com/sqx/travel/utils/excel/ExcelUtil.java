package com.sqx.travel.utils.excel;

import cn.idev.excel.FastExcel;
import com.sqx.travel.utils.excel.listener.BatchExcelListener;
import com.sqx.travel.utils.excel.listener.GenericExcelListener;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.util.List;
import java.util.function.Consumer;

/**
 * @author chengming
 * @since 2025/10/31
 */
public class ExcelUtil {
    /**
     * 从本地文件逐行读取 Excel 数据，使用默认完成回调（无回调）。
     *
     * @param file       要读取的 Excel 文件，不能为 {@code null} 且必须存在
     * @param clazz      数据映射的 Java 类（需配合 @ExcelProperty 注解）
     * @param rowHandler 每行数据的处理逻辑，不能为 {@code null}
     */
    public static <T> void read(File file, Class<T> clazz, Consumer<T> rowHandler) throws IOException {
        if (!file.exists()) {
            throw new IllegalArgumentException("文件不存在");
        }

        try (InputStream inputStream = Files.newInputStream(file.toPath())) {
            read(inputStream, clazz, rowHandler, null);
        }
    }

    /**
     * 从输入流逐行读取 Excel 数据，使用默认完成回调（无回调）。
     *
     * @param inputStream 输入流（如文件上传流、网络流等），不能为 {@code null}
     * @param clazz       数据映射的 Java 类
     * @param rowHandler  每行数据的处理逻辑，不能为 {@code null}
     */
    public static <T> void read(InputStream inputStream, Class<T> clazz, Consumer<T> rowHandler) {
        read(inputStream, clazz, rowHandler, null);
    }

    /**
     * 从输入流逐行读取 Excel 数据，并在解析完成后执行可选的完成回调。
     *
     * @param inputStream 输入流，不能为 {@code null}
     * @param clazz       数据映射的 Java 类
     * @param rowHandler  每行数据的处理逻辑，不能为 {@code null}
     * @param onComplete  解析完成后的回调（可为 {@code null}）
     */
    public static <T> void read(InputStream inputStream, Class<T> clazz, Consumer<T> rowHandler, Runnable onComplete) {
        FastExcel.read(inputStream, clazz, new GenericExcelListener<>(rowHandler, onComplete))
                .sheet()
                .doRead();
    }

    /**
     * 从输入流批量读取 Excel 数据，按指定批次大小分批处理。
     * 使用 {@link BatchExcelListener} 实现批量缓冲与处理，适用于数据库批量插入等高性能场景。
     *
     * @param inputStream  输入流，不能为 {@code null}
     * @param clazz        数据映射的 Java 类
     * @param batchSize    每批处理的数据量（必须 > 0）
     * @param batchHandler 批量数据处理逻辑，不能为 {@code null}
     */
    public static <T> void readBatch(InputStream inputStream, Class<T> clazz, int batchSize, Consumer<List<T>> batchHandler) {
        FastExcel.read(inputStream, clazz, new BatchExcelListener<>(batchSize, batchHandler))
                .sheet()
                .doRead();
    }

    /**
     * 从本地文件批量读取 Excel 数据，按指定批次大小分批处理。
     *
     * @param file         要读取的 Excel 文件，不能为 {@code null} 且必须存在
     * @param clazz        数据映射的 Java 类
     * @param batchSize    每批处理的数据量（必须 > 0）
     * @param batchHandler 批量数据处理逻辑，不能为 {@code null}
     */
    public static <T> void readBatch(File file, Class<T> clazz, int batchSize, Consumer<List<T>> batchHandler) throws IOException {
        if (file == null || !file.exists()) {
            throw new IllegalArgumentException("文件不存在: " + file);
        }
        try (InputStream inputStream = Files.newInputStream(file.toPath())) {
            readBatch(inputStream, clazz, batchSize, batchHandler);
        }
    }

    /**
     * 将 List 数据写入 Excel 输出流。
     *
     * @param outputStream 输出流
     * @param clazz        数据类（需配合 @ExcelProperty 注解）
     * @param data         要写入的数据列表，可为 {@code null} 或空列表（此时生成空 Excel）
     */
    public static <T> void write(OutputStream outputStream, Class<T> clazz, List<T> data) {
        FastExcel.write(outputStream, clazz)
                .sheet()
                .doWrite(data);
    }

    /**
     * 将 List 数据写入本地 Excel 文件。
     * 若目标文件已存在，将被覆盖
     *
     * @param file  目标 Excel 文件路径
     * @param clazz 数据类
     * @param data  要写入的数据列表
     */
    public static <T> void write(File file, Class<T> clazz, List<T> data) throws IOException {
        try (OutputStream outputStream = Files.newOutputStream(file.toPath())) {
            write(outputStream, clazz, data);
        }
    }
}
