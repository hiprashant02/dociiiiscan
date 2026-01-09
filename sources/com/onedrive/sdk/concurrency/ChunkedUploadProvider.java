package com.onedrive.sdk.concurrency;

import com.onedrive.sdk.extensions.ChunkedUploadResult;
import com.onedrive.sdk.extensions.IOneDriveClient;
import com.onedrive.sdk.extensions.UploadSession;
import com.onedrive.sdk.options.Option;
import java.io.InputStream;
import java.security.InvalidParameterException;
import java.util.List;
/* loaded from: classes3.dex */
public class ChunkedUploadProvider<UploadType> {
    private static final int DEFAULT_CHUNK_SIZE = 5242880;
    private static final int MAXIMUM_CHUNK_SIZE = 62914560;
    private static final int MAXIMUM_RETRY_TIMES = 3;
    private static final int REQUIRED_CHUNK_SIZE_INCREMENT = 327680;
    private final IOneDriveClient mClient;
    private final InputStream mInputStream;
    private int mReadSoFar;
    private final ChunkedUploadResponseHandler<UploadType> mResponseHandler;
    private final int mStreamSize;
    private final String mUploadUrl;

    public ChunkedUploadProvider(UploadSession uploadSession, IOneDriveClient iOneDriveClient, InputStream inputStream, int i10, Class<UploadType> cls) {
        if (uploadSession != null) {
            if (iOneDriveClient != null) {
                if (inputStream != null) {
                    if (i10 > 0) {
                        this.mClient = iOneDriveClient;
                        this.mReadSoFar = 0;
                        this.mInputStream = inputStream;
                        this.mStreamSize = i10;
                        this.mUploadUrl = uploadSession.uploadUrl;
                        this.mResponseHandler = new ChunkedUploadResponseHandler<>(cls);
                        return;
                    }
                    throw new InvalidParameterException("Stream size should larger than 0.");
                }
                throw new InvalidParameterException("Input stream is null.");
            }
            throw new InvalidParameterException("OneDrive client is null.");
        }
        throw new InvalidParameterException("Upload session is null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void upload(List<Option> list, IProgressCallback<UploadType> iProgressCallback, int... iArr) {
        int i10;
        int i11;
        int read;
        if (iArr.length > 0) {
            i10 = iArr[0];
        } else {
            i10 = DEFAULT_CHUNK_SIZE;
        }
        if (iArr.length > 1) {
            i11 = iArr[1];
        } else {
            i11 = 3;
        }
        if (i10 % REQUIRED_CHUNK_SIZE_INCREMENT == 0) {
            if (i10 <= MAXIMUM_CHUNK_SIZE) {
                byte[] bArr = new byte[i10];
                while (this.mReadSoFar < this.mStreamSize && (read = this.mInputStream.read(bArr)) != -1) {
                    ChunkedUploadResult upload = new ChunkedUploadRequest(this.mUploadUrl, this.mClient, list, bArr, read, i11, this.mReadSoFar, this.mStreamSize).upload(this.mResponseHandler);
                    if (upload.uploadCompleted()) {
                        int i12 = this.mStreamSize;
                        iProgressCallback.progress(i12, i12);
                        iProgressCallback.success(upload.getItem());
                        return;
                    }
                    if (upload.chunkCompleted()) {
                        iProgressCallback.progress(this.mReadSoFar, this.mStreamSize);
                    } else if (upload.hasError()) {
                        iProgressCallback.failure(upload.getError());
                        return;
                    }
                    this.mReadSoFar += read;
                }
                return;
            }
            throw new IllegalArgumentException("Please set chunk size smaller than 60 MiB");
        }
        throw new IllegalArgumentException("Chunk size must be a multiple of 320 KiB");
    }
}
