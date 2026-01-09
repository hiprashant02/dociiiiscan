package com.dropbox.core.v2.files;

import com.dropbox.core.DbxApiException;
/* loaded from: classes2.dex */
public class DownloadErrorException extends DbxApiException {

    /* renamed from: c  reason: collision with root package name */
    public final DownloadError f15645c;

    public DownloadErrorException(String str, String str2, com.dropbox.core.d dVar, DownloadError downloadError) {
        super(str2, dVar, DbxApiException.a(str, dVar, downloadError));
        if (downloadError != null) {
            this.f15645c = downloadError;
            return;
        }
        throw new NullPointerException("errorValue");
    }
}
