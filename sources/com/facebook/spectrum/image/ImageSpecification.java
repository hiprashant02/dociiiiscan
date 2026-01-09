package com.facebook.spectrum.image;

import com.facebook.jni.annotations.DoNotStrip;
import i9.a;
import javax.annotation.concurrent.Immutable;
@DoNotStrip
@Immutable
/* loaded from: classes2.dex */
public class ImageSpecification {
    @DoNotStrip
    public final ImageChromaSamplingMode chromaSamplingMode;
    @DoNotStrip
    public final ImageFormat format;
    @DoNotStrip
    public final ImageMetadata metadata;
    @DoNotStrip
    public final ImageOrientation orientation;
    @DoNotStrip
    public final ImagePixelSpecification pixelSpecification;
    @DoNotStrip
    public final ImageSize size;

    @DoNotStrip
    public ImageSpecification(ImageSize imageSize, ImageFormat imageFormat, ImagePixelSpecification imagePixelSpecification) {
        this(imageSize, imageFormat, imagePixelSpecification, ImageOrientation.UP, null, ImageMetadata.a());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ImageSpecification imageSpecification = (ImageSpecification) obj;
        if (!this.size.equals(imageSpecification.size) || !this.format.equals(imageSpecification.format) || this.pixelSpecification != imageSpecification.pixelSpecification || this.orientation != imageSpecification.orientation || this.chromaSamplingMode != imageSpecification.chromaSamplingMode) {
            return false;
        }
        ImageMetadata imageMetadata = this.metadata;
        ImageMetadata imageMetadata2 = imageSpecification.metadata;
        if (imageMetadata != null) {
            return imageMetadata.equals(imageMetadata2);
        }
        if (imageMetadata2 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        int hashCode = ((((((this.size.hashCode() * 31) + this.format.hashCode()) * 31) + this.pixelSpecification.hashCode()) * 31) + this.orientation.hashCode()) * 31;
        ImageChromaSamplingMode imageChromaSamplingMode = this.chromaSamplingMode;
        int i11 = 0;
        if (imageChromaSamplingMode != null) {
            i10 = imageChromaSamplingMode.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = (hashCode + i10) * 31;
        ImageMetadata imageMetadata = this.metadata;
        if (imageMetadata != null) {
            i11 = imageMetadata.hashCode();
        }
        return i12 + i11;
    }

    public String toString() {
        return "ImageSpecification{size=" + this.size + ", format=" + this.format + ", pixelSpecification=" + this.pixelSpecification + ", orientation=" + this.orientation + ", chromaSamplingMode=" + this.chromaSamplingMode + ", metadata=" + this.metadata + '}';
    }

    @DoNotStrip
    public ImageSpecification(ImageSize imageSize, ImageFormat imageFormat, ImagePixelSpecification imagePixelSpecification, ImageOrientation imageOrientation, ImageChromaSamplingMode imageChromaSamplingMode, ImageMetadata imageMetadata) {
        this.size = (ImageSize) a.b(imageSize);
        this.format = (ImageFormat) a.b(imageFormat);
        this.pixelSpecification = (ImagePixelSpecification) a.b(imagePixelSpecification);
        this.orientation = (ImageOrientation) a.b(imageOrientation);
        this.chromaSamplingMode = imageChromaSamplingMode;
        this.metadata = imageMetadata;
    }
}
