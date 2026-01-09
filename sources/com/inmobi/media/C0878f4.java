package com.inmobi.media;

import java.util.ArrayList;
/* renamed from: com.inmobi.media.f4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0878f4 {

    /* renamed from: a  reason: collision with root package name */
    public final ArrayList f22446a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22447b;

    public C0878f4(ArrayList eventIDs, String payload) {
        kotlin.jvm.internal.r.g(eventIDs, "eventIDs");
        kotlin.jvm.internal.r.g(payload, "payload");
        this.f22446a = eventIDs;
        this.f22447b = payload;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0878f4)) {
            return false;
        }
        C0878f4 c0878f4 = (C0878f4) obj;
        if (kotlin.jvm.internal.r.b(this.f22446a, c0878f4.f22446a) && kotlin.jvm.internal.r.b(this.f22447b, c0878f4.f22447b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f22447b.hashCode() + (this.f22446a.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "EventPayload(eventIDs=" + this.f22446a + ", payload=" + this.f22447b + ", shouldFlushOnFailure=false)";
    }
}
