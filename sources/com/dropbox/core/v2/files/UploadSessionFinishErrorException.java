package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
/* loaded from: classes2.dex */
public class UploadSessionFinishErrorException extends DbxApiException {

    /* renamed from: c  reason: collision with root package name */
    public final UploadSessionFinishError f15697c;

    public UploadSessionFinishErrorException(String str, String str2, com.dropbox.core.d dVar, UploadSessionFinishError uploadSessionFinishError) {
        super(str2, dVar, DbxApiException.a(str, dVar, uploadSessionFinishError));
        if (uploadSessionFinishError != null) {
            this.f15697c = uploadSessionFinishError;
            return;
        }
        throw new NullPointerException("errorValue");
    }
}
