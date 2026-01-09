package e7;

import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.DoodleBrushModeEnum;
/* compiled from: PaintBrushSettingsInterm.java */
/* loaded from: classes2.dex */
public class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public final double f41919a;

    /* renamed from: b  reason: collision with root package name */
    public final double f41920b;

    /* renamed from: c  reason: collision with root package name */
    public final int f41921c;

    /* renamed from: d  reason: collision with root package name */
    public final int f41922d;

    /* renamed from: e  reason: collision with root package name */
    public float f41923e;

    /* renamed from: f  reason: collision with root package name */
    public float f41924f;

    /* renamed from: g  reason: collision with root package name */
    public DoodleBrushModeEnum f41925g;

    /* renamed from: h  reason: collision with root package name */
    public final double f41926h;

    /* compiled from: PaintBrushSettingsInterm.java */
    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<c> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public c[] newArray(int i10) {
            return new c[i10];
        }
    }

    public c(float f10, float f11, int i10, int i11, float f12, float f13, DoodleBrushModeEnum doodleBrushModeEnum, j7.b bVar) {
        this.f41925g = DoodleBrushModeEnum.NORMAL_BRUSH;
        double d10 = f10;
        d10 = d10 < 1.0E-5d ? 1.0E-5d : d10;
        this.f41919a = d10;
        this.f41920b = f11;
        this.f41921c = i10;
        this.f41922d = i11;
        this.f41923e = f12;
        this.f41924f = f13;
        this.f41925g = doodleBrushModeEnum;
        this.f41926h = Math.max(d10 / 10.0d, 1.0E-6d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (Double.compare(cVar.f41919a, this.f41919a) == 0 && Double.compare(cVar.f41920b, this.f41920b) == 0 && Double.compare(cVar.f41926h, this.f41926h) == 0 && this.f41922d == cVar.f41922d && this.f41925g == cVar.f41925g) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f41919a);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f41920b);
        long doubleToLongBits3 = Double.doubleToLongBits(this.f41926h);
        return (((((((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31) + ((int) ((doubleToLongBits3 >>> 32) ^ doubleToLongBits3))) * 31) + this.f41922d) * 31) + this.f41925g.hashCode();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        parcel.writeDouble(this.f41919a);
        parcel.writeDouble(this.f41920b);
        parcel.writeDouble(this.f41926h);
        parcel.writeInt(this.f41921c);
        parcel.writeInt(this.f41922d);
        parcel.writeFloat(this.f41924f);
        parcel.writeFloat(this.f41923e);
        DoodleBrushModeEnum doodleBrushModeEnum = this.f41925g;
        if (doodleBrushModeEnum == null) {
            ordinal = -1;
        } else {
            ordinal = doodleBrushModeEnum.ordinal();
        }
        parcel.writeInt(ordinal);
    }

    protected c(Parcel parcel) {
        this.f41925g = DoodleBrushModeEnum.NORMAL_BRUSH;
        this.f41919a = parcel.readDouble();
        this.f41920b = parcel.readDouble();
        this.f41926h = parcel.readDouble();
        this.f41921c = parcel.readInt();
        this.f41922d = parcel.readInt();
        this.f41924f = parcel.readFloat();
        this.f41923e = parcel.readFloat();
        int readInt = parcel.readInt();
        this.f41925g = readInt == -1 ? null : DoodleBrushModeEnum.values()[readInt];
    }
}
