package qg;

import com.microsoft.graph.models.User;
import java.util.List;
/* compiled from: UserRequestBuilder.java */
/* loaded from: classes4.dex */
public class k extends kg.f<User> {
    public k(String str, jg.c<?> cVar, List<? extends pg.c> list) {
        super(str, cVar, list);
    }

    public i e() {
        return new i(d("drive"), a(), null);
    }
}
