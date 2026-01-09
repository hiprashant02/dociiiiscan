package com.facebook.spectrum;

import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.spectrum.image.ImageChromaSamplingMode;
import com.facebook.spectrum.image.ImageColor;
import javax.annotation.concurrent.Immutable;
@DoNotStrip
/* loaded from: classes2.dex */
public class Configuration {
    @DoNotStrip
    public final ImageChromaSamplingMode chromaSamplingModeOverride;
    @DoNotStrip
    public final Integer compressionLevel;
    @DoNotStrip
    public final ImageColor defaultBackgroundColor;
    @DoNotStrip
    public final Boolean interpretMetadata;
    @DoNotStrip
    public final Boolean propagateChromaSamplingModeFromSource;
    @DoNotStrip
    public final SamplingMethod samplingMethod;
    @DoNotStrip
    public final Boolean useCompatibleDcScanOpt;
    @DoNotStrip
    public final Boolean useInterlacing;
    @DoNotStrip
    public final Boolean useOptimizeScan;
    @DoNotStrip
    public final Boolean useProgressive;
    @DoNotStrip
    public final Boolean usePsnrQuantTable;
    @DoNotStrip
    public final Boolean useTrellis;
    @DoNotStrip
    public final ImageHint webpImageHint;
    @DoNotStrip
    public final Integer webpMethod;

    @DoNotStrip
    @Immutable
    /* loaded from: classes2.dex */
    public enum ImageHint {
        DEFAULT(0),
        PICTURE(1),
        PHOTO(2),
        GRAPH(3);
        
        @DoNotStrip
        private final int value;

        ImageHint(int i10) {
            this.value = i10;
        }

        @DoNotStrip
        static ImageHint from(int i10) {
            ImageHint[] values;
            for (ImageHint imageHint : values()) {
                if (imageHint.value == i10) {
                    return imageHint;
                }
            }
            throw new IllegalArgumentException("Unsupported ImageHint");
        }
    }

    @DoNotStrip
    @Immutable
    /* loaded from: classes2.dex */
    public enum SamplingMethod {
        Bicubic(1),
        MagicKernel(2);
        
        @DoNotStrip
        private final int value;

        SamplingMethod(int i10) {
            this.value = i10;
        }

        @DoNotStrip
        static SamplingMethod from(int i10) {
            SamplingMethod[] values;
            for (SamplingMethod samplingMethod : values()) {
                if (samplingMethod.value == i10) {
                    return samplingMethod;
                }
            }
            throw new IllegalArgumentException("Unsupported SamplingMethod");
        }
    }

    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private ImageColor f16027a;

        /* renamed from: b  reason: collision with root package name */
        private Boolean f16028b;

        /* renamed from: c  reason: collision with root package name */
        private SamplingMethod f16029c;

        /* renamed from: d  reason: collision with root package name */
        private Boolean f16030d;

        /* renamed from: e  reason: collision with root package name */
        private ImageChromaSamplingMode f16031e;

        /* renamed from: f  reason: collision with root package name */
        private Boolean f16032f;

        /* renamed from: g  reason: collision with root package name */
        private Boolean f16033g;

        /* renamed from: h  reason: collision with root package name */
        private Boolean f16034h;

        /* renamed from: i  reason: collision with root package name */
        private Boolean f16035i;

        /* renamed from: j  reason: collision with root package name */
        private Boolean f16036j;

        /* renamed from: k  reason: collision with root package name */
        private Boolean f16037k;

        /* renamed from: l  reason: collision with root package name */
        private Integer f16038l;

        /* renamed from: m  reason: collision with root package name */
        private Integer f16039m;

        /* renamed from: n  reason: collision with root package name */
        private ImageHint f16040n;

        private b() {
        }

        public Configuration a() {
            return new Configuration(this.f16027a, this.f16028b, this.f16029c, this.f16030d, this.f16031e, this.f16032f, this.f16033g, this.f16034h, this.f16035i, this.f16036j, this.f16037k, this.f16038l, this.f16039m, this.f16040n);
        }

        public b b(ImageChromaSamplingMode imageChromaSamplingMode) {
            this.f16031e = imageChromaSamplingMode;
            return this;
        }

        public b c(Boolean bool) {
            this.f16035i = bool;
            return this;
        }

        public b d(Boolean bool) {
            this.f16034h = bool;
            return this;
        }

        public b e(Boolean bool) {
            this.f16033g = bool;
            return this;
        }

        public b f(Boolean bool) {
            this.f16036j = bool;
            return this;
        }

        public b g(Boolean bool) {
            this.f16032f = bool;
            return this;
        }
    }

    public static b a() {
        return new b();
    }

    public static Configuration b() {
        return a().a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Configuration configuration = (Configuration) obj;
        ImageColor imageColor = this.defaultBackgroundColor;
        if (imageColor == null ? configuration.defaultBackgroundColor != null : !imageColor.equals(configuration.defaultBackgroundColor)) {
            return false;
        }
        Boolean bool = this.interpretMetadata;
        if (bool == null ? configuration.interpretMetadata != null : !bool.equals(configuration.interpretMetadata)) {
            return false;
        }
        if (this.samplingMethod != configuration.samplingMethod || this.chromaSamplingModeOverride != configuration.chromaSamplingModeOverride) {
            return false;
        }
        Boolean bool2 = this.propagateChromaSamplingModeFromSource;
        if (bool2 == null ? configuration.propagateChromaSamplingModeFromSource != null : !bool2.equals(configuration.propagateChromaSamplingModeFromSource)) {
            return false;
        }
        Boolean bool3 = this.useTrellis;
        if (bool3 == null ? configuration.useTrellis != null : !bool3.equals(configuration.useTrellis)) {
            return false;
        }
        Boolean bool4 = this.useProgressive;
        if (bool4 == null ? configuration.useProgressive != null : !bool4.equals(configuration.useProgressive)) {
            return false;
        }
        Boolean bool5 = this.useOptimizeScan;
        if (bool5 == null ? configuration.useOptimizeScan != null : !bool5.equals(configuration.useOptimizeScan)) {
            return false;
        }
        Boolean bool6 = this.useCompatibleDcScanOpt;
        if (bool6 == null ? configuration.useCompatibleDcScanOpt != null : !bool6.equals(configuration.useCompatibleDcScanOpt)) {
            return false;
        }
        Boolean bool7 = this.usePsnrQuantTable;
        if (bool7 == null ? configuration.usePsnrQuantTable != null : !bool7.equals(configuration.usePsnrQuantTable)) {
            return false;
        }
        Boolean bool8 = this.useInterlacing;
        if (bool8 == null ? configuration.useInterlacing != null : !bool8.equals(configuration.useInterlacing)) {
            return false;
        }
        Integer num = this.compressionLevel;
        if (num == null ? configuration.compressionLevel != null : !num.equals(configuration.compressionLevel)) {
            return false;
        }
        Integer num2 = this.webpMethod;
        if (num2 == null ? configuration.webpMethod != null : !num2.equals(configuration.webpMethod)) {
            return false;
        }
        if (this.webpImageHint == configuration.webpImageHint) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "Configuration{defaultBackgroundColor=" + this.defaultBackgroundColor + ", interpretMetadata=" + this.interpretMetadata + ", samplingMethod=" + this.samplingMethod + ", chromaSamplingModeOverride=" + this.chromaSamplingModeOverride + ", propagateChromaSamplingModeFromSource=" + this.propagateChromaSamplingModeFromSource + ", useTrellis=" + this.useTrellis + ", useProgressive=" + this.useProgressive + ", useOptimizeScan=" + this.useOptimizeScan + ", useCompatibleDcScanOpt=" + this.useCompatibleDcScanOpt + ", usePsnrQuantTable=" + this.usePsnrQuantTable + ", useInterlacing=" + this.useInterlacing + ", compressionLevel=" + this.compressionLevel + ", webpMethod=" + this.webpMethod + ", webpImageHint=" + this.webpImageHint + '}';
    }

    @DoNotStrip
    private Configuration(ImageColor imageColor, Boolean bool, SamplingMethod samplingMethod, Boolean bool2, ImageChromaSamplingMode imageChromaSamplingMode, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Integer num, Integer num2, ImageHint imageHint) {
        this.defaultBackgroundColor = imageColor;
        this.interpretMetadata = bool;
        this.propagateChromaSamplingModeFromSource = bool2;
        this.samplingMethod = samplingMethod;
        this.useTrellis = bool3;
        this.useProgressive = bool4;
        this.useOptimizeScan = bool5;
        this.useCompatibleDcScanOpt = bool6;
        this.chromaSamplingModeOverride = imageChromaSamplingMode;
        this.usePsnrQuantTable = bool7;
        this.useInterlacing = bool8;
        this.compressionLevel = num;
        this.webpMethod = num2;
        this.webpImageHint = imageHint;
    }
}
