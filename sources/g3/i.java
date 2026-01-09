package g3;

import g3.k;
import java.util.Collections;
import java.util.Map;
/* compiled from: Headers.java */
/* loaded from: classes.dex */
public interface i {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public static final i f42782a = new a();

    /* renamed from: b  reason: collision with root package name */
    public static final i f42783b = new k.a().a();

    /* compiled from: Headers.java */
    /* loaded from: classes.dex */
    class a implements i {
        a() {
        }

        @Override // g3.i
        public Map<String, String> getHeaders() {
            return Collections.emptyMap();
        }
    }

    Map<String, String> getHeaders();
}
