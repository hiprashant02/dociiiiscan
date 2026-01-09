package uh;
/* compiled from: FloatProperty.java */
/* loaded from: classes2.dex */
public abstract class a<T> extends c<T, Float> {
    public a(String str) {
        super(Float.class, str);
    }

    @Override // uh.c
    /* renamed from: d */
    public final void c(T t10, Float f10) {
        e(t10, f10.floatValue());
    }

    public abstract void e(T t10, float f10);
}
