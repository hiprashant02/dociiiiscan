package com.cv.docscanner.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.e;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.cv.docscanner.R;
import com.cv.docscanner.model.BatchPageAdjustmentViewModel;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.n3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.y0;
import com.cv.lufick.common.model.p;
import com.mikepenz.iconics.view.IconicsImageView;
import g5.q7;
import h6.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r4.m;
/* loaded from: classes.dex */
public class BatchPageAdjustmentActivity extends e implements bh.b {

    /* renamed from: a */
    NewBatchEditorActivity f11113a;

    /* renamed from: b */
    RecyclerView f11114b;

    /* renamed from: c */
    IconicsImageView f11115c;

    /* renamed from: d */
    public ug.a<com.mikepenz.fastadapter.items.a> f11116d;

    /* renamed from: e */
    bh.c f11117e;

    /* renamed from: f */
    l f11118f;

    /* renamed from: g */
    n3 f11119g;

    /* renamed from: h */
    yg.a f11120h;

    /* renamed from: i */
    private Dialog f11121i;

    /* renamed from: j */
    boolean f11122j = false;

    /* loaded from: classes.dex */
    class a extends Dialog {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, int i10) {
            super(context, i10);
            BatchPageAdjustmentActivity.this = r1;
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            BatchPageAdjustmentActivity.this.t();
        }
    }

    private void B() {
        this.f11116d.r0(new m(this));
    }

    private void C() {
        x();
        this.f11119g = new n3();
        yg.a aVar = (yg.a) this.f11116d.A(yg.a.class);
        this.f11120h = aVar;
        aVar.J(this.f11119g);
        B();
    }

    private void D() {
        this.f11116d.y0(true);
        this.f11116d.C0(u());
        this.f11116d.z0(true);
        this.f11116d.p0(true);
        RecyclerView recyclerView = this.f11114b;
        NewBatchEditorActivity newBatchEditorActivity = this.f11113a;
        recyclerView.setLayoutManager(new GridLayoutManager(newBatchEditorActivity, h6.a.c(newBatchEditorActivity)));
        this.f11114b.setAdapter(this.f11116d);
    }

    public /* synthetic */ void lambda$onCreateView$0(View view) {
        t();
    }

    public void t() {
        if (this.f11122j) {
            this.f11113a.D0(v(this.f11116d.I0()));
            this.f11122j = false;
        }
        to.c.d().p(new y0());
        Dialog dialog = this.f11121i;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    private List<com.mikepenz.fastadapter.items.a> u() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<q7> it2 = this.f11113a.f11269o.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new BatchPageAdjustmentViewModel(it2.next()));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public static ArrayList<p> v(List<com.mikepenz.fastadapter.items.a> list) {
        ArrayList<p> arrayList = new ArrayList<>();
        for (com.mikepenz.fastadapter.items.a aVar : list) {
            if (aVar instanceof BatchPageAdjustmentViewModel) {
                arrayList.add(((BatchPageAdjustmentViewModel) aVar).newBatchEditModal.f43344c);
            }
        }
        return arrayList;
    }

    private NewBatchEditorActivity w() {
        try {
            if (getActivity() != null) {
                return (NewBatchEditorActivity) getActivity();
            }
            return null;
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    private void y(View view) {
        this.f11115c = (IconicsImageView) view.findViewById(R.id.close_icon);
        this.f11114b = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.f11116d = new ug.a<>();
    }

    public /* synthetic */ boolean z(View view, sg.c cVar, com.mikepenz.fastadapter.items.a aVar, int i10) {
        this.f11122j = true;
        k.n(this.f11114b, this.f11118f, i10);
        return false;
    }

    @Override // bh.b
    public void j(int i10, int i11) {
        ArrayList<p> v10 = v(this.f11116d.I0());
        CVDatabaseHandler.c2().j3(v10);
        CVDatabaseHandler.c2().R0(v10.get(0).z(), "manual_sorting");
        this.f11116d.T();
    }

    @Override // bh.b
    public boolean l(int i10, int i11) {
        if (w4.h1(this.f11116d.getItemCount(), i10) || w4.h1(this.f11116d.getItemCount(), i11) || !(this.f11116d.G0(i10) instanceof BatchPageAdjustmentViewModel) || !(this.f11116d.G0(i11) instanceof BatchPageAdjustmentViewModel)) {
            return false;
        }
        ch.a.a(this.f11116d.K0(), i10, i11);
        return true;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.f11122j) {
            this.f11113a.D0(v(this.f11116d.I0()));
        }
        ug.a<com.mikepenz.fastadapter.items.a> aVar = this.f11116d;
        if (aVar != null) {
            aVar.E0();
        }
        this.f11116d.C0(u());
        RecyclerView recyclerView = this.f11114b;
        NewBatchEditorActivity newBatchEditorActivity = this.f11113a;
        recyclerView.setLayoutManager(new GridLayoutManager(newBatchEditorActivity, h6.a.c(newBatchEditorActivity)));
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.CropDialogTheme);
    }

    @Override // androidx.fragment.app.e
    public Dialog onCreateDialog(Bundle bundle) {
        return new a(getActivity(), getTheme());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View inflate = layoutInflater.inflate(R.layout.activity_batch_page_adjustment, viewGroup, false);
        this.f11113a = w();
        y(inflate);
        if (this.f11113a == null) {
            try {
                dismiss();
                Toast.makeText(inflate.getContext(), q3.e(R.string.unable_to_process_request), 0).show();
                Dialog dialog = this.f11121i;
                if (dialog != null) {
                    dialog.dismiss();
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            o6.a.h(new Exception("Found empty data BatchPageAdjustmentActivity"));
            return inflate;
        }
        D();
        C();
        this.f11115c.setOnClickListener(new r4.l(this));
        return inflate;
    }

    @Override // androidx.fragment.app.e, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (this.f11121i != null && this.f11113a != null) {
            t();
        }
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        this.f11121i = dialog;
        if (dialog == null) {
            return;
        }
        dialog.getWindow().setLayout(-1, -1);
        this.f11121i.getWindow().setWindowAnimations(R.style.dialog_fade_animation);
        w4.x1(this.f11121i.getWindow(), -16777216);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    public void x() {
        bh.c cVar = new bh.c(15, this);
        this.f11117e = cVar;
        l lVar = new l(cVar);
        this.f11118f = lVar;
        lVar.g(this.f11114b);
        this.f11117e.E(false);
    }
}
