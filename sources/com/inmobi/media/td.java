package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public final class td implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f22988a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f22989b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f22990c;

    /* renamed from: d  reason: collision with root package name */
    public final WeakReference f22991d;

    public td(yd visibilityTracker, AtomicBoolean isPaused) {
        kotlin.jvm.internal.r.g(visibilityTracker, "visibilityTracker");
        kotlin.jvm.internal.r.g(isPaused, "isPaused");
        this.f22988a = isPaused;
        this.f22989b = new ArrayList();
        this.f22990c = new ArrayList();
        this.f22991d = new WeakReference(visibilityTracker);
    }

    @Override // java.lang.Runnable
    public final void run() {
        ud udVar;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        Bitmap bitmap;
        if (this.f22988a.get()) {
            return;
        }
        yd ydVar = (yd) this.f22991d.get();
        if (ydVar != null) {
            ydVar.f23150m = false;
            for (Map.Entry entry : ydVar.f23138a.entrySet()) {
                View view = (View) entry.getKey();
                vd vdVar = (vd) entry.getValue();
                int i18 = vdVar.f23058a;
                View view2 = vdVar.f23060c;
                Object obj = vdVar.f23061d;
                byte b10 = ydVar.f23141d;
                boolean z10 = true;
                if (b10 == 1) {
                    sd sdVar = ydVar.f23139b;
                    if (sdVar.a(view2, view, i18, obj) && sdVar.a(view, view, i18)) {
                        this.f22989b.add(view);
                    } else {
                        this.f22990c.add(view);
                    }
                } else if (b10 == 2) {
                    sd sdVar2 = ydVar.f23139b;
                    kotlin.jvm.internal.r.e(sdVar2, "null cannot be cast to non-null type com.inmobi.ads.viewability.inmobi.HtmlPollingVisibilityTracker.HtmlVisibilityChecker");
                    C1168z4 c1168z4 = (C1168z4) ((E4) sdVar2);
                    boolean a10 = c1168z4.a(view2, view, i18, obj);
                    boolean a11 = c1168z4.a(view, view, i18);
                    kotlin.jvm.internal.r.g(view, "view");
                    if (view instanceof Ya) {
                        Rect rect = new Rect();
                        if (view.getGlobalVisibleRect(rect)) {
                            Ya ya2 = (Ya) view;
                            int[] iArr = new int[2];
                            ya2.getLocationInWindow(iArr);
                            int[] viewableFrameArray = ya2.getViewableFrameArray();
                            int i19 = iArr[0];
                            if (viewableFrameArray != null) {
                                i10 = viewableFrameArray[0];
                            } else {
                                i10 = 0;
                            }
                            int i20 = i19 + i10;
                            int i21 = iArr[1];
                            if (viewableFrameArray != null) {
                                i11 = viewableFrameArray[1];
                            } else {
                                i11 = 0;
                            }
                            int i22 = i21 + i11;
                            if (viewableFrameArray != null) {
                                i12 = viewableFrameArray[2];
                            } else {
                                i12 = 0;
                            }
                            int i23 = i20 + i12;
                            if (viewableFrameArray != null) {
                                i13 = viewableFrameArray[3];
                            } else {
                                i13 = 0;
                            }
                            if (rect.intersect(new Rect(i20, i22, i23, i13 + i22))) {
                                Bitmap createBitmap = Bitmap.createBitmap(ya2.getWidth(), ya2.getHeight(), Bitmap.Config.ARGB_8888);
                                kotlin.jvm.internal.r.f(createBitmap, "createBitmap(...)");
                                Canvas canvas = new Canvas(createBitmap);
                                canvas.drawBitmap(createBitmap, 0.0f, 0.0f, new Paint());
                                ya2.draw(canvas);
                                Bitmap createScaledBitmap = Bitmap.createScaledBitmap(createBitmap, AbstractC1152y2.b(ya2.getWidth() / N3.b()), AbstractC1152y2.b(ya2.getHeight() / N3.b()), true);
                                kotlin.jvm.internal.r.f(createScaledBitmap, "createScaledBitmap(...)");
                                int[] viewableFrameArray2 = ya2.getViewableFrameArray();
                                int width = createScaledBitmap.getWidth();
                                if (viewableFrameArray2 != null) {
                                    i14 = viewableFrameArray2[0];
                                } else {
                                    i14 = 0;
                                }
                                int min = Math.min(width, i14);
                                int height = createScaledBitmap.getHeight();
                                if (viewableFrameArray2 != null) {
                                    i15 = viewableFrameArray2[1];
                                } else {
                                    i15 = 0;
                                }
                                int min2 = Math.min(height, i15);
                                if (viewableFrameArray2 != null) {
                                    i16 = viewableFrameArray2[2];
                                } else {
                                    i16 = 0;
                                }
                                int min3 = Math.min(i16, createScaledBitmap.getWidth() - min);
                                if (viewableFrameArray2 != null) {
                                    i17 = viewableFrameArray2[3];
                                } else {
                                    i17 = 0;
                                }
                                int min4 = Math.min(i17, createScaledBitmap.getHeight() - min2);
                                if (min3 > 0 && min4 > 0) {
                                    bitmap = Bitmap.createBitmap(createScaledBitmap, min, min2, min3, min4);
                                } else {
                                    bitmap = null;
                                }
                                if (bitmap != null) {
                                    int height2 = bitmap.getHeight() * bitmap.getWidth();
                                    int[] iArr2 = new int[height2];
                                    bitmap.getPixels(iArr2, 0, bitmap.getWidth(), 0, 0, bitmap.getWidth(), bitmap.getHeight());
                                    int i24 = 0;
                                    for (int i25 = 0; i25 < height2; i25++) {
                                        int i26 = iArr2[i25];
                                        if (i26 > -16777216 && i26 < 0 && (i24 = i24 + 1) >= ya2.getMinimumPixelsPainted()) {
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    z10 = false;
                    if (a10 && a11 && z10) {
                        this.f22989b.add(view);
                    } else {
                        this.f22990c.add(view);
                    }
                } else {
                    sd sdVar3 = ydVar.f23139b;
                    if (sdVar3.a(view2, view, i18, obj) && sdVar3.a(view, view, i18)) {
                        this.f22989b.add(view);
                    } else {
                        this.f22990c.add(view);
                    }
                }
            }
        }
        if (ydVar != null) {
            udVar = ydVar.f23147j;
        } else {
            udVar = null;
        }
        if (udVar != null) {
            udVar.a(this.f22989b, this.f22990c);
        }
        this.f22989b.clear();
        this.f22990c.clear();
        if (ydVar != null) {
            ydVar.d();
        }
    }
}
