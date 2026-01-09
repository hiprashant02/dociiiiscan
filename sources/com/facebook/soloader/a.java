package com.facebook.soloader;

import android.content.Context;
import android.os.StrictMode;
import com.ironsource.b9;
import java.io.File;
/* compiled from: ApplicationSoSource.java */
/* loaded from: classes2.dex */
public class a extends z implements q {

    /* renamed from: a  reason: collision with root package name */
    private final int f15954a;

    /* renamed from: b  reason: collision with root package name */
    private e f15955b;

    public a(Context context, int i10) {
        this.f15954a = i10;
        this.f15955b = new e(f(context), i10);
    }

    private static File f(Context context) {
        return new File(context.getApplicationInfo().nativeLibraryDir);
    }

    @Override // com.facebook.soloader.q
    public z b(Context context) {
        this.f15955b = new e(f(context), this.f15954a | 1);
        return this;
    }

    @Override // com.facebook.soloader.z
    public String c() {
        return "ApplicationSoSource";
    }

    @Override // com.facebook.soloader.z
    public int d(String str, int i10, StrictMode.ThreadPolicy threadPolicy) {
        return this.f15955b.d(str, i10, threadPolicy);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.soloader.z
    public void e(int i10) {
        this.f15955b.e(i10);
    }

    @Override // com.facebook.soloader.z
    public String toString() {
        return c() + b9.i.f23666d + this.f15955b.toString() + b9.i.f23668e;
    }
}
