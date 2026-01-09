package com.ironsource;
/* loaded from: classes4.dex */
public final class lm extends hp {

    /* renamed from: d  reason: collision with root package name */
    public static final a f25200d = new a(null);

    /* renamed from: e  reason: collision with root package name */
    private static final String f25201e = "ManualTrigger";

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }
    }

    public lm() {
        this(false, 1, null);
    }

    @Override // com.ironsource.hp
    public String b() {
        return f25201e;
    }

    public final void e() {
        a(true);
    }

    public final void f() {
        a(false);
    }

    public lm(boolean z10) {
        super(z10);
    }

    public /* synthetic */ lm(boolean z10, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? false : z10);
    }
}
