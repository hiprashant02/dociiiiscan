package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
/* loaded from: classes4.dex */
public final class D3 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public static final D3 f21376a = new D3();

    public D3() {
        super(0);
    }

    @Override // jk.a
    public final Object invoke() {
        Object obj;
        int i10;
        Context d10 = Kb.d();
        AudioManager audioManager = null;
        if (d10 != null) {
            obj = d10.getSystemService("audio");
        } else {
            obj = null;
        }
        if (obj instanceof AudioManager) {
            audioManager = (AudioManager) obj;
        }
        if (audioManager != null) {
            i10 = audioManager.getStreamMaxVolume(3);
        } else {
            i10 = 15;
        }
        return Integer.valueOf(i10);
    }
}
