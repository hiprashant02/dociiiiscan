package com.box.androidsdk.content.models;

import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.io.File;
import java.util.Date;
import w2.a;
import w2.g;
/* loaded from: classes.dex */
public class BoxDownload extends BoxJsonObject {
    private static final String FIELD_CONTENT_LENGTH = "content_length";
    private static final String FIELD_CONTENT_TYPE = "content_type";
    private static final String FIELD_DATE = "date";
    private static final String FIELD_END_RANGE = "end_range";
    private static final String FIELD_EXPIRATION = "expiration";
    private static final String FIELD_FILE_NAME = "file_name";
    private static final String FIELD_START_RANGE = "start_range";
    private static final String FIELD_TOTAL_RANGE = "total_range";

    public BoxDownload(String str, long j10, String str2, String str3, String str4, String str5) {
        if (!g.g(str)) {
            setFileName(str);
        }
        set(FIELD_CONTENT_LENGTH, Long.valueOf(j10));
        if (!g.g(str2)) {
            set(FIELD_CONTENT_TYPE, str2);
        }
        if (!g.g(str3)) {
            setContentRange(str3);
        }
        if (!g.g(str4)) {
            set(FIELD_DATE, str4);
        }
        if (!g.g(str5)) {
            set(FIELD_EXPIRATION, str5);
        }
    }

    private static final Date parseDate(String str) {
        try {
            return a.d(str);
        } catch (Exception unused) {
            return null;
        }
    }

    public Long getContentLength() {
        return getPropertyAsLong(FIELD_CONTENT_LENGTH);
    }

    public String getContentType() {
        return getPropertyAsString(FIELD_CONTENT_TYPE);
    }

    public Date getDate() {
        return parseDate(getPropertyAsString(FIELD_DATE));
    }

    public Long getEndRange() {
        return getPropertyAsLong(FIELD_END_RANGE);
    }

    public Date getExpiration() {
        return parseDate(getPropertyAsString(FIELD_EXPIRATION));
    }

    public String getFileName() {
        return getPropertyAsString(FIELD_FILE_NAME);
    }

    public File getOutputFile() {
        return null;
    }

    public Long getStartRange() {
        return getPropertyAsLong(FIELD_START_RANGE);
    }

    public Long getTotalRange() {
        return getPropertyAsLong(FIELD_TOTAL_RANGE);
    }

    protected void setContentRange(String str) {
        int lastIndexOf = str.lastIndexOf("/");
        int indexOf = str.indexOf(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
        set(FIELD_START_RANGE, Long.valueOf(Long.parseLong(str.substring(str.indexOf("bytes") + 6, indexOf))));
        set(FIELD_END_RANGE, Long.valueOf(Long.parseLong(str.substring(indexOf + 1, lastIndexOf))));
        set(FIELD_TOTAL_RANGE, Long.valueOf(Long.parseLong(str.substring(lastIndexOf + 1))));
    }

    protected void setFileName(String str) {
        String substring;
        for (String str2 : str.split(AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER)) {
            String trim = str2.trim();
            if (trim.startsWith("filename=")) {
                if (trim.endsWith("\"")) {
                    substring = trim.substring(trim.indexOf("\"") + 1, trim.length() - 1);
                } else {
                    substring = trim.substring(9);
                }
                set(FIELD_FILE_NAME, substring);
            }
        }
    }
}
