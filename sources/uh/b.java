package uh;
/* compiled from: IntProperty.java */
/* loaded from: classes2.dex */
public abstract class b<T> extends c<T, Integer> {
    public b(String str) {
        super(Integer.class, str);
    }

    @Override // uh.c
    /* renamed from: d */
    public final void c(T t10, Integer num) {
        c(t10, Integer.valueOf(num.intValue()));
    }
}
