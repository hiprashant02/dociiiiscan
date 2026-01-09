package com.cv.lufick.pdfpreviewcompress.helper;

import android.app.Activity;
/* compiled from: SaveSuccessDialogNative.java */
/* loaded from: classes2.dex */
public class p0 {

    /* renamed from: a  reason: collision with root package name */
    private androidx.appcompat.app.c f15253a;

    /* renamed from: b  reason: collision with root package name */
    Activity f15254b;

    public p0(Activity activity) {
        this.f15254b = activity;
    }

    public void a() {
        try {
            androidx.appcompat.app.c cVar = this.f15253a;
            if (cVar != null) {
                cVar.dismiss();
                this.f15253a = null;
            }
        } catch (Exception unused) {
        }
    }

    public void b() {
    }

    public void c() {
    }
}
