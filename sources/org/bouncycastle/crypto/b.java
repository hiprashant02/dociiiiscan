package org.bouncycastle.crypto;
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    protected byte[] f49869a;

    /* renamed from: b  reason: collision with root package name */
    protected int f49870b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f49871c;

    /* renamed from: d  reason: collision with root package name */
    protected a f49872d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f49873e;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f49874f;

    /* JADX INFO: Access modifiers changed from: protected */
    public b() {
    }

    public b(a aVar) {
        this.f49872d = aVar;
        this.f49869a = new byte[aVar.c()];
        boolean z10 = false;
        this.f49870b = 0;
        String a10 = aVar.a();
        int indexOf = a10.indexOf(47) + 1;
        boolean z11 = indexOf > 0 && a10.startsWith("PGP", indexOf);
        this.f49874f = z11;
        if (z11) {
            this.f49873e = true;
            return;
        }
        if (indexOf > 0 && a10.startsWith("OpenPGP", indexOf)) {
            z10 = true;
        }
        this.f49873e = z10;
    }

    public int a() {
        return this.f49872d.c();
    }

    public void b() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f49869a;
            if (i10 < bArr.length) {
                bArr[i10] = 0;
                i10++;
            } else {
                this.f49870b = 0;
                this.f49872d.reset();
                return;
            }
        }
    }
}
