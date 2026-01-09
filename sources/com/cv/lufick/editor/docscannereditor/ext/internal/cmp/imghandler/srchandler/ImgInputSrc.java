package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.cv.lufick.common.helper.c;
import com.cv.lufick.common.helper.q1;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.DrawableBitmapState;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum.FileTypeIdentyfire;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.MainAbstractDecoder;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import l7.i;
/* loaded from: classes2.dex */
public class ImgInputSrc implements Parcelable {
    public static final Parcelable.Creator<ImgInputSrc> CREATOR;

    /* renamed from: k  reason: collision with root package name */
    private static int f14571k = i.c("imageSourceFileCache");

    /* renamed from: l  reason: collision with root package name */
    private static int f14572l = i.c("imageSourceInfoPreCache");

    /* renamed from: m  reason: collision with root package name */
    private static boolean f14573m;

    /* renamed from: a  reason: collision with root package name */
    private final SOURCE_TYPE f14574a;

    /* renamed from: b  reason: collision with root package name */
    private FileMimeType f14575b;

    /* renamed from: c  reason: collision with root package name */
    private f7.a f14576c;

    /* renamed from: d  reason: collision with root package name */
    private int f14577d;

    /* renamed from: e  reason: collision with root package name */
    private Uri f14578e;

    /* renamed from: f  reason: collision with root package name */
    private MainAbstractDecoder f14579f;

    /* renamed from: g  reason: collision with root package name */
    private Boolean f14580g;

    /* renamed from: h  reason: collision with root package name */
    private Boolean f14581h;

    /* renamed from: i  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler.a[] f14582i;

    /* renamed from: j  reason: collision with root package name */
    private DrawableBitmapState[] f14583j;

    /* loaded from: classes2.dex */
    public static final class NonStaticResourceException extends RuntimeException {
        public NonStaticResourceException() {
            super("resource id not found");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public enum SOURCE_TYPE {
        STATE_SET,
        RESOURCE,
        URI,
        NON
    }

    /* loaded from: classes2.dex */
    public static final class UnsupportedFormatException extends RuntimeException {
        public UnsupportedFormatException() {
            super("Unsupported Format");
        }
    }

    /* loaded from: classes2.dex */
    public static final class UnsupportedSourceException extends RuntimeException {
        public UnsupportedSourceException() {
            super("Unsupported Input-Source Type");
        }
    }

    /* loaded from: classes2.dex */
    class a implements Parcelable.Creator<ImgInputSrc> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public ImgInputSrc createFromParcel(Parcel parcel) {
            return new ImgInputSrc(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public ImgInputSrc[] newArray(int i10) {
            return new ImgInputSrc[i10];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14584a;

        static {
            int[] iArr = new int[FileTypeIdentyfire.values().length];
            f14584a = iArr;
            try {
                iArr[FileTypeIdentyfire.PNG_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14584a[FileTypeIdentyfire.JPEG_RAW_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14584a[FileTypeIdentyfire.JPEG_EXIF_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14584a[FileTypeIdentyfire.JPEG_JFIF_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14584a[FileTypeIdentyfire.WEBP_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f14584a[FileTypeIdentyfire.XML_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f14584a[FileTypeIdentyfire.BMP_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f14584a[FileTypeIdentyfire.GIF87a_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f14584a[FileTypeIdentyfire.GIF89a_TYPE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    static {
        boolean z10 = true;
        if (i.f48366b <= 1) {
            z10 = false;
        }
        f14573m = z10;
        CREATOR = new a();
    }

    private ImgInputSrc(int i10) {
        this.f14576c = null;
        this.f14577d = 0;
        this.f14578e = null;
        this.f14580g = null;
        this.f14581h = null;
        this.f14574a = i10 == 0 ? SOURCE_TYPE.NON : SOURCE_TYPE.RESOURCE;
        this.f14577d = i10;
        A();
    }

    public static ImgInputSrc a(int i10) {
        return new ImgInputSrc(i10);
    }

    public static ImgInputSrc e(File file) {
        return new ImgInputSrc(Uri.fromFile(file));
    }

    private static Resources l() {
        return c.e();
    }

    public static FileMimeType p(int i10) {
        return z(MainAbstractDecoder.i(MainAbstractDecoder.q(l(), i10)));
    }

    public static FileMimeType z(InputStream inputStream) {
        if (!(inputStream instanceof BufferedInputStream)) {
            inputStream = new BufferedInputStream(inputStream);
        }
        inputStream.mark(Integer.MAX_VALUE);
        byte[] bArr = new byte[12];
        inputStream.read(bArr, 0, 12);
        inputStream.reset();
        FileTypeIdentyfire readSignature = FileTypeIdentyfire.readSignature(bArr);
        if (readSignature == null) {
            return FileMimeType.XML_DRAWABLE;
        }
        switch (b.f14584a[readSignature.ordinal()]) {
            case 1:
                return FileMimeType.PNG;
            case 2:
            case 3:
            case 4:
                return FileMimeType.JPEG;
            case 5:
                return FileMimeType.WEBP;
            case 6:
                return FileMimeType.XML_DRAWABLE;
            case 7:
                return FileMimeType.BMP;
            case 8:
            case 9:
                return FileMimeType.GIF;
            default:
                return FileMimeType.UNSUPPORTED;
        }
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
        ImgInputSrc imgInputSrc = (ImgInputSrc) obj;
        if (this.f14577d == imgInputSrc.f14577d) {
            Uri uri = this.f14578e;
            Uri uri2 = imgInputSrc.f14578e;
            if (uri != null) {
                if (uri.equals(uri2)) {
                    return true;
                }
            } else if (uri2 == null) {
                return true;
            }
        }
        return false;
    }

    public Bitmap f(int i10, int i11, boolean z10) {
        return g(i10, i11, z10, null);
    }

    public Bitmap g(int i10, int i11, boolean z10, DrawableBitmapState drawableBitmapState) {
        return n(drawableBitmapState).d(i10, i11, z10, drawableBitmapState);
    }

    public Bitmap h(int i10, int i11) {
        int ordinal = this.f14574a.ordinal();
        if (ordinal != 1) {
            if (ordinal == 2) {
                InputStream inputStream = null;
                try {
                    inputStream = c.d().getContentResolver().openInputStream(this.f14578e);
                    return q1.h(inputStream, Math.max(i10, i11));
                } finally {
                    w4.q(inputStream);
                }
            }
            throw new RuntimeException("Source Type not matched Exception");
        }
        return f(i10, i11, true);
    }

    public int hashCode() {
        int i10;
        int i11 = this.f14577d * 31;
        Uri uri = this.f14578e;
        if (uri != null) {
            i10 = uri.hashCode();
        } else {
            i10 = 0;
        }
        return i11 + i10;
    }

    protected MainAbstractDecoder i() {
        MainAbstractDecoder mainAbstractDecoder = this.f14579f;
        if (mainAbstractDecoder == null) {
            int ordinal = this.f14574a.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal == 3) {
                            mainAbstractDecoder = new com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.extra.a(l(), 0);
                        }
                    } else {
                        mainAbstractDecoder = j().getDecoder(this.f14578e);
                    }
                } else {
                    mainAbstractDecoder = j().getDecoder(this.f14577d);
                }
                this.f14579f = mainAbstractDecoder;
            } else {
                j();
                com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler.a aVar = this.f14582i[0];
                throw null;
            }
        }
        return mainAbstractDecoder;
    }

    public FileMimeType j() {
        if (this.f14575b == null) {
            try {
                int ordinal = this.f14574a.ordinal();
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        if (ordinal == 3) {
                            this.f14575b = FileMimeType.UNSUPPORTED;
                        }
                    } else {
                        this.f14575b = z(MainAbstractDecoder.i(this.f14578e));
                    }
                } else {
                    this.f14575b = p(this.f14577d);
                }
            } catch (IOException e10) {
                o6.a.h(e10);
                this.f14575b = FileMimeType.UNSUPPORTED;
            }
        }
        return this.f14575b;
    }

    public f7.a m() {
        if (this.f14576c == null) {
            this.f14576c = i().l();
        }
        return this.f14576c;
    }

    protected MainAbstractDecoder n(DrawableBitmapState drawableBitmapState) {
        if (this.f14574a != SOURCE_TYPE.STATE_SET) {
            return i();
        }
        if (DrawableBitmapState.findBestMatch(drawableBitmapState, this.f14583j) != null) {
            com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler.a[] aVarArr = this.f14582i;
            if (aVarArr.length > 0) {
                com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler.a aVar = aVarArr[0];
                j();
                throw null;
            }
        }
        j();
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.imghandler.srchandler.a aVar2 = this.f14582i[0];
        throw null;
    }

    public boolean o() {
        if (this.f14574a == SOURCE_TYPE.RESOURCE) {
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int ordinal;
        SOURCE_TYPE source_type = this.f14574a;
        if (source_type == null) {
            ordinal = -1;
        } else {
            ordinal = source_type.ordinal();
        }
        parcel.writeInt(ordinal);
        parcel.writeParcelable(this.f14578e, i10);
        parcel.writeInt(this.f14577d);
        parcel.writeParcelable(this.f14576c, i10);
    }

    private ImgInputSrc(Uri uri) {
        this.f14576c = null;
        this.f14577d = 0;
        this.f14578e = null;
        this.f14580g = null;
        this.f14581h = null;
        this.f14574a = SOURCE_TYPE.URI;
        this.f14578e = uri;
        A();
    }

    protected ImgInputSrc(Parcel parcel) {
        this.f14576c = null;
        this.f14577d = 0;
        this.f14578e = null;
        this.f14580g = null;
        this.f14581h = null;
        int readInt = parcel.readInt();
        this.f14574a = readInt != -1 ? SOURCE_TYPE.values()[readInt] : null;
        this.f14578e = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.f14577d = parcel.readInt();
        this.f14576c = (f7.a) parcel.readParcelable(f7.a.class.getClassLoader());
    }

    private void A() {
    }
}
