package com.cv.lufick.pdfpreviewcompress.helper;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.cv.docscanner.R;
import com.cv.docscanner.model.SuccessInfoModel;
import com.cv.lufick.common.enums.FileTypeEnum;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.f3;
import com.cv.lufick.common.helper.k3;
import com.cv.lufick.common.helper.o4;
import com.cv.lufick.common.helper.p3;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.helper.x4;
import com.cv.lufick.common.helper.y2;
import com.cv.lufick.pdfpreviewcompress.activity.CompressedPDFActivity;
import com.cv.lufick.pdfpreviewcompress.model.PDFShareSaveModel;
import com.google.api.client.util.IOUtils;
import g5.d9;
import g5.j8;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
/* compiled from: PDFProcessManager.java */
/* loaded from: classes2.dex */
public class s {

    /* renamed from: a */
    CompressedPDFActivity f15264a;

    /* renamed from: b */
    d f15265b;

    /* renamed from: c */
    y2 f15266c;

    /* renamed from: d */
    d9 f15267d;

    public s(CompressedPDFActivity compressedPDFActivity, d dVar) {
        this.f15264a = compressedPDFActivity;
        this.f15265b = dVar;
        this.f15266c = compressedPDFActivity.f15108n;
    }

    public static boolean A(m2.e<ArrayList<m8.c>> eVar) {
        if (!eVar.m() && eVar.j() != null && eVar.j().size() > 0) {
            return true;
        }
        return false;
    }

    public /* synthetic */ Object B(k3 k3Var) {
        ArrayList<ArrayList<com.cv.lufick.common.model.p>> arrayList = this.f15264a.f15105k.f15163b;
        k3Var.a(arrayList.size());
        ArrayList arrayList2 = new ArrayList();
        String i10 = x3.i(com.cv.lufick.common.helper.c.d());
        File P = com.cv.lufick.common.model.p.P(i10);
        File f10 = com.cv.lufick.common.model.p.f(i10);
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            k3Var.b(1, q3.e(R.string.please_wait), true);
            Iterator<com.cv.lufick.common.model.p> it2 = arrayList.get(i11).iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().R(P, f10));
            }
        }
        d9 d9Var = new d9(this.f15264a, arrayList2);
        this.f15267d = d9Var;
        d9Var.k();
        this.f15267d.f();
        return null;
    }

    public /* synthetic */ Object C(k3 k3Var, m2.e eVar) {
        k3Var.e();
        if (eVar.i() != null) {
            w4.z1(this.f15264a, o6.a.h(eVar.i()));
            return null;
        }
        return null;
    }

    public /* synthetic */ ArrayList D(ArrayList arrayList, k3 k3Var, FileTypeEnum fileTypeEnum, String str) {
        ArrayList arrayList2 = arrayList;
        try {
            com.cv.lufick.common.helper.e0.c(x3.s());
            bg.a aVar = new bg.a();
            ArrayList arrayList3 = new ArrayList();
            int i10 = 0;
            while (i10 < arrayList.size()) {
                ArrayList<com.cv.lufick.common.model.p> arrayList4 = arrayList2.get(i10);
                if (com.cv.lufick.common.helper.e0.N(this.f15264a)) {
                    break;
                }
                w4.v("CompressedPDfActivity: Started Creating PDF:" + arrayList4.size());
                CompressedPDFActivity compressedPDFActivity = this.f15264a;
                ArrayList<m8.c> a10 = compressedPDFActivity.f15103i.a(arrayList4, compressedPDFActivity.f15096b, k3Var, compressedPDFActivity);
                if (com.cv.lufick.common.helper.e0.N(this.f15264a)) {
                    break;
                }
                if (fileTypeEnum == FileTypeEnum.INTERNAL_RAW_IMAGE) {
                    arrayList3.addAll(a10);
                } else if (fileTypeEnum == FileTypeEnum.PDF) {
                    String y10 = y(arrayList2, arrayList4, str);
                    this.f15266c.f13662a = com.cv.lufick.common.helper.h0.h();
                    this.f15266c.f13663b = m8.c.a(a10);
                    this.f15266c.f13664c = aVar.a(y10);
                    y2 y2Var = this.f15266c;
                    y2Var.f13665d = this.f15264a.f15104j.f15214d.f15273d;
                    y2Var.f13666e = k3Var;
                    String d10 = com.cv.lufick.common.helper.h0.d(y2Var);
                    w4.v("Created PDF file: info-\n" + com.cv.lufick.common.helper.e0.h(d10));
                    m8.c cVar = new m8.c(new File(d10));
                    cVar.f48780c = arrayList4.size();
                    arrayList3.add(cVar);
                } else {
                    r2.j("Skip Creating PDF file", 3);
                    String k10 = this.f15265b.k(arrayList4);
                    if (this.f15266c.f13667f) {
                        Iterator<Uri> it2 = o0.a(Uri.fromFile(new File(this.f15265b.f15165d)), null, k3Var, p3.e() + ".jpg", null).iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(new m8.c(new File(it2.next().getPath())));
                        }
                    } else {
                        Iterator<m8.c> it3 = a10.iterator();
                        while (it3.hasNext()) {
                            m8.c next = it3.next();
                            File file = new File(x3.s(), v(arrayList, arrayList4, str, next, k10));
                            w4.u(next.f48779b, file);
                            next.f48779b = file;
                            k3Var.b(1, q3.e(R.string.please_wait), true);
                        }
                        arrayList3.addAll(a10);
                    }
                }
                i10++;
                arrayList2 = arrayList;
            }
            return arrayList3;
        } catch (Exception e10) {
            throw e10;
        } catch (Throwable th2) {
            throw o6.a.l(th2);
        }
    }

    public /* synthetic */ ArrayList E(PDFShareSaveModel pDFShareSaveModel, k3 k3Var, m2.e eVar) {
        if (A(eVar)) {
            ArrayList arrayList = (ArrayList) eVar.j();
            if (com.cv.lufick.common.helper.e0.N(this.f15264a)) {
                return arrayList;
            }
            if (pDFShareSaveModel.g()) {
                w4.E(x3.p());
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    m8.c cVar = (m8.c) it2.next();
                    k3Var.b(cVar.f48780c, q3.e(R.string.encrypting), false);
                    String c10 = f3.c(cVar.f48779b.getPath(), pDFShareSaveModel.f15298b);
                    cVar.f48779b = new File(c10);
                    r2.j("Encrypted PDF file: info-\n" + com.cv.lufick.common.helper.e0.h(c10), 3);
                }
            }
            if (pDFShareSaveModel.f15297a == FileTypeEnum.IMAGE && pDFShareSaveModel.f15304h) {
                k3Var.b(m8.c.c(arrayList), q3.e(R.string.creating_long_image), true);
                File g10 = this.f15267d.g(x(pDFShareSaveModel));
                arrayList.clear();
                arrayList.add(new m8.c(g10));
            }
            if (pDFShareSaveModel.h()) {
                k3Var.b(m8.c.c(arrayList), q3.e(R.string.creating_zip_file), true);
                String x10 = x(pDFShareSaveModel);
                String j10 = x3.j(com.cv.lufick.common.helper.c.d());
                File file = new File(j10, w4.y0(x10) + ".zip");
                x4.a(m8.c.a(arrayList), file, k3Var);
                r2.j("Creating ZIP file: info-\n" + com.cv.lufick.common.helper.e0.g(file), 3);
                arrayList.clear();
                arrayList.add(new m8.c(file));
            }
            return arrayList;
        } else if (eVar.i() != null) {
            throw eVar.i();
        } else {
            throw DSException.F(null);
        }
    }

    public /* synthetic */ void F() {
        this.f15264a.finish();
    }

    public /* synthetic */ Object G(k3 k3Var, m2.e eVar) {
        k3Var.e();
        if (com.cv.lufick.common.helper.e0.N(this.f15264a)) {
            return null;
        }
        to.c.d().p(new com.cv.lufick.common.misc.y0());
        if (!eVar.m()) {
            com.cv.lufick.common.helper.x0.m(this.f15264a, null, q3.e(R.string.saved_successfully), R.string.f11025ok, null, new h(this));
        } else {
            com.cv.lufick.common.helper.x0.m(this.f15264a, q3.e(R.string.error), o6.a.h(eVar.i()), R.string.f11025ok, null, new i(this));
        }
        return null;
    }

    public /* synthetic */ Object H(m2.e eVar) {
        File file;
        if (!com.cv.lufick.common.helper.e0.N(this.f15264a)) {
            Iterator it2 = ((ArrayList) eVar.j()).iterator();
            while (it2.hasNext()) {
                m8.c cVar = (m8.c) it2.next();
                com.cv.lufick.common.model.p pVar = cVar.f48778a;
                if (pVar != null && (file = cVar.f48779b) != null) {
                    File O = pVar.O();
                    if (file.exists() && O != null && w4.L(file.getName(), O.getName())) {
                        w4.u(file, O);
                    }
                }
            }
            return null;
        }
        throw new DSException("Task is running but Activity is destroyed", false);
    }

    public /* synthetic */ void I() {
        this.f15264a.finish();
    }

    public /* synthetic */ Object J(PDFShareSaveModel pDFShareSaveModel, k3 k3Var, m2.e eVar) {
        pDFShareSaveModel.f15303g = false;
        k3Var.e();
        if (com.cv.lufick.common.helper.e0.N(this.f15264a)) {
            return null;
        }
        if (A(eVar)) {
            Intent intent = new Intent(this.f15264a, com.cv.lufick.common.helper.c.f13335l);
            intent.putExtra("CLOUD_UPLOAD_FILE_PATH_LIST", m8.c.b((ArrayList) eVar.j()));
            this.f15264a.startActivity(intent);
        } else if (eVar.i() != null) {
            w4.z1(this.f15264a, o6.a.h(eVar.i()));
        }
        return null;
    }

    public /* synthetic */ Object K(k3 k3Var, PDFShareSaveModel pDFShareSaveModel, m2.e eVar) {
        k3Var.e();
        if (com.cv.lufick.common.helper.e0.N(this.f15264a)) {
            return null;
        }
        if (A(eVar)) {
            ArrayList arrayList = (ArrayList) eVar.j();
            SuccessInfoModel successInfoModel = new SuccessInfoModel(q3.e(R.string.shared_successfully_to_gd));
            successInfoModel.setFileName(this.f15264a.f15104j.w(pDFShareSaveModel));
            successInfoModel.setThumbFile(this.f15265b.j());
            o(pDFShareSaveModel, successInfoModel);
            if (pDFShareSaveModel.f15302f) {
                o4.m(this.f15264a, m8.c.a(arrayList), "application/zip", successInfoModel);
            } else if (pDFShareSaveModel.f15297a == FileTypeEnum.IMAGE) {
                o4.m(this.f15264a, m8.c.a(arrayList), "image/jpeg", successInfoModel);
            } else {
                o4.m(this.f15264a, m8.c.a(arrayList), "application/pdf", successInfoModel);
            }
        } else if (eVar.i() != null) {
            w4.z1(this.f15264a, o6.a.h(eVar.i()));
        }
        return null;
    }

    public /* synthetic */ ArrayList L(k3 k3Var, com.cv.lufick.common.model.b0 b0Var, PDFShareSaveModel pDFShareSaveModel, m2.e eVar) {
        if (com.cv.lufick.common.helper.e0.N(this.f15264a)) {
            return null;
        }
        if (A(eVar)) {
            k3Var.k(q3.e(R.string.saving_dots), false);
            ArrayList<m8.c> arrayList = (ArrayList) eVar.j();
            Uri uri = b0Var.f13790a;
            if (uri != null) {
                q(arrayList, uri, pDFShareSaveModel);
            } else {
                File file = b0Var.f13791b;
                if (file != null) {
                    r(arrayList, file, pDFShareSaveModel);
                }
            }
            if (!w4.V0()) {
                Thread.sleep(2000L);
            }
            return arrayList;
        } else if (eVar.i() == null) {
            return null;
        } else {
            throw eVar.i();
        }
    }

    public /* synthetic */ Object M(k3 k3Var, PDFShareSaveModel pDFShareSaveModel, com.cv.lufick.common.model.b0 b0Var, m2.e eVar) {
        k3Var.e();
        if (!eVar.m()) {
            SuccessInfoModel successInfoModel = new SuccessInfoModel(q3.e(R.string.saved_successfully));
            successInfoModel.setFileName(this.f15264a.f15104j.w(pDFShareSaveModel));
            successInfoModel.setThumbFile(this.f15265b.j());
            ArrayList<File> a10 = m8.c.a((ArrayList) eVar.j());
            successInfoModel.setFilesCount(a10.size());
            successInfoModel.setTotalSize(com.cv.lufick.common.helper.e0.H(a10));
            Uri uri = b0Var.f13790a;
            if (uri != null) {
                successInfoModel.setFilesLocationUrl(uri.getPath());
            } else {
                File file = b0Var.f13791b;
                if (file != null) {
                    successInfoModel.setFilesLocationUrl(file.getPath());
                }
            }
            o(pDFShareSaveModel, successInfoModel);
            o4.l(this.f15264a, successInfoModel);
            return null;
        } else if (eVar.i() != null) {
            w4.z1(this.f15264a, o6.a.h(eVar.i()));
            return null;
        } else {
            return null;
        }
    }

    public /* synthetic */ Object N(k3 k3Var, String[] strArr, m2.e eVar) {
        k3Var.e();
        if (com.cv.lufick.common.helper.e0.N(this.f15264a)) {
            return null;
        }
        if (A(eVar)) {
            SuccessInfoModel successInfoModel = new SuccessInfoModel(q3.e(R.string.sent_successfully));
            successInfoModel.setThumbFile(this.f15265b.j());
            o4.h(this.f15264a, m8.c.a((ArrayList) eVar.j()), strArr, successInfoModel);
        } else if (eVar.i() != null) {
            w4.z1(this.f15264a, o6.a.h(eVar.i()));
        }
        return null;
    }

    public /* synthetic */ Object O(k3 k3Var, PDFShareSaveModel pDFShareSaveModel, m2.e eVar) {
        k3Var.e();
        if (com.cv.lufick.common.helper.e0.N(this.f15264a)) {
            return null;
        }
        if (A(eVar)) {
            SuccessInfoModel successInfoModel = new SuccessInfoModel(q3.e(R.string.shared_successfully));
            successInfoModel.setFileName(this.f15264a.f15104j.w(pDFShareSaveModel));
            successInfoModel.setThumbFile(this.f15265b.j());
            o(pDFShareSaveModel, successInfoModel);
            ArrayList arrayList = (ArrayList) eVar.j();
            if (pDFShareSaveModel.f15302f) {
                o4.s(m8.c.a(arrayList), this.f15264a, this.f15265b.d(), successInfoModel);
            } else if (pDFShareSaveModel.f15297a == FileTypeEnum.IMAGE) {
                o4.o(this.f15264a, m8.c.a(arrayList), this.f15265b.d(), successInfoModel);
            } else {
                o4.n(m8.c.a(arrayList), this.f15264a, successInfoModel);
            }
        } else if (eVar.i() != null) {
            w4.z1(this.f15264a, o6.a.h(eVar.i()));
        }
        return null;
    }

    private void o(PDFShareSaveModel pDFShareSaveModel, SuccessInfoModel successInfoModel) {
        if (pDFShareSaveModel.f15302f) {
            successInfoModel.setExtraMsg("File type : ZIP");
        } else if (pDFShareSaveModel.f15297a == FileTypeEnum.IMAGE) {
            successInfoModel.setExtraMsg("File type : IMAGE");
        } else {
            successInfoModel.setExtraMsg("File type : PDF");
        }
    }

    public static String t(String str) {
        try {
            if (w4.s(str, "storage/emulated/0")) {
                return str.replace("/storage/emulated/0", "Internal Storage");
            }
            if (w4.s(str, "/tree/primary")) {
                return str.replace("/tree/primary", "Internal Storage");
            }
            return str;
        } catch (Exception unused) {
            return str;
        }
    }

    private String u(File file) {
        String a02 = w4.a0(file.getName());
        if (TextUtils.isEmpty(a02)) {
            return ".jpg";
        }
        return "." + a02;
    }

    private int w(PDFShareSaveModel pDFShareSaveModel) {
        int i10;
        if (pDFShareSaveModel.g()) {
            i10 = 3;
        } else {
            i10 = 2;
        }
        if (pDFShareSaveModel.f15304h) {
            i10++;
        }
        if (pDFShareSaveModel.h()) {
            i10++;
        }
        return this.f15265b.l() * i10;
    }

    private String x(PDFShareSaveModel pDFShareSaveModel) {
        if (TextUtils.isEmpty(pDFShareSaveModel.f15306j)) {
            return this.f15265b.d();
        }
        return pDFShareSaveModel.f15306j;
    }

    public m2.e<ArrayList<m8.c>> P(k3 k3Var, PDFShareSaveModel pDFShareSaveModel) {
        return s(this.f15265b.f15163b, k3Var, pDFShareSaveModel.f15297a, pDFShareSaveModel.f15306j).g(new m(this, pDFShareSaveModel, k3Var), m2.e.f48662i);
    }

    public void Q() {
        k3 j10 = new k3(this.f15264a).j();
        s(this.f15265b.f15163b, j10, FileTypeEnum.INTERNAL_RAW_IMAGE, null).f(new n(this)).g(new o(this, j10), m2.e.f48664k);
    }

    public void R(PDFShareSaveModel pDFShareSaveModel) {
        if (pDFShareSaveModel.f15297a == FileTypeEnum.IMAGE) {
            pDFShareSaveModel.f15303g = true;
        }
        k3 j10 = new k3(this.f15264a).j();
        j10.a(w(pDFShareSaveModel));
        P(j10, pDFShareSaveModel).g(new p(this, pDFShareSaveModel, j10), m2.e.f48664k);
    }

    public void S(PDFShareSaveModel pDFShareSaveModel) {
        k3 j10 = new k3(this.f15264a).j();
        j10.a(w(pDFShareSaveModel));
        P(j10, pDFShareSaveModel).g(new g(this, j10, pDFShareSaveModel), m2.e.f48664k);
    }

    public void T(PDFShareSaveModel pDFShareSaveModel) {
        try {
            com.cv.lufick.common.model.b0 b0Var = new com.cv.lufick.common.model.b0();
            b0Var.f13791b = x3.u();
            U(b0Var, pDFShareSaveModel);
        } catch (Exception e10) {
            w4.z1(this.f15264a, o6.a.h(e10));
        }
    }

    public void U(com.cv.lufick.common.model.b0 b0Var, PDFShareSaveModel pDFShareSaveModel) {
        k3 j10 = new k3(this.f15264a).j();
        j10.a(w(pDFShareSaveModel));
        P(j10, pDFShareSaveModel).g(new r(this, j10, b0Var, pDFShareSaveModel), m2.e.f48662i).g(new f(this, j10, pDFShareSaveModel, b0Var), m2.e.f48664k);
    }

    public void V(PDFShareSaveModel pDFShareSaveModel, String[] strArr) {
        k3 j10 = new k3(this.f15264a).j();
        j10.a(w(pDFShareSaveModel));
        P(j10, pDFShareSaveModel).g(new q(this, j10, strArr), m2.e.f48664k);
    }

    public void W(PDFShareSaveModel pDFShareSaveModel) {
        k3 j10 = new k3(this.f15264a).j();
        j10.a(w(pDFShareSaveModel));
        P(j10, pDFShareSaveModel).g(new l(this, j10, pDFShareSaveModel), m2.e.f48664k);
    }

    public void p() {
        k3 j10 = new k3(this.f15264a).j();
        m2.e.d(new j(this, j10)).g(new k(this, j10), m2.e.f48664k);
    }

    public void q(ArrayList<m8.c> arrayList, Uri uri, PDFShareSaveModel pDFShareSaveModel) {
        c1.a f10 = c1.a.f(this.f15264a, uri);
        if (f10 != null && f10.c()) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                j8.c(arrayList.get(i10).f48779b, f10, this.f15264a, false);
            }
            return;
        }
        throw DSException.f("Error : Destination folder not found. Please choose new location.\n\nLocation : " + com.cv.lufick.common.helper.e0.i(uri.getPath()), false);
    }

    public void r(ArrayList<m8.c> arrayList, File file, PDFShareSaveModel pDFShareSaveModel) {
        FileOutputStream fileOutputStream;
        if (file.exists()) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                File file2 = arrayList.get(i10).f48779b;
                File file3 = new File(file, w4.c0(file.getPath(), file2.getName()));
                FileInputStream fileInputStream = null;
                try {
                    FileInputStream fileInputStream2 = new FileInputStream(file2);
                    try {
                        fileOutputStream = new FileOutputStream(file3);
                        try {
                            IOUtils.copy(fileInputStream2, fileOutputStream);
                            w4.q(fileInputStream2);
                            w4.q(fileOutputStream);
                            w4.a(this.f15264a, file3);
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream2;
                            w4.q(fileInputStream);
                            w4.q(fileOutputStream);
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

    public m2.e<ArrayList<m8.c>> s(ArrayList<ArrayList<com.cv.lufick.common.model.p>> arrayList, k3 k3Var, FileTypeEnum fileTypeEnum, String str) {
        return m2.e.d(new e(this, arrayList, k3Var, fileTypeEnum, str));
    }

    public String v(ArrayList<ArrayList<com.cv.lufick.common.model.p>> arrayList, ArrayList<com.cv.lufick.common.model.p> arrayList2, String str, m8.c cVar, String str2) {
        String str3;
        com.cv.lufick.common.model.p pVar;
        if (arrayList.size() == 1 && arrayList2.size() == 1) {
            if (!TextUtils.isEmpty(str)) {
                str3 = str + u(cVar.f48779b);
            } else if (this.f15265b.f15166e && (pVar = cVar.f48778a) != null && !TextUtils.isEmpty(pVar.K())) {
                str3 = cVar.f48778a.K() + u(cVar.f48779b);
            } else {
                str3 = str2 + u(cVar.f48779b);
            }
        } else {
            com.cv.lufick.common.model.p pVar2 = cVar.f48778a;
            if (pVar2 != null && !TextUtils.isEmpty(pVar2.K())) {
                str3 = cVar.f48778a.K() + u(cVar.f48779b);
            } else if (!TextUtils.isEmpty(str)) {
                str3 = str + "_" + (cVar.f48778a.f13943u + 1) + u(cVar.f48779b);
            } else if (cVar.f48778a != null && !TextUtils.isEmpty(str2)) {
                str3 = str2 + "_" + (cVar.f48778a.f13943u + 1) + u(cVar.f48779b);
            } else {
                str3 = null;
            }
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = cVar.f48779b.getName();
        }
        return w4.y0(w4.c0(x3.s(), str3));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String y(java.util.ArrayList<java.util.ArrayList<com.cv.lufick.common.model.p>> r2, java.util.ArrayList<com.cv.lufick.common.model.p> r3, java.lang.String r4) {
        /*
            r1 = this;
            int r2 = r2.size()
            r0 = 1
            if (r2 != r0) goto L26
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 != 0) goto Le
            goto L27
        Le:
            com.cv.lufick.pdfpreviewcompress.helper.d r2 = r1.f15265b
            boolean r2 = r2.f15166e
            if (r2 == 0) goto L26
            int r2 = r3.size()
            if (r2 != r0) goto L26
            r2 = 0
            java.lang.Object r2 = r3.get(r2)
            com.cv.lufick.common.model.p r2 = (com.cv.lufick.common.model.p) r2
            java.lang.String r4 = r2.K()
            goto L27
        L26:
            r4 = 0
        L27:
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 == 0) goto L33
            com.cv.lufick.pdfpreviewcompress.helper.d r2 = r1.f15265b
            java.lang.String r4 = r2.k(r3)
        L33:
            java.lang.String r2 = com.cv.lufick.common.helper.w4.y0(r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cv.lufick.pdfpreviewcompress.helper.s.y(java.util.ArrayList, java.util.ArrayList, java.lang.String):java.lang.String");
    }

    public String z() {
        try {
            d dVar = this.f15265b;
            if (dVar.f15166e && dVar.f15163b.size() == 1 && this.f15265b.f15163b.get(0).size() == 1) {
                return this.f15265b.f15163b.get(0).get(0).K();
            }
            return null;
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }
}
