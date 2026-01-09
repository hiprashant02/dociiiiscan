package com.bumptech.glide.manager;

import android.content.Context;
import com.bumptech.glide.manager.b;
/* compiled from: DefaultConnectivityMonitor.java */
/* loaded from: classes.dex */
final class d implements b {

    /* renamed from: a  reason: collision with root package name */
    private final Context f9900a;

    /* renamed from: b  reason: collision with root package name */
    final b.a f9901b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(Context context, b.a aVar) {
        this.f9900a = context.getApplicationContext();
        this.f9901b = aVar;
    }

    private void b() {
        q.a(this.f9900a).d(this.f9901b);
    }

    private void c() {
        q.a(this.f9900a).e(this.f9901b);
    }

    @Override // com.bumptech.glide.manager.k
    public void onStart() {
        b();
    }

    @Override // com.bumptech.glide.manager.k
    public void onStop() {
        c();
    }

    @Override // com.bumptech.glide.manager.k
    public void onDestroy() {
    }
}
