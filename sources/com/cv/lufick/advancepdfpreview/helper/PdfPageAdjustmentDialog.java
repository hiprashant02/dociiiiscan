package com.cv.lufick.advancepdfpreview.helper;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.advancepdfpreview.helper.f5;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
/* loaded from: classes2.dex */
public class PdfPageAdjustmentDialog extends androidx.fragment.app.e implements bh.b {

    /* renamed from: a  reason: collision with root package name */
    AdvancePDFActivity f12659a;

    /* renamed from: b  reason: collision with root package name */
    RecyclerView f12660b;

    /* renamed from: c  reason: collision with root package name */
    IconicsImageView f12661c;

    /* renamed from: d  reason: collision with root package name */
    IconicsImageView f12662d;

    /* renamed from: e  reason: collision with root package name */
    IconicsImageView f12663e;

    /* renamed from: f  reason: collision with root package name */
    IconicsImageView f12664f;

    /* renamed from: g  reason: collision with root package name */
    View f12665g;

    /* renamed from: h  reason: collision with root package name */
    LinearLayout f12666h;

    /* renamed from: i  reason: collision with root package name */
    LinearLayout f12667i;

    /* renamed from: j  reason: collision with root package name */
    ProgressBar f12668j;

    /* renamed from: k  reason: collision with root package name */
    public ug.a<f5> f12669k;

    /* renamed from: l  reason: collision with root package name */
    bh.c f12670l;

    /* renamed from: m  reason: collision with root package name */
    androidx.recyclerview.widget.l f12671m;

    /* renamed from: n  reason: collision with root package name */
    com.cv.lufick.common.helper.n3 f12672n;

    /* renamed from: o  reason: collision with root package name */
    yg.a f12673o;

    /* renamed from: p  reason: collision with root package name */
    GridViewOption f12674p = GridViewOption.VIEW_2_X_2;

    /* renamed from: q  reason: collision with root package name */
    boolean f12675q = false;

    /* renamed from: r  reason: collision with root package name */
    private Dialog f12676r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public enum GridViewOption {
        VIEW_2_X_2(2),
        VIEW_3_X_3(3),
        VIEW_4_X_4(4);
        
        final int viewCount;

        GridViewOption(int i10) {
            this.viewCount = i10;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a extends xg.a {
        a() {
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof f5.a) {
                return ((f5.a) e0Var).f12798e;
            }
            return super.a(e0Var);
        }

        @Override // xg.a
        public void c(View view, int i10, sg.b bVar, sg.l lVar) {
            if (lVar instanceof f5) {
                ((f5) lVar).f12794c.f55134b = true;
                PdfPageAdjustmentDialog.this.f12669k.U(i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class b extends xg.a {
        b() {
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof f5.a) {
                return ((f5.a) e0Var).f12802i;
            }
            return super.a(e0Var);
        }

        @Override // xg.a
        public void c(View view, int i10, sg.b bVar, sg.l lVar) {
            if (lVar instanceof f5) {
                PdfPageAdjustmentDialog.this.U(i10, (f5) lVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class c extends xg.a {
        c() {
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof f5.a) {
                return ((f5.a) e0Var).f12799f;
            }
            return super.a(e0Var);
        }

        @Override // xg.a
        public void c(View view, int i10, sg.b bVar, sg.l lVar) {
            if (lVar instanceof f5) {
                y5.m mVar = ((f5) lVar).f12794c;
                mVar.f55135c = (mVar.f55135c + 90.0f) % 360.0f;
                PdfPageAdjustmentDialog.this.f12669k.U(i10);
            }
        }
    }

    /* loaded from: classes2.dex */
    class d extends Dialog {
        d(Context context, int i10) {
            super(context, i10);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            PdfPageAdjustmentDialog.this.D();
        }
    }

    private void C() {
        Dialog dialog = this.f12676r;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D() {
        V();
    }

    private AdvancePDFActivity E() {
        try {
            if (getActivity() != null) {
                return (AdvancePDFActivity) getActivity();
            }
            return null;
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    private void I(View view) {
        this.f12661c = (IconicsImageView) view.findViewById(R.id.close_icon);
        this.f12662d = (IconicsImageView) view.findViewById(R.id.ok_icon);
        this.f12663e = (IconicsImageView) view.findViewById(R.id.view_icon);
        this.f12664f = (IconicsImageView) view.findViewById(R.id.rotate_icon);
        this.f12666h = (LinearLayout) view.findViewById(R.id.view_layout);
        this.f12667i = (LinearLayout) view.findViewById(R.id.rotate_layout);
        this.f12665g = view.findViewById(R.id.right_divider_view);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.progress_bar);
        this.f12668j = progressBar;
        progressBar.setVisibility(0);
        this.f12663e.setVisibility(0);
        this.f12664f.setVisibility(0);
        this.f12662d.setVisibility(0);
        this.f12665g.setVisibility(0);
        this.f12660b = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f12669k = new ug.a<>();
        this.f12663e.setIcon(G());
        this.f12664f.setIcon(F());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(View view) {
        if (!this.f12675q) {
            Toast.makeText(this.f12659a, (int) R.string.please_wait_processing, 1).show();
            return;
        }
        for (f5 f5Var : this.f12669k.I0()) {
            y5.m mVar = f5Var.f12794c;
            mVar.f55135c = (mVar.f55135c + 90.0f) % 360.0f;
        }
        this.f12669k.T();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean K(View view, sg.c cVar, f5 f5Var, int i10) {
        h6.k.n(this.f12660b, this.f12671m, i10);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List L() {
        y5.j h10;
        ArrayList arrayList = new ArrayList();
        try {
            h10 = this.f12659a.f12633e.h();
        } catch (Throwable unused) {
        }
        if (h10 == null) {
            return arrayList;
        }
        File z10 = h10.z();
        com.lowagie.text.pdf.w2 w2Var = new com.lowagie.text.pdf.w2(z10.getPath());
        ArrayList<y5.m> m10 = h10.m();
        if (m10 != null && m10.size() == w2Var.C0()) {
            for (int i10 = 0; i10 < m10.size(); i10++) {
                y5.m mVar = m10.get(i10);
                arrayList.add(new f5(this.f12659a, new y5.m(mVar.f55133a, mVar.f55134b, mVar.f55135c), z10.getPath()));
            }
        } else {
            for (int i11 = 1; i11 <= w2Var.C0(); i11++) {
                arrayList.add(new f5(this.f12659a, new y5.m(i11, false, 0.0f), z10.getPath()));
            }
        }
        w2Var.close();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object M(m2.e eVar) {
        try {
            if (!eVar.m()) {
                this.f12669k.P0((List) eVar.j());
            } else {
                String h10 = o6.a.h(eVar.i());
                if (eVar.i() != null && eVar.i().getCause() != null) {
                    h10 = h10 + "\n" + eVar.i().getCause().getMessage();
                }
                Toast.makeText(this.f12659a, h10, 1).show();
            }
        } catch (Exception e10) {
            Toast.makeText(this.f12659a, o6.a.h(e10), 1).show();
        }
        this.f12668j.setVisibility(8);
        this.f12675q = true;
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N(f5 f5Var, int i10, DialogInterface dialogInterface, int i11) {
        f5Var.f12794c.f55134b = false;
        this.f12669k.U(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P(MaterialDialog materialDialog, DialogAction dialogAction) {
        C();
        materialDialog.dismiss();
    }

    private void Q() {
        this.f12669k.r0(new xg.k() { // from class: com.cv.lufick.advancepdfpreview.helper.e5
            @Override // xg.k
            public final boolean f(View view, sg.c cVar, sg.l lVar, int i10) {
                boolean K;
                K = PdfPageAdjustmentDialog.this.K(view, cVar, (f5) lVar, i10);
                return K;
            }
        });
    }

    private void R() {
        m2.e.d(new Callable() { // from class: com.cv.lufick.advancepdfpreview.helper.c5
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List L;
                L = PdfPageAdjustmentDialog.this.L();
                return L;
            }
        }).g(new m2.d() { // from class: com.cv.lufick.advancepdfpreview.helper.d5
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object M;
                M = PdfPageAdjustmentDialog.this.M(eVar);
                return M;
            }
        }, m2.e.f48664k);
    }

    private void S() {
        H();
        this.f12672n = new com.cv.lufick.common.helper.n3();
        yg.a aVar = (yg.a) this.f12669k.A(yg.a.class);
        this.f12673o = aVar;
        aVar.J(this.f12672n);
        Q();
    }

    private void T() {
        this.f12669k.y0(true);
        this.f12669k.z0(true);
        this.f12669k.p0(true);
        this.f12660b.setLayoutManager(new GridLayoutManager(this.f12659a, this.f12674p.viewCount));
        this.f12660b.setAdapter(this.f12669k);
        this.f12669k.n0(new a());
        this.f12669k.n0(new b());
        this.f12669k.n0(new c());
        R();
    }

    private void V() {
        new MaterialDialog.e(this.f12659a).S(R.string.confirm_exit).k(R.string.page_adjustment_change_discard_warning).L(R.string.exit).K(new MaterialDialog.k() { // from class: com.cv.lufick.advancepdfpreview.helper.z4
            @Override // com.afollestad.materialdialogs.MaterialDialog.k
            public final void a(MaterialDialog materialDialog, DialogAction dialogAction) {
                PdfPageAdjustmentDialog.this.P(materialDialog, dialogAction);
            }
        }).G(R.string.cancel).P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        D();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(View view) {
        if (!this.f12675q) {
            Toast.makeText(this.f12659a, (int) R.string.please_wait_processing, 1).show();
            return;
        }
        y5.j h10 = this.f12659a.f12633e.h();
        if (h10 == null) {
            Toast.makeText(this.f12659a, (int) R.string.open_pdf_first, 1).show();
            C();
            return;
        }
        ArrayList<y5.m> arrayList = new ArrayList<>();
        int size = this.f12669k.I0().size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(this.f12669k.G0(i10).f12794c);
        }
        h10.E(arrayList);
        this.f12659a.u(false);
        C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$2(View view) {
        if (!this.f12675q) {
            Toast.makeText(this.f12659a, (int) R.string.please_wait_processing, 1).show();
            return;
        }
        GridViewOption gridViewOption = this.f12674p;
        GridViewOption gridViewOption2 = GridViewOption.VIEW_2_X_2;
        if (gridViewOption == gridViewOption2) {
            this.f12674p = GridViewOption.VIEW_3_X_3;
        } else if (gridViewOption == GridViewOption.VIEW_3_X_3) {
            this.f12674p = GridViewOption.VIEW_4_X_4;
        } else {
            this.f12674p = gridViewOption2;
        }
        this.f12663e.setIcon(G());
        this.f12660b.setLayoutManager(new GridLayoutManager(this.f12659a, this.f12674p.viewCount));
        this.f12660b.setAdapter(this.f12669k);
    }

    dh.c F() {
        return new dh.c(this.f12659a, CommunityMaterial.Icon3.cmd_rotate_right).k(com.lufick.globalappsmodule.theme.b.f30222f);
    }

    dh.c G() {
        hh.a aVar;
        GridViewOption gridViewOption = this.f12674p;
        if (gridViewOption == GridViewOption.VIEW_2_X_2) {
            aVar = CommunityMaterial.Icon2.cmd_grid_large;
        } else if (gridViewOption == GridViewOption.VIEW_3_X_3) {
            aVar = CommunityMaterial.Icon2.cmd_grid;
        } else {
            aVar = CommunityMaterial.Icon.cmd_collage;
        }
        return new dh.c(this.f12659a, aVar).k(com.lufick.globalappsmodule.theme.b.f30222f);
    }

    public void H() {
        bh.c cVar = new bh.c(15, this);
        this.f12670l = cVar;
        androidx.recyclerview.widget.l lVar = new androidx.recyclerview.widget.l(cVar);
        this.f12671m = lVar;
        lVar.g(this.f12660b);
        this.f12670l.E(false);
    }

    void U(final int i10, final f5 f5Var) {
        new bb.b(this.f12659a).d(true).i("Do you want to restore this page?").t(R.string.warning).p(R.string.yes, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.a5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                PdfPageAdjustmentDialog.this.N(f5Var, i10, dialogInterface, i11);
            }
        }).k(R.string.f11023no, new DialogInterface.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.b5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i11) {
                PdfPageAdjustmentDialog.O(dialogInterface, i11);
            }
        }).w();
    }

    @Override // bh.b
    public void j(int i10, int i11) {
        this.f12669k.T();
    }

    @Override // bh.b
    public boolean l(int i10, int i11) {
        if (com.cv.lufick.common.helper.w4.h1(this.f12669k.getItemCount(), i10) || com.cv.lufick.common.helper.w4.h1(this.f12669k.getItemCount(), i11) || !(this.f12669k.G0(i10) instanceof f5) || !(this.f12669k.G0(i11) instanceof f5)) {
            return false;
        }
        ch.a.a(this.f12669k.K0(), i10, i11);
        return true;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i10 = this.f12674p.viewCount;
        if (this.f12669k != null) {
            if (configuration.orientation == 2) {
                i10 = h6.a.c(this.f12659a);
            }
            this.f12660b.setLayoutManager(new GridLayoutManager(this.f12659a, i10));
        }
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.CropDialogTheme);
    }

    @Override // androidx.fragment.app.e
    public Dialog onCreateDialog(Bundle bundle) {
        return new d(getActivity(), getTheme());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View inflate = layoutInflater.inflate(R.layout.pdf_page_adjustment_layout, viewGroup, false);
        this.f12659a = E();
        I(inflate);
        this.f12675q = false;
        if (this.f12659a == null) {
            try {
                dismiss();
                Toast.makeText(inflate.getContext(), com.cv.lufick.common.helper.q3.e(R.string.unable_to_process_request), 0).show();
                Dialog dialog = this.f12676r;
                if (dialog != null) {
                    dialog.dismiss();
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            o6.a.h(new Exception("Found empty data BatchPageAdjustmentActivity"));
            return inflate;
        }
        T();
        S();
        this.f12661c.setOnClickListener(new View.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.v4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PdfPageAdjustmentDialog.this.lambda$onCreateView$0(view);
            }
        });
        this.f12662d.setOnClickListener(new View.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.w4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PdfPageAdjustmentDialog.this.lambda$onCreateView$1(view);
            }
        });
        this.f12666h.setOnClickListener(new View.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.x4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PdfPageAdjustmentDialog.this.lambda$onCreateView$2(view);
            }
        });
        this.f12667i.setOnClickListener(new View.OnClickListener() { // from class: com.cv.lufick.advancepdfpreview.helper.y4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PdfPageAdjustmentDialog.this.J(view);
            }
        });
        return inflate;
    }

    @Override // androidx.fragment.app.e, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (this.f12676r != null && this.f12659a != null) {
            C();
            com.cv.lufick.common.helper.x3.a(this.f12659a);
        }
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        this.f12676r = dialog;
        if (dialog == null) {
            return;
        }
        dialog.getWindow().setLayout(-1, -1);
        this.f12676r.getWindow().setWindowAnimations(R.style.dialog_fade_animation);
        com.cv.lufick.common.helper.w4.x1(this.f12676r.getWindow(), -16777216);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void O(DialogInterface dialogInterface, int i10) {
    }
}
