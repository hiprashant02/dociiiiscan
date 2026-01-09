package com.google.mlkit.common.sdkinternal;

import java.lang.ref.ReferenceQueue;
import java.util.Set;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ReferenceQueue f20219a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Set f20220b;

    public /* synthetic */ o(ReferenceQueue referenceQueue, Set set) {
        this.f20219a = referenceQueue;
        this.f20220b = set;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ReferenceQueue referenceQueue = this.f20219a;
        Set set = this.f20220b;
        while (!set.isEmpty()) {
            try {
                ((r) referenceQueue.remove()).a();
            } catch (InterruptedException unused) {
            }
        }
    }
}
