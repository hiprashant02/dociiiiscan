package com.dropbox.core.v2.files;

import com.dropbox.core.DbxWrappedException;
import com.dropbox.core.v2.files.UploadSessionFinishError;
import com.dropbox.core.v2.files.l;
import o8.a;
/* compiled from: UploadSessionFinishUploader.java */
/* loaded from: classes2.dex */
public class f0 extends n8.g<l, UploadSessionFinishError, UploadSessionFinishErrorException> {
    public f0(a.c cVar, String str) {
        super(cVar, l.a.f15801b, UploadSessionFinishError.b.f15696b, str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n8.g
    /* renamed from: n */
    public UploadSessionFinishErrorException d(DbxWrappedException dbxWrappedException) {
        return new UploadSessionFinishErrorException("2/files/upload_session/finish", dbxWrappedException.e(), dbxWrappedException.f(), (UploadSessionFinishError) dbxWrappedException.d());
    }
}
