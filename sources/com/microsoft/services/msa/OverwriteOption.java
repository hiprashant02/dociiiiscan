package com.microsoft.services.msa;

import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public abstract class OverwriteOption {
    private static final /* synthetic */ OverwriteOption[] $VALUES;
    public static final OverwriteOption DoNotOverwrite;
    public static final OverwriteOption Overwrite;
    public static final OverwriteOption Rename;

    /* renamed from: com.microsoft.services.msa.OverwriteOption$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass1 extends OverwriteOption {
        AnonymousClass1(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.microsoft.services.msa.OverwriteOption
        protected String overwriteQueryParamValue() {
            return "true";
        }
    }

    /* renamed from: com.microsoft.services.msa.OverwriteOption$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass2 extends OverwriteOption {
        AnonymousClass2(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.microsoft.services.msa.OverwriteOption
        protected String overwriteQueryParamValue() {
            return TelemetryEventStrings.Value.FALSE;
        }
    }

    /* renamed from: com.microsoft.services.msa.OverwriteOption$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass3 extends OverwriteOption {
        AnonymousClass3(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.microsoft.services.msa.OverwriteOption
        protected String overwriteQueryParamValue() {
            return "choosenewname";
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("Overwrite", 0);
        Overwrite = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2("DoNotOverwrite", 1);
        DoNotOverwrite = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3("Rename", 2);
        Rename = anonymousClass3;
        $VALUES = new OverwriteOption[]{anonymousClass1, anonymousClass2, anonymousClass3};
    }

    private OverwriteOption(String str, int i10) {
    }

    public static OverwriteOption valueOf(String str) {
        return (OverwriteOption) Enum.valueOf(OverwriteOption.class, str);
    }

    public static OverwriteOption[] values() {
        return (OverwriteOption[]) $VALUES.clone();
    }

    void appendQueryParameterOnTo(q qVar) {
        overwriteQueryParamValue();
        throw null;
    }

    protected abstract String overwriteQueryParamValue();

    /* synthetic */ OverwriteOption(String str, int i10, AnonymousClass1 anonymousClass1) {
        this(str, i10);
    }
}
