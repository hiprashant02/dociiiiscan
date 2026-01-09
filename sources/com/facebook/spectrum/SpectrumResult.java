package com.facebook.spectrum;

import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.spectrum.image.ImageSpecification;
@DoNotStrip
/* loaded from: classes2.dex */
public class SpectrumResult {
    @DoNotStrip
    private final ImageSpecification inputImageSpecification;
    @DoNotStrip
    private final ImageSpecification outputImageSpecification;
    @DoNotStrip
    private final String ruleName;
    @DoNotStrip
    private final long totalBytesRead;
    @DoNotStrip
    private final long totalBytesWritten;

    @DoNotStrip
    public SpectrumResult(String str, ImageSpecification imageSpecification, ImageSpecification imageSpecification2, long j10, long j11) {
        this.ruleName = str;
        this.inputImageSpecification = imageSpecification;
        this.outputImageSpecification = imageSpecification2;
        this.totalBytesRead = j10;
        this.totalBytesWritten = j11;
    }

    @DoNotStrip
    public ImageSpecification getInputImageSpecification() {
        return this.inputImageSpecification;
    }

    @DoNotStrip
    public ImageSpecification getOutputImageSpecification() {
        return this.outputImageSpecification;
    }

    @DoNotStrip
    public String getRuleName() {
        return this.ruleName;
    }

    @DoNotStrip
    public long getTotalBytesRead() {
        return this.totalBytesRead;
    }

    @DoNotStrip
    public long getTotalBytesWritten() {
        return this.totalBytesWritten;
    }

    @DoNotStrip
    public boolean isSuccessful() {
        if (this.ruleName != null) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "SpectrumResult{ruleName='" + this.ruleName + "', inputImageSpecification=" + this.inputImageSpecification + ", outputImageSpecification=" + this.outputImageSpecification + ", totalBytesRead=" + this.totalBytesRead + ", totalBytesWritten=" + this.totalBytesWritten + '}';
    }
}
