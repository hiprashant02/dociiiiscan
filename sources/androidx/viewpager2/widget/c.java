package androidx.viewpager2.widget;

import androidx.recyclerview.widget.RecyclerView;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: FakeDrag.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final ViewPager2 f6908a;

    /* renamed from: b  reason: collision with root package name */
    private final e f6909b;

    /* renamed from: c  reason: collision with root package name */
    private final RecyclerView f6910c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(ViewPager2 viewPager2, e eVar, RecyclerView recyclerView) {
        this.f6908a = viewPager2;
        this.f6909b = eVar;
        this.f6910c = recyclerView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        return this.f6909b.i();
    }
}
