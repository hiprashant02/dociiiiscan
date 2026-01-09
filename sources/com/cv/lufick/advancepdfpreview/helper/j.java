package com.cv.lufick.advancepdfpreview.helper;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.cv.docscanner.R;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.advancepdfpreview.helper.p2;
import com.cv.lufick.common.enums.FileTypeEnum;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.PageLayoutManager;
import com.cv.lufick.pdfpreviewcompress.helper.WatermarkUIHandler;
import com.google.api.client.util.IOUtils;
import g5.d9;
import g5.j8;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Callable;
/* compiled from: AdvancePDFProcessManager.java */
/* loaded from: classes2.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    AdvancePDFActivity f12847a;

    /* renamed from: b  reason: collision with root package name */
    a3 f12848b;

    /* renamed from: c  reason: collision with root package name */
    e2 f12849c;

    public j(AdvancePDFActivity advancePDFActivity, a3 a3Var) {
        this.f12847a = advancePDFActivity;
        this.f12848b = a3Var;
        this.f12849c = advancePDFActivity.f12632d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object A(boolean z10, y2 y2Var, m2.e eVar) {
        if (com.cv.lufick.common.helper.e0.N(this.f12847a)) {
            return null;
        }
        if (eVar.m()) {
            String i10 = o6.a.i(eVar.i(), this.f12847a.j0().toString());
            if (eVar.i() != null && eVar.i().getCause() != null) {
                i10 = i10 + "\n" + eVar.i().getCause().getMessage();
            }
            Toast.makeText(this.f12847a, i10, 1).show();
            return null;
        }
        this.f12847a.f12629a.setRefresh(z10);
        this.f12847a.w0();
        if (!this.f12848b.f12696g.f()) {
            this.f12848b.f12696g.j(true);
            Toast.makeText(this.f12847a, "Nothing to compress", 1).show();
        }
        if (y2Var != null) {
            y2Var.a(null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v7 */
    public /* synthetic */ ArrayList B(boolean z10, boolean z11, com.cv.lufick.common.helper.k3 k3Var) {
        ?? r82;
        File file;
        String str;
        boolean z12;
        boolean z13;
        if (z10) {
            try {
                Iterator<y5.j> it2 = this.f12848b.n().iterator();
                while (it2.hasNext()) {
                    it2.next().f55114j = false;
                }
            } catch (Exception e10) {
                throw e10;
            } catch (Throwable th2) {
                throw o6.a.l(th2);
            }
        }
        int e11 = this.f12848b.f12695f.e();
        ArrayList<y5.j> arrayList = new ArrayList<>();
        if (z11) {
            arrayList = this.f12848b.n();
        } else if (this.f12848b.h() != null) {
            arrayList.add(this.f12848b.h());
        }
        ArrayList<y5.j> arrayList2 = arrayList;
        com.lowagie.text.e0 a10 = this.f12848b.f12696g.a();
        Iterator<y5.j> it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            y5.j next = it3.next();
            if (!com.cv.lufick.common.helper.e0.N(this.f12847a)) {
                ArrayList<y5.m> m10 = next.m();
                if (k3Var != 0 && k3Var.f13494c) {
                    break;
                } else if (next.f55114j) {
                    if (k3Var != 0) {
                        k3Var.b(1, com.cv.lufick.common.helper.q3.e(R.string.applying_changes), true);
                    }
                } else {
                    File z14 = next.z();
                    next.h();
                    if ((e11 > 0 && e11 < 100) || this.f12848b.f12695f.h()) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(e11);
                        sb2.append("___compression");
                        if (this.f12848b.f12695f.h()) {
                            str = "___high";
                        } else {
                            str = "";
                        }
                        sb2.append(str);
                        File i10 = next.i(sb2.toString());
                        long length = z14.length();
                        if (!x(i10)) {
                            z12 = true;
                            new z2(this.f12847a).b(z14, i10, next.i("compression_advanced"), this.f12848b.f12695f, k3Var);
                            v5.b bVar = this.f12848b.f12696g;
                            if (length > i10.length()) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            bVar.j(z13);
                            file = i10;
                        } else {
                            z12 = true;
                            file = i10;
                        }
                        if (!x(file)) {
                            file = z14;
                        }
                        next.e(file);
                        r82 = z12;
                    } else {
                        r82 = 1;
                        file = z14;
                    }
                    if (m10 != null && !m10.isEmpty()) {
                        File i11 = next.i("page_rearrangement");
                        L(file, i11, m10);
                        if (x(i11)) {
                            file = i11;
                        }
                        next.e(file);
                    }
                    if (a10 != null) {
                        File i12 = next.i("page_size_adjustment");
                        t(file, i12, a10);
                        if (x(i12)) {
                            file = i12;
                        }
                        next.e(file);
                    }
                    if (!next.f55117m.isEmpty()) {
                        File i13 = next.i("page_add_at_last");
                        l(file, i13, next.f55117m);
                        if (x(i13)) {
                            file = i13;
                        }
                        next.e(file);
                    }
                    if (this.f12848b.f12696g.f53883d) {
                        File i14 = next.i("watermark");
                        new com.cv.lufick.common.helper.a3(WatermarkUIHandler.PDFType.ORIGINAL_PDF).a(file.getPath(), i14.getPath(), this.f12847a, k3Var);
                        if (x(i14)) {
                            file = i14;
                        }
                        next.e(file);
                    }
                    if (!TextUtils.isEmpty(this.f12848b.f12694e.f55119b) && !TextUtils.isEmpty(this.f12848b.f12694e.f55118a)) {
                        File i15 = next.i("pdf_link");
                        q(file, i15);
                        if (x(i15)) {
                            file = i15;
                        }
                        next.e(file);
                    }
                    next.g(file);
                    next.f55114j = r82;
                    if (k3Var != 0) {
                        k3Var.b(r82, com.cv.lufick.common.helper.q3.e(R.string.applying_changes), r82);
                    }
                }
            } else {
                break;
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ArrayList C(com.cv.lufick.common.helper.k3 k3Var, y5.a aVar, m2.e eVar) {
        try {
            ArrayList arrayList = (ArrayList) eVar.j();
            if (arrayList != null && !arrayList.isEmpty()) {
                com.cv.lufick.common.helper.e0.c(com.cv.lufick.common.helper.x3.s());
                if (!com.cv.lufick.common.helper.e0.N(this.f12847a)) {
                    HashSet hashSet = new HashSet();
                    Iterator it2 = arrayList.iterator();
                    int i10 = 1;
                    while (it2.hasNext()) {
                        y5.j jVar = (y5.j) it2.next();
                        jVar.f55116l = null;
                        jVar.f55115k = new ArrayList<>();
                        if (!k3Var.f13494c && !com.cv.lufick.common.helper.e0.N(this.f12847a)) {
                            String p10 = jVar.p(false);
                            if (hashSet.contains(p10)) {
                                i10++;
                                p10 = p10 + "_" + i10;
                            }
                            hashSet.add(p10);
                            if (aVar.f55067a == FileTypeEnum.IMAGE) {
                                k3Var.f13504m = true;
                                if (aVar.f55074h) {
                                    d9 d9Var = new d9(this.f12847a, jVar.f55115k);
                                    d9Var.f42984h = jVar.p(false);
                                    jVar.f55115k.add(d9Var.h(jVar.l(), jVar.p(false)));
                                } else {
                                    jVar.f55115k = J(jVar.l(), k3Var, p10);
                                }
                                k3Var.f13504m = false;
                                k3Var.b(1, com.cv.lufick.common.helper.q3.e(R.string.please_wait) + "\n" + com.cv.lufick.common.helper.q3.e(R.string.converting_pdf_to_image), true);
                            } else {
                                File file = new File(com.cv.lufick.common.helper.x3.s(), p10 + ".pdf");
                                File l10 = jVar.l();
                                if (l10.exists() && l10.length() > 0) {
                                    com.cv.lufick.common.helper.w4.u(l10, file);
                                    jVar.f55116l = file;
                                    k3Var.b(1, com.cv.lufick.common.helper.q3.e(R.string.please_wait), true);
                                }
                            }
                        }
                    }
                    if (aVar.i() && !TextUtils.isEmpty(aVar.f55068b)) {
                        com.cv.lufick.common.helper.w4.E(com.cv.lufick.common.helper.x3.p());
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            y5.j jVar2 = (y5.j) it3.next();
                            if (com.cv.lufick.common.helper.e0.N(this.f12847a)) {
                                break;
                            }
                            k3Var.b(1, com.cv.lufick.common.helper.q3.e(R.string.encrypting), true);
                            String c10 = com.cv.lufick.common.helper.f3.c(jVar2.f55116l.getPath(), aVar.f55068b);
                            File file2 = jVar2.f55116l;
                            if (file2 != null && file2.getPath().contains(com.cv.lufick.common.helper.x3.s())) {
                                com.cv.lufick.common.helper.e0.f(jVar2.f55116l);
                            }
                            jVar2.f55116l = new File(c10);
                            com.cv.lufick.common.helper.r2.j("Encrypted PDF file: info-\n" + com.cv.lufick.common.helper.e0.h(c10), 3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        y5.j jVar3 = (y5.j) it4.next();
                        if (com.cv.lufick.common.helper.e0.N(this.f12847a)) {
                            break;
                        }
                        ArrayList<File> arrayList3 = jVar3.f55115k;
                        if (arrayList3 != null && !arrayList3.isEmpty()) {
                            arrayList2.addAll(jVar3.f55115k);
                        }
                        File file3 = jVar3.f55116l;
                        if (file3 != null) {
                            arrayList2.add(file3);
                        }
                    }
                    if (aVar.j()) {
                        k3Var.b(arrayList2.size(), com.cv.lufick.common.helper.q3.e(R.string.creating_zip_file), true);
                        String l11 = this.f12848b.l();
                        File file4 = new File(com.cv.lufick.common.helper.x3.j(com.cv.lufick.common.helper.c.d()), com.cv.lufick.common.helper.w4.y0(l11) + ".zip");
                        com.cv.lufick.common.helper.x4.a(arrayList2, file4, k3Var);
                        com.cv.lufick.common.helper.r2.j("Creating ZIP file: info-\n" + com.cv.lufick.common.helper.e0.g(file4), 3);
                        Iterator it5 = arrayList2.iterator();
                        while (it5.hasNext()) {
                            File file5 = (File) it5.next();
                            if (file5.getPath().contains(com.cv.lufick.common.helper.x3.s())) {
                                com.cv.lufick.common.helper.e0.f(file5);
                            }
                        }
                        arrayList2.clear();
                        arrayList2.add(file4);
                    }
                    k3Var.b(1, "", false);
                    return arrayList2;
                }
                throw new DSException("Task is running but Activity is destroyed", true);
            }
            throw new DSException(com.cv.lufick.common.helper.q3.e(R.string.file_not_found), false);
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object D(y5.a aVar, com.cv.lufick.common.helper.k3 k3Var, m2.e eVar) {
        aVar.f55073g = false;
        k3Var.e();
        if (com.cv.lufick.common.helper.e0.N(this.f12847a)) {
            return null;
        }
        if (k3Var.f13494c) {
            Toast.makeText(this.f12847a, com.cv.lufick.common.helper.q3.e(R.string.progress_has_been_cancelled), 0).show();
        } else if (z(eVar)) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = ((ArrayList) eVar.j()).iterator();
            while (it2.hasNext()) {
                arrayList.add(((File) it2.next()).getAbsolutePath());
            }
            Intent intent = new Intent(this.f12847a, com.cv.lufick.common.helper.c.f13335l);
            intent.putExtra("CLOUD_UPLOAD_FILE_PATH_LIST", arrayList);
            this.f12847a.startActivity(intent);
        } else if (eVar.i() != null) {
            com.cv.lufick.common.helper.w4.z1(this.f12847a, o6.a.h(eVar.i()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object E(com.cv.lufick.common.helper.k3 k3Var, y5.a aVar, m2.e eVar) {
        k3Var.e();
        if (com.cv.lufick.common.helper.e0.N(this.f12847a)) {
            return null;
        }
        if (k3Var.f13494c) {
            Toast.makeText(this.f12847a, com.cv.lufick.common.helper.q3.e(R.string.progress_has_been_cancelled), 0).show();
        } else if (z(eVar)) {
            SuccessInfoModel successInfoModel = new SuccessInfoModel(com.cv.lufick.common.helper.q3.e(R.string.shared_successfully));
            successInfoModel.setFileName(this.f12848b.m(aVar));
            successInfoModel.setThumbFile(w(aVar));
            j(aVar, successInfoModel);
            ArrayList arrayList = (ArrayList) eVar.j();
            if (aVar.f55071e) {
                com.cv.lufick.common.helper.o4.m(this.f12847a, arrayList, "application/zip", successInfoModel);
            } else if (aVar.f55067a == FileTypeEnum.IMAGE) {
                com.cv.lufick.common.helper.o4.m(this.f12847a, arrayList, "image/jpeg", successInfoModel);
            } else {
                com.cv.lufick.common.helper.o4.m(this.f12847a, arrayList, "application/pdf", successInfoModel);
            }
        } else if (eVar.i() != null) {
            com.cv.lufick.common.helper.w4.z1(this.f12847a, o6.a.h(eVar.i()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ArrayList F(com.cv.lufick.common.helper.k3 k3Var, com.cv.lufick.common.model.b0 b0Var, y5.a aVar, m2.e eVar) {
        if (com.cv.lufick.common.helper.e0.N(this.f12847a)) {
            return null;
        }
        if (z(eVar)) {
            k3Var.k(com.cv.lufick.common.helper.q3.e(R.string.saving_dots), false);
            ArrayList<File> arrayList = (ArrayList) eVar.j();
            Uri uri = b0Var.f13790a;
            if (uri != null) {
                r(arrayList, uri, aVar);
            } else {
                File file = b0Var.f13791b;
                if (file != null) {
                    s(arrayList, file, aVar);
                }
            }
            if (!com.cv.lufick.common.helper.w4.V0()) {
                Thread.sleep(2000L);
            }
            return arrayList;
        } else if (eVar.i() == null) {
            return null;
        } else {
            throw eVar.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object G(com.cv.lufick.common.helper.k3 k3Var, y5.a aVar, com.cv.lufick.common.model.b0 b0Var, m2.e eVar) {
        if (com.cv.lufick.common.helper.e0.N(this.f12847a)) {
            return null;
        }
        k3Var.e();
        if (k3Var.f13494c) {
            Toast.makeText(this.f12847a, com.cv.lufick.common.helper.q3.e(R.string.progress_has_been_cancelled), 0).show();
        } else if (!eVar.m()) {
            ArrayList arrayList = (ArrayList) eVar.j();
            SuccessInfoModel successInfoModel = new SuccessInfoModel(com.cv.lufick.common.helper.q3.e(R.string.saved_successfully));
            successInfoModel.setFileName(this.f12848b.m(aVar));
            successInfoModel.setThumbFile(w(aVar));
            successInfoModel.setFilesCount(arrayList.size());
            successInfoModel.setTotalSize(com.cv.lufick.common.helper.e0.H(arrayList));
            Uri uri = b0Var.f13790a;
            if (uri != null) {
                successInfoModel.setFilesLocationUrl(uri.getPath());
            } else {
                File file = b0Var.f13791b;
                if (file != null) {
                    successInfoModel.setFilesLocationUrl(file.getPath());
                }
            }
            j(aVar, successInfoModel);
            com.cv.lufick.common.helper.o4.l(this.f12847a, successInfoModel);
        } else if (eVar.i() != null) {
            com.cv.lufick.common.helper.w4.z1(this.f12847a, o6.a.h(eVar.i()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object H(com.cv.lufick.common.helper.k3 k3Var, y5.a aVar, String[] strArr, m2.e eVar) {
        k3Var.e();
        if (com.cv.lufick.common.helper.e0.N(this.f12847a)) {
            return null;
        }
        if (k3Var.f13494c) {
            Toast.makeText(this.f12847a, com.cv.lufick.common.helper.q3.e(R.string.progress_has_been_cancelled), 0).show();
        } else if (z(eVar)) {
            SuccessInfoModel successInfoModel = new SuccessInfoModel(com.cv.lufick.common.helper.q3.e(R.string.sent_successfully));
            successInfoModel.setThumbFile(w(aVar));
            com.cv.lufick.common.helper.o4.h(this.f12847a, (ArrayList) eVar.j(), strArr, successInfoModel);
        } else if (eVar.i() != null) {
            com.cv.lufick.common.helper.w4.z1(this.f12847a, o6.a.h(eVar.i()));
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object I(com.cv.lufick.common.helper.k3 k3Var, y5.a aVar, m2.e eVar) {
        k3Var.e();
        if (com.cv.lufick.common.helper.e0.N(this.f12847a)) {
            return null;
        }
        if (k3Var.f13494c) {
            Toast.makeText(this.f12847a, com.cv.lufick.common.helper.q3.e(R.string.progress_has_been_cancelled), 0).show();
        } else if (z(eVar)) {
            ArrayList arrayList = (ArrayList) eVar.j();
            SuccessInfoModel successInfoModel = new SuccessInfoModel(com.cv.lufick.common.helper.q3.e(R.string.shared_successfully));
            successInfoModel.setFileName(this.f12848b.m(aVar));
            successInfoModel.setThumbFile(w(aVar));
            j(aVar, successInfoModel);
            if (aVar.f55071e) {
                com.cv.lufick.common.helper.o4.s(arrayList, this.f12847a, this.f12848b.l(), successInfoModel);
            } else if (aVar.f55067a == FileTypeEnum.IMAGE) {
                com.cv.lufick.common.helper.o4.o(this.f12847a, arrayList, this.f12848b.l(), successInfoModel);
            } else {
                com.cv.lufick.common.helper.o4.n(arrayList, this.f12847a, successInfoModel);
            }
        } else if (eVar.i() != null) {
            com.cv.lufick.common.helper.w4.z1(this.f12847a, o6.a.h(eVar.i()));
        }
        return null;
    }

    private ArrayList<File> J(File file, com.cv.lufick.common.helper.k3 k3Var, String str) {
        String str2;
        ArrayList<File> arrayList = new ArrayList<>();
        if (TextUtils.isEmpty(str)) {
            str2 = com.cv.lufick.common.helper.w4.d0(file.getName()) + ".jpg";
        } else {
            str2 = str + ".jpg";
        }
        if (com.cv.lufick.common.helper.e0.N(this.f12847a)) {
            return arrayList;
        }
        ArrayList<Uri> a10 = com.cv.lufick.pdfpreviewcompress.helper.o0.a(Uri.fromFile(file), null, k3Var, str2, null);
        if (k3Var.f13494c) {
            Iterator<Uri> it2 = a10.iterator();
            while (it2.hasNext()) {
                File file2 = new File(it2.next().getPath());
                if (file2.exists()) {
                    file2.delete();
                }
            }
            a10.clear();
            return arrayList;
        }
        for (int i10 = 0; i10 < a10.size(); i10++) {
            File file3 = new File(a10.get(i10).getPath());
            if (file3.exists()) {
                arrayList.add(file3);
            }
        }
        return arrayList;
    }

    private void L(File file, File file2, ArrayList<y5.m> arrayList) {
        com.lowagie.text.i iVar;
        FileOutputStream fileOutputStream;
        com.lowagie.text.pdf.w2 w2Var;
        com.lowagie.text.i iVar2;
        com.lowagie.text.pdf.d3 d3Var = null;
        try {
            w2Var = new com.lowagie.text.pdf.w2(file.getPath());
            try {
                ArrayList arrayList2 = new ArrayList();
                Iterator<y5.m> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    y5.m next = it2.next();
                    if (!next.f55134b) {
                        if (next.f55135c > 0.0f) {
                            M(w2Var, next.f55133a, next);
                        }
                        arrayList2.add(Integer.valueOf(next.f55133a));
                    }
                }
                w2Var.j2(arrayList2);
                iVar2 = new com.lowagie.text.i();
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (Throwable th2) {
                    th = th2;
                    fileOutputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                iVar = null;
                fileOutputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            iVar = null;
            fileOutputStream = null;
            w2Var = null;
        }
        try {
            com.lowagie.text.pdf.d3 d3Var2 = new com.lowagie.text.pdf.d3(iVar2, fileOutputStream);
            try {
                iVar2.b();
                for (int i10 = 1; i10 <= w2Var.C0(); i10++) {
                    d3Var2.C0(d3Var2.U(w2Var, i10));
                }
                com.cv.lufick.common.helper.w4.n(d3Var2);
                com.cv.lufick.common.helper.w4.q(w2Var);
                com.cv.lufick.common.helper.w4.m(iVar2);
            } catch (Throwable th5) {
                iVar = iVar2;
                th = th5;
                d3Var = d3Var2;
                try {
                    o6.a.h(th);
                    com.cv.lufick.common.helper.w4.n(d3Var);
                    com.cv.lufick.common.helper.w4.q(w2Var);
                    com.cv.lufick.common.helper.w4.m(iVar);
                    com.cv.lufick.common.helper.w4.q(fileOutputStream);
                } catch (Throwable th6) {
                    com.cv.lufick.common.helper.w4.n(d3Var);
                    com.cv.lufick.common.helper.w4.q(w2Var);
                    com.cv.lufick.common.helper.w4.m(iVar);
                    com.cv.lufick.common.helper.w4.q(fileOutputStream);
                    throw th6;
                }
            }
        } catch (Throwable th7) {
            th = th7;
            Throwable th8 = th;
            iVar = iVar2;
            th = th8;
            o6.a.h(th);
            com.cv.lufick.common.helper.w4.n(d3Var);
            com.cv.lufick.common.helper.w4.q(w2Var);
            com.cv.lufick.common.helper.w4.m(iVar);
            com.cv.lufick.common.helper.w4.q(fileOutputStream);
        }
        com.cv.lufick.common.helper.w4.q(fileOutputStream);
    }

    private void j(y5.a aVar, SuccessInfoModel successInfoModel) {
        if (aVar.f55071e) {
            successInfoModel.setExtraMsg("File type : ZIP");
        } else if (aVar.f55067a == FileTypeEnum.IMAGE) {
            successInfoModel.setExtraMsg("File type : IMAGE");
        } else {
            successInfoModel.setExtraMsg("File type : PDF");
        }
    }

    private void l(File file, File file2, ArrayList<File> arrayList) {
        com.lowagie.text.pdf.w2 w2Var;
        FileOutputStream fileOutputStream;
        float f10;
        float f11;
        float f12;
        com.lowagie.text.pdf.f3 f3Var = null;
        try {
            w2Var = new com.lowagie.text.pdf.w2(file.getPath());
            try {
                fileOutputStream = new FileOutputStream(file2);
                try {
                    com.lowagie.text.pdf.f3 f3Var2 = new com.lowagie.text.pdf.f3(w2Var, fileOutputStream);
                    try {
                        boolean z10 = true;
                        int C0 = w2Var.C0() + 1;
                        com.lowagie.text.e0 e12 = w2Var.e1(C0 - 1);
                        float H = e12.H();
                        float y10 = e12.y();
                        if (H <= y10) {
                            z10 = false;
                        }
                        Iterator<File> it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            File next = it2.next();
                            if (next.exists()) {
                                if (y(next) != z10) {
                                    f10 = (H / y10) * H;
                                } else {
                                    f10 = y10;
                                }
                                if (com.cv.lufick.common.helper.c.d().f().d("pdf_margin", com.cv.lufick.common.helper.q3.a(R.bool.pdf_margin_visibility_dv).booleanValue())) {
                                    PageLayoutManager pageLayoutManager = new PageLayoutManager(new com.cv.lufick.common.helper.y2(), WatermarkUIHandler.PDFType.ORIGINAL_PDF);
                                    f11 = pageLayoutManager.f13279a;
                                    f12 = pageLayoutManager.f13281c;
                                } else {
                                    f11 = 0.0f;
                                    f12 = 0.0f;
                                }
                                com.lowagie.text.e0 e0Var = new com.lowagie.text.e0(H, f10);
                                f3Var2.d(C0, e0Var);
                                k(f3Var2.b(C0), next.getPath(), H - (f11 * 2.0f), f10 - (f12 * 2.0f), e0Var);
                                C0++;
                            }
                        }
                        com.cv.lufick.common.helper.w4.o(f3Var2);
                    } catch (Throwable th2) {
                        th = th2;
                        f3Var = f3Var2;
                        try {
                            o6.a.h(th);
                            com.cv.lufick.common.helper.w4.o(f3Var);
                            com.cv.lufick.common.helper.w4.q(w2Var);
                            com.cv.lufick.common.helper.w4.q(fileOutputStream);
                        } catch (Throwable th3) {
                            com.cv.lufick.common.helper.w4.o(f3Var);
                            com.cv.lufick.common.helper.w4.q(w2Var);
                            com.cv.lufick.common.helper.w4.q(fileOutputStream);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
        } catch (Throwable th6) {
            th = th6;
            w2Var = null;
            fileOutputStream = null;
        }
        com.cv.lufick.common.helper.w4.q(w2Var);
        com.cv.lufick.common.helper.w4.q(fileOutputStream);
    }

    private void t(File file, File file2, com.lowagie.text.e0 e0Var) {
        com.lowagie.text.pdf.w2 w2Var;
        FileOutputStream fileOutputStream;
        com.lowagie.text.i iVar = null;
        try {
            w2Var = new com.lowagie.text.pdf.w2(file.getPath());
            try {
                com.lowagie.text.i iVar2 = new com.lowagie.text.i(e0Var);
                try {
                    fileOutputStream = new FileOutputStream(file2);
                    try {
                        com.lowagie.text.pdf.q3 X = com.lowagie.text.pdf.q3.X(iVar2, fileOutputStream);
                        iVar2.b();
                        int C0 = w2Var.C0();
                        for (int i10 = 1; i10 <= C0; i10++) {
                            int X0 = w2Var.X0(i10);
                            com.lowagie.text.e0 e12 = w2Var.e1(i10);
                            iVar2.c(e0Var);
                            iVar2.d();
                            com.lowagie.text.pdf.s1 U = X.U(w2Var, i10);
                            com.lowagie.text.pdf.w0 P = X.P();
                            float min = Math.min(e0Var.H() / e12.H(), e0Var.y() / e12.y());
                            float H = (e0Var.H() - (e12.H() * min)) / 2.0f;
                            float y10 = (e0Var.y() - (e12.y() * min)) / 2.0f;
                            if (X0 != 90) {
                                if (X0 != 180) {
                                    if (X0 != 270) {
                                        P.k(U, min, 0.0f, 0.0f, min, H, y10);
                                    } else {
                                        P.k(U, 0.0f, min * 1.0f, min * (-1.0f), 0.0f, e0Var.H() - H, y10);
                                    }
                                } else {
                                    float f10 = min * (-1.0f);
                                    P.k(U, f10, 0.0f, 0.0f, f10, e0Var.H() - H, e0Var.y() - y10);
                                }
                            } else {
                                P.k(U, 0.0f, (-1.0f) * min, min * 1.0f, 0.0f, H, e0Var.y() - y10);
                            }
                        }
                        com.cv.lufick.common.helper.w4.m(iVar2);
                    } catch (Throwable th2) {
                        th = th2;
                        iVar = iVar2;
                        try {
                            o6.a.h(th);
                            com.cv.lufick.common.helper.w4.m(iVar);
                            com.cv.lufick.common.helper.w4.q(w2Var);
                            com.cv.lufick.common.helper.w4.q(fileOutputStream);
                        } catch (Throwable th3) {
                            com.cv.lufick.common.helper.w4.m(iVar);
                            com.cv.lufick.common.helper.w4.q(w2Var);
                            com.cv.lufick.common.helper.w4.q(fileOutputStream);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                }
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
        } catch (Throwable th6) {
            th = th6;
            w2Var = null;
            fileOutputStream = null;
        }
        com.cv.lufick.common.helper.w4.q(w2Var);
        com.cv.lufick.common.helper.w4.q(fileOutputStream);
    }

    private int v(y5.a aVar) {
        int i10;
        if (aVar.i()) {
            i10 = 3;
        } else {
            i10 = 2;
        }
        if (aVar.f55074h) {
            i10++;
        }
        if (aVar.j()) {
            i10++;
        }
        if (aVar.f55072f) {
            return i10 * this.f12848b.o();
        }
        return i10;
    }

    private boolean x(File file) {
        if (file != null && file.exists() && file.length() > 0) {
            return true;
        }
        return false;
    }

    private static boolean y(File file) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(file.getPath(), options);
        if (options.outWidth > options.outHeight) {
            return true;
        }
        return false;
    }

    public static boolean z(m2.e<ArrayList<File>> eVar) {
        if (!eVar.m() && eVar.j() != null && !eVar.j().isEmpty()) {
            return true;
        }
        return false;
    }

    public m2.e<ArrayList<File>> K(final com.cv.lufick.common.helper.k3 k3Var, final y5.a aVar) {
        return p(aVar.f55072f, false, k3Var).g(new m2.d() { // from class: com.cv.lufick.advancepdfpreview.helper.e
            @Override // m2.d
            public final Object a(m2.e eVar) {
                ArrayList C;
                C = j.this.C(k3Var, aVar, eVar);
                return C;
            }
        }, m2.e.f48662i);
    }

    void M(com.lowagie.text.pdf.w2 w2Var, int i10, y5.m mVar) {
        int i11;
        com.lowagie.text.pdf.d1 I0 = w2Var.I0(i10);
        com.lowagie.text.pdf.a2 a2Var = com.lowagie.text.pdf.a2.f29030ca;
        com.lowagie.text.pdf.d2 x10 = I0.x(a2Var);
        if (x10 != null) {
            i11 = x10.u();
        } else {
            i11 = 0;
        }
        I0.D(a2Var, new com.lowagie.text.pdf.d2((i11 + ((int) mVar.f55135c)) % 360));
    }

    public void N(final y5.a aVar) {
        FileTypeEnum fileTypeEnum = aVar.f55067a;
        FileTypeEnum fileTypeEnum2 = FileTypeEnum.IMAGE;
        if (fileTypeEnum == fileTypeEnum2) {
            aVar.f55073g = true;
        }
        final com.cv.lufick.common.helper.k3 k3Var = new com.cv.lufick.common.helper.k3(this.f12847a);
        k3Var.a(v(aVar));
        if (aVar.f55067a == fileTypeEnum2) {
            k3Var.f13493b = true;
        }
        k3Var.j();
        K(k3Var, aVar).g(new m2.d() { // from class: com.cv.lufick.advancepdfpreview.helper.d
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object D;
                D = j.this.D(aVar, k3Var, eVar);
                return D;
            }
        }, m2.e.f48664k);
    }

    public void O(final y5.a aVar) {
        final com.cv.lufick.common.helper.k3 k3Var = new com.cv.lufick.common.helper.k3(this.f12847a);
        k3Var.a(v(aVar));
        if (aVar.f55067a == FileTypeEnum.IMAGE) {
            k3Var.f13493b = true;
        }
        k3Var.j();
        K(k3Var, aVar).g(new m2.d() { // from class: com.cv.lufick.advancepdfpreview.helper.f
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object E;
                E = j.this.E(k3Var, aVar, eVar);
                return E;
            }
        }, m2.e.f48664k);
    }

    public void P(y5.a aVar) {
        try {
            com.cv.lufick.common.model.b0 b0Var = new com.cv.lufick.common.model.b0();
            b0Var.f13791b = com.cv.lufick.common.helper.x3.u();
            Q(b0Var, aVar);
        } catch (Exception e10) {
            com.cv.lufick.common.helper.w4.z1(this.f12847a, o6.a.h(e10));
        }
    }

    public void Q(final com.cv.lufick.common.model.b0 b0Var, final y5.a aVar) {
        final com.cv.lufick.common.helper.k3 k3Var = new com.cv.lufick.common.helper.k3(this.f12847a);
        k3Var.a(v(aVar));
        if (aVar.f55067a == FileTypeEnum.IMAGE) {
            k3Var.f13493b = true;
        }
        k3Var.j();
        K(k3Var, aVar).g(new m2.d() { // from class: com.cv.lufick.advancepdfpreview.helper.h
            @Override // m2.d
            public final Object a(m2.e eVar) {
                ArrayList F;
                F = j.this.F(k3Var, b0Var, aVar, eVar);
                return F;
            }
        }, m2.e.f48662i).g(new m2.d() { // from class: com.cv.lufick.advancepdfpreview.helper.i
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object G;
                G = j.this.G(k3Var, aVar, b0Var, eVar);
                return G;
            }
        }, m2.e.f48664k);
    }

    public void R(final y5.a aVar, final String[] strArr) {
        final com.cv.lufick.common.helper.k3 k3Var = new com.cv.lufick.common.helper.k3(this.f12847a);
        k3Var.a(v(aVar));
        if (aVar.f55067a == FileTypeEnum.IMAGE) {
            k3Var.f13493b = true;
        }
        k3Var.j();
        K(k3Var, aVar).g(new m2.d() { // from class: com.cv.lufick.advancepdfpreview.helper.g
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object H;
                H = j.this.H(k3Var, aVar, strArr, eVar);
                return H;
            }
        }, m2.e.f48664k);
    }

    public void S(e2 e2Var) {
        this.f12849c = e2Var;
    }

    public void T(final y5.a aVar) {
        final com.cv.lufick.common.helper.k3 k3Var = new com.cv.lufick.common.helper.k3(this.f12847a);
        k3Var.a(v(aVar));
        if (aVar.f55067a == FileTypeEnum.IMAGE) {
            k3Var.f13493b = true;
        }
        k3Var.j();
        K(k3Var, aVar).g(new m2.d() { // from class: com.cv.lufick.advancepdfpreview.helper.c
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object I;
                I = j.this.I(k3Var, aVar, eVar);
                return I;
            }
        }, m2.e.f48664k);
    }

    void k(com.lowagie.text.pdf.w0 w0Var, String str, float f10, float f11, com.lowagie.text.e0 e0Var) {
        com.lowagie.text.o c10 = jf.a.c(str, null, false);
        float b10 = com.cv.lufick.common.helper.p1.b(str);
        if (b10 != 0.0f) {
            c10.Y0(-b10);
        }
        c10.U0(f10, f11);
        c10.V0((e0Var.H() - c10.w0()) / 2.0f, (e0Var.y() - c10.v0()) / 2.0f);
        w0Var.f(c10);
    }

    public void m(boolean z10, y2 y2Var) {
        o(z10, true, y2Var);
    }

    public void n(boolean z10, boolean z11) {
        o(z10, z11, null);
    }

    public void o(boolean z10, final boolean z11, final y2 y2Var) {
        this.f12849c.U0();
        this.f12849c.V2();
        p(z10, true, null).g(new m2.d() { // from class: com.cv.lufick.advancepdfpreview.helper.b
            @Override // m2.d
            public final Object a(m2.e eVar) {
                Object A;
                A = j.this.A(z11, y2Var, eVar);
                return A;
            }
        }, m2.e.f48664k);
    }

    public m2.e<ArrayList<y5.j>> p(final boolean z10, final boolean z11, final com.cv.lufick.common.helper.k3 k3Var) {
        return m2.e.d(new Callable() { // from class: com.cv.lufick.advancepdfpreview.helper.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ArrayList B;
                B = j.this.B(z11, z10, k3Var);
                return B;
            }
        });
    }

    public void q(File file, File file2) {
        FileOutputStream fileOutputStream;
        com.lowagie.text.i iVar;
        com.lowagie.text.i iVar2 = null;
        try {
            iVar = new com.lowagie.text.i();
            try {
                fileOutputStream = new FileOutputStream(file2);
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = null;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        try {
            com.lowagie.text.pdf.q3 X = com.lowagie.text.pdf.q3.X(iVar, fileOutputStream);
            X.b();
            iVar.b();
            com.lowagie.text.pdf.m2 m2Var = new com.lowagie.text.pdf.m2(1);
            y5.k kVar = this.f12848b.f12694e;
            com.lowagie.text.pdf.j2 j2Var = new com.lowagie.text.pdf.j2(new com.lowagie.text.d0(this.f12848b.f12694e.f55118a, new com.lowagie.text.l(kVar.f55121d.font, kVar.f55122e, 0, kVar.f55123f)));
            j2Var.x0(this.f12848b.f12694e.f55124g);
            j2Var.M0(1);
            j2Var.J0(true);
            j2Var.C0(4.0f);
            j2Var.F0(4.0f);
            j2Var.t0(new p2.b(this.f12848b.f12694e.f55119b));
            j2Var.P(0);
            m2Var.a(j2Var);
            com.lowagie.text.pdf.w0 P = X.P();
            com.lowagie.text.pdf.w2 w2Var = new com.lowagie.text.pdf.w2(file.getPath());
            for (int i10 = 1; i10 <= w2Var.C0(); i10++) {
                iVar.d();
                P.j(X.U(w2Var, i10), 0.0f, 0.0f);
                if (this.f12848b.f12694e.f55126i) {
                    m2Var.j0(0, -1, iVar.c0(), iVar.t() + u(iVar, m2Var, false), P);
                } else {
                    iVar.f(m2Var);
                }
            }
            com.cv.lufick.common.helper.w4.m(iVar);
        } catch (Throwable th4) {
            th = th4;
            iVar2 = iVar;
            try {
                o6.a.h(th);
                com.cv.lufick.common.helper.w4.m(iVar2);
                com.cv.lufick.common.helper.w4.q(fileOutputStream);
            } catch (Throwable th5) {
                com.cv.lufick.common.helper.w4.m(iVar2);
                com.cv.lufick.common.helper.w4.q(fileOutputStream);
                throw th5;
            }
        }
        com.cv.lufick.common.helper.w4.q(fileOutputStream);
    }

    public void r(ArrayList<File> arrayList, Uri uri, y5.a aVar) {
        c1.a f10 = c1.a.f(this.f12847a, uri);
        if (f10.c()) {
            Iterator<File> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                j8.c(it2.next(), f10, this.f12847a, false);
            }
            return;
        }
        throw DSException.f(uri.toString(), false);
    }

    public void s(ArrayList<File> arrayList, File file, y5.a aVar) {
        FileOutputStream fileOutputStream;
        if (file.exists()) {
            Iterator<File> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                File next = it2.next();
                File file2 = new File(file, com.cv.lufick.common.helper.w4.c0(file.getPath(), next.getName()));
                FileInputStream fileInputStream = null;
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(next);
                    try {
                        fileOutputStream = new FileOutputStream(file2);
                        try {
                            IOUtils.copy(fileInputStream2, fileOutputStream);
                            com.cv.lufick.common.helper.w4.q(fileInputStream2);
                            com.cv.lufick.common.helper.w4.q(fileOutputStream);
                            com.cv.lufick.common.helper.w4.a(this.f12847a, file2);
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream2;
                            com.cv.lufick.common.helper.w4.q(fileInputStream);
                            com.cv.lufick.common.helper.w4.q(fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                }
            }
            return;
        }
        throw DSException.f(file.getPath(), false);
    }

    float u(com.lowagie.text.i iVar, com.lowagie.text.pdf.m2 m2Var, boolean z10) {
        if (z10 || m2Var == null) {
            return 0.0f;
        }
        m2Var.b0((iVar.x().H() - iVar.o0()) - iVar.u0());
        m2Var.j(true);
        return 0.0f + m2Var.C();
    }

    public String w(y5.a aVar) {
        File file;
        try {
            y5.j h10 = this.f12847a.f12633e.h();
            if (h10 != null) {
                file = h10.l();
            } else {
                file = null;
            }
            if (file != null) {
                return file.getPath();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
        return null;
    }
}
