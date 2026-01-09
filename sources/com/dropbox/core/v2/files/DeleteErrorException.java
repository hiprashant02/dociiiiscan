package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
/* loaded from: classes2.dex */
public class DeleteErrorException extends DbxApiException {

    /* renamed from: c  reason: collision with root package name */
    public final DeleteError f15638c;

    public DeleteErrorException(String str, String str2, com.dropbox.core.d dVar, DeleteError deleteError) {
        super(str2, dVar, DbxApiException.a(str, dVar, deleteError));
        if (deleteError != null) {
            this.f15638c = deleteError;
            return;
        }
        throw new NullPointerException("errorValue");
    }
}
