package com.inmobi.media;

import android.content.Context;
import java.lang.ref.WeakReference;
/* renamed from: com.inmobi.media.j8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0942j8 extends J7 {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference f22613a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0942j8(Context context) {
        super(context);
        kotlin.jvm.internal.r.g(context, "context");
    }

    public final C1087t7 getNativeStrandAd() {
        WeakReference weakReference = this.f22613a;
        if (weakReference != null) {
            return (C1087t7) weakReference.get();
        }
        return null;
    }

    public final void setNativeStrandAd(C1087t7 c1087t7) {
        this.f22613a = new WeakReference(c1087t7);
    }
}
