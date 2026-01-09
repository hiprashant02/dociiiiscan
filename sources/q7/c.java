package q7;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Parcel;
import android.os.Parcelable;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsic3DLUT;
import android.renderscript.Type;
import android.util.Base64;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.FilterCategoryEnum;
import java.io.IOException;
import java.io.InputStream;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: FastMixColorFilter.java */
/* loaded from: classes2.dex */
public class c extends b {
    public static final Parcelable.Creator<c> CREATOR = new a();

    /* renamed from: d  reason: collision with root package name */
    private RenderScript f50966d;

    /* renamed from: e  reason: collision with root package name */
    int f50967e;

    /* renamed from: f  reason: collision with root package name */
    int f50968f;

    /* renamed from: g  reason: collision with root package name */
    int f50969g;

    /* renamed from: h  reason: collision with root package name */
    int f50970h;

    /* renamed from: i  reason: collision with root package name */
    private Allocation f50971i;

    /* renamed from: j  reason: collision with root package name */
    private ScriptIntrinsic3DLUT f50972j;

    /* compiled from: FastMixColorFilter.java */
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

    public c(int i10, int i11, int i12, int i13, int i14, FilterCategoryEnum filterCategoryEnum) {
        super(i10, w4.f0(i10), filterCategoryEnum);
        this.f50958c = i10;
        this.f50970h = i11;
        this.f50967e = i12;
        this.f50968f = i13;
        this.f50969g = i14;
        B();
    }

    private synchronized Allocation n(RenderScript renderScript, Bitmap bitmap) {
        Allocation createTyped;
        Type.Builder builder = new Type.Builder(renderScript, Element.U8_4(renderScript));
        builder.setX(16);
        builder.setY(16);
        builder.setZ(16);
        createTyped = Allocation.createTyped(renderScript, builder.create());
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i10 = width * height;
        int[] iArr = new int[i10];
        int[] iArr2 = new int[i10];
        bitmap.getPixels(iArr2, 0, width, 0, 0, width, height);
        for (int i11 = 0; i11 < 16; i11++) {
            for (int i12 = 0; i12 < 16; i12++) {
                for (int i13 = 0; i13 < 16; i13++) {
                    try {
                        int i14 = iArr2[((i11 / this.f50967e) * width * 16) + ((i11 % this.f50968f) * 16) + (i12 * width) + i13];
                        iArr[(i11 * 16 * 16) + (i12 * 16) + i13] = ((i14 & LoaderCallbackInterface.INIT_FAILED) << 16) | ((i14 >> 16) & LoaderCallbackInterface.INIT_FAILED) | (-16777216) | (((i14 >> 8) & LoaderCallbackInterface.INIT_FAILED) << 8);
                    } catch (Exception e10) {
                        o6.a.h(e10);
                    }
                }
            }
        }
        try {
            createTyped.copyFromUnchecked(iArr);
        } catch (Exception e11) {
            o6.a.h(e11);
        }
        return createTyped;
    }

    private ScriptIntrinsic3DLUT o(Bitmap bitmap) {
        if (this.f50972j == null) {
            RenderScript renderScript = this.f50966d;
            ScriptIntrinsic3DLUT create = ScriptIntrinsic3DLUT.create(renderScript, Element.RGBA_8888(renderScript));
            this.f50972j = create;
            create.setLUT(n(this.f50966d, bitmap));
        }
        return this.f50972j;
    }

    public String A(int i10) {
        InputStream openRawResource = com.cv.lufick.common.helper.c.d().getResources().openRawResource(i10);
        byte[] bArr = new byte[0];
        try {
            bArr = new byte[openRawResource.available()];
            openRawResource.read(bArr);
            openRawResource.close();
            return new String(bArr);
        } catch (IOException e10) {
            o6.a.h(e10);
            return new String(bArr);
        }
    }

    public void B() {
        this.f50966d = z7.c.a();
    }

    public Bitmap C(Bitmap bitmap, float f10, boolean z10) {
        if (bitmap == null) {
            return null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Allocation createFromBitmap = Allocation.createFromBitmap(this.f50966d, bitmap);
        Allocation createFromBitmap2 = Allocation.createFromBitmap(this.f50966d, createBitmap);
        o(m()).forEach(createFromBitmap, createFromBitmap2);
        createFromBitmap2.copyTo(createBitmap);
        createFromBitmap.destroy();
        createFromBitmap2.destroy();
        return createBitmap;
    }

    public void D() {
        Allocation allocation = this.f50971i;
        if (allocation != null) {
            try {
                allocation.destroy();
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    @Override // q7.b, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // q7.b
    public Bitmap f(int i10) {
        return C(super.g(i10).copy(Bitmap.Config.ARGB_8888, true), 1.0f, true);
    }

    protected void finalize() {
        D();
        super.finalize();
    }

    public Bitmap j() {
        byte[] decode = Base64.decode(A(this.f50970h), 2);
        return BitmapFactory.decodeByteArray(decode, 0, decode.length);
    }

    public int l() {
        return this.f50968f;
    }

    public Bitmap m() {
        return j();
    }

    public int p() {
        return this.f50969g;
    }

    @Override // q7.b, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeInt(this.f50967e);
        parcel.writeInt(this.f50968f);
        parcel.writeInt(this.f50969g);
        parcel.writeInt(this.f50970h);
    }

    public int z() {
        return this.f50967e;
    }

    protected c(Parcel parcel) {
        super(parcel);
        B();
        this.f50967e = parcel.readInt();
        this.f50968f = parcel.readInt();
        this.f50969g = parcel.readInt();
        this.f50970h = parcel.readInt();
    }
}
