package com.cv.lufick.common.helper;

import com.cv.docscanner.R;
import java.io.File;
import java.util.ArrayList;
/* compiled from: PDFCreatorSetting.java */
/* loaded from: classes2.dex */
public class y2 {

    /* renamed from: a  reason: collision with root package name */
    public String f13662a;

    /* renamed from: b  reason: collision with root package name */
    public ArrayList<File> f13663b;

    /* renamed from: c  reason: collision with root package name */
    public String f13664c;

    /* renamed from: d  reason: collision with root package name */
    public ScaleTypeOptions f13665d = ScaleTypeOptions.SCALE_TYPE_DEFAULT;

    /* renamed from: e  reason: collision with root package name */
    public k3 f13666e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f13667f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f13668g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f13669h;

    public y2() {
        a();
    }

    public void a() {
        this.f13667f = c.d().f().d("pdf_global_watermark_key", q3.a(R.bool.pdf_watermark_visibility_dv).booleanValue());
        this.f13668g = c.d().f().d("ENABLE_PDF_SEARCH_TEXT_KEY", false);
        this.f13669h = c.d().f().d("pdf_global_header_footer_key", q3.a(R.bool.pdf_header_footer_visibility_dv).booleanValue());
    }

    public y2(String str, ArrayList<File> arrayList, String str2) {
        this.f13662a = str;
        this.f13663b = arrayList;
        this.f13664c = str2;
        a();
    }
}
