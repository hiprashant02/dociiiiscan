package com.vungle.ads;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class WebViewRenderProcessUnresponsive extends VungleError {
    public WebViewRenderProcessUnresponsive() {
        this(null, 1, null);
    }

    public /* synthetic */ WebViewRenderProcessUnresponsive(String str, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? null : str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public WebViewRenderProcessUnresponsive(java.lang.String r4) {
        /*
            r3 = this;
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r0 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.WEBVIEW_ERROR
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "WebRenderProcessUnresponsive: "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r1 = 0
            r3.<init>(r0, r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.WebViewRenderProcessUnresponsive.<init>(java.lang.String):void");
    }
}
