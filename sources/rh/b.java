package rh;

import android.content.Context;
/* compiled from: DimenHolder.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f51919a = Integer.MIN_VALUE;

    /* renamed from: b  reason: collision with root package name */
    private int f51920b = Integer.MIN_VALUE;

    /* renamed from: c  reason: collision with root package name */
    private int f51921c = Integer.MIN_VALUE;

    public static b b(int i10) {
        b bVar = new b();
        bVar.f51920b = i10;
        return bVar;
    }

    public static b c(int i10) {
        b bVar = new b();
        bVar.f51921c = i10;
        return bVar;
    }

    public int a(Context context) {
        int i10 = this.f51919a;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        int i11 = this.f51920b;
        if (i11 != Integer.MIN_VALUE) {
            return (int) sh.a.a(i11, context);
        }
        if (this.f51921c != Integer.MIN_VALUE) {
            return context.getResources().getDimensionPixelSize(this.f51921c);
        }
        return 0;
    }

    public void d(int i10) {
        this.f51920b = i10;
    }
}
