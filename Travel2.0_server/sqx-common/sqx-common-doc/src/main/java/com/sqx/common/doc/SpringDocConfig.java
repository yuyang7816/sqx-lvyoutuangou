package com.sqx.common.doc;

import com.sqx.common.doc.properties.SpringDocProperties;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * @author chengming
 * @since 2024/10/17
 */
@Configuration
@EnableConfigurationProperties(SpringDocProperties.class)
public class SpringDocConfig {

    //@Value("${springdoc.title}")
    //private String title;
    //@Value("${springdoc.description}")
    //private String description;
    //@Value("${springdoc.version}")
    //private String version;

    @Bean
    public OpenAPI openAPI(SpringDocProperties springDocProperties){
        Info info = springDocProperties.getInfo();
        ExternalDocumentation externalDocs = springDocProperties.getExternalDocs();
        Components components = springDocProperties.getComponents();

        // 返回信息
        OpenAPI openAPI = new OpenAPI();
        openAPI.info(info);
        openAPI.externalDocs(externalDocs);
        openAPI.components(components);

        Set<String> keySet = components.getSecuritySchemes().keySet();
        List<SecurityRequirement> list = new ArrayList<>();
        SecurityRequirement securityRequirement = new SecurityRequirement();
        keySet.forEach(securityRequirement::addList);
        list.add(securityRequirement);
        openAPI.security(list);

        return openAPI;
    }

    //创建Api帮助文档的描述信息、联系人信息(contact)、授权许可信息(license)
    private Info info(SpringDocProperties springDocProperties) {
        Info info = springDocProperties.getInfo();

        return new Info()
                .contact(new Contact()
                        .name("西安省钱兄网络科技有限公司")
                        .url("https://www.xiansqx.com/"))
                .title(info.getTitle()) // Api接口文档标题（必填）
                .description(info.getDescription()) // Api接口文档描述
                .version(info.getVersion()); // Api接口版本
    }

    //// 扩展信息
    //private ExternalDocumentation externalDocumentation(SpringDocProperties springDocProperties) {
    //    return new ExternalDocumentation()
    //            .description("省钱兄官网")
    //            .url("https://www.xiansqx.com");
    //}
}
