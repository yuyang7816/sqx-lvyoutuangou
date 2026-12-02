package com.sqx.travel.qrCode.service;

import javax.servlet.http.HttpServletResponse;
import java.io.File;

/**
 * @author chengming
 * @since 2024/8/9
 */
public interface QrCodeService {

    File createCodeToFile(String content, String filePath);

    void createCodeToStream(String content, HttpServletResponse response);
}
