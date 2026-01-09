package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public abstract class FieldNamingPolicy implements c {
    private static final /* synthetic */ FieldNamingPolicy[] $VALUES;
    public static final FieldNamingPolicy IDENTITY;
    public static final FieldNamingPolicy LOWER_CASE_WITH_DASHES;
    public static final FieldNamingPolicy LOWER_CASE_WITH_DOTS;
    public static final FieldNamingPolicy LOWER_CASE_WITH_UNDERSCORES;
    public static final FieldNamingPolicy UPPER_CAMEL_CASE;
    public static final FieldNamingPolicy UPPER_CAMEL_CASE_WITH_SPACES;
    public static final FieldNamingPolicy UPPER_CASE_WITH_UNDERSCORES;

    /* renamed from: com.google.gson.FieldNamingPolicy$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass1 extends FieldNamingPolicy {
        AnonymousClass1(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.FieldNamingPolicy, com.google.gson.c
        public String translateName(Field field) {
            return field.getName();
        }
    }

    /* renamed from: com.google.gson.FieldNamingPolicy$2  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass2 extends FieldNamingPolicy {
        AnonymousClass2(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.FieldNamingPolicy, com.google.gson.c
        public String translateName(Field field) {
            return FieldNamingPolicy.upperCaseFirstLetter(field.getName());
        }
    }

    /* renamed from: com.google.gson.FieldNamingPolicy$3  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass3 extends FieldNamingPolicy {
        AnonymousClass3(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.FieldNamingPolicy, com.google.gson.c
        public String translateName(Field field) {
            return FieldNamingPolicy.upperCaseFirstLetter(FieldNamingPolicy.separateCamelCase(field.getName(), ' '));
        }
    }

    /* renamed from: com.google.gson.FieldNamingPolicy$4  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass4 extends FieldNamingPolicy {
        AnonymousClass4(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.FieldNamingPolicy, com.google.gson.c
        public String translateName(Field field) {
            return FieldNamingPolicy.separateCamelCase(field.getName(), '_').toUpperCase(Locale.ENGLISH);
        }
    }

    /* renamed from: com.google.gson.FieldNamingPolicy$5  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass5 extends FieldNamingPolicy {
        AnonymousClass5(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.FieldNamingPolicy, com.google.gson.c
        public String translateName(Field field) {
            return FieldNamingPolicy.separateCamelCase(field.getName(), '_').toLowerCase(Locale.ENGLISH);
        }
    }

    /* renamed from: com.google.gson.FieldNamingPolicy$6  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass6 extends FieldNamingPolicy {
        AnonymousClass6(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.FieldNamingPolicy, com.google.gson.c
        public String translateName(Field field) {
            return FieldNamingPolicy.separateCamelCase(field.getName(), '-').toLowerCase(Locale.ENGLISH);
        }
    }

    /* renamed from: com.google.gson.FieldNamingPolicy$7  reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass7 extends FieldNamingPolicy {
        AnonymousClass7(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.google.gson.FieldNamingPolicy, com.google.gson.c
        public String translateName(Field field) {
            return FieldNamingPolicy.separateCamelCase(field.getName(), '.').toLowerCase(Locale.ENGLISH);
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("IDENTITY", 0);
        IDENTITY = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2("UPPER_CAMEL_CASE", 1);
        UPPER_CAMEL_CASE = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3("UPPER_CAMEL_CASE_WITH_SPACES", 2);
        UPPER_CAMEL_CASE_WITH_SPACES = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4("UPPER_CASE_WITH_UNDERSCORES", 3);
        UPPER_CASE_WITH_UNDERSCORES = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5("LOWER_CASE_WITH_UNDERSCORES", 4);
        LOWER_CASE_WITH_UNDERSCORES = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6("LOWER_CASE_WITH_DASHES", 5);
        LOWER_CASE_WITH_DASHES = anonymousClass6;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7("LOWER_CASE_WITH_DOTS", 6);
        LOWER_CASE_WITH_DOTS = anonymousClass7;
        $VALUES = new FieldNamingPolicy[]{anonymousClass1, anonymousClass2, anonymousClass3, anonymousClass4, anonymousClass5, anonymousClass6, anonymousClass7};
    }

    private FieldNamingPolicy(String str, int i10) {
    }

    static String separateCamelCase(String str, char c10) {
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (Character.isUpperCase(charAt) && sb2.length() != 0) {
                sb2.append(c10);
            }
            sb2.append(charAt);
        }
        return sb2.toString();
    }

    static String upperCaseFirstLetter(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (Character.isLetter(charAt)) {
                if (Character.isUpperCase(charAt)) {
                    return str;
                }
                char upperCase = Character.toUpperCase(charAt);
                if (i10 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i10) + upperCase + str.substring(i10 + 1);
            }
        }
        return str;
    }

    public static FieldNamingPolicy valueOf(String str) {
        return (FieldNamingPolicy) Enum.valueOf(FieldNamingPolicy.class, str);
    }

    public static FieldNamingPolicy[] values() {
        return (FieldNamingPolicy[]) $VALUES.clone();
    }

    @Override // com.google.gson.c
    public abstract /* synthetic */ String translateName(Field field);

    /* synthetic */ FieldNamingPolicy(String str, int i10, AnonymousClass1 anonymousClass1) {
        this(str, i10);
    }
}
