package kl;

import java.util.concurrent.ThreadFactory;
import okhttp3.internal.Util;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes5.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f47865a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f47866b;

    public /* synthetic */ a(String str, boolean z10) {
        this.f47865a = str;
        this.f47866b = z10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return Util.b(this.f47865a, this.f47866b, runnable);
    }
}
