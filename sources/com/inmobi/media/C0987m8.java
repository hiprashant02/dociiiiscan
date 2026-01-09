package com.inmobi.media;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
/* renamed from: com.inmobi.media.m8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public class C0987m8 extends E7 {

    /* renamed from: l  reason: collision with root package name */
    public int f22714l;

    /* renamed from: m  reason: collision with root package name */
    public final byte f22715m;

    /* renamed from: n  reason: collision with root package name */
    public String f22716n;

    /* renamed from: o  reason: collision with root package name */
    public ArrayList f22717o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0987m8(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, String borderStrokeStyle, String borderCornerStyle, String borderColor, String backgroundColor, int i18, byte b10, String textColor, List textStyles, C1032p8 c1032p8) {
        super(i10, i11, i12, i13, i14, i15, i16, i17, "fill", borderStrokeStyle, borderCornerStyle, borderColor, backgroundColor, c1032p8);
        kotlin.jvm.internal.r.g(borderStrokeStyle, "borderStrokeStyle");
        kotlin.jvm.internal.r.g(borderCornerStyle, "borderCornerStyle");
        kotlin.jvm.internal.r.g(borderColor, "borderColor");
        kotlin.jvm.internal.r.g(backgroundColor, "backgroundColor");
        kotlin.jvm.internal.r.g(textColor, "textColor");
        kotlin.jvm.internal.r.g(textStyles, "textStyles");
        this.f22714l = i18;
        this.f22715m = b10;
        this.f22716n = textColor.length() == 0 ? "#ff000000" : textColor;
        int min = Math.min(textStyles.size(), 4);
        this.f22717o = new ArrayList();
        for (int i19 = 0; i19 < min; i19++) {
            this.f22717o.add(textStyles.get(i19));
        }
    }

    @Override // com.inmobi.media.E7
    public final String a() {
        String str = this.f21449j;
        Locale US = Locale.US;
        kotlin.jvm.internal.r.f(US, "US");
        String lowerCase = str.toLowerCase(US);
        kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }
}
