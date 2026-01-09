package g5;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.SelectableOcrHelper.OCRTouchImageView;
import com.cv.docscanner.ViewerModeEnum;
import com.cv.docscanner.activity.BatchEditorActivity;
import com.cv.docscanner.activity.OCRSetting;
import com.cv.docscanner.model.OCROptionModel;
import com.cv.docscanner.model.ViewModeOptionModel;
import com.cv.lufick.common.enums.OCREngine;
import com.google.android.material.switchmaterial.SwitchMaterial;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.community_material_typeface_library.CustomCDSFont;
import com.mikepenz.iconics.view.IconicsImageView;
/* compiled from: ViewModeHelperClass.java */
/* loaded from: classes2.dex */
public class ua {

    /* renamed from: a */
    BatchEditorActivity f43522a;

    /* renamed from: b */
    MaterialDialog f43523b;

    /* renamed from: c */
    public ViewerModeEnum f43524c = ViewerModeEnum.SINGLE;

    /* compiled from: ViewModeHelperClass.java */
    /* loaded from: classes2.dex */
    public class a extends xg.a<ViewModeOptionModel> {

        /* renamed from: a */
        final /* synthetic */ yg.a f43525a;

        a(yg.a aVar) {
            ua.this = r1;
            this.f43525a = aVar;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof ViewModeOptionModel.ViewHolder) {
                return ((ViewModeOptionModel.ViewHolder) e0Var).radioButton;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<ViewModeOptionModel> bVar, ViewModeOptionModel viewModeOptionModel) {
            this.f43525a.o();
            viewModeOptionModel.withSetSelected(true);
            ua.this.i(viewModeOptionModel.viewMode);
        }
    }

    public ua(BatchEditorActivity batchEditorActivity) {
        this.f43522a = batchEditorActivity;
    }

    public void i(ViewerModeEnum viewerModeEnum) {
        if (viewerModeEnum == ViewerModeEnum.CONTINUOUS) {
            if (this.f43522a.f11107d.e() == null) {
                return;
            }
            com.cv.lufick.common.model.y yVar = new com.cv.lufick.common.model.y(this.f43522a);
            BatchEditorActivity batchEditorActivity = this.f43522a;
            com.cv.lufick.pdfpreviewcompress.helper.b.a(yVar.i(com.cv.lufick.common.model.q.f(batchEditorActivity, batchEditorActivity.f11107d.e())).f(true));
            this.f43523b.dismiss();
        } else {
            ViewerModeEnum viewerModeEnum2 = ViewerModeEnum.SINGLE;
            if (viewerModeEnum == viewerModeEnum2) {
                this.f43524c = viewerModeEnum2;
                OCRTouchImageView.f11034f0 = false;
                r4 r4Var = this.f43522a.f11112i;
                r4Var.E(r4Var.f43384e);
                this.f43522a.f11112i.f43381b.setOrientation(0);
                this.f43522a.f11112i.f43397r.setVisibility(0);
                this.f43522a.f11112i.D();
            } else {
                ViewerModeEnum viewerModeEnum3 = ViewerModeEnum.READING;
                if (viewerModeEnum == viewerModeEnum3) {
                    this.f43524c = viewerModeEnum3;
                    OCRTouchImageView.f11034f0 = false;
                    this.f43522a.f11112i.f43381b.setOrientation(0);
                    r4 r4Var2 = this.f43522a.f11112i;
                    r4Var2.F(r4Var2.f43384e);
                    this.f43522a.f11112i.f43397r.setVisibility(8);
                    this.f43522a.f11112i.B();
                } else if (viewerModeEnum == ViewerModeEnum.SELECT) {
                    this.f43523b.dismiss();
                    if (this.f43522a.f11112i.f43390k.I0().size() > 0) {
                        this.f43522a.f11112i.f43390k.I0().get(this.f43522a.f11112i.H()).g().t0();
                    }
                } else if (viewerModeEnum == ViewerModeEnum.OCR) {
                    r(false);
                } else if (viewerModeEnum == ViewerModeEnum.OCR_SETTING) {
                    this.f43522a.startActivity(new Intent(this.f43522a, OCRSetting.class));
                    this.f43523b.dismiss();
                }
            }
        }
        s();
    }

    public /* synthetic */ com.cv.lufick.common.model.w k() {
        try {
            return com.cv.lufick.common.helper.z3.d(this.f43522a.P().a().Q().getPath(), j5.s.f46962c, OCREngine.ALL);
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ Object l(com.cv.lufick.common.helper.k3 k3Var, boolean z10, m2.e eVar) {
        k3Var.e();
        com.cv.lufick.common.model.w wVar = (com.cv.lufick.common.model.w) eVar.j();
        if (TextUtils.isEmpty(wVar.f14015f)) {
            Toast.makeText(this.f43522a, com.cv.lufick.common.helper.q3.e(R.string.Sorry_no_text_recognize), 1).show();
            return null;
        }
        com.cv.lufick.common.helper.w2.k(this.f43522a.P().a(), wVar, true);
        if (z10) {
            ((ClipboardManager) vf.a.a().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("WebView Text", wVar.f14015f));
            Toast.makeText(this.f43522a, com.cv.lufick.common.helper.q3.e(R.string.text_copied_to_clipboard), 1).show();
            return null;
        }
        Toast.makeText(this.f43522a, com.cv.lufick.common.helper.q3.e(R.string.ocr_text_updated), 1).show();
        return null;
    }

    public /* synthetic */ boolean m(View view, sg.c cVar, OCROptionModel oCROptionModel, int i10) {
        i(oCROptionModel.viewMode);
        return false;
    }

    public /* synthetic */ boolean n(yg.a aVar, View view, sg.c cVar, ViewModeOptionModel viewModeOptionModel, int i10) {
        if (!l5.c.b() && viewModeOptionModel.viewMode == ViewerModeEnum.READING) {
            com.cv.lufick.common.helper.x0.o(this.f43522a, com.cv.lufick.common.helper.q3.e(R.string.reading_mode_premium_msg));
            return false;
        }
        aVar.o();
        viewModeOptionModel.withSetSelected(true);
        i(viewModeOptionModel.viewMode);
        return false;
    }

    public /* synthetic */ void o(TextView textView, TextView textView2, IconicsImageView iconicsImageView, View view, CompoundButton compoundButton, boolean z10) {
        int i10;
        int i11;
        int i12;
        if (z10) {
            i10 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i10 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        textView.setTextColor(i10);
        if (z10) {
            i11 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i11 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        textView2.setTextColor(i11);
        dh.c cVar = new dh.c(view.getContext(), CommunityMaterial.Icon3.cmd_theme_light_dark);
        if (z10) {
            i12 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i12 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        iconicsImageView.setIcon(cVar.k(i12).D(7));
        s4.f.f52220c = z10;
        this.f43522a.f11112i.f43390k.T();
    }

    public /* synthetic */ void p(TextView textView, TextView textView2, IconicsImageView iconicsImageView, View view, CompoundButton compoundButton, boolean z10) {
        int i10;
        int i11;
        int i12;
        if (z10) {
            i10 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i10 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        textView.setTextColor(i10);
        if (z10) {
            i11 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i11 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        textView2.setTextColor(i11);
        dh.c cVar = new dh.c(view.getContext(), CustomCDSFont.Icon.cds_eye);
        if (z10) {
            i12 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i12 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        iconicsImageView.setIcon(cVar.k(i12).D(7));
        this.f43522a.f11112i.A(z10);
    }

    public /* synthetic */ void q(View view) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        ViewerModeEnum viewerModeEnum = this.f43524c;
        ViewerModeEnum viewerModeEnum2 = ViewerModeEnum.READING;
        if (viewerModeEnum == viewerModeEnum2) {
            i(ViewerModeEnum.SINGLE);
            this.f43522a.f11112i.f43397r.setVisibility(0);
            this.f43522a.f11112i.D();
            return;
        }
        View inflate = this.f43522a.getLayoutInflater().inflate(R.layout.view_mode_dialog_layout, (ViewGroup) null);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.v_mode_rv);
        RecyclerView recyclerView2 = (RecyclerView) inflate.findViewById(R.id.ocr_options_rv);
        TextView textView = (TextView) inflate.findViewById(R.id.night_mode_text);
        TextView textView2 = (TextView) inflate.findViewById(R.id.night_mode_sub_text);
        IconicsImageView iconicsImageView = (IconicsImageView) inflate.findViewById(R.id.night_mode_image);
        SwitchMaterial switchMaterial = (SwitchMaterial) inflate.findViewById(R.id.night_mode_switch);
        SwitchMaterial switchMaterial2 = (SwitchMaterial) inflate.findViewById(R.id.eye_comfort_mode_switch);
        TextView textView3 = (TextView) inflate.findViewById(R.id.eye_comfort_mode_text);
        TextView textView4 = (TextView) inflate.findViewById(R.id.eye_comfort_mode_sub_text);
        IconicsImageView iconicsImageView2 = (IconicsImageView) inflate.findViewById(R.id.eye_comfort_mode_image);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.f43522a));
        recyclerView2.setLayoutManager(new LinearLayoutManager(this.f43522a));
        ((TextView) inflate.findViewById(R.id.ocr_heading)).setTextColor(com.lufick.globalappsmodule.theme.b.f30221e);
        ug.a aVar = new ug.a();
        ug.a aVar2 = new ug.a();
        recyclerView.setAdapter(aVar);
        recyclerView2.setAdapter(aVar2);
        yg.a aVar3 = new yg.a();
        aVar.r(aVar3);
        aVar3.I(true);
        aVar3.F(false);
        aVar.D0(new ViewModeOptionModel(ViewerModeEnum.CONTINUOUS)).z0(false);
        aVar.D0(new ViewModeOptionModel(ViewerModeEnum.SINGLE));
        aVar.D0(new ViewModeOptionModel(viewerModeEnum2));
        aVar2.D0(new OCROptionModel(ViewerModeEnum.SELECT));
        aVar2.D0(new OCROptionModel(ViewerModeEnum.OCR));
        aVar2.D0(new OCROptionModel(ViewerModeEnum.OCR_SETTING));
        for (int i16 = 0; i16 < aVar.H0(); i16++) {
            if (this.f43524c == ((ViewModeOptionModel) aVar.G0(i16)).viewMode) {
                ((ViewModeOptionModel) aVar.G0(i16)).withSetSelected(true);
            }
        }
        aVar2.q0(new oa(this));
        aVar.q0(new pa(this, aVar3));
        aVar.n0(new a(aVar3));
        switchMaterial.setChecked(s4.f.f52220c);
        if (s4.f.f52220c) {
            i10 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i10 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        textView.setTextColor(i10);
        if (s4.f.f52220c) {
            i11 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i11 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        textView2.setTextColor(i11);
        dh.c cVar = new dh.c(inflate.getContext(), CommunityMaterial.Icon3.cmd_theme_light_dark);
        if (s4.f.f52220c) {
            i12 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i12 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        iconicsImageView.setIcon(cVar.k(i12).D(7));
        switchMaterial.setOnCheckedChangeListener(new qa(this, textView, textView2, iconicsImageView, inflate));
        switchMaterial2.setChecked(j());
        if (j()) {
            i13 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i13 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        textView3.setTextColor(i13);
        if (j()) {
            i14 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i14 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        textView4.setTextColor(i14);
        dh.c cVar2 = new dh.c(inflate.getContext(), CustomCDSFont.Icon.cds_eye);
        if (j()) {
            i15 = com.lufick.globalappsmodule.theme.b.f30219c;
        } else {
            i15 = com.lufick.globalappsmodule.theme.b.f30221e;
        }
        iconicsImageView2.setIcon(cVar2.k(i15).D(7));
        switchMaterial2.setOnCheckedChangeListener(new ra(this, textView3, textView4, iconicsImageView2, inflate));
        this.f43523b = new MaterialDialog.e(this.f43522a).S(R.string.document_view_mode).o(inflate, true).L(R.string.f11025ok).P();
    }

    public boolean j() {
        if (this.f43522a.f11112i.f43399t.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void r(boolean z10) {
        if (this.f43522a.f11112i.f43390k.I0().size() > 0) {
            com.cv.lufick.common.helper.k3 j10 = new com.cv.lufick.common.helper.k3(this.f43522a).j();
            if (!z10) {
                this.f43523b.dismiss();
            }
            m2.e.d(new sa(this)).g(new ta(this, j10, z10), m2.e.f48664k);
        }
    }

    public void s() {
        this.f43522a.f11112i.f43393n.setIcon(com.cv.lufick.common.helper.k2.h(CommunityMaterial.Icon.cmd_book_open_variant).D(8).k(com.lufick.globalappsmodule.theme.b.f30222f));
        if (this.f43524c == ViewerModeEnum.READING) {
            this.f43522a.f11112i.f43392m.setIcon(com.cv.lufick.common.helper.k2.h(CommunityMaterial.Icon.cmd_close).D(9).k(com.lufick.globalappsmodule.theme.b.f30222f));
        } else {
            this.f43522a.f11112i.f43392m.setIcon(com.cv.lufick.common.helper.k2.h(CommunityMaterial.Icon2.cmd_file_eye).D(8).k(com.lufick.globalappsmodule.theme.b.f30222f));
        }
    }

    public void t() {
        s();
        this.f43522a.f11112i.f43398s.setOnClickListener(new na(this));
    }
}
