package ua;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.material.R$dimen;
import com.google.android.material.R$plurals;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.s;
import hb.d;
import java.util.Locale;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: BadgeState.java */
/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final a f53545a;

    /* renamed from: b  reason: collision with root package name */
    private final a f53546b;

    /* renamed from: c  reason: collision with root package name */
    final float f53547c;

    /* renamed from: d  reason: collision with root package name */
    final float f53548d;

    /* renamed from: e  reason: collision with root package name */
    final float f53549e;

    /* renamed from: f  reason: collision with root package name */
    final float f53550f;

    /* renamed from: g  reason: collision with root package name */
    final float f53551g;

    /* renamed from: h  reason: collision with root package name */
    final float f53552h;

    /* renamed from: i  reason: collision with root package name */
    final float f53553i;

    /* renamed from: j  reason: collision with root package name */
    final int f53554j;

    /* renamed from: k  reason: collision with root package name */
    final int f53555k;

    /* renamed from: l  reason: collision with root package name */
    int f53556l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context, int i10, int i11, int i12, a aVar) {
        int i13;
        CharSequence charSequence;
        int i14;
        int i15;
        int i16;
        int intValue;
        int intValue2;
        int intValue3;
        int intValue4;
        int intValue5;
        int intValue6;
        int intValue7;
        int intValue8;
        int intValue9;
        int intValue10;
        int intValue11;
        int intValue12;
        a aVar2 = new a();
        this.f53546b = aVar2;
        aVar = aVar == null ? new a() : aVar;
        if (i10 != 0) {
            aVar.f53557a = i10;
        }
        TypedArray a10 = a(context, aVar.f53557a, i11, i12);
        Resources resources = context.getResources();
        this.f53547c = a10.getDimensionPixelSize(R$styleable.Badge_badgeRadius, -1);
        this.f53553i = a10.getDimensionPixelSize(R$styleable.Badge_badgeWidePadding, resources.getDimensionPixelSize(R$dimen.mtrl_badge_long_text_horizontal_padding));
        this.f53554j = context.getResources().getDimensionPixelSize(R$dimen.mtrl_badge_horizontal_edge_offset);
        this.f53555k = context.getResources().getDimensionPixelSize(R$dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f53548d = a10.getDimensionPixelSize(R$styleable.Badge_badgeWithTextRadius, -1);
        int i17 = R$styleable.Badge_badgeWidth;
        int i18 = R$dimen.m3_badge_size;
        this.f53549e = a10.getDimension(i17, resources.getDimension(i18));
        int i19 = R$styleable.Badge_badgeWithTextWidth;
        int i20 = R$dimen.m3_badge_with_text_size;
        this.f53551g = a10.getDimension(i19, resources.getDimension(i20));
        this.f53550f = a10.getDimension(R$styleable.Badge_badgeHeight, resources.getDimension(i18));
        this.f53552h = a10.getDimension(R$styleable.Badge_badgeWithTextHeight, resources.getDimension(i20));
        boolean z10 = true;
        this.f53556l = a10.getInt(R$styleable.Badge_offsetAlignmentMode, 1);
        if (aVar.f53565i != -2) {
            i13 = aVar.f53565i;
        } else {
            i13 = LoaderCallbackInterface.INIT_FAILED;
        }
        aVar2.f53565i = i13;
        if (aVar.f53569m != null) {
            charSequence = aVar.f53569m;
        } else {
            charSequence = context.getString(R$string.mtrl_badge_numberless_content_description);
        }
        aVar2.f53569m = charSequence;
        if (aVar.f53570n != 0) {
            i14 = aVar.f53570n;
        } else {
            i14 = R$plurals.mtrl_badge_content_description;
        }
        aVar2.f53570n = i14;
        if (aVar.f53571o != 0) {
            i15 = aVar.f53571o;
        } else {
            i15 = R$string.mtrl_exceed_max_badge_number_content_description;
        }
        aVar2.f53571o = i15;
        if (aVar.f53573q != null && !aVar.f53573q.booleanValue()) {
            z10 = false;
        }
        aVar2.f53573q = Boolean.valueOf(z10);
        if (aVar.f53567k != -2) {
            i16 = aVar.f53567k;
        } else {
            i16 = a10.getInt(R$styleable.Badge_maxCharacterCount, 4);
        }
        aVar2.f53567k = i16;
        if (aVar.f53566j != -2) {
            aVar2.f53566j = aVar.f53566j;
        } else {
            int i21 = R$styleable.Badge_number;
            if (a10.hasValue(i21)) {
                aVar2.f53566j = a10.getInt(i21, 0);
            } else {
                aVar2.f53566j = -1;
            }
        }
        if (aVar.f53561e == null) {
            intValue = a10.getResourceId(R$styleable.Badge_badgeShapeAppearance, R$style.ShapeAppearance_M3_Sys_Shape_Corner_Full);
        } else {
            intValue = aVar.f53561e.intValue();
        }
        aVar2.f53561e = Integer.valueOf(intValue);
        if (aVar.f53562f == null) {
            intValue2 = a10.getResourceId(R$styleable.Badge_badgeShapeAppearanceOverlay, 0);
        } else {
            intValue2 = aVar.f53562f.intValue();
        }
        aVar2.f53562f = Integer.valueOf(intValue2);
        if (aVar.f53563g == null) {
            intValue3 = a10.getResourceId(R$styleable.Badge_badgeWithTextShapeAppearance, R$style.ShapeAppearance_M3_Sys_Shape_Corner_Full);
        } else {
            intValue3 = aVar.f53563g.intValue();
        }
        aVar2.f53563g = Integer.valueOf(intValue3);
        if (aVar.f53564h == null) {
            intValue4 = a10.getResourceId(R$styleable.Badge_badgeWithTextShapeAppearanceOverlay, 0);
        } else {
            intValue4 = aVar.f53564h.intValue();
        }
        aVar2.f53564h = Integer.valueOf(intValue4);
        if (aVar.f53558b == null) {
            intValue5 = z(context, a10, R$styleable.Badge_backgroundColor);
        } else {
            intValue5 = aVar.f53558b.intValue();
        }
        aVar2.f53558b = Integer.valueOf(intValue5);
        if (aVar.f53560d == null) {
            intValue6 = a10.getResourceId(R$styleable.Badge_badgeTextAppearance, R$style.TextAppearance_MaterialComponents_Badge);
        } else {
            intValue6 = aVar.f53560d.intValue();
        }
        aVar2.f53560d = Integer.valueOf(intValue6);
        if (aVar.f53559c != null) {
            aVar2.f53559c = aVar.f53559c;
        } else {
            int i22 = R$styleable.Badge_badgeTextColor;
            if (a10.hasValue(i22)) {
                aVar2.f53559c = Integer.valueOf(z(context, a10, i22));
            } else {
                aVar2.f53559c = Integer.valueOf(new d(context, aVar2.f53560d.intValue()).i().getDefaultColor());
            }
        }
        if (aVar.f53572p == null) {
            intValue7 = a10.getInt(R$styleable.Badge_badgeGravity, 8388661);
        } else {
            intValue7 = aVar.f53572p.intValue();
        }
        aVar2.f53572p = Integer.valueOf(intValue7);
        if (aVar.f53574r == null) {
            intValue8 = a10.getDimensionPixelOffset(R$styleable.Badge_horizontalOffset, 0);
        } else {
            intValue8 = aVar.f53574r.intValue();
        }
        aVar2.f53574r = Integer.valueOf(intValue8);
        if (aVar.f53575s == null) {
            intValue9 = a10.getDimensionPixelOffset(R$styleable.Badge_verticalOffset, 0);
        } else {
            intValue9 = aVar.f53575s.intValue();
        }
        aVar2.f53575s = Integer.valueOf(intValue9);
        if (aVar.f53576t == null) {
            intValue10 = a10.getDimensionPixelOffset(R$styleable.Badge_horizontalOffsetWithText, aVar2.f53574r.intValue());
        } else {
            intValue10 = aVar.f53576t.intValue();
        }
        aVar2.f53576t = Integer.valueOf(intValue10);
        if (aVar.f53577u == null) {
            intValue11 = a10.getDimensionPixelOffset(R$styleable.Badge_verticalOffsetWithText, aVar2.f53575s.intValue());
        } else {
            intValue11 = aVar.f53577u.intValue();
        }
        aVar2.f53577u = Integer.valueOf(intValue11);
        if (aVar.f53578v == null) {
            intValue12 = 0;
        } else {
            intValue12 = aVar.f53578v.intValue();
        }
        aVar2.f53578v = Integer.valueOf(intValue12);
        aVar2.f53579w = Integer.valueOf(aVar.f53579w != null ? aVar.f53579w.intValue() : 0);
        a10.recycle();
        if (aVar.f53568l == null) {
            aVar2.f53568l = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            aVar2.f53568l = aVar.f53568l;
        }
        this.f53545a = aVar;
    }

    private TypedArray a(Context context, int i10, int i11, int i12) {
        AttributeSet attributeSet;
        int i13;
        int i14;
        if (i10 != 0) {
            AttributeSet e10 = cb.b.e(context, i10, "badge");
            i13 = e10.getStyleAttribute();
            attributeSet = e10;
        } else {
            attributeSet = null;
            i13 = 0;
        }
        if (i13 == 0) {
            i14 = i12;
        } else {
            i14 = i13;
        }
        return s.i(context, attributeSet, R$styleable.Badge, i11, i14, new int[0]);
    }

    private static int z(Context context, TypedArray typedArray, int i10) {
        return hb.c.a(context, typedArray, i10).getDefaultColor();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void A(int i10) {
        this.f53545a.f53565i = i10;
        this.f53546b.f53565i = i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f53546b.f53578v.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f53546b.f53579w.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.f53546b.f53565i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f53546b.f53558b.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f53546b.f53572p.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.f53546b.f53562f.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int h() {
        return this.f53546b.f53561e.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i() {
        return this.f53546b.f53559c.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j() {
        return this.f53546b.f53564h.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int k() {
        return this.f53546b.f53563g.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int l() {
        return this.f53546b.f53571o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CharSequence m() {
        return this.f53546b.f53569m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int n() {
        return this.f53546b.f53570n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int o() {
        return this.f53546b.f53576t.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int p() {
        return this.f53546b.f53574r.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int q() {
        return this.f53546b.f53567k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int r() {
        return this.f53546b.f53566j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Locale s() {
        return this.f53546b.f53568l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a t() {
        return this.f53545a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int u() {
        return this.f53546b.f53560d.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int v() {
        return this.f53546b.f53577u.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int w() {
        return this.f53546b.f53575s.intValue();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean x() {
        if (this.f53546b.f53566j != -1) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean y() {
        return this.f53546b.f53573q.booleanValue();
    }

    /* compiled from: BadgeState.java */
    /* loaded from: classes3.dex */
    public static final class a implements Parcelable {
        public static final Parcelable.Creator<a> CREATOR = new C0720a();

        /* renamed from: a  reason: collision with root package name */
        private int f53557a;

        /* renamed from: b  reason: collision with root package name */
        private Integer f53558b;

        /* renamed from: c  reason: collision with root package name */
        private Integer f53559c;

        /* renamed from: d  reason: collision with root package name */
        private Integer f53560d;

        /* renamed from: e  reason: collision with root package name */
        private Integer f53561e;

        /* renamed from: f  reason: collision with root package name */
        private Integer f53562f;

        /* renamed from: g  reason: collision with root package name */
        private Integer f53563g;

        /* renamed from: h  reason: collision with root package name */
        private Integer f53564h;

        /* renamed from: i  reason: collision with root package name */
        private int f53565i;

        /* renamed from: j  reason: collision with root package name */
        private int f53566j;

        /* renamed from: k  reason: collision with root package name */
        private int f53567k;

        /* renamed from: l  reason: collision with root package name */
        private Locale f53568l;

        /* renamed from: m  reason: collision with root package name */
        private CharSequence f53569m;

        /* renamed from: n  reason: collision with root package name */
        private int f53570n;

        /* renamed from: o  reason: collision with root package name */
        private int f53571o;

        /* renamed from: p  reason: collision with root package name */
        private Integer f53572p;

        /* renamed from: q  reason: collision with root package name */
        private Boolean f53573q;

        /* renamed from: r  reason: collision with root package name */
        private Integer f53574r;

        /* renamed from: s  reason: collision with root package name */
        private Integer f53575s;

        /* renamed from: t  reason: collision with root package name */
        private Integer f53576t;

        /* renamed from: u  reason: collision with root package name */
        private Integer f53577u;

        /* renamed from: v  reason: collision with root package name */
        private Integer f53578v;

        /* renamed from: w  reason: collision with root package name */
        private Integer f53579w;

        /* compiled from: BadgeState.java */
        /* renamed from: ua.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        class C0720a implements Parcelable.Creator<a> {
            C0720a() {
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public a createFromParcel(Parcel parcel) {
                return new a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public a[] newArray(int i10) {
                return new a[i10];
            }
        }

        public a() {
            this.f53565i = LoaderCallbackInterface.INIT_FAILED;
            this.f53566j = -2;
            this.f53567k = -2;
            this.f53573q = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            String charSequence;
            parcel.writeInt(this.f53557a);
            parcel.writeSerializable(this.f53558b);
            parcel.writeSerializable(this.f53559c);
            parcel.writeSerializable(this.f53560d);
            parcel.writeSerializable(this.f53561e);
            parcel.writeSerializable(this.f53562f);
            parcel.writeSerializable(this.f53563g);
            parcel.writeSerializable(this.f53564h);
            parcel.writeInt(this.f53565i);
            parcel.writeInt(this.f53566j);
            parcel.writeInt(this.f53567k);
            CharSequence charSequence2 = this.f53569m;
            if (charSequence2 == null) {
                charSequence = null;
            } else {
                charSequence = charSequence2.toString();
            }
            parcel.writeString(charSequence);
            parcel.writeInt(this.f53570n);
            parcel.writeSerializable(this.f53572p);
            parcel.writeSerializable(this.f53574r);
            parcel.writeSerializable(this.f53575s);
            parcel.writeSerializable(this.f53576t);
            parcel.writeSerializable(this.f53577u);
            parcel.writeSerializable(this.f53578v);
            parcel.writeSerializable(this.f53579w);
            parcel.writeSerializable(this.f53573q);
            parcel.writeSerializable(this.f53568l);
        }

        a(Parcel parcel) {
            this.f53565i = LoaderCallbackInterface.INIT_FAILED;
            this.f53566j = -2;
            this.f53567k = -2;
            this.f53573q = Boolean.TRUE;
            this.f53557a = parcel.readInt();
            this.f53558b = (Integer) parcel.readSerializable();
            this.f53559c = (Integer) parcel.readSerializable();
            this.f53560d = (Integer) parcel.readSerializable();
            this.f53561e = (Integer) parcel.readSerializable();
            this.f53562f = (Integer) parcel.readSerializable();
            this.f53563g = (Integer) parcel.readSerializable();
            this.f53564h = (Integer) parcel.readSerializable();
            this.f53565i = parcel.readInt();
            this.f53566j = parcel.readInt();
            this.f53567k = parcel.readInt();
            this.f53569m = parcel.readString();
            this.f53570n = parcel.readInt();
            this.f53572p = (Integer) parcel.readSerializable();
            this.f53574r = (Integer) parcel.readSerializable();
            this.f53575s = (Integer) parcel.readSerializable();
            this.f53576t = (Integer) parcel.readSerializable();
            this.f53577u = (Integer) parcel.readSerializable();
            this.f53578v = (Integer) parcel.readSerializable();
            this.f53579w = (Integer) parcel.readSerializable();
            this.f53573q = (Boolean) parcel.readSerializable();
            this.f53568l = (Locale) parcel.readSerializable();
        }
    }
}
