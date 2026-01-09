package com.cv.docscanner.cameraX;

import android.content.Context;
import android.view.OrientationEventListener;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
/* compiled from: DisplayOrientationDetector.java */
/* loaded from: classes2.dex */
class z0 {

    /* renamed from: a  reason: collision with root package name */
    private OrientationEventListener f11786a;

    /* renamed from: b  reason: collision with root package name */
    private int f11787b = 0;

    /* compiled from: DisplayOrientationDetector.java */
    /* loaded from: classes2.dex */
    class a extends OrientationEventListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.c f11788a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.c cVar) {
            super(context);
            this.f11788a = cVar;
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i10) {
            if (i10 == -1) {
                return;
            }
            try {
                int i11 = (360 - i10) % 360;
                int i12 = 0;
                if ((i11 < 0 || i11 > 45) && i11 <= 315) {
                    if (i11 > 45 && i11 <= 135) {
                        i12 = 1;
                    } else if (i11 > 135 && i11 <= 225) {
                        i12 = 2;
                    } else if (i11 > 225 && i11 <= 315) {
                        i12 = 3;
                    }
                }
                if (z0.this.f11787b != i12) {
                    int i13 = z0.this.f11787b;
                    z0.this.f11787b = i12;
                    com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.c cVar = this.f11788a;
                    z0 z0Var = z0.this;
                    cVar.a(z0Var.f(z0Var.f11787b), z0.this.f(i13));
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public z0(Context context, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.c cVar) {
        try {
            this.f11786a = new a(context, cVar);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c() {
        try {
            this.f11786a.disable();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void d() {
        try {
            this.f11786a.enable();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f11787b;
    }

    public int f(int i10) {
        if (i10 == 1) {
            return 90;
        }
        if (i10 == 2) {
            return SubsamplingScaleImageView.ORIENTATION_180;
        }
        if (i10 == 3) {
            return -90;
        }
        return 0;
    }
}
