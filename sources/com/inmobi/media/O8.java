package com.inmobi.media;

import android.content.Context;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class O8 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f21790a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f21791b;

    public O8(Context context, ImageView imageView) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(imageView, "imageView");
        this.f21790a = new WeakReference(context);
        this.f21791b = new WeakReference(imageView);
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context = (Context) this.f21790a.get();
        ImageView imageView = (ImageView) this.f21791b.get();
        if (context != null && imageView != null) {
            HashMap hashMap = C0853d9.f22403c;
            N8.a(context, imageView);
        }
    }
}
