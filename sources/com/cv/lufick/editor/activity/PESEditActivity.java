package com.cv.lufick.editor.activity;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.ImageActivity;
import com.cv.docscanner.activity.SignatureImportActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.StickerOpenMode;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.common.helper.d4;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.u4;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.misc.ExportModeEnum;
import com.cv.lufick.common.misc.a1;
import com.cv.lufick.common.misc.i;
import com.cv.lufick.common.misc.i0;
import com.cv.lufick.common.misc.l0;
import com.cv.lufick.common.misc.n0;
import com.cv.lufick.common.misc.q0;
import com.cv.lufick.common.misc.r0;
import com.cv.lufick.common.misc.u0;
import com.cv.lufick.common.misc.y0;
import com.cv.lufick.common.model.EDITING_MODE;
import com.cv.lufick.common.model.Single_Document;
import com.cv.lufick.common.model.o;
import com.cv.lufick.common.model.q;
import com.cv.lufick.common.model.y;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.StickerModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.BaseSurfaceView;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.ironsource.d9;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.s9;
import h6.p;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import m7.m;
import o2.b;
import o7.e;
import org.greenrobot.eventbus.ThreadMode;
import t6.n;
import t6.r;
import t6.s;
import t6.u;
import to.c;
import u6.t;
import u6.v;
import u6.w;
import u6.x;
import w7.h;
import w7.j;
/* loaded from: classes2.dex */
public class PESEditActivity extends t6.a implements b.h, e.g, e.i, p.b {

    /* renamed from: c */
    public BaseSurfaceView f14028c;

    /* renamed from: d */
    public k f14029d;

    /* renamed from: e */
    com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e f14030e;

    /* renamed from: f */
    private w7.e f14031f;

    /* renamed from: h */
    Activity f14033h;

    /* renamed from: i */
    public u4 f14034i;

    /* renamed from: k */
    TextView f14036k;

    /* renamed from: l */
    public com.cv.lufick.editor.activity.a f14037l;

    /* renamed from: m */
    z7.b f14038m;

    /* renamed from: n */
    private LinearLayout f14039n;

    /* renamed from: o */
    private LinearLayout f14040o;

    /* renamed from: p */
    private LinearLayout f14041p;

    /* renamed from: q */
    ImageView f14042q;

    /* renamed from: r */
    ImageView f14043r;

    /* renamed from: s */
    int f14044s;

    /* renamed from: t */
    public o7.a f14045t;

    /* renamed from: g */
    public String f14032g = "PESEditActivity";

    /* renamed from: j */
    public String f14035j = "SHOW_HINT_FOR_FILTER";

    /* loaded from: classes2.dex */
    public class a implements MaterialDialog.k {
        a() {
            PESEditActivity.this = r1;
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            materialDialog.dismiss();
        }
    }

    /* loaded from: classes2.dex */
    public class b implements MaterialDialog.k {
        b() {
            PESEditActivity.this = r1;
        }

        @Override // com.afollestad.materialdialogs.MaterialDialog.k
        public void a(MaterialDialog materialDialog, DialogAction dialogAction) {
            PESEditActivity.this.c0();
        }
    }

    static {
        w4.i1();
    }

    private Bitmap Z(Bitmap bitmap) {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e eVar;
        int width = this.f14037l.f14050b.getWidth();
        int height = this.f14037l.f14050b.getHeight();
        if (width > 0 && height > 0 && (eVar = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e) w().e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e.class)) != null && eVar.e() != null) {
            if (eVar.e().f44946e == 121322) {
                height = width;
                width = height;
            }
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, width, height, false);
            e0.T(bitmap);
            return createScaledBitmap;
        }
        return bitmap;
    }

    public void c0() {
        if (this.f14037l.f14050b.f13913e == EDITING_MODE.DEFAULT_PHOTO_EDITING) {
            c.d().p(new u0(this.f14037l.m().B()));
        }
        finish();
    }

    private String f0() {
        return q3.e(R.string.saving_dots) + "\n" + q3.e(R.string.title_pdf_page_quality) + " : " + i.b().getName();
    }

    public /* synthetic */ File i0(Bitmap bitmap) {
        File R;
        Exception e10;
        FileOutputStream fileOutputStream;
        try {
            int i10 = this.f14044s;
            if (i10 == 4) {
                Bitmap c10 = com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.c.c(w(), com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.c.g(bitmap), com.cv.lufick.editor.docscannereditor.ext.internal.cmp.surface.c.d());
                if (c10 != null) {
                    return SignatureImportActivity.Z(this.f14033h, s9.K(this.f14033h, c10, true).getPath());
                }
                throw new DSException(q3.e(R.string.unable_to_process_request), false);
            }
            Closeable closeable = null;
            if (i10 != 121) {
                return null;
            }
            try {
                R = w4.R(d9.D);
            } catch (Throwable th2) {
                th = th2;
                closeable = 121;
            }
            try {
                fileOutputStream = new FileOutputStream(R);
                try {
                } catch (Exception e11) {
                    e10 = e11;
                    o6.a.h(e10);
                    Toast.makeText(this, q3.e(R.string.unable_to_process_request), 0).show();
                    w4.q(fileOutputStream);
                    if (bitmap != null) {
                        bitmap.recycle();
                    }
                    return R;
                }
            } catch (Exception e12) {
                e10 = e12;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                w4.q(closeable);
                if (bitmap != null) {
                    bitmap.recycle();
                }
                throw th;
            }
            if (bitmap != null) {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                w4.q(fileOutputStream);
                bitmap.recycle();
                return R;
            }
            throw new FileNotFoundException();
        } catch (Exception e13) {
            throw e13;
        } catch (Throwable th4) {
            throw o6.a.l(th4);
        }
    }

    public /* synthetic */ Object j0(MaterialDialog materialDialog, m2.e eVar) {
        materialDialog.dismiss();
        if (!eVar.m() && eVar.j() != null && ((File) eVar.j()).exists()) {
            int i10 = this.f14044s;
            if (i10 != 4 && i10 != 101) {
                if (i10 == 121) {
                    s0((File) eVar.j());
                    return null;
                }
                return null;
            }
            t0((File) eVar.j());
            return null;
        } else if (eVar.i() != null) {
            Toast.makeText(this, o6.a.h(eVar.i()), 0).show();
            return null;
        } else {
            return null;
        }
    }

    public /* synthetic */ void k0(MaterialDialog materialDialog, DialogAction dialogAction) {
        r0(ExportModeEnum.HIGH_Q, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x004d A[Catch: all -> 0x014a, TRY_LEAVE, TryCatch #4 {all -> 0x014a, blocks: (B:60:0x0008, B:62:0x000e, B:63:0x001a, B:65:0x001e, B:79:0x004d, B:80:0x00e2, B:81:0x00fb, B:83:0x00ff, B:85:0x0119, B:86:0x0122, B:87:0x012b, B:90:0x0134, B:91:0x013a, B:71:0x0028, B:73:0x0033, B:93:0x013c, B:75:0x003a, B:77:0x0045, B:92:0x013b, B:94:0x013d, B:95:0x0149), top: B:111:0x0008, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0134 A[Catch: all -> 0x014a, TRY_ENTER, TryCatch #4 {all -> 0x014a, blocks: (B:60:0x0008, B:62:0x000e, B:63:0x001a, B:65:0x001e, B:79:0x004d, B:80:0x00e2, B:81:0x00fb, B:83:0x00ff, B:85:0x0119, B:86:0x0122, B:87:0x012b, B:90:0x0134, B:91:0x013a, B:71:0x0028, B:73:0x0033, B:93:0x013c, B:75:0x003a, B:77:0x0045, B:92:0x013b, B:94:0x013d, B:95:0x0149), top: B:111:0x0008, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ java.io.File l0(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l r18, com.cv.lufick.common.helper.k3 r19, com.cv.lufick.common.misc.ExportModeEnum r20) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.editor.activity.PESEditActivity.l0(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l, com.cv.lufick.common.helper.k3, com.cv.lufick.common.misc.ExportModeEnum):java.io.File");
    }

    public /* synthetic */ Object m0(k3 k3Var, l lVar, boolean z10, m2.e eVar) {
        k3Var.e();
        c.d().p(new y0());
        c.d().p(new r0());
        c.d().p(new n0());
        c.d().p(new a1());
        c.d().p(new l0());
        c.d().p(new i0());
        c.d().p(new u0(lVar.f14704o));
        c.d().p(new q0());
        w4.f13630f = true;
        if (!eVar.m()) {
            w4.v("PESEditActivity: saving image success:" + e0.h(((File) eVar.j()).getPath()));
            i6.a.b();
            if (this.f14037l.p()) {
                this.f14037l.G();
                g0();
                return null;
            }
            ArrayList<com.cv.lufick.common.model.p> arrayList = new ArrayList<>();
            arrayList.add(lVar.f14705p);
            o oVar = this.f14037l.f14050b;
            Single_Document single_Document = oVar.f13914f;
            if (single_Document == Single_Document.SHARE) {
                com.cv.lufick.pdfpreviewcompress.helper.b.a(new y(this).i(arrayList).l(PDFOperation.SHARE).n(true));
            } else if (single_Document == Single_Document.SAVE) {
                com.cv.lufick.pdfpreviewcompress.helper.b.a(new y(this).i(arrayList).l(PDFOperation.SAVE_AS_PDF).n(true));
            } else if (oVar.f13913e == EDITING_MODE.PHOTO_ID_CARD_EDITING) {
                ImageActivity.J0(this.f14033h, oVar.a(), lVar.f14703n, EDITING_MODE.DEFAULT_PHOTO_EDITING);
            } else if (z10) {
                p0(lVar.f14704o);
            } else if (oVar.f13918j) {
                w0(lVar.f14705p, lVar.f14703n);
            } else {
                v0();
            }
            w4.i(com.cv.lufick.common.helper.c.d());
            com.cv.lufick.common.helper.a1.c(this.f14037l.f14050b.a(), this);
            finish();
            return null;
        }
        Toast.makeText(this.f14033h, o6.a.h(eVar.i()), 1).show();
        return null;
    }

    public /* synthetic */ void n0(View view) {
        this.f14037l.f14050b.f13914f = Single_Document.SHARE;
        r0(ExportModeEnum.HIGH_Q, false);
    }

    public /* synthetic */ void o0(View view) {
        this.f14037l.f14050b.f13914f = Single_Document.SAVE;
        r0(ExportModeEnum.HIGH_Q, false);
    }

    private void q0(File file) {
        p pVar = new p();
        Bundle bundle = new Bundle();
        bundle.putString("PATH", file.getPath());
        bundle.putBoolean("IS_IMPORT_FROM_GALLERY", true);
        pVar.setArguments(bundle);
        pVar.show(getSupportFragmentManager().q(), "ExternalIntentPdfToImage");
    }

    private void u0() {
        if (!this.f14037l.p() && this.f14037l.f14050b.f13913e == EDITING_MODE.DOCUMENT_PHOTO_EDITING) {
            this.f14039n.setVisibility(0);
        } else {
            this.f14039n.setVisibility(8);
        }
        this.f14040o.setOnClickListener(new r(this));
        this.f14041p.setOnClickListener(new s(this));
    }

    private void w0(com.cv.lufick.common.model.p pVar, long j10) {
        if (pVar == null) {
            return;
        }
        if (j10 == 0) {
            try {
                j10 = CVDatabaseHandler.c2().W1(pVar.B());
            } catch (Exception e10) {
                String h10 = o6.a.h(e10);
                w4.v("PESEditActivity batchEditorIntent error = " + h10);
                return;
            }
        }
        q S1 = CVDatabaseHandler.c2().S1(j10);
        if (S1 == null) {
            return;
        }
        com.cv.lufick.common.model.c cVar = new com.cv.lufick.common.model.c();
        cVar.i(S1);
        cVar.j(pVar);
        cVar.f13797i = e0(pVar, j10);
        cVar.f13799k = "PESEditActivity";
        Intent intent = new Intent(this.f14033h, com.cv.lufick.common.helper.c.f13334k);
        intent.setFlags(131072);
        intent.putExtra("BATCH_EDITOR_DATA", cVar);
        startActivity(intent);
    }

    public void b0() {
        if (!((l) w().e(l.class)).D() && !w().i()) {
            c0();
        } else {
            new MaterialDialog.e(this).k(R.string.exit_warning).L(R.string.exit).K(new b()).E(R.string.cancel).I(new a()).P();
        }
    }

    public com.cv.lufick.editor.activity.a d0() {
        return this.f14037l;
    }

    @Override // o2.b.h
    public void e(o2.b bVar, int i10) {
        o7.a aVar = this.f14045t;
        if (aVar != null) {
            aVar.a(i10);
            this.f14045t = null;
        }
    }

    public int e0(com.cv.lufick.common.model.p pVar, long j10) {
        try {
            long B = pVar.B();
            Iterator<com.cv.lufick.common.model.p> it2 = CVDatabaseHandler.c2().s1(j10).iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                if (it2.next().B() == B) {
                    return i10;
                }
                i10++;
            }
            return 0;
        } catch (Exception e10) {
            o6.a.h(e10);
            return 0;
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onAcceptClicked(t tVar) {
        this.f14029d.h(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.j, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i10, int i11, Intent intent) {
        File file;
        File q10;
        super.onActivityResult(i10, i11, intent);
        this.f14044s = i10;
        if (i11 == -1) {
            if (i10 == 121) {
                ArrayList<Uri> a10 = NewGalleryActivity.f14978y.a(intent);
                if (a10.size() == 1 && (q10 = e0.q(a10.get(a10.size() - 1))) != null && q10.exists()) {
                    q0(q10);
                }
            } else if (i10 == 4) {
                if (intent == null) {
                    Toast.makeText(this, q3.e(R.string.unable_to_process_request), 0).show();
                    return;
                }
                ArrayList<Uri> a11 = NewGalleryActivity.f14978y.a(intent);
                if (a11 != null && a11.size() > 0) {
                    file = e0.q(a11.get(a11.size() - 1));
                } else {
                    file = null;
                }
                if (file != null && file.exists()) {
                    q0(file);
                } else {
                    Toast.makeText(this, q3.e(R.string.file_not_found), 0).show();
                }
            } else if (i10 == 101 && intent != null && intent.getExtras() != null && intent.getExtras().getString("SIGNATURE_SELECTION") != null) {
                t0(new File(intent.getExtras().getString("SIGNATURE_SELECTION")));
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f14029d.e() instanceof m) {
            this.f14029d.l();
        } else if (this.f14029d.e().l()) {
            this.f14029d.j();
        } else {
            this.f14029d.i();
        }
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onCancelClicked(u6.r rVar) {
        e0.L(this);
        this.f14029d.h(true);
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onCloseClicked(u6.s sVar) {
        if (((l) w().e(l.class)).E()) {
            c0();
        } else {
            b0();
        }
    }

    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.appcompat.app.d, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // t6.a, com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        k2.f13491a = null;
        super.onCreate(bundle);
        w4.v("PESEditActivity started");
        this.isAutoThemeChangeAllowed = false;
        d4.a(this);
        w4.i1();
        setContentView(R.layout.pes_editor_main_activity);
        this.f14033h = this;
        this.f14028c = (BaseSurfaceView) N(R.id.editorImageView);
        w().j(this);
        this.f14029d = (k) w().g(k.class);
        this.f14030e = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e) w().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e.class);
        this.f14039n = (LinearLayout) findViewById(R.id.single_doc_layout);
        this.f14040o = (LinearLayout) findViewById(R.id.share_layout);
        this.f14041p = (LinearLayout) findViewById(R.id.save_layout);
        this.f14042q = (ImageView) findViewById(R.id.share_pdf_icon);
        this.f14043r = (ImageView) findViewById(R.id.save_pdf_icon);
        this.f14042q.setImageDrawable(k2.o(CommunityMaterial.Icon3.cmd_share, 28).D(5).k(com.lufick.globalappsmodule.theme.b.f30223g));
        this.f14043r.setImageDrawable(k2.o(CommunityMaterial.Icon.cmd_content_save, 28).D(6).k(com.lufick.globalappsmodule.theme.b.f30223g));
        com.cv.lufick.editor.activity.a aVar = new com.cv.lufick.editor.activity.a(this);
        this.f14037l = aVar;
        if (aVar.q()) {
            return;
        }
        this.f14034i = new u4(this);
        this.f14031f = new w7.e(this);
        this.f14036k = (TextView) N(R.id.debug_info);
        this.f14038m = new z7.b(this);
        if (this.f14037l.f14050b.e()) {
            RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.blank_screen_for_corp_rotate);
            relativeLayout.setVisibility(0);
            new Handler(Looper.myLooper()).postDelayed(new n(relativeLayout), 500L);
        }
        q6.e.a();
        g0();
        u0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // t6.a, com.cv.lufick.common.activity.b, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onDestroy() {
        this.f14031f = null;
        l.e();
        super.onDestroy();
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMenuStateLeave(x xVar) {
        k kVar = this.f14029d;
        if (kVar == null) {
            return;
        }
        a0(kVar.e());
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMessageEvent(w wVar) {
        k kVar = this.f14029d;
        if (kVar == null) {
            return;
        }
        a0(kVar.e());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // t6.a, com.cv.lufick.common.activity.b, androidx.fragment.app.j, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // t6.a, com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onSaveClicked(v vVar) {
        c.d().u(vVar);
        this.f14037l.f14050b.f13914f = Single_Document.NONE;
        r0(i.b(), false);
    }

    @Override // t6.a, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStart() {
        super.onStart();
        if (!s().k(this)) {
            s().r(this);
        }
        s().r(this.f14031f);
        c.d().r(this);
    }

    @Override // t6.a, androidx.appcompat.app.d, androidx.fragment.app.j, android.app.Activity
    public void onStop() {
        super.onStop();
        if (s().k(this)) {
            s().w(this);
        }
        s().w(this.f14031f);
        c.d().w(this);
    }

    @Override // h6.p.b
    public void p(Bitmap bitmap, String str) {
        r2.j("Signature image size:" + e0.a(bitmap), 3);
        m2.e.d(new t6.t(this, bitmap)).g(new u(this, w4.B1(this.f14033h)), m2.e.f48664k);
    }

    void p0(long j10) {
        com.cv.lufick.common.model.p O1 = CVDatabaseHandler.c2().O1(j10, false);
        if (O1 != null) {
            Intent intent = new Intent(this, com.cv.lufick.common.helper.c.f13330g);
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(String.valueOf(O1.B()));
            intent.putStringArrayListExtra(w4.f13625a, arrayList);
            intent.putExtra(w4.f13626b, this.f14037l.m().z());
            startActivity(intent);
        }
    }

    public void r0(ExportModeEnum exportModeEnum, boolean z10) {
        if (this.f14038m.a()) {
            this.f14038m.b();
            return;
        }
        k3 j10 = new k3(this).j();
        j10.a(2);
        l lVar = (l) w().g(l.class);
        w4.v("PESEditActivity: start saving image" + e0.h(l.m()));
        m2.e.d(new t6.p(this, lVar, j10, exportModeEnum)).g(new t6.q(this, j10, lVar, z10), m2.e.f48664k);
    }

    void s0(File file) {
        StickerModel stickerModel = new StickerModel(file);
        stickerModel.f14118e = false;
        stickerModel.f14119f = false;
        ((k) w().g(k.class)).z(new m7.o(stickerModel, StickerOpenMode.ADD_PHOTO));
    }

    @Override // com.lufick.globalappsmodule.theme.a
    public void setThemeStyles() {
        super.setThemeStyles();
        if (com.lufick.globalappsmodule.theme.b.g(com.lufick.globalappsmodule.theme.b.f30229m)) {
            setTheme(R.style.StatusBarDarkWithBGColorStyle);
        } else {
            setTheme(R.style.StatusBarLightWithBGColorStyle);
        }
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void showTextureCount(w7.i iVar) {
        TextView textView = this.f14036k;
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void showToast(j jVar) {
        try {
            Toast.makeText(this, jVar.f54160a, 1).show();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    void t0(File file) {
        StickerModel stickerModel = new StickerModel(file);
        stickerModel.f14118e = false;
        ((k) w().g(k.class)).z(new m7.o(stickerModel, StickerOpenMode.SIGNATURE));
    }

    @to.l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMenuStateLeave(u6.u uVar) {
        k kVar = this.f14029d;
        if (kVar == null) {
            return;
        }
        a0(kVar.e());
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void onMessageEvent(com.cv.lufick.common.misc.e0 e0Var) {
        w4.Y(this, q3.e(R.string.save_changes), q3.e(R.string.all_progress_will_save)).M(q3.e(R.string.yes_save_now)).F(q3.e(R.string.f11023no)).K(new t6.o(this)).P();
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void showToast(com.cv.lufick.common.misc.m mVar) {
        String str = mVar.f13736a;
        if (str != null) {
            Toast.makeText(this, str, 1).show();
        }
    }

    @Override // o7.e.i
    public void E() {
    }

    public void g0() {
    }

    public void v0() {
    }

    @Override // o7.e.g
    public void C(Bundle bundle) {
    }

    public void a0(n7.a aVar) {
    }

    @to.l(threadMode = ThreadMode.MAIN)
    public void showHideGLProgress(h hVar) {
    }

    @Override // o2.b.h
    public void z(o2.b bVar) {
    }
}
