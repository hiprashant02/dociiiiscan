package com.inmobi.media;

import android.graphics.Canvas;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import java.io.File;
/* loaded from: classes4.dex */
public final class V0 implements InterfaceC1112v4 {

    /* renamed from: a  reason: collision with root package name */
    public final AnimatedImageDrawable f22004a;

    public V0(String filePath) {
        ImageDecoder.Source createSource;
        Drawable decodeDrawable;
        kotlin.jvm.internal.r.g(filePath, "filePath");
        createSource = ImageDecoder.createSource(new File(filePath));
        decodeDrawable = ImageDecoder.decodeDrawable(createSource);
        kotlin.jvm.internal.r.e(decodeDrawable, "null cannot be cast to non-null type android.graphics.drawable.AnimatedImageDrawable");
        this.f22004a = k3.c.a(decodeDrawable);
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final void a(C1140x4 c1140x4) {
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final boolean c() {
        boolean isRunning;
        isRunning = this.f22004a.isRunning();
        return isRunning;
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final int d() {
        int intrinsicWidth;
        intrinsicWidth = this.f22004a.getIntrinsicWidth();
        return intrinsicWidth;
    }

    public final void e() {
        this.f22004a.start();
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final void start() {
        this.f22004a.registerAnimationCallback(new U0(this));
        this.f22004a.start();
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final void a(boolean z10) {
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final int a() {
        int intrinsicHeight;
        intrinsicHeight = this.f22004a.getIntrinsicHeight();
        return intrinsicHeight;
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final void a(Canvas canvas, float f10, float f11) {
        kotlin.jvm.internal.r.d(canvas);
        canvas.translate(f10, f11);
        this.f22004a.draw(canvas);
    }

    @Override // com.inmobi.media.InterfaceC1112v4
    public final void b() {
    }
}
