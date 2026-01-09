package com.inmobi.media;

import android.graphics.Rect;
import android.view.View;
/* renamed from: com.inmobi.media.x7  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1143x7 implements sd {

    /* renamed from: a  reason: collision with root package name */
    public final Rect f23108a = new Rect();

    @Override // com.inmobi.media.sd
    public final boolean a(View rootView, View adView, int i10) {
        kotlin.jvm.internal.r.g(rootView, "rootView");
        kotlin.jvm.internal.r.g(adView, "adView");
        return true;
    }

    @Override // com.inmobi.media.sd
    public final boolean a(View view, View view2, int i10, Object obj) {
        C0897g8 mediaPlayer;
        if ((obj instanceof C1087t7) && !((C1087t7) obj).f22960t) {
            if ((!(view2 instanceof L8) || (mediaPlayer = ((L8) view2).getMediaPlayer()) == null || 3 == mediaPlayer.f22494a) && view2 != null && view2.isShown()) {
                if ((view != null ? view.getParent() : null) != null && view2.getGlobalVisibleRect(this.f23108a)) {
                    long height = this.f23108a.height() * this.f23108a.width();
                    long width = view.getWidth() * view.getHeight();
                    return width > 0 && ((long) 100) * height >= ((long) i10) * width;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
