package com.vungle.ads;

import com.vungle.ads.internal.protos.Sdk$SDKError;
/* compiled from: VungleError.kt */
/* loaded from: classes2.dex */
public abstract class VungleError extends Exception {
    private final int code;
    private final String errorMessage;
    private com.vungle.ads.internal.util.n logEntry;
    private final Sdk$SDKError.Reason loggableReason;

    public /* synthetic */ VungleError(Sdk$SDKError.Reason reason, String str, kotlin.jvm.internal.j jVar) {
        this(reason, str);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!kotlin.jvm.internal.r.b(cls2, cls)) {
            return false;
        }
        kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type com.vungle.ads.VungleError");
        VungleError vungleError = (VungleError) obj;
        if (this.loggableReason == vungleError.loggableReason && kotlin.jvm.internal.r.b(this.errorMessage, vungleError.errorMessage) && kotlin.jvm.internal.r.b(this.logEntry, vungleError.logEntry)) {
            return true;
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Override // java.lang.Throwable
    public String getLocalizedMessage() {
        return this.errorMessage;
    }

    public int hashCode() {
        int i10;
        int hashCode = ((this.loggableReason.hashCode() * 31) + this.errorMessage.hashCode()) * 31;
        com.vungle.ads.internal.util.n nVar = this.logEntry;
        if (nVar != null) {
            i10 = nVar.hashCode();
        } else {
            i10 = 0;
        }
        return hashCode + i10;
    }

    public final VungleError logError$vungle_ads_release() {
        logErrorNoReturnValue$vungle_ads_release();
        return this;
    }

    public final void logErrorNoReturnValue$vungle_ads_release() {
        AnalyticsClient.INSTANCE.logError$vungle_ads_release(this.loggableReason, this.errorMessage, this.logEntry);
    }

    public final VungleError setLogEntry$vungle_ads_release(com.vungle.ads.internal.util.n nVar) {
        this.logEntry = nVar;
        return this;
    }

    private VungleError(Sdk$SDKError.Reason reason, String str) {
        super(str);
        this.loggableReason = reason;
        this.errorMessage = str;
        this.code = reason.getNumber();
    }
}
