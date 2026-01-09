package s8;

import com.dropbox.core.v2.common.PathRoot;
import java.util.List;
import n8.e;
import o8.a;
/* compiled from: DbxClientV2.java */
/* loaded from: classes2.dex */
public class a extends b {

    /* compiled from: DbxClientV2.java */
    /* renamed from: s8.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private static final class C0699a extends c {

        /* renamed from: f  reason: collision with root package name */
        private final p8.a f52322f;

        C0699a(e eVar, p8.a aVar, n8.d dVar, String str, PathRoot pathRoot) {
            super(eVar, dVar, str, pathRoot);
            if (aVar != null) {
                this.f52322f = aVar;
                return;
            }
            throw new NullPointerException("credential");
        }

        @Override // s8.c
        protected void b(List<a.C0650a> list) {
            com.dropbox.core.c.v(list);
            com.dropbox.core.c.a(list, this.f52322f.g());
        }

        @Override // s8.c
        boolean c() {
            if (this.f52322f.i() != null) {
                return true;
            }
            return false;
        }

        @Override // s8.c
        boolean k() {
            if (c() && this.f52322f.a()) {
                return true;
            }
            return false;
        }

        @Override // s8.c
        public p8.c l() {
            this.f52322f.j(h());
            return new p8.c(this.f52322f.g(), (this.f52322f.h().longValue() - System.currentTimeMillis()) / 1000);
        }
    }

    public a(e eVar, String str) {
        this(eVar, str, n8.d.f49156e, null);
    }

    public a(e eVar, String str, n8.d dVar, String str2) {
        this(eVar, new p8.a(str), dVar, str2, null);
    }

    private a(e eVar, p8.a aVar, n8.d dVar, String str, PathRoot pathRoot) {
        super(new C0699a(eVar, aVar, dVar, str, pathRoot));
    }
}
