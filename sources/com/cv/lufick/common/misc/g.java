package com.cv.lufick.common.misc;

import android.content.Context;
import android.content.DialogInterface;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.crashlytics.internal.metadata.UserMetadata;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.xw.repo.BubbleSeekBar;
/* compiled from: CustomQualityHelper.java */
/* loaded from: classes2.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    Context f13728a;

    public g(Context context) {
        this.f13728a = context;
    }

    private boolean e(int i10, TextInputLayout textInputLayout, TextView textView) {
        if (i10 >= 10 && i10 <= 8192) {
            return true;
        }
        textInputLayout.setError(i());
        textView.setVisibility(8);
        return false;
    }

    public static int f() {
        int h10 = h();
        if (h10 < 10) {
            return 10;
        }
        if (h10 > 8192) {
            return UserMetadata.MAX_INTERNAL_KEY_SIZE;
        }
        return h10;
    }

    public static int g() {
        try {
            return com.cv.lufick.common.helper.c.d().f().f("CUSTOM_QUALITY_COMPRESSION_KEY", 85);
        } catch (Exception e10) {
            o6.a.h(e10);
            return 85;
        }
    }

    public static int h() {
        try {
            return com.cv.lufick.common.helper.c.d().f().f("CUSTOM_QUALITY_MAX_RESOLUTION", i.d(ExportModeEnum.LOW_Q));
        } catch (Exception e10) {
            o6.a.h(e10);
            return i.d(ExportModeEnum.LOW_Q);
        }
    }

    private String i() {
        return q3.e(R.string.required_pixel_between) + TokenAuthenticationScheme.SCHEME_DELIMITER + "10 and " + UserMetadata.MAX_INTERNAL_KEY_SIZE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SparseArray k(int i10, SparseArray sparseArray) {
        sparseArray.clear();
        sparseArray.put(0, q3.e(R.string.low));
        sparseArray.put(1, q3.e(R.string.good));
        sparseArray.put(2, q3.e(R.string.high));
        return sparseArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(TextInputEditText textInputEditText, TextInputLayout textInputLayout, TextView textView, BubbleSeekBar bubbleSeekBar, l lVar, MaterialDialog materialDialog, DialogAction dialogAction) {
        int M = com.cv.lufick.common.helper.e0.M(textInputEditText.getText().toString());
        if (e(M, textInputLayout, textView)) {
            o(M, bubbleSeekBar.getProgress());
            materialDialog.dismiss();
            if (lVar != null) {
                lVar.a();
            }
        }
    }

    private void o(int i10, int i11) {
        com.cv.lufick.common.helper.c.d().f().l("CUSTOM_QUALITY_COMPRESSION_KEY", i11);
        com.cv.lufick.common.helper.c.d().f().l("CUSTOM_QUALITY_MAX_RESOLUTION", i10);
        w4.H0(this.f13728a).o(w4.f13628d, ExportModeEnum.CUSTOM_Q.name());
    }

    public void j(BubbleSeekBar bubbleSeekBar) {
        bubbleSeekBar.getConfigBuilder().f(5.0f).e(95.0f).g(g()).h(com.lufick.globalappsmodule.theme.b.f30219c).o(com.lufick.globalappsmodule.theme.b.f30219c).n().l(14).p(8).q(12).r(18).a(com.lufick.globalappsmodule.theme.b.f30219c).b(18).k(2).i(2).d().c();
        bubbleSeekBar.setCustomSectionTextArray(new BubbleSeekBar.j() { // from class: com.cv.lufick.common.misc.f
            @Override // com.xw.repo.BubbleSeekBar.j
            public final SparseArray a(int i10, SparseArray sparseArray) {
                SparseArray k10;
                k10 = g.k(i10, sparseArray);
                return k10;
            }
        });
        bubbleSeekBar.setOnProgressChangedListener(new a());
    }

    public void p(final l lVar) {
        View inflate = LayoutInflater.from(this.f13728a).inflate(R.layout.inflate_custom_quality_layout, (ViewGroup) null);
        final BubbleSeekBar bubbleSeekBar = (BubbleSeekBar) inflate.findViewById(R.id.bubbleSeekBar);
        final TextInputEditText textInputEditText = (TextInputEditText) inflate.findViewById(R.id.max_resolution_edit_text);
        final TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(R.id.textInputLayout);
        final TextView textView = (TextView) inflate.findViewById(R.id.size_hint);
        textView.setText(i());
        j(bubbleSeekBar);
        textInputEditText.setText(String.valueOf(h()));
        new MaterialDialog.e(this.f13728a).o(inflate, false).c(false).f(false).M(q3.e(R.string.f11025ok)).K(new MaterialDialog.k() { // from class: com.cv.lufick.common.misc.c
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                g.this.l(textInputEditText, textInputLayout, textView, bubbleSeekBar, lVar, materialDialog, dialogAction);
            }
        }).F(q3.e(R.string.cancel)).I(new MaterialDialog.k() { // from class: com.cv.lufick.common.misc.d
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                materialDialog.dismiss();
            }
        }).p(new DialogInterface.OnDismissListener() { // from class: com.cv.lufick.common.misc.e
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                dialogInterface.dismiss();
            }
        }).P();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: CustomQualityHelper.java */
    /* loaded from: classes2.dex */
    public class a implements BubbleSeekBar.k {
        a() {
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void b(BubbleSeekBar bubbleSeekBar, int i10, float f10) {
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void a(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10) {
        }

        @Override // com.xw.repo.BubbleSeekBar.k
        public void c(BubbleSeekBar bubbleSeekBar, int i10, float f10, boolean z10) {
        }
    }
}
