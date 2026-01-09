package com.vungle.ads.internal.load;

import com.vungle.ads.c0;
import java.io.Serializable;
import kotlin.jvm.internal.r;
/* compiled from: AdRequest.kt */
/* loaded from: classes5.dex */
public final class b implements Serializable {
    private final com.vungle.ads.internal.model.d adMarkup;
    private final com.vungle.ads.internal.model.i placement;
    private final c0 requestAdSize;

    public b(com.vungle.ads.internal.model.i placement, com.vungle.ads.internal.model.d dVar, c0 c0Var) {
        r.g(placement, "placement");
        this.placement = placement;
        this.adMarkup = dVar;
        this.requestAdSize = c0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !r.b(b.class, obj.getClass())) {
            return false;
        }
        b bVar = (b) obj;
        if (!r.b(this.placement.getReferenceId(), bVar.placement.getReferenceId()) || !r.b(this.requestAdSize, bVar.requestAdSize)) {
            return false;
        }
        com.vungle.ads.internal.model.d dVar = this.adMarkup;
        com.vungle.ads.internal.model.d dVar2 = bVar.adMarkup;
        if (dVar != null) {
            return r.b(dVar, dVar2);
        }
        if (dVar2 == null) {
            return true;
        }
        return false;
    }

    public final com.vungle.ads.internal.model.d getAdMarkup() {
        return this.adMarkup;
    }

    public final com.vungle.ads.internal.model.i getPlacement() {
        return this.placement;
    }

    public final c0 getRequestAdSize() {
        return this.requestAdSize;
    }

    public int hashCode() {
        int i10;
        int hashCode = this.placement.getReferenceId().hashCode() * 31;
        c0 c0Var = this.requestAdSize;
        int i11 = 0;
        if (c0Var != null) {
            i10 = c0Var.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = (hashCode + i10) * 31;
        com.vungle.ads.internal.model.d dVar = this.adMarkup;
        if (dVar != null) {
            i11 = dVar.hashCode();
        }
        return i12 + i11;
    }

    public String toString() {
        return "AdRequest{placementId='" + this.placement.getReferenceId() + "', adMarkup=" + this.adMarkup + ", requestAdSize=" + this.requestAdSize + '}';
    }
}
