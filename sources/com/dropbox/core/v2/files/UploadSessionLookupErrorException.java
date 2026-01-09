package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
/* loaded from: classes2.dex */
public class UploadSessionLookupErrorException extends DbxApiException {

    /* renamed from: c  reason: collision with root package name */
    public final UploadSessionLookupError f15707c;

    public UploadSessionLookupErrorException(String str, String str2, com.dropbox.core.d dVar, UploadSessionLookupError uploadSessionLookupError) {
        super(str2, dVar, DbxApiException.a(str, dVar, uploadSessionLookupError));
        if (uploadSessionLookupError != null) {
            this.f15707c = uploadSessionLookupError;
            return;
        }
        throw new NullPointerException("errorValue");
    }
}
