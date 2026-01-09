package com.inmobi.media;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView;
/* loaded from: classes4.dex */
public final class K8 implements TextureView.SurfaceTextureListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ L8 f21618a;

    public K8(L8 l82) {
        this.f21618a = l82;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture texture, int i10, int i11) {
        kotlin.jvm.internal.r.g(texture, "texture");
        this.f21618a.f21662b = new Surface(texture);
        this.f21618a.e();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture texture) {
        kotlin.jvm.internal.r.g(texture, "texture");
        Surface surface = this.f21618a.f21662b;
        if (surface != null) {
            surface.release();
        }
        L8 l82 = this.f21618a;
        l82.f21662b = null;
        E8 e82 = l82.f21674n;
        if (e82 != null) {
            e82.c();
        }
        this.f21618a.g();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i10, int i11) {
        boolean z10;
        C0897g8 c0897g8;
        kotlin.jvm.internal.r.g(surface, "surface");
        C0897g8 mediaPlayer = this.f21618a.getMediaPlayer();
        boolean z11 = true;
        if (mediaPlayer != null && mediaPlayer.f22495b == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i10 <= 0 || i11 <= 0) {
            z11 = false;
        }
        if (z10 && z11) {
            Object tag = this.f21618a.getTag();
            if (tag instanceof C8) {
                Object obj = ((C8) tag).f21404t.get("seekPosition");
                kotlin.jvm.internal.r.e(obj, "null cannot be cast to non-null type kotlin.Int");
                int intValue = ((Integer) obj).intValue();
                if (intValue != 0) {
                    L8 l82 = this.f21618a;
                    if (l82.a() && (c0897g8 = l82.f21663c) != null) {
                        c0897g8.seekTo(intValue);
                    }
                }
            }
            this.f21618a.start();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture texture) {
        kotlin.jvm.internal.r.g(texture, "texture");
    }
}
