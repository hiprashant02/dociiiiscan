package com.google.common.base;

import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.io.Serializable;
import java.util.Objects;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public abstract class CaseFormat {
    private final b wordBoundary;
    private final String wordSeparator;
    public static final CaseFormat LOWER_HYPHEN = new AnonymousClass1("LOWER_HYPHEN", 0, b.d('-'), CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
    public static final CaseFormat LOWER_UNDERSCORE = new AnonymousClass2("LOWER_UNDERSCORE", 1, b.d('_'), "_");
    public static final CaseFormat LOWER_CAMEL = new AnonymousClass3("LOWER_CAMEL", 2, b.b('A', 'Z'), "");
    public static final CaseFormat UPPER_CAMEL = new AnonymousClass4("UPPER_CAMEL", 3, b.b('A', 'Z'), "");
    public static final CaseFormat UPPER_UNDERSCORE = new AnonymousClass5("UPPER_UNDERSCORE", 4, b.d('_'), "_");
    private static final /* synthetic */ CaseFormat[] $VALUES = $values();

    /* renamed from: com.google.common.base.CaseFormat$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass1 extends CaseFormat {
        AnonymousClass1(String str, int i10, b bVar, String str2) {
            super(str, i10, bVar, str2, null);
        }

        @Override // com.google.common.base.CaseFormat
        String convert(CaseFormat caseFormat, String str) {
            if (caseFormat == CaseFormat.LOWER_UNDERSCORE) {
                return str.replace('-', '_');
            }
            if (caseFormat == CaseFormat.UPPER_UNDERSCORE) {
                return com.google.common.base.a.e(str.replace('-', '_'));
            }
            return super.convert(caseFormat, str);
        }

        @Override // com.google.common.base.CaseFormat
        String normalizeWord(String str) {
            return com.google.common.base.a.c(str);
        }
    }

    /* renamed from: com.google.common.base.CaseFormat$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass2 extends CaseFormat {
        AnonymousClass2(String str, int i10, b bVar, String str2) {
            super(str, i10, bVar, str2, null);
        }

        @Override // com.google.common.base.CaseFormat
        String convert(CaseFormat caseFormat, String str) {
            if (caseFormat == CaseFormat.LOWER_HYPHEN) {
                return str.replace('_', '-');
            }
            if (caseFormat == CaseFormat.UPPER_UNDERSCORE) {
                return com.google.common.base.a.e(str);
            }
            return super.convert(caseFormat, str);
        }

        @Override // com.google.common.base.CaseFormat
        String normalizeWord(String str) {
            return com.google.common.base.a.c(str);
        }
    }

    /* renamed from: com.google.common.base.CaseFormat$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass3 extends CaseFormat {
        AnonymousClass3(String str, int i10, b bVar, String str2) {
            super(str, i10, bVar, str2, null);
        }

        @Override // com.google.common.base.CaseFormat
        String normalizeFirstWord(String str) {
            return com.google.common.base.a.c(str);
        }

        @Override // com.google.common.base.CaseFormat
        String normalizeWord(String str) {
            return CaseFormat.firstCharOnlyToUpper(str);
        }
    }

    /* renamed from: com.google.common.base.CaseFormat$4  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass4 extends CaseFormat {
        AnonymousClass4(String str, int i10, b bVar, String str2) {
            super(str, i10, bVar, str2, null);
        }

        @Override // com.google.common.base.CaseFormat
        String normalizeWord(String str) {
            return CaseFormat.firstCharOnlyToUpper(str);
        }
    }

    /* renamed from: com.google.common.base.CaseFormat$5  reason: invalid class name */
    /* loaded from: classes3.dex */
    enum AnonymousClass5 extends CaseFormat {
        AnonymousClass5(String str, int i10, b bVar, String str2) {
            super(str, i10, bVar, str2, null);
        }

        @Override // com.google.common.base.CaseFormat
        String convert(CaseFormat caseFormat, String str) {
            if (caseFormat == CaseFormat.LOWER_HYPHEN) {
                return com.google.common.base.a.c(str.replace('_', '-'));
            }
            if (caseFormat == CaseFormat.LOWER_UNDERSCORE) {
                return com.google.common.base.a.c(str);
            }
            return super.convert(caseFormat, str);
        }

        @Override // com.google.common.base.CaseFormat
        String normalizeWord(String str) {
            return com.google.common.base.a.e(str);
        }
    }

    /* loaded from: classes3.dex */
    private static final class a extends d<String, String> implements Serializable {

        /* renamed from: b  reason: collision with root package name */
        private final CaseFormat f18152b;

        /* renamed from: c  reason: collision with root package name */
        private final CaseFormat f18153c;

        a(CaseFormat caseFormat, CaseFormat caseFormat2) {
            this.f18152b = (CaseFormat) o.n(caseFormat);
            this.f18153c = (CaseFormat) o.n(caseFormat2);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.base.d
        /* renamed from: e */
        public String c(String str) {
            return this.f18152b.to(this.f18153c, str);
        }

        @Override // com.google.common.base.g
        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!this.f18152b.equals(aVar.f18152b) || !this.f18153c.equals(aVar.f18153c)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return this.f18152b.hashCode() ^ this.f18153c.hashCode();
        }

        public String toString() {
            return this.f18152b + ".converterTo(" + this.f18153c + ")";
        }
    }

    private static /* synthetic */ CaseFormat[] $values() {
        return new CaseFormat[]{LOWER_HYPHEN, LOWER_UNDERSCORE, LOWER_CAMEL, UPPER_CAMEL, UPPER_UNDERSCORE};
    }

    /* synthetic */ CaseFormat(String str, int i10, b bVar, String str2, AnonymousClass1 anonymousClass1) {
        this(str, i10, bVar, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String firstCharOnlyToUpper(String str) {
        if (!str.isEmpty()) {
            return com.google.common.base.a.d(str.charAt(0)) + com.google.common.base.a.c(str.substring(1));
        }
        return str;
    }

    public static CaseFormat valueOf(String str) {
        return (CaseFormat) Enum.valueOf(CaseFormat.class, str);
    }

    public static CaseFormat[] values() {
        return (CaseFormat[]) $VALUES.clone();
    }

    String convert(CaseFormat caseFormat, String str) {
        StringBuilder sb2 = null;
        int i10 = 0;
        int i11 = -1;
        while (true) {
            i11 = this.wordBoundary.c(str, i11 + 1);
            if (i11 == -1) {
                break;
            }
            if (i10 == 0) {
                sb2 = new StringBuilder(str.length() + (caseFormat.wordSeparator.length() * 4));
                sb2.append(caseFormat.normalizeFirstWord(str.substring(i10, i11)));
            } else {
                Objects.requireNonNull(sb2);
                sb2.append(caseFormat.normalizeWord(str.substring(i10, i11)));
            }
            sb2.append(caseFormat.wordSeparator);
            i10 = this.wordSeparator.length() + i11;
        }
        if (i10 == 0) {
            return caseFormat.normalizeFirstWord(str);
        }
        Objects.requireNonNull(sb2);
        sb2.append(caseFormat.normalizeWord(str.substring(i10)));
        return sb2.toString();
    }

    public d<String, String> converterTo(CaseFormat caseFormat) {
        return new a(this, caseFormat);
    }

    String normalizeFirstWord(String str) {
        return normalizeWord(str);
    }

    abstract String normalizeWord(String str);

    public final String to(CaseFormat caseFormat, String str) {
        o.n(caseFormat);
        o.n(str);
        if (caseFormat != this) {
            return convert(caseFormat, str);
        }
        return str;
    }

    private CaseFormat(String str, int i10, b bVar, String str2) {
        this.wordBoundary = bVar;
        this.wordSeparator = str2;
    }
}
