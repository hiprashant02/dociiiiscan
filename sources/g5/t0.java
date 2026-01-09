package g5;

import android.app.Activity;
import android.content.Intent;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.view.b;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.activity.NewBatchEditorActivity;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.docscanner.newocr.OcrActivity;
import com.cv.lufick.common.app_enums.TRANSFER_TYPE;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.common.misc.SORTBY;
import com.cv.lufick.pdfeditor.WEditorActivity;
import g5.r0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: AppMainMultiSelectHelper.java */
/* loaded from: classes2.dex */
public class t0 implements bh.b {

    /* renamed from: a */
    public androidx.appcompat.view.b f43457a;

    /* renamed from: b */
    public yg.a f43458b;

    /* renamed from: c */
    com.cv.lufick.common.helper.n3 f43459c;

    /* renamed from: d */
    public ah.a f43460d;

    /* renamed from: e */
    private ActionMode f43461e;

    /* renamed from: f */
    AppMainActivity f43462f;

    /* renamed from: h */
    r0 f43464h;

    /* renamed from: j */
    ug.a f43466j;

    /* renamed from: k */
    bh.c f43467k;

    /* renamed from: l */
    public androidx.recyclerview.widget.l f43468l;

    /* renamed from: m */
    RecyclerView f43469m;

    /* renamed from: g */
    private SORTBY f43463g = SORTBY.DESCENDING_DATE;

    /* renamed from: i */
    public boolean f43465i = true;

    /* compiled from: AppMainMultiSelectHelper.java */
    /* loaded from: classes2.dex */
    public class a implements ActionMode.Callback {
        a() {
            t0.this = r1;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            t0.this.f43463g = SORTBY.ITEM_SEQUENCE;
            t0.this.f43458b.I(false);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            t0.this.g();
            t0.this.f43458b.I(true);
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }
    }

    /* compiled from: AppMainMultiSelectHelper.java */
    /* loaded from: classes2.dex */
    public static class b implements b.a {

        /* renamed from: a */
        t0 f43471a;

        /* renamed from: b */
        AppMainActivity f43472b;

        /* renamed from: c */
        r0 f43473c;

        /* renamed from: d */
        Menu f43474d;

        public b(AppMainActivity appMainActivity, t0 t0Var, r0 r0Var) {
            this.f43471a = t0Var;
            this.f43472b = appMainActivity;
            this.f43473c = r0Var;
        }

        public /* synthetic */ void A(ArrayList arrayList, MenuItem menuItem, boolean z10) {
            com.cv.lufick.common.helper.m3.n(arrayList);
            C(menuItem, arrayList);
        }

        private void C(MenuItem menuItem, ArrayList<com.cv.lufick.common.model.q> arrayList) {
            Intent intent = null;
            switch (menuItem.getItemId()) {
                case R.id.batch_edit_item /* 2131362076 */:
                    ArrayList<com.cv.lufick.common.model.q> l10 = l(arrayList);
                    if (l10.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "edit."));
                        return;
                    }
                    androidx.appcompat.view.b bVar = this.f43471a.f43457a;
                    if (bVar != null) {
                        bVar.c();
                    }
                    ArrayList<com.cv.lufick.common.model.p> s12 = CVDatabaseHandler.c2().s1(l10.get(0).A());
                    if (s12 == null || s12.size() == 0) {
                        return;
                    }
                    Intent intent2 = new Intent(this.f43472b, NewBatchEditorActivity.class);
                    intent2.putExtra("BATCH_MODE_FILE_LIST_IDS", com.cv.lufick.common.model.p.o(s12));
                    intent2.putExtra("BATCH_MODE_AUTO_CROP", false);
                    this.f43472b.startActivity(intent2);
                    return;
                case R.id.cloud_save_item /* 2131362337 */:
                    ArrayList<com.cv.lufick.common.model.q> l11 = l(arrayList);
                    if (l11.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "upload."));
                        return;
                    }
                    androidx.appcompat.view.b bVar2 = this.f43471a.f43457a;
                    if (bVar2 != null) {
                        bVar2.c();
                    }
                    r0.A1(this.f43472b, n(l11));
                    return;
                case R.id.copy_files /* 2131362423 */:
                    ArrayList<com.cv.lufick.common.model.q> l12 = l(arrayList);
                    if (l12.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "copy."));
                        return;
                    }
                    androidx.appcompat.view.b bVar3 = this.f43471a.f43457a;
                    if (bVar3 != null) {
                        bVar3.c();
                    }
                    e7.i(this.f43472b, l12, TRANSFER_TYPE.COPY);
                    return;
                case R.id.delete /* 2131362494 */:
                case R.id.delete_all_menu /* 2131362496 */:
                    this.f43473c.b0(this.f43472b, arrayList, null, this.f43471a);
                    return;
                case R.id.edit_item /* 2131362638 */:
                case R.id.edit_pdf /* 2131362641 */:
                    ArrayList<com.cv.lufick.common.model.q> l13 = l(arrayList);
                    if (l13.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "edit."));
                        return;
                    }
                    androidx.appcompat.view.b bVar4 = this.f43471a.f43457a;
                    if (bVar4 != null) {
                        bVar4.c();
                    }
                    com.cv.lufick.common.model.q qVar = l13.get(0);
                    if (com.cv.lufick.common.helper.y0.f(qVar)) {
                        ArrayList arrayList2 = new ArrayList();
                        File h10 = qVar.h(this.f43472b);
                        if (h10 != null && h10.exists()) {
                            arrayList2.add(h10.getPath());
                        }
                        intent = new Intent(this.f43472b, WEditorActivity.class);
                        if (!arrayList2.isEmpty()) {
                            intent.putExtra("PATH_LIST", arrayList2);
                            intent.putExtra("FOLDER_ID", qVar.A());
                        }
                    } else if (com.cv.lufick.common.helper.y0.h(qVar)) {
                        ArrayList<com.cv.lufick.common.model.p> s13 = CVDatabaseHandler.c2().s1(qVar.A());
                        if (s13 == null || s13.isEmpty()) {
                            return;
                        }
                        intent = t0.h(this.f43472b, s13, qVar.A());
                    }
                    if (intent != null) {
                        this.f43472b.startActivity(intent);
                        return;
                    }
                    return;
                case R.id.manual_edit_item /* 2131363205 */:
                    ArrayList<com.cv.lufick.common.model.q> l14 = l(arrayList);
                    if (l14.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "edit."));
                        return;
                    }
                    androidx.appcompat.view.b bVar5 = this.f43471a.f43457a;
                    if (bVar5 != null) {
                        bVar5.c();
                    }
                    ArrayList<com.cv.lufick.common.model.p> s14 = CVDatabaseHandler.c2().s1(l14.get(0).A());
                    if (s14 == null || s14.size() == 0) {
                        return;
                    }
                    com.cv.lufick.common.model.o oVar = new com.cv.lufick.common.model.o();
                    oVar.f(com.cv.lufick.common.model.p.o(s14));
                    oVar.f13917i = true;
                    p6.c(this.f43472b, oVar);
                    return;
                case R.id.merge_and_share /* 2131363345 */:
                    ArrayList<com.cv.lufick.common.model.q> l15 = l(arrayList);
                    if (l15.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "proceed."));
                        return;
                    } else if (l15.size() == 1) {
                        D();
                        return;
                    } else {
                        androidx.appcompat.view.b bVar6 = this.f43471a.f43457a;
                        if (bVar6 != null) {
                            bVar6.c();
                        }
                        if (com.cv.lufick.common.helper.y0.c(l15)) {
                            g5.F(this.f43472b, l15, true, new x0(this));
                            return;
                        } else if (com.cv.lufick.common.helper.y0.d(l15)) {
                            com.cv.lufick.pdfpreviewcompress.helper.b.a(new com.cv.lufick.common.model.y(this.f43472b).i(this.f43473c.h0(l15)));
                            return;
                        } else {
                            return;
                        }
                    }
                case R.id.merge_document /* 2131363346 */:
                    ArrayList<com.cv.lufick.common.model.q> l16 = l(arrayList);
                    if (l16.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "merge."));
                        return;
                    } else if (l16.size() == 1) {
                        D();
                        return;
                    } else {
                        androidx.appcompat.view.b bVar7 = this.f43471a.f43457a;
                        if (bVar7 != null) {
                            bVar7.c();
                        }
                        g5.H(this.f43472b, l16);
                        return;
                    }
                case R.id.move /* 2131363375 */:
                case R.id.move_outer /* 2131363381 */:
                    androidx.appcompat.view.b bVar8 = this.f43471a.f43457a;
                    if (bVar8 != null) {
                        bVar8.c();
                    }
                    e7.i(this.f43472b, arrayList, TRANSFER_TYPE.MOVE);
                    return;
                case R.id.ocr_text_item /* 2131363520 */:
                    ArrayList<com.cv.lufick.common.model.q> l17 = l(arrayList);
                    if (l17.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "proceed."));
                        return;
                    }
                    androidx.appcompat.view.b bVar9 = this.f43471a.f43457a;
                    if (bVar9 != null) {
                        bVar9.c();
                    }
                    ArrayList<com.cv.lufick.common.model.p> s15 = CVDatabaseHandler.c2().s1(l17.get(0).A());
                    if (s15 == null || s15.size() == 0) {
                        return;
                    }
                    OcrActivity.g0(this.f43472b, s15);
                    return;
                case R.id.open_as_pdf /* 2131363543 */:
                    ArrayList<com.cv.lufick.common.model.q> l18 = l(arrayList);
                    if (l18.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "proceed."));
                        return;
                    }
                    androidx.appcompat.view.b bVar10 = this.f43471a.f43457a;
                    if (bVar10 != null) {
                        bVar10.c();
                    }
                    if (com.cv.lufick.common.helper.y0.c(l18)) {
                        com.cv.lufick.common.helper.p0.k(this.f43472b, l18, null);
                        return;
                    } else {
                        o(this.f43472b, l18, false, new w0(this));
                        return;
                    }
                case R.id.pdf_jpeg_inner /* 2131363622 */:
                    ArrayList<com.cv.lufick.common.model.q> l19 = l(arrayList);
                    if (l19.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "proceed."));
                        return;
                    }
                    androidx.appcompat.view.b bVar11 = this.f43471a.f43457a;
                    if (bVar11 != null) {
                        bVar11.c();
                    }
                    r0.q1(this.f43472b, l19, null);
                    return;
                case R.id.resize_compress /* 2131363940 */:
                    ArrayList<com.cv.lufick.common.model.q> l20 = l(arrayList);
                    if (l20.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "proceed."));
                        return;
                    }
                    androidx.appcompat.view.b bVar12 = this.f43471a.f43457a;
                    if (bVar12 != null) {
                        bVar12.c();
                    }
                    r0.q1(this.f43472b, l20, PDFOperation.COMPRESS);
                    return;
                case R.id.save_to_gallery_item /* 2131364013 */:
                    ArrayList<com.cv.lufick.common.model.q> l21 = l(arrayList);
                    if (l21.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "save."));
                        return;
                    }
                    androidx.appcompat.view.b bVar13 = this.f43471a.f43457a;
                    if (bVar13 != null) {
                        bVar13.c();
                    }
                    String j10 = j(l21);
                    ArrayList<com.cv.lufick.common.model.p> k10 = k(l21);
                    if (k10.isEmpty()) {
                        return;
                    }
                    com.cv.lufick.common.helper.w3.o(k10, j10, this.f43472b);
                    return;
                case R.id.save_to_internal /* 2131364014 */:
                    ArrayList<com.cv.lufick.common.model.q> l22 = l(arrayList);
                    if (l22.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "save."));
                        return;
                    }
                    androidx.appcompat.view.b bVar14 = this.f43471a.f43457a;
                    if (bVar14 != null) {
                        bVar14.c();
                    }
                    try {
                        this.f43472b.I.y(m(l22));
                        return;
                    } catch (Throwable th2) {
                        Toast.makeText(this.f43472b, th2.getMessage(), 0).show();
                        return;
                    }
                case R.id.select_all /* 2131364083 */:
                    this.f43471a.p();
                    return;
                case R.id.send_to_me_item /* 2131364105 */:
                    ArrayList<com.cv.lufick.common.model.q> l23 = l(arrayList);
                    if (l23.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "send."));
                        return;
                    }
                    androidx.appcompat.view.b bVar15 = this.f43471a.f43457a;
                    if (bVar15 != null) {
                        bVar15.c();
                    }
                    if (com.cv.lufick.common.helper.y0.d(l23)) {
                        String j11 = j(l23);
                        ArrayList<ArrayList<com.cv.lufick.common.model.p>> p10 = p(l23);
                        if (p10.isEmpty()) {
                            return;
                        }
                        this.f43473c.B1(this.f43472b, p10, j11);
                        return;
                    }
                    o(this.f43472b, l23, true, new y0(this));
                    return;
                case R.id.share_document /* 2131364124 */:
                    ArrayList<com.cv.lufick.common.model.q> l24 = l(arrayList);
                    if (l24.isEmpty()) {
                        com.cv.lufick.common.helper.w4.z1(this.f43472b, String.format(com.cv.lufick.common.helper.q3.e(R.string.no_valid_doc_to), "share."));
                        return;
                    }
                    androidx.appcompat.view.b bVar16 = this.f43471a.f43457a;
                    if (bVar16 != null) {
                        bVar16.c();
                    }
                    if (com.cv.lufick.common.helper.y0.d(l24)) {
                        r0.q1(this.f43472b, l24, PDFOperation.SHARE);
                        return;
                    } else if (com.cv.lufick.common.helper.y0.c(l24)) {
                        com.cv.lufick.common.helper.p0.k(this.f43472b, l24, PDFOperation.SHARE);
                        return;
                    } else {
                        o(this.f43472b, l24, false, new v0(this));
                        return;
                    }
                default:
                    return;
            }
        }

        private void D() {
            new MaterialDialog.e(this.f43472b).T(com.cv.lufick.common.helper.q3.e(R.string.information)).m(com.cv.lufick.common.helper.q3.e(R.string.select_more_tahn_one_document_for_merge_or_merge_document)).f(false).M(com.cv.lufick.common.helper.q3.e(R.string.f11025ok)).K(new z0()).P();
        }

        private ArrayList<com.cv.lufick.common.model.q> l(ArrayList<com.cv.lufick.common.model.q> arrayList) {
            ArrayList<com.cv.lufick.common.model.q> arrayList2 = new ArrayList<>();
            Iterator<com.cv.lufick.common.model.q> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                com.cv.lufick.common.model.q next = it2.next();
                if (!com.cv.lufick.common.helper.y0.h(next) || r0.r0(next)) {
                    if (!com.cv.lufick.common.helper.y0.f(next) || s(this.f43472b, next)) {
                        arrayList2.add(next);
                    }
                }
            }
            return arrayList2;
        }

        private ArrayList<File> m(ArrayList<com.cv.lufick.common.model.q> arrayList) {
            com.cv.lufick.common.helper.k3 j10 = new com.cv.lufick.common.helper.k3(this.f43472b).j();
            ArrayList<File> arrayList2 = new ArrayList<>();
            j10.a(arrayList.size());
            Iterator<com.cv.lufick.common.model.q> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                com.cv.lufick.common.model.q next = it2.next();
                if (com.cv.lufick.common.helper.y0.h(next)) {
                    ArrayList<m8.c> a10 = new com.cv.lufick.pdfpreviewcompress.helper.c().a(CVDatabaseHandler.c2().s1(next.A()), new m8.a(), j10, this.f43472b);
                    com.cv.lufick.common.helper.y2 y2Var = new com.cv.lufick.common.helper.y2();
                    y2Var.f13662a = com.cv.lufick.common.helper.h0.h();
                    y2Var.f13663b = m8.c.a(a10);
                    y2Var.f13664c = next.D();
                    y2Var.f13666e = j10;
                    File file = new File(com.cv.lufick.common.helper.h0.d(y2Var));
                    j10.e();
                    arrayList2.add(file);
                } else {
                    j10.e();
                    arrayList2.add(l4.i.m(this.f43472b, next));
                }
            }
            return arrayList2;
        }

        public static long[] n(ArrayList<com.cv.lufick.common.model.q> arrayList) {
            long[] jArr = new long[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                jArr[i10] = arrayList.get(i10).A();
            }
            return jArr;
        }

        public static void o(Activity activity, ArrayList<com.cv.lufick.common.model.q> arrayList, boolean z10, r0.e eVar) {
            boolean z11;
            if (!z10 && com.cv.lufick.common.helper.y0.e(arrayList)) {
                z11 = false;
            } else {
                z11 = true;
            }
            boolean z12 = z11;
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            m2.e.d(new a1(arrayList, z12, arrayList4, arrayList3, activity, arrayList2)).g(new b1(new com.cv.lufick.common.helper.k3(activity).j(), activity, eVar, arrayList2, arrayList3, arrayList4, z12), m2.e.f48664k);
        }

        private void q(boolean z10, boolean z11) {
            t0.q(R.id.pdf_jpeg_inner, this.f43474d, z10);
            t0.q(R.id.ocr_text_item, this.f43474d, z11);
            t0.q(R.id.edit_section, this.f43474d, z11);
            t0.q(R.id.merge_section, this.f43474d, z10);
            t0.q(R.id.more_section, this.f43474d, z10);
            t0.q(R.id.move_outer, this.f43474d, !z10);
            t0.q(R.id.save_to_gallery_item, this.f43474d, z10);
            t0.q(R.id.save_to_internal, this.f43474d, !z10);
            t0.q(R.id.move, this.f43474d, z10);
            t0.q(R.id.edit_pdf, this.f43474d, z11);
            t0.q(R.id.open_as_pdf, this.f43474d, false);
        }

        private boolean r(int i10) {
            if (i10 != R.id.more_section && i10 != R.id.merge_section && i10 != R.id.save_section && i10 != R.id.edit_section) {
                return false;
            }
            return true;
        }

        public static boolean s(Activity activity, com.cv.lufick.common.model.q qVar) {
            File h10 = qVar.h(activity);
            if (h10 != null && h10.exists()) {
                return true;
            }
            return false;
        }

        public static /* synthetic */ Object t(ArrayList arrayList, boolean z10, ArrayList arrayList2, ArrayList arrayList3, Activity activity, ArrayList arrayList4) {
            try {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    com.cv.lufick.common.model.q qVar = (com.cv.lufick.common.model.q) it2.next();
                    if (com.cv.lufick.common.helper.y0.h(qVar)) {
                        com.cv.lufick.common.helper.y2 y2Var = new com.cv.lufick.common.helper.y2(com.cv.lufick.common.helper.h0.h(), com.cv.lufick.common.helper.e0.C(CVDatabaseHandler.c2().s1(qVar.A())), qVar.D());
                        if (z10) {
                            arrayList2.add(new File(com.cv.lufick.common.helper.h0.d(y2Var)));
                        } else {
                            arrayList3.add(new File(com.cv.lufick.common.helper.h0.d(y2Var)));
                        }
                    } else if (z10) {
                        arrayList2.add(l4.i.m(activity, qVar));
                    } else {
                        arrayList4.add(qVar);
                    }
                }
                return null;
            } catch (Throwable th2) {
                throw o6.a.l(th2);
            }
        }

        public static /* synthetic */ Object u(com.cv.lufick.common.helper.k3 k3Var, Activity activity, r0.e eVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z10, m2.e eVar2) {
            k3Var.e();
            if (eVar2.i() != null) {
                Toast.makeText(activity, o6.a.h(eVar2.i()), 1).show();
            }
            eVar.a(arrayList, arrayList2, arrayList3, z10);
            return null;
        }

        public /* synthetic */ void v(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z10) {
            if (z10) {
                if (arrayList3.isEmpty()) {
                    return;
                }
                SuccessInfoModel successInfoModel = new SuccessInfoModel(com.cv.lufick.common.helper.q3.e(R.string.shared_successfully));
                successInfoModel.setFileName(com.cv.lufick.common.helper.o4.d(arrayList3));
                successInfoModel.setThumbFile(((File) arrayList3.get(0)).getPath());
                com.cv.lufick.common.helper.o4.n(arrayList3, this.f43472b, successInfoModel);
                return;
            }
            com.cv.lufick.common.helper.p0.l(this.f43472b, arrayList, arrayList2, PDFOperation.SHARE);
        }

        public /* synthetic */ void w(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z10) {
            if (!z10) {
                com.cv.lufick.common.helper.p0.l(this.f43472b, arrayList, arrayList2, null);
            }
        }

        public /* synthetic */ void x(ArrayList arrayList) {
            com.cv.lufick.common.helper.p0.l(this.f43472b, new ArrayList(), arrayList, PDFOperation.SHARE);
        }

        public /* synthetic */ void y(ArrayList arrayList, String[] strArr) {
            com.cv.lufick.common.helper.p0.p(this.f43472b, arrayList, strArr);
        }

        public /* synthetic */ void z(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z10) {
            new com.cv.lufick.common.helper.i4().j(this.f43472b, new c1(this, arrayList3));
        }

        String j(ArrayList<com.cv.lufick.common.model.q> arrayList) {
            if (arrayList.size() == 0) {
                return com.cv.lufick.common.helper.w4.T();
            }
            if (arrayList.size() == 1) {
                return arrayList.get(0).D();
            }
            return arrayList.get(0).D();
        }

        ArrayList<com.cv.lufick.common.model.p> k(ArrayList<com.cv.lufick.common.model.q> arrayList) {
            ArrayList<com.cv.lufick.common.model.p> arrayList2 = new ArrayList<>();
            Iterator<com.cv.lufick.common.model.q> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayList<com.cv.lufick.common.model.p> s12 = CVDatabaseHandler.c2().s1(it2.next().A());
                if (s12 != null && s12.size() > 0) {
                    arrayList2.addAll(s12);
                }
            }
            return arrayList2;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onActionItemClicked(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            t0 t0Var = this.f43471a;
            ArrayList<com.cv.lufick.common.model.q> b10 = t0Var.f43459c.b(com.cv.lufick.common.model.q.class, t0Var.f43466j);
            if (b10.size() == 0) {
                Toast.makeText(this.f43472b, com.cv.lufick.common.helper.q3.e(R.string.no_items_selected), 0).show();
                return false;
            }
            if (menuItem.getItemId() == R.id.select_all) {
                this.f43471a.p();
            } else if (menuItem.getItemId() == R.id.dots_more_items) {
                if (b10.size() == 1) {
                    if (com.cv.lufick.common.helper.y0.f(b10.get(0))) {
                        q(false, false);
                        if (com.cv.lufick.common.helper.y0.g(b10.get(0))) {
                            t0.q(R.id.edit_pdf, this.f43474d, true);
                            t0.q(R.id.manual_edit_item, this.f43474d, true);
                            t0.q(R.id.open_as_pdf, this.f43474d, true);
                        } else {
                            t0.q(R.id.manual_edit_item, this.f43474d, false);
                            t0.q(R.id.open_as_pdf, this.f43474d, false);
                        }
                    } else {
                        t0.q(R.id.manual_edit_item, this.f43474d, true);
                        t0.q(R.id.edit_section, this.f43474d, true);
                        t0.q(R.id.pdf_jpeg_inner, this.f43474d, true);
                        t0.q(R.id.edit_pdf, this.f43474d, false);
                        t0.q(R.id.open_as_pdf, this.f43474d, false);
                        t0.q(R.id.move_outer, this.f43474d, false);
                        t0.q(R.id.save_to_internal, this.f43474d, false);
                        t0.q(R.id.ocr_text_item, this.f43474d, true);
                    }
                } else {
                    q(com.cv.lufick.common.helper.y0.d(b10), false);
                    if (!com.cv.lufick.common.helper.y0.c(b10) && !com.cv.lufick.common.helper.y0.d(b10)) {
                        if (com.cv.lufick.common.helper.y0.e(b10)) {
                            t0.q(R.id.merge_section, this.f43474d, true);
                            t0.q(R.id.merge_and_share, this.f43474d, false);
                            if (com.cv.lufick.common.helper.y0.c(b10)) {
                                t0.q(R.id.open_as_pdf, this.f43474d, true);
                            }
                        }
                    } else {
                        t0.q(R.id.merge_section, this.f43474d, true);
                        t0.q(R.id.merge_and_share, this.f43474d, true);
                        if (com.cv.lufick.common.helper.y0.c(b10)) {
                            t0.q(R.id.open_as_pdf, this.f43474d, true);
                        }
                    }
                }
            } else if (r(menuItem.getItemId())) {
                C(menuItem, b10);
                return true;
            } else if (com.cv.lufick.common.helper.m3.k(b10) && menuItem.getItemId() != R.id.dots_more_items) {
                n5.p.E(this.f43472b, null, new u0(this, b10, menuItem));
            } else {
                C(menuItem, b10);
            }
            return true;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onCreateActionMode(androidx.appcompat.view.b bVar, Menu menu) {
            this.f43474d = menu;
            menu.clear();
            ih.b.b(this.f43472b.getMenuInflater(), this.f43472b, R.menu.folder_select_menu, menu, true);
            menu.findItem(R.id.edit_item).setTitle(r0.g0());
            menu.findItem(R.id.edit_pdf).setTitle(r0.S(com.cv.lufick.common.helper.q3.e(R.string.edit_pdf)));
            return true;
        }

        @Override // androidx.appcompat.view.b.a
        public void onDestroyActionMode(androidx.appcompat.view.b bVar) {
            this.f43471a.f43463g = SORTBY.DESCENDING_DATE;
            t0 t0Var = this.f43471a;
            t0Var.f43465i = true;
            t0Var.f43458b.o();
            this.f43471a.f43457a = null;
            bVar.c();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onPrepareActionMode(androidx.appcompat.view.b bVar, Menu menu) {
            return false;
        }

        ArrayList<ArrayList<com.cv.lufick.common.model.p>> p(ArrayList<com.cv.lufick.common.model.q> arrayList) {
            try {
                ArrayList<ArrayList<com.cv.lufick.common.model.p>> arrayList2 = new ArrayList<>();
                Iterator<com.cv.lufick.common.model.q> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ArrayList<com.cv.lufick.common.model.p> s12 = CVDatabaseHandler.c2().s1(it2.next().A());
                    if (s12 != null && !s12.isEmpty()) {
                        arrayList2.add(s12);
                    }
                }
                return arrayList2;
            } catch (Exception e10) {
                o6.a.h(e10);
                return null;
            }
        }
    }

    public t0(AppMainActivity appMainActivity, r0 r0Var) {
        this.f43462f = appMainActivity;
        this.f43464h = r0Var;
    }

    public void g() {
        this.f43463g = SORTBY.DESCENDING_DATE;
        ActionMode actionMode = this.f43461e;
        if (actionMode != null) {
            actionMode.finish();
            this.f43461e = null;
        }
    }

    public static Intent h(Activity activity, ArrayList<com.cv.lufick.common.model.p> arrayList, long j10) {
        Intent intent = new Intent(activity, WEditorActivity.class);
        ArrayList arrayList2 = new ArrayList();
        String i10 = com.cv.lufick.common.helper.x3.i(com.cv.lufick.common.helper.c.d());
        File P = com.cv.lufick.common.model.p.P(i10);
        File f10 = com.cv.lufick.common.model.p.f(i10);
        Iterator<com.cv.lufick.common.model.p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            File R = it2.next().R(P, f10);
            if (R.exists()) {
                arrayList2.add(R.getPath());
            }
        }
        if (!arrayList2.isEmpty()) {
            intent.putExtra("PATH_LIST", arrayList2);
            intent.putExtra("FOLDER_ID", j10);
        }
        return intent;
    }

    public static void q(int i10, Menu menu, boolean z10) {
        if (menu == null) {
            return;
        }
        try {
            menu.findItem(i10).setVisible(z10);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void e() {
        ActionMode startActionMode = this.f43462f.f11085l.startActionMode(new a());
        this.f43461e = startActionMode;
        startActionMode.setTitle(R.string.drag_drop_help_new);
        this.f43461e.setSubtitle(R.string.drag_and_drop_ordering);
        new bb.b(this.f43462f).h(R.string.drag_drop_help_new).p(R.string.continu, new s0()).d(false).w();
    }

    public void f() {
        androidx.appcompat.view.b bVar = this.f43457a;
        if (bVar != null) {
            bVar.c();
            this.f43457a = null;
        }
    }

    public void i() {
        androidx.appcompat.view.b bVar;
        this.f43460d.i().r(String.valueOf(this.f43466j.P().size()));
        if (this.f43458b.v().size() == 0 && (bVar = this.f43457a) != null) {
            bVar.c();
            this.f43465i = true;
            this.f43458b.o();
            this.f43457a = null;
        }
    }

    @Override // bh.b
    public void j(int i10, int i11) {
        try {
            if (!com.cv.lufick.common.helper.w4.h1(this.f43466j.getItemCount(), i10) && !com.cv.lufick.common.helper.w4.h1(this.f43466j.getItemCount(), i11)) {
                CVDatabaseHandler.c2().N2(r4.n.e(this.f43466j.I0()));
                com.cv.lufick.common.helper.u4 f10 = com.cv.lufick.common.helper.c.d().f();
                SORTBY sortby = SORTBY.ITEM_SEQUENCE;
                f10.o("FOLDER_SORTING", sortby.name());
                CVDatabaseHandler.c2().Y2(r4.n.g(this.f43466j.I0(), false));
                com.cv.lufick.common.helper.c.d().f().o("FOLDER_BUCKET_SORTING", sortby.name());
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void k(RecyclerView recyclerView, ug.a aVar) {
        this.f43469m = recyclerView;
        this.f43466j = aVar;
        this.f43460d = new ah.a(aVar, R.menu.folder_select_menu, new b(this.f43462f, this, this.f43464h));
        this.f43458b = (yg.a) aVar.A(yg.a.class);
        com.cv.lufick.common.helper.n3 n3Var = new com.cv.lufick.common.helper.n3();
        this.f43459c = n3Var;
        this.f43458b.J(n3Var);
    }

    @Override // bh.b
    public boolean l(int i10, int i11) {
        if (com.cv.lufick.common.helper.w4.h1(this.f43466j.getItemCount(), i10) || com.cv.lufick.common.helper.w4.h1(this.f43466j.getItemCount(), i11) || ((!(this.f43466j.G0(i11) instanceof com.cv.lufick.common.model.q) || !(this.f43466j.G0(i10) instanceof com.cv.lufick.common.model.q)) && (!(this.f43466j.G0(i11) instanceof com.cv.lufick.common.model.e) || !(this.f43466j.G0(i10) instanceof com.cv.lufick.common.model.e)))) {
            return false;
        }
        if (this.f43460d.i() != null) {
            this.f43460d.i().c();
        }
        ch.a.a(this.f43466j.K0(), i10, i11);
        return true;
    }

    public void m(RecyclerView recyclerView) {
        bh.c cVar = new bh.c(15, this);
        this.f43467k = cVar;
        androidx.recyclerview.widget.l lVar = new androidx.recyclerview.widget.l(cVar);
        this.f43468l = lVar;
        lVar.g(recyclerView);
        this.f43467k.E(false);
    }

    public boolean o(sg.l lVar, int i10) {
        h6.k.n(this.f43469m, this.f43468l, i10);
        if ((lVar instanceof com.cv.lufick.common.model.q) && this.f43463g != SORTBY.ITEM_SEQUENCE) {
            r(i10);
        }
        return true;
    }

    public void p() {
        if (this.f43457a != null && this.f43458b.v().size() != 0) {
            this.f43458b.C(true);
            this.f43460d.i().r(String.valueOf(this.f43458b.v().size()));
        }
    }

    public void r(int i10) {
        try {
            androidx.appcompat.view.b l10 = this.f43460d.l(this.f43462f, i10);
            this.f43457a = l10;
            this.f43465i = false;
            if (l10 != null) {
                this.f43457a.r(String.valueOf(this.f43466j.P().size()));
            }
        } catch (Exception e10) {
            o6.a.h(e10);
            Toast.makeText(this.f43462f, com.cv.lufick.common.helper.q3.e(R.string.unable_to_process_request), 0).show();
        }
    }
}
