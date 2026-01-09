package com.facebook.spectrum.options;

import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.spectrum.Configuration;
import com.facebook.spectrum.image.ImageMetadata;
import com.facebook.spectrum.image.ImagePixelSpecification;
import com.facebook.spectrum.image.ImageSize;
import com.facebook.spectrum.requirements.CropRequirement;
import com.facebook.spectrum.requirements.EncodeRequirement;
import com.facebook.spectrum.requirements.ResizeRequirement;
import com.facebook.spectrum.requirements.RotateRequirement;
import javax.annotation.concurrent.Immutable;
@DoNotStrip
@Immutable
/* loaded from: classes2.dex */
public class Options {
    @DoNotStrip
    public final Configuration configuration;
    @DoNotStrip
    public final EncodeRequirement encodeRequirement;
    @DoNotStrip
    public final ImageMetadata metadata;
    @DoNotStrip
    public final ImagePixelSpecification outputPixelSpecification;
    @DoNotStrip
    public final Transformations transformations;

    /* loaded from: classes2.dex */
    public static abstract class a<T extends a<T>> {

        /* renamed from: a  reason: collision with root package name */
        protected EncodeRequirement f16068a = null;

        /* renamed from: b  reason: collision with root package name */
        protected ResizeRequirement f16069b = null;

        /* renamed from: c  reason: collision with root package name */
        protected RotateRequirement f16070c = null;

        /* renamed from: d  reason: collision with root package name */
        protected CropRequirement f16071d = null;

        /* renamed from: e  reason: collision with root package name */
        protected ImageMetadata f16072e = null;

        /* renamed from: f  reason: collision with root package name */
        protected Configuration f16073f = null;

        /* renamed from: g  reason: collision with root package name */
        protected ImagePixelSpecification f16074g = null;

        public T a(Configuration configuration) {
            this.f16073f = (Configuration) i9.a.b(configuration);
            return this;
        }

        public T b(ResizeRequirement.Mode mode, ImageSize imageSize) {
            return c(new ResizeRequirement(mode, imageSize));
        }

        public T c(ResizeRequirement resizeRequirement) {
            this.f16069b = (ResizeRequirement) i9.a.b(resizeRequirement);
            return this;
        }

        public T d(int i10) {
            return e(new RotateRequirement(i10));
        }

        public T e(RotateRequirement rotateRequirement) {
            this.f16070c = rotateRequirement;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Options(a aVar) {
        this.encodeRequirement = aVar.f16068a;
        this.transformations = new Transformations(aVar.f16069b, aVar.f16071d, aVar.f16070c);
        this.metadata = aVar.f16072e;
        this.configuration = aVar.f16073f;
        this.outputPixelSpecification = aVar.f16074g;
    }

    public String a(String str) {
        return str + "{encodeRequirement=" + this.encodeRequirement + ", transformations=" + this.transformations + ", metadata=" + this.metadata + ", configuration=" + this.configuration + ", outputPixelSpecification=" + this.outputPixelSpecification + '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Options)) {
            return false;
        }
        Options options = (Options) obj;
        EncodeRequirement encodeRequirement = this.encodeRequirement;
        if (encodeRequirement == null ? options.encodeRequirement != null : !encodeRequirement.equals(options.encodeRequirement)) {
            return false;
        }
        Transformations transformations = this.transformations;
        if (transformations == null ? options.transformations != null : !transformations.equals(options.transformations)) {
            return false;
        }
        ImageMetadata imageMetadata = this.metadata;
        if (imageMetadata == null ? options.metadata != null : !imageMetadata.equals(options.metadata)) {
            return false;
        }
        Configuration configuration = this.configuration;
        if (configuration == null ? options.configuration != null : !configuration.equals(options.configuration)) {
            return false;
        }
        if (this.outputPixelSpecification == options.outputPixelSpecification) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return 0;
    }

    public String toString() {
        return a("Options");
    }

    @DoNotStrip
    private Options(EncodeRequirement encodeRequirement, Transformations transformations, ImageMetadata imageMetadata, Configuration configuration, ImagePixelSpecification imagePixelSpecification) {
        this.encodeRequirement = encodeRequirement;
        this.transformations = transformations;
        this.metadata = imageMetadata;
        this.configuration = configuration;
        this.outputPixelSpecification = imagePixelSpecification;
    }
}
