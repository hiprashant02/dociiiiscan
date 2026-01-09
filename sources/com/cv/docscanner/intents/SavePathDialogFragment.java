package com.cv.docscanner.intents;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.e;
import androidx.fragment.app.j;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.R;
import com.cv.docscanner.common.SearchManager;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.m3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.z;
import com.cv.lufick.common.model.q;
import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.r0;
import h5.i;
import h5.k;
import h5.m;
import h5.n;
import h5.o;
import h6.f;
import h6.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import n5.p;
import sg.l;
/* loaded from: classes2.dex */
public class SavePathDialogFragment extends e {
    private boolean B;

    /* renamed from: a */
    private ug.a f12187a;

    /* renamed from: b */
    private View f12188b;

    /* renamed from: c */
    private View f12189c;

    /* renamed from: d */
    private TextView f12190d;

    /* renamed from: e */
    private SearchView f12191e;

    /* renamed from: f */
    private RecyclerView f12192f;

    /* renamed from: g */
    private h6.a f12193g;

    /* renamed from: j */
    private Activity f12196j;

    /* renamed from: k */
    private View f12197k;

    /* renamed from: l */
    private Toolbar f12198l;

    /* renamed from: n */
    private h5.e f12200n;

    /* renamed from: o */
    private Dialog f12201o;

    /* renamed from: p */
    private SearchManager f12202p;

    /* renamed from: q */
    private TextView f12203q;

    /* renamed from: x */
    private LinearLayout f12210x;

    /* renamed from: h */
    private HashMap<Long, Parcelable> f12194h = new HashMap<>();

    /* renamed from: i */
    private long f12195i = 0;

    /* renamed from: m */
    private boolean f12199m = true;

    /* renamed from: r */
    private boolean f12204r = false;

    /* renamed from: s */
    private boolean f12205s = false;

    /* renamed from: t */
    private Action f12206t = Action.FOR_DOC_SCANNER;

    /* renamed from: u */
    private String f12207u = "";

    /* renamed from: v */
    private String f12208v = "";

    /* renamed from: w */
    private String f12209w = "";

    /* renamed from: y */
    private String f12211y = q3.e(R.string.import_here);

    /* renamed from: z */
    private EnableDocs f12212z = EnableDocs.ALL_DOC_ENABLE;
    private String A = "";

    /* loaded from: classes2.dex */
    public enum Action {
        FOR_PDF_EDITOR,
        FOR_DOC_SCANNER
    }

    /* loaded from: classes2.dex */
    public enum EnableDocs {
        ALL_DOC_ENABLE,
        IMAGE_AND_PDF_ENABLE,
        ONLY_IMAGE_ENABLE
    }

    /* loaded from: classes2.dex */
    class a extends xg.a {
        a() {
            SavePathDialogFragment.this = r1;
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof f.b) {
                return ((f.b) e0Var).f44247o;
            }
            if (e0Var instanceof h.b) {
                return ((h.b) e0Var).f44263n;
            }
            return null;
        }

        @Override // xg.a
        public void c(View view, int i10, sg.b bVar, l lVar) {
            if ((lVar instanceof q) && ((q) lVar).f13963p && !TextUtils.isEmpty(SavePathDialogFragment.this.A)) {
                Toast.makeText(SavePathDialogFragment.this.f12196j, SavePathDialogFragment.this.A, 0).show();
            }
        }
    }

    /* loaded from: classes2.dex */
    class c extends Dialog {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context, int i10) {
            super(context, i10);
            SavePathDialogFragment.this = r1;
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            SavePathDialogFragment.this.K();
        }
    }

    private void H(long j10) {
        h5.e eVar = this.f12200n;
        if (eVar != null) {
            eVar.B(j10, this.f12204r, this.f12205s, this.B);
        }
        M();
    }

    private void J() {
        try {
            if (getDialog() != null && getDialog().getWindow() != null) {
                getDialog().getWindow().setStatusBarColor(androidx.core.content.b.getColor(com.cv.lufick.common.helper.c.d(), 17170445));
                getDialog().getWindow().setBackgroundDrawable(com.cv.lufick.common.helper.c.d().getDrawable(R.drawable.pdf_editor_toolbar_bg));
            }
        } catch (Throwable unused) {
        }
    }

    public void K() {
        if (I()) {
            com.cv.lufick.common.model.e F1 = CVDatabaseHandler.c2().F1(this.f12195i);
            if (F1 != null) {
                c0(F1.o(), false);
                return;
            }
            return;
        }
        n0();
    }

    public void L(String str, String str2) {
        com.cv.lufick.common.model.e eVar = new com.cv.lufick.common.model.e();
        eVar.B(w4.L0());
        eVar.H(this.f12195i);
        eVar.G(str.substring(0, 1).toUpperCase() + str.substring(1));
        eVar.A(str2);
        eVar.C(w4.T());
        eVar.E(0);
        CVDatabaseHandler.c2().b(eVar);
        c0(this.f12195i, false);
    }

    private void N(q qVar) {
        M();
        h5.e eVar = this.f12200n;
        if (eVar != null) {
            eVar.r(qVar, this.f12204r, this.f12205s, this.B);
        }
    }

    private void P() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (arguments.containsKey("ACTION")) {
                this.f12206t = Action.valueOf(arguments.getString("ACTION"));
            }
            if (arguments.containsKey("ENABLE_DOCS")) {
                this.f12212z = EnableDocs.valueOf(arguments.getString("ENABLE_DOCS"));
            }
            if (arguments.containsKey("TOOL_BAR_TITLE")) {
                this.f12207u = arguments.getString("TOOL_BAR_TITLE", "");
            }
            if (arguments.containsKey("TOOL_BAR_SUB_TITLE")) {
                this.f12208v = arguments.getString("TOOL_BAR_SUB_TITLE", "");
            }
            if (arguments.containsKey("CONFIRMATION_DIALOG_MSG")) {
                this.f12209w = arguments.getString("CONFIRMATION_DIALOG_MSG", "");
            }
            if (arguments.containsKey("CONFIRM_BTN_TEXT")) {
                this.f12211y = arguments.getString("CONFIRM_BTN_TEXT", q3.e(R.string.import_here));
            }
            if (arguments.containsKey("DISABLED_CLICK_MSG")) {
                this.A = arguments.getString("DISABLED_CLICK_MSG", "");
            }
            this.f12199m = arguments.getBoolean("OPEN_FOR_IMPORT", true);
            this.f12204r = arguments.getBoolean("SAVE_MULTIPLE_FLAG", false);
            this.f12205s = arguments.getBoolean("SAVE_AS_PDF", false);
            this.B = arguments.getBoolean("OPEN_BATCH_EDITOR", false);
        }
    }

    private void Q() {
        if (this.f12187a.getItemCount() > 0) {
            this.f12197k.setVisibility(8);
        } else {
            this.f12197k.setVisibility(0);
        }
    }

    private void R(View view) {
        j activity = getActivity();
        this.f12196j = activity;
        this.f12200n = (h5.e) activity;
        this.f12198l = (Toolbar) view.findViewById(R.id.toolbar);
        this.f12188b = view.findViewById(R.id.create_folder);
        this.f12189c = view.findViewById(R.id.move_here);
        this.f12197k = view.findViewById(R.id.empty_view);
        this.f12190d = (TextView) view.findViewById(R.id.move_here_text_view);
        this.f12192f = (RecyclerView) view.findViewById(R.id.folder_recycler_view);
        this.f12190d.setText(this.f12211y);
        this.f12192f.setLayoutManager(new LinearLayoutManager(this.f12196j));
        this.f12192f.setItemAnimator(new g());
        this.f12203q = (TextView) view.findViewById(R.id.search_not_found_txt);
        this.f12210x = (LinearLayout) view.findViewById(R.id.search_not_found_layout);
    }

    public /* synthetic */ void S(l lVar, boolean z10) {
        this.f12202p.f();
        c0(((com.cv.lufick.common.model.e) lVar).i(), true);
    }

    public /* synthetic */ void T(q qVar, boolean z10) {
        if (this.f12199m) {
            o0(qVar);
        } else {
            N(qVar);
        }
    }

    public /* synthetic */ boolean U(View view, sg.c cVar, l lVar, int i10) {
        if (lVar instanceof com.cv.lufick.common.model.e) {
            com.cv.lufick.common.model.e eVar = (com.cv.lufick.common.model.e) lVar;
            if (m3.i(eVar)) {
                p.E(this.f12196j, eVar, new h5.l(this, lVar));
            } else {
                this.f12202p.f();
                c0(eVar.i(), true);
            }
        } else if (lVar instanceof q) {
            q qVar = (q) lVar;
            if (qVar.f13963p) {
                return false;
            }
            if (m3.i(qVar)) {
                p.E(this.f12196j, qVar, new m(this, qVar));
            } else if (this.f12199m) {
                o0(qVar);
            } else {
                N(qVar);
            }
        }
        return false;
    }

    public /* synthetic */ void V(View view) {
        H(this.f12195i);
    }

    public /* synthetic */ void W(View view) {
        if (!this.f12191e.isIconified()) {
            this.f12191e.setQuery("", false);
            this.f12191e.setIconified(true);
        }
        new z(this.f12196j, this.f12195i, new n(this)).F(q3.e(R.string.name)).H();
    }

    public /* synthetic */ void X(View view) {
        K();
    }

    public /* synthetic */ void Y(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
        M();
        h5.e eVar = this.f12200n;
        if (eVar != null) {
            eVar.onCancel();
        }
    }

    public /* synthetic */ void a0(q qVar, MaterialDialog materialDialog, DialogAction dialogAction) {
        N(qVar);
    }

    private ArrayList<com.cv.lufick.common.model.e> h0(ArrayList<com.cv.lufick.common.model.e> arrayList) {
        ArrayList<com.cv.lufick.common.model.e> arrayList2 = new ArrayList<>();
        Iterator<com.cv.lufick.common.model.e> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            com.cv.lufick.common.model.e next = it2.next();
            next.f13834l = true;
            next.f13836n = true;
            arrayList2.add(next);
        }
        return arrayList2;
    }

    private void k0() {
        ug.a aVar = new ug.a();
        this.f12187a = aVar;
        aVar.y0(true);
        this.f12192f.setAdapter(this.f12187a);
        this.f12187a.z0(false);
        h6.a aVar2 = new h6.a(this.f12187a, this.f12192f, this.f12196j, null);
        this.f12193g = aVar2;
        aVar2.l();
        c0(this.f12195i, false);
    }

    private void l0() {
        this.f12198l.x(R.menu.save_dialog_menu);
        Menu menu = this.f12198l.getMenu();
        MenuItem findItem = menu.findItem(R.id.search_section);
        findItem.setIcon(k2.i(CommunityMaterial.Icon3.cmd_magnify).k(com.lufick.globalappsmodule.theme.b.f30223g));
        this.f12191e = (SearchView) findItem.getActionView();
        this.f12202p = new SearchManager((com.cv.lufick.common.activity.b) this.f12196j, this.f12210x, menu, this.f12187a, new b(), false);
    }

    private void m0(View view) {
        try {
            if (this.f12206t == Action.FOR_PDF_EDITOR) {
                view.findViewById(R.id.move_bucket_bottom_layout).setVisibility(8);
                this.f12198l.setTitle(this.f12207u);
                if (!this.f12208v.trim().isEmpty()) {
                    this.f12198l.setSubtitle(this.f12208v);
                }
                try {
                    this.f12198l.setBackgroundResource(R.drawable.pdf_editor_toolbar_bg);
                    J();
                } catch (Throwable unused) {
                }
            } else {
                this.f12198l.setTitle(R.string.select_a_target_Folder);
                if (!this.f12199m) {
                    this.f12198l.setSubtitle(R.string.select_document_for_compress);
                    view.findViewById(R.id.move_bucket_bottom_layout).setVisibility(8);
                } else {
                    view.findViewById(R.id.move_bucket_bottom_layout).setVisibility(0);
                }
            }
            this.f12198l.setNavigationIcon(k2.j(CommunityMaterial.Icon.cmd_close));
            this.f12198l.setNavigationOnClickListener(new o(this));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    private void n0() {
        Activity activity = this.f12196j;
        if (activity != null && activity.isDestroyed()) {
            return;
        }
        new bb.b(this.f12196j).i(q3.e(R.string.are_you_sure_you_want_to_exit_target_directory_dialog)).p(R.string.yes, new h5.j(this)).k(R.string.f11023no, new k()).d(false).w();
    }

    private void o0(q qVar) {
        String e10 = q3.e(R.string.are_you_sure_want_to_save_into);
        if (this.f12206t == Action.FOR_PDF_EDITOR && !this.f12209w.trim().isEmpty()) {
            e10 = this.f12209w;
        }
        if (this.f12205s && qVar.n() != DocumentSubTypeEnum.PDF) {
            e10 = q3.e(R.string.orig_pdf_convert_to_img_pdf);
        }
        MaterialDialog.e eVar = new MaterialDialog.e(this.f12196j);
        eVar.m(e10 + TokenAuthenticationScheme.SCHEME_DELIMITER + qVar.D() + MsalUtils.QUERY_STRING_SYMBOL).f(false).M(q3.e(R.string.yes)).K(new h5.p(this, qVar)).F(q3.e(R.string.f11023no)).I(new h5.g()).P();
    }

    private void p0() {
        if (this.f12195i == 0) {
            if (this.f12206t == Action.FOR_PDF_EDITOR) {
                if (!this.f12208v.trim().isEmpty()) {
                    this.f12198l.setSubtitle(this.f12208v);
                }
            } else if (this.f12199m) {
                this.f12198l.setSubtitle(R.string.select_a_target_Folder);
            } else {
                this.f12198l.setSubtitle(R.string.select_document_for_compress);
            }
            k2.v(this.f12198l, CommunityMaterial.Icon.cmd_close);
            return;
        }
        com.cv.lufick.common.model.e F1 = CVDatabaseHandler.c2().F1(this.f12195i);
        if (F1 != null) {
            this.f12198l.setSubtitle(F1.n());
        }
        k2.v(this.f12198l, CommunityMaterial.Icon.cmd_arrow_left);
    }

    public boolean I() {
        if (this.f12195i == 0) {
            return false;
        }
        return true;
    }

    public void M() {
        Dialog dialog = this.f12201o;
        if (dialog != null) {
            dialog.dismiss();
            this.f12201o = null;
        }
    }

    ArrayList<com.cv.lufick.common.model.p> O(q qVar) {
        return CVDatabaseHandler.c2().s1(qVar.A());
    }

    public void c0(long j10, boolean z10) {
        j0(this.f12195i);
        this.f12187a.E0();
        this.f12187a.t();
        n6.a aVar = new n6.a(j10, 0);
        ViewLayout viewLayout = ViewLayout.LIST_VIEW_COMPACT;
        aVar.f49104c = viewLayout;
        ArrayList<com.cv.lufick.common.model.e> h02 = h0(CVDatabaseHandler.c2().T0(aVar));
        if (h02.size() > 0) {
            this.f12187a.D0(new com.cv.docscanner.common.h(null, "Folders", h02.size(), true).withSelectable(false).withEnabled(false));
        }
        this.f12187a.C0(h02);
        n6.c a10 = new n6.c(j10, 0).a(true);
        a10.f49111f = viewLayout;
        a10.f49108c = false;
        ArrayList<q> t12 = CVDatabaseHandler.c2().t1(a10);
        if (this.f12206t == Action.FOR_PDF_EDITOR) {
            d0(t12);
        }
        if (this.f12212z == EnableDocs.ONLY_IMAGE_ENABLE) {
            f0(t12);
        }
        if (this.f12212z == EnableDocs.IMAGE_AND_PDF_ENABLE) {
            e0(t12);
        }
        if (t12.size() > 0) {
            this.f12187a.D0(new com.cv.docscanner.common.h(null, "Documents", t12.size(), false).withSelectable(false).withEnabled(false));
        }
        this.f12187a.C0(t12);
        this.f12195i = j10;
        i0(j10, z10);
        Q();
        p0();
    }

    void d0(ArrayList<q> arrayList) {
        Iterator<q> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            q next = it2.next();
            DocumentCategoryEnum m10 = next.m();
            DocumentCategoryEnum documentCategoryEnum = DocumentCategoryEnum.SCANNED_DOCUMENT_CATEGORY;
            if ((m10 == documentCategoryEnum && O(next).isEmpty()) || (next.m() != documentCategoryEnum && next.n() != DocumentSubTypeEnum.PDF)) {
                next.f13963p = true;
            }
        }
    }

    public void e0(ArrayList<q> arrayList) {
        Iterator<q> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            q next = it2.next();
            if (next.m() == DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY && next.n() != DocumentSubTypeEnum.PDF) {
                next.f13963p = true;
            }
        }
    }

    void f0(ArrayList<q> arrayList) {
        Iterator<q> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            q next = it2.next();
            if (next.m() == DocumentCategoryEnum.FILE_DOCUMENT_CATEGORY) {
                next.f13963p = true;
            }
        }
    }

    public void g0() {
        if (this.f12192f == null) {
            return;
        }
        SearchManager searchManager = this.f12202p;
        if (searchManager != null && searchManager.i()) {
            this.f12202p.n();
            SearchManager searchManager2 = this.f12202p;
            searchManager2.r(searchManager2.g().trim(), false);
            return;
        }
        c0(this.f12195i, false);
    }

    public void i0(long j10, boolean z10) {
        try {
            if (this.f12194h.get(Long.valueOf(j10)) != null && !z10) {
                r0.y1(this.f12192f, this.f12194h.get(Long.valueOf(j10)));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void j0(long j10) {
        try {
            this.f12194h.put(Long.valueOf(j10), r0.m0(this.f12192f));
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.CropDialogTheme);
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.e
    public Dialog onCreateDialog(Bundle bundle) {
        return new c(getActivity(), getTheme());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        View inflate = layoutInflater.inflate(R.layout.activity_move_documents, viewGroup, false);
        P();
        R(inflate);
        m0(inflate);
        k0();
        l0();
        this.f12187a.q0(new h5.f(this));
        this.f12187a.n0(new a());
        this.f12189c.setOnClickListener(new h5.h(this));
        this.f12188b.setOnClickListener(new i(this));
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.e, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (this.f12201o != null && this.f12196j != null) {
            K();
        }
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        this.f12201o = dialog;
        if (dialog == null) {
            return;
        }
        dialog.getWindow().setLayout(-1, -1);
        this.f12201o.getWindow().setWindowAnimations(R.style.dialog_fade_animation);
        w4.x1(this.f12201o.getWindow(), -16777216);
    }

    @Override // androidx.fragment.app.e, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    /* loaded from: classes2.dex */
    public class b implements SearchManager.c {
        b() {
            SavePathDialogFragment.this = r1;
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public long a() {
            return SavePathDialogFragment.this.f12195i;
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public void c() {
            SavePathDialogFragment.this.g0();
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public void d(int i10) {
            if (SavePathDialogFragment.this.f12197k != null) {
                SavePathDialogFragment.this.f12197k.setVisibility(i10);
            }
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public void b() {
        }
    }
}
