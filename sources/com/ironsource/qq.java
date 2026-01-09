package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
/* loaded from: classes4.dex */
public final class qq implements pv {

    /* renamed from: a  reason: collision with root package name */
    private final dm f26884a;

    /* loaded from: classes4.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.a<IronSourceError> {

        /* renamed from: a  reason: collision with root package name */
        public static final a f26885a = new a();

        a() {
            super(0);
        }

        @Override // jk.a
        /* renamed from: a */
        public final IronSourceError invoke() {
            return wb.f28234a.d("Load task config is null");
        }
    }

    public qq(dm dmVar) {
        this.f26884a = dmVar;
    }

    @Override // com.ironsource.pv
    public void a() {
        boolean z10;
        if (this.f26884a != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a(z10, a.f26885a);
    }
}
