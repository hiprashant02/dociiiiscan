package com.cv.docscanner;

import com.cv.lufick.common.helper.q3;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum SAVE_PNG uses external variables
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
/* loaded from: classes.dex */
public final class SignatureEditOptionEnum {
    private static final /* synthetic */ SignatureEditOptionEnum[] $VALUES;
    public static final SignatureEditOptionEnum SAVE_JPEG;
    public static final SignatureEditOptionEnum SAVE_PNG;
    public static final SignatureEditOptionEnum SHARE_JPG;
    public static final SignatureEditOptionEnum SHARE_PNG;
    hh.a icon;
    int name;
    public static final SignatureEditOptionEnum ROTATE = new SignatureEditOptionEnum("ROTATE", 0, R.string.rotate, CommunityMaterial.Icon3.cmd_rotate_right);
    public static final SignatureEditOptionEnum COLOR = new SignatureEditOptionEnum("COLOR", 1, R.string.color, CommunityMaterial.Icon3.cmd_palette);
    public static final SignatureEditOptionEnum RESIZE = new SignatureEditOptionEnum("RESIZE", 2, R.string.resize, CommunityMaterial.Icon.cmd_arrow_expand_all);
    public static final SignatureEditOptionEnum DARKEN = new SignatureEditOptionEnum("DARKEN", 3, R.string.darken, CommunityMaterial.Icon3.cmd_theme_light_dark);

    private static /* synthetic */ SignatureEditOptionEnum[] $values() {
        return new SignatureEditOptionEnum[]{ROTATE, COLOR, RESIZE, DARKEN, SAVE_PNG, SAVE_JPEG, SHARE_PNG, SHARE_JPG};
    }

    static {
        CommunityMaterial.Icon2 icon2 = CommunityMaterial.Icon2.cmd_image_outline;
        SAVE_PNG = new SignatureEditOptionEnum("SAVE_PNG", 4, R.string.save_transparent_png_file, icon2);
        CommunityMaterial.Icon2 icon22 = CommunityMaterial.Icon2.cmd_image;
        SAVE_JPEG = new SignatureEditOptionEnum("SAVE_JPEG", 5, R.string.save_with_backgroung, icon22);
        SHARE_PNG = new SignatureEditOptionEnum("SHARE_PNG", 6, R.string.share_transparent_png_file, icon2);
        SHARE_JPG = new SignatureEditOptionEnum("SHARE_JPG", 7, R.string.share_jpg_with_background, icon22);
        $VALUES = $values();
    }

    private SignatureEditOptionEnum(String str, int i10, int i11, hh.a aVar) {
        this.name = i11;
        this.icon = aVar;
    }

    public static SignatureEditOptionEnum valueOf(String str) {
        return (SignatureEditOptionEnum) Enum.valueOf(SignatureEditOptionEnum.class, str);
    }

    public static SignatureEditOptionEnum[] values() {
        return (SignatureEditOptionEnum[]) $VALUES.clone();
    }

    public hh.a getIcon() {
        return this.icon;
    }

    public String getName() {
        return q3.e(this.name);
    }
}
