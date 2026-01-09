package com.cv.docscanner.cameraX;

import android.app.Dialog;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ColorOptionEnum;
import com.cv.lufick.editor.docscannereditor.view.PolygonView;
import com.google.android.material.button.MaterialButton;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import g5.f8;
import g5.h5;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Map;
import java.util.concurrent.Callable;
import org.greenrobot.eventbus.ThreadMode;
/* compiled from: CameraXFragment.java */
/* loaded from: classes2.dex */
public class d0 extends androidx.fragment.app.e {

    /* renamed from: a  reason: collision with root package name */
    private String f11561a;

    /* renamed from: b  reason: collision with root package name */
    private Dialog f11562b;

    /* renamed from: d  reason: collision with root package name */
    private com.cv.lufick.common.model.p f11564d;

    /* renamed from: e  reason: collision with root package name */
    private RadioButton f11565e;

    /* renamed from: f  reason: collision with root package name */
    private RadioButton f11566f;

    /* renamed from: g  reason: collision with root package name */
    private RadioButton f11567g;

    /* renamed from: h  reason: collision with root package name */
    private RadioButton f11568h;

    /* renamed from: i  reason: collision with root package name */
    private RadioButton f11569i;

    /* renamed from: m  reason: collision with root package name */
    MaterialButton f11573m;

    /* renamed from: n  reason: collision with root package name */
    NewCameraXActivity f11574n;

    /* renamed from: c  reason: collision with root package name */
    private ColorOptionEnum f11563c = ColorOptionEnum.NATIVE_COLOR_FILTER;

    /* renamed from: k  reason: collision with root package name */
    String f11571k = "SHOW_HINT_FOR_RENAME";

    /* renamed from: l  reason: collision with root package name */
    int f11572l = 0;

    /* renamed from: j  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.f0 f11570j = new com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.f0(false);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CameraXFragment.java */
    /* loaded from: classes2.dex */
    public class a implements f8 {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ TextView f11575a;

        a(TextView textView) {
            this.f11575a = textView;
        }

        @Override // g5.f8
        public void a() {
            this.f11575a.setText(j.k().toString());
        }
    }

    /* compiled from: CameraXFragment.java */
    /* loaded from: classes2.dex */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d0.this.U();
        }
    }

    private NewCameraXActivity D() {
        try {
            if (getActivity() != null) {
                return (NewCameraXActivity) getActivity();
            }
            return null;
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    private void E(int i10) {
        switch (i10) {
            case R.id.black_and_white1_radiobutton /* 2131362111 */:
            case R.id.black_and_white2_radiobutton /* 2131362112 */:
            case R.id.color1_radiobutton /* 2131362346 */:
            case R.id.color2_radiobutton /* 2131362347 */:
            case R.id.original_radiobutton /* 2131363552 */:
                return;
            default:
                Toast.makeText(com.cv.lufick.common.helper.c.d(), q3.e(R.string.select_filter), 0).show();
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() {
        this.f11570j.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(TextView textView, View view) {
        this.f11574n.f11501r.u(new a(textView));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(IconicsImageView iconicsImageView, TextView textView, View view) {
        this.f11570j.H(iconicsImageView, textView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(View view) {
        this.f11574n.f1(Long.valueOf(this.f11564d.B()));
        Dialog dialog = this.f11562b;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(RadioGroup radioGroup, int i10) {
        E(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        Toast.makeText(D(), q3.e(R.string.document_name_saved_successfully), 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L(View view) {
        if (D() != null && D().f11503t != null && D().f11503t.g() != null) {
            com.cv.lufick.common.helper.l1.y(D().f11503t.g(), D(), q3.e(R.string.set_document_name), false, new com.cv.lufick.common.helper.m1() { // from class: com.cv.docscanner.cameraX.b0
                @Override // com.cv.lufick.common.helper.m1
                public final void a() {
                    d0.this.K();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M(View view) {
        this.f11570j.F();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ File N() {
        try {
            Bitmap d10 = com.cv.lufick.common.helper.k.d(this.f11561a, com.cv.lufick.common.misc.i.b());
            i7.h P = P();
            Bitmap g10 = z7.a.g(d10, P.f44949a, P.f44950b, P.f44951c);
            if (g10 != d10) {
                com.cv.lufick.common.helper.e0.T(d10);
            }
            float f10 = P.f44952d;
            if (f10 > 0.0f) {
                g10 = com.cv.lufick.common.helper.k.g(g10, f10);
            }
            File V = V(g10, this.f11564d.B());
            com.cv.lufick.common.helper.e0.T(d10);
            com.cv.lufick.common.helper.e0.T(g10);
            return V;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object O(k3 k3Var, m2.e eVar) {
        k3Var.e();
        if (!eVar.m() && eVar.j() != null) {
            File file = (File) eVar.j();
            if (file.exists() && file.length() > 0 && D() != null) {
                r rVar = new r();
                Bundle bundle = new Bundle();
                bundle.putString(l0.f11658l, file.getPath());
                bundle.putLong(l0.f11663q, this.f11564d.B());
                rVar.setArguments(bundle);
                rVar.show(D().getSupportFragmentManager().q(), "MagnifierImageCropHelper");
                return null;
            }
            return null;
        } else if (eVar.i() != null) {
            String h10 = o6.a.h(eVar.i());
            if (D() != null) {
                Toast.makeText(D(), h10, 0).show();
                return null;
            }
            return null;
        } else {
            return null;
        }
    }

    private i7.h P() {
        i7.i t10 = this.f11570j.t();
        Map<Integer, PointF> points = this.f11570j.f14291d.getPoints();
        i7.h hVar = new i7.h(points, t10.f44955c);
        hVar.f44950b = t10.f44953a;
        hVar.f44951c = t10.f44954b;
        this.f11564d.d0(h5.c(points));
        this.f11564d.e0(t10.f44955c);
        CVDatabaseHandler.c2().l3(this.f11564d);
        return hVar;
    }

    private void Q() {
        if (this.f11561a == null) {
            return;
        }
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.f0 f0Var = this.f11570j;
        if (f0Var.f14304q) {
            Toast.makeText(getContext(), q3.e(R.string.please_wait_processing), 0).show();
        } else if (!PolygonView.n(f0Var.f14291d.getPoints())) {
            Toast.makeText(getContext(), q3.e(R.string.cantCrop), 0).show();
        } else {
            NewCameraXActivity D = D();
            if (D == null) {
                return;
            }
            D.Z0(this.f11564d, this.f11561a, this.f11563c, P(), this.f11572l);
            try {
                Dialog dialog = this.f11562b;
                if (dialog != null) {
                    dialog.dismiss();
                }
            } catch (Exception unused) {
            }
        }
    }

    private int R() {
        if (z7.f.b(this.f11564d.p()) == ColorOptionEnum.ORIGINAL) {
            return R.id.original_radiobutton;
        }
        if (z7.f.b(this.f11564d.p()) == ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER) {
            return R.id.color1_radiobutton;
        }
        if (z7.f.b(this.f11564d.p()) == ColorOptionEnum.NATIVE_COLOR_FILTER) {
            return R.id.color2_radiobutton;
        }
        if (z7.f.b(this.f11564d.p()) == ColorOptionEnum.BW_OPEN_CV_FILTER) {
            return R.id.black_and_white1_radiobutton;
        }
        if (z7.f.b(this.f11564d.p()) != ColorOptionEnum.NEW_BLACK_AND_WHITE) {
            return R.id.color1_radiobutton;
        }
        return R.id.black_and_white2_radiobutton;
    }

    private void S() {
        this.f11565e.setText(ColorOptionEnum.ORIGINAL.getName());
        this.f11566f.setText(ColorOptionEnum.NATIVE_COLOR_BRIGHTNESS_FILTER.getName());
        this.f11567g.setText(ColorOptionEnum.NATIVE_COLOR_FILTER.getName());
        this.f11568h.setText(ColorOptionEnum.BW_OPEN_CV_FILTER.getName());
        this.f11569i.setText(ColorOptionEnum.NEW_BLACK_AND_WHITE.getName());
    }

    private void T(IconicsImageView iconicsImageView) {
        try {
            NewCameraXActivity D = D();
            if (D != null && D.f11503t.e().size() > 2) {
                com.cv.lufick.common.misc.r.l(iconicsImageView, R.string.click_for_change_document_name, this.f11571k, false, true);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        final k3 j10 = new k3(D()).j();
        m2.e.d(new Callable() { // from class: com.cv.docscanner.cameraX.c0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                File N;
                N = d0.this.N();
                return N;
            }
        }).g(new m2.d() { // from class: com.cv.docscanner.cameraX.t
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object O;
                O = d0.this.O(j10, eVar);
                return O;
            }
        }, m2.e.f48664k);
    }

    private File V(Bitmap bitmap, long j10) {
        FileOutputStream fileOutputStream;
        File file = new File(x3.w(D()));
        File file2 = new File(file.getPath() + File.separator + "crop_temp_" + j10 + ".jpg");
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file2);
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            com.cv.lufick.common.helper.i0.d(bitmap, com.facebook.spectrum.a.c(fileOutputStream));
            fileOutputStream.flush();
            w4.q(fileOutputStream);
        } catch (Exception e11) {
            e = e11;
            fileOutputStream2 = fileOutputStream;
            o6.a.h(e);
            w4.q(fileOutputStream2);
            return file2;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            w4.q(fileOutputStream2);
            throw th;
        }
        return file2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$2(View view) {
        Q();
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.cv.docscanner.cameraX.s
            @Override // java.lang.Runnable
            public final void run() {
                d0.this.F();
            }
        }, 1000L);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.CropDialogTheme);
        w4.i1();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View inflate = layoutInflater.inflate(R.layout.camerax_crop_fragment, viewGroup, false);
        requireActivity().setRequestedOrientation(1);
        MaterialButton materialButton = (MaterialButton) inflate.findViewById(R.id.continue_btn);
        MaterialButton materialButton2 = (MaterialButton) inflate.findViewById(R.id.retake_btn);
        final TextView textView = (TextView) inflate.findViewById(R.id.show_dialog_txt);
        final IconicsImageView iconicsImageView = (IconicsImageView) inflate.findViewById(R.id.full_crop_img);
        final TextView textView2 = (TextView) inflate.findViewById(R.id.crop_txt);
        IconicsImageView iconicsImageView2 = (IconicsImageView) inflate.findViewById(R.id.rename_img);
        this.f11573m = (MaterialButton) inflate.findViewById(R.id.preview_filter_img);
        iconicsImageView.setImageDrawable(com.cv.lufick.common.helper.k2.i(CommunityMaterial.Icon.cmd_crop_free).m(R.color.white).L(32));
        textView2.setText(R.string.crop_free);
        ((IconicsImageView) inflate.findViewById(R.id.rotate_left_img)).setImageDrawable(com.cv.lufick.common.helper.k2.i(CommunityMaterial.Icon3.cmd_rotate_left).m(R.color.white).L(32));
        RadioGroup radioGroup = (RadioGroup) inflate.findViewById(R.id.filter_radio_group);
        this.f11565e = (RadioButton) inflate.findViewById(R.id.original_radiobutton);
        this.f11566f = (RadioButton) inflate.findViewById(R.id.color1_radiobutton);
        this.f11567g = (RadioButton) inflate.findViewById(R.id.color2_radiobutton);
        this.f11568h = (RadioButton) inflate.findViewById(R.id.black_and_white1_radiobutton);
        this.f11569i = (RadioButton) inflate.findViewById(R.id.black_and_white2_radiobutton);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.crop_layout);
        LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R.id.rotate_layout);
        LinearLayout linearLayout3 = (LinearLayout) inflate.findViewById(R.id.rename_img_layout);
        this.f11574n = D();
        this.f11570j.D(inflate);
        if (getArguments() != null) {
            long j10 = getArguments().getLong("DIALOG_FRAGMENT_IMAGE_DATA_MODAL_IDs");
            if (j10 != 0) {
                this.f11564d = CVDatabaseHandler.c2().O1(j10, false);
            }
        }
        NewCameraXActivity newCameraXActivity = this.f11574n;
        if (newCameraXActivity != null && this.f11564d != null) {
            u4.j jVar = newCameraXActivity.f11503t;
            if (jVar != null) {
                this.f11572l = jVar.e().size();
            }
            this.f11561a = this.f11564d.N().getPath();
            if (getArguments() != null) {
                this.f11570j.f14306s = getArguments().getBoolean(l0.f11661o, false);
            }
            this.f11570j.L(this.f11561a, this.f11564d);
            S();
            ColorOptionEnum colorOptionEnum = this.f11574n.P;
            this.f11563c = colorOptionEnum;
            this.f11573m.setText(colorOptionEnum.toString());
            textView.setPaintFlags(textView.getPaintFlags() | 8);
            textView.setText(j.k().toString());
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.u
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d0.this.G(textView, view);
                }
            });
            linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d0.this.H(iconicsImageView, textView2, view);
                }
            });
            materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.w
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d0.this.lambda$onCreateView$2(view);
                }
            });
            materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d0.this.I(view);
                }
            });
            radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.cv.docscanner.cameraX.y
                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup2, int i10) {
                    d0.this.J(radioGroup2, i10);
                }
            });
            R();
            radioGroup.check(R());
            linearLayout3.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d0.this.L(view);
                }
            });
            T(iconicsImageView2);
            linearLayout2.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.a0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    d0.this.M(view);
                }
            });
            this.f11573m.setOnClickListener(new b());
            return inflate;
        }
        try {
            dismiss();
            Toast.makeText(inflate.getContext(), q3.e(R.string.unable_to_process_request), 0).show();
            Dialog dialog = this.f11562b;
            if (dialog != null) {
                dialog.dismiss();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        o6.a.h(new Exception("Found empty data CameraXFragment"));
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.f11570j.E();
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(com.cv.lufick.common.misc.w wVar) {
        Dialog dialog = this.f11562b;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        if (D() != null) {
            D().Q = true;
        }
        Dialog dialog = getDialog();
        this.f11562b = dialog;
        if (dialog == null) {
            return;
        }
        dialog.getWindow().setLayout(-1, -1);
        this.f11562b.getWindow().setWindowAnimations(R.style.dialog_fade_animation);
        w4.x1(this.f11562b.getWindow(), -16777216);
        to.c.d().r(this);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        to.c.d().w(this);
        if (D() != null) {
            D().Q = false;
        }
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(com.cv.lufick.common.misc.m0 m0Var) {
        try {
            if (this.f11562b == null || m0Var == null || m0Var.a() == null) {
                return;
            }
            ColorOptionEnum a10 = m0Var.a();
            this.f11563c = a10;
            this.f11574n.P = a10;
            this.f11564d.f0(a10.name());
            this.f11573m.setText(m0Var.a().toString());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
