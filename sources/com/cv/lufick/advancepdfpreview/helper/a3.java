package com.cv.lufick.advancepdfpreview.helper;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.afollestad.materialdialogs.MaterialDialog;
import com.cv.docscanner.R;
import com.cv.lufick.advancepdfpreview.activity.AdvancePDFActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.FileTypeEnum;
import com.cv.lufick.common.helper.PDFOperation;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import g5.z7;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
/* compiled from: PDFToolDataManager.java */
/* loaded from: classes2.dex */
public class a3 {

    /* renamed from: a  reason: collision with root package name */
    AdvancePDFActivity f12690a;

    /* renamed from: d  reason: collision with root package name */
    public PDFOperation f12693d;

    /* renamed from: b  reason: collision with root package name */
    private ArrayList<y5.j> f12691b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    public int f12692c = 0;

    /* renamed from: e  reason: collision with root package name */
    y5.k f12694e = new y5.k();

    /* renamed from: f  reason: collision with root package name */
    public m8.a f12695f = new m8.a();

    /* renamed from: g  reason: collision with root package name */
    public v5.b f12696g = new v5.b();

    public a3(AdvancePDFActivity advancePDFActivity) {
        this.f12690a = advancePDFActivity;
    }

    private void c() {
        Iterator<y5.j> it2 = this.f12691b.iterator();
        while (it2.hasNext()) {
            it2.next().f();
        }
        this.f12691b.clear();
    }

    public void A(Bundle bundle) {
        if (bundle != null) {
            com.cv.lufick.common.helper.w4.v("AdvancePDFActivity created from RestoreInstanceState");
            ArrayList<y5.j> parcelableArrayList = bundle.getParcelableArrayList("PDF_DATA_MODEL_LIST");
            if (parcelableArrayList != null && !parcelableArrayList.isEmpty()) {
                this.f12691b = parcelableArrayList;
            }
            try {
                this.f12693d = PDFOperation.valueOf(bundle.getString("PDF_OPERATION"));
            } catch (Throwable unused) {
                this.f12693d = null;
            }
            this.f12692c = bundle.getInt("PDF_CURRENT_INDEX");
            y5.k kVar = (y5.k) bundle.getParcelable("PDF_LINK_MODEL");
            if (kVar != null) {
                this.f12694e = kVar;
            }
            v5.b bVar = (v5.b) bundle.getParcelable("PDF_EDITING_OPTIONS");
            if (bVar != null) {
                this.f12696g = bVar;
            }
            m8.a aVar = (m8.a) bundle.getSerializable("PDF_COMPRESSION_MODEL");
            if (aVar != null) {
                this.f12695f = aVar;
            }
            if (!s()) {
                HashSet<Uri> hashSet = new HashSet<>();
                ArrayList<String> stringArrayList = bundle.getStringArrayList("EXTERNAL_INTENT_PDF_LIST");
                if (stringArrayList != null && !stringArrayList.isEmpty()) {
                    Iterator<String> it2 = stringArrayList.iterator();
                    while (it2.hasNext()) {
                        hashSet.add(Uri.parse(it2.next()));
                    }
                }
                if (!hashSet.isEmpty()) {
                    g(hashSet);
                    return;
                }
                return;
            }
            return;
        }
        w();
    }

    public void B() {
        Iterator<y5.j> it2 = this.f12691b.iterator();
        while (it2.hasNext()) {
            it2.next().D();
        }
        b();
    }

    public void C(Bundle bundle) {
        bundle.putParcelableArrayList("PDF_DATA_MODEL_LIST", this.f12691b);
        PDFOperation pDFOperation = this.f12693d;
        if (pDFOperation != null) {
            bundle.putString("PDF_OPERATION", pDFOperation.name());
        }
        bundle.putInt("PDF_CURRENT_INDEX", this.f12692c);
        bundle.putParcelable("PDF_LINK_MODEL", this.f12694e);
        bundle.putSerializable("PDF_COMPRESSION_MODEL", this.f12695f);
        bundle.putParcelable("PDF_EDITING_OPTIONS", this.f12696g);
    }

    public void D() {
        if (!this.f12691b.isEmpty()) {
            this.f12692c = this.f12691b.size() - 1;
        }
    }

    public String a(String str, y5.a aVar) {
        if (str != null && aVar.f55067a == FileTypeEnum.PDF && v() && !str.toLowerCase().endsWith(".pdf")) {
            return str + ".pdf";
        }
        return str;
    }

    public void b() {
        Iterator<y5.j> it2 = this.f12691b.iterator();
        while (it2.hasNext()) {
            y5.j next = it2.next();
            next.h();
            next.E(null);
            Iterator<File> it3 = next.f55117m.iterator();
            while (it3.hasNext()) {
                it3.next().delete();
            }
        }
        this.f12696g.g();
    }

    public void d() {
        try {
            Iterator<y5.j> it2 = this.f12691b.iterator();
            while (it2.hasNext()) {
                y5.j next = it2.next();
                File l10 = next.l();
                if (next.j() == null && l10.exists() && l10.getPath().contains(com.cv.lufick.common.helper.x3.j(this.f12690a))) {
                    com.cv.lufick.common.helper.x1.d(l10);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public void e() {
        y5.j h10 = h();
        if (h10 == null) {
            return;
        }
        h10.f();
        if (com.cv.lufick.common.helper.w4.S0(this.f12691b, this.f12692c)) {
            this.f12691b.remove(this.f12692c);
        }
        if (!com.cv.lufick.common.helper.w4.S0(this.f12691b, this.f12692c)) {
            D();
        }
        if (this.f12691b.isEmpty()) {
            this.f12692c = 0;
        }
    }

    public void f(int i10) {
        boolean z10;
        y5.j k10 = k(i10);
        if (k10 == null) {
            return;
        }
        k10.f();
        if (com.cv.lufick.common.helper.w4.S0(this.f12691b, i10)) {
            this.f12691b.remove(i10);
        }
        int i11 = this.f12692c;
        if (i10 == i11) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i10 <= i11) {
            this.f12692c = i11 - 1;
        }
        if (this.f12691b.isEmpty() || this.f12692c <= 0) {
            this.f12692c = 0;
        }
        if (z10) {
            this.f12690a.w0();
        }
        this.f12690a.f12632d.X0(this.f12692c);
    }

    public void g(HashSet<Uri> hashSet) {
        try {
            z7 z7Var = new z7(this.f12690a, hashSet, new a());
            z7Var.f43670h = true;
            z7Var.g(true);
        } catch (Throwable th2) {
            o6.a.h(th2);
            Toast.makeText(this.f12690a, com.cv.lufick.common.helper.q3.e(R.string.unable_to_decode_pdf_file), 0).show();
            this.f12690a.finish();
        }
    }

    public y5.j h() {
        if (com.cv.lufick.common.helper.w4.S0(this.f12691b, this.f12692c)) {
            return this.f12691b.get(this.f12692c);
        }
        return null;
    }

    public String i(boolean z10) {
        y5.j h10 = h();
        if (h10 == null) {
            return "";
        }
        return h10.p(z10);
    }

    public ArrayList<y5.l> j() {
        ArrayList<y5.l> arrayList = new ArrayList<>();
        Iterator<y5.j> it2 = this.f12691b.iterator();
        while (it2.hasNext()) {
            arrayList.add(new y5.l(it2.next()));
        }
        return arrayList;
    }

    public y5.j k(int i10) {
        if (com.cv.lufick.common.helper.w4.S0(this.f12691b, i10)) {
            return this.f12691b.get(i10);
        }
        return null;
    }

    public String l() {
        String str;
        String e10;
        try {
            if (TextUtils.isEmpty(i(false))) {
                str = com.cv.lufick.common.helper.w4.K0();
            } else if (v()) {
                str = i(false);
            } else {
                int size = this.f12691b.size() - 1;
                if (size == 1) {
                    e10 = com.cv.lufick.common.helper.q3.e(R.string.document);
                } else {
                    e10 = com.cv.lufick.common.helper.q3.e(R.string.and_other_documents);
                }
                str = i(false) + TokenAuthenticationScheme.SCHEME_DELIMITER + com.cv.lufick.common.helper.q3.e(R.string.and_other) + TokenAuthenticationScheme.SCHEME_DELIMITER + size + TokenAuthenticationScheme.SCHEME_DELIMITER + e10;
            }
        } catch (Exception e11) {
            o6.a.h(e11);
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return com.cv.lufick.common.helper.w4.K0();
        }
        return str;
    }

    public String m(y5.a aVar) {
        if (aVar.f55072f) {
            return a(l(), aVar);
        }
        return i(true);
    }

    public ArrayList<y5.j> n() {
        return this.f12691b;
    }

    public int o() {
        return this.f12691b.size();
    }

    public boolean p() {
        return !this.f12691b.isEmpty();
    }

    public void q(Bundle bundle) {
        com.cv.lufick.common.model.a aVar = (com.cv.lufick.common.model.a) this.f12690a.getIntent().getParcelableExtra("PDF_TOOL_LIST_DATA");
        if (aVar != null) {
            z(aVar);
        }
        if (bundle == null) {
            Iterator<y5.j> it2 = this.f12691b.iterator();
            while (it2.hasNext()) {
                y5.j next = it2.next();
                next.g(null);
                next.h();
            }
            com.cv.lufick.common.helper.x1.d(new File(com.cv.lufick.common.helper.h0.i()));
        }
    }

    public boolean r() {
        Iterator<y5.j> it2 = this.f12691b.iterator();
        while (it2.hasNext()) {
            if (it2.next().A()) {
                return true;
            }
        }
        return false;
    }

    public boolean s() {
        Iterator<y5.j> it2 = this.f12691b.iterator();
        while (it2.hasNext()) {
            y5.j next = it2.next();
            if (next != null && next.l().exists()) {
                return true;
            }
        }
        return false;
    }

    public boolean t() {
        Iterator<y5.j> it2 = this.f12691b.iterator();
        while (it2.hasNext()) {
            if (it2.next().f55111g) {
                return true;
            }
        }
        return false;
    }

    public boolean u(File file) {
        Iterator<y5.j> it2 = this.f12691b.iterator();
        while (it2.hasNext()) {
            if (TextUtils.equals(it2.next().z().getPath(), file.getPath())) {
                return true;
            }
        }
        return false;
    }

    public boolean v() {
        if (this.f12691b.size() == 1) {
            return true;
        }
        return false;
    }

    public void w() {
        Intent intent = this.f12690a.getIntent();
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (!this.f12690a.T(intent) && !TextUtils.isEmpty(action) && this.f12690a.S(action)) {
            HashSet<Uri> l02 = g5.r0.l0(intent);
            if (l02.isEmpty()) {
                Toast.makeText(this.f12690a, com.cv.lufick.common.helper.q3.e(R.string.unable_to_decode_pdf_file), 0).show();
                this.f12690a.finish();
            }
            g(l02);
        }
    }

    public void x(ArrayList<File> arrayList, boolean z10) {
        y(arrayList, z10, false);
    }

    public void y(ArrayList<File> arrayList, boolean z10, boolean z11) {
        if (arrayList != null && !arrayList.isEmpty()) {
            if (z10) {
                c();
                e2 e2Var = this.f12690a.f12632d;
                if (e2Var != null) {
                    e2Var.G0().f55068b = null;
                    this.f12690a.f12632d.H0().f55068b = null;
                }
            }
            Iterator<File> it2 = arrayList.iterator();
            boolean z12 = false;
            boolean z13 = false;
            while (it2.hasNext()) {
                File next = it2.next();
                if (u(next)) {
                    z12 = true;
                } else {
                    y5.j jVar = new y5.j(next);
                    jVar.f55111g = z11;
                    if (jVar.C()) {
                        this.f12691b.add(jVar);
                        z13 = true;
                    }
                }
            }
            if (z12) {
                String e10 = com.cv.lufick.common.helper.q3.e(R.string.one_or_more_docs_already_open);
                if (arrayList.size() == 1) {
                    e10 = com.cv.lufick.common.helper.q3.e(R.string.this_docs_already_open);
                }
                new MaterialDialog.e(this.f12690a).m(e10).L(R.string.f11025ok).P();
                if (!z13) {
                    return;
                }
            }
            D();
            this.f12690a.f12632d.X0(this.f12692c);
            this.f12690a.w0();
        }
    }

    public void z(com.cv.lufick.common.model.a aVar) {
        if (aVar.e() != null && !aVar.e().isEmpty()) {
            Iterator<Long> it2 = aVar.e().iterator();
            while (it2.hasNext()) {
                y5.j jVar = new y5.j(CVDatabaseHandler.c2().S1(it2.next().longValue()));
                if (jVar.C()) {
                    this.f12691b.add(jVar);
                }
            }
        }
        ArrayList<File> arrayList = aVar.f13772b;
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<File> it3 = aVar.f13772b.iterator();
            while (it3.hasNext()) {
                File next = it3.next();
                if (next.exists()) {
                    y5.j jVar2 = new y5.j(next);
                    if (jVar2.C()) {
                        this.f12691b.add(jVar2);
                    }
                }
            }
        }
        PDFOperation pDFOperation = aVar.f13773c;
        if (pDFOperation != null) {
            this.f12693d = pDFOperation;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PDFToolDataManager.java */
    /* loaded from: classes2.dex */
    public class a implements z7.a {
        a() {
        }

        @Override // g5.z7.a
        public void b(ArrayList<m4.a> arrayList, boolean z10) {
            if (arrayList == null) {
                return;
            }
            if (!arrayList.isEmpty()) {
                a3.this.x(AdvancePDFActivity.i0(arrayList), false);
                com.cv.lufick.common.helper.c.d().f().k("EXTERNAL_INTENT_BACK_ACTIVITY", true);
                return;
            }
            a3.this.f12690a.finish();
        }

        @Override // g5.z7.a
        public void a(m4.a aVar, boolean z10) {
        }
    }
}
