package e9;

import com.dropbox.core.DbxApiException;
import com.dropbox.core.DbxWrappedException;
import e9.c;
/* compiled from: DbxUserUsersRequests.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final s8.c f41934a;

    public b(s8.c cVar) {
        this.f41934a = cVar;
    }

    public c a() {
        try {
            s8.c cVar = this.f41934a;
            return (c) cVar.n(cVar.g().h(), "2/users/get_current_account", null, false, q8.d.j(), c.a.f41943b, q8.d.j());
        } catch (DbxWrappedException e10) {
            String e11 = e10.e();
            com.dropbox.core.d f10 = e10.f();
            throw new DbxApiException(e11, f10, "Unexpected error response for \"get_current_account\":" + e10.d());
        }
    }
}
