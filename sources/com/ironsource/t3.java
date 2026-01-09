package com.ironsource;

import android.os.OutcomeReceiver;
import xj.p;
/* loaded from: classes4.dex */
public final class t3 {

    /* loaded from: classes4.dex */
    public static final class a implements OutcomeReceiver<Object, Exception> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ bk.e<xj.e0> f27703a;

        /* JADX WARN: Multi-variable type inference failed */
        a(bk.e<? super xj.e0> eVar) {
            this.f27703a = eVar;
        }

        @Override // android.os.OutcomeReceiver
        /* renamed from: a */
        public void onError(Exception error) {
            kotlin.jvm.internal.r.g(error, "error");
            bk.e<xj.e0> eVar = this.f27703a;
            p.a aVar = xj.p.f54856b;
            eVar.resumeWith(xj.p.b(xj.q.a(error)));
        }

        @Override // android.os.OutcomeReceiver
        public void onResult(Object obj) {
            bk.e<xj.e0> eVar = this.f27703a;
            p.a aVar = xj.p.f54856b;
            eVar.resumeWith(xj.p.b(xj.e0.f54843a));
        }
    }

    public static final OutcomeReceiver<Object, Exception> a(bk.e<? super xj.e0> eVar) {
        kotlin.jvm.internal.r.g(eVar, "<this>");
        return new a(eVar);
    }
}
