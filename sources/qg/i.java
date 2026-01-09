package qg;

import com.microsoft.graph.models.Drive;
import java.util.List;
/* compiled from: DriveRequestBuilder.java */
/* loaded from: classes4.dex */
public class i extends kg.f<Drive> {
    public i(String str, jg.c<?> cVar, List<? extends pg.c> list) {
        super(str, cVar, list);
    }

    public h e(String str) {
        return new h(d("items") + "/" + str, a(), null);
    }

    public h f() {
        return new h(d("root"), a(), null);
    }
}
