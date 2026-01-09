package i7;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.cv.docscanner.R;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.List;
import sg.b;
/* compiled from: CropAspectModel.java */
/* loaded from: classes2.dex */
public class g extends com.mikepenz.fastadapter.items.a<g, b> implements Parcelable {

    /* renamed from: a  reason: collision with root package name */
    BigDecimal f44942a;

    /* renamed from: b  reason: collision with root package name */
    public int f44943b;

    /* renamed from: c  reason: collision with root package name */
    public int f44944c;

    /* renamed from: d  reason: collision with root package name */
    String f44945d;

    /* renamed from: e  reason: collision with root package name */
    public int f44946e;

    /* renamed from: f  reason: collision with root package name */
    public static final g f44941f = new g();
    public static final Parcelable.Creator<g> CREATOR = new a();

    /* compiled from: CropAspectModel.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<g> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public g createFromParcel(Parcel parcel) {
            return new g(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public g[] newArray(int i10) {
            return new g[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: CropAspectModel.java */
    /* loaded from: classes2.dex */
    public static class b extends b.f<g> {

        /* renamed from: b  reason: collision with root package name */
        TextView f44947b;

        /* renamed from: c  reason: collision with root package name */
        View f44948c;

        public b(View view) {
            super(view);
            this.f44947b = (TextView) view.findViewById(R.id.label);
            this.f44948c = view.findViewById(R.id.contentHolder);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(g gVar, List<Object> list) {
            TextView textView = this.f44947b;
            if (textView != null) {
                textView.setText(gVar.f44945d);
            }
            if (this.f44948c != null && !gVar.i()) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f44948c.getLayoutParams();
                double floatValue = gVar.f44942a.floatValue();
                layoutParams.width = (int) Math.round((floatValue / Math.cbrt(floatValue)) * layoutParams.height);
                this.f44948c.setLayoutParams(layoutParams);
            }
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(g gVar) {
            this.f44947b.setText((CharSequence) null);
        }
    }

    public g() {
        this.f44946e = -1;
        this.f44945d = com.cv.lufick.common.helper.c.d().getString(R.string.custom);
        this.f44942a = null;
        this.f44943b = -1;
        this.f44944c = -1;
    }

    private static String f(int i10, int i11) {
        return i10 + " : " + i11;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        g gVar = (g) obj;
        if (this.f44943b != gVar.f44943b || this.f44944c != gVar.f44944c || this.f44946e != gVar.f44946e) {
            return false;
        }
        BigDecimal bigDecimal = this.f44942a;
        if (bigDecimal == null ? gVar.f44942a != null : !bigDecimal.equals(gVar.f44942a)) {
            return false;
        }
        String str = this.f44945d;
        String str2 = gVar.f44945d;
        if (str != null) {
            return str.equals(str2);
        }
        if (str2 == null) {
            return true;
        }
        return false;
    }

    public BigDecimal g() {
        BigDecimal bigDecimal = this.f44942a;
        if (bigDecimal == null) {
            return BigDecimal.ZERO;
        }
        return bigDecimal;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.pes_crop_item_layout;
    }

    @Override // sg.l
    public int getType() {
        return this.f44946e;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: h */
    public b getViewHolder(View view) {
        return new b(view);
    }

    @Override // com.mikepenz.fastadapter.items.a
    public int hashCode() {
        int i10;
        int hashCode = super.hashCode() * 31;
        BigDecimal bigDecimal = this.f44942a;
        int i11 = 0;
        if (bigDecimal != null) {
            i10 = bigDecimal.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = (((((hashCode + i10) * 31) + this.f44943b) * 31) + this.f44944c) * 31;
        String str = this.f44945d;
        if (str != null) {
            i11 = str.hashCode();
        }
        return ((i12 + i11) * 31) + this.f44946e;
    }

    public boolean i() {
        if (this.f44942a == null) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeSerializable(this.f44942a);
        parcel.writeInt(this.f44943b);
        parcel.writeInt(this.f44944c);
        parcel.writeString(this.f44945d);
        parcel.writeInt(this.f44946e);
    }

    public g(int i10, int i11, int i12) {
        this.f44945d = f(i11, i12);
        this.f44942a = new BigDecimal(i11).divide(new BigDecimal(i12), MathContext.DECIMAL32);
        this.f44943b = i11;
        this.f44944c = i12;
        this.f44946e = i10;
    }

    protected g(Parcel parcel) {
        this.f44942a = (BigDecimal) parcel.readSerializable();
        this.f44943b = parcel.readInt();
        this.f44944c = parcel.readInt();
        this.f44945d = parcel.readString();
        this.f44946e = parcel.readInt();
    }
}
