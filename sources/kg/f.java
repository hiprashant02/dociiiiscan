package kg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
/* compiled from: BaseRequestBuilder.java */
/* loaded from: classes4.dex */
public abstract class f<T> {

    /* renamed from: a  reason: collision with root package name */
    private final jg.c<?> f47761a;

    /* renamed from: b  reason: collision with root package name */
    private final String f47762b;

    /* renamed from: c  reason: collision with root package name */
    private final List<pg.c> f47763c;

    public f(String str, jg.c<?> cVar, List<? extends pg.c> list) {
        ArrayList arrayList = new ArrayList();
        this.f47763c = arrayList;
        Objects.requireNonNull(str, "parameter requestUrl cannot be null");
        this.f47762b = str;
        Objects.requireNonNull(cVar, "parameter client cannot be null");
        this.f47761a = cVar;
        if (list != null) {
            arrayList.addAll(list);
        }
    }

    public jg.c<?> a() {
        return this.f47761a;
    }

    public List<? extends pg.c> b(pg.c... cVarArr) {
        List<pg.c> list;
        if (cVarArr != null && cVarArr.length > 0) {
            list = Arrays.asList(cVarArr);
        } else {
            list = this.f47763c;
        }
        return Collections.unmodifiableList(list);
    }

    public String c() {
        return this.f47762b;
    }

    public String d(String str) {
        Objects.requireNonNull(str, "parameter urlSegment cannot be null");
        return this.f47762b + "/" + str;
    }
}
