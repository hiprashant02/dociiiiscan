package com.cv.docscanner.views;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.model.OLanguageAllData;
import com.cv.docscanner.model.OtherLanguageModel;
import com.cv.docscanner.views.e0;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x1;
import com.google.android.material.button.MaterialButton;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.s7;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
/* compiled from: OCRLanguageDialog.java */
/* loaded from: classes2.dex */
public class x extends androidx.fragment.app.e {

    /* renamed from: a  reason: collision with root package name */
    public RecyclerView f12608a;

    /* renamed from: b  reason: collision with root package name */
    ug.a f12609b;

    /* renamed from: c  reason: collision with root package name */
    u4 f12610c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f12611d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f12612e;

    /* renamed from: f  reason: collision with root package name */
    k5.a f12613f;

    /* renamed from: g  reason: collision with root package name */
    MaterialButton f12614g;

    /* renamed from: h  reason: collision with root package name */
    MaterialButton f12615h;

    /* renamed from: i  reason: collision with root package name */
    String f12616i = "";

    /* renamed from: j  reason: collision with root package name */
    String f12617j = "";

    /* renamed from: k  reason: collision with root package name */
    private Dialog f12618k;

    /* renamed from: l  reason: collision with root package name */
    MaterialDialog f12619l;

    /* renamed from: m  reason: collision with root package name */
    NewCameraXActivity f12620m;

    /* renamed from: n  reason: collision with root package name */
    s7 f12621n;

    /* compiled from: OCRLanguageDialog.java */
    /* loaded from: classes2.dex */
    class a extends xg.a<OtherLanguageModel> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: OCRLanguageDialog.java */
        /* renamed from: com.cv.docscanner.views.x$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0278a implements e0.f {
            C0278a() {
            }

            @Override // com.cv.docscanner.views.e0.f
            public void a() {
                x.this.f12611d.setText(x.E());
            }
        }

        a() {
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof OtherLanguageModel.ViewHolder) {
                return ((OtherLanguageModel.ViewHolder) e0Var).downloadIcon;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<OtherLanguageModel> bVar, OtherLanguageModel otherLanguageModel) {
            if (w4.U0()) {
                x.this.f12613f = new k5.a();
                x xVar = x.this;
                xVar.f12613f.f(xVar.getActivity(), otherLanguageModel.identifier, otherLanguageModel.oName, new C0278a());
                return;
            }
            Toast.makeText(x.this.getActivity(), q3.e(R.string.no_network), 0).show();
        }
    }

    /* compiled from: OCRLanguageDialog.java */
    /* loaded from: classes2.dex */
    class b extends xg.a<OtherLanguageModel> {
        b() {
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof OtherLanguageModel.ViewHolder) {
                return ((OtherLanguageModel.ViewHolder) e0Var).deleteIcon;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<OtherLanguageModel> bVar, OtherLanguageModel otherLanguageModel) {
            x xVar = x.this;
            xVar.x(otherLanguageModel, xVar.getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OCRLanguageDialog.java */
    /* loaded from: classes2.dex */
    public class c implements DialogInterface.OnClickListener {
        c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* compiled from: OCRLanguageDialog.java */
    /* loaded from: classes2.dex */
    class d implements MaterialDialog.k {
        d() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            k5.a aVar = x.this.f12613f;
            if (aVar != null) {
                aVar.e(true);
            }
        }
    }

    public x(s7 s7Var) {
        this.f12621n = s7Var;
    }

    private NewCameraXActivity B() {
        try {
            return (NewCameraXActivity) getActivity();
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    public static String E() {
        try {
            long j10 = 0;
            for (com.cv.lufick.common.model.v vVar : CVDatabaseHandler.c2().y1()) {
                File file = new File(vVar.b());
                if (file.exists()) {
                    j10 += file.length();
                }
            }
            return Formatter.formatFileSize(com.cv.lufick.common.helper.c.d(), j10);
        } catch (Exception e10) {
            o6.a.h(e10);
            return "0";
        }
    }

    private void F(View view) {
        this.f12620m = B();
        this.f12608a = (RecyclerView) view.findViewById(R.id.other_language_list);
        this.f12614g = (MaterialButton) view.findViewById(R.id.ok_btn);
        this.f12615h = (MaterialButton) view.findViewById(R.id.cancel_btn);
        this.f12611d = (TextView) view.findViewById(R.id.language_size);
        this.f12612e = (TextView) view.findViewById(R.id.total_language_size_title_txt);
        ug.a aVar = new ug.a();
        this.f12609b = aVar;
        aVar.y0(true);
        this.f12609b.z0(true);
        G(view);
        this.f12610c = new u4(getContext());
        this.f12612e.setTextColor(q3.b(R.color.white));
        this.f12611d.setTextColor(q3.b(R.color.white));
        this.f12611d.setText(E());
    }

    private void G(View view) {
        Toolbar toolbar = (Toolbar) view.findViewById(R.id.toolbar);
        toolbar.setTitle(R.string.available_language_list);
        toolbar.setNavigationIcon(k2.h(CommunityMaterial.Icon.cmd_arrow_left).D(8));
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                x.this.I(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H(OtherLanguageModel otherLanguageModel, String str, DialogInterface dialogInterface, int i10) {
        OtherLanguageModel otherLanguageModel2;
        if (TextUtils.equals(otherLanguageModel.oName, str)) {
            try {
                y(otherLanguageModel);
                this.f12610c.o("CURRENT_OCR_LANGUAGE", "English");
                if (this.f12609b.getItemCount() > 0 && (this.f12609b.G(0) instanceof OtherLanguageModel) && (otherLanguageModel2 = (OtherLanguageModel) this.f12609b.G(0)) != null) {
                    this.f12616i = otherLanguageModel2.identifier;
                    this.f12617j = otherLanguageModel2.oName;
                }
                K();
                this.f12611d.setText(E());
                return;
            } catch (Exception e10) {
                o6.a.h(e10);
                return;
            }
        }
        y(otherLanguageModel);
        K();
        this.f12611d.setText(E());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(View view) {
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean J(View view, sg.c cVar, OtherLanguageModel otherLanguageModel, int i10) {
        if (otherLanguageModel.downloadedMode) {
            this.f12616i = otherLanguageModel.identifier;
            this.f12617j = otherLanguageModel.oName;
            this.f12609b.U(i10);
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(View view) {
        if (!TextUtils.isEmpty(this.f12616i) && !TextUtils.isEmpty(this.f12617j)) {
            this.f12610c.o("CURRENT_OCR_MODE", this.f12616i);
            this.f12610c.o("CURRENT_OCR_LANGUAGE", this.f12617j);
        }
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$2(View view) {
        z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(final OtherLanguageModel otherLanguageModel, Context context) {
        try {
            bb.b bVar = new bb.b(context);
            bVar.t(R.string.confirmation);
            bVar.d(false);
            final String i10 = com.cv.lufick.common.helper.c.d().f().i("CURRENT_OCR_LANGUAGE");
            if (TextUtils.equals(otherLanguageModel.oName, i10)) {
                bVar.h(R.string.strong_delete_confirm);
            } else {
                bVar.h(R.string.delete_confirm);
            }
            bVar.k(R.string.delete, new DialogInterface.OnClickListener() { // from class: com.cv.docscanner.views.w
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    x.this.H(otherLanguageModel, i10, dialogInterface, i11);
                }
            });
            bVar.m(R.string.cancel, new c());
            bVar.a().show();
        } catch (Exception unused) {
            Toast.makeText(context, q3.e(R.string.unable_to_process_request), 0).show();
        }
    }

    public ArrayList<OtherLanguageModel> C() {
        String i10 = this.f12610c.i("CURRENT_OCR_LANGUAGE");
        List<com.cv.lufick.common.model.v> y12 = CVDatabaseHandler.c2().y1();
        ArrayList<OtherLanguageModel> allOLData = OLanguageAllData.getAllOLData();
        Iterator<OtherLanguageModel> it2 = allOLData.iterator();
        while (it2.hasNext()) {
            OtherLanguageModel next = it2.next();
            if (w(y12, next)) {
                next.downloadedMode = true;
                next.isDeleteEnable = true;
            }
            if (TextUtils.equals(next.oName, i10)) {
                next.withSetSelected(true);
            }
        }
        return allOLData;
    }

    int D() {
        for (int i10 = 0; i10 < this.f12609b.I0().size(); i10++) {
            sg.l G0 = this.f12609b.G0(i10);
            if ((G0 instanceof OtherLanguageModel) && w4.s(w4.U(), ((OtherLanguageModel) G0).identifier)) {
                return i10;
            }
        }
        return 0;
    }

    public void K() {
        this.f12609b.E0();
        this.f12609b.C0(C());
        this.f12608a.C1(D());
    }

    public void L() {
        this.f12609b.E0();
        this.f12609b.C0(C());
        this.f12608a.setLayoutManager(new LinearLayoutManager(this.f12620m, 1, false));
        this.f12608a.setAdapter(this.f12609b);
        this.f12609b.i0(D());
        this.f12609b.T();
        this.f12609b.notifyDataSetChanged();
        this.f12608a.C1(D());
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void finishProgressDialog(e0.i iVar) {
        to.c.d().u(iVar);
        Toast.makeText(getActivity(), iVar.f12463a, 0).show();
        try {
            this.f12608a.C1(D());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.CropDialogTheme);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.other_language_layout, viewGroup, false);
        F(inflate);
        if (this.f12620m != null) {
            inflate.findViewById(R.id.ocr_dialog_parent_layout).setBackgroundColor(q3.b(R.color.black));
        }
        L();
        this.f12609b.q0(new xg.h() { // from class: com.cv.docscanner.views.s
            @Override // xg.h
            public final boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
                boolean J;
                J = x.this.J(view, cVar, (OtherLanguageModel) lVar, i10);
                return J;
            }
        });
        this.f12609b.n0(new a());
        this.f12609b.n0(new b());
        this.f12614g.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.t
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x.this.lambda$onCreateView$1(view);
            }
        });
        this.f12615h.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x.this.lambda$onCreateView$2(view);
            }
        });
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        this.f12618k = dialog;
        if (dialog == null) {
            return;
        }
        dialog.getWindow().setLayout(-1, -1);
        this.f12618k.getWindow().setWindowAnimations(R.style.dialog_fade_animation);
        w4.x1(this.f12618k.getWindow(), -16777216);
        to.c.d().r(this);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        to.c.d().w(this);
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void showProgressDialog(e0.h hVar) {
        to.c.d().u(hVar);
        if (hVar == null) {
            return;
        }
        MaterialDialog P = new MaterialDialog.e(getContext()).S(R.string.downloading_file).k(hVar.f12461a).f(false).O(false, 100, true).L(R.string.cancel).K(new d()).P();
        this.f12619l = P;
        P.C(hVar.f12462b);
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void updateProgressDialog(e0.j jVar) {
        MaterialDialog materialDialog;
        to.c.d().u(jVar);
        if (jVar != null && this.f12618k != null && (materialDialog = this.f12619l) != null) {
            materialDialog.C(jVar.f12465b);
            this.f12619l.y(jVar.f12464a);
        }
    }

    public boolean w(List<com.cv.lufick.common.model.v> list, OtherLanguageModel otherLanguageModel) {
        for (com.cv.lufick.common.model.v vVar : list) {
            if (w4.s(vVar.a(), otherLanguageModel.identifier)) {
                return true;
            }
        }
        return false;
    }

    public void y(OtherLanguageModel otherLanguageModel) {
        try {
            com.cv.lufick.common.model.v j22 = CVDatabaseHandler.c2().j2(otherLanguageModel.identifier);
            File file = new File(j22.b());
            if (file.exists() && x1.e(file)) {
                file.delete();
            }
            CVDatabaseHandler.c2().o0(j22);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void z() {
        s7 s7Var = this.f12621n;
        if (s7Var != null) {
            s7Var.onSuccess(com.cv.lufick.common.helper.c.d().f().j("CURRENT_OCR_LANGUAGE", "English"));
        }
        Dialog dialog = this.f12618k;
        if (dialog != null) {
            dialog.dismiss();
            this.f12618k = null;
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void finishProgressDialog(e0.g gVar) {
        if (this.f12618k == null || this.f12619l == null) {
            return;
        }
        to.c.d().u(gVar);
        this.f12619l.C(100);
        this.f12619l.dismiss();
        this.f12619l = null;
        K();
    }
}
