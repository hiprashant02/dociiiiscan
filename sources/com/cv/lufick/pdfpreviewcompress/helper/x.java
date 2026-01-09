package com.cv.lufick.pdfpreviewcompress.helper;

import com.cv.lufick.common.helper.v4;
import com.cv.lufick.pdfpreviewcompress.model.PDFShareSaveModel;
import java.util.ArrayList;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class x implements v4 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ m0 f15283a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ PDFShareSaveModel f15284b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ArrayList f15285c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f15286d;

    public /* synthetic */ x(m0 m0Var, PDFShareSaveModel pDFShareSaveModel, ArrayList arrayList, boolean z10) {
        this.f15283a = m0Var;
        this.f15284b = pDFShareSaveModel;
        this.f15285c = arrayList;
        this.f15286d = z10;
    }

    @Override // com.cv.lufick.common.helper.v4
    public final void a(String str) {
        this.f15283a.S(this.f15284b, this.f15285c, this.f15286d, str);
    }
}
