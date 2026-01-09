package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
/* loaded from: classes2.dex */
public class UploadErrorException extends DbxApiException {

    /* renamed from: c  reason: collision with root package name */
    public final UploadError f15687c;

    public UploadErrorException(String str, String str2, com.dropbox.core.d dVar, UploadError uploadError) {
        super(str2, dVar, DbxApiException.a(str, dVar, uploadError));
        if (uploadError != null) {
            this.f15687c = uploadError;
            return;
        }
        throw new NullPointerException("errorValue");
    }
}
