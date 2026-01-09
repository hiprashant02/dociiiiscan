package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import org.opencv.android.LoaderCallbackInterface;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum JPEG_RAW_TYPE uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:368)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:333)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:318)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:289)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes2.dex */
public final class FileTypeIdentyfire {
    private static final /* synthetic */ FileTypeIdentyfire[] $VALUES;
    public static final FileTypeIdentyfire GIF87a_TYPE;
    public static final FileTypeIdentyfire GIF89a_TYPE;
    public static final FileTypeIdentyfire JPEG_EXIF_TYPE;
    public static final FileTypeIdentyfire JPEG_JFIF_TYPE;
    public static final FileTypeIdentyfire JPEG_RAW_TYPE;
    public static final int MAX_SIGNATURE_LENGTH = 12;
    public static final FileTypeIdentyfire TIFF_BIG_ENDIAN_TYPE;
    public static final FileTypeIdentyfire TIFF_LITTLE_ENDIAN_TYPE;
    public static final FileTypeIdentyfire WEBP_TYPE;
    public static final FileTypeIdentyfire XML_TYPE;
    Byte[] signature;
    public static final FileTypeIdentyfire BMP_TYPE = new FileTypeIdentyfire("BMP_TYPE", 0, new Integer[]{66, 77});
    public static final FileTypeIdentyfire PNG_TYPE = new FileTypeIdentyfire("PNG_TYPE", 1, new Integer[]{Integer.valueOf((int) Sdk$SDKError.Reason.TPAT_RETRY_FAILED_VALUE), 80, 78, 71, 13, 10, 26, 10});

    private static /* synthetic */ FileTypeIdentyfire[] $values() {
        return new FileTypeIdentyfire[]{BMP_TYPE, PNG_TYPE, JPEG_RAW_TYPE, JPEG_JFIF_TYPE, JPEG_EXIF_TYPE, GIF87a_TYPE, GIF89a_TYPE, TIFF_BIG_ENDIAN_TYPE, TIFF_LITTLE_ENDIAN_TYPE, WEBP_TYPE, XML_TYPE};
    }

    static {
        Integer valueOf = Integer.valueOf((int) LoaderCallbackInterface.INIT_FAILED);
        Integer valueOf2 = Integer.valueOf((int) Sdk$SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE);
        JPEG_RAW_TYPE = new FileTypeIdentyfire("JPEG_RAW_TYPE", 2, new Integer[]{valueOf, valueOf2, valueOf, Integer.valueOf((int) Sdk$SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE)});
        JPEG_JFIF_TYPE = new FileTypeIdentyfire("JPEG_JFIF_TYPE", 3, new Integer[]{valueOf, valueOf2, valueOf, 224});
        JPEG_EXIF_TYPE = new FileTypeIdentyfire("JPEG_EXIF_TYPE", 4, new Integer[]{valueOf, valueOf2, valueOf, 225});
        GIF87a_TYPE = new FileTypeIdentyfire("GIF87a_TYPE", 5, new Integer[]{71, 73, 70, 56, 55, 97});
        GIF89a_TYPE = new FileTypeIdentyfire("GIF89a_TYPE", 6, new Integer[]{71, 73, 70, 56, 57, 97});
        TIFF_BIG_ENDIAN_TYPE = new FileTypeIdentyfire("TIFF_BIG_ENDIAN_TYPE", 7, new Integer[]{77, 77, 0, 42});
        TIFF_LITTLE_ENDIAN_TYPE = new FileTypeIdentyfire("TIFF_LITTLE_ENDIAN_TYPE", 8, new Integer[]{73, 73, 42, 0});
        WEBP_TYPE = new FileTypeIdentyfire("WEBP_TYPE", 9, new Integer[]{82, 73, 70, 70, null, null, null, null, 87, 69, 66, 80});
        XML_TYPE = new FileTypeIdentyfire("XML_TYPE", 10, new Integer[]{60, 63, 120, 109, 108, 32});
        $VALUES = $values();
    }

    private FileTypeIdentyfire(String str, int i10, Integer[] numArr) {
        Byte b10;
        this.signature = new Byte[numArr.length];
        int length = numArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            Integer num = numArr[i11];
            Byte[] bArr = this.signature;
            int i13 = i12 + 1;
            if (num != null) {
                b10 = Byte.valueOf(num.byteValue());
            } else {
                b10 = null;
            }
            bArr[i12] = b10;
            i11++;
            i12 = i13;
        }
    }

    public static FileTypeIdentyfire readSignature(byte[] bArr) {
        FileTypeIdentyfire[] values;
        for (FileTypeIdentyfire fileTypeIdentyfire : values()) {
            if (fileTypeIdentyfire.match(bArr)) {
                return fileTypeIdentyfire;
            }
        }
        return null;
    }

    public static FileTypeIdentyfire valueOf(String str) {
        return (FileTypeIdentyfire) Enum.valueOf(FileTypeIdentyfire.class, str);
    }

    public static FileTypeIdentyfire[] values() {
        return (FileTypeIdentyfire[]) $VALUES.clone();
    }

    boolean match(byte[] bArr) {
        if (this.signature.length >= bArr.length) {
            return false;
        }
        int i10 = 0;
        while (true) {
            Byte[] bArr2 = this.signature;
            if (i10 < bArr2.length) {
                Byte b10 = bArr2[i10];
                if (b10 != null && bArr[i10] != b10.byteValue()) {
                    return false;
                }
                i10++;
            } else {
                return true;
            }
        }
    }
}
