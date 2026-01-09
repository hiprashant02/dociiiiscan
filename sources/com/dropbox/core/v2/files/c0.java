package com.dropbox.core.v2.files;

import com.dropbox.core.DbxWrappedException;
import com.dropbox.core.v2.files.UploadSessionLookupError;
import o8.a;
/* compiled from: UploadSessionAppendV2Uploader.java */
/* loaded from: classes2.dex */
public class c0 extends n8.g<Void, UploadSessionLookupError, UploadSessionLookupErrorException> {
    public c0(a.c cVar, String str) {
        super(cVar, q8.d.j(), UploadSessionLookupError.b.f15706b, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n8.g
    /* renamed from: n */
    public UploadSessionLookupErrorException d(DbxWrappedException dbxWrappedException) {
        return new UploadSessionLookupErrorException("2/files/upload_session/append_v2", dbxWrappedException.e(), dbxWrappedException.f(), (UploadSessionLookupError) dbxWrappedException.d());
    }
}
