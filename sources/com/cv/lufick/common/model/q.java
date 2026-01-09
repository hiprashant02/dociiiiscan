package com.cv.lufick.common.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.cv.docscanner.DocumentSubTypeEnum;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.enums.DocumentCategoryEnum;
import com.cv.lufick.common.helper.q2;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.helper.y0;
import h6.h;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
/* compiled from: FolderDataModel.java */
/* loaded from: classes2.dex */
public class q extends com.mikepenz.fastadapter.items.a<q, RecyclerView.e0> implements Parcelable, com.cv.lufick.common.misc.a, bh.a, q2 {
    public static HashSet<Long> A = new HashSet<>();
    public static final Parcelable.Creator<q> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private long f13948a;

    /* renamed from: b  reason: collision with root package name */
    private long f13949b;

    /* renamed from: c  reason: collision with root package name */
    private String f13950c;

    /* renamed from: d  reason: collision with root package name */
    private String f13951d;

    /* renamed from: e  reason: collision with root package name */
    private int f13952e;

    /* renamed from: f  reason: collision with root package name */
    private String f13953f;

    /* renamed from: g  reason: collision with root package name */
    private String f13954g;

    /* renamed from: h  reason: collision with root package name */
    private int f13955h;

    /* renamed from: i  reason: collision with root package name */
    public int f13956i;

    /* renamed from: j  reason: collision with root package name */
    int f13957j;

    /* renamed from: k  reason: collision with root package name */
    private int f13958k;

    /* renamed from: l  reason: collision with root package name */
    private String f13959l;

    /* renamed from: m  reason: collision with root package name */
    private int f13960m;

    /* renamed from: n  reason: collision with root package name */
    private ArrayList<Long> f13961n;

    /* renamed from: o  reason: collision with root package name */
    private List<String> f13962o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f13963p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f13964q;

    /* renamed from: r  reason: collision with root package name */
    public String f13965r;

    /* renamed from: s  reason: collision with root package name */
    private DocumentCategoryEnum f13966s;

    /* renamed from: t  reason: collision with root package name */
    private DocumentSubTypeEnum f13967t;

    /* renamed from: u  reason: collision with root package name */
    private int f13968u;

    /* renamed from: v  reason: collision with root package name */
    private int f13969v;

    /* renamed from: w  reason: collision with root package name */
    private int f13970w;

    /* renamed from: x  reason: collision with root package name */
    private String f13971x;

    /* renamed from: y  reason: collision with root package name */
    public ViewSourceMode f13972y;

    /* renamed from: z  reason: collision with root package name */
    public Boolean f13973z;

    /* compiled from: FolderDataModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<q> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public q createFromParcel(Parcel parcel) {
            return new q(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public q[] newArray(int i10) {
            return new q[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public q(Parcel parcel) {
        this.f13964q = false;
        this.f13948a = parcel.readLong();
        this.f13949b = parcel.readLong();
        this.f13950c = parcel.readString();
        this.f13951d = parcel.readString();
        this.f13952e = parcel.readInt();
        this.f13953f = parcel.readString();
        this.f13954g = parcel.readString();
        this.f13955h = parcel.readInt();
        this.f13956i = parcel.readInt();
        this.f13957j = parcel.readInt();
        this.f13958k = parcel.readInt();
        this.f13959l = parcel.readString();
        this.f13960m = parcel.readInt();
        this.f13962o = parcel.createStringArrayList();
        this.f13963p = parcel.readByte() != 0;
        this.f13964q = parcel.readByte() != 0;
        this.f13965r = parcel.readString();
        this.f13968u = parcel.readInt();
        this.f13969v = parcel.readInt();
        this.f13970w = parcel.readInt();
        this.f13971x = parcel.readString();
        ArrayList<Long> arrayList = new ArrayList<>();
        this.f13961n = arrayList;
        parcel.readList(arrayList, Long.class.getClassLoader());
        this.f13966s = parcel.readInt() != 0 ? DocumentCategoryEnum.valueOf(parcel.readString()) : null;
        this.f13967t = parcel.readInt() != 0 ? DocumentSubTypeEnum.valueOf(parcel.readString()) : null;
    }

    public static boolean K(long j10) {
        if (j10 == 0) {
            return false;
        }
        try {
            e F1 = CVDatabaseHandler.c2().F1(j10);
            if (F1 != null && F1.l() == 1) {
                return true;
            }
            if (F1 == null) {
                return false;
            }
            return K(F1.o());
        } catch (Exception e10) {
            o6.a.h(e10);
            return false;
        }
    }

    public static ArrayList<p> f(Context context, q qVar) {
        return CVDatabaseHandler.c2().s1(qVar.A());
    }

    public static q p(Context context, long j10) {
        return CVDatabaseHandler.c2().S1(j10);
    }

    public long A() {
        return this.f13948a;
    }

    public int B() {
        return this.f13952e;
    }

    public String C() {
        return this.f13959l;
    }

    public String D() {
        return this.f13950c;
    }

    public int E() {
        return this.f13969v;
    }

    public ArrayList<Long> F() {
        return this.f13961n;
    }

    public List<String> G() {
        return this.f13962o;
    }

    public String H() {
        return this.f13953f;
    }

    public int I() {
        return this.f13957j;
    }

    public boolean J() {
        if (this.f13970w == 1) {
            return true;
        }
        return false;
    }

    public boolean L() {
        if (this.f13970w == -1) {
            return true;
        }
        return false;
    }

    public void M(long j10) {
        this.f13949b = j10;
    }

    public void N(String str) {
        this.f13971x = str;
    }

    public void O(q qVar, h6.e eVar, TextView textView, View view) {
        if (y0.f(qVar)) {
            if (y0.g(qVar)) {
                textView.setText(String.valueOf(qVar.l()));
                view.setVisibility(0);
                return;
            }
            view.setVisibility(8);
            return;
        }
        textView.setText(String.valueOf(eVar.a()));
        view.setVisibility(0);
    }

    public void P(String str) {
        this.f13951d = str;
    }

    public void Q(int i10) {
        this.f13968u = i10;
    }

    public void R(DocumentCategoryEnum documentCategoryEnum) {
        this.f13966s = documentCategoryEnum;
    }

    public void S(DocumentSubTypeEnum documentSubTypeEnum) {
        this.f13967t = documentSubTypeEnum;
    }

    public void U(int i10) {
        this.f13955h = i10;
    }

    public void W(int i10) {
        this.f13958k = i10;
    }

    public void X(String str) {
        this.f13965r = str;
    }

    public void Y(long j10) {
        this.f13948a = j10;
    }

    public void Z(int i10) {
        this.f13970w = i10;
    }

    @Override // com.cv.lufick.common.helper.q2
    public long a() {
        return this.f13948a;
    }

    public void b0(int i10) {
        this.f13960m = i10;
    }

    public void d0(boolean z10) {
        int i10;
        if (z10) {
            i10 = -1;
        } else {
            i10 = 0;
        }
        this.f13970w = i10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.cv.lufick.common.helper.q2
    public boolean e() {
        if (this.f13960m == 1) {
            return true;
        }
        return false;
    }

    public void e0(int i10) {
        this.f13952e = i10;
    }

    public void f0(String str) {
        this.f13959l = str;
    }

    public long g() {
        return this.f13949b;
    }

    public void g0(String str) {
        this.f13950c = str;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.folder_list_normal;
    }

    @Override // sg.l
    public int getType() {
        return R.id.folder_list_normal_id;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public RecyclerView.e0 getViewHolder(View view) {
        return new h.b(view);
    }

    public File h(Context context) {
        return i(context, null);
    }

    public void h0(int i10) {
        this.f13969v = i10;
    }

    public File i(Context context, File file) {
        String str;
        if (y0.f(this)) {
            if (this.f13967t != null) {
                str = this.f13948a + "." + this.f13967t.extension;
            } else {
                str = this.f13948a + "." + DocumentSubTypeEnum.PDF.extension;
            }
            if (file == null) {
                file = x3.o(context);
            }
            return new File(file, str);
        }
        return null;
    }

    @Override // bh.a
    public boolean isDraggable() {
        return true;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.l
    public boolean isSelectable() {
        Boolean bool = this.f13973z;
        if (bool != null && bool.booleanValue()) {
            return false;
        }
        return true;
    }

    public String j() {
        return this.f13951d;
    }

    public void j0(ArrayList<Long> arrayList) {
        this.f13961n = arrayList;
    }

    public void k0(List<String> list) {
        this.f13962o = list;
    }

    public int l() {
        return this.f13968u;
    }

    public void l0(String str) {
        this.f13953f = str;
    }

    public DocumentCategoryEnum m() {
        if (this.f13966s == null) {
            this.f13966s = DocumentCategoryEnum.SCANNED_DOCUMENT_CATEGORY;
        }
        return this.f13966s;
    }

    public void m0(int i10) {
        this.f13957j = i10;
    }

    public DocumentSubTypeEnum n() {
        return this.f13967t;
    }

    public String o() {
        String D = D();
        if (y0.f(this) && n() != null) {
            return D + "." + n().getExtension();
        }
        return D;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int i11;
        parcel.writeLong(this.f13948a);
        parcel.writeLong(this.f13949b);
        parcel.writeString(this.f13950c);
        parcel.writeString(this.f13951d);
        parcel.writeInt(this.f13952e);
        parcel.writeString(this.f13953f);
        parcel.writeString(this.f13954g);
        parcel.writeInt(this.f13955h);
        parcel.writeInt(this.f13956i);
        parcel.writeInt(this.f13957j);
        parcel.writeInt(this.f13958k);
        parcel.writeString(this.f13959l);
        parcel.writeInt(this.f13960m);
        parcel.writeStringList(this.f13962o);
        parcel.writeByte(this.f13963p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f13964q ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f13965r);
        parcel.writeInt(this.f13968u);
        parcel.writeInt(this.f13969v);
        parcel.writeInt(this.f13970w);
        parcel.writeString(this.f13971x);
        parcel.writeList(this.f13961n);
        int i12 = 1;
        if (this.f13966s != null) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        parcel.writeInt(i11);
        DocumentCategoryEnum documentCategoryEnum = this.f13966s;
        if (documentCategoryEnum != null) {
            parcel.writeString(documentCategoryEnum.name());
        }
        if (this.f13967t == null) {
            i12 = 0;
        }
        parcel.writeInt(i12);
        DocumentSubTypeEnum documentSubTypeEnum = this.f13967t;
        if (documentSubTypeEnum != null) {
            parcel.writeString(documentSubTypeEnum.name());
        }
    }

    public int z() {
        return this.f13958k;
    }

    public q() {
        this.f13964q = false;
    }
}
