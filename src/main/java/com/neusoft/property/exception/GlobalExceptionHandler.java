package com.neusoft.property.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.apache.ibatis.exceptions.PersistenceException;
import org.mybatis.spring.MyBatisSystemException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.CannotGetJdbcConnectionException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * 全局异常处理器
 */
@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 处理数据库连接异常
     */
    @ExceptionHandler({CannotGetJdbcConnectionException.class, MyBatisSystemException.class, DataAccessException.class})
    public String handleDatabaseException(Exception e, HttpServletRequest request, Model model) {
        logger.error("数据库连接异常", e);

        // 提取根本原因
        String rootCause = "未知错误";
        if (e.getCause() != null) {
            rootCause = e.getCause().getMessage();
            if (rootCause == null && e.getCause().getCause() != null) {
                rootCause = e.getCause().getCause().getMessage();
            }
        }

        // 设置友好的错误信息
        String errorMessage = "数据库连接失败！";
        String suggestion = "";

        if (rootCause != null) {
            if (rootCause.contains("Access denied")) {
                errorMessage = "数据库用户名或密码错误！";
                suggestion = "请检查 application.properties 中的 spring.datasource.username 和 spring.datasource.password";
            } else if (rootCause.contains("Unknown database")) {
                errorMessage = "数据库不存在！";
                suggestion = "请确认数据库 'property' 是否存在，如不存在请创建数据库";
            } else if (rootCause.contains("Communications link failure") || rootCause.contains("Connection refused")) {
                errorMessage = "无法连接到MySQL服务器！";
                suggestion = "请确认：1) MySQL服务是否已启动  2) 端口号是否为3306  3) 主机地址是否为localhost";
            } else if (rootCause.contains("connection timeout")) {
                errorMessage = "数据库连接超时！";
                suggestion = "请确认MySQL服务是否正常运行";
            } else {
                errorMessage = "数据库连接异常：" + rootCause;
                suggestion = "请检查数据库配置和MySQL服务状态";
            }
        }

        model.addAttribute("errorTitle", "数据库连接错误");
        model.addAttribute("errorMessage", errorMessage);
        model.addAttribute("suggestion", suggestion);
        model.addAttribute("rootCause", rootCause);
        
        return "error/database";
    }

    /**
     * 处理其他异常
     */
    @ExceptionHandler(Exception.class)
    public String handleException(Exception e, HttpServletRequest request, Model model) {
        logger.error("系统异常", e);
        model.addAttribute("errorTitle", "系统错误");
        model.addAttribute("errorMessage", e.getMessage());
        return "error/general";
    }
}








