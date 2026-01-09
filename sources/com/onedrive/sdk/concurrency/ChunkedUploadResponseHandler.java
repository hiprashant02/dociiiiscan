package com.onedrive.sdk.concurrency;

import com.onedrive.sdk.extensions.ChunkedUploadResult;
import com.onedrive.sdk.extensions.UploadSession;
import com.onedrive.sdk.http.DefaultHttpProvider;
import com.onedrive.sdk.http.IConnection;
import com.onedrive.sdk.http.IHttpRequest;
import com.onedrive.sdk.http.IStatefulResponseHandler;
import com.onedrive.sdk.http.OneDriveServiceException;
import com.onedrive.sdk.logger.ILogger;
import com.onedrive.sdk.serializer.ISerializer;
import java.io.BufferedInputStream;
/* loaded from: classes3.dex */
public class ChunkedUploadResponseHandler<UploadType> implements IStatefulResponseHandler<ChunkedUploadResult, UploadType> {
    private final Class<UploadType> mDeserializeTypeClass;

    public ChunkedUploadResponseHandler(Class<UploadType> cls) {
        this.mDeserializeTypeClass = cls;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v2 */
    @Override // com.onedrive.sdk.http.IStatefulResponseHandler
    public ChunkedUploadResult generateResult(IHttpRequest iHttpRequest, IConnection iConnection, ISerializer iSerializer, ILogger iLogger) {
        ?? r02 = 0;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            if (iConnection.getResponseCode() == 202) {
                iLogger.logDebug("Chunk bytes has been accepted by the server.");
                BufferedInputStream bufferedInputStream = new BufferedInputStream(iConnection.getInputStream());
                ChunkedUploadResult chunkedUploadResult = new ChunkedUploadResult((UploadSession) iSerializer.deserializeObject(DefaultHttpProvider.streamToString(bufferedInputStream), UploadSession.class));
                bufferedInputStream.close();
                return chunkedUploadResult;
            }
            if (iConnection.getResponseCode() != 201 && iConnection.getResponseCode() != 200) {
                if (iConnection.getResponseCode() >= 400) {
                    iLogger.logDebug("Receiving error during upload, see detail on result error");
                    return new ChunkedUploadResult(OneDriveServiceException.createFromConnection(iHttpRequest, null, iSerializer, iConnection));
                }
                return null;
            }
            iLogger.logDebug("Upload session is completed, uploaded item returned.");
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(iConnection.getInputStream());
            ChunkedUploadResult chunkedUploadResult2 = new ChunkedUploadResult(iSerializer.deserializeObject(DefaultHttpProvider.streamToString(bufferedInputStream2), this.mDeserializeTypeClass));
            bufferedInputStream2.close();
            return chunkedUploadResult2;
        } catch (Throwable th3) {
            th = th3;
            r02 = iHttpRequest;
            if (r02 != 0) {
                r02.close();
            }
            throw th;
        }
    }

    @Override // com.onedrive.sdk.http.IStatefulResponseHandler
    public void configConnection(IConnection iConnection) {
    }
}
