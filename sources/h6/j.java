package h6;

import androidx.recyclerview.widget.RecyclerView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f44270a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f44271b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.l f44272c;

    public /* synthetic */ j(RecyclerView recyclerView, int i10, androidx.recyclerview.widget.l lVar) {
        this.f44270a = recyclerView;
        this.f44271b = i10;
        this.f44272c = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k.i(this.f44270a, this.f44271b, this.f44272c);
    }
}
