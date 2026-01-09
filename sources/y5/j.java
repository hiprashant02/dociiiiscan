package y5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.h0;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x1;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.misc.r0;
import com.github.barteksc.pdfviewer.PDFView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
/* compiled from: PDFDataModel.java */
/* loaded from: classes2.dex */
public class j implements Parcelable {
    public static final Parcelable.Creator<j> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private File f55105a;

    /* renamed from: b  reason: collision with root package name */
    private File f55106b;

    /* renamed from: c  reason: collision with root package name */
    private com.cv.lufick.common.model.q f55107c;

    /* renamed from: d  reason: collision with root package name */
    private s f55108d;

    /* renamed from: e  reason: collision with root package name */
    private String f55109e;

    /* renamed from: f  reason: collision with root package name */
    ArrayList<m> f55110f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f55111g;

    /* renamed from: h  reason: collision with root package name */
    private int f55112h;

    /* renamed from: i  reason: collision with root package name */
    private HashSet<File> f55113i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f55114j;

    /* renamed from: k  reason: collision with root package name */
    public ArrayList<File> f55115k;

    /* renamed from: l  reason: collision with root package name */
    public File f55116l;

    /* renamed from: m  reason: collision with root package name */
    public ArrayList<File> f55117m;

    /* compiled from: PDFDataModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<j> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public j createFromParcel(Parcel parcel) {
            return new j(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public j[] newArray(int i10) {
            return new j[i10];
        }
    }

    public j(com.cv.lufick.common.model.q qVar) {
        this.f55110f = new ArrayList<>();
        this.f55113i = new HashSet<>();
        this.f55114j = false;
        this.f55115k = new ArrayList<>();
        this.f55117m = new ArrayList<>();
        this.f55107c = qVar;
        this.f55105a = qVar.h(com.cv.lufick.common.helper.c.d());
    }

    public boolean A() {
        if (this.f55106b != null && !this.f55105a.getPath().equals(this.f55106b.getPath()) && this.f55106b.exists() && this.f55106b.length() > 0) {
            return true;
        }
        return false;
    }

    public boolean B() {
        File file = this.f55106b;
        if (file != null && file.exists() && this.f55106b.length() > 0) {
            return true;
        }
        return C();
    }

    public boolean C() {
        File file = this.f55105a;
        if (file != null && file.exists() && this.f55105a.length() > 0) {
            return true;
        }
        return false;
    }

    public void D() {
        try {
            if (A()) {
                w4.u(this.f55106b, this.f55105a);
                if (this.f55106b.length() == this.f55105a.length()) {
                    this.f55106b.delete();
                }
                com.cv.lufick.common.model.q qVar = this.f55107c;
                if (qVar != null) {
                    qVar.Q(l4.i.o(this.f55105a));
                    CVDatabaseHandler.c2().c3(this.f55107c, false);
                    com.cv.lufick.common.model.q.A.add(Long.valueOf(this.f55107c.A()));
                }
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void E(ArrayList<m> arrayList) {
        this.f55110f = arrayList;
    }

    public void F(int i10) {
        this.f55112h = i10;
    }

    public void G(s sVar) {
        this.f55108d = sVar;
    }

    public void H(String str) {
        com.cv.lufick.common.model.q qVar = this.f55107c;
        if (qVar != null) {
            qVar.g0(str);
            CVDatabaseHandler.c2().Z2(this.f55107c);
            to.c.d().p(new r0());
            return;
        }
        this.f55109e = str;
    }

    public void a(PDFView pDFView) {
        if (pDFView == null) {
            return;
        }
        s sVar = this.f55108d;
        if (sVar == null) {
            pDFView.F0(1.0f);
            pDFView.setCurrentXOffset(0.0f);
            pDFView.setCurrentYOffset(0.0f);
            return;
        }
        pDFView.F0(sVar.e());
        pDFView.setCurrentXOffset(this.f55108d.f());
        pDFView.setCurrentYOffset(this.f55108d.g());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void e(File file) {
        Iterator<File> it2 = this.f55113i.iterator();
        while (it2.hasNext()) {
            File next = it2.next();
            if (next != null && !next.equals(file) && !next.getName().contains("___compression")) {
                next.delete();
            }
        }
    }

    public void f() {
        File file;
        h();
        if (this.f55107c == null && (file = this.f55105a) != null && file.exists() && this.f55105a.getPath().contains(x3.j(com.cv.lufick.common.helper.c.d()))) {
            x1.d(this.f55105a);
        }
    }

    public void g(File file) {
        if (file != null && TextUtils.equals(file.getPath(), this.f55105a.getPath())) {
            return;
        }
        if (file != null && !file.getPath().contains(h0.h())) {
            return;
        }
        String h10 = h0.h();
        File file2 = new File(h10, "edited_" + this.f55105a.getName());
        if (file != null && file.exists()) {
            if (file2.exists()) {
                file2.delete();
            }
            try {
                if (file.getName().contains("___compression")) {
                    w4.u(file, file2);
                } else {
                    file.renameTo(file2);
                }
            } catch (Throwable unused) {
            }
        }
        this.f55106b = file2;
    }

    public void h() {
        try {
            if (A()) {
                this.f55106b.delete();
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public File i(String str) {
        String i10 = h0.i();
        File file = new File(i10, str + "_" + this.f55105a.getName());
        this.f55113i.add(file);
        return file;
    }

    public com.cv.lufick.common.model.q j() {
        return this.f55107c;
    }

    public File l() {
        File file = this.f55106b;
        if (file != null && file.exists() && this.f55106b.length() > 0) {
            return this.f55106b;
        }
        return this.f55105a;
    }

    public ArrayList<m> m() {
        return this.f55110f;
    }

    public int n() {
        return this.f55112h;
    }

    public int o() {
        s sVar = this.f55108d;
        if (sVar == null) {
            return 0;
        }
        return sVar.a();
    }

    public String p(boolean z10) {
        String d02;
        com.cv.lufick.common.model.q qVar = this.f55107c;
        if (qVar != null) {
            d02 = qVar.D();
        } else if (!TextUtils.isEmpty(this.f55109e)) {
            d02 = this.f55109e;
        } else {
            d02 = w4.d0(this.f55105a.getName());
        }
        if (z10) {
            return d02 + ".pdf";
        }
        return d02;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        long j10;
        String str;
        parcel.writeInt(this.f55112h);
        com.cv.lufick.common.model.q qVar = this.f55107c;
        if (qVar != null) {
            j10 = qVar.A();
        } else {
            j10 = 0;
        }
        parcel.writeLong(j10);
        parcel.writeParcelable(this.f55108d, i10);
        File file = this.f55105a;
        String str2 = null;
        if (file != null) {
            str = file.getPath();
        } else {
            str = null;
        }
        parcel.writeString(str);
        File file2 = this.f55106b;
        if (file2 != null) {
            str2 = file2.getPath();
        }
        parcel.writeString(str2);
        parcel.writeString(this.f55109e);
        parcel.writeList(this.f55110f);
        parcel.writeByte(this.f55111g ? (byte) 1 : (byte) 0);
        parcel.writeList(this.f55117m);
    }

    public File z() {
        return this.f55105a;
    }

    public j(File file) {
        this.f55110f = new ArrayList<>();
        this.f55113i = new HashSet<>();
        this.f55114j = false;
        this.f55115k = new ArrayList<>();
        this.f55117m = new ArrayList<>();
        this.f55105a = file;
    }

    protected j(Parcel parcel) {
        this.f55110f = new ArrayList<>();
        this.f55113i = new HashSet<>();
        this.f55114j = false;
        this.f55115k = new ArrayList<>();
        this.f55117m = new ArrayList<>();
        this.f55112h = parcel.readInt();
        long readLong = parcel.readLong();
        if (readLong > 0) {
            this.f55107c = CVDatabaseHandler.c2().S1(readLong);
        }
        this.f55108d = (s) parcel.readParcelable(s.class.getClassLoader());
        String readString = parcel.readString();
        if (readString != null) {
            this.f55105a = new File(readString);
        }
        String readString2 = parcel.readString();
        if (readString2 != null) {
            this.f55106b = new File(readString2);
        }
        this.f55109e = parcel.readString();
        ArrayList<m> arrayList = new ArrayList<>();
        this.f55110f = arrayList;
        parcel.readList(arrayList, m.class.getClassLoader());
        this.f55111g = parcel.readByte() != 0;
        ArrayList<File> arrayList2 = new ArrayList<>();
        this.f55117m = arrayList2;
        parcel.readList(arrayList2, File.class.getClassLoader());
    }
}
