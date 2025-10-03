package com.rsj.cloud.util;

import lombok.RequiredArgsConstructor;
import org.springframework.core.env.Environment;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Field;
import java.text.MessageFormat;
import java.util.Arrays;
import java.util.Map;

@RequiredArgsConstructor
@Component
public class AuditUtil {

    private final Environment environment;

    public String getSuccessMsg(String url) {
        String auditMsg = environment.getProperty(url + ".text", "Action success");
        String[] params = environment.getProperty(url + ".params", "").split(",");
        fillParams(url, params);
        return MessageFormat.format(auditMsg, params);
    }

    public String getErrorMsg(String url) {
        String auditMsg = environment.getProperty(url + ".error", "Action failed");
        String[] params = environment.getProperty(url + ".params", "").split(",");
        fillParams(url, params);
        return MessageFormat.format(auditMsg, params);
    }

    public String getUserName() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null) {
            return authentication.getName();
        }
        return "server";
    }

    public void fillParams(String url, String[] params) {
        ServletRequestAttributes requestAttributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (requestAttributes == null) {
            return;
        }
        Object req = requestAttributes.getAttribute("REQUEST_BODY", RequestAttributes.SCOPE_REQUEST);
        String className = environment.getProperty(url + ".class", "Object");;
        Object requestObj = null;
        Class<?> clazz = null;
        try {
            clazz = Class.forName(className);
            requestObj = clazz.cast(req);
            for (int i = 0; i < params.length; i++) {
                params[i] = params[i].trim();
                params[i] = getData(requestObj, clazz, params[i]).toString();
            }
        } catch (ClassNotFoundException e) {
            Arrays.fill(params, "-");
        }
    }

    static<T> Object getData(Object obj, Class<T> clazz, String fieldName) {
        Field field = null;
        try {
            field = clazz.getDeclaredField(fieldName);
            field.setAccessible(true);
            Object value = field.get(obj);
            return value == null ? "-" : value;
        } catch (Exception e) {
            return "-";
        }
    }
}
