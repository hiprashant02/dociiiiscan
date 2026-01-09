package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes4.dex */
public final class zr implements fo {

    /* renamed from: a */
    public static final zr f28689a = new zr();

    /* renamed from: b */
    private static final cs f28690b = new cs();

    /* loaded from: classes4.dex */
    public static final class a implements rr {

        /* renamed from: a */
        final /* synthetic */ rr f28691a;

        a(rr rrVar) {
            this.f28691a = rrVar;
        }

        @Override // com.ironsource.rr
        public void a(lr sdkConfig) {
            kotlin.jvm.internal.r.g(sdkConfig, "sdkConfig");
            zr.f28690b.a(new h30(sdkConfig, this.f28691a));
        }

        public static final void a(lr sdkConfig, rr listener) {
            kotlin.jvm.internal.r.g(sdkConfig, "$sdkConfig");
            kotlin.jvm.internal.r.g(listener, "$listener");
            zr.f28689a.a(sdkConfig, listener);
        }

        @Override // com.ironsource.rr
        public void a(nr error) {
            kotlin.jvm.internal.r.g(error, "error");
            zr.f28690b.d(new g30(this.f28691a, error));
        }

        public static final void a(rr listener, nr error) {
            kotlin.jvm.internal.r.g(listener, "$listener");
            kotlin.jvm.internal.r.g(error, "$error");
            listener.a(error);
        }
    }

    private zr() {
    }

    @Override // com.ironsource.fo
    public void onInitFailed(IronSourceError error) {
        kotlin.jvm.internal.r.g(error, "error");
        f28690b.a(new a30(error));
    }

    public static final void b(Context context, sr initRequest, rr listener) {
        kotlin.jvm.internal.r.g(context, "$context");
        kotlin.jvm.internal.r.g(initRequest, "$initRequest");
        kotlin.jvm.internal.r.g(listener, "$listener");
        f28689a.a(context, initRequest, listener, false);
    }

    public static final void d(Context context, sr initRequest, rr listener) {
        kotlin.jvm.internal.r.g(context, "$context");
        kotlin.jvm.internal.r.g(initRequest, "$initRequest");
        kotlin.jvm.internal.r.g(listener, "$listener");
        com.ironsource.mediationsdk.p m10 = com.ironsource.mediationsdk.p.m();
        String d10 = initRequest.d();
        IronSource.AD_UNIT[] ad_unitArr = (IronSource.AD_UNIT[]) initRequest.e().toArray(new IronSource.AD_UNIT[0]);
        List<IronSource.AD_UNIT> validAdUnitsList = m10.a(context, d10, false, (IronSource.AD_UNIT[]) Arrays.copyOf(ad_unitArr, ad_unitArr.length));
        kotlin.jvm.internal.r.f(validAdUnitsList, "validAdUnitsList");
        initRequest.a(validAdUnitsList);
        f28689a.a(context, initRequest, listener, true);
    }

    public final void a(Context context, sr initRequest, rr listener) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(initRequest, "initRequest");
        kotlin.jvm.internal.r.g(listener, "listener");
        f28690b.c(new b30(context, initRequest, listener));
    }

    public final void c(Context context, sr initRequest, rr listener) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(initRequest, "initRequest");
        kotlin.jvm.internal.r.g(listener, "listener");
        f28690b.c(new z20(context, initRequest, listener));
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0011, code lost:
        if ((r0.length() > 0) == true) goto L7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(android.content.Context r10, com.ironsource.sr r11, com.ironsource.rr r12, boolean r13) {
        /*
            r9 = this;
            java.lang.String r0 = r11.f()
            r1 = 0
            if (r0 == 0) goto L14
            int r0 = r0.length()
            r2 = 1
            if (r0 <= 0) goto L10
            r0 = r2
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 != r2) goto L14
            goto L15
        L14:
            r2 = r1
        L15:
            if (r2 == 0) goto L23
            com.ironsource.mediationsdk.p r0 = com.ironsource.mediationsdk.p.m()
            java.lang.String r2 = r11.f()
            r0.t(r2)
            goto L3d
        L23:
            com.ironsource.sr r0 = new com.ironsource.sr
            java.lang.String r2 = r11.d()
            com.ironsource.mediationsdk.p r3 = com.ironsource.mediationsdk.p.m()
            java.lang.String r3 = r3.o()
            java.util.List r11 = r11.e()
            java.util.List r11 = yj.p.k0(r11)
            r0.<init>(r2, r3, r11)
            r11 = r0
        L3d:
            com.ironsource.mediationsdk.p r2 = com.ironsource.mediationsdk.p.m()
            java.lang.String r4 = r11.d()
            java.util.List r0 = r11.e()
            com.ironsource.mediationsdk.IronSource$AD_UNIT[] r1 = new com.ironsource.mediationsdk.IronSource.AD_UNIT[r1]
            java.lang.Object[] r0 = r0.toArray(r1)
            com.ironsource.mediationsdk.IronSource$AD_UNIT[] r0 = (com.ironsource.mediationsdk.IronSource.AD_UNIT[]) r0
            int r1 = r0.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r1)
            r8 = r0
            com.ironsource.mediationsdk.IronSource$AD_UNIT[] r8 = (com.ironsource.mediationsdk.IronSource.AD_UNIT[]) r8
            r6 = 0
            r3 = r10
            r5 = r13
            r7 = r9
            com.ironsource.mediationsdk.logger.IronSourceError r13 = r2.a(r3, r4, r5, r6, r7, r8)
            if (r13 == 0) goto La5
            int r0 = r13.getErrorCode()
            r1 = 2020(0x7e4, float:2.83E-42)
            if (r0 != r1) goto L6c
            goto La5
        L6c:
            int r10 = r13.getErrorCode()
            r11 = 2040(0x7f8, float:2.859E-42)
            if (r10 != r11) goto L8c
            com.ironsource.mediationsdk.p r10 = com.ironsource.mediationsdk.p.m()
            com.ironsource.ms r10 = r10.h()
            if (r10 == 0) goto L9a
            com.ironsource.lr r11 = new com.ironsource.lr
            com.ironsource.tr r13 = new com.ironsource.tr
            r13.<init>(r10)
            r11.<init>(r13)
            r9.a(r11, r12)
            return
        L8c:
            int r10 = r13.getErrorCode()
            r11 = 2030(0x7ee, float:2.845E-42)
            if (r10 != r11) goto L9a
            com.ironsource.yr r10 = com.ironsource.yr.f28554a
            r10.e()
            return
        L9a:
            com.ironsource.cs r10 = com.ironsource.zr.f28690b
            com.ironsource.f30 r11 = new com.ironsource.f30
            r11.<init>(r12, r13)
            r10.d(r11)
            return
        La5:
            com.ironsource.yr r13 = com.ironsource.yr.f28554a
            com.ironsource.zr$a r0 = new com.ironsource.zr$a
            r0.<init>(r12)
            r13.a(r10, r11, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.zr.a(android.content.Context, com.ironsource.sr, com.ironsource.rr, boolean):void");
    }

    public static final void b(ms serverResponse) {
        kotlin.jvm.internal.r.g(serverResponse, "$serverResponse");
        yr.f28554a.a(new tr(serverResponse));
    }

    public final void a(lr lrVar, rr rrVar) {
        if (com.ironsource.mediationsdk.p.m().a(false, lrVar.d())) {
            f28690b.d(new e30(rrVar, lrVar));
        } else {
            f28690b.d(new d30(rrVar));
        }
    }

    public static final void a(IronSourceError error) {
        kotlin.jvm.internal.r.g(error, "$error");
        yr.f28554a.b(new nr(error));
    }

    @Override // com.ironsource.fo
    public void a(ms serverResponse) {
        kotlin.jvm.internal.r.g(serverResponse, "serverResponse");
        f28690b.a(new c30(serverResponse));
    }

    public static final void a(rr listener) {
        kotlin.jvm.internal.r.g(listener, "$listener");
        listener.a(new nr(IronSourceError.ERROR_LEGACY_INIT_POST_FAILED, "An unknown error has occurred"));
    }

    public static final void a(rr listener, lr sdkInitResponse) {
        kotlin.jvm.internal.r.g(listener, "$listener");
        kotlin.jvm.internal.r.g(sdkInitResponse, "$sdkInitResponse");
        listener.a(sdkInitResponse);
    }

    public static final void a(rr listener, IronSourceError error) {
        kotlin.jvm.internal.r.g(listener, "$listener");
        kotlin.jvm.internal.r.f(error, "error");
        listener.a(new nr(error));
    }
}
