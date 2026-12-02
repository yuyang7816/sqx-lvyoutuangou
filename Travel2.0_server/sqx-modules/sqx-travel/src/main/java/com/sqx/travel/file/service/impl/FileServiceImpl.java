package com.sqx.travel.file.service.impl;

import com.sqx.common.core.domain.Result;
import com.sqx.common.file.domain.UploadRes;
import com.sqx.common.file.factory.FileStorageFactory;
import com.sqx.common.file.storage.IFileStorage;
import com.sqx.common.redis.utils.ConfigUtil;
import com.sqx.travel.file.service.FileService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

/**
 * @author chengming
 * @since 2025/4/29
 */
@Service
public class FileServiceImpl implements FileService {

    @Override
    public Result<UploadRes> upload(MultipartFile file) {

        String fileStorageType = ConfigUtil.getConfigValue("234");
        IFileStorage fileStorage = FileStorageFactory.getFileStorage(fileStorageType);
        UploadRes uploadRes = fileStorage.upload(file);

        return Result.success(uploadRes);
    }

    @Override
    public UploadRes upload(File file) {
        String fileStorageType = ConfigUtil.getConfigValue("234");
        IFileStorage fileStorage = FileStorageFactory.getFileStorage(fileStorageType);
        return fileStorage.upload(file);
    }
}
