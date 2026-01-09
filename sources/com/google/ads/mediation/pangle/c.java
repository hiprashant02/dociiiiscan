package com.google.ads.mediation.pangle;
/* compiled from: PanglePrivacyConfig.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: b  reason: collision with root package name */
    private static int f16444b = -1;

    /* renamed from: a  reason: collision with root package name */
    private final d f16445a;

    public c(d dVar) {
        this.f16445a = dVar;
    }

    public static int a() {
        return f16444b;
    }

    public void b(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (this.f16445a.d()) {
                    this.f16445a.j(-1);
                }
                f16444b = -1;
                return;
            }
            if (this.f16445a.d()) {
                this.f16445a.j(1);
            }
            f16444b = 1;
            return;
        }
        if (this.f16445a.d()) {
            this.f16445a.j(0);
        }
        f16444b = 0;
    }
}
