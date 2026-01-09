package com.cv.lufick.pdfpreviewcompress.helper;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.text.format.Formatter;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.FileTypeEnum;
import com.cv.lufick.common.helper.PDFOperation;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.pdfpreviewcompress.activity.CompressedPDFActivity;
import com.github.barteksc.pdfviewer.PDFView;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
/* compiled from: PDFDataManager.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    CompressedPDFActivity f15162a;

    /* renamed from: d  reason: collision with root package name */
    public String f15165d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f15166e;

    /* renamed from: f  reason: collision with root package name */
    PDFOperation f15167f;

    /* renamed from: g  reason: collision with root package name */
    FileTypeEnum f15168g;

    /* renamed from: h  reason: collision with root package name */
    public Object f15169h;

    /* renamed from: i  reason: collision with root package name */
    public File f15170i;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList<ArrayList<com.cv.lufick.common.model.p>> f15163b = new ArrayList<>();

    /* renamed from: c  reason: collision with root package name */
    public int f15164c = 0;

    /* renamed from: j  reason: collision with root package name */
    public HashMap<Integer, y5.s> f15171j = new HashMap<>();

    /* compiled from: PDFDataManager.java */
    /* loaded from: classes2.dex */
    public static class a implements Serializable {

        /* renamed from: a  reason: collision with root package name */
        private ArrayList<ArrayList<Long>> f15172a;

        public a(ArrayList<ArrayList<com.cv.lufick.common.model.p>> arrayList) {
            this.f15172a = a(arrayList);
        }

        public static ArrayList<ArrayList<Long>> a(ArrayList<ArrayList<com.cv.lufick.common.model.p>> arrayList) {
            ArrayList<ArrayList<Long>> arrayList2 = new ArrayList<>();
            if (arrayList == null) {
                return arrayList2;
            }
            try {
                Iterator<ArrayList<com.cv.lufick.common.model.p>> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ArrayList<Long> arrayList3 = new ArrayList<>();
                    Iterator<com.cv.lufick.common.model.p> it3 = it2.next().iterator();
                    while (it3.hasNext()) {
                        com.cv.lufick.common.model.p next = it3.next();
                        if (next != null) {
                            arrayList3.add(Long.valueOf(next.B()));
                        }
                    }
                    arrayList2.add(arrayList3);
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            return arrayList2;
        }

        public static ArrayList<ArrayList<com.cv.lufick.common.model.p>> b(ArrayList<ArrayList<Long>> arrayList) {
            ArrayList<ArrayList<com.cv.lufick.common.model.p>> arrayList2 = new ArrayList<>();
            if (arrayList == null) {
                return arrayList2;
            }
            try {
                Iterator<ArrayList<Long>> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ArrayList<com.cv.lufick.common.model.p> arrayList3 = new ArrayList<>();
                    Iterator<Long> it3 = it2.next().iterator();
                    while (it3.hasNext()) {
                        com.cv.lufick.common.model.p O1 = CVDatabaseHandler.c2().O1(it3.next().longValue(), false);
                        if (O1 != null) {
                            arrayList3.add(O1);
                        }
                    }
                    arrayList2.add(arrayList3);
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            return arrayList2;
        }

        public ArrayList<ArrayList<com.cv.lufick.common.model.p>> c() {
            return b(this.f15172a);
        }
    }

    public d(CompressedPDFActivity compressedPDFActivity) {
        this.f15162a = compressedPDFActivity;
    }

    public void a(PDFView pDFView) {
        y5.s sVar = this.f15171j.get(Integer.valueOf(this.f15164c));
        if (pDFView == null) {
            return;
        }
        if (sVar == null) {
            pDFView.F0(1.0f);
            pDFView.setCurrentXOffset(0.0f);
            pDFView.setCurrentYOffset(0.0f);
            return;
        }
        pDFView.F0(sVar.e());
        pDFView.setCurrentXOffset(sVar.f());
        pDFView.setCurrentYOffset(sVar.g());
    }

    public void b() {
        try {
            if (e() == null) {
                return;
            }
            if (w4.S0(this.f15163b, this.f15164c)) {
                this.f15163b.remove(this.f15164c);
                this.f15171j.remove(Integer.valueOf(this.f15164c));
            }
            if (!w4.S0(this.f15163b, this.f15164c)) {
                s();
            }
            if (this.f15163b.isEmpty()) {
                this.f15162a.finish();
                return;
            }
            this.f15162a.V();
            this.f15162a.b0();
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public String c() {
        long j10;
        try {
            StringBuilder sb2 = new StringBuilder();
            if (p()) {
                if (this.f15165d != null) {
                    j10 = new File(this.f15165d).length();
                } else {
                    j10 = 0;
                }
                sb2.append(e().size());
                sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
                sb2.append(q3.e(R.string.files));
                sb2.append("  |  ");
                sb2.append(Formatter.formatFileSize(com.cv.lufick.common.helper.c.d(), j10));
            } else {
                int l10 = l();
                sb2.append(this.f15163b.size());
                sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
                sb2.append(q3.e(R.string.documents));
                sb2.append("  |  ");
                sb2.append(l10);
                sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
                sb2.append(q3.e(R.string.files));
            }
            return sb2.toString();
        } catch (Exception e10) {
            o6.a.h(e10);
            return null;
        }
    }

    public String d() {
        String str;
        String e10;
        try {
            if (p()) {
                str = i();
            } else {
                int size = this.f15163b.size() - 1;
                if (size == 1) {
                    e10 = q3.e(R.string.document);
                } else {
                    e10 = q3.e(R.string.and_other_documents);
                }
                str = i() + TokenAuthenticationScheme.SCHEME_DELIMITER + q3.e(R.string.and_other) + TokenAuthenticationScheme.SCHEME_DELIMITER + size + TokenAuthenticationScheme.SCHEME_DELIMITER + e10;
            }
        } catch (Exception e11) {
            o6.a.h(e11);
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return w4.K0();
        }
        return str;
    }

    public ArrayList<com.cv.lufick.common.model.p> e() {
        return this.f15163b.get(this.f15164c);
    }

    public long f() {
        return this.f15163b.get(this.f15164c).get(0).z();
    }

    public ArrayList<m8.b> g() {
        ArrayList<m8.b> arrayList = new ArrayList<>();
        Iterator<ArrayList<com.cv.lufick.common.model.p>> it2 = this.f15163b.iterator();
        while (it2.hasNext()) {
            arrayList.add(new m8.b(it2.next()));
        }
        return arrayList;
    }

    public String h() {
        long j10;
        try {
            StringBuilder sb2 = new StringBuilder();
            if (this.f15165d != null) {
                j10 = new File(this.f15165d).length();
            } else {
                j10 = 0;
            }
            sb2.append(q3.e(R.string.size));
            sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
            sb2.append(Formatter.formatFileSize(com.cv.lufick.common.helper.c.d(), j10));
            sb2.append(" - ");
            return sb2.toString();
        } catch (Exception e10) {
            o6.a.h(e10);
            return "";
        }
    }

    public String i() {
        try {
            return w4.y0(com.cv.lufick.common.model.q.p(null, f()).o());
        } catch (Exception e10) {
            o6.a.h(e10);
            return w4.K0();
        }
    }

    public String j() {
        try {
            if (!this.f15163b.isEmpty() && !this.f15163b.get(0).isEmpty()) {
                return this.f15163b.get(0).get(0).Q().getPath();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public String k(ArrayList<com.cv.lufick.common.model.p> arrayList) {
        if (arrayList != null) {
            try {
                if (!arrayList.isEmpty()) {
                    com.cv.lufick.common.model.q p10 = com.cv.lufick.common.model.q.p(null, arrayList.get(0).z());
                    if (p10 == null) {
                        return w4.K0();
                    }
                    return p10.D();
                }
            } catch (Exception e10) {
                o6.a.h(e10);
                return w4.K0();
            }
        }
        return w4.K0();
    }

    public int l() {
        Iterator<ArrayList<com.cv.lufick.common.model.p>> it2 = this.f15163b.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            i10 += it2.next().size();
        }
        return i10;
    }

    public boolean m() {
        if (!this.f15163b.isEmpty()) {
            return true;
        }
        File file = this.f15170i;
        if (file != null && file.exists()) {
            return true;
        }
        return false;
    }

    public void n() {
        Parcelable parcelableExtra = this.f15162a.getIntent().getParcelableExtra("PDF_JPEG_DATA_MODEL_KEY");
        this.f15169h = parcelableExtra;
        if (parcelableExtra instanceof com.cv.lufick.common.model.y) {
            com.cv.lufick.common.model.y yVar = (com.cv.lufick.common.model.y) parcelableExtra;
            ArrayList<Long> arrayList = yVar.f14019b;
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f15163b.add(com.cv.lufick.common.helper.e0.B(yVar.f14019b));
            }
            ArrayList<Long> arrayList2 = yVar.f14020c;
            if (arrayList2 != null && !arrayList2.isEmpty()) {
                Iterator<com.cv.lufick.common.model.q> it2 = com.cv.lufick.common.helper.e0.D(yVar.f14020c).iterator();
                while (it2.hasNext()) {
                    com.cv.lufick.common.model.q next = it2.next();
                    if (com.cv.lufick.common.helper.y0.h(next)) {
                        ArrayList<com.cv.lufick.common.model.p> u12 = CVDatabaseHandler.c2().u1(new com.cv.lufick.common.db.a(next.A(), Boolean.FALSE));
                        if (!u12.isEmpty()) {
                            this.f15163b.add(u12);
                        }
                    } else if (com.cv.lufick.common.helper.y0.f(next)) {
                        this.f15170i = next.h(this.f15162a);
                    }
                }
            }
            this.f15168g = yVar.f14023f;
            this.f15166e = yVar.f14022e;
            this.f15167f = yVar.f14021d;
        }
    }

    public boolean o() {
        File file = this.f15170i;
        if (file != null && file.exists()) {
            return true;
        }
        return false;
    }

    public boolean p() {
        if (this.f15163b.size() == 1) {
            return true;
        }
        return false;
    }

    public void q(Bundle bundle) {
        if (bundle != null) {
            try {
                this.f15162a.f15098d = bundle.getInt("CURRENT_PAGE_KEY", 0);
                this.f15164c = bundle.getInt("CURRENT_SELECT_INDEX", 0);
                this.f15166e = bundle.getBoolean("SINGLE_FILE");
                Serializable serializable = bundle.getSerializable("PDF_COMPRESS_FILE_LIST_ID");
                if (serializable instanceof a) {
                    this.f15163b = ((a) serializable).c();
                }
                this.f15167f = null;
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public void r(Bundle bundle) {
        try {
            bundle.putInt("CURRENT_PAGE_KEY", this.f15162a.f15098d);
            bundle.putInt("CURRENT_SELECT_INDEX", this.f15164c);
            bundle.putBoolean("SINGLE_FILE", this.f15166e);
            bundle.putSerializable("PDF_COMPRESS_FILE_LIST_ID", new a(this.f15163b));
            m0 m0Var = this.f15162a.f15104j;
            if (m0Var != null) {
                m0Var.y().j(bundle);
                this.f15162a.f15104j.z().j(bundle);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void s() {
        if (!this.f15163b.isEmpty()) {
            this.f15164c = this.f15163b.size() - 1;
        }
    }

    public void t(y5.s sVar) {
        this.f15171j.put(Integer.valueOf(this.f15164c), sVar);
    }
}
