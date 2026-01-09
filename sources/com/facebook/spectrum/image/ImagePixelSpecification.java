package com.facebook.spectrum.image;

import android.graphics.Bitmap;
import com.facebook.jni.annotations.DoNotStrip;
import javax.annotation.concurrent.Immutable;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum RGB uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
@DoNotStrip
@Immutable
/* loaded from: classes2.dex */
public final class ImagePixelSpecification {
    private static final /* synthetic */ ImagePixelSpecification[] $VALUES;
    @DoNotStrip
    public static final ImagePixelSpecification ABGR;
    @DoNotStrip
    public static final ImagePixelSpecification ARGB;
    @DoNotStrip
    public static final ImagePixelSpecification A_GRAY;
    @DoNotStrip
    public static final ImagePixelSpecification BGR;
    @DoNotStrip
    public static final ImagePixelSpecification BGRA;
    @DoNotStrip
    public static final ImagePixelSpecification GRAY;
    @DoNotStrip
    public static final ImagePixelSpecification GRAY_A;
    @DoNotStrip
    public static final ImagePixelSpecification RGB;
    @DoNotStrip
    public static final ImagePixelSpecification RGBA;
    @DoNotStrip
    public final AlphaInfo alphaInfo;
    @DoNotStrip
    public final int bytesPerPixel;
    @DoNotStrip
    public final ColorModel colorModel;
    @DoNotStrip
    public final ComponentsOrder componentsOrder;

    @DoNotStrip
    @Immutable
    /* loaded from: classes2.dex */
    enum AlphaInfo {
        NONE(0),
        FIRST(1),
        LAST(2),
        SKIP_FIRST(3),
        SKIP_LAST(4),
        PREMULTIPLIED_FIRST(5),
        PREMULTIPLIED_LAST(6);
        
        @DoNotStrip
        private final int value;

        AlphaInfo(int i10) {
            this.value = i10;
        }

        @DoNotStrip
        static AlphaInfo from(int i10) {
            AlphaInfo[] values;
            for (AlphaInfo alphaInfo : values()) {
                if (alphaInfo.value == i10) {
                    return alphaInfo;
                }
            }
            throw new IllegalArgumentException("Unsupported PixelAlphaInfo");
        }
    }

    @DoNotStrip
    @Immutable
    /* loaded from: classes2.dex */
    enum ColorModel {
        RGB("rgb", 3, true),
        GRAY("gray", 1, true),
        CMYK("cmyk", 4, false),
        YCBCR("ycbcr", 3, false),
        YCBCRK("ycbcrk", 4, false);
        
        @DoNotStrip
        public final String identifier;
        @DoNotStrip
        public final int numberOfColorComponents;
        @DoNotStrip
        public final boolean supportsExtraAlphaChannel;

        ColorModel(String str, int i10, boolean z10) {
            this.identifier = str;
            this.numberOfColorComponents = i10;
            this.supportsExtraAlphaChannel = z10;
        }

        @DoNotStrip
        static ColorModel from(String str, int i10, boolean z10) {
            ColorModel[] values;
            for (ColorModel colorModel : values()) {
                if (colorModel.identifier.equals(str) && colorModel.numberOfColorComponents == i10 && colorModel.supportsExtraAlphaChannel == z10) {
                    return colorModel;
                }
            }
            throw new IllegalArgumentException("Unsupported PixelColorModel");
        }
    }

    @DoNotStrip
    @Immutable
    /* loaded from: classes2.dex */
    enum ComponentsOrder {
        NATURAL(0),
        REVERSED(1);
        
        @DoNotStrip
        private final int value;

        ComponentsOrder(int i10) {
            this.value = i10;
        }

        @DoNotStrip
        static ComponentsOrder from(int i10) {
            ComponentsOrder[] values;
            for (ComponentsOrder componentsOrder : values()) {
                if (componentsOrder.value == i10) {
                    return componentsOrder;
                }
            }
            throw new IllegalArgumentException("Unsupported PixelComponentsOrder");
        }
    }

    /* loaded from: classes2.dex */
    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f16067a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f16067a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16067a[Bitmap.Config.ARGB_8888.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    static {
        ColorModel colorModel = ColorModel.RGB;
        AlphaInfo alphaInfo = AlphaInfo.NONE;
        ComponentsOrder componentsOrder = ComponentsOrder.NATURAL;
        ImagePixelSpecification imagePixelSpecification = new ImagePixelSpecification("RGB", 0, colorModel, 3, alphaInfo, componentsOrder);
        RGB = imagePixelSpecification;
        AlphaInfo alphaInfo2 = AlphaInfo.LAST;
        ImagePixelSpecification imagePixelSpecification2 = new ImagePixelSpecification("RGBA", 1, colorModel, 4, alphaInfo2, componentsOrder);
        RGBA = imagePixelSpecification2;
        ColorModel colorModel2 = ColorModel.GRAY;
        ImagePixelSpecification imagePixelSpecification3 = new ImagePixelSpecification("GRAY", 2, colorModel2, 1, alphaInfo, componentsOrder);
        GRAY = imagePixelSpecification3;
        ImagePixelSpecification imagePixelSpecification4 = new ImagePixelSpecification("GRAY_A", 3, colorModel2, 1, alphaInfo2, componentsOrder);
        GRAY_A = imagePixelSpecification4;
        AlphaInfo alphaInfo3 = AlphaInfo.FIRST;
        ImagePixelSpecification imagePixelSpecification5 = new ImagePixelSpecification("A_GRAY", 4, colorModel2, 1, alphaInfo3, componentsOrder);
        A_GRAY = imagePixelSpecification5;
        ImagePixelSpecification imagePixelSpecification6 = new ImagePixelSpecification("ARGB", 5, colorModel, 4, alphaInfo3, componentsOrder);
        ARGB = imagePixelSpecification6;
        ComponentsOrder componentsOrder2 = ComponentsOrder.REVERSED;
        ImagePixelSpecification imagePixelSpecification7 = new ImagePixelSpecification("BGR", 6, colorModel, 3, alphaInfo, componentsOrder2);
        BGR = imagePixelSpecification7;
        ImagePixelSpecification imagePixelSpecification8 = new ImagePixelSpecification("BGRA", 7, colorModel, 4, alphaInfo3, componentsOrder2);
        BGRA = imagePixelSpecification8;
        ImagePixelSpecification imagePixelSpecification9 = new ImagePixelSpecification("ABGR", 8, colorModel, 4, alphaInfo2, componentsOrder2);
        ABGR = imagePixelSpecification9;
        $VALUES = new ImagePixelSpecification[]{imagePixelSpecification, imagePixelSpecification2, imagePixelSpecification3, imagePixelSpecification4, imagePixelSpecification5, imagePixelSpecification6, imagePixelSpecification7, imagePixelSpecification8, imagePixelSpecification9};
    }

    private ImagePixelSpecification(String str, int i10, ColorModel colorModel, int i11, AlphaInfo alphaInfo, ComponentsOrder componentsOrder) {
        this.colorModel = colorModel;
        this.bytesPerPixel = i11;
        this.alphaInfo = alphaInfo;
        this.componentsOrder = componentsOrder;
    }

    @DoNotStrip
    public static ImagePixelSpecification from(Bitmap.Config config) {
        int i10 = a.f16067a[config.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return RGBA;
            }
            throw new IllegalArgumentException("Unsupported Bitmap.Config: " + config);
        }
        return GRAY;
    }

    public static ImagePixelSpecification valueOf(String str) {
        return (ImagePixelSpecification) Enum.valueOf(ImagePixelSpecification.class, str);
    }

    public static ImagePixelSpecification[] values() {
        return (ImagePixelSpecification[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "ImagePixelSpecification{colorModel=" + this.colorModel + ", bytesPerPixel=" + this.bytesPerPixel + ", alphaInfo=" + this.alphaInfo + ", componentsOrder=" + this.componentsOrder + '}';
    }

    @DoNotStrip
    static ImagePixelSpecification from(ColorModel colorModel, int i10, AlphaInfo alphaInfo, ComponentsOrder componentsOrder) {
        ImagePixelSpecification[] values;
        for (ImagePixelSpecification imagePixelSpecification : values()) {
            if (imagePixelSpecification.colorModel == colorModel && imagePixelSpecification.bytesPerPixel == i10 && imagePixelSpecification.alphaInfo == alphaInfo && imagePixelSpecification.componentsOrder == componentsOrder) {
                return imagePixelSpecification;
            }
        }
        throw new IllegalArgumentException("Unsupported ImagePixelSpecification");
    }
}
