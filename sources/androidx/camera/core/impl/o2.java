package androidx.camera.core.impl;

import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.o2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
/* compiled from: UseCaseAttachState.java */
/* loaded from: classes.dex */
public final class o2 {

    /* renamed from: a  reason: collision with root package name */
    private final String f3010a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, b> f3011b = new LinkedHashMap();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UseCaseAttachState.java */
    /* loaded from: classes.dex */
    public interface a {
        boolean a(b bVar);
    }

    /* compiled from: UseCaseAttachState.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final SessionConfig f3012a;

        /* renamed from: b  reason: collision with root package name */
        private final p2<?> f3013b;

        /* renamed from: c  reason: collision with root package name */
        private final f2 f3014c;

        /* renamed from: d  reason: collision with root package name */
        private final List<UseCaseConfigFactory.CaptureType> f3015d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f3016e = false;

        /* renamed from: f  reason: collision with root package name */
        private boolean f3017f = false;

        b(SessionConfig sessionConfig, p2<?> p2Var, f2 f2Var, List<UseCaseConfigFactory.CaptureType> list) {
            this.f3012a = sessionConfig;
            this.f3013b = p2Var;
            this.f3014c = f2Var;
            this.f3015d = list;
        }

        boolean a() {
            return this.f3017f;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public boolean b() {
            return this.f3016e;
        }

        public List<UseCaseConfigFactory.CaptureType> c() {
            return this.f3015d;
        }

        public SessionConfig d() {
            return this.f3012a;
        }

        public f2 e() {
            return this.f3014c;
        }

        public p2<?> f() {
            return this.f3013b;
        }

        void g(boolean z10) {
            this.f3017f = z10;
        }

        void h(boolean z10) {
            this.f3016e = z10;
        }

        public String toString() {
            return "UseCaseAttachInfo{mSessionConfig=" + this.f3012a + ", mUseCaseConfig=" + this.f3013b + ", mStreamSpec=" + this.f3014c + ", mCaptureTypes=" + this.f3015d + ", mAttached=" + this.f3016e + ", mActive=" + this.f3017f + '}';
        }
    }

    public o2(String str) {
        this.f3010a = str;
    }

    private b k(String str, SessionConfig sessionConfig, p2<?> p2Var, f2 f2Var, List<UseCaseConfigFactory.CaptureType> list) {
        b bVar = this.f3011b.get(str);
        if (bVar == null) {
            b bVar2 = new b(sessionConfig, p2Var, f2Var, list);
            this.f3011b.put(str, bVar2);
            return bVar2;
        }
        return bVar;
    }

    private Collection<SessionConfig> l(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f3011b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().d());
            }
        }
        return arrayList;
    }

    private Collection<p2<?>> m(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f3011b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue().f());
            }
        }
        return arrayList;
    }

    private Collection<b> n(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f3011b.entrySet()) {
            if (aVar == null || aVar.a(entry.getValue())) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean p(b bVar) {
        if (bVar.a() && bVar.b()) {
            return true;
        }
        return false;
    }

    public SessionConfig.g e() {
        SessionConfig.g gVar = new SessionConfig.g();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f3011b.entrySet()) {
            b value = entry.getValue();
            if (value.a() && value.b()) {
                gVar.b(value.d());
                arrayList.add(entry.getKey());
            }
        }
        androidx.camera.core.n1.a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.f3010a);
        return gVar;
    }

    public Collection<SessionConfig> f() {
        return Collections.unmodifiableCollection(l(new a() { // from class: androidx.camera.core.impl.n2
            @Override // androidx.camera.core.impl.o2.a
            public final boolean a(o2.b bVar) {
                boolean p10;
                p10 = o2.p(bVar);
                return p10;
            }
        }));
    }

    public SessionConfig.g g() {
        SessionConfig.g gVar = new SessionConfig.g();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, b> entry : this.f3011b.entrySet()) {
            b value = entry.getValue();
            if (value.b()) {
                gVar.b(value.d());
                arrayList.add(entry.getKey());
            }
        }
        androidx.camera.core.n1.a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.f3010a);
        return gVar;
    }

    public Collection<SessionConfig> h() {
        return Collections.unmodifiableCollection(l(new a() { // from class: androidx.camera.core.impl.l2
            @Override // androidx.camera.core.impl.o2.a
            public final boolean a(o2.b bVar) {
                boolean b10;
                b10 = bVar.b();
                return b10;
            }
        }));
    }

    public Collection<p2<?>> i() {
        return Collections.unmodifiableCollection(m(new a() { // from class: androidx.camera.core.impl.m2
            @Override // androidx.camera.core.impl.o2.a
            public final boolean a(o2.b bVar) {
                boolean b10;
                b10 = bVar.b();
                return b10;
            }
        }));
    }

    public Collection<b> j() {
        return Collections.unmodifiableCollection(n(new a() { // from class: androidx.camera.core.impl.k2
            @Override // androidx.camera.core.impl.o2.a
            public final boolean a(o2.b bVar) {
                boolean b10;
                b10 = bVar.b();
                return b10;
            }
        }));
    }

    public boolean o(String str) {
        if (!this.f3011b.containsKey(str)) {
            return false;
        }
        return this.f3011b.get(str).b();
    }

    public void t(String str) {
        this.f3011b.remove(str);
    }

    public void u(String str, SessionConfig sessionConfig, p2<?> p2Var, f2 f2Var, List<UseCaseConfigFactory.CaptureType> list) {
        k(str, sessionConfig, p2Var, f2Var, list).g(true);
    }

    public void v(String str, SessionConfig sessionConfig, p2<?> p2Var, f2 f2Var, List<UseCaseConfigFactory.CaptureType> list) {
        k(str, sessionConfig, p2Var, f2Var, list).h(true);
        y(str, sessionConfig, p2Var, f2Var, list);
    }

    public void w(String str) {
        if (!this.f3011b.containsKey(str)) {
            return;
        }
        b bVar = this.f3011b.get(str);
        bVar.h(false);
        if (!bVar.a()) {
            this.f3011b.remove(str);
        }
    }

    public void x(String str) {
        if (!this.f3011b.containsKey(str)) {
            return;
        }
        b bVar = this.f3011b.get(str);
        bVar.g(false);
        if (!bVar.b()) {
            this.f3011b.remove(str);
        }
    }

    public void y(String str, SessionConfig sessionConfig, p2<?> p2Var, f2 f2Var, List<UseCaseConfigFactory.CaptureType> list) {
        if (!this.f3011b.containsKey(str)) {
            return;
        }
        b bVar = new b(sessionConfig, p2Var, f2Var, list);
        b bVar2 = this.f3011b.get(str);
        bVar.h(bVar2.b());
        bVar.g(bVar2.a());
        this.f3011b.put(str, bVar);
    }
}
