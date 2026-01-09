package rd;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final Map f51864a = new HashMap();

    /* compiled from: com.google.mlkit:common@@18.8.0 */
    @KeepForSdk
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final Class f51865a;

        /* renamed from: b  reason: collision with root package name */
        private final ad.b f51866b;

        @KeepForSdk
        public <RemoteT extends b> a(Class<RemoteT> cls, ad.b<Object> bVar) {
            this.f51865a = cls;
            this.f51866b = bVar;
        }

        final ad.b a() {
            return this.f51866b;
        }

        final Class b() {
            return this.f51865a;
        }
    }

    @KeepForSdk
    public c(Set<a> set) {
        for (a aVar : set) {
            this.f51864a.put(aVar.b(), aVar.a());
        }
    }
}
