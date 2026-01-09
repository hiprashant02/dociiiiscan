package com.cv.lufick.pdfpreviewcompress.helper;

import com.cv.lufick.common.enums.FileTypeEnum;
import com.cv.lufick.common.helper.k3;
import java.util.ArrayList;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class e implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f15175a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ArrayList f15176b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ k3 f15177c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ FileTypeEnum f15178d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f15179e;

    public /* synthetic */ e(s sVar, ArrayList arrayList, k3 k3Var, FileTypeEnum fileTypeEnum, String str) {
        this.f15175a = sVar;
        this.f15176b = arrayList;
        this.f15177c = k3Var;
        this.f15178d = fileTypeEnum;
        this.f15179e = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ArrayList D;
        D = this.f15175a.D(this.f15176b, this.f15177c, this.f15178d, this.f15179e);
        return D;
    }
}
