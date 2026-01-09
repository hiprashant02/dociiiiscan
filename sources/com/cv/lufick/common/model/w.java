package com.cv.lufick.common.model;

import android.graphics.PointF;
import android.graphics.Rect;
import android.text.TextUtils;
import com.cv.lufick.common.helper.w2;
import com.google.firebase.crashlytics.internal.common.IdManager;
import java.text.DecimalFormat;
import java.util.ArrayList;
/* compiled from: OCRResultModel.java */
/* loaded from: classes2.dex */
public class w {

    /* renamed from: g  reason: collision with root package name */
    public static String f13999g = "O_T";

    /* renamed from: h  reason: collision with root package name */
    public static String f14000h = "R_L";

    /* renamed from: i  reason: collision with root package name */
    public static String f14001i = "R_R";

    /* renamed from: j  reason: collision with root package name */
    public static String f14002j = "R_T";

    /* renamed from: k  reason: collision with root package name */
    public static String f14003k = "R_B";

    /* renamed from: l  reason: collision with root package name */
    public static String f14004l = "B_W";

    /* renamed from: m  reason: collision with root package name */
    public static String f14005m = "B_H";

    /* renamed from: n  reason: collision with root package name */
    public static String f14006n = "REFRESH_OCR_TEXT_KEY";

    /* renamed from: o  reason: collision with root package name */
    public static String f14007o = "HAS_OCR_DONE";

    /* renamed from: p  reason: collision with root package name */
    public static String f14008p = "OCR_DATA";

    /* renamed from: q  reason: collision with root package name */
    private static DecimalFormat f14009q = new DecimalFormat(IdManager.DEFAULT_VERSION_NAME);

    /* renamed from: c  reason: collision with root package name */
    public int f14012c;

    /* renamed from: d  reason: collision with root package name */
    public int f14013d;

    /* renamed from: a  reason: collision with root package name */
    public ArrayList<Rect> f14010a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    public ArrayList<String> f14011b = new ArrayList<>();

    /* renamed from: e  reason: collision with root package name */
    public boolean f14014e = false;

    /* renamed from: f  reason: collision with root package name */
    public String f14015f = "";

    public boolean a(com.lowagie.text.o oVar) {
        try {
            if (this.f14012c > 0 && this.f14013d > 0 && oVar.H() > 0.0f && oVar.y() > 0.0f) {
                float f10 = this.f14013d / this.f14012c;
                PointF g10 = w2.g(oVar);
                return !TextUtils.equals(f14009q.format(f10), f14009q.format(g10.y / g10.x));
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
