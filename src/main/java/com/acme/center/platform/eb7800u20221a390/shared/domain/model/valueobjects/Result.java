package com.acme.center.platform.eb7800u20221a390.shared.domain.model.valueobjects;

import com.sun.imageio.plugins.common.SimpleRenderedImage;
import lombok.Getter;

@Getter
public class Result<T> {
    private final boolean success;
    private final T value ;
    private String messageKey;
    private final String errorCode;

    private Result(boolean success, T value, String messageKey, String errorCode){
        this.success = success;
        this.value = value;
        this.messageKey =messageKey;
        this.errorCode = errorCode;
    }

    public static <T>  Result<T>  success(T value) {
         return new Result<>(true,  value , null, null );
    }

    public static <T> Result<T> failure(String messageKey, String errorCode){
         return new Result<>(false, null , messageKey, errorCode);
    }
    
}
