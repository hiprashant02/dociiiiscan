package com.facebook.spectrum;

import com.facebook.jni.annotations.DoNotStrip;
import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes2.dex */
public class SpectrumException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    private final String f16041a;

    /* renamed from: b  reason: collision with root package name */
    private final String f16042b;

    /* renamed from: c  reason: collision with root package name */
    private final String f16043c;

    @DoNotStrip
    private SpectrumException(String str, String str2, String str3, String str4, Exception exc) {
        super(str2, exc);
        this.f16041a = str;
        this.f16042b = str3;
        this.f16043c = str4;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return super.getMessage();
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "SpectrumException{name='" + this.f16041a + "', message='" + getMessage() + "', location='" + this.f16042b + "', description='" + this.f16043c + "'}";
    }

    @DoNotStrip
    private SpectrumException(String str, String str2, String str3, String str4) {
        this(str, str2, str3, str4, null);
    }

    public SpectrumException(Exception exc) {
        this(null, exc);
    }

    public SpectrumException(String str, Exception exc) {
        this(str, str, null, null, exc);
    }
}
