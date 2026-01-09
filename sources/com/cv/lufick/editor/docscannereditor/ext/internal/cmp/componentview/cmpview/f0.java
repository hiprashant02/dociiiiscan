package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.bumptech.glide.load.DecodeFormat;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.ImageMagnifier;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.l2;
import com.cv.lufick.editor.docscannereditor.view.PolygonView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import g5.h5;
import g5.q7;
import java.util.Map;
/* compiled from: MagnifierImageCropHelper.java */
/* loaded from: classes2.dex */
public class f0 {

    /* renamed from: a */
    private View f14288a;

    /* renamed from: b */
    private FrameLayout f14289b;

    /* renamed from: c */
    public ImageView f14290c;

    /* renamed from: d */
    public PolygonView f14291d;

    /* renamed from: e */
    private ImageMagnifier f14292e;

    /* renamed from: f */
    public String f14293f;

    /* renamed from: g */
    private Bitmap f14294g;

    /* renamed from: l */
    public float f14299l;

    /* renamed from: n */
    private boolean f14301n;

    /* renamed from: p */
    public l2 f14303p;

    /* renamed from: r */
    com.cv.lufick.common.model.p f14305r;

    /* renamed from: h */
    public int f14295h = 0;

    /* renamed from: i */
    public int f14296i = 0;

    /* renamed from: j */
    public Map<Integer, PointF> f14297j = null;

    /* renamed from: k */
    private boolean f14298k = false;

    /* renamed from: m */
    boolean f14300m = false;

    /* renamed from: o */
    public boolean f14302o = true;

    /* renamed from: q */
    public boolean f14304q = false;

    /* renamed from: s */
    public boolean f14306s = false;

    /* renamed from: t */
    private final Runnable f14307t = new a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MagnifierImageCropHelper.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {
        a() {
            f0.this = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!TextUtils.isEmpty(f0.this.f14293f)) {
                f0.this.I();
            }
        }
    }

    /* compiled from: MagnifierImageCropHelper.java */
    /* loaded from: classes2.dex */
    public class b extends q3.c<Bitmap> {
        b() {
            f0.this = r1;
        }

        @Override // q3.h
        /* renamed from: b */
        public void a(Bitmap bitmap, r3.f<? super Bitmap> fVar) {
            f0.this.R(false);
            f0.this.f14294g = bitmap;
            f0.this.f14290c.setImageBitmap(bitmap);
            f0.this.f14295h = bitmap.getWidth();
            f0.this.f14296i = bitmap.getHeight();
            f0 f0Var = f0.this;
            if (f0Var.f14302o) {
                f0Var.K(bitmap);
            }
            f0 f0Var2 = f0.this;
            l2 l2Var = f0Var2.f14303p;
            if (l2Var != null) {
                l2Var.a(f0Var2.f14294g);
            }
        }

        @Override // q3.h
        public void f(Drawable drawable) {
            f0.this.f14290c.setImageDrawable(drawable);
        }
    }

    public f0(boolean z10) {
        this.f14301n = z10;
    }

    public /* synthetic */ Object A(m2.e eVar) {
        this.f14304q = false;
        R(false);
        if (!eVar.m()) {
            P((Map) eVar.j());
            this.f14297j = (Map) eVar.j();
            return null;
        }
        o6.a.h(eVar.i());
        return null;
    }

    public /* synthetic */ Map B(q7 q7Var, boolean z10, Bitmap bitmap, boolean z11) {
        synchronized (this) {
            Map<Integer, PointF> map = q7Var.f43356o.map;
            if (map != null && map.size() == 4) {
                return map;
            }
            if (!z10) {
                return z7.a.e();
            } else if (bitmap.isRecycled()) {
                return z7.a.e();
            } else {
                Map<Integer, PointF> c10 = z7.a.c(bitmap);
                if (c10 != null) {
                    if (z11) {
                        q7Var.f43356o.setPreviewPoints(c10);
                        q7Var.f43356o.setPreviewRotation((int) this.f14299l);
                    }
                    return c10;
                }
                throw new Exception("Edge points found null,Using full corner points");
            }
        }
    }

    public /* synthetic */ Object C(m2.e eVar) {
        R(false);
        if (!eVar.m()) {
            P((Map) eVar.j());
            this.f14297j = (Map) eVar.j();
            return null;
        }
        o6.a.h(eVar.i());
        return null;
    }

    public void I() {
        try {
            if (this.f14289b.getWidth() > 0 && this.f14289b.getHeight() > 0) {
                R(true);
                com.bumptech.glide.b.u(com.cv.lufick.common.helper.c.d()).c().Q0(this.f14293f).m0(new s3.d(String.valueOf(System.currentTimeMillis()))).g(com.bumptech.glide.load.engine.i.f9681b).o0(true).q(DecodeFormat.PREFER_ARGB_8888).h().p().c0(this.f14289b.getWidth(), this.f14289b.getHeight()).F0(new b());
            }
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public void K(Bitmap bitmap) {
        R(true);
        this.f14304q = true;
        m2.e.d(new w(this, bitmap)).g(new x(this), m2.e.f48664k);
    }

    private void M() {
        int m10;
        try {
            if (this.f14301n && (m10 = (int) this.f14305r.m()) > 0) {
                float f10 = m10;
                if (f10 != this.f14299l) {
                    Q(f10, s());
                }
            }
        } catch (Exception e10) {
            Toast.makeText(com.cv.lufick.common.helper.c.d(), o6.a.h(e10), 0).show();
        }
    }

    private void P(Map<Integer, PointF> map) {
        O(map);
        M();
    }

    public void R(boolean z10) {
        View view = this.f14288a;
        if (view != null) {
            if (z10) {
                view.setVisibility(0);
            } else {
                view.setVisibility(8);
            }
        }
    }

    private int r(View view) {
        try {
            return ((FrameLayout.LayoutParams) view.getLayoutParams()).leftMargin;
        } catch (Exception unused) {
            return 0;
        }
    }

    public /* synthetic */ Object u(m2.e eVar) {
        R(false);
        if (!eVar.m()) {
            P((Map) eVar.j());
            this.f14297j = (Map) eVar.j();
            return null;
        }
        o6.a.h(eVar.i());
        return null;
    }

    public /* synthetic */ Map v(Bitmap bitmap, boolean z10, q7 q7Var) {
        Map<Integer, PointF> c10 = z7.a.c(bitmap);
        if (c10 != null) {
            if (z10) {
                q7Var.f43356o.setPreviewPoints(c10);
                q7Var.f43356o.setPreviewRotation((int) this.f14299l);
            }
            return c10;
        }
        return z7.a.e();
    }

    public /* synthetic */ Map w() {
        return z7.a.c(this.f14294g);
    }

    public /* synthetic */ Object x(m2.e eVar) {
        if (!eVar.m() && eVar.j() != null) {
            O((Map) eVar.j());
            this.f14297j = (Map) eVar.j();
            return null;
        }
        o6.a.h(eVar.i());
        return null;
    }

    public /* synthetic */ void y() {
        com.cv.lufick.common.helper.e0.T(this.f14294g);
    }

    public /* synthetic */ Map z(Bitmap bitmap) {
        Map<Integer, PointF> a10;
        if (!this.f14306s && (a10 = h5.a(this.f14305r.l())) != null && a10.size() == 4) {
            return a10;
        }
        if (!this.f14302o) {
            return z7.a.e();
        }
        Map<Integer, PointF> c10 = z7.a.c(bitmap);
        if (c10 != null) {
            return c10;
        }
        throw new Exception("Edge points found null,Using full corner points");
    }

    public void D(View view) {
        this.f14288a = view.findViewById(R.id.edge_loading_view);
        this.f14289b = (FrameLayout) view.findViewById(R.id.source_parent_frame);
        this.f14290c = (ImageView) view.findViewById(R.id.sourceImageView);
        this.f14291d = (PolygonView) view.findViewById(R.id.polygonView);
        ImageMagnifier imageMagnifier = (ImageMagnifier) view.findViewById(R.id.imageMagnifier);
        this.f14292e = imageMagnifier;
        ImageView imageView = this.f14290c;
        imageMagnifier.f13273o = imageView;
        PolygonView polygonView = this.f14291d;
        polygonView.f14899n = imageMagnifier;
        polygonView.f14906u = imageView;
    }

    public void E() {
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new y(this), 100L);
        } catch (Exception unused) {
        }
    }

    public void F() {
        Q(vf.c.a((int) (this.f14299l - 90.0f)), s());
    }

    public void G() {
        Q(vf.c.a((int) (this.f14299l + 90.0f)), s());
    }

    public void H(IconicsImageView iconicsImageView, TextView textView) {
        if (this.f14298k) {
            if (iconicsImageView != null) {
                iconicsImageView.setImageDrawable(k2.i(CommunityMaterial.Icon.cmd_crop_free).m(R.color.white).L(32));
            }
            if (textView != null) {
                textView.setText(R.string.crop_free);
            }
            O(this.f14297j);
        } else {
            if (iconicsImageView != null) {
                iconicsImageView.setImageDrawable(k2.i(CommunityMaterial.Icon.cmd_arrow_collapse_all).m(R.color.white).L(32));
            }
            if (textView != null) {
                textView.setText(R.string.crop);
            }
            O(z7.a.e());
        }
        this.f14298k = !this.f14298k;
    }

    public void J(int i10) {
        float a10 = vf.c.a(i10);
        if (a10 == this.f14299l) {
            return;
        }
        Q(a10, s());
    }

    public void L(String str, com.cv.lufick.common.model.p pVar) {
        this.f14293f = str;
        this.f14305r = pVar;
        this.f14289b.post(this.f14307t);
    }

    public m2.e<Object> N(q7 q7Var, boolean z10, boolean z11) {
        R(true);
        return m2.e.d(new d0(this, q7Var, z10, this.f14294g, z11)).g(new e0(this), m2.e.f48664k);
    }

    public void O(Map<Integer, PointF> map) {
        if (map != null) {
            this.f14291d.setPoints(map);
        } else {
            this.f14291d.setPoints(z7.a.e());
        }
        this.f14291d.setVisibility(0);
    }

    public void Q(float f10, float f11) {
        this.f14292e.f13278t = f10;
        float f12 = this.f14299l;
        if (f12 != 0.0f && f12 != 180.0f && f12 != 360.0f) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this.f14289b, "rotation", f12, f10);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(this.f14289b, "scaleX", f11, 1.0f);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(this.f14289b, "scaleY", f11, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(ofFloat).with(ofFloat2).with(ofFloat3);
            animatorSet.start();
        } else {
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(this.f14289b, "rotation", f12, f10);
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(this.f14289b, "scaleX", 1.0f, f11);
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(this.f14289b, "scaleY", 1.0f, f11);
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.play(ofFloat4).with(ofFloat5).with(ofFloat6);
            animatorSet2.start();
        }
        this.f14299l = f10;
    }

    public void o(q7 q7Var, boolean z10) {
        R(true);
        m2.e.d(new b0(this, this.f14294g, z10, q7Var)).g(new c0(this), m2.e.f48664k);
    }

    public void p() {
        if (!this.f14298k) {
            O(this.f14297j);
        } else {
            O(z7.a.e());
        }
    }

    public void q() {
        Map<Integer, PointF> map = this.f14297j;
        if (map != null && !z7.a.h(map)) {
            O(this.f14297j);
            return;
        }
        Bitmap bitmap = this.f14294g;
        if (bitmap != null && !bitmap.isRecycled()) {
            m2.e.d(new z(this)).g(new a0(this), m2.e.f48664k);
        } else {
            O(this.f14297j);
        }
    }

    public float s() {
        float measuredWidth = this.f14290c.getMeasuredWidth();
        float measuredHeight = this.f14290c.getMeasuredHeight();
        int r10 = r(this.f14290c) * 2;
        float measuredWidth2 = this.f14289b.getMeasuredWidth() - r10;
        float measuredHeight2 = this.f14289b.getMeasuredHeight() - r10;
        if (measuredWidth > measuredHeight) {
            float f10 = measuredHeight2 / measuredWidth;
            if (measuredHeight * f10 > measuredWidth2) {
                return measuredWidth2 / measuredHeight;
            }
            return f10;
        } else if (measuredHeight > measuredWidth) {
            float f11 = measuredWidth2 / measuredHeight;
            if (measuredWidth * f11 > measuredHeight2) {
                return measuredHeight2 / measuredWidth;
            }
            return f11;
        } else {
            return 1.0f;
        }
    }

    public i7.i t() {
        i7.i iVar = new i7.i();
        iVar.f44953a = this.f14290c.getWidth();
        iVar.f44954b = this.f14290c.getHeight();
        iVar.f44955c = this.f14299l;
        return iVar;
    }
}
