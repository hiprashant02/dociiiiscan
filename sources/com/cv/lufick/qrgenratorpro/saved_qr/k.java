package com.cv.lufick.qrgenratorpro.saved_qr;

import android.app.Activity;
import java.io.File;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class k implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ File f15457a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Activity f15458b;

    public /* synthetic */ k(File file, Activity activity) {
        this.f15457a = file;
        this.f15458b = activity;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Object lambda$addImageToGalleryUsingTask$9;
        lambda$addImageToGalleryUsingTask$9 = QRCodeSavedActivity.lambda$addImageToGalleryUsingTask$9(this.f15457a, this.f15458b);
        return lambda$addImageToGalleryUsingTask$9;
    }
}
