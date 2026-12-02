package com.sqx.travel.messages.db.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sqx.travel.messages.db.mapper.MessagesMapper;
import com.sqx.travel.messages.db.service.IMessagesService;
import com.sqx.travel.messages.domain.bo.MessagesPageBo;
import com.sqx.travel.messages.domain.entity.Messages;
import com.sqx.travel.messages.domain.vo.MessagesVo;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * <p>
 * 消息信息表 服务实现类
 * </p>
 *
 * @author 西安省钱兄网络科技有限公司
 * @since 2025-08-15 16:28:04
 */
@Service
public class IMessagesServiceImpl extends ServiceImpl<MessagesMapper, Messages> implements IMessagesService {

    @Resource
    private MessagesMapper messagesMapper;

    @Override
    public IPage<MessagesVo> pageInfo(Page<Messages> initPage, MessagesPageBo messagesPageBo) {
        return messagesMapper.pageInfo(initPage, messagesPageBo);
    }
}
