package b9;

import b9.b;
import com.dropbox.core.DbxApiException;
import com.dropbox.core.DbxWrappedException;
import n8.g;
import o8.a;
import q8.d;
/* compiled from: UploadSessionStartUploader.java */
/* loaded from: classes2.dex */
public class c extends g<b, Void, DbxApiException> {
    public c(a.c cVar, String str) {
        super(cVar, b.a.f7618b, d.j(), str);
    }

    @Override // n8.g
    protected DbxApiException d(DbxWrappedException dbxWrappedException) {
        String e10 = dbxWrappedException.e();
        com.dropbox.core.d f10 = dbxWrappedException.f();
        return new DbxApiException(e10, f10, "Unexpected error response for \"upload_session/start\":" + dbxWrappedException.d());
    }
}
