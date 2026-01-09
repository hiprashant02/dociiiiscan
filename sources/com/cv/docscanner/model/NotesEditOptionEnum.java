package com.cv.docscanner.model;

import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum STYLE uses external variables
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
public final class NotesEditOptionEnum {
    private static final /* synthetic */ NotesEditOptionEnum[] $VALUES;
    public static final NotesEditOptionEnum ALIGN;
    public static final NotesEditOptionEnum ALIGN_CENTER;
    public static final NotesEditOptionEnum ALIGN_LEFT;
    public static final NotesEditOptionEnum ALIGN_RIGHT;
    public static final NotesEditOptionEnum BOLD;
    public static final NotesEditOptionEnum BULLETS;
    public static final NotesEditOptionEnum CheckBox;
    public static final NotesEditOptionEnum DECREASE_INDENT;
    public static final NotesEditOptionEnum FONT_COLOR;
    public static final NotesEditOptionEnum HEADING1;
    public static final NotesEditOptionEnum HEADING2;
    public static final NotesEditOptionEnum HEADING3;
    public static final NotesEditOptionEnum HEADING4;
    public static final NotesEditOptionEnum HEADING5;
    public static final NotesEditOptionEnum HEADING6;
    public static final NotesEditOptionEnum INCREASE_INDENT;
    public static final NotesEditOptionEnum ITALIC;
    public static final NotesEditOptionEnum NUMBERING;
    public static final NotesEditOptionEnum STRIKETHROUGH;
    public static final NotesEditOptionEnum STYLE;
    public static final NotesEditOptionEnum SUBSCRIPT;
    public static final NotesEditOptionEnum SUPERSCRIPT;
    public static final NotesEditOptionEnum TEXT_TYPE;
    public static final NotesEditOptionEnum UNDERLINE;
    hh.a icon;
    int name;
    public static final NotesEditOptionEnum UNDO = new NotesEditOptionEnum("UNDO", 0, R.string.undo, CommunityMaterial.Icon3.cmd_undo);
    public static final NotesEditOptionEnum REDO = new NotesEditOptionEnum("REDO", 1, R.string.redo, CommunityMaterial.Icon3.cmd_redo);

    private static /* synthetic */ NotesEditOptionEnum[] $values() {
        return new NotesEditOptionEnum[]{UNDO, REDO, STYLE, BOLD, ITALIC, UNDERLINE, FONT_COLOR, SUBSCRIPT, SUPERSCRIPT, STRIKETHROUGH, TEXT_TYPE, HEADING1, HEADING2, HEADING3, HEADING4, HEADING5, HEADING6, INCREASE_INDENT, DECREASE_INDENT, ALIGN, ALIGN_LEFT, ALIGN_CENTER, ALIGN_RIGHT, BULLETS, NUMBERING, CheckBox};
    }

    static {
        CommunityMaterial.Icon2 icon2 = CommunityMaterial.Icon2.cmd_format_color_text;
        STYLE = new NotesEditOptionEnum("STYLE", 2, R.string.text_style, icon2);
        BOLD = new NotesEditOptionEnum("BOLD", 3, R.string.bold, CommunityMaterial.Icon2.cmd_format_bold);
        ITALIC = new NotesEditOptionEnum("ITALIC", 4, R.string.italic, CommunityMaterial.Icon2.cmd_format_italic);
        UNDERLINE = new NotesEditOptionEnum("UNDERLINE", 5, R.string.underline, CommunityMaterial.Icon2.cmd_format_underline);
        FONT_COLOR = new NotesEditOptionEnum("FONT_COLOR", 6, R.string.font_color, icon2);
        SUBSCRIPT = new NotesEditOptionEnum("SUBSCRIPT", 7, R.string.subscript, CommunityMaterial.Icon2.cmd_format_subscript);
        SUPERSCRIPT = new NotesEditOptionEnum("SUPERSCRIPT", 8, R.string.superscript, CommunityMaterial.Icon2.cmd_format_superscript);
        STRIKETHROUGH = new NotesEditOptionEnum("STRIKETHROUGH", 9, R.string.strikethrough, CommunityMaterial.Icon2.cmd_format_strikethrough);
        TEXT_TYPE = new NotesEditOptionEnum("TEXT_TYPE", 10, R.string.type, CommunityMaterial.Icon2.cmd_format_size);
        HEADING1 = new NotesEditOptionEnum("HEADING1", 11, R.string.heading1, CommunityMaterial.Icon2.cmd_format_header_1);
        HEADING2 = new NotesEditOptionEnum("HEADING2", 12, R.string.heading2, CommunityMaterial.Icon2.cmd_format_header_2);
        HEADING3 = new NotesEditOptionEnum("HEADING3", 13, R.string.heading3, CommunityMaterial.Icon2.cmd_format_header_3);
        HEADING4 = new NotesEditOptionEnum("HEADING4", 14, R.string.heading4, CommunityMaterial.Icon2.cmd_format_header_4);
        HEADING5 = new NotesEditOptionEnum("HEADING5", 15, R.string.heading5, CommunityMaterial.Icon2.cmd_format_header_5);
        HEADING6 = new NotesEditOptionEnum("HEADING6", 16, R.string.heading6, CommunityMaterial.Icon2.cmd_format_header_6);
        INCREASE_INDENT = new NotesEditOptionEnum("INCREASE_INDENT", 17, R.string.increase_indent, CommunityMaterial.Icon2.cmd_format_indent_increase);
        DECREASE_INDENT = new NotesEditOptionEnum("DECREASE_INDENT", 18, R.string.decrease_indent, CommunityMaterial.Icon2.cmd_format_indent_decrease);
        CommunityMaterial.Icon2 icon22 = CommunityMaterial.Icon2.cmd_format_align_center;
        ALIGN = new NotesEditOptionEnum("ALIGN", 19, R.string.align, icon22);
        ALIGN_LEFT = new NotesEditOptionEnum("ALIGN_LEFT", 20, R.string.align_left, CommunityMaterial.Icon2.cmd_format_align_left);
        ALIGN_CENTER = new NotesEditOptionEnum("ALIGN_CENTER", 21, R.string.center, icon22);
        ALIGN_RIGHT = new NotesEditOptionEnum("ALIGN_RIGHT", 22, R.string.align_right, CommunityMaterial.Icon2.cmd_format_align_right);
        BULLETS = new NotesEditOptionEnum("BULLETS", 23, R.string.bullets, CommunityMaterial.Icon2.cmd_format_list_bulleted);
        NUMBERING = new NotesEditOptionEnum("NUMBERING", 24, R.string.numbering, CommunityMaterial.Icon2.cmd_format_list_numbered);
        CheckBox = new NotesEditOptionEnum("CheckBox", 25, R.string.checkbox, CommunityMaterial.Icon.cmd_checkbox_marked);
        $VALUES = $values();
    }

    private NotesEditOptionEnum(String str, int i10, int i11, hh.a aVar) {
        this.name = i11;
        this.icon = aVar;
    }

    public static NotesEditOptionEnum valueOf(String str) {
        return (NotesEditOptionEnum) Enum.valueOf(NotesEditOptionEnum.class, str);
    }

    public static NotesEditOptionEnum[] values() {
        return (NotesEditOptionEnum[]) $VALUES.clone();
    }

    public hh.a getIcon() {
        return this.icon;
    }

    public String getName() {
        return q3.e(this.name);
    }
}
