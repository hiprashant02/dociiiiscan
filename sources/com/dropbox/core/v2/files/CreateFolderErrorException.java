package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
/* loaded from: classes2.dex */
public class CreateFolderErrorException extends DbxApiException {

    /* renamed from: c  reason: collision with root package name */
    public final CreateFolderError f15629c;

    public CreateFolderErrorException(String str, String str2, com.dropbox.core.d dVar, CreateFolderError createFolderError) {
        super(str2, dVar, DbxApiException.a(str, dVar, createFolderError));
        if (createFolderError != null) {
            this.f15629c = createFolderError;
            return;
        }
        throw new NullPointerException("errorValue");
    }
}
