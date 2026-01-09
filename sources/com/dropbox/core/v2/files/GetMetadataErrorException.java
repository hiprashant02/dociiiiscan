package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
/* loaded from: classes2.dex */
public class GetMetadataErrorException extends DbxApiException {

    /* renamed from: c  reason: collision with root package name */
    public final GetMetadataError f15650c;

    public GetMetadataErrorException(String str, String str2, com.dropbox.core.d dVar, GetMetadataError getMetadataError) {
        super(str2, dVar, DbxApiException.a(str, dVar, getMetadataError));
        if (getMetadataError != null) {
            this.f15650c = getMetadataError;
            return;
        }
        throw new NullPointerException("errorValue");
    }
}
