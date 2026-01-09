package a0;

import androidx.camera.core.d1;
import androidx.camera.core.n1;
import kotlin.jvm.internal.r;
import xj.e0;
/* compiled from: ScreenFlashWrapper.kt */
/* loaded from: classes.dex */
public final class h implements d1.i {

    /* renamed from: e  reason: collision with root package name */
    public static final a f20e = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final d1.i f21a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f22b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f23c;

    /* renamed from: d  reason: collision with root package name */
    private d1.j f24d;

    /* compiled from: ScreenFlashWrapper.kt */
    /* loaded from: classes.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final h a(d1.i iVar) {
            return new h(iVar, null);
        }
    }

    public /* synthetic */ h(d1.i iVar, kotlin.jvm.internal.j jVar) {
        this(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(h this$0) {
        r.g(this$0, "this$0");
        synchronized (this$0.f22b) {
            if (this$0.f24d == null) {
                n1.l("ScreenFlashWrapper", "apply: pendingListener is null!");
            }
            this$0.e();
            e0 e0Var = e0.f54843a;
        }
    }

    private final void d() {
        e0 e0Var;
        synchronized (this.f22b) {
            if (this.f23c) {
                d1.i iVar = this.f21a;
                if (iVar != null) {
                    iVar.clear();
                    e0Var = e0.f54843a;
                } else {
                    e0Var = null;
                }
                if (e0Var == null) {
                    n1.c("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                }
            } else {
                n1.l("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
            }
            this.f23c = false;
            e0 e0Var2 = e0.f54843a;
        }
    }

    private final void e() {
        synchronized (this.f22b) {
            d1.j jVar = this.f24d;
            if (jVar != null) {
                jVar.a();
            }
            this.f24d = null;
            e0 e0Var = e0.f54843a;
        }
    }

    public static final h g(d1.i iVar) {
        return f20e.a(iVar);
    }

    @Override // androidx.camera.core.d1.i
    public void a(long j10, d1.j screenFlashListener) {
        e0 e0Var;
        r.g(screenFlashListener, "screenFlashListener");
        synchronized (this.f22b) {
            this.f23c = true;
            this.f24d = screenFlashListener;
            e0 e0Var2 = e0.f54843a;
        }
        d1.i iVar = this.f21a;
        if (iVar != null) {
            iVar.a(j10, new d1.j() { // from class: a0.g
                @Override // androidx.camera.core.d1.j
                public final void a() {
                    h.c(h.this);
                }
            });
            e0Var = e0.f54843a;
        } else {
            e0Var = null;
        }
        if (e0Var == null) {
            n1.c("ScreenFlashWrapper", "apply: screenFlash is null!");
            e();
        }
    }

    @Override // androidx.camera.core.d1.i
    public void clear() {
        d();
    }

    public final void f() {
        e();
        d();
    }

    public final d1.i h() {
        return this.f21a;
    }

    private h(d1.i iVar) {
        this.f21a = iVar;
        this.f22b = new Object();
    }
}
