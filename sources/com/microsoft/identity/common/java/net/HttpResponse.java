package com.microsoft.identity.common.java.net;

import com.microsoft.identity.common.java.util.StringUtil;
import java.util.Date;
import java.util.List;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class HttpResponse {
    private final Date mDate;
    private final String mResponseBody;
    private final Map<String, List<String>> mResponseHeaders;
    private final int mStatusCode;

    public HttpResponse(int i10, String str, Map<String, List<String>> map) {
        this(new Date(), i10, str, map);
    }

    public String getBody() {
        return this.mResponseBody;
    }

    public Date getDate() {
        return new Date(this.mDate.getTime());
    }

    public String getHeaderValue(@NonNull String str, int i10) {
        List<String> list;
        if (str != null) {
            if (this.mResponseHeaders == null || i10 < 0 || StringUtil.isNullOrEmpty(str) || (list = this.mResponseHeaders.get(str)) == null || list.size() <= i10) {
                return null;
            }
            return list.get(i10);
        }
        throw new NullPointerException("key is marked non-null but is null");
    }

    public Map<String, List<String>> getHeaders() {
        return this.mResponseHeaders;
    }

    public int getStatusCode() {
        return this.mStatusCode;
    }

    public String toString() {
        return "HttpResponse{mStatusCode=" + this.mStatusCode + ", mResponseBody='" + this.mResponseBody + "', mResponseHeaders=" + this.mResponseHeaders + '}';
    }

    public HttpResponse(@NonNull Date date, int i10, String str, Map<String, List<String>> map) {
        if (date != null) {
            this.mDate = new Date(date.getTime());
            this.mStatusCode = i10;
            this.mResponseBody = str;
            this.mResponseHeaders = map;
            return;
        }
        throw new NullPointerException("date is marked non-null but is null");
    }
}
