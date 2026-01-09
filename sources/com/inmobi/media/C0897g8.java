package com.inmobi.media;

import android.media.MediaPlayer;
/* renamed from: com.inmobi.media.g8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0897g8 extends MediaPlayer {

    /* renamed from: d  reason: collision with root package name */
    public static final Object f22491d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public static C0897g8 f22492e;

    /* renamed from: f  reason: collision with root package name */
    public static int f22493f;

    /* renamed from: a  reason: collision with root package name */
    public int f22494a;

    /* renamed from: b  reason: collision with root package name */
    public int f22495b;

    /* renamed from: c  reason: collision with root package name */
    public C0897g8 f22496c;

    public final void a() {
        if (3 == this.f22494a) {
            return;
        }
        synchronized (f22491d) {
            int i10 = f22493f;
            if (i10 < 5) {
                this.f22496c = f22492e;
                f22492e = this;
                f22493f = i10 + 1;
            }
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }
}
