package kg;

import com.microsoft.graph.http.BaseCollectionPage;
import com.microsoft.graph.http.ICollectionResponse;
import java.util.List;
/* compiled from: BaseEntityCollectionRequest.java */
/* loaded from: classes4.dex */
public abstract class d<T, T2 extends ICollectionResponse<T>, T3 extends BaseCollectionPage<T, ? extends f<T>>> extends b<T, T2, T3> {
    public d(String str, jg.c<?> cVar, List<? extends pg.c> list, Class<T2> cls, Class<T3> cls2, Class<? extends c<T, ? extends f<T>, T2, T3, ? extends b<T, T2, T3>>> cls3) {
        super(str, cVar, list, cls, cls2, cls3);
    }

    public T3 i() {
        return f(h());
    }
}
