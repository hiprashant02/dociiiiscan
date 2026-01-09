package com.inmobi.media;

import java.util.Map;
/* renamed from: com.inmobi.media.r9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1061r9 {

    /* renamed from: a  reason: collision with root package name */
    public final Map f22894a;

    public C1061r9(Map requestParams) {
        kotlin.jvm.internal.r.g(requestParams, "requestParams");
        this.f22894a = requestParams;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C1061r9) && kotlin.jvm.internal.r.b(this.f22894a, ((C1061r9) obj).f22894a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f22894a.hashCode();
    }

    public final String toString() {
        return "NovatiqAdData(requestParams=" + this.f22894a + ')';
    }
}
