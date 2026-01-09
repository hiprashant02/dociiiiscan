package ok;

import java.util.NoSuchElementException;
import yj.h0;
/* compiled from: ProgressionIterators.kt */
/* loaded from: classes5.dex */
public final class c extends h0 {

    /* renamed from: a  reason: collision with root package name */
    private final int f49581a;

    /* renamed from: b  reason: collision with root package name */
    private final int f49582b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f49583c;

    /* renamed from: d  reason: collision with root package name */
    private int f49584d;

    public c(int i10, int i11, int i12) {
        this.f49581a = i12;
        this.f49582b = i11;
        boolean z10 = true;
        if (i12 <= 0 ? i10 < i11 : i10 > i11) {
            z10 = false;
        }
        this.f49583c = z10;
        this.f49584d = z10 ? i10 : i11;
    }

    @Override // yj.h0
    public int a() {
        int i10 = this.f49584d;
        if (i10 == this.f49582b) {
            if (this.f49583c) {
                this.f49583c = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.f49584d = this.f49581a + i10;
        }
        return i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f49583c;
    }
}
