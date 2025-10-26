package com.lll.travelplanner.util;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MyResponse {
    private int code;
    private String msg;
    private Object data;

    public static MyResponse success(String successMsg, Object data) {
        return new MyResponse(200, successMsg, data);
    }

    public static MyResponse error(int errCode, String errMsg) {
        return new MyResponse(errCode, errMsg, null);
    }
}
