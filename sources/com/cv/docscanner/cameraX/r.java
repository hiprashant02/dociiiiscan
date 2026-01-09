package com.cv.docscanner.cameraX;

import android.app.Dialog;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.Toast;
import com.bumptech.glide.load.DecodeFormat;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.ironsource.mediationsdk.demandOnly.e;
import com.mikepenz.iconics.view.IconicsImageView;
import com.ortiz.touchview.TouchImageView;
import g5.f8;
import g5.g3;
import g5.o5;
import g5.p7;
import g5.q7;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: CameraXFilterFragment.java */
/* loaded from: classes2.dex */
public class r extends androidx.fragment.app.e implements o5 {

    /* renamed from: o  reason: collision with root package name */
    public static final Object f11710o = new Object();

    /* renamed from: a  reason: collision with root package name */
    private Dialog f11711a;

    /* renamed from: b  reason: collision with root package name */
    private ProgressBar f11712b;

    /* renamed from: c  reason: collision with root package name */
    private File f11713c;

    /* renamed from: e  reason: collision with root package name */
    private String f11715e;

    /* renamed from: f  reason: collision with root package name */
    private com.cv.lufick.common.model.p f11716f;

    /* renamed from: g  reason: collision with root package name */
    NewCameraXActivity f11717g;

    /* renamed from: h  reason: collision with root package name */
    g3 f11718h;

    /* renamed from: i  reason: collision with root package name */
    TouchImageView f11719i;

    /* renamed from: j  reason: collision with root package name */
    a1 f11720j;

    /* renamed from: k  reason: collision with root package name */
    ColorOptionEnum f11721k;

    /* renamed from: l  reason: collision with root package name */
    IconicsImageView f11722l;

    /* renamed from: m  reason: collision with root package name */
    IconicsImageView f11723m;

    /* renamed from: d  reason: collision with root package name */
    private int f11714d = 0;

    /* renamed from: n  reason: collision with root package name */
    public boolean f11724n = false;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(View view) {
        try {
            if (this.f11720j != null) {
                to.c.d().m(new com.cv.lufick.common.misc.m0(this.f11720j.f11527a));
            }
            v();
            this.f11711a.dismiss();
        } catch (Exception e10) {
            Toast.makeText(this.f11717g, o6.a.h(e10), 1).show();
        }
    }

    private void C() {
        this.f11719i.setVisibility(0);
        int i02 = w4.i0(this.f11720j.f11528b, e.b.f25543p);
        com.bumptech.glide.b.v(this.f11717g).c().Q0(this.f11720j.f11528b).q(DecodeFormat.PREFER_ARGB_8888).c0(i02, i02).m0(w4.C0(this.f11720j.f11528b)).h().F0(new a());
    }

    private void D() {
        this.f11722l.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r.this.z(view);
            }
        });
        this.f11723m.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                r.this.B(view);
            }
        });
    }

    private NewCameraXActivity w() {
        try {
            return (NewCameraXActivity) getActivity();
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object x(ColorOptionEnum colorOptionEnum, float f10, float f11) {
        synchronized (f11710o) {
            Bitmap d10 = com.cv.lufick.common.helper.k.d(this.f11715e, com.cv.lufick.common.misc.i.b());
            Bitmap h10 = p7.h(d10, colorOptionEnum, f10, f11);
            File G = p7.G(h10, new File(x3.w(this.f11717g) + File.separator + System.currentTimeMillis() + ".jpg").getPath());
            this.f11720j.f11528b = G.getPath();
            this.f11720j.f11527a = colorOptionEnum;
            g3 g3Var = this.f11718h;
            q7 q7Var = g3Var.f43063p.get(g3Var.f43066s);
            q7Var.q(f10);
            q7Var.t(f11);
            q7Var.s(colorOptionEnum);
            com.cv.lufick.common.helper.e0.T(d10);
            com.cv.lufick.common.helper.e0.T(h10);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object y(f8 f8Var, m2.e eVar) {
        if (f8Var != null) {
            f8Var.a();
        }
        this.f11724n = false;
        if (!eVar.m()) {
            this.f11712b.setVisibility(8);
            C();
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(View view) {
        v();
        this.f11711a.dismiss();
    }

    @Override // g5.o5
    public boolean m(ColorOptionEnum colorOptionEnum, float f10, float f11, f8 f8Var) {
        a1 a1Var = this.f11720j;
        if (a1Var != null) {
            a1Var.f11527a = colorOptionEnum;
        }
        this.f11721k = colorOptionEnum;
        u(colorOptionEnum, f10, f11, f8Var);
        return true;
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.CropDialogTheme);
        w4.i1();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.cv.lufick.common.model.p pVar;
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View inflate = layoutInflater.inflate(R.layout.inflate_camerax_fragment_filter_viewpager, viewGroup, false);
        this.f11717g = w();
        g3 g3Var = new g3(inflate, this);
        this.f11718h = g3Var;
        g3Var.M();
        this.f11722l = (IconicsImageView) inflate.findViewById(R.id.back_img);
        this.f11723m = (IconicsImageView) inflate.findViewById(R.id.save_img);
        this.f11712b = (ProgressBar) inflate.findViewById(R.id.refresh_progress);
        this.f11719i = (TouchImageView) inflate.findViewById(R.id.touch_image_view);
        if (getArguments() != null) {
            this.f11715e = getArguments().getString(l0.f11658l);
            long j10 = getArguments().getLong(l0.f11663q);
            if (j10 != 0) {
                this.f11716f = CVDatabaseHandler.c2().O1(j10, false);
            }
        }
        if (this.f11717g != null && this.f11715e != null && (pVar = this.f11716f) != null) {
            if (TextUtils.isEmpty(pVar.p())) {
                this.f11721k = ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER;
            } else {
                try {
                    this.f11721k = ColorOptionEnum.valueOf(this.f11716f.p());
                } catch (Exception unused) {
                    this.f11721k = ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER;
                }
            }
            this.f11720j = new a1(this.f11721k, this.f11715e);
            D();
            ArrayList<q7> arrayList = new ArrayList<>();
            q7 q7Var = new q7(this.f11716f, false);
            q7Var.s(this.f11721k);
            arrayList.add(q7Var);
            this.f11718h.O(arrayList);
            this.f11718h.X(arrayList.get(this.f11714d).f43346e);
            this.f11718h.k(q7Var);
            ColorOptionEnum colorOptionEnum = this.f11721k;
            u(colorOptionEnum, colorOptionEnum.getDefaultIntensity(), this.f11721k.getDefaultIntensity2(), null);
            this.f11718h.J(q7Var);
            return inflate;
        }
        try {
            dismiss();
            Toast.makeText(inflate.getContext(), q3.e(R.string.unable_to_process_request), 0).show();
            Dialog dialog = this.f11711a;
            if (dialog != null) {
                dialog.dismiss();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        o6.a.h(new Exception("Found empty data " + this.f11715e + "| \n " + this.f11716f));
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        v();
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        this.f11711a = dialog;
        if (dialog == null) {
            return;
        }
        dialog.getWindow().setLayout(-1, -1);
        this.f11711a.getWindow().setWindowAnimations(R.style.dialog_fade_animation);
        w4.x1(this.f11711a.getWindow(), -16777216);
    }

    public void u(final ColorOptionEnum colorOptionEnum, final float f10, final float f11, final f8 f8Var) {
        this.f11712b.setVisibility(0);
        this.f11724n = true;
        m2.e.d(new Callable() { // from class: com.cv.docscanner.cameraX.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object x10;
                x10 = r.this.x(colorOptionEnum, f10, f11);
                return x10;
            }
        }).g(new m2.d() { // from class: com.cv.docscanner.cameraX.o
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object y10;
                y10 = r.this.y(f8Var, eVar);
                return y10;
            }
        }, m2.e.f48664k);
    }

    public void v() {
        try {
            File file = this.f11713c;
            if (file != null && file.exists() && com.cv.lufick.common.helper.x1.e(this.f11713c)) {
                this.f11713c.delete();
            }
        } catch (Exception e10) {
            w4.v(o6.a.h(e10));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CameraXFilterFragment.java */
    /* loaded from: classes2.dex */
    public class a extends q3.c<Bitmap> {
        a() {
        }

        @Override // q3.h
        /* renamed from: b */
        public void a(Bitmap bitmap, r3.f<? super Bitmap> fVar) {
            r.this.f11719i.setImageBitmap(bitmap);
        }

        @Override // q3.h
        public void f(Drawable drawable) {
        }
    }
}
