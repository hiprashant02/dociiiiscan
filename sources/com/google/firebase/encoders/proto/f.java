package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProtobufValueEncoderContext.java */
/* loaded from: classes2.dex */
public class f implements lc.f {

    /* renamed from: a  reason: collision with root package name */
    private boolean f18623a = false;

    /* renamed from: b  reason: collision with root package name */
    private boolean f18624b = false;

    /* renamed from: c  reason: collision with root package name */
    private lc.b f18625c;

    /* renamed from: d  reason: collision with root package name */
    private final d f18626d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(d dVar) {
        this.f18626d = dVar;
    }

    private void a() {
        if (!this.f18623a) {
            this.f18623a = true;
            return;
        }
        throw new EncodingException("Cannot encode a second value in the ValueEncoderContext");
    }

    @Override // lc.f
    public lc.f add(String str) {
        a();
        this.f18626d.j(this.f18625c, str, this.f18624b);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(lc.b bVar, boolean z10) {
        this.f18623a = false;
        this.f18625c = bVar;
        this.f18624b = z10;
    }

    @Override // lc.f
    public lc.f add(boolean z10) {
        a();
        this.f18626d.g(this.f18625c, z10, this.f18624b);
        return this;
    }
}
