package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum;

import com.cv.docscanner.R;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import hh.a;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum DARK_BLACK_SIGNATURE uses external variables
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
public final class ColorSubMenuOptionEnum {
    private static final /* synthetic */ ColorSubMenuOptionEnum[] $VALUES;
    public static final ColorSubMenuOptionEnum ADD_NEW_COLOR_SIGNATURE;
    public static final ColorSubMenuOptionEnum DARK_BLACK_SIGNATURE;
    public static final ColorSubMenuOptionEnum DARK_BLUE_SIGNATURE;
    public static final ColorSubMenuOptionEnum LIGHT_BLACK_SIGNATURE;
    public static final ColorSubMenuOptionEnum LIGHT_BLUE_SIGNATURE;
    public static final ColorSubMenuOptionEnum LIGHT_GRAY_SIGNATURE;
    public static final ColorSubMenuOptionEnum LIGHT_SKY_BLUE_SIGNATURE;
    public static final ColorSubMenuOptionEnum ROYAL_BLUE_SIGNATURE;
    public final int color;
    public final a icon;

    private static /* synthetic */ ColorSubMenuOptionEnum[] $values() {
        return new ColorSubMenuOptionEnum[]{DARK_BLACK_SIGNATURE, DARK_BLUE_SIGNATURE, ROYAL_BLUE_SIGNATURE, LIGHT_BLUE_SIGNATURE, LIGHT_SKY_BLUE_SIGNATURE, LIGHT_BLACK_SIGNATURE, LIGHT_GRAY_SIGNATURE, ADD_NEW_COLOR_SIGNATURE};
    }

    static {
        CommunityMaterial.Icon icon = CommunityMaterial.Icon.cmd_circle;
        DARK_BLACK_SIGNATURE = new ColorSubMenuOptionEnum("DARK_BLACK_SIGNATURE", 0, icon, R.color.black);
        DARK_BLUE_SIGNATURE = new ColorSubMenuOptionEnum("DARK_BLUE_SIGNATURE", 1, icon, R.color.signature_dark_blue);
        ROYAL_BLUE_SIGNATURE = new ColorSubMenuOptionEnum("ROYAL_BLUE_SIGNATURE", 2, icon, R.color.penRoyalBlue);
        LIGHT_BLUE_SIGNATURE = new ColorSubMenuOptionEnum("LIGHT_BLUE_SIGNATURE", 3, icon, R.color.signature_light_blue);
        LIGHT_SKY_BLUE_SIGNATURE = new ColorSubMenuOptionEnum("LIGHT_SKY_BLUE_SIGNATURE", 4, icon, R.color.signature_sky_blue);
        LIGHT_BLACK_SIGNATURE = new ColorSubMenuOptionEnum("LIGHT_BLACK_SIGNATURE", 5, icon, R.color.black_25);
        LIGHT_GRAY_SIGNATURE = new ColorSubMenuOptionEnum("LIGHT_GRAY_SIGNATURE", 6, icon, R.color.signature_light_gray);
        ADD_NEW_COLOR_SIGNATURE = new ColorSubMenuOptionEnum("ADD_NEW_COLOR_SIGNATURE", 7, CommunityMaterial.Icon.cmd_eyedropper, 0);
        $VALUES = $values();
    }

    private ColorSubMenuOptionEnum(String str, int i10, a aVar, int i11) {
        this.icon = aVar;
        this.color = i11;
    }

    public static ColorSubMenuOptionEnum valueOf(String str) {
        return (ColorSubMenuOptionEnum) Enum.valueOf(ColorSubMenuOptionEnum.class, str);
    }

    public static ColorSubMenuOptionEnum[] values() {
        return (ColorSubMenuOptionEnum[]) $VALUES.clone();
    }

    public int getColor() {
        return this.color;
    }

    public a getIcon() {
        return this.icon;
    }
}
