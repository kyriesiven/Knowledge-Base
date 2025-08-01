package com.siven.wiki.req;

import javax.validation.constraints.Max;
import javax.validation.constraints.NotNull;

public class PageReq {

    @NotNull(message = "【页码】不能为空") // 校验规则 NotNull：字段不能为空
    private int page; // 页码

    @NotNull(message = "【每条页数】不能为空") // 校验规则
    @Max(value = 1000, message = "【每页条数】不能超过1000") // 校验规则
    private int size; // 条数

    public int getPage() {
        return page;
    }

    public void setPage(int page) {
        this.page = page;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    @Override
    // toString主要用来打印日志
    public String toString(){
        final StringBuffer sb = new StringBuffer("PageReq{");
        sb.append("page=").append(page);
        sb.append(", size=").append(size);
        sb.append('}');
        return sb.toString();
    }
}