package com.onedrive.sdk.http;

import com.ironsource.b9;
import com.onedrive.sdk.core.ClientException;
import com.onedrive.sdk.core.OneDriveErrorCodes;
import com.onedrive.sdk.options.HeaderOption;
import com.onedrive.sdk.serializer.ISerializer;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class OneDriveServiceException extends ClientException {
    public static final int INDENT_SPACES = 3;
    public static final int INTERNAL_SERVER_ERROR = 500;
    protected static final int MAX_BREVITY_LENGTH = 50;
    protected static final int MAX_BYTE_COUNT_BEFORE_TRUNCATION = 8;
    protected static final char NEW_LINE = '\n';
    protected static final String TRUNCATION_MARKER = "[...]";
    protected static final String X_THROWSITE = "x-throwsite";
    private final OneDriveErrorResponse mError;
    private final String mMethod;
    private final String mRequestBody;
    private final List<String> mRequestHeaders;
    private final int mResponseCode;
    private final List<String> mResponseHeaders;
    private final String mResponseMessage;
    private final String mUrl;

    /* JADX INFO: Access modifiers changed from: protected */
    public OneDriveServiceException(String str, String str2, List<String> list, String str3, int i10, String str4, List<String> list2, OneDriveErrorResponse oneDriveErrorResponse) {
        super(str4, null, null);
        this.mMethod = str;
        this.mUrl = str2;
        this.mRequestHeaders = list;
        this.mRequestBody = str3;
        this.mResponseCode = i10;
        this.mResponseMessage = str4;
        this.mResponseHeaders = list2;
        this.mError = oneDriveErrorResponse;
    }

    public static <T> OneDriveServiceException createFromConnection(IHttpRequest iHttpRequest, T t10, ISerializer iSerializer, IConnection iConnection) {
        String str;
        Exception e10;
        OneDriveErrorResponse oneDriveErrorResponse;
        String str2;
        String requestMethod = iConnection.getRequestMethod();
        String url = iHttpRequest.getRequestUrl().toString();
        LinkedList linkedList = new LinkedList();
        for (HeaderOption headerOption : iHttpRequest.getHeaders()) {
            linkedList.add(headerOption.getName() + " : " + headerOption.getValue());
        }
        OneDriveErrorResponse oneDriveErrorResponse2 = null;
        if (t10 instanceof byte[]) {
            byte[] bArr = (byte[]) t10;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("byte[");
            sb2.append(bArr.length);
            sb2.append(b9.i.f23668e);
            sb2.append(" {");
            for (int i10 = 0; i10 < 8 && i10 < bArr.length; i10++) {
                sb2.append((int) bArr[i10]);
                sb2.append(", ");
            }
            if (bArr.length > 8) {
                sb2.append(TRUNCATION_MARKER);
                sb2.append("}");
            }
            str = sb2.toString();
        } else if (t10 != null) {
            str = iSerializer.serializeObject(t10);
        } else {
            str = null;
        }
        int responseCode = iConnection.getResponseCode();
        LinkedList linkedList2 = new LinkedList();
        Map<String, String> headers = iConnection.getHeaders();
        for (String str3 : headers.keySet()) {
            if (str3 == null) {
                str2 = "";
            } else {
                str2 = str3 + " : ";
            }
            linkedList2.add(str2 + headers.get(str3));
        }
        String responseMessage = iConnection.getResponseMessage();
        String streamToString = DefaultHttpProvider.streamToString(iConnection.getInputStream());
        String str4 = headers.get("Content-Type");
        if (str4 != null && str4.contains("application/json")) {
            try {
                oneDriveErrorResponse2 = (OneDriveErrorResponse) iSerializer.deserializeObject(streamToString, OneDriveErrorResponse.class);
                e10 = null;
            } catch (Exception e11) {
                e10 = e11;
            }
        } else {
            e10 = null;
        }
        if (oneDriveErrorResponse2 == null) {
            OneDriveErrorResponse oneDriveErrorResponse3 = new OneDriveErrorResponse();
            OneDriveError oneDriveError = new OneDriveError();
            oneDriveErrorResponse3.error = oneDriveError;
            oneDriveError.code = "Unable to parse error response message";
            oneDriveError.message = "Raw error: " + streamToString;
            if (e10 != null) {
                oneDriveErrorResponse3.error.innererror = new OneDriveInnerError();
                oneDriveErrorResponse3.error.innererror.code = e10.getMessage();
            }
            oneDriveErrorResponse = oneDriveErrorResponse3;
        } else {
            oneDriveErrorResponse = oneDriveErrorResponse2;
        }
        if (responseCode == 500) {
            return new OneDriveFatalServiceException(requestMethod, url, linkedList, str, responseCode, responseMessage, linkedList2, oneDriveErrorResponse);
        }
        return new OneDriveServiceException(requestMethod, url, linkedList, str, responseCode, responseMessage, linkedList2, oneDriveErrorResponse);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return getMessage(false);
    }

    public List<String> getResponseHeaders() {
        return this.mResponseHeaders;
    }

    public OneDriveError getServiceError() {
        return this.mError.error;
    }

    @Override // com.onedrive.sdk.core.ClientException
    public boolean isError(OneDriveErrorCodes oneDriveErrorCodes) {
        if (getServiceError() != null) {
            return getServiceError().isError(oneDriveErrorCodes);
        }
        return false;
    }

    public String getMessage(boolean z10) {
        OneDriveErrorResponse oneDriveErrorResponse;
        StringBuilder sb2 = new StringBuilder();
        OneDriveErrorResponse oneDriveErrorResponse2 = this.mError;
        if (oneDriveErrorResponse2 != null && oneDriveErrorResponse2.error != null) {
            sb2.append("Error code: ");
            sb2.append(this.mError.error.code);
            sb2.append(NEW_LINE);
            sb2.append("Error message: ");
            sb2.append(this.mError.error.message);
            sb2.append(NEW_LINE);
            sb2.append(NEW_LINE);
        }
        sb2.append(this.mMethod);
        sb2.append(' ');
        sb2.append(this.mUrl);
        sb2.append(NEW_LINE);
        for (String str : this.mRequestHeaders) {
            if (z10) {
                sb2.append(str);
            } else {
                String substring = str.substring(0, Math.min(50, str.length()));
                sb2.append(substring);
                if (substring.length() == 50) {
                    sb2.append(TRUNCATION_MARKER);
                }
            }
            sb2.append(NEW_LINE);
        }
        String str2 = this.mRequestBody;
        if (str2 != null) {
            if (z10) {
                sb2.append(str2);
            } else {
                String substring2 = this.mRequestBody.substring(0, Math.min(50, str2.length()));
                sb2.append(substring2);
                if (substring2.length() == 50) {
                    sb2.append(TRUNCATION_MARKER);
                }
            }
        }
        sb2.append(NEW_LINE);
        sb2.append(NEW_LINE);
        sb2.append(this.mResponseCode);
        sb2.append(" : ");
        sb2.append(this.mResponseMessage);
        sb2.append(NEW_LINE);
        for (String str3 : this.mResponseHeaders) {
            if (z10) {
                sb2.append(str3);
                sb2.append(NEW_LINE);
            } else if (str3.toLowerCase(Locale.ROOT).startsWith(X_THROWSITE)) {
                sb2.append(str3);
                sb2.append(NEW_LINE);
            }
        }
        if (z10 && (oneDriveErrorResponse = this.mError) != null && oneDriveErrorResponse.rawObject != null) {
            try {
                sb2.append(new JSONObject(this.mError.rawObject.toString()).toString(3));
                sb2.append(NEW_LINE);
            } catch (JSONException unused) {
                sb2.append("[Warning: Unable to parse error message body]");
                sb2.append(NEW_LINE);
                sb2.append(this.mError.rawObject.toString());
                sb2.append(NEW_LINE);
            }
        } else {
            sb2.append(TRUNCATION_MARKER);
            sb2.append(NEW_LINE);
            sb2.append(NEW_LINE);
            sb2.append("[Some information was truncated for brevity, enable debug logging for more details]");
        }
        return sb2.toString();
    }
}
