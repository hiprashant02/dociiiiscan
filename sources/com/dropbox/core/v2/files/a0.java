package com.dropbox.core.v2.files;

import com.dropbox.core.v2.files.a;
/* compiled from: UploadBuilder.java */
/* loaded from: classes2.dex */
public class a0 extends s8.d<l, UploadError, UploadErrorException> {

    /* renamed from: a  reason: collision with root package name */
    private final d f15742a;

    /* renamed from: b  reason: collision with root package name */
    private final a.C0309a f15743b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(d dVar, a.C0309a c0309a) {
        if (dVar != null) {
            this.f15742a = dVar;
            if (c0309a != null) {
                this.f15743b = c0309a;
                return;
            }
            throw new NullPointerException("_builder");
        }
        throw new NullPointerException("_client");
    }

    @Override // s8.d
    /* renamed from: c */
    public i0 a() {
        return this.f15742a.m(this.f15743b.a());
    }

    public a0 d(Boolean bool) {
        this.f15743b.b(bool);
        return this;
    }

    public a0 e(WriteMode writeMode) {
        this.f15743b.c(writeMode);
        return this;
    }
}
