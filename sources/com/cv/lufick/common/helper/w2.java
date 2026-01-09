package com.cv.lufick.common.helper;

import android.content.ContentValues;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.Log;
import com.cv.docscanner.R;
import com.cv.lufick.common.db.LocalDatabase;
import com.cv.lufick.common.enums.COLUMN_OCR_MODE;
import com.cv.lufick.common.enums.OCREngine;
import com.cv.lufick.common.exceptions.DSException;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONObject;
/* compiled from: OCRHelper.java */
/* loaded from: classes2.dex */
public class w2 {
    public static ContentValues c(File file, boolean z10) {
        if (file != null) {
            return d(file.getName(), z10);
        }
        return null;
    }

    public static ContentValues d(String str, boolean z10) {
        String[] split;
        String str2;
        String[] split2;
        String str3;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        if (z10) {
            String d02 = w4.d0(str);
            if (!TextUtils.isDigitsOnly(d02) || d02.length() < 6) {
                return null;
            }
            contentValues.put("folder_id", Long.valueOf(Long.parseLong(d02)));
            return contentValues;
        }
        if (w4.s(str, "_") && (split = str.split("_")) != null && split.length == 2 && (str2 = split[0]) != null && str2.length() >= 6 && TextUtils.isDigitsOnly(split[0])) {
            contentValues.put("folder_id", Long.valueOf(Long.parseLong(split[0])));
            String str4 = split[1];
            if (str4 != null && (str3 = (split2 = str4.split("\\."))[0]) != null && str3.length() >= 6 && TextUtils.isDigitsOnly(split2[0])) {
                contentValues.put("image_id", Long.valueOf(Long.parseLong(split2[0])));
                if (contentValues.size() == 2) {
                    return contentValues;
                }
            }
        }
        return null;
    }

    private static float e(com.lowagie.text.pdf.c cVar, String str, float f10) {
        return (f10 * 1000.0f) / cVar.F(str);
    }

    private static float f(com.lowagie.text.pdf.c cVar, String str, float f10) {
        return (f10 * 1000.0f) / (cVar.l(str) - cVar.p(str));
    }

    public static PointF g(com.lowagie.text.o oVar) {
        float H = oVar.H();
        float y10 = oVar.y();
        int degrees = (int) Math.toDegrees(oVar.j0());
        if (degrees == 90 || degrees == 270) {
            y10 = H;
            H = y10;
        }
        return new PointF(H, y10);
    }

    public static boolean h() {
        if (!c.d().f().d("ENABLE_PDF_SEARCH_TEXT_KEY", q3.a(R.bool.search_pdf_visibility_dv).booleanValue()) && !h0.f13407b) {
            return false;
        }
        return true;
    }

    private static com.cv.lufick.common.model.w i(String str) {
        com.cv.lufick.common.model.w wVar = new com.cv.lufick.common.model.w();
        try {
        } catch (Exception e10) {
            Log.e(w2.class.getSimpleName(), "Error:", e10);
        }
        if (TextUtils.isEmpty(str)) {
            return wVar;
        }
        JSONObject jSONObject = new JSONObject(str);
        boolean optBoolean = jSONObject.optBoolean(com.cv.lufick.common.model.w.f14007o, false);
        wVar.f14014e = optBoolean;
        if (optBoolean) {
            wVar.f14012c = jSONObject.optInt(com.cv.lufick.common.model.w.f14004l);
            wVar.f14013d = jSONObject.optInt(com.cv.lufick.common.model.w.f14005m);
            JSONArray optJSONArray = jSONObject.optJSONArray(com.cv.lufick.common.model.w.f14008p);
            if (optJSONArray == null) {
                return wVar;
            }
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i10);
                wVar.f14011b.add(jSONObject2.optString(com.cv.lufick.common.model.w.f13999g));
                wVar.f14010a.add(new Rect(jSONObject2.optInt(com.cv.lufick.common.model.w.f14000h), jSONObject2.optInt(com.cv.lufick.common.model.w.f14002j), jSONObject2.optInt(com.cv.lufick.common.model.w.f14001i), jSONObject2.optInt(com.cv.lufick.common.model.w.f14003k)));
            }
        }
        return wVar;
    }

    public static void j(long j10, long j11, com.cv.lufick.common.model.w wVar, boolean z10) {
        String str;
        String str2;
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < wVar.f14011b.size(); i10++) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.cv.lufick.common.model.w.f13999g, wVar.f14011b.get(i10));
            jSONObject.put(com.cv.lufick.common.model.w.f14002j, wVar.f14010a.get(i10).top);
            jSONObject.put(com.cv.lufick.common.model.w.f14003k, wVar.f14010a.get(i10).bottom);
            jSONObject.put(com.cv.lufick.common.model.w.f14000h, wVar.f14010a.get(i10).left);
            jSONObject.put(com.cv.lufick.common.model.w.f14001i, wVar.f14010a.get(i10).right);
            jSONArray.put(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(com.cv.lufick.common.model.w.f14007o, true);
        jSONObject2.put(com.cv.lufick.common.model.w.f14004l, wVar.f14012c);
        jSONObject2.put(com.cv.lufick.common.model.w.f14005m, wVar.f14013d);
        jSONObject2.put(com.cv.lufick.common.model.w.f14006n, "1");
        jSONObject2.put(com.cv.lufick.common.model.w.f14008p, jSONArray);
        if (z10) {
            str2 = wVar.f14015f;
        } else {
            String T0 = LocalDatabase.I0().T0(j10, "image_ocr_text");
            if (TextUtils.isEmpty(T0)) {
                str2 = wVar.f14015f;
            } else {
                str = T0;
                LocalDatabase.I0().w1(str, jSONObject2.toString(), j10, j11);
                to.c.d().p(new com.cv.lufick.common.misc.x0());
            }
        }
        str = str2;
        LocalDatabase.I0().w1(str, jSONObject2.toString(), j10, j11);
        to.c.d().p(new com.cv.lufick.common.misc.x0());
    }

    public static void k(com.cv.lufick.common.model.p pVar, com.cv.lufick.common.model.w wVar, boolean z10) {
        j(pVar.B(), pVar.z(), wVar, z10);
    }

    public static void l(String str, com.cv.lufick.common.model.w wVar, boolean z10) {
        ContentValues c10 = c(new File(str), false);
        if (c10 != null) {
            j(c10.getAsLong("image_id").longValue(), c10.getAsLong("folder_id").longValue(), wVar, z10);
        }
    }

    public static void m(com.lowagie.text.pdf.q3 q3Var, com.lowagie.text.o oVar, com.lowagie.text.i iVar, float f10, com.cv.lufick.common.model.w wVar) {
        com.lowagie.text.pdf.w0 P = q3Var.P();
        try {
            float w02 = oVar.w0() / f10;
            com.lowagie.text.l a10 = com.lowagie.text.m.a("Times-Roman", 8.0f, 0, sj.a.f52501p);
            float f11 = g(oVar).x / wVar.f14012c;
            for (int i10 = 0; i10 < wVar.f14011b.size(); i10++) {
                String str = wVar.f14011b.get(i10);
                Rect rect = wVar.f14010a.get(i10);
                RectF rectF = new RectF(rect.left * w02, rect.top * w02, rect.right * w02, rect.bottom * w02);
                rectF.set(rectF.left * f11, rectF.top * f11, rectF.right * f11, rectF.bottom * f11);
                float min = Math.min(e(a10.b(), str, rectF.width()), f(a10.b(), str, rectF.height()));
                P.o();
                float width = rectF.width();
                rectF.height();
                P.E0(width);
                if (min > 0.0d) {
                    P.u0(a10.b(), min);
                    a10.p(min);
                } else {
                    P.u0(a10.b(), 1.0f);
                    a10.p(1.0f);
                }
                float m10 = a10.b().m(str, a10.k());
                float q10 = a10.b().q(str, a10.k());
                float height = rectF.height() - (m10 - q10);
                if (!c.d().f().d("SHOW_OCR_TEXT_OVER_PDF", false)) {
                    P.S0(3);
                }
                P.U(oVar.Y() + rectF.left, ((iVar.x().y() - (rectF.bottom + oVar.Z())) - q10) + height);
                P.r0(sj.a.f52499n);
                P.W0(str);
                P.F();
            }
            P.t();
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
    }

    public static boolean n(com.lowagie.text.pdf.q3 q3Var, com.lowagie.text.o oVar, com.lowagie.text.i iVar, String str, float f10) {
        String str2;
        w2 w2Var = new w2();
        ContentValues c10 = c(new File(str), false);
        if (c10 != null) {
            str2 = LocalDatabase.I0().T0(c10.getAsLong("image_id").longValue(), "image_ocr_json_text");
        } else {
            str2 = null;
        }
        com.cv.lufick.common.model.w i10 = i(str2);
        boolean z10 = true;
        if (i10.f14014e) {
            if (i10.a(oVar)) {
                i10 = w2Var.b(str);
            } else {
                z10 = false;
            }
        } else {
            i10 = w2Var.b(str);
        }
        if (i10 != null) {
            m(q3Var, oVar, iVar, f10, i10);
            return z10;
        }
        throw new DSException("Unable to do OCR", false);
    }

    public com.cv.lufick.common.model.w b(String str) {
        com.cv.lufick.common.model.w wVar = null;
        try {
            wVar = z3.d(str, COLUMN_OCR_MODE.SINGLE_COLUMN, OCREngine.GOOGLE);
            l(str, wVar, false);
            return wVar;
        } catch (Throwable th2) {
            o6.a.h(th2);
            return wVar;
        }
    }

    public static void a(long j10) {
    }
}
