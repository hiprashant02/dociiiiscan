package com.cv.docscanner.views;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.model.OLanguageAllData;
import com.cv.docscanner.model.OtherLanguageModel;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x1;
import com.google.android.material.button.MaterialButton;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.r0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.ThreadMode;
/* compiled from: OtherLanguageDialog.java */
/* loaded from: classes2.dex */
public class e0 extends Fragment implements o7.c {

    /* renamed from: l  reason: collision with root package name */
    public static TextView f12443l;

    /* renamed from: a  reason: collision with root package name */
    private o7.d f12444a;

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f12445b;

    /* renamed from: c  reason: collision with root package name */
    public tg.a<OtherLanguageModel> f12446c;

    /* renamed from: d  reason: collision with root package name */
    public sg.b<OtherLanguageModel> f12447d;

    /* renamed from: e  reason: collision with root package name */
    u4 f12448e;

    /* renamed from: f  reason: collision with root package name */
    public MaterialDialog f12449f;

    /* renamed from: g  reason: collision with root package name */
    k5.a f12450g;

    /* renamed from: h  reason: collision with root package name */
    MaterialButton f12451h;

    /* renamed from: i  reason: collision with root package name */
    MaterialButton f12452i;

    /* renamed from: j  reason: collision with root package name */
    String f12453j = "";

    /* renamed from: k  reason: collision with root package name */
    String f12454k = "";

    /* compiled from: OtherLanguageDialog.java */
    /* loaded from: classes2.dex */
    class a extends xg.a<OtherLanguageModel> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: OtherLanguageDialog.java */
        /* renamed from: com.cv.docscanner.views.e0$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0277a implements f {
            C0277a() {
            }

            @Override // com.cv.docscanner.views.e0.f
            public void a() {
                e0.f12443l.setText(e0.D());
                e0.this.L();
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
                e0.this.f12450g = new k5.a();
                e0 e0Var = e0.this;
                e0Var.f12450g.f(e0Var.getActivity(), otherLanguageModel.identifier, otherLanguageModel.oName, new C0277a());
                return;
            }
            Toast.makeText(e0.this.getActivity(), q3.e(R.string.no_network), 0).show();
        }
    }

    /* compiled from: OtherLanguageDialog.java */
    /* loaded from: classes2.dex */
    class c extends xg.a<OtherLanguageModel> {
        c() {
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
            e0 e0Var = e0.this;
            e0Var.y(otherLanguageModel, e0Var.getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OtherLanguageDialog.java */
    /* loaded from: classes2.dex */
    public class d implements DialogInterface.OnClickListener {
        d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i10) {
            dialogInterface.dismiss();
        }
    }

    /* compiled from: OtherLanguageDialog.java */
    /* loaded from: classes2.dex */
    class e implements MaterialDialog.k {
        e() {
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            k5.a aVar = e0.this.f12450g;
            if (aVar != null) {
                aVar.e(true);
            }
        }
    }

    /* compiled from: OtherLanguageDialog.java */
    /* loaded from: classes2.dex */
    public interface f {
        void a();
    }

    /* compiled from: OtherLanguageDialog.java */
    /* loaded from: classes2.dex */
    public static class g {
    }

    /* compiled from: OtherLanguageDialog.java */
    /* loaded from: classes2.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        public int f12461a;

        /* renamed from: b  reason: collision with root package name */
        public int f12462b;

        public h(int i10, int i11) {
            this.f12461a = i10;
            this.f12462b = i11;
        }
    }

    /* compiled from: OtherLanguageDialog.java */
    /* loaded from: classes2.dex */
    public static class i {

        /* renamed from: a  reason: collision with root package name */
        public String f12463a;

        public i(String str) {
            this.f12463a = str;
        }
    }

    /* compiled from: OtherLanguageDialog.java */
    /* loaded from: classes2.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        public int f12464a;

        /* renamed from: b  reason: collision with root package name */
        public int f12465b;

        public j(int i10, int i11) {
            this.f12464a = i10;
            this.f12465b = i11;
        }
    }

    public static String D() {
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

    private void E(View view) {
        Toolbar toolbar = (Toolbar) view.findViewById(R.id.toolbar);
        toolbar.setTitle(R.string.available_language_list);
        toolbar.setNavigationIcon(k2.h(CommunityMaterial.Icon.cmd_arrow_left).D(8));
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                e0.this.G(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F(OtherLanguageModel otherLanguageModel, String str, DialogInterface dialogInterface, int i10) {
        OtherLanguageModel G;
        if (TextUtils.equals(otherLanguageModel.oName, str)) {
            try {
                z(otherLanguageModel);
                this.f12448e.o("CURRENT_OCR_LANGUAGE", "English");
                if (this.f12447d.getItemCount() > 0 && (this.f12447d.G(0) instanceof OtherLanguageModel) && (G = this.f12447d.G(0)) != null) {
                    this.f12453j = G.identifier;
                    this.f12454k = G.oName;
                }
                L();
                f12443l.setText(D());
                return;
            } catch (Exception e10) {
                o6.a.h(e10);
                return;
            }
        }
        z(otherLanguageModel);
        L();
        f12443l.setText(D());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G(View view) {
        o7.d dVar = this.f12444a;
        if (dVar != null) {
            dVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean H(View view, sg.c cVar, OtherLanguageModel otherLanguageModel, int i10) {
        if (otherLanguageModel.downloadedMode) {
            this.f12453j = otherLanguageModel.identifier;
            this.f12454k = otherLanguageModel.oName;
            this.f12447d.U(i10);
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        int C = C();
        this.f12447d.i0(C);
        this.f12445b.C1(C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J(View view) {
        if (!TextUtils.isEmpty(this.f12453j) && !TextUtils.isEmpty(this.f12454k)) {
            this.f12448e.o("CURRENT_OCR_MODE", this.f12453j);
            this.f12448e.o("CURRENT_OCR_LANGUAGE", this.f12454k);
        }
        o(this.f12444a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K(View view) {
        o7.d dVar = this.f12444a;
        if (dVar != null) {
            dVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(final OtherLanguageModel otherLanguageModel, Context context) {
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
            bVar.k(R.string.delete, new DialogInterface.OnClickListener() { // from class: com.cv.docscanner.views.c0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    e0.this.F(otherLanguageModel, i10, dialogInterface, i11);
                }
            });
            bVar.m(R.string.cancel, new d());
            bVar.a().show();
        } catch (Exception unused) {
            Toast.makeText(context, q3.e(R.string.unable_to_process_request), 0).show();
        }
    }

    public ArrayList<OtherLanguageModel> B() {
        String i10 = this.f12448e.i("CURRENT_OCR_LANGUAGE");
        List<com.cv.lufick.common.model.v> y12 = CVDatabaseHandler.c2().y1();
        ArrayList<OtherLanguageModel> allOLData = OLanguageAllData.getAllOLData();
        Iterator<OtherLanguageModel> it2 = allOLData.iterator();
        while (it2.hasNext()) {
            OtherLanguageModel next = it2.next();
            if (x(y12, next)) {
                next.downloadedMode = true;
                next.isDeleteEnable = true;
            }
            if (TextUtils.equals(next.oName, i10)) {
                next.withSetSelected(true);
            }
        }
        return allOLData;
    }

    int C() {
        for (int i10 = 0; i10 < this.f12446c.l().size(); i10++) {
            OtherLanguageModel m10 = this.f12446c.m(i10);
            if ((m10 instanceof OtherLanguageModel) && w4.s(w4.U(), m10.identifier)) {
                return i10;
            }
        }
        return 0;
    }

    public void L() {
        Parcelable m02 = r0.m0(this.f12445b);
        this.f12446c.clear();
        this.f12446c.r(B());
        r0.y1(this.f12445b, m02);
    }

    @Override // o7.c
    public boolean b(o7.d dVar) {
        if (dVar != null) {
            try {
                this.f12444a.d();
                return false;
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }

    @Override // o7.c
    public void d(o7.d dVar) {
        this.f12444a = dVar;
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void finishProgressDialog(i iVar) {
        to.c.d().u(iVar);
        Toast.makeText(getActivity(), iVar.f12463a, 0).show();
    }

    @Override // o7.c
    public boolean h(MenuItem menuItem, o7.d dVar) {
        return false;
    }

    @Override // o7.c
    public boolean o(o7.d dVar) {
        try {
            to.c.d().m(new com.cv.lufick.common.misc.g0());
            if (dVar != null) {
                this.f12444a.d();
                return true;
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.other_language_layout, viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        to.c.d().r(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        to.c.d().w(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) getView().findViewById(R.id.other_language_list);
        this.f12445b = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        this.f12451h = (MaterialButton) getView().findViewById(R.id.ok_btn);
        this.f12452i = (MaterialButton) getView().findViewById(R.id.cancel_btn);
        TextView textView = (TextView) getView().findViewById(R.id.language_size);
        f12443l = textView;
        textView.setText(D());
        E(getView());
        this.f12448e = new u4(getContext());
        tg.a<OtherLanguageModel> aVar = new tg.a<>();
        this.f12446c = aVar;
        this.f12447d = sg.b.l0(aVar);
        this.f12446c.r(B());
        this.f12445b.setAdapter(this.f12447d);
        this.f12447d.y0(true);
        this.f12447d.z0(true);
        this.f12447d.q0(new xg.h() { // from class: com.cv.docscanner.views.y
            @Override // xg.h
            public final boolean k(View view2, sg.c cVar, sg.l lVar, int i10) {
                boolean H;
                H = e0.this.H(view2, cVar, (OtherLanguageModel) lVar, i10);
                return H;
            }
        });
        this.f12447d.n0(new a());
        this.f12445b.post(new Runnable() { // from class: com.cv.docscanner.views.z
            @Override // java.lang.Runnable
            public final void run() {
                e0.this.I();
            }
        });
        this.f12447d.n0(new b());
        this.f12447d.n0(new c());
        this.f12451h.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                e0.this.J(view2);
            }
        });
        this.f12452i.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.views.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                e0.this.K(view2);
            }
        });
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void showProgressDialog(h hVar) {
        if (hVar == null) {
            return;
        }
        MaterialDialog P = new MaterialDialog.e(getContext()).S(R.string.downloading_file).k(hVar.f12461a).f(false).O(false, 100, true).L(R.string.cancel).K(new e()).P();
        this.f12449f = P;
        P.C(hVar.f12462b);
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void updateProgressDialog(j jVar) {
        MaterialDialog materialDialog;
        if (jVar != null && (materialDialog = this.f12449f) != null) {
            materialDialog.C(jVar.f12465b);
            this.f12449f.y(jVar.f12464a);
        }
    }

    public boolean x(List<com.cv.lufick.common.model.v> list, OtherLanguageModel otherLanguageModel) {
        for (com.cv.lufick.common.model.v vVar : list) {
            if (w4.s(vVar.a(), otherLanguageModel.identifier)) {
                return true;
            }
        }
        return false;
    }

    public void z(OtherLanguageModel otherLanguageModel) {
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

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void finishProgressDialog(g gVar) {
        if (this.f12449f == null) {
            return;
        }
        to.c.d().u(gVar);
        this.f12449f.C(100);
        this.f12449f.dismiss();
        this.f12449f = null;
        L();
    }

    /* compiled from: OtherLanguageDialog.java */
    /* loaded from: classes2.dex */
    class b extends xg.a<OtherLanguageModel> {
        b() {
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof OtherLanguageModel.ViewHolder) {
                return ((OtherLanguageModel.ViewHolder) e0Var).radioButton;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: d */
        public void c(View view, int i10, sg.b<OtherLanguageModel> bVar, OtherLanguageModel otherLanguageModel) {
        }
    }
}
