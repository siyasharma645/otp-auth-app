package com.event.otp_demo.dto;

public class ApiRes {

    private boolean ok;
    private String msg;

    public ApiRes() {
    }

    public ApiRes(boolean ok, String msg) {
        this.ok = ok;
        this.msg = msg;
    }

    public boolean isOk() {
        return ok;
    }

    public void setOk(boolean ok) {
        this.ok = ok;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }
}