package com.mikepenz.materialize.color;

import android.graphics.Color;
import com.mikepenz.materialize.R$color;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum SECONDARY_TEXT uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes2.dex */
public final class Material$Elements$Dark {
    private static final /* synthetic */ Material$Elements$Dark[] $VALUES;
    public static final Material$Elements$Dark DISABLED_TEXT;
    public static final Material$Elements$Dark DIVIDER;
    public static final Material$Elements$Dark HINT_TEXT;
    public static final Material$Elements$Dark ICON;
    public static final Material$Elements$Dark SECONDARY_ICON;
    public static final Material$Elements$Dark SECONDARY_TEXT;
    public static final Material$Elements$Dark TEXT;
    String color;
    int resource;

    static {
        Material$Elements$Dark material$Elements$Dark = new Material$Elements$Dark("ICON", 0, "#8AFFFFFF", R$color.md_dark_primary_icon);
        ICON = material$Elements$Dark;
        Material$Elements$Dark material$Elements$Dark2 = new Material$Elements$Dark("TEXT", 1, "#DEFFFFFF", R$color.md_dark_primary_text);
        TEXT = material$Elements$Dark2;
        int i10 = R$color.md_dark_secondary;
        Material$Elements$Dark material$Elements$Dark3 = new Material$Elements$Dark("SECONDARY_TEXT", 2, "#8AFFFFFF", i10);
        SECONDARY_TEXT = material$Elements$Dark3;
        Material$Elements$Dark material$Elements$Dark4 = new Material$Elements$Dark("SECONDARY_ICON", 3, "#8AFFFFFF", i10);
        SECONDARY_ICON = material$Elements$Dark4;
        int i11 = R$color.md_dark_disabled;
        Material$Elements$Dark material$Elements$Dark5 = new Material$Elements$Dark("DISABLED_TEXT", 4, "#42FFFFFF", i11);
        DISABLED_TEXT = material$Elements$Dark5;
        Material$Elements$Dark material$Elements$Dark6 = new Material$Elements$Dark("HINT_TEXT", 5, "#42FFFFFF", i11);
        HINT_TEXT = material$Elements$Dark6;
        Material$Elements$Dark material$Elements$Dark7 = new Material$Elements$Dark("DIVIDER", 6, "#1FFFFFFF", R$color.md_dark_dividers);
        DIVIDER = material$Elements$Dark7;
        $VALUES = new Material$Elements$Dark[]{material$Elements$Dark, material$Elements$Dark2, material$Elements$Dark3, material$Elements$Dark4, material$Elements$Dark5, material$Elements$Dark6, material$Elements$Dark7};
    }

    private Material$Elements$Dark(String str, int i10, String str2, int i11) {
        this.color = str2;
        this.resource = i11;
    }

    public static Material$Elements$Dark valueOf(String str) {
        return (Material$Elements$Dark) Enum.valueOf(Material$Elements$Dark.class, str);
    }

    public static Material$Elements$Dark[] values() {
        return (Material$Elements$Dark[]) $VALUES.clone();
    }

    public int getAsColor() {
        return Color.parseColor(this.color);
    }

    public int getAsResource() {
        return this.resource;
    }

    public String getAsString() {
        return this.color;
    }
}
