package com.cv.lufick.pdfpreviewcompress.helper;

import android.widget.CompoundButton;
import androidx.recyclerview.widget.RecyclerView;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class v0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ WatermarkUIHandler f15279a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f15280b;

    public /* synthetic */ v0(WatermarkUIHandler watermarkUIHandler, RecyclerView recyclerView) {
        this.f15279a = watermarkUIHandler;
        this.f15280b = recyclerView;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
        this.f15279a.E(this.f15280b, compoundButton, z10);
    }
}
