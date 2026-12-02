package com.sqx.travel.qrCode.service.impl;

import cn.hutool.core.io.FileUtil;
import cn.hutool.extra.qrcode.QrCodeException;
import cn.hutool.extra.qrcode.QrCodeUtil;
import cn.hutool.extra.qrcode.QrConfig;
import com.sqx.travel.qrCode.service.QrCodeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletResponse;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.Objects;

/**
 * @author chengming
 * @since 2024/8/9
 */
@Slf4j
@Service
public class QrCodeServiceImpl implements QrCodeService {
    /**
     * 生成二维码到文件
     * @param content
     * @param filePath
     */
    @Override
    public File createCodeToFile(String content, String filePath) {
        try {
            QrConfig qrConfig = defaultCreateQrConfig(300, 300);
            return QrCodeUtil.generate(content, qrConfig, FileUtil.file(filePath));
        } catch (QrCodeException e) {
            log.error("生成二维码失败");
            e.printStackTrace();
        }

        return null;
    }

    /**
     * 生成二维码到流
     * @param content
     * @param response
     */
    @Override
    public void createCodeToStream(String content, HttpServletResponse response) {
        try {
            QrConfig qrConfig = defaultCreateQrConfig(300, 300);
            QrCodeUtil.generate(content, qrConfig, "png", response.getOutputStream());
        } catch (QrCodeException | IOException e) {
            log.error("生成二维码失败");
            e.printStackTrace();
        }
    }

    private QrConfig defaultCreateQrConfig(Integer width, Integer height) {
        int defaultWidth = 300;
        int defaultHeight = 300;

        if (Objects.nonNull(width)) {
            defaultWidth = width;
        }

        if (Objects.isNull(height)) {
            defaultHeight = height;
        }

        QrConfig qrConfig = new QrConfig(defaultWidth, defaultHeight);
        //设置边距，即二维码和边框的距离
        qrConfig.setMargin(2);
        //设置前景色
        qrConfig.setForeColor(Color.BLACK);
        //设置背景色
        qrConfig.setBackColor(Color.WHITE);

        return qrConfig;
    }

    public static void main(String[] args) {
        String path = "file/qrCode/20240809.png";

        QrCodeServiceImpl qrCodeService = new QrCodeServiceImpl();
        File file = qrCodeService.createCodeToFile("123", path);
        System.out.println(file.getAbsolutePath());
    }
}
