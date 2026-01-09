package com.cv.docscanner.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.appcompat.view.b;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.ImageActivity;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.docscanner.collage.CollageActivity;
import com.cv.docscanner.common.SearchManager;
import com.cv.docscanner.fragement.IMAGE_ACTION_MODE;
import com.cv.docscanner.helper.FastScroller;
import com.cv.docscanner.newocr.OcrActivity;
import com.cv.docscanner.views.guide.r;
import com.cv.docscanner.views.i0;
import com.cv.docscanner.views.m;
import com.cv.lufick.advancepdfpreview.helper.x2;
import com.cv.lufick.common.ViewTypeModels.ViewLayout;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.app_enums.TRANSFER_TYPE;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.l1;
import com.cv.lufick.common.helper.m1;
import com.cv.lufick.common.helper.n3;
import com.cv.lufick.common.helper.o4;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.misc.f1;
import com.cv.lufick.common.misc.o0;
import com.cv.lufick.common.misc.p0;
import com.cv.lufick.common.misc.y0;
import com.cv.lufick.common.model.EDITING_MODE;
import com.cv.lufick.common.model.o;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.q;
import com.cv.lufick.common.model.y;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.cv.lufick.pdfeditor.WEditorActivity;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.material.chip.Chip;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import g5.d9;
import g5.e7;
import g5.g5;
import g5.h6;
import g5.ha;
import g5.j8;
import g5.n2;
import g5.p6;
import g5.r0;
import h6.b;
import h6.d;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import m2.e;
import org.greenrobot.eventbus.ThreadMode;
import r4.a0;
import r4.b0;
import r4.c0;
import r4.d0;
import r4.f0;
import r4.g0;
import r4.h0;
import r4.j0;
import r4.k0;
import r4.x;
import r4.z;
import xg.h;
import xg.k;
/* loaded from: classes.dex */
public class ImageActivity extends com.cv.lufick.common.activity.b implements h, k, bh.b {
    View A;
    public Chip B;
    FastScroller C;
    ProgressBar D;

    /* renamed from: a */
    public RecyclerView f11174a;

    /* renamed from: b */
    private q f11175b;

    /* renamed from: c */
    private Uri f11176c;

    /* renamed from: d */
    i5.c f11177d;

    /* renamed from: e */
    u4 f11178e;

    /* renamed from: f */
    Toolbar f11179f;

    /* renamed from: g */
    public Context f11180g;

    /* renamed from: h */
    yg.a f11181h;

    /* renamed from: i */
    public n3 f11182i;

    /* renamed from: j */
    public ug.a<com.mikepenz.fastadapter.items.a> f11183j;

    /* renamed from: k */
    private ah.a f11184k;

    /* renamed from: l */
    public androidx.appcompat.view.b f11185l;

    /* renamed from: m */
    h6.a f11186m;

    /* renamed from: o */
    private ActionMode f11188o;

    /* renamed from: p */
    public r0 f11189p;

    /* renamed from: r */
    SearchManager f11191r;

    /* renamed from: s */
    bh.c f11192s;

    /* renamed from: t */
    l f11193t;

    /* renamed from: u */
    i0 f11194u;

    /* renamed from: v */
    r f11195v;

    /* renamed from: w */
    m f11196w;

    /* renamed from: x */
    public n2 f11197x;

    /* renamed from: y */
    View f11198y;

    /* renamed from: z */
    View f11199z;

    /* renamed from: n */
    private IMAGE_ACTION_MODE f11187n = IMAGE_ACTION_MODE.NORMAL_MODE;

    /* renamed from: q */
    int f11190q = -1;
    List<p> E = new ArrayList();

    /* loaded from: classes.dex */
    public class a extends xg.a<com.mikepenz.fastadapter.items.a> {
        a() {
            ImageActivity.this = r1;
        }

        public /* synthetic */ void e(com.mikepenz.fastadapter.items.a aVar, int i10) {
            ImageActivity imageActivity = ImageActivity.this;
            imageActivity.f11189p.K1(imageActivity.f11175b, (p) aVar, i10);
        }

        @Override // xg.a, xg.c
        public View a(RecyclerView.e0 e0Var) {
            if (e0Var instanceof b.C0563b) {
                return ((b.C0563b) e0Var).f44197e;
            }
            if (e0Var instanceof d.b) {
                return ((d.b) e0Var).f44219f;
            }
            return null;
        }

        @Override // xg.a
        /* renamed from: f */
        public void c(View view, final int i10, sg.b<com.mikepenz.fastadapter.items.a> bVar, final com.mikepenz.fastadapter.items.a aVar) {
            if (ImageActivity.this.f11187n == IMAGE_ACTION_MODE.NORMAL_MODE && (aVar instanceof p)) {
                w4.f13631g.b(new Runnable() { // from class: com.cv.docscanner.activity.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ImageActivity.a.this.e(aVar, i10);
                    }
                }, 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c implements ActionMode.Callback {
        c() {
            ImageActivity.this = r1;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            return false;
        }

        @Override // android.view.ActionMode.Callback
        public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            ImageActivity.this.f11187n = IMAGE_ACTION_MODE.DRAG_SORT_MODE;
            ImageActivity.this.f11181h.I(false);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public void onDestroyActionMode(ActionMode actionMode) {
            ImageActivity.this.e0();
            ImageActivity.this.f11181h.I(true);
            ImageActivity.this.f11183j.T();
        }

        @Override // android.view.ActionMode.Callback
        public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class d implements b.a {
        d() {
            ImageActivity.this = r1;
        }

        private void b(int i10, Menu menu) {
            try {
                menu.findItem(i10).setVisible(false);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        public /* synthetic */ void c() {
            ImageActivity.this.E0();
            to.c.d().p(new y0());
            ImageActivity.this.f0();
        }

        private void d(int i10, Menu menu) {
            try {
                menu.findItem(i10).setVisible(true);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onActionItemClicked(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            ImageActivity imageActivity = ImageActivity.this;
            ArrayList<p> b10 = imageActivity.f11182i.b(p.class, imageActivity.f11183j);
            if (b10.isEmpty()) {
                Toast.makeText(imageActivity, q3.e(R.string.no_items_selected), 0).show();
                return false;
            }
            switch (menuItem.getItemId()) {
                case R.id.batch_edit /* 2131362075 */:
                    Intent intent = new Intent(imageActivity, NewBatchEditorActivity.class);
                    intent.putExtra("BATCH_MODE_FILE_LIST_IDS", p.o(b10));
                    intent.putExtra("BATCH_MODE_AUTO_CROP", false);
                    ImageActivity.this.startActivity(intent);
                    ImageActivity.this.f0();
                    break;
                case R.id.batch_rename /* 2131362078 */:
                    ImageActivity imageActivity2 = ImageActivity.this;
                    ArrayList c10 = imageActivity2.f11182i.c(p.class, imageActivity2.f11183j);
                    String e10 = q3.e(R.string.batch_rename_pages);
                    if (c10.size() == 1) {
                        e10 = q3.e(R.string.rename_page);
                    }
                    l1.A(c10, e10, ImageActivity.this, new m1() { // from class: com.cv.docscanner.activity.b
                        @Override // com.cv.lufick.common.helper.m1
                        public final void a() {
                            ImageActivity.d.this.c();
                        }
                    });
                    break;
                case R.id.collage_files /* 2131362341 */:
                    ImageActivity imageActivity3 = ImageActivity.this;
                    ImageActivity.J0(imageActivity3, b10, imageActivity3.f11175b.A(), EDITING_MODE.DEFAULT_PHOTO_EDITING);
                    ImageActivity.this.f0();
                    break;
                case R.id.copy_files /* 2131362423 */:
                    ImageActivity imageActivity4 = ImageActivity.this;
                    e7.h(imageActivity4, b10, imageActivity4.f11175b, TRANSFER_TYPE.COPY);
                    ImageActivity.this.f0();
                    break;
                case R.id.delete /* 2131362494 */:
                case R.id.delete_all_item /* 2131362495 */:
                    ImageActivity imageActivity5 = ImageActivity.this;
                    imageActivity5.f11189p.F1(imageActivity5, b10);
                    ImageActivity.this.f0();
                    break;
                case R.id.duplicate_files /* 2131362621 */:
                    g5.o(imageActivity, ImageActivity.this.f11175b, b10, TRANSFER_TYPE.DUPLICATE);
                    ImageActivity.this.f0();
                    break;
                case R.id.edit_item /* 2131362638 */:
                    imageActivity.startActivity(ImageActivity.j0(imageActivity, b10));
                    ImageActivity.this.f0();
                    break;
                case R.id.manual_edit /* 2131363204 */:
                    o oVar = new o();
                    oVar.f(p.o(b10));
                    oVar.f13917i = true;
                    p6.c(imageActivity, oVar);
                    ImageActivity.this.f0();
                    break;
                case R.id.move_files /* 2131363378 */:
                    ImageActivity imageActivity6 = ImageActivity.this;
                    e7.h(imageActivity6, b10, imageActivity6.f11175b, TRANSFER_TYPE.MOVE);
                    ImageActivity.this.f0();
                    break;
                case R.id.move_position /* 2131363382 */:
                    ImageActivity.this.f11197x.p();
                    break;
                case R.id.ocr_text /* 2131363519 */:
                    OcrActivity.g0(ImageActivity.this, b10);
                    break;
                case R.id.pdf_jpeg /* 2131363621 */:
                case R.id.pdf_jpeg_overflow /* 2131363623 */:
                    com.cv.lufick.pdfpreviewcompress.helper.b.a(new y(imageActivity).i(b10).n(true));
                    ImageActivity.this.f0();
                    break;
                case R.id.resize_compress /* 2131363940 */:
                    com.cv.lufick.pdfpreviewcompress.helper.b.a(new y(imageActivity).i(b10).l(PDFOperation.COMPRESS).n(true));
                    ImageActivity.this.f0();
                    break;
                case R.id.save_to_gallery_item /* 2131364013 */:
                    w3.o(b10, ImageActivity.this.f11175b.D(), ImageActivity.this);
                    break;
                case R.id.select_all /* 2131364083 */:
                    ImageActivity.this.D0();
                    break;
                case R.id.send_to_me /* 2131364103 */:
                    ArrayList<ArrayList<p>> arrayList = new ArrayList<>();
                    arrayList.add(b10);
                    ImageActivity imageActivity7 = ImageActivity.this;
                    imageActivity7.f11189p.B1(imageActivity7, arrayList, imageActivity7.f11175b.D());
                    ImageActivity.this.f0();
                    break;
                case R.id.share_as_long_image /* 2131364119 */:
                    ArrayList arrayList2 = new ArrayList();
                    String i10 = x3.i(com.cv.lufick.common.helper.c.d());
                    File P = p.P(i10);
                    File f10 = p.f(i10);
                    Iterator<p> it2 = b10.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(it2.next().R(P, f10));
                    }
                    new d9(imageActivity, arrayList2).i(false);
                    break;
                case R.id.share_item /* 2131364127 */:
                case R.id.share_multi_item /* 2131364131 */:
                    if (b10.size() == 1 && !ImageActivity.this.f11181h.v().isEmpty()) {
                        com.cv.lufick.pdfpreviewcompress.helper.b.a(new y(imageActivity).i(b10).l(PDFOperation.SHARE).n(true));
                    } else {
                        com.cv.lufick.pdfpreviewcompress.helper.b.a(new y(imageActivity).i(b10).l(PDFOperation.SHARE).m(ImageActivity.this.f11196w.o()));
                    }
                    ImageActivity.this.f0();
                    break;
            }
            return true;
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onCreateActionMode(androidx.appcompat.view.b bVar, Menu menu) {
            ImageActivity.this.f11187n = IMAGE_ACTION_MODE.MULTI_SELECT_MODE;
            menu.clear();
            ih.b.b(ImageActivity.this.getMenuInflater(), ImageActivity.this, R.menu.image_select_menu, menu, true);
            menu.findItem(R.id.edit_item).setTitle(r0.g0());
            return true;
        }

        @Override // androidx.appcompat.view.b.a
        public void onDestroyActionMode(androidx.appcompat.view.b bVar) {
            ImageActivity.this.f0();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean onPrepareActionMode(androidx.appcompat.view.b bVar, Menu menu) {
            ImageActivity imageActivity = ImageActivity.this;
            if (imageActivity.f11182i.b(p.class, imageActivity.f11183j).size() == 1) {
                b(R.id.share_as_long_image, menu);
                b(R.id.collage_files, menu);
                b(R.id.share_multi_section, menu);
                d(R.id.share_item, menu);
                menu.findItem(R.id.batch_rename).setTitle(q3.e(R.string.rename_page)).setIcon(k2.c(CommunityMaterial.Icon2.cmd_file_edit).k(com.lufick.globalappsmodule.theme.b.f30222f));
            } else {
                d(R.id.share_as_long_image, menu);
                d(R.id.collage_files, menu);
                d(R.id.share_multi_section, menu);
                b(R.id.share_item, menu);
                menu.findItem(R.id.batch_rename).setTitle(q3.e(R.string.batch_rename_pages)).setIcon(k2.c(CommunityMaterial.Icon2.cmd_file_document_edit).k(com.lufick.globalappsmodule.theme.b.f30222f));
            }
            return true;
        }
    }

    public void A0() {
        if (this.f11175b != null) {
            com.cv.lufick.common.helper.c.d().f().k("TOOLBAR_SUBTITLE", false);
            this.f11179f.setSubtitle("");
            l1.y(this.f11175b, this, q3.e(R.string.rename), true, new k0(this));
        }
    }

    private void H0(long j10) {
        try {
            if (CVDatabaseHandler.c2().w1(new com.cv.lufick.common.db.a(j10, Boolean.TRUE)) > 0) {
                Toast.makeText(this.f11180g, (int) R.string.empty_folder_trash_info, 1).show();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public static void J0(Activity activity, List<p> list, long j10, EDITING_MODE editing_mode) {
        int i10;
        Intent intent = new Intent(activity, CollageActivity.class);
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList<>();
        if (list.size() < 10) {
            i10 = list.size();
        } else {
            Toast.makeText(activity, q3.e(R.string.only_first_pages_considered), 0).show();
            i10 = 9;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            arrayList.add(list.get(i11));
            arrayList2.add(String.valueOf(list.get(i11).B()));
        }
        intent.putStringArrayListExtra(w4.f13625a, arrayList2);
        intent.putExtra(w4.f13626b, j10);
        intent.putExtra(w4.f13627c, true);
        activity.startActivity(intent);
    }

    public static void K0(List<com.mikepenz.fastadapter.items.a> list, long j10, Activity activity) {
        J0(activity, h0(list), j10, EDITING_MODE.DEFAULT_PHOTO_EDITING);
    }

    public static ArrayList<p> h0(List<com.mikepenz.fastadapter.items.a> list) {
        ArrayList<p> arrayList = new ArrayList<>();
        for (com.mikepenz.fastadapter.items.a aVar : list) {
            if (aVar instanceof p) {
                arrayList.add((p) aVar);
            }
        }
        return arrayList;
    }

    public static Intent j0(Activity activity, ArrayList<p> arrayList) {
        Intent intent = new Intent(activity, WEditorActivity.class);
        ArrayList arrayList2 = new ArrayList();
        String i10 = x3.i(com.cv.lufick.common.helper.c.d());
        File P = p.P(i10);
        File f10 = p.f(i10);
        Iterator<p> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            File R = it2.next().R(P, f10);
            if (R.exists()) {
                arrayList2.add(R.getPath());
            }
        }
        if (!arrayList2.isEmpty()) {
            intent.putExtra("PATH_LIST", arrayList2);
            intent.putExtra("FOLDER_ID", arrayList.get(0).z());
        }
        return intent;
    }

    private void k0() {
        IconicsImageView iconicsImageView = (IconicsImageView) findViewById(R.id.gallery_btn);
        this.f11199z = findViewById(R.id.fab_two_button);
        this.A = findViewById(R.id.fab_two_button_large);
        iconicsImageView.setImageDrawable(new dh.c(this, CommunityMaterial.Icon2.cmd_image).m(R.color.white).D(8));
        r4.y yVar = new r4.y(this);
        z zVar = new z(this);
        ((IconicsImageView) findViewById(R.id.camera_btn)).setOnClickListener(yVar);
        ((IconicsImageView) findViewById(R.id.camera_btn_l)).setOnClickListener(yVar);
        iconicsImageView.setOnClickListener(zVar);
        ((IconicsImageView) findViewById(R.id.gallery_btn_l)).setOnClickListener(zVar);
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        com.cv.docscanner.intents.b.P(this);
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        A0();
    }

    public /* synthetic */ List n0(com.cv.lufick.common.db.a aVar, AtomicBoolean atomicBoolean, AtomicReference atomicReference) {
        ArrayList arrayList = new ArrayList();
        ArrayList<p> u12 = CVDatabaseHandler.c2().u1(aVar);
        String i10 = x3.i(com.cv.lufick.common.helper.c.d());
        File P = p.P(i10);
        File f10 = p.f(i10);
        for (p pVar : u12) {
            if (pVar.R(P, f10).exists()) {
                arrayList.add(pVar);
                if (this.f11175b.F() != null && this.f11175b.F().indexOf(Long.valueOf(pVar.B())) >= 0) {
                    pVar.h0(true);
                    if (this.f11190q == -1) {
                        this.f11190q = arrayList.size() - 1;
                    }
                }
            } else {
                atomicBoolean.set(true);
                atomicReference.set(pVar);
                this.E.add(pVar);
            }
        }
        return arrayList;
    }

    public /* synthetic */ Object o0(AtomicBoolean atomicBoolean, AtomicReference atomicReference, boolean z10, boolean z11, e eVar) {
        this.D.setVisibility(8);
        List list = (List) eVar.j();
        if (!eVar.m() && list != null) {
            if (atomicBoolean.get()) {
                this.f11194u.e(this.f11175b, (p) atomicReference.get(), this.E);
                this.E.clear();
            } else {
                this.f11194u.d();
            }
            if (list.isEmpty() && z10) {
                H0(this.f11175b.A());
            } else if (list.isEmpty()) {
                onBackPressed();
            }
            Parcelable m02 = r0.m0(this.f11174a);
            if (list.size() > 50) {
                this.C.setVisibility(0);
                this.C.p(this.f11174a, 1);
                this.C.o();
            } else {
                this.C.setVisibility(8);
            }
            ArrayList arrayList = new ArrayList(list);
            r6.c.a(arrayList);
            this.f11183j.P0(arrayList);
            F0();
            this.f11174a.setVisibility(0);
            try {
                this.f11174a.t1(this.f11190q);
            } catch (Exception unused) {
            }
            if (z11) {
                r0.y1(this.f11174a, m02);
                E0();
                return null;
            }
            return null;
        }
        return null;
    }

    public /* synthetic */ void p0(View view) {
        if (com.cv.docscanner.cameraX.k0.m()) {
            z0();
            return;
        }
        Intent intent = new Intent(this, NewCameraXActivity.class);
        intent.putExtra("folderDataModalKey", this.f11175b);
        startActivity(intent);
    }

    public /* synthetic */ void q0(View view) {
        i5.c.a(this);
    }

    public /* synthetic */ void r0() {
        try {
            this.f11183j.T();
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ Object s0(ArrayList arrayList) {
        x2.y(arrayList, this);
        return null;
    }

    public /* synthetic */ void t0(boolean z10, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            B0();
            e.d(new b0(this, arrayList));
        }
    }

    public /* synthetic */ void u0() {
        com.cv.lufick.common.misc.r.n(findViewById(R.id.more_items), R.string.click_here_to_share_or_save_as_image, 8388611);
    }

    public /* synthetic */ void v0() {
        E0();
        r0.w1(this);
    }

    public /* synthetic */ void w0(String str) {
        Toolbar toolbar = this.f11179f;
        toolbar.setTitle(str + "");
    }

    public void B0() {
        if (m0()) {
            this.f11191r.n();
            SearchManager searchManager = this.f11191r;
            searchManager.r(searchManager.g().trim(), true);
            F0();
            return;
        }
        g0(false, true);
    }

    public void C0() {
        w3.o(q.f(this, this.f11175b), this.f11175b.D(), this);
    }

    public void D0() {
        if (this.f11185l != null) {
            this.f11181h.C(true);
            this.f11184k.i().r("" + this.f11181h.w().size());
        }
    }

    public void E0() {
        String D;
        try {
            q qVar = this.f11175b;
            if (qVar != null && (D = qVar.D()) != null && this.f11179f != null) {
                new Handler(Looper.myLooper()).postDelayed(new x(this, D), 300L);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void F0() {
        ViewLayout i10 = h6.a.i(com.cv.lufick.common.helper.c.d(), "IMAGE_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        if (m0()) {
            this.f11199z.setVisibility(8);
            this.A.setVisibility(8);
        } else if (sh.a.e(this) < q3.c(124) * 4) {
            this.f11199z.setVisibility(0);
            this.A.setVisibility(8);
        } else {
            ug.a<com.mikepenz.fastadapter.items.a> aVar = this.f11183j;
            if (aVar != null && aVar.getItemCount() > 0 && i10 != ViewLayout.FULL_PAGE && this.f11183j.getItemCount() <= 3) {
                this.f11199z.setVisibility(8);
                this.A.setVisibility(0);
                return;
            }
            this.f11199z.setVisibility(0);
            this.A.setVisibility(8);
        }
    }

    public void G0() {
        ActionMode startActionMode = this.f11179f.startActionMode(new c());
        this.f11188o = startActionMode;
        startActionMode.setTitle(R.string.drag_drop_help_new);
        this.f11188o.setSubtitle(R.string.drag_and_drop_ordering);
        new bb.b(this).h(R.string.drag_drop_help_new).p(R.string.continu, new a0()).d(false).w();
    }

    public void I0(int i10) {
        this.f11181h.I(true);
        androidx.appcompat.view.b g10 = this.f11184k.g(this);
        this.f11185l = g10;
        if (g10 != null) {
            this.f11185l.r(String.valueOf(this.f11181h.v().size()));
            this.f11185l.o("");
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void UpdateToolbarName(f1 f1Var) {
        if (f1Var.f13727a != null) {
            Toolbar toolbar = this.f11179f;
            toolbar.setTitle(f1Var.f13727a + "");
            this.f11175b.g0(f1Var.f13727a);
            to.c.d().u(f1Var);
        }
    }

    public void e0() {
        this.f11187n = IMAGE_ACTION_MODE.NORMAL_MODE;
        ActionMode actionMode = this.f11188o;
        if (actionMode != null) {
            actionMode.finish();
            this.f11188o = null;
        }
    }

    @Override // xg.k
    public boolean f(View view, sg.c cVar, sg.l lVar, int i10) {
        if (!(lVar instanceof p)) {
            return true;
        }
        h6.k.n(this.f11174a, this.f11193t, i10);
        if (this.f11187n == IMAGE_ACTION_MODE.NORMAL_MODE) {
            I0(i10);
        }
        return true;
    }

    public void f0() {
        this.f11187n = IMAGE_ACTION_MODE.NORMAL_MODE;
        this.f11181h.o();
        androidx.appcompat.view.b bVar = this.f11185l;
        if (bVar != null) {
            bVar.c();
            this.f11185l = null;
        }
    }

    public void g0(boolean z10, boolean z11) {
        this.f11174a.setVisibility(8);
        this.D.setVisibility(0);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        AtomicReference atomicReference = new AtomicReference();
        e.d(new c0(this, new com.cv.lufick.common.db.a(this.f11175b.A(), Boolean.FALSE), atomicBoolean, atomicReference)).g(new d0(this, atomicBoolean, atomicReference, z10, z11), e.f48664k);
    }

    public q i0() {
        if (this.f11175b == null) {
            this.f11175b = (q) getIntent().getParcelableExtra("folderDataModalKey");
        }
        return this.f11175b;
    }

    @Override // bh.b
    public void j(int i10, int i11) {
        CVDatabaseHandler.c2().j3(h0(this.f11183j.I0()));
        CVDatabaseHandler.c2().R0(this.f11175b.A(), "manual_sorting");
        try {
            new Handler(Looper.getMainLooper()).postDelayed(new j0(this), 100L);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        to.c.d().p(new com.cv.lufick.common.misc.r0());
    }

    @Override // xg.h
    public boolean k(View view, sg.c cVar, sg.l lVar, int i10) {
        boolean z10 = lVar instanceof p;
        if (!z10) {
            return false;
        }
        IMAGE_ACTION_MODE image_action_mode = this.f11187n;
        if (image_action_mode == IMAGE_ACTION_MODE.MULTI_SELECT_MODE) {
            if (this.f11184k.i() != null) {
                this.f11184k.i().r(String.valueOf(this.f11181h.v().size()));
                this.f11184k.i().k();
                if (this.f11181h.v().size() == 0 && this.f11185l != null) {
                    f0();
                }
            }
        } else if (image_action_mode == IMAGE_ACTION_MODE.NORMAL_MODE && z10 && this.f11175b != null) {
            SearchManager searchManager = this.f11191r;
            if (searchManager != null) {
                searchManager.t();
            }
            com.cv.lufick.common.model.c cVar2 = new com.cv.lufick.common.model.c();
            p pVar = (p) lVar;
            if (pVar.D() > 0) {
                CVDatabaseHandler.c2().g3(0, pVar.B());
                pVar.l0(0);
                to.c.d().p(new com.cv.lufick.common.misc.r0());
            }
            this.f11183j.notifyItemChanged(i10);
            cVar2.i(this.f11175b);
            cVar2.j(pVar);
            cVar2.f13797i = -1;
            cVar2.f13799k = "ImageActivity";
            p6.a(this, cVar2);
        }
        return false;
    }

    @Override // bh.b
    public boolean l(int i10, int i11) {
        if (w4.h1(this.f11183j.getItemCount(), i10) || w4.h1(this.f11183j.getItemCount(), i11) || !(this.f11183j.G0(i10) instanceof p) || !(this.f11183j.G0(i11) instanceof p)) {
            return false;
        }
        ch.a.a(this.f11183j.K0(), i10, i11);
        if (this.f11184k.i() != null) {
            this.f11184k.i().c();
            return true;
        }
        return true;
    }

    public void l0() {
        bh.c cVar = new bh.c(15, this);
        this.f11192s = cVar;
        l lVar = new l(cVar);
        this.f11193t = lVar;
        lVar.g(this.f11174a);
        this.f11192s.E(false);
    }

    boolean m0() {
        SearchManager searchManager = this.f11191r;
        if (searchManager != null && searchManager.i()) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 10234) {
            o4.k(this);
            return;
        }
        j8 j8Var = this.f11194u.f12576d;
        if (j8Var != null && j8Var.k(i10) && i11 == -1) {
            this.f11194u.f12576d.j(i10, intent);
        } else if (i11 == -1) {
            try {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 77) {
                                if (i10 != 201) {
                                    if (i10 == 12308) {
                                        CVDatabaseHandler.c2().b3(this.f11175b.A());
                                        if (w4.d1()) {
                                            ArrayList<Uri> e10 = ha.e(intent);
                                            if (e10 != null && !e10.isEmpty()) {
                                                p6.b(this, e10, this.f11175b, null, false, "IMAGE_PICKER", 12308, 0);
                                            }
                                        } else {
                                            ArrayList<Uri> a10 = NewGalleryActivity.f14978y.a(intent);
                                            if (a10 != null && a10.size() > 0) {
                                                p6.b(this, a10, this.f11175b, null, false, "IMAGE_PICKER", 12308, 0);
                                            }
                                        }
                                    }
                                } else {
                                    ArrayList<Uri> a11 = NewGalleryActivity.f14978y.a(intent);
                                    if (a11 != null && a11.size() > 0) {
                                        p6.b(this, a11, this.f11175b, null, false, "IMAGE_PICKER", 0, a11.size());
                                    }
                                }
                            } else {
                                h6 h6Var = new h6();
                                h6Var.f43127a = r0.l0(intent);
                                h6Var.f43128b = this.f11175b;
                                new x2(this).k(h6Var, new h0(this));
                            }
                        } else {
                            ArrayList parcelableArrayList = intent.getExtras().getParcelableArrayList("obj");
                            if (parcelableArrayList != null) {
                                p6.b(this, parcelableArrayList, this.f11175b, null, true, "FOLDER_CAMERA", 0, 0);
                            }
                        }
                    } else if (this.f11176c != null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.f11176c);
                        p6.b(this, arrayList, this.f11175b, null, true, "FOLDER_CAMERA", 0, 0);
                    }
                } else {
                    CVDatabaseHandler.c2().b3(this.f11175b.A());
                    if (w4.d1()) {
                        ArrayList<Uri> e11 = ha.e(intent);
                        if (e11 != null && e11.size() > 0) {
                            p6.b(this, e11, this.f11175b, null, false, "IMAGE_PICKER", 0, 0);
                        }
                    } else {
                        ArrayList<Uri> a12 = NewGalleryActivity.f14978y.a(intent);
                        if (a12 != null && !a12.isEmpty()) {
                            p6.b(this, a12, this.f11175b, null, false, "IMAGE_PICKER", 0, 0);
                        }
                    }
                }
            } catch (Exception e12) {
                o6.a.h(e12);
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        com.cv.docscanner.intents.b.P(this);
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h6.a aVar = this.f11186m;
        if (aVar != null) {
            aVar.b();
            this.f11183j.T();
        }
        F0();
        SearchManager searchManager = this.f11191r;
        if (searchManager != null) {
            searchManager.n();
        }
        if (this.f11198y != null) {
            y0(configuration);
        }
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.image_frag_view);
        com.cv.lufick.common.helper.c.d().f().k("fav_file_view_mode", true);
        w4.v("ImageActivity open");
        e0.U(y0.class);
        this.f11196w = new m(this);
        i0();
        this.f11178e = new u4(this);
        this.f11180g = this;
        Toolbar toolbar = (Toolbar) findViewById(R.id.image_toolbar);
        this.f11179f = toolbar;
        toolbar.setTitle("");
        setSupportActionBar(this.f11179f);
        getSupportActionBar().s(true);
        E0();
        this.f11179f.setNavigationOnClickListener(new r4.e0(this));
        if (com.cv.lufick.common.helper.c.d().f().d("TOOLBAR_SUBTITLE", true)) {
            this.f11179f.setSubtitle(q3.e(R.string.click_to_rename));
        }
        this.f11194u = new i0(this);
        this.f11174a = (RecyclerView) findViewById(R.id.recycler_image_view);
        this.C = (FastScroller) findViewById(R.id.fastscroll);
        this.B = (Chip) findViewById(R.id.chip_count);
        this.f11198y = findViewById(R.id.search_not_found_layout);
        this.D = (ProgressBar) findViewById(R.id.loader_bar);
        this.f11177d = new i5.c();
        this.f11189p = new r0(this);
        ug.a<com.mikepenz.fastadapter.items.a> aVar = new ug.a<>();
        this.f11183j = aVar;
        aVar.y0(true);
        g0(true, false);
        this.f11174a.setAdapter(this.f11183j);
        this.f11183j.z0(true);
        this.f11183j.p0(true);
        this.f11183j.x0(true);
        this.f11184k = new ah.a(this.f11183j, R.menu.image_select_menu, new d());
        this.f11183j.q0(this);
        this.f11183j.r0(this);
        this.f11183j.n0(new a());
        this.f11197x = new n2(this, this.f11183j);
        k0();
        if (bundle != null) {
            this.f11176c = (Uri) bundle.getParcelable("FILE_URI_KEY");
            this.f11183j.v0(bundle);
        }
        l0();
        h6.a aVar2 = new h6.a(this.f11183j, this.f11174a, this, "IMAGE_ACTIVITY_VIEW_LAYOUT_KEY_V2");
        this.f11186m = aVar2;
        aVar2.b();
        this.f11182i = new n3();
        yg.a aVar3 = (yg.a) this.f11183j.A(yg.a.class);
        this.f11181h = aVar3;
        aVar3.J(this.f11182i);
        initGlobal(r6.b.f51796o);
        this.f11179f.setOnClickListener(new f0(this));
        r rVar = new r(this);
        this.f11195v = rVar;
        rVar.i();
        this.f11196w.A(false);
        this.f11196w.B();
        if (e0.w(this, "IMPORT_IMAGE_TOOLTIP", false)) {
            new Handler(Looper.getMainLooper()).postDelayed(new g0(this), 500L);
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        ih.b.b(getMenuInflater(), this, R.menu.image_fragement_menu, menu, true);
        SearchManager searchManager = new SearchManager(this, this.f11198y, menu, this.f11183j, new b(), true);
        this.f11191r = searchManager;
        searchManager.o(this.f11175b);
        if (e0.w(this, "IMPORT_IMAGE_TOOLTIP", false)) {
            new Handler().post(new r4.i0(this));
        }
        return super.onCreateOptionsMenu(menu);
    }

    @Override // com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(y0 y0Var) {
        to.c.d().u(y0Var);
        h6.a aVar = this.f11186m;
        if (aVar != null) {
            aVar.b();
        }
        B0();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.more_items) {
            this.f11196w.C(this.f11175b);
            return true;
        } else if (itemId == R.id.open_as_pdf) {
            this.f11196w.r(BSMenu.PDF_JPEG, this.f11175b);
            return true;
        } else {
            return super.onOptionsItemSelected(menuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onRefreshView(String str) {
        B0();
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("FILE_URI_KEY", this.f11176c);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        to.c.d().r(this);
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
        to.c.d().w(this);
    }

    public void y0(Configuration configuration) {
        try {
            LinearLayout linearLayout = (LinearLayout) this.f11198y;
            ImageView imageView = (ImageView) findViewById(R.id.empty_image_view);
            if (linearLayout != null) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (configuration.orientation == 2) {
                    linearLayout.setOrientation(0);
                    layoutParams.width = q3.c(SubsamplingScaleImageView.ORIENTATION_180);
                    layoutParams.height = q3.c(160);
                } else {
                    linearLayout.setOrientation(1);
                    layoutParams.width = q3.c(300);
                    layoutParams.height = q3.c(300);
                }
                imageView.setLayoutParams(layoutParams);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void z0() {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        File A = w4.A(this);
        Uri f10 = FileProvider.f(this, getPackageName() + ".provider", A);
        this.f11176c = f10;
        w4.M(this, intent, f10);
        intent.putExtra("output", this.f11176c);
        startActivityForResult(intent, 2);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(p0 p0Var) {
        to.c.d().u(p0Var);
        E0();
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(o0 o0Var) {
        q S1;
        to.c.d().u(o0Var);
        if (this.f11175b != null && (S1 = CVDatabaseHandler.c2().S1(this.f11175b.A())) != null) {
            this.f11175b.g0(S1.D());
        }
        E0();
    }

    /* loaded from: classes.dex */
    class b implements SearchManager.c {
        b() {
            ImageActivity.this = r1;
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public long a() {
            return 0L;
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public void b() {
            ImageActivity.this.F0();
            ImageActivity.this.f11196w.A(true);
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public void c() {
            ImageActivity.this.B0();
            ImageActivity.this.f11196w.A(false);
        }

        @Override // com.cv.docscanner.common.SearchManager.c
        public void d(int i10) {
        }
    }
}
