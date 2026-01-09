package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm;

import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import hh.a;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum ORIGINAL uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:368)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:333)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:318)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:289)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes2.dex */
public final class ColorOptionEnum {
    private static final /* synthetic */ ColorOptionEnum[] $VALUES;
    public static final ColorOptionEnum BW_OPEN_CV_FILTER;
    public static final ColorOptionEnum COLOR_OPEN_CV_FILTER;
    public static final ColorOptionEnum NATIVE_BW_FILTER;
    public static final ColorOptionEnum NATIVE_COLOR_BRIGHTNESS_FILTER;
    public static final ColorOptionEnum NATIVE_COLOR_FILTER;
    public static final ColorOptionEnum NEW_BLACK_AND_WHITE;
    public static final ColorOptionEnum ORIGINAL;
    public static final ColorOptionEnum SIMPLE_COLOR_FILTER;
    public static final ColorOptionEnum TEST_OPEN_CV_FILTER;
    private final float defaultIntensity;
    private float defaultIntensity2;
    private float defaultIntensity3;
    private float glslIntensity1;
    private float glslIntensity2;
    private float glslIntensity3;
    public final a icon;
    boolean isBitmapFilter;
    public final int name;
    public static final ColorOptionEnum BW = new ColorOptionEnum("BW", 0, R.string.black_white, CommunityMaterial.Icon2.cmd_image_filter_black_white, 8.0f);
    public static final ColorOptionEnum BW1 = new ColorOptionEnum("BW1", 1, R.string.black_white_three, CommunityMaterial.Icon.cmd_bowling, 3.0f);
    public static final ColorOptionEnum BW2 = new ColorOptionEnum("BW2", 2, R.string.black_white_two, CommunityMaterial.Icon.cmd_creation, 4.5f);
    public static final ColorOptionEnum COLOR1 = new ColorOptionEnum("COLOR1", 3, R.string.color, CommunityMaterial.Icon2.cmd_flower, 6.0f);
    public static final ColorOptionEnum GRAY = new ColorOptionEnum("GRAY", 4, R.string.gray, CommunityMaterial.Icon2.cmd_gradient, 1.0f);

    private static /* synthetic */ ColorOptionEnum[] $values() {
        return new ColorOptionEnum[]{BW, BW1, BW2, COLOR1, GRAY, ORIGINAL, BW_OPEN_CV_FILTER, COLOR_OPEN_CV_FILTER, TEST_OPEN_CV_FILTER, NATIVE_COLOR_BRIGHTNESS_FILTER, NATIVE_COLOR_FILTER, NATIVE_BW_FILTER, SIMPLE_COLOR_FILTER, NEW_BLACK_AND_WHITE};
    }

    static {
        CommunityMaterial.Icon2 icon2 = CommunityMaterial.Icon2.cmd_image;
        ORIGINAL = new ColorOptionEnum("ORIGINAL", 5, R.string.original, icon2, 0.0f);
        BW_OPEN_CV_FILTER = new ColorOptionEnum("BW_OPEN_CV_FILTER", 6, R.string.ocv_bw, icon2, 10.15f, true);
        COLOR_OPEN_CV_FILTER = new ColorOptionEnum("COLOR_OPEN_CV_FILTER", 7, R.string.ocv_color, icon2, 10.15f, true);
        TEST_OPEN_CV_FILTER = new ColorOptionEnum("TEST_OPEN_CV_FILTER", 8, R.string.ocv_test, icon2, 10.15f, true);
        NATIVE_COLOR_BRIGHTNESS_FILTER = new ColorOptionEnum("NATIVE_COLOR_BRIGHTNESS_FILTER", 9, R.string.vibrant, icon2, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f, 0.5f, true);
        NATIVE_COLOR_FILTER = new ColorOptionEnum("NATIVE_COLOR_FILTER", 10, R.string.soft_tune, icon2, 0.6f, 10.0f, 0.0f, true);
        NATIVE_BW_FILTER = new ColorOptionEnum("NATIVE_BW_FILTER", 11, R.string.native_bw_filter, icon2, 0.6f, 20.0f, 230.0f, true);
        SIMPLE_COLOR_FILTER = new ColorOptionEnum("SIMPLE_COLOR_FILTER", 12, R.string.color_pop, icon2, 0.1f, 1.0f, 0.0f, false);
        NEW_BLACK_AND_WHITE = new ColorOptionEnum("NEW_BLACK_AND_WHITE", 13, R.string.sharp_black, icon2, 0.1f, 1.0f, 0.0f, true);
        $VALUES = $values();
    }

    private ColorOptionEnum(String str, int i10, int i11, a aVar, float f10) {
        this.name = i11;
        this.icon = aVar;
        this.defaultIntensity = f10;
        this.isBitmapFilter = false;
        this.defaultIntensity2 = 0.0f;
    }

    public static ColorOptionEnum getDefault() {
        return NATIVE_COLOR_BRIGHTNESS_FILTER;
    }

    public static ColorOptionEnum valueOf(String str) {
        return (ColorOptionEnum) Enum.valueOf(ColorOptionEnum.class, str);
    }

    public static ColorOptionEnum[] values() {
        return (ColorOptionEnum[]) $VALUES.clone();
    }

    public float getDefaultIntensity() {
        return this.defaultIntensity;
    }

    public float getDefaultIntensity2() {
        return this.defaultIntensity2;
    }

    public float getDefaultIntensity3() {
        return this.defaultIntensity3;
    }

    public float getGlslIntensity1() {
        return this.glslIntensity1;
    }

    public float getGlslIntensity2() {
        return this.glslIntensity2;
    }

    public float getGlslIntensity3() {
        return this.glslIntensity3;
    }

    public a getIcon() {
        return this.icon;
    }

    public String getName() {
        return q3.e(this.name);
    }

    public boolean isBitmapFilter() {
        return this.isBitmapFilter;
    }

    @Override // java.lang.Enum
    public String toString() {
        return getName();
    }

    private ColorOptionEnum(String str, int i10, int i11, a aVar, float f10, boolean z10) {
        this(str, i10, i11, aVar, f10);
        this.isBitmapFilter = z10;
    }

    private ColorOptionEnum(String str, int i10, int i11, a aVar, float f10, float f11, float f12, boolean z10) {
        this(str, i10, i11, aVar, f10, z10);
        this.defaultIntensity2 = f11;
        this.defaultIntensity3 = f12;
    }

    private ColorOptionEnum(String str, int i10, int i11, a aVar, float f10, float f11, float f12, float f13, float f14, float f15, boolean z10) {
        this.name = i11;
        this.icon = aVar;
        this.defaultIntensity = f10;
        this.defaultIntensity2 = f11;
        this.defaultIntensity3 = f12;
        this.glslIntensity1 = f13;
        this.glslIntensity2 = f14;
        this.glslIntensity3 = f15;
        this.isBitmapFilter = z10;
    }
}
