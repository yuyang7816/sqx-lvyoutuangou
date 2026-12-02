package com.sqx.travel.qrCode;

import com.sqx.common.core.domain.Result;
import com.sqx.travel.qrCode.service.QrCodeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @author chengming
 * @since 2024/8/9
 */
@RestController
@RequestMapping("qrCode")
public class TestController {
    @Resource
    private QrCodeService qrCodeService;

    @GetMapping("create")
    public Result create() {
        String path = "file/qrCode/20240809.png";
        qrCodeService.createCodeToFile("123456", path);

        return Result.success(path);
    }
}
