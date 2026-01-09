package com.microsoft.identity.common.java.cache;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SharedPreferencesAccountCredentialCacheWithMemoryCache f40154a;

    public /* synthetic */ a(SharedPreferencesAccountCredentialCacheWithMemoryCache sharedPreferencesAccountCredentialCacheWithMemoryCache) {
        this.f40154a = sharedPreferencesAccountCredentialCacheWithMemoryCache;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferencesAccountCredentialCacheWithMemoryCache.a(this.f40154a);
    }
}
