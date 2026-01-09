package com.vungle.ads.internal.model;

import kotlin.jvm.internal.r;
/* compiled from: ErrorInfo.kt */
/* loaded from: classes5.dex */
public final class g {
    private final String description;
    private final boolean errorIsTerminal;
    private final boolean isRetryCode;

    public g(String description, boolean z10, boolean z11) {
        r.g(description, "description");
        this.description = description;
        this.errorIsTerminal = z10;
        this.isRetryCode = z11;
    }

    public static /* synthetic */ g copy$default(g gVar, String str, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = gVar.description;
        }
        if ((i10 & 2) != 0) {
            z10 = gVar.errorIsTerminal;
        }
        if ((i10 & 4) != 0) {
            z11 = gVar.isRetryCode;
        }
        return gVar.copy(str, z10, z11);
    }

    public final String component1() {
        return this.description;
    }

    public final boolean component2() {
        return this.errorIsTerminal;
    }

    public final boolean component3() {
        return this.isRetryCode;
    }

    public final g copy(String description, boolean z10, boolean z11) {
        r.g(description, "description");
        return new g(description, z10, z11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (r.b(this.description, gVar.description) && this.errorIsTerminal == gVar.errorIsTerminal && this.isRetryCode == gVar.isRetryCode) {
            return true;
        }
        return false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final boolean getErrorIsTerminal() {
        return this.errorIsTerminal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.description.hashCode() * 31;
        boolean z10 = this.errorIsTerminal;
        int i10 = 1;
        int i11 = z10;
        if (z10 != 0) {
            i11 = 1;
        }
        int i12 = (hashCode + i11) * 31;
        boolean z11 = this.isRetryCode;
        if (!z11) {
            i10 = z11 ? 1 : 0;
        }
        return i12 + i10;
    }

    public final boolean isRetryCode() {
        return this.isRetryCode;
    }

    public String toString() {
        return "ErrorInfo(description=" + this.description + ", errorIsTerminal=" + this.errorIsTerminal + ", isRetryCode=" + this.isRetryCode + ')';
    }

    public /* synthetic */ g(String str, boolean z10, boolean z11, int i10, kotlin.jvm.internal.j jVar) {
        this(str, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? false : z11);
    }
}
