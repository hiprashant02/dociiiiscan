package com.cv.docscanner.cameraX;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.enums.COLUMN_OCR_MODE;
import com.cv.lufick.common.enums.OCREngine;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.z3;
import com.google.android.material.button.MaterialButton;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.io.File;
import java.util.concurrent.Callable;
import org.greenrobot.eventbus.ThreadMode;
/* compiled from: OCRFragmentDialog.java */
/* loaded from: classes2.dex */
public class i2 extends androidx.fragment.app.e {

    /* renamed from: a  reason: collision with root package name */
    private Dialog f11610a;

    /* renamed from: b  reason: collision with root package name */
    private com.cv.lufick.common.model.p f11611b;

    /* renamed from: c  reason: collision with root package name */
    int f11612c = 0;

    /* renamed from: d  reason: collision with root package name */
    EditText f11613d;

    /* renamed from: e  reason: collision with root package name */
    TextView f11614e;

    /* renamed from: f  reason: collision with root package name */
    ScrollView f11615f;

    /* renamed from: g  reason: collision with root package name */
    IconicsImageView f11616g;

    /* renamed from: h  reason: collision with root package name */
    IconicsImageView f11617h;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(NewCameraXActivity newCameraXActivity, View view) {
        G(newCameraXActivity, LocalDatabase.I0().T0(this.f11611b.B(), "image_ocr_text"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(NewCameraXActivity newCameraXActivity, View view) {
        x(newCameraXActivity, LocalDatabase.I0().T0(this.f11611b.B(), "image_ocr_text"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void D(NewCameraXActivity newCameraXActivity, View view) {
        new com.cv.docscanner.views.x(null).show(newCameraXActivity.getSupportFragmentManager().q(), "OCRLanguage");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Throwable E(File file) {
        try {
            w2.k(this.f11611b, z3.d(file.getPath(), COLUMN_OCR_MODE.SINGLE_COLUMN, OCREngine.ALL), true);
            return null;
        } catch (Throwable th2) {
            return th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object F(k3 k3Var, m2.e eVar) {
        k3Var.e();
        I();
        return null;
    }

    public static void G(Activity activity, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.SUBJECT", q3.e(R.string.ocr_text));
        intent.putExtra("android.intent.extra.TEXT", str);
        activity.startActivity(Intent.createChooser(intent, q3.e(R.string.share_via)));
    }

    private void H() {
        final File Q = this.f11611b.Q();
        if (!Q.exists()) {
            return;
        }
        final k3 j10 = new k3(getActivity()).j();
        m2.e.d(new Callable() { // from class: com.cv.docscanner.cameraX.g2
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Throwable E;
                E = i2.this.E(Q);
                return E;
            }
        }).g(new m2.d() { // from class: com.cv.docscanner.cameraX.h2
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object F;
                F = i2.this.F(j10, eVar);
                return F;
            }
        }, m2.e.f48664k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        Dialog dialog = this.f11610a;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public static void x(Activity activity, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ClipboardManager clipboardManager = (ClipboardManager) activity.getSystemService("clipboard");
        ClipData newPlainText = ClipData.newPlainText("Copied Text", str);
        if (clipboardManager != null) {
            clipboardManager.setPrimaryClip(newPlainText);
            Toast.makeText(activity, (int) R.string.copied_successfully, 0).show();
            return;
        }
        Toast.makeText(activity, (int) R.string.failed, 0).show();
    }

    private NewCameraXActivity y() {
        try {
            return (NewCameraXActivity) getActivity();
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z(NewCameraXActivity newCameraXActivity, View view) {
        newCameraXActivity.f1(Long.valueOf(this.f11611b.B()));
        Dialog dialog = this.f11610a;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public void I() {
        String T0 = LocalDatabase.I0().T0(this.f11611b.B(), "image_ocr_text");
        if (TextUtils.isEmpty(T0)) {
            this.f11615f.setVisibility(8);
            this.f11614e.setVisibility(0);
            this.f11616g.setImageDrawable(com.cv.lufick.common.helper.k2.i(CommunityMaterial.Icon3.cmd_share_variant).m(R.color.grey_800).L(32));
            this.f11617h.setImageDrawable(com.cv.lufick.common.helper.k2.i(CommunityMaterial.Icon.cmd_content_copy).m(R.color.grey_800).L(32));
            return;
        }
        this.f11615f.setVisibility(0);
        this.f11614e.setVisibility(8);
        this.f11613d.setText(T0);
        this.f11616g.setImageDrawable(com.cv.lufick.common.helper.k2.i(CommunityMaterial.Icon3.cmd_share_variant).m(R.color.white).L(32));
        this.f11617h.setImageDrawable(com.cv.lufick.common.helper.k2.i(CommunityMaterial.Icon.cmd_content_copy).m(R.color.white).L(32));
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
        View inflate = layoutInflater.inflate(R.layout.camerax_ocr_fragment, viewGroup, false);
        MaterialButton materialButton = (MaterialButton) inflate.findViewById(R.id.continue_btn);
        MaterialButton materialButton2 = (MaterialButton) inflate.findViewById(R.id.retake_btn);
        this.f11616g = (IconicsImageView) inflate.findViewById(R.id.share_btn);
        this.f11617h = (IconicsImageView) inflate.findViewById(R.id.copy_btn);
        this.f11613d = (EditText) inflate.findViewById(R.id.ocr_txt);
        this.f11614e = (TextView) inflate.findViewById(R.id.no_txt_found);
        TextView textView = (TextView) inflate.findViewById(R.id.show_language_change_dialog_txt);
        this.f11615f = (ScrollView) inflate.findViewById(R.id.ocr_scroll_view);
        textView.setPaintFlags(textView.getPaintFlags() | 8);
        final NewCameraXActivity y10 = y();
        if (getArguments() != null) {
            long j10 = getArguments().getLong("DIALOG_FRAGMENT_IMAGE_DATA_MODAL_IDs");
            if (j10 != 0) {
                this.f11611b = CVDatabaseHandler.c2().O1(j10, false);
            }
        }
        if (y10 != null && this.f11611b != null) {
            u4.j jVar = y10.f11503t;
            if (jVar != null) {
                this.f11612c = jVar.e().size();
            }
            I();
            materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.b2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i2.this.lambda$onCreateView$0(view);
                }
            });
            materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.c2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i2.this.z(y10, view);
                }
            });
            this.f11616g.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.d2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i2.this.B(y10, view);
                }
            });
            this.f11617h.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.e2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i2.this.C(y10, view);
                }
            });
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.cameraX.f2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i2.D(NewCameraXActivity.this, view);
                }
            });
            return inflate;
        }
        try {
            dismiss();
            Dialog dialog = this.f11610a;
            if (dialog != null) {
                dialog.dismiss();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        Toast.makeText(y10, q3.e(R.string.unable_to_process_request), 0).show();
        o6.a.h(new Exception("Found empty data OCRFragmentDialog"));
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void onLanguageChange(com.cv.lufick.common.misc.g0 g0Var) {
        H();
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        this.f11610a = dialog;
        if (dialog == null) {
            return;
        }
        dialog.getWindow().setLayout(-1, -1);
        this.f11610a.getWindow().setWindowAnimations(R.style.dialog_fade_animation);
        w4.x1(this.f11610a.getWindow(), -16777216);
        to.c.d().r(this);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        to.c.d().w(this);
    }
}
