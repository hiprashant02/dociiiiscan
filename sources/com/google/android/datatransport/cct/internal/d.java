package com.google.android.datatransport.cct.internal;

import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AutoValue_BatchedLogRequest.java */
/* loaded from: classes2.dex */
public final class d extends i {

    /* renamed from: a  reason: collision with root package name */
    private final List<k> f16540a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(List<k> list) {
        if (list != null) {
            this.f16540a = list;
            return;
        }
        throw new NullPointerException("Null logRequests");
    }

    @Override // com.google.android.datatransport.cct.internal.i
    public List<k> c() {
        return this.f16540a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return this.f16540a.equals(((i) obj).c());
        }
        return false;
    }

    public int hashCode() {
        return this.f16540a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "BatchedLogRequest{logRequests=" + this.f16540a + "}";
    }
}
