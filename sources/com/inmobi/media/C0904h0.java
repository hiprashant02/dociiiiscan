package com.inmobi.media;
/* renamed from: com.inmobi.media.h0  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0904h0 implements X9 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0994n0 f22505a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f22506b;

    public C0904h0(C0994n0 c0994n0, boolean z10) {
        this.f22505a = c0994n0;
        this.f22506b = z10;
    }

    @Override // com.inmobi.media.X9
    public final void a(Object obj) {
        ((Boolean) obj).getClass();
        this.f22505a.a("result pushed to queue");
        if (this.f22506b) {
            C0994n0 c0994n0 = this.f22505a;
            c0994n0.a("session end - cleanup");
            c0994n0.f22749g = null;
            c0994n0.f22748f.clear();
            c0994n0.f22745c.set(false);
            c0994n0.f22746d.set(false);
        }
    }

    @Override // com.inmobi.media.X9
    public final void onError(Exception exc) {
        this.f22505a.a(exc, "error in pushing to queue");
    }
}
