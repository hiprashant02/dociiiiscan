package l4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.pdf.PdfRenderer;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.widget.Toast;
import com.afollestad.materialdialogs.DialogAction;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.lufick.advancepdfpreview.helper.x2;
import com.cv.lufick.common.app_enums.BSMenu;
import com.cv.lufick.common.app_enums.TRANSFER_TYPE;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.common.helper.e0;
import com.cv.lufick.common.helper.i4;
import com.cv.lufick.common.helper.m0;
import com.cv.lufick.common.helper.m3;
import com.cv.lufick.common.helper.o4;
import com.cv.lufick.common.helper.p0;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.helper.y0;
import com.cv.lufick.common.misc.n0;
import com.cv.lufick.common.model.b0;
import com.cv.lufick.common.model.q;
import com.cv.lufick.pdfeditor.WEditorActivity;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import g5.e7;
import g5.h6;
import g5.j8;
import g5.r0;
import g5.t0;
import g5.v3;
import h6.k;
import j6.j;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import n5.p;
/* compiled from: DMDocumentUiHelper.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    AppMainActivity f48249a;

    /* renamed from: b  reason: collision with root package name */
    p0 f48250b;

    /* renamed from: c  reason: collision with root package name */
    r0 f48251c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DMDocumentUiHelper.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f48252a;

        static {
            int[] iArr = new int[BSMenu.values().length];
            f48252a = iArr;
            try {
                iArr[BSMenu.VIEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f48252a[BSMenu.DELETE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f48252a[BSMenu.RENAME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f48252a[BSMenu.SAVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f48252a[BSMenu.COMPRESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f48252a[BSMenu.SHARE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f48252a[BSMenu.SEND_TO_ME.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f48252a[BSMenu.MOVE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f48252a[BSMenu.COPY.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f48252a[BSMenu.LOCK_MENU.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f48252a[BSMenu.ADD_TO_HOME_SCREEN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f48252a[BSMenu.ADD_PAGE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f48252a[BSMenu.EDIT.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f48252a[BSMenu.EDIT_PDF.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f48252a[BSMenu.ADVANCED_EDIT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f48252a[BSMenu.FAVOURITE.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f48252a[BSMenu.TIME_DATE_SETTING.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f48252a[BSMenu.ADD_TAG.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f48252a[BSMenu.SAVE_TO_CLOUD.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f48252a[BSMenu.PDF_TO_IMAGE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    public i(AppMainActivity appMainActivity, p0 p0Var, r0 r0Var) {
        this.f48249a = appMainActivity;
        this.f48250b = p0Var;
        this.f48251c = r0Var;
    }

    private void B(q qVar) {
        Intent intent = new Intent(this.f48249a, WEditorActivity.class);
        ArrayList arrayList = new ArrayList();
        File h10 = qVar.h(this.f48249a);
        if (h10 != null && h10.exists()) {
            arrayList.add(h10.getPath());
        }
        if (!arrayList.isEmpty()) {
            intent.putExtra("PATH_LIST", arrayList);
            intent.putExtra("FOLDER_ID", qVar.A());
        }
        this.f48249a.startActivity(intent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0024, code lost:
        if (r1 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0026, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0030, code lost:
        if (r1 == null) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0033, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int i(java.io.File r4) {
        /*
            r0 = 0
            r1 = 0
            java.lang.String r2 = r4.getName()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            java.lang.String r3 = ".pdf"
            boolean r2 = r2.endsWith(r3)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            if (r2 == 0) goto L24
            com.lowagie.text.pdf.w2 r2 = new com.lowagie.text.pdf.w2     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            java.lang.String r4 = r4.getPath()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            int r4 = r2.C0()     // Catch: java.lang.Throwable -> L1e java.lang.Exception -> L21
            r0 = r4
            r1 = r2
            goto L24
        L1e:
            r4 = move-exception
            r1 = r2
            goto L34
        L21:
            r4 = move-exception
            r1 = r2
            goto L2d
        L24:
            if (r1 == 0) goto L33
        L26:
            r1.close()
            goto L33
        L2a:
            r4 = move-exception
            goto L34
        L2c:
            r4 = move-exception
        L2d:
            o6.a.h(r4)     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L33
            goto L26
        L33:
            return r0
        L34:
            if (r1 == 0) goto L39
            r1.close()
        L39:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: l4.i.i(java.io.File):int");
    }

    private void j(j jVar, q qVar) {
        String e10 = q3.e(R.string.favourite);
        CommunityMaterial.Icon2 icon2 = CommunityMaterial.Icon2.cmd_heart_outline;
        if (qVar.z() == 1) {
            icon2 = CommunityMaterial.Icon2.cmd_heart;
            e10 = q3.e(R.string.unfavourite);
        }
        LinkedList linkedList = new LinkedList();
        BSMenu bSMenu = BSMenu.MORE;
        l6.c cVar = new l6.c(bSMenu, bSMenu.title(), m6.e.l(CommunityMaterial.Icon.cmd_dots_vertical_circle));
        BSMenu bSMenu2 = BSMenu.MOVE;
        linkedList.add(new l6.g(new l6.c(bSMenu2, bSMenu2.title(), m6.e.l(CommunityMaterial.Icon.cmd_cursor_move), true)));
        BSMenu bSMenu3 = BSMenu.COPY;
        linkedList.add(new l6.g(new l6.c(bSMenu3, bSMenu3.title(), m6.e.l(CommunityMaterial.Icon.cmd_content_copy), true)));
        linkedList.add(new l6.g(new l6.c(BSMenu.FAVOURITE, e10, m6.e.l(icon2), true)));
        BSMenu bSMenu4 = BSMenu.RENAME;
        linkedList.add(new l6.g(new l6.c(bSMenu4, bSMenu4.title(), m6.e.l(CommunityMaterial.Icon3.cmd_rename_box), true)));
        BSMenu bSMenu5 = BSMenu.ADD_TAG;
        linkedList.add(new l6.g(new l6.c(bSMenu5, bSMenu5.title(), m6.e.l(CommunityMaterial.Icon3.cmd_tag_plus), true)));
        if (y0.g(qVar)) {
            BSMenu bSMenu6 = BSMenu.ADD_TO_HOME_SCREEN;
            linkedList.add(new l6.g(new l6.c(bSMenu6, bSMenu6.title(), m6.e.l(CommunityMaterial.Icon2.cmd_home_export_outline), true)));
        }
        BSMenu bSMenu7 = BSMenu.TIME_DATE_SETTING;
        linkedList.add(new l6.g(new l6.c(bSMenu7, bSMenu7.title(), m6.e.l(CommunityMaterial.Icon.cmd_calendar), true)));
        jVar.q(cVar, linkedList);
    }

    private void k(q qVar, boolean z10) {
        h6 h6Var = new h6();
        File h10 = qVar.h(this.f48249a);
        HashSet<Uri> hashSet = new HashSet<>();
        hashSet.add(Uri.fromFile(h10));
        h6Var.f43127a = hashSet;
        h6Var.f43129c = CVDatabaseHandler.c2().F1(qVar.g());
        h6Var.f43130d = qVar.D();
        new x2(this.f48249a).k(h6Var, new h(this, z10, qVar));
    }

    private void l(BSMenu bSMenu, int i10, q qVar) {
        switch (a.f48252a[bSMenu.ordinal()]) {
            case 1:
                if (!t0.b.s(this.f48249a, qVar)) {
                    w4.z1(this.f48249a, q3.e(R.string.not_a_valid_doc));
                    return;
                } else if (y0.g(qVar)) {
                    p0.j(this.f48249a, qVar, null);
                    return;
                } else {
                    o4.j(m(this.f48249a, qVar).getAbsolutePath(), this.f48249a);
                    return;
                }
            case 2:
                ArrayList<q> arrayList = new ArrayList<>();
                arrayList.add(qVar);
                this.f48251c.b0(this.f48249a, arrayList, null, null);
                return;
            case 3:
                this.f48251c.f0(qVar, i10);
                return;
            case 4:
                if (!t0.b.s(this.f48249a, qVar)) {
                    w4.z1(this.f48249a, q3.e(R.string.not_a_valid_doc));
                    return;
                }
                ArrayList<File> arrayList2 = new ArrayList<>();
                if (y0.g(qVar)) {
                    p0.j(this.f48249a, qVar, PDFOperation.SAVE_AS_PDF);
                    return;
                }
                arrayList2.add(m(this.f48249a, qVar));
                y(arrayList2);
                return;
            case 5:
                if (!t0.b.s(this.f48249a, qVar)) {
                    w4.z1(this.f48249a, q3.e(R.string.not_a_valid_doc));
                    return;
                } else if (y0.g(qVar)) {
                    p0.j(this.f48249a, qVar, PDFOperation.COMPRESS);
                    return;
                } else {
                    return;
                }
            case 6:
                if (!t0.b.s(this.f48249a, qVar)) {
                    w4.z1(this.f48249a, q3.e(R.string.not_a_valid_doc));
                    return;
                } else if (y0.g(qVar)) {
                    p0.j(this.f48249a, qVar, PDFOperation.SHARE);
                    return;
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    File m10 = m(this.f48249a, qVar);
                    arrayList3.add(m10);
                    SuccessInfoModel successInfoModel = new SuccessInfoModel(q3.e(R.string.shared_successfully));
                    successInfoModel.setFileName(m10.getName());
                    successInfoModel.setThumbFile(m10.getAbsolutePath());
                    o4.n(arrayList3, this.f48249a, successInfoModel);
                    return;
                }
            case 7:
                if (!t0.b.s(this.f48249a, qVar)) {
                    w4.z1(this.f48249a, q3.e(R.string.not_a_valid_doc));
                    return;
                }
                i4 i4Var = new i4();
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(m(this.f48249a, qVar));
                i4Var.j(this.f48249a, new e(this, arrayList4));
                return;
            case 8:
                e7.i(this.f48249a, e0.z(qVar), TRANSFER_TYPE.MOVE);
                return;
            case 9:
                if (!t0.b.s(this.f48249a, qVar)) {
                    w4.z1(this.f48249a, q3.e(R.string.not_a_valid_doc));
                    return;
                } else {
                    e7.i(this.f48249a, e0.z(qVar), TRANSFER_TYPE.COPY);
                    return;
                }
            case 10:
                this.f48251c.i1(qVar, i10);
                return;
            case 11:
                if (!t0.b.s(this.f48249a, qVar)) {
                    w4.z1(this.f48249a, q3.e(R.string.not_a_valid_doc));
                    return;
                } else if (!v3.D(this.f48249a, String.valueOf(qVar.A()))) {
                    v3.E(this.f48249a, qVar, null, qVar.D());
                    return;
                } else {
                    v3.F(this.f48249a);
                    return;
                }
            case 12:
                if (!t0.b.s(this.f48249a, qVar)) {
                    w4.z1(this.f48249a, q3.e(R.string.not_a_valid_doc));
                    return;
                } else {
                    p0.j(this.f48249a, qVar, PDFOperation.PDF_TOOLKIT);
                    return;
                }
            case 13:
            case 14:
            case 15:
                if (!t0.b.s(this.f48249a, qVar)) {
                    w4.z1(this.f48249a, q3.e(R.string.not_a_valid_doc));
                    return;
                } else {
                    B(qVar);
                    return;
                }
            case 16:
                r0.X(this.f48249a, qVar, i10);
                if (i10 == -1) {
                    r0.x1(this.f48249a, true);
                    return;
                }
                return;
            case 17:
                r0.s1(this.f48249a);
                return;
            case 18:
                r0.M1(this.f48249a, qVar);
                return;
            case 19:
                if (!t0.b.s(this.f48249a, qVar)) {
                    w4.z1(this.f48249a, q3.e(R.string.not_a_valid_doc));
                    return;
                } else {
                    r0.A1(this.f48249a, new long[]{qVar.A()});
                    return;
                }
            case 20:
                if (!t0.b.s(this.f48249a, qVar)) {
                    w4.z1(this.f48249a, q3.e(R.string.not_a_valid_doc));
                    return;
                } else {
                    z(this.f48249a, qVar);
                    return;
                }
            default:
                return;
        }
    }

    public static File m(Activity activity, q qVar) {
        File file = new File(x3.l(), qVar.o());
        try {
            w4.u(qVar.h(activity), file);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return file;
    }

    public static String n(q qVar, Context context) {
        try {
            StringBuilder sb2 = new StringBuilder();
            File h10 = qVar.h(context);
            if (h10 != null) {
                sb2.append(Formatter.formatFileSize(com.cv.lufick.common.helper.c.d(), h10.length()));
            }
            if (!TextUtils.isEmpty(qVar.j())) {
                sb2.append("  |  ");
                sb2.append(w4.N(qVar.j(), false));
            }
            return sb2.toString();
        } catch (Throwable th2) {
            o6.a.h(th2);
            return null;
        }
    }

    public static int o(File file) {
        PdfRenderer pdfRenderer;
        Throwable th2;
        ParcelFileDescriptor parcelFileDescriptor;
        int i10 = 0;
        if (file == null || !file.exists() || file.length() <= 0 || !w4.J(file.getName(), ".pdf")) {
            return 0;
        }
        try {
            parcelFileDescriptor = ParcelFileDescriptor.open(file, 268435456);
            try {
                pdfRenderer = new PdfRenderer(parcelFileDescriptor);
                try {
                    i10 = pdfRenderer.getPageCount();
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        o6.a.h(th2);
                        return i10;
                    } finally {
                        w4.q(parcelFileDescriptor);
                        w4.l(pdfRenderer);
                    }
                }
            } catch (Throwable th4) {
                th2 = th4;
                pdfRenderer = null;
            }
        } catch (Throwable th5) {
            pdfRenderer = null;
            th2 = th5;
            parcelFileDescriptor = null;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q(boolean z10, q qVar, boolean z11, ArrayList arrayList) {
        if (!z10) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(qVar);
            try {
                m0.c(this.f48249a, arrayList2);
                to.c.d().p(new com.cv.lufick.common.misc.r0());
                to.c.d().p(new n0());
            } catch (Throwable unused) {
            }
        }
        if (!arrayList.isEmpty()) {
            x2.w(this.f48249a, arrayList, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r(ArrayList arrayList, String[] strArr) {
        p0.p(this.f48249a, arrayList, strArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s(BSMenu bSMenu, int i10, q qVar, boolean z10) {
        l(bSMenu, i10, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(ArrayList arrayList, b0 b0Var) {
        try {
            c1.a f10 = c1.a.f(this.f48249a, b0Var.f13790a);
            if (f10.c()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    j8.c((File) it2.next(), f10, this.f48249a, false);
                }
                if (f10.c()) {
                    Toast.makeText(this.f48249a, (int) R.string.saved_successfully, 0).show();
                    return;
                }
                return;
            }
            throw DSException.f(b0Var.f13790a.toString(), false);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u(q qVar, MaterialDialog materialDialog, DialogAction dialogAction) {
        k(qVar, materialDialog.s());
        materialDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w(q qVar, int i10) {
        p(BSMenu.RENAME, qVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x(q qVar, int i10, l6.c cVar) {
        p(cVar.f48275a, qVar, i10);
    }

    private void z(AppMainActivity appMainActivity, q qVar) {
        new MaterialDialog.e(appMainActivity).T(q3.e(R.string.pdf_to_image_edit_as_old)).m(q3.e(R.string.click_to_convert_to_image)).f(false).M(q3.e(R.string.f11025ok)).K(new f(this, qVar)).F(q3.e(R.string.close)).I(new g()).h(q3.e(R.string.do_you_want_to_keep_original_document), true, null).P();
    }

    public void A(String str, int i10, q qVar) {
        j jVar = new j(this.f48249a, str);
        jVar.f47003a = true;
        jVar.F(new l4.a(this, qVar, i10));
        jVar.H(k.h(qVar), k.c(qVar, true).L(28).D(5));
        jVar.K(n(qVar, this.f48249a));
        jVar.j(BSMenu.VIEW, m6.e.i(CommunityMaterial.Icon.cmd_book_open_variant, R.color.green_500), false);
        jVar.j(BSMenu.SHARE, m6.e.i(CommunityMaterial.Icon3.cmd_share_variant, R.color.orange_500), false);
        jVar.j(BSMenu.SEND_TO_ME, m6.e.i(CommunityMaterial.Icon.cmd_email, R.color.blue_500), false);
        jVar.j(BSMenu.SAVE, m6.e.i(CommunityMaterial.Icon.cmd_content_save, R.color.pear), false);
        jVar.l(BSMenu.LOCK_MENU, m3.e(qVar), m6.e.i(CommunityMaterial.Icon2.cmd_lock, R.color.yellow_700), false);
        jVar.j(BSMenu.DELETE, m6.e.i(CommunityMaterial.Icon.cmd_delete, R.color.red_500), false);
        jVar.n(new l6.d(0));
        jVar.j(BSMenu.SAVE_TO_CLOUD, m6.e.l(CommunityMaterial.Icon.cmd_cloud_upload_outline), true);
        if (y0.g(qVar)) {
            jVar.j(BSMenu.COMPRESS, m6.e.l(CommunityMaterial.Icon.cmd_arrow_collapse), true);
            jVar.o(new l6.c(BSMenu.EDIT_PDF, r0.S(q3.e(R.string.edit_pdf)), (String) null, m6.e.l(CommunityMaterial.Icon2.cmd_file_document_edit), false), true);
            jVar.j(BSMenu.PDF_TO_IMAGE, m6.e.l(CommunityMaterial.Icon2.cmd_image_area), true);
            jVar.j(BSMenu.ADD_PAGE, m6.e.l(CommunityMaterial.Icon3.cmd_note_plus), true);
        }
        jVar.n(new l6.d(0));
        j(jVar, qVar);
        if (w4.c1() && qVar.L()) {
            jVar.n(new l6.f(q3.e(R.string.large_file_cloud_sync_limit) + TokenAuthenticationScheme.SCHEME_DELIMITER + "500 MB.", -65536).g(m6.e.e(CommunityMaterial.Icon.cmd_cloud_alert)));
        }
        jVar.E(new b(this, qVar, i10));
        jVar.s().show();
    }

    public void p(BSMenu bSMenu, q qVar, int i10) {
        if (m3.h(qVar)) {
            p.E(this.f48249a, qVar, new d(this, bSMenu, i10, qVar));
        } else {
            l(bSMenu, i10, qVar);
        }
    }

    public void y(ArrayList<File> arrayList) {
        this.f48249a.J.q(new c(this, arrayList));
    }
}
