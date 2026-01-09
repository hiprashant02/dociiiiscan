package com.theartofdev.edmodo.cropper;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import com.theartofdev.edmodo.cropper.CropImageView;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: CropImageOptions.java */
/* loaded from: classes4.dex */
public class e implements Parcelable {
    public static final Parcelable.Creator<e> CREATOR = new a();
    public int A;
    public int B;
    public int C;
    public CharSequence D;
    public int E;
    public Uri F;
    public Bitmap.CompressFormat G;
    public int H;
    public int I;
    public int J;
    public CropImageView.RequestSizeOptions K;
    public boolean L;
    public Rect M;
    public int N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public int R;
    public boolean S;
    public boolean T;
    public CharSequence U;
    public int V;

    /* renamed from: a  reason: collision with root package name */
    public CropImageView.CropShape f40841a;

    /* renamed from: b  reason: collision with root package name */
    public float f40842b;

    /* renamed from: c  reason: collision with root package name */
    public float f40843c;

    /* renamed from: d  reason: collision with root package name */
    public CropImageView.Guidelines f40844d;

    /* renamed from: e  reason: collision with root package name */
    public CropImageView.ScaleType f40845e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f40846f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f40847g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f40848h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f40849i;

    /* renamed from: j  reason: collision with root package name */
    public int f40850j;

    /* renamed from: k  reason: collision with root package name */
    public float f40851k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f40852l;

    /* renamed from: m  reason: collision with root package name */
    public int f40853m;

    /* renamed from: n  reason: collision with root package name */
    public int f40854n;

    /* renamed from: o  reason: collision with root package name */
    public float f40855o;

    /* renamed from: p  reason: collision with root package name */
    public int f40856p;

    /* renamed from: q  reason: collision with root package name */
    public float f40857q;

    /* renamed from: r  reason: collision with root package name */
    public float f40858r;

    /* renamed from: s  reason: collision with root package name */
    public float f40859s;

    /* renamed from: t  reason: collision with root package name */
    public int f40860t;

    /* renamed from: u  reason: collision with root package name */
    public float f40861u;

    /* renamed from: v  reason: collision with root package name */
    public int f40862v;

    /* renamed from: w  reason: collision with root package name */
    public int f40863w;

    /* renamed from: x  reason: collision with root package name */
    public int f40864x;

    /* renamed from: y  reason: collision with root package name */
    public int f40865y;

    /* renamed from: z  reason: collision with root package name */
    public int f40866z;

    /* compiled from: CropImageOptions.java */
    /* loaded from: classes4.dex */
    static class a implements Parcelable.Creator<e> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public e createFromParcel(Parcel parcel) {
            return new e(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public e[] newArray(int i10) {
            return new e[i10];
        }
    }

    public e() {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        this.f40841a = CropImageView.CropShape.RECTANGLE;
        this.f40842b = TypedValue.applyDimension(1, 3.0f, displayMetrics);
        this.f40843c = TypedValue.applyDimension(1, 24.0f, displayMetrics);
        this.f40844d = CropImageView.Guidelines.ON_TOUCH;
        this.f40845e = CropImageView.ScaleType.FIT_CENTER;
        this.f40846f = true;
        this.f40847g = true;
        this.f40848h = true;
        this.f40849i = false;
        this.f40850j = 4;
        this.f40851k = 0.1f;
        this.f40852l = false;
        this.f40853m = 1;
        this.f40854n = 1;
        this.f40855o = TypedValue.applyDimension(1, 3.0f, displayMetrics);
        this.f40856p = Color.argb(170, (int) LoaderCallbackInterface.INIT_FAILED, (int) LoaderCallbackInterface.INIT_FAILED, (int) LoaderCallbackInterface.INIT_FAILED);
        this.f40857q = TypedValue.applyDimension(1, 2.0f, displayMetrics);
        this.f40858r = TypedValue.applyDimension(1, 5.0f, displayMetrics);
        this.f40859s = TypedValue.applyDimension(1, 14.0f, displayMetrics);
        this.f40860t = -1;
        this.f40861u = TypedValue.applyDimension(1, 1.0f, displayMetrics);
        this.f40862v = Color.argb(170, (int) LoaderCallbackInterface.INIT_FAILED, (int) LoaderCallbackInterface.INIT_FAILED, (int) LoaderCallbackInterface.INIT_FAILED);
        this.f40863w = Color.argb(119, 0, 0, 0);
        this.f40864x = (int) TypedValue.applyDimension(1, 42.0f, displayMetrics);
        this.f40865y = (int) TypedValue.applyDimension(1, 42.0f, displayMetrics);
        this.f40866z = 40;
        this.A = 40;
        this.B = 99999;
        this.C = 99999;
        this.D = "";
        this.E = 0;
        this.F = Uri.EMPTY;
        this.G = Bitmap.CompressFormat.JPEG;
        this.H = 90;
        this.I = 0;
        this.J = 0;
        this.K = CropImageView.RequestSizeOptions.NONE;
        this.L = false;
        this.M = null;
        this.N = -1;
        this.O = true;
        this.P = true;
        this.Q = false;
        this.R = 90;
        this.S = false;
        this.T = false;
        this.U = null;
        this.V = 0;
    }

    public void a() {
        if (this.f40850j >= 0) {
            if (this.f40843c >= 0.0f) {
                float f10 = this.f40851k;
                if (f10 >= 0.0f && f10 < 0.5d) {
                    if (this.f40853m > 0) {
                        if (this.f40854n > 0) {
                            if (this.f40855o >= 0.0f) {
                                if (this.f40857q >= 0.0f) {
                                    if (this.f40861u >= 0.0f) {
                                        if (this.f40865y >= 0) {
                                            int i10 = this.f40866z;
                                            if (i10 >= 0) {
                                                int i11 = this.A;
                                                if (i11 >= 0) {
                                                    if (this.B >= i10) {
                                                        if (this.C >= i11) {
                                                            if (this.I >= 0) {
                                                                if (this.J >= 0) {
                                                                    int i12 = this.R;
                                                                    if (i12 >= 0 && i12 <= 360) {
                                                                        return;
                                                                    }
                                                                    throw new IllegalArgumentException("Cannot set rotation degrees value to a number < 0 or > 360");
                                                                }
                                                                throw new IllegalArgumentException("Cannot set request height value to a number < 0 ");
                                                            }
                                                            throw new IllegalArgumentException("Cannot set request width value to a number < 0 ");
                                                        }
                                                        throw new IllegalArgumentException("Cannot set max crop result height to smaller value than min crop result height");
                                                    }
                                                    throw new IllegalArgumentException("Cannot set max crop result width to smaller value than min crop result width");
                                                }
                                                throw new IllegalArgumentException("Cannot set min crop result height value to a number < 0 ");
                                            }
                                            throw new IllegalArgumentException("Cannot set min crop result width value to a number < 0 ");
                                        }
                                        throw new IllegalArgumentException("Cannot set min crop window height value to a number < 0 ");
                                    }
                                    throw new IllegalArgumentException("Cannot set guidelines thickness value to a number less than 0.");
                                }
                                throw new IllegalArgumentException("Cannot set corner thickness value to a number less than 0.");
                            }
                            throw new IllegalArgumentException("Cannot set line thickness value to a number less than 0.");
                        }
                        throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
                    }
                    throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
                }
                throw new IllegalArgumentException("Cannot set initial crop window padding value to a number < 0 or >= 0.5");
            }
            throw new IllegalArgumentException("Cannot set touch radius value to a number <= 0 ");
        }
        throw new IllegalArgumentException("Cannot set max zoom to a number < 1");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f40841a.ordinal());
        parcel.writeFloat(this.f40842b);
        parcel.writeFloat(this.f40843c);
        parcel.writeInt(this.f40844d.ordinal());
        parcel.writeInt(this.f40845e.ordinal());
        parcel.writeByte(this.f40846f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f40847g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f40848h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f40849i ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f40850j);
        parcel.writeFloat(this.f40851k);
        parcel.writeByte(this.f40852l ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f40853m);
        parcel.writeInt(this.f40854n);
        parcel.writeFloat(this.f40855o);
        parcel.writeInt(this.f40856p);
        parcel.writeFloat(this.f40857q);
        parcel.writeFloat(this.f40858r);
        parcel.writeFloat(this.f40859s);
        parcel.writeInt(this.f40860t);
        parcel.writeFloat(this.f40861u);
        parcel.writeInt(this.f40862v);
        parcel.writeInt(this.f40863w);
        parcel.writeInt(this.f40864x);
        parcel.writeInt(this.f40865y);
        parcel.writeInt(this.f40866z);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
        TextUtils.writeToParcel(this.D, parcel, i10);
        parcel.writeInt(this.E);
        parcel.writeParcelable(this.F, i10);
        parcel.writeString(this.G.name());
        parcel.writeInt(this.H);
        parcel.writeInt(this.I);
        parcel.writeInt(this.J);
        parcel.writeInt(this.K.ordinal());
        parcel.writeInt(this.L ? 1 : 0);
        parcel.writeParcelable(this.M, i10);
        parcel.writeInt(this.N);
        parcel.writeByte(this.O ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.P ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.Q ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.R);
        parcel.writeByte(this.S ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.T ? (byte) 1 : (byte) 0);
        TextUtils.writeToParcel(this.U, parcel, i10);
        parcel.writeInt(this.V);
    }

    protected e(Parcel parcel) {
        this.f40841a = CropImageView.CropShape.values()[parcel.readInt()];
        this.f40842b = parcel.readFloat();
        this.f40843c = parcel.readFloat();
        this.f40844d = CropImageView.Guidelines.values()[parcel.readInt()];
        this.f40845e = CropImageView.ScaleType.values()[parcel.readInt()];
        this.f40846f = parcel.readByte() != 0;
        this.f40847g = parcel.readByte() != 0;
        this.f40848h = parcel.readByte() != 0;
        this.f40849i = parcel.readByte() != 0;
        this.f40850j = parcel.readInt();
        this.f40851k = parcel.readFloat();
        this.f40852l = parcel.readByte() != 0;
        this.f40853m = parcel.readInt();
        this.f40854n = parcel.readInt();
        this.f40855o = parcel.readFloat();
        this.f40856p = parcel.readInt();
        this.f40857q = parcel.readFloat();
        this.f40858r = parcel.readFloat();
        this.f40859s = parcel.readFloat();
        this.f40860t = parcel.readInt();
        this.f40861u = parcel.readFloat();
        this.f40862v = parcel.readInt();
        this.f40863w = parcel.readInt();
        this.f40864x = parcel.readInt();
        this.f40865y = parcel.readInt();
        this.f40866z = parcel.readInt();
        this.A = parcel.readInt();
        this.B = parcel.readInt();
        this.C = parcel.readInt();
        this.D = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.E = parcel.readInt();
        this.F = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.G = Bitmap.CompressFormat.valueOf(parcel.readString());
        this.H = parcel.readInt();
        this.I = parcel.readInt();
        this.J = parcel.readInt();
        this.K = CropImageView.RequestSizeOptions.values()[parcel.readInt()];
        this.L = parcel.readByte() != 0;
        this.M = (Rect) parcel.readParcelable(Rect.class.getClassLoader());
        this.N = parcel.readInt();
        this.O = parcel.readByte() != 0;
        this.P = parcel.readByte() != 0;
        this.Q = parcel.readByte() != 0;
        this.R = parcel.readInt();
        this.S = parcel.readByte() != 0;
        this.T = parcel.readByte() != 0;
        this.U = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.V = parcel.readInt();
    }
}
