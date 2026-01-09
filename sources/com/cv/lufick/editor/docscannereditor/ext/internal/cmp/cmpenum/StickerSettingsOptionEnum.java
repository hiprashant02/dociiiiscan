package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum;

import com.cv.docscanner.R;
import com.google.api.client.http.HttpMethods;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import hh.a;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum FLIP_V uses external variables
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
public final class StickerSettingsOptionEnum {
    private static final /* synthetic */ StickerSettingsOptionEnum[] $VALUES;
    public static final StickerSettingsOptionEnum BLEND_MODE;
    public static final StickerSettingsOptionEnum DARKEN;
    public static final StickerSettingsOptionEnum DELETE;
    public static final StickerSettingsOptionEnum FLIP_V;
    public static final StickerSettingsOptionEnum OPACITY;
    public static final StickerSettingsOptionEnum SHADOW;
    public static final StickerSettingsOptionEnum STRAIGHTEN;
    public static final StickerSettingsOptionEnum TO_FRONT;
    public final a icon;
    public final int name;
    public boolean seekbarMode;
    public static final StickerSettingsOptionEnum NONE = new StickerSettingsOptionEnum("NONE", 0, -1, null);
    public static final StickerSettingsOptionEnum ADD = new StickerSettingsOptionEnum("ADD", 1, R.string.add_new, CommunityMaterial.Icon3.cmd_plus_box);
    public static final StickerSettingsOptionEnum COLOR = new StickerSettingsOptionEnum("COLOR", 2, R.string.color, CommunityMaterial.Icon3.cmd_palette);
    public static final StickerSettingsOptionEnum COLOR_TINT = new StickerSettingsOptionEnum("COLOR_TINT", 3, R.string.tint, CommunityMaterial.Icon2.cmd_format_color_fill);
    public static final StickerSettingsOptionEnum FLIP_H = new StickerSettingsOptionEnum("FLIP_H", 4, R.string.flip_h, CommunityMaterial.Icon.cmd_compare);

    private static /* synthetic */ StickerSettingsOptionEnum[] $values() {
        return new StickerSettingsOptionEnum[]{NONE, ADD, COLOR, COLOR_TINT, FLIP_H, FLIP_V, STRAIGHTEN, TO_FRONT, DELETE, BLEND_MODE, OPACITY, SHADOW, DARKEN};
    }

    static {
        CommunityMaterial.Icon2 icon2 = CommunityMaterial.Icon2.cmd_flip_to_front;
        FLIP_V = new StickerSettingsOptionEnum("FLIP_V", 5, R.string.flip_v, icon2);
        STRAIGHTEN = new StickerSettingsOptionEnum("STRAIGHTEN", 6, R.string.straighten, CommunityMaterial.Icon3.cmd_ruler);
        TO_FRONT = new StickerSettingsOptionEnum("TO_FRONT", 7, R.string.to_front, icon2);
        DELETE = new StickerSettingsOptionEnum(HttpMethods.DELETE, 8, R.string.delete, CommunityMaterial.Icon.cmd_delete);
        BLEND_MODE = new StickerSettingsOptionEnum("BLEND_MODE", 9, R.string.blend_mode, CommunityMaterial.Icon2.cmd_folder_multiple_image, true);
        OPACITY = new StickerSettingsOptionEnum("OPACITY", 10, R.string.opacity, CommunityMaterial.Icon3.cmd_opacity, true);
        SHADOW = new StickerSettingsOptionEnum("SHADOW", 11, R.string.shadow, CommunityMaterial.Icon2.cmd_invert_colors, true);
        DARKEN = new StickerSettingsOptionEnum("DARKEN", 12, R.string.darken, CommunityMaterial.Icon3.cmd_theme_light_dark);
        $VALUES = $values();
    }

    private StickerSettingsOptionEnum(String str, int i10, int i11, a aVar) {
        this(str, i10, i11, aVar, false);
    }

    public static StickerSettingsOptionEnum valueOf(String str) {
        return (StickerSettingsOptionEnum) Enum.valueOf(StickerSettingsOptionEnum.class, str);
    }

    public static StickerSettingsOptionEnum[] values() {
        return (StickerSettingsOptionEnum[]) $VALUES.clone();
    }

    public a getIcon() {
        return this.icon;
    }

    public int getName() {
        return this.name;
    }

    private StickerSettingsOptionEnum(String str, int i10, int i11, a aVar, boolean z10) {
        this.name = i11;
        this.icon = aVar;
        this.seekbarMode = z10;
    }
}
