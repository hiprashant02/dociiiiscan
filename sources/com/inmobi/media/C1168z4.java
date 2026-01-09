package com.inmobi.media;

import android.graphics.Rect;
import android.view.View;
/* renamed from: com.inmobi.media.z4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1168z4 implements E4 {

    /* renamed from: a  reason: collision with root package name */
    public long f23154a;

    @Override // com.inmobi.media.sd
    public final boolean a(View view, View view2, int i10, Object obj) {
        if (view2 == null || view2.getVisibility() != 0) {
            return false;
        }
        if ((view != null ? view.getParent() : null) == null || !view2.isShown()) {
            return false;
        }
        Ya ya2 = view2 instanceof Ya ? (Ya) view2 : null;
        if (ya2 == null) {
            return false;
        }
        if (ya2.getPlacementType() == 1 || (ya2.getHeight() > 0 && ya2.getWidth() > 0)) {
            Rect rect = new Rect();
            if (ya2.getGlobalVisibleRect(rect)) {
                this.f23154a = rect.height() * rect.width();
                if (ya2.getPlacementType() == 1) {
                    ya2.setConfiguredArea(ya2.getHeight() * ya2.getWidth());
                }
                if (ya2.getArea() > 0) {
                    return ((long) 100) * this.f23154a >= ya2.getConfiguredArea() * ((long) i10);
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00e2, code lost:
        if (((android.graphics.drawable.ColorDrawable) r5).getColor() == 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e9, code lost:
        if (r9.getBackground() == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00eb, code lost:
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ed, code lost:
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0103, code lost:
        if (((android.graphics.drawable.ColorDrawable) r9).getColor() == 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x010a, code lost:
        if (r9.getForeground() == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x010c, code lost:
        r9 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x010e, code lost:
        r9 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0111, code lost:
        if (r9 != false) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0116, code lost:
        if (r5 != false) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011e A[SYNTHETIC] */
    @Override // com.inmobi.media.sd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(android.view.View r17, android.view.View r18, int r19) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C1168z4.a(android.view.View, android.view.View, int):boolean");
    }
}
