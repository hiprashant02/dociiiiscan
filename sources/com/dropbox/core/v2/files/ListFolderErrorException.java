package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
/* loaded from: classes2.dex */
public class ListFolderErrorException extends DbxApiException {

    /* renamed from: c  reason: collision with root package name */
    public final ListFolderError f15664c;

    public ListFolderErrorException(String str, String str2, com.dropbox.core.d dVar, ListFolderError listFolderError) {
        super(str2, dVar, DbxApiException.a(str, dVar, listFolderError));
        if (listFolderError != null) {
            this.f15664c = listFolderError;
            return;
        }
        throw new NullPointerException("errorValue");
    }
}
