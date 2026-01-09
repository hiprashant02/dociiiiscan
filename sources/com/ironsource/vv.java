package com.ironsource;

import android.view.View;
/* loaded from: classes4.dex */
public final class vv extends hp {

    /* renamed from: f  reason: collision with root package name */
    public static final a f28164f = new a(null);

    /* renamed from: g  reason: collision with root package name */
    private static final String f28165g = "ViewVisibilityTrigger";

    /* renamed from: d  reason: collision with root package name */
    private final b f28166d;

    /* renamed from: e  reason: collision with root package name */
    private final xv f28167e;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements so {
        b() {
        }

        @Override // com.ironsource.so
        public void a(boolean z10) {
            vv.this.a(!z10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vv(View view) {
        super(false, 1, null);
        kotlin.jvm.internal.r.g(view, "view");
        b bVar = new b();
        this.f28166d = bVar;
        xv xvVar = new xv(bVar);
        this.f28167e = xvVar;
        xvVar.a(view);
        a(!xvVar.c());
    }

    @Override // com.ironsource.hp
    public String b() {
        return f28165g;
    }

    public final void e() {
        this.f28167e.b();
    }
}
