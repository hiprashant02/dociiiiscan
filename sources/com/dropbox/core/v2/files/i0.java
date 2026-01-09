package com.dropbox.core.v2.files;

import com.dropbox.core.DbxWrappedException;
import com.dropbox.core.v2.files.UploadError;
import com.dropbox.core.v2.files.l;
import o8.a;
/* compiled from: UploadUploader.java */
/* loaded from: classes2.dex */
public class i0 extends n8.g<l, UploadError, UploadErrorException> {
    public i0(a.c cVar, String str) {
        super(cVar, l.a.f15801b, UploadError.b.f15686b, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n8.g
    /* renamed from: n */
    public UploadErrorException d(DbxWrappedException dbxWrappedException) {
        return new UploadErrorException("2/files/upload", dbxWrappedException.e(), dbxWrappedException.f(), (UploadError) dbxWrappedException.d());
    }
}
