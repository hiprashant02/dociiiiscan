package com.cv.lufick.common.misc;

import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum MEDIUM_Q uses external variables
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
public final class ExportModeEnum {
    private static final /* synthetic */ ExportModeEnum[] $VALUES;
    public static final ExportModeEnum CUSTOM_Q;
    public static final ExportModeEnum HIGH_Q;
    public static final ExportModeEnum LOW_Q;
    public static final ExportModeEnum MEDIUM_Q;
    public static final ExportModeEnum ULTRA_Q;
    ExportModeEnum lowerQ;
    private int name;

    private static /* synthetic */ ExportModeEnum[] $values() {
        return new ExportModeEnum[]{LOW_Q, MEDIUM_Q, HIGH_Q, ULTRA_Q, CUSTOM_Q};
    }

    static {
        ExportModeEnum exportModeEnum = new ExportModeEnum("LOW_Q", 0, null, R.string.low_quality);
        LOW_Q = exportModeEnum;
        ExportModeEnum exportModeEnum2 = new ExportModeEnum("MEDIUM_Q", 1, exportModeEnum, R.string.medium_quality);
        MEDIUM_Q = exportModeEnum2;
        ExportModeEnum exportModeEnum3 = new ExportModeEnum("HIGH_Q", 2, exportModeEnum2, R.string.high_quality);
        HIGH_Q = exportModeEnum3;
        ULTRA_Q = new ExportModeEnum("ULTRA_Q", 3, exportModeEnum3, R.string.ultra_quality);
        CUSTOM_Q = new ExportModeEnum("CUSTOM_Q", 4, exportModeEnum2, R.string.custom_quality);
        $VALUES = $values();
    }

    private ExportModeEnum(String str, int i10, ExportModeEnum exportModeEnum, int i11) {
        this.lowerQ = exportModeEnum;
        this.name = i11;
    }

    public static ExportModeEnum getDefault() {
        return HIGH_Q;
    }

    public static ExportModeEnum valueOf(String str) {
        return (ExportModeEnum) Enum.valueOf(ExportModeEnum.class, str);
    }

    public static ExportModeEnum[] values() {
        return (ExportModeEnum[]) $VALUES.clone();
    }

    public ExportModeEnum getLowerQuality() {
        return this.lowerQ;
    }

    public String getName() {
        return q3.e(this.name);
    }

    @Override // java.lang.Enum
    public String toString() {
        return getName();
    }
}
