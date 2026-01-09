package com.vungle.ads;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public final class APIFailedStatusCodeError extends VungleError {
    public APIFailedStatusCodeError() {
        this(null, 1, null);
    }

    public /* synthetic */ APIFailedStatusCodeError(String str, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? null : str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public APIFailedStatusCodeError(java.lang.String r4) {
        /*
            r3 = this;
            com.vungle.ads.internal.protos.Sdk$SDKError$Reason r0 = com.vungle.ads.internal.protos.Sdk$SDKError.Reason.API_FAILED_STATUS_CODE
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Failed to get a successful response: "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r1 = 0
            r3.<init>(r0, r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.APIFailedStatusCodeError.<init>(java.lang.String):void");
    }
}
