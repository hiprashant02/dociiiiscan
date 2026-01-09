package com.google.firebase.remoteconfig.internal;

import com.google.android.gms.common.util.BiConsumer;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BiConsumer f19776a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f19777b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ g f19778c;

    public /* synthetic */ m(BiConsumer biConsumer, String str, g gVar) {
        this.f19776a = biConsumer;
        this.f19777b = str;
        this.f19778c = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        n.a(this.f19776a, this.f19777b, this.f19778c);
    }
}
