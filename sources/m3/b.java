package m3;

import android.graphics.Bitmap;
import z2.a;
/* compiled from: GifBitmapProvider.java */
/* loaded from: classes.dex */
public final class b implements a.InterfaceC0762a {

    /* renamed from: a  reason: collision with root package name */
    private final d3.d f48695a;

    /* renamed from: b  reason: collision with root package name */
    private final d3.b f48696b;

    public b(d3.d dVar, d3.b bVar) {
        this.f48695a = dVar;
        this.f48696b = bVar;
    }

    @Override // z2.a.InterfaceC0762a
    public void a(Bitmap bitmap) {
        this.f48695a.c(bitmap);
    }

    @Override // z2.a.InterfaceC0762a
    public byte[] b(int i10) {
        d3.b bVar = this.f48696b;
        if (bVar == null) {
            return new byte[i10];
        }
        return (byte[]) bVar.c(i10, byte[].class);
    }

    @Override // z2.a.InterfaceC0762a
    public Bitmap c(int i10, int i11, Bitmap.Config config) {
        return this.f48695a.e(i10, i11, config);
    }

    @Override // z2.a.InterfaceC0762a
    public int[] d(int i10) {
        d3.b bVar = this.f48696b;
        if (bVar == null) {
            return new int[i10];
        }
        return (int[]) bVar.c(i10, int[].class);
    }

    @Override // z2.a.InterfaceC0762a
    public void e(byte[] bArr) {
        d3.b bVar = this.f48696b;
        if (bVar == null) {
            return;
        }
        bVar.e(bArr);
    }

    @Override // z2.a.InterfaceC0762a
    public void f(int[] iArr) {
        d3.b bVar = this.f48696b;
        if (bVar == null) {
            return;
        }
        bVar.e(iArr);
    }
}
