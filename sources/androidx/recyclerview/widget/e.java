package androidx.recyclerview.widget;
/* compiled from: BatchingListUpdateCallback.java */
/* loaded from: classes.dex */
public class e implements s {

    /* renamed from: a  reason: collision with root package name */
    final s f6312a;

    /* renamed from: b  reason: collision with root package name */
    int f6313b = 0;

    /* renamed from: c  reason: collision with root package name */
    int f6314c = -1;

    /* renamed from: d  reason: collision with root package name */
    int f6315d = -1;

    /* renamed from: e  reason: collision with root package name */
    Object f6316e = null;

    public e(s sVar) {
        this.f6312a = sVar;
    }

    public void a() {
        int i10 = this.f6313b;
        if (i10 == 0) {
            return;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    this.f6312a.onChanged(this.f6314c, this.f6315d, this.f6316e);
                }
            } else {
                this.f6312a.onRemoved(this.f6314c, this.f6315d);
            }
        } else {
            this.f6312a.onInserted(this.f6314c, this.f6315d);
        }
        this.f6316e = null;
        this.f6313b = 0;
    }

    @Override // androidx.recyclerview.widget.s
    public void onChanged(int i10, int i11, Object obj) {
        int i12;
        if (this.f6313b == 3) {
            int i13 = this.f6314c;
            int i14 = this.f6315d;
            if (i10 <= i13 + i14 && (i12 = i10 + i11) >= i13 && this.f6316e == obj) {
                this.f6314c = Math.min(i10, i13);
                this.f6315d = Math.max(i14 + i13, i12) - this.f6314c;
                return;
            }
        }
        a();
        this.f6314c = i10;
        this.f6315d = i11;
        this.f6316e = obj;
        this.f6313b = 3;
    }

    @Override // androidx.recyclerview.widget.s
    public void onInserted(int i10, int i11) {
        int i12;
        if (this.f6313b == 1 && i10 >= (i12 = this.f6314c)) {
            int i13 = this.f6315d;
            if (i10 <= i12 + i13) {
                this.f6315d = i13 + i11;
                this.f6314c = Math.min(i10, i12);
                return;
            }
        }
        a();
        this.f6314c = i10;
        this.f6315d = i11;
        this.f6313b = 1;
    }

    @Override // androidx.recyclerview.widget.s
    public void onMoved(int i10, int i11) {
        a();
        this.f6312a.onMoved(i10, i11);
    }

    @Override // androidx.recyclerview.widget.s
    public void onRemoved(int i10, int i11) {
        int i12;
        if (this.f6313b == 2 && (i12 = this.f6314c) >= i10 && i12 <= i10 + i11) {
            this.f6315d += i11;
            this.f6314c = i10;
            return;
        }
        a();
        this.f6314c = i10;
        this.f6315d = i11;
        this.f6313b = 2;
    }
}
