package u8;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.DbxWrappedException;
import q8.d;
import s8.c;
/* compiled from: DbxUserAuthRequests.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private final c f53526a;

    public a(c cVar) {
        this.f53526a = cVar;
    }

    public void a() {
        try {
            c cVar = this.f53526a;
            cVar.n(cVar.g().h(), "2/auth/token/revoke", null, false, d.j(), d.j(), d.j());
        } catch (DbxWrappedException e10) {
            String e11 = e10.e();
            com.dropbox.core.d f10 = e10.f();
            throw new DbxApiException(e11, f10, "Unexpected error response for \"token/revoke\":" + e10.d());
        }
    }
}
