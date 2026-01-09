package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
/* loaded from: classes2.dex */
public class ListFolderContinueErrorException extends DbxApiException {

    /* renamed from: c  reason: collision with root package name */
    public final ListFolderContinueError f15657c;

    public ListFolderContinueErrorException(String str, String str2, com.dropbox.core.d dVar, ListFolderContinueError listFolderContinueError) {
        super(str2, dVar, DbxApiException.a(str, dVar, listFolderContinueError));
        if (listFolderContinueError != null) {
            this.f15657c = listFolderContinueError;
            return;
        }
        throw new NullPointerException("errorValue");
    }
}
