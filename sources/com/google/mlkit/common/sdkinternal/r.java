package com.google.mlkit.common.sdkinternal;

import com.google.mlkit.common.sdkinternal.a;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
final class r extends PhantomReference implements a.InterfaceC0378a {

    /* renamed from: a  reason: collision with root package name */
    private final Set f20222a;

    /* renamed from: b  reason: collision with root package name */
    private final Runnable f20223b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ r(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, q qVar) {
        super(obj, referenceQueue);
        this.f20222a = set;
        this.f20223b = runnable;
    }

    @Override // com.google.mlkit.common.sdkinternal.a.InterfaceC0378a
    public final void a() {
        if (!this.f20222a.remove(this)) {
            return;
        }
        clear();
        this.f20223b.run();
    }
}
