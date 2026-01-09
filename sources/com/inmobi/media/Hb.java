package com.inmobi.media;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.inmobi.ads.viewsv2.NativeRecyclerViewAdapter;
/* loaded from: classes4.dex */
public final class Hb extends AbstractC0957k8 {

    /* renamed from: b  reason: collision with root package name */
    public RecyclerView f21542b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Hb(Context context) {
        super(context, (byte) 1);
        kotlin.jvm.internal.r.g(context, "context");
    }

    @Override // com.inmobi.media.AbstractC0957k8
    public final void a(H7 scrollableContainerAsset, InterfaceC0972l8 dataSource, int i10, int i11, C0852d8 c0852d8) {
        NativeRecyclerViewAdapter nativeRecyclerViewAdapter;
        kotlin.jvm.internal.r.g(scrollableContainerAsset, "scrollableContainerAsset");
        kotlin.jvm.internal.r.g(dataSource, "dataSource");
        RecyclerView recyclerView = new RecyclerView(getContext());
        this.f21542b = recyclerView;
        recyclerView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        if (dataSource instanceof NativeRecyclerViewAdapter) {
            nativeRecyclerViewAdapter = (NativeRecyclerViewAdapter) dataSource;
        } else {
            nativeRecyclerViewAdapter = null;
        }
        recyclerView.setAdapter(nativeRecyclerViewAdapter);
        addView(this.f21542b);
    }
}
