package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.AdSize;
/* loaded from: classes4.dex */
public final class d7 implements pv {

    /* renamed from: a  reason: collision with root package name */
    private final dm f23934a;

    /* renamed from: b  reason: collision with root package name */
    private final AdSize f23935b;

    /* loaded from: classes4.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<IronSourceError> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f23936a = new a();

        a() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.f28234a.a("Load task config is null");
        }
    }

    /* loaded from: classes4.dex */
    static final class b extends kotlin.jvm.internal.s implements jk.a<IronSourceError> {

        /* renamed from: a  reason: collision with root package name */
        public static final b f23937a = new b();

        b() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.f28234a.l();
        }
    }

    public d7(dm dmVar, AdSize adSize) {
        this.f23934a = dmVar;
        this.f23935b = adSize;
    }

    @Override // com.ironsource.pv
    public void a() {
        boolean z10;
        boolean z11 = true;
        if (this.f23934a != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(z10, a.f23936a);
        if (this.f23935b == null) {
            z11 = false;
        }
        a(z11, b.f23937a);
    }
}
