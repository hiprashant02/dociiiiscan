package com.inmobi.sdk;

import android.content.Context;
import android.location.Location;
import android.os.SystemClock;
import com.inmobi.media.AbstractC0839ca;
import com.inmobi.media.AbstractC0850d6;
import com.inmobi.media.AbstractC0886fc;
import com.inmobi.media.AbstractC0926i7;
import com.inmobi.media.AbstractC0940j6;
import com.inmobi.media.AbstractC0999n5;
import com.inmobi.media.C0809aa;
import com.inmobi.media.C0865e6;
import com.inmobi.media.C0931ic;
import com.inmobi.media.C1084t4;
import com.inmobi.media.E3;
import com.inmobi.media.EnumC0991mc;
import com.inmobi.media.Fc;
import com.inmobi.media.I6;
import com.inmobi.media.Jc;
import com.inmobi.media.Kb;
import com.inmobi.media.P9;
import com.inmobi.media.RunnableC1014o5;
import com.inmobi.media.Tc;
import com.inmobi.media.Zb;
import com.inmobi.sdk.InMobiSdk;
import com.inmobi.sdk.SdkInitializationListener;
import com.inmobi.unifiedId.InMobiUnifiedIdService;
import dk.b;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.r;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class InMobiSdk {
    public static final String IM_GDPR_CONSENT_AVAILABLE = "gdpr_consent_available";
    public static final String IM_GDPR_CONSENT_GDPR_APPLIES = "gdpr";
    public static final String IM_GDPR_CONSENT_IAB = "gdpr_consent";
    public static final InMobiSdk INSTANCE = new InMobiSdk();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes4.dex */
    public static final class AgeGroup {
        private static final /* synthetic */ dk.a $ENTRIES;
        private static final /* synthetic */ AgeGroup[] $VALUES;
        private final String value;
        public static final AgeGroup BELOW_18 = new AgeGroup("BELOW_18", 0, "below18");
        public static final AgeGroup BETWEEN_18_AND_24 = new AgeGroup("BETWEEN_18_AND_24", 1, "between18and24");
        public static final AgeGroup BETWEEN_25_AND_29 = new AgeGroup("BETWEEN_25_AND_29", 2, "between25and29");
        public static final AgeGroup BETWEEN_30_AND_34 = new AgeGroup("BETWEEN_30_AND_34", 3, "between30and34");
        public static final AgeGroup BETWEEN_35_AND_44 = new AgeGroup("BETWEEN_35_AND_44", 4, "between35and44");
        public static final AgeGroup BETWEEN_45_AND_54 = new AgeGroup("BETWEEN_45_AND_54", 5, "between45and54");
        public static final AgeGroup BETWEEN_55_AND_65 = new AgeGroup("BETWEEN_55_AND_65", 6, "between55and65");
        public static final AgeGroup ABOVE_65 = new AgeGroup("ABOVE_65", 7, "above65");

        private static final /* synthetic */ AgeGroup[] $values() {
            return new AgeGroup[]{BELOW_18, BETWEEN_18_AND_24, BETWEEN_25_AND_29, BETWEEN_30_AND_34, BETWEEN_35_AND_44, BETWEEN_45_AND_54, BETWEEN_55_AND_65, ABOVE_65};
        }

        static {
            AgeGroup[] $values = $values();
            $VALUES = $values;
            $ENTRIES = b.a($values);
        }

        private AgeGroup(String str, int i10, String str2) {
            this.value = str2;
        }

        public static dk.a<AgeGroup> getEntries() {
            return $ENTRIES;
        }

        public static AgeGroup valueOf(String str) {
            return (AgeGroup) Enum.valueOf(AgeGroup.class, str);
        }

        public static AgeGroup[] values() {
            return (AgeGroup[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes4.dex */
    public static final class Education {
        private static final /* synthetic */ dk.a $ENTRIES;
        private static final /* synthetic */ Education[] $VALUES;
        private final String value;
        public static final Education HIGH_SCHOOL_OR_LESS = new Education("HIGH_SCHOOL_OR_LESS", 0, "highschoolorless");
        public static final Education COLLEGE_OR_GRADUATE = new Education("COLLEGE_OR_GRADUATE", 1, "collegeorgraduate");
        public static final Education POST_GRADUATE_OR_ABOVE = new Education("POST_GRADUATE_OR_ABOVE", 2, "postgraduateorabove");

        private static final /* synthetic */ Education[] $values() {
            return new Education[]{HIGH_SCHOOL_OR_LESS, COLLEGE_OR_GRADUATE, POST_GRADUATE_OR_ABOVE};
        }

        static {
            Education[] $values = $values();
            $VALUES = $values;
            $ENTRIES = b.a($values);
        }

        private Education(String str, int i10, String str2) {
            this.value = str2;
        }

        public static dk.a<Education> getEntries() {
            return $ENTRIES;
        }

        public static Education valueOf(String str) {
            return (Education) Enum.valueOf(Education.class, str);
        }

        public static Education[] values() {
            return (Education[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes4.dex */
    public static final class Gender {
        private static final /* synthetic */ dk.a $ENTRIES;
        private static final /* synthetic */ Gender[] $VALUES;
        public static final Gender FEMALE = new Gender("FEMALE", 0, "f");
        public static final Gender MALE = new Gender("MALE", 1, "m");
        private final String value;

        private static final /* synthetic */ Gender[] $values() {
            return new Gender[]{FEMALE, MALE};
        }

        static {
            Gender[] $values = $values();
            $VALUES = $values;
            $ENTRIES = b.a($values);
        }

        private Gender(String str, int i10, String str2) {
            this.value = str2;
        }

        public static dk.a<Gender> getEntries() {
            return $ENTRIES;
        }

        public static Gender valueOf(String str) {
            return (Gender) Enum.valueOf(Gender.class, str);
        }

        public static Gender[] values() {
            return (Gender[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.value;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes4.dex */
    public static final class LogLevel {
        private static final /* synthetic */ dk.a $ENTRIES;
        private static final /* synthetic */ LogLevel[] $VALUES;
        public static final LogLevel NONE = new LogLevel("NONE", 0);
        public static final LogLevel ERROR = new LogLevel("ERROR", 1);
        public static final LogLevel DEBUG = new LogLevel("DEBUG", 2);

        private static final /* synthetic */ LogLevel[] $values() {
            return new LogLevel[]{NONE, ERROR, DEBUG};
        }

        static {
            LogLevel[] $values = $values();
            $VALUES = $values;
            $ENTRIES = b.a($values);
        }

        private LogLevel(String str, int i10) {
        }

        public static dk.a<LogLevel> getEntries() {
            return $ENTRIES;
        }

        public static LogLevel valueOf(String str) {
            return (LogLevel) Enum.valueOf(LogLevel.class, str);
        }

        public static LogLevel[] values() {
            return (LogLevel[]) $VALUES.clone();
        }
    }

    /* loaded from: classes4.dex */
    public static final class PublisherSignals {
        public static final PublisherSignals INSTANCE = new PublisherSignals();

        /* JADX WARN: Removed duplicated region for block: B:13:0x0037 A[Catch: Exception -> 0x0041, TryCatch #0 {Exception -> 0x0041, blocks: (B:5:0x000d, B:7:0x002b, B:13:0x0037, B:14:0x003c), top: B:20:0x000d }] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[Catch: Exception -> 0x0041, TRY_LEAVE, TryCatch #0 {Exception -> 0x0041, blocks: (B:5:0x000d, B:7:0x002b, B:13:0x0037, B:14:0x003c), top: B:20:0x000d }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.util.Map<java.lang.String, java.lang.Object> getPublisherSignals() {
            /*
                r5 = this;
                boolean r0 = com.inmobi.sdk.InMobiSdk.isSDKInitialized()
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L5b
                com.inmobi.media.aa r0 = com.inmobi.media.C0809aa.f22238a
                r0.getClass()
                java.util.LinkedHashMap r3 = com.inmobi.media.K2.f21604a     // Catch: java.lang.Exception -> L41
                java.lang.String r3 = "signals"
                java.lang.String r4 = com.inmobi.media.Kb.b()     // Catch: java.lang.Exception -> L41
                com.inmobi.commons.core.configs.Config r1 = com.inmobi.media.I2.a(r3, r4, r1)     // Catch: java.lang.Exception -> L41
                java.lang.String r3 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig"
                kotlin.jvm.internal.r.e(r1, r3)     // Catch: java.lang.Exception -> L41
                com.inmobi.commons.core.configs.SignalsConfig r1 = (com.inmobi.commons.core.configs.SignalsConfig) r1     // Catch: java.lang.Exception -> L41
                com.inmobi.commons.core.configs.SignalsConfig$PublisherConfig r1 = r1.getPublisherConfig()     // Catch: java.lang.Exception -> L41
                boolean r3 = r1.getEnableMCO()     // Catch: java.lang.Exception -> L41
                if (r3 != 0) goto L34
                boolean r1 = r1.getEnableAB()     // Catch: java.lang.Exception -> L41
                if (r1 == 0) goto L32
                goto L34
            L32:
                r1 = 0
                goto L35
            L34:
                r1 = r2
            L35:
                if (r1 != 0) goto L3c
                java.util.Map r1 = yj.j0.g()     // Catch: java.lang.Exception -> L41
                goto L69
            L3c:
                java.util.LinkedHashMap r1 = r0.a()     // Catch: java.lang.Exception -> L41
                goto L69
            L41:
                r0 = move-exception
                com.inmobi.media.w5 r1 = com.inmobi.media.C1127w5.f23075a
                java.lang.String r1 = "event"
                com.inmobi.media.d2 r0 = com.inmobi.media.AbstractC0834c5.a(r0, r1)
                com.inmobi.media.g6 r1 = com.inmobi.media.C1127w5.f23078d
                r1.a(r0)
                java.lang.String r0 = "PubSignalsStore"
                java.lang.String r1 = "Publisher signals could not be retrieved."
                com.inmobi.media.I6.a(r2, r0, r1)
                java.util.Map r1 = yj.j0.g()
                goto L69
            L5b:
                java.lang.String r0 = com.inmobi.sdk.InMobiSdk.access$getTAG$p()
                java.lang.String r3 = "access$getTAG$p(...)"
                kotlin.jvm.internal.r.f(r0, r3)
                java.lang.String r3 = "SDK not initialized. Cannot get publisher signals."
                com.inmobi.media.I6.a(r2, r0, r3)
            L69:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.inmobi.sdk.InMobiSdk.PublisherSignals.getPublisherSignals():java.util.Map");
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x003e A[Catch: Exception -> 0x006f, TryCatch #0 {Exception -> 0x006f, blocks: (B:6:0x0016, B:8:0x0032, B:14:0x003e, B:15:0x0044, B:17:0x006b), top: B:23:0x0016 }] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0044 A[Catch: Exception -> 0x006f, TryCatch #0 {Exception -> 0x006f, blocks: (B:6:0x0016, B:8:0x0032, B:14:0x003e, B:15:0x0044, B:17:0x006b), top: B:23:0x0016 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void putPublisherSignals(java.util.Map<java.lang.String, ? extends java.lang.Object> r7) {
            /*
                r6 = this;
                java.lang.String r0 = "PubSignalsStore"
                boolean r1 = com.inmobi.sdk.InMobiSdk.isSDKInitialized()
                r2 = 1
                if (r1 == 0) goto L83
                if (r7 == 0) goto L91
                com.inmobi.media.aa r1 = com.inmobi.media.C0809aa.f22238a
                r1.getClass()
                java.lang.String r3 = "signals"
                kotlin.jvm.internal.r.g(r7, r3)
                java.util.LinkedHashMap r4 = com.inmobi.media.K2.f21604a     // Catch: java.lang.Exception -> L6f
                java.lang.String r4 = com.inmobi.media.Kb.b()     // Catch: java.lang.Exception -> L6f
                r5 = 0
                com.inmobi.commons.core.configs.Config r3 = com.inmobi.media.I2.a(r3, r4, r5)     // Catch: java.lang.Exception -> L6f
                java.lang.String r4 = "null cannot be cast to non-null type com.inmobi.commons.core.configs.SignalsConfig"
                kotlin.jvm.internal.r.e(r3, r4)     // Catch: java.lang.Exception -> L6f
                com.inmobi.commons.core.configs.SignalsConfig r3 = (com.inmobi.commons.core.configs.SignalsConfig) r3     // Catch: java.lang.Exception -> L6f
                com.inmobi.commons.core.configs.SignalsConfig$PublisherConfig r3 = r3.getPublisherConfig()     // Catch: java.lang.Exception -> L6f
                boolean r4 = r3.getEnableMCO()     // Catch: java.lang.Exception -> L6f
                if (r4 != 0) goto L3b
                boolean r4 = r3.getEnableAB()     // Catch: java.lang.Exception -> L6f
                if (r4 == 0) goto L39
                goto L3b
            L39:
                r4 = 0
                goto L3c
            L3b:
                r4 = r2
            L3c:
                if (r4 != 0) goto L44
                java.lang.String r7 = "Publisher signals are disabled from InMobi"
                com.inmobi.media.I6.a(r2, r0, r7)     // Catch: java.lang.Exception -> L6f
                goto L91
            L44:
                java.util.LinkedHashMap r1 = r1.a()     // Catch: java.lang.Exception -> L6f
                java.lang.String r4 = "<this>"
                kotlin.jvm.internal.r.g(r1, r4)     // Catch: java.lang.Exception -> L6f
                java.lang.String r4 = "map"
                kotlin.jvm.internal.r.g(r7, r4)     // Catch: java.lang.Exception -> L6f
                java.util.LinkedHashMap r4 = new java.util.LinkedHashMap     // Catch: java.lang.Exception -> L6f
                r4.<init>()     // Catch: java.lang.Exception -> L6f
                r4.putAll(r1)     // Catch: java.lang.Exception -> L6f
                r4.putAll(r7)     // Catch: java.lang.Exception -> L6f
                java.util.LinkedHashMap r7 = com.inmobi.media.C0809aa.a(r4, r3)     // Catch: java.lang.Exception -> L6f
                org.json.JSONObject r7 = com.inmobi.media.C0809aa.a(r7)     // Catch: java.lang.Exception -> L6f
                org.json.JSONObject r7 = com.inmobi.media.C0809aa.a(r7, r3)     // Catch: java.lang.Exception -> L6f
                if (r7 == 0) goto L91
                com.inmobi.media.C0809aa.a(r7)     // Catch: java.lang.Exception -> L6f
                goto L91
            L6f:
                r7 = move-exception
                com.inmobi.media.w5 r1 = com.inmobi.media.C1127w5.f23075a
                java.lang.String r1 = "event"
                com.inmobi.media.d2 r7 = com.inmobi.media.AbstractC0834c5.a(r7, r1)
                com.inmobi.media.g6 r1 = com.inmobi.media.C1127w5.f23078d
                r1.a(r7)
                java.lang.String r7 = "Publisher signals could not be saved."
                com.inmobi.media.I6.a(r2, r0, r7)
                goto L91
            L83:
                java.lang.String r7 = com.inmobi.sdk.InMobiSdk.access$getTAG$p()
                java.lang.String r0 = "access$getTAG$p(...)"
                kotlin.jvm.internal.r.f(r7, r0)
                java.lang.String r0 = "SDK not initialized. Cannot set publisher signals."
                com.inmobi.media.I6.a(r2, r7, r0)
            L91:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.inmobi.sdk.InMobiSdk.PublisherSignals.putPublisherSignals(java.util.Map):void");
        }

        public final void resetPublisherSignals() {
            if (InMobiSdk.isSDKInitialized()) {
                C0809aa.f22238a.getClass();
                C0809aa.b();
                return;
            }
            String access$getTAG$p = InMobiSdk.access$getTAG$p();
            r.f(access$getTAG$p, "access$getTAG$p(...)");
            I6.a((byte) 1, access$getTAG$p, "SDK not initialized. Cannot reset publisher signals.");
        }
    }

    public static void a(final Context context, final String str, final JSONObject jSONObject, final SdkInitializationListener sdkInitializationListener) {
        AbstractC0886fc.a(new Runnable() { // from class: bf.a
            @Override // java.lang.Runnable
            public final void run() {
                InMobiSdk.a(context, sdkInitializationListener, str, jSONObject);
            }
        });
    }

    public static final /* synthetic */ String access$getTAG$p() {
        return "InMobiSdk";
    }

    public static void b(final SdkInitializationListener sdkInitializationListener, final String str) {
        if (sdkInitializationListener != null) {
            AbstractC0886fc.a(new Runnable() { // from class: bf.d
                @Override // java.lang.Runnable
                public final void run() {
                    InMobiSdk.c(SdkInitializationListener.this, str);
                }
            });
        }
        if (str == null) {
            StringBuilder a10 = AbstractC0940j6.a("InMobiSdk", "TAG", "InMobi SDK initialized with account id: ");
            a10.append(Kb.b());
            I6.a((byte) 2, "InMobiSdk", a10.toString());
            return;
        }
        r.f("InMobiSdk", "TAG");
        I6.a((byte) 1, "InMobiSdk", str);
    }

    public static final void c(SdkInitializationListener sdkInitializationListener, String str) {
        INSTANCE.a(sdkInitializationListener, str);
    }

    public static final String getToken() {
        return getToken(null, null);
    }

    public static final String getVersion() {
        return "10.8.3";
    }

    public static final void init(Context context, String str, JSONObject jSONObject, SdkInitializationListener sdkInitializationListener) {
        Context context2;
        InMobiSdk inMobiSdk = INSTANCE;
        if (context != null) {
            context2 = context.getApplicationContext();
        } else {
            context2 = null;
        }
        inMobiSdk.getClass();
        a(context2, str, jSONObject, sdkInitializationListener);
    }

    public static final boolean isSDKInitialized() {
        return Kb.q();
    }

    public static final void setAge(int i10) {
        Context d10 = Kb.d();
        if (i10 != Integer.MIN_VALUE) {
            AbstractC0839ca.f22337a = i10;
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d10, "user_info_store"), "user_age", i10, false, 4, (Object) null);
            }
        }
    }

    public static final void setAgeGroup(AgeGroup group) {
        r.g(group, "group");
        String ageGroup = group.toString();
        Locale ENGLISH = Locale.ENGLISH;
        r.f(ENGLISH, "ENGLISH");
        String lowerCase = ageGroup.toLowerCase(ENGLISH);
        r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        Context d10 = Kb.d();
        if (lowerCase != null) {
            AbstractC0839ca.f22339c = lowerCase;
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d10, "user_info_store"), "user_age_group", lowerCase, false, 4, (Object) null);
            }
        }
    }

    public static final void setApplicationMuted(boolean z10) {
        Kb.b(z10);
    }

    public static final void setAreaCode(String str) {
        Context d10 = Kb.d();
        AbstractC0839ca.f22340d = str;
        if (d10 != null && str != null) {
            ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
            C0865e6.a(AbstractC0850d6.a(d10, "user_info_store"), "user_area_code", str, false, 4, (Object) null);
        }
    }

    public static final void setEducation(Education education) {
        r.g(education, "education");
        String education2 = education.toString();
        Locale ENGLISH = Locale.ENGLISH;
        r.f(ENGLISH, "ENGLISH");
        String lowerCase = education2.toLowerCase(ENGLISH);
        r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        Context d10 = Kb.d();
        if (lowerCase != null) {
            AbstractC0839ca.f22347k = lowerCase;
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d10, "user_info_store"), "user_education", lowerCase, false, 4, (Object) null);
            }
        }
    }

    public static final void setGender(Gender gender) {
        r.g(gender, "gender");
        String gender2 = gender.toString();
        Locale ENGLISH = Locale.ENGLISH;
        r.f(ENGLISH, "ENGLISH");
        String lowerCase = gender2.toLowerCase(ENGLISH);
        r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        Context d10 = Kb.d();
        if (lowerCase != null) {
            AbstractC0839ca.f22346j = lowerCase;
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d10, "user_info_store"), "user_gender", lowerCase, false, 4, (Object) null);
            }
        }
    }

    public static final void setInterests(String str) {
        Context d10 = Kb.d();
        if (str != null) {
            AbstractC0839ca.f22349m = str;
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d10, "user_info_store"), "user_interest", str, false, 4, (Object) null);
            }
        }
    }

    public static final void setIsAgeRestricted(boolean z10) {
        AbstractC0839ca.a(z10);
        Jc.f21599a.a(z10);
        if (z10) {
            InMobiUnifiedIdService.reset();
            AbstractC0999n5.a();
        }
    }

    public static final void setLanguage(String str) {
        Context d10 = Kb.d();
        if (str != null) {
            AbstractC0839ca.f22348l = str;
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d10, "user_info_store"), "user_language", str, false, 4, (Object) null);
            }
        }
    }

    public static final void setLocation(Location location) {
        Context d10 = Kb.d();
        if (location != null) {
            AbstractC0839ca.f22350n = location;
            if (d10 != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(location.getLatitude());
                sb2.append(',');
                sb2.append(location.getLongitude());
                sb2.append(',');
                sb2.append((int) location.getAccuracy());
                sb2.append(',');
                sb2.append(location.getTime());
                String sb3 = sb2.toString();
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d10, "user_info_store"), "user_location", sb3, false, 4, (Object) null);
            }
        }
    }

    public static final void setLocationWithCityStateCountry(String str, String str2, String str3) {
        Context d10 = Kb.d();
        if (str != null) {
            AbstractC0839ca.f22342f = str;
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d10, "user_info_store"), "user_city_code", str, false, 4, (Object) null);
            }
        }
        Context d11 = Kb.d();
        if (str2 != null) {
            AbstractC0839ca.f22343g = str2;
            if (d11 != null) {
                ConcurrentHashMap concurrentHashMap2 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d11, "user_info_store"), "user_state_code", str2, false, 4, (Object) null);
            }
        }
        Context d12 = Kb.d();
        if (str3 != null) {
            AbstractC0839ca.f22344h = str3;
            if (d12 != null) {
                ConcurrentHashMap concurrentHashMap3 = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d12, "user_info_store"), "user_country_code", str3, false, 4, (Object) null);
            }
        }
    }

    public static final void setLogLevel(LogLevel logLevel) {
        int i10;
        if (logLevel == null) {
            i10 = -1;
        } else {
            i10 = a.f23183a[logLevel.ordinal()];
        }
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    I6.a((byte) 2);
                    return;
                } else {
                    I6.a((byte) 2);
                    return;
                }
            }
            I6.a((byte) 1);
            return;
        }
        I6.a((byte) 0);
    }

    public static final void setPartnerGDPRConsent(JSONObject jSONObject) {
        C1084t4.c(jSONObject);
    }

    public static final void setPostalCode(String str) {
        Context d10 = Kb.d();
        if (str != null) {
            AbstractC0839ca.f22341e = str;
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d10, "user_info_store"), "user_post_code", str, false, 4, (Object) null);
            }
        }
    }

    public static final void setPublisherProvidedUnifiedId(JSONObject jSONObject) {
        r.f("InMobiSdk", "TAG");
        Objects.toString(jSONObject);
        Kb.a(new RunnableC1014o5(jSONObject));
    }

    public static final void setYearOfBirth(int i10) {
        Context d10 = Kb.d();
        if (i10 != Integer.MIN_VALUE) {
            AbstractC0839ca.f22345i = i10;
            if (d10 != null) {
                ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                C0865e6.a(AbstractC0850d6.a(d10, "user_info_store"), "user_yob", i10, false, 4, (Object) null);
            }
        }
    }

    public static final void updateGDPRConsent(JSONObject jSONObject) {
        C1084t4.b(jSONObject);
    }

    public static final void a(final Context context, final SdkInitializationListener sdkInitializationListener, String str, JSONObject jSONObject) {
        if (context == null) {
            INSTANCE.getClass();
            b(sdkInitializationListener, SdkInitializationListener.MISSING_CONTEXT);
        } else if (str == null) {
            INSTANCE.getClass();
            b(sdkInitializationListener, "Account id cannot be empty. Please provide a valid account id.");
        } else {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            Zb.f22214a.a();
            if (Tc.f21981a.c()) {
                INSTANCE.getClass();
                b(sdkInitializationListener, "SDK could not be initialized; Required dependency could not be found. Please check out documentation and include the required dependency.");
                return;
            }
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = r.i(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            final String a10 = AbstractC0926i7.a(length, 1, str, i10);
            try {
                C1084t4.b(jSONObject);
                if (a10.length() == 0) {
                    INSTANCE.getClass();
                    b(sdkInitializationListener, "Account id cannot be empty. Please provide a valid account id.");
                    return;
                }
                if (!P9.a(context, "android.permission.ACCESS_COARSE_LOCATION") && !P9.a(context, "android.permission.ACCESS_FINE_LOCATION")) {
                    r.f("InMobiSdk", "TAG");
                    I6.a((byte) 1, "InMobiSdk", "Please grant the location permissions (ACCESS_COARSE_LOCATION or ACCESS_FINE_LOCATION, or both) for better ad targeting.");
                }
                if (Kb.q()) {
                    r.f("InMobiSdk", "TAG");
                    INSTANCE.getClass();
                    b(sdkInitializationListener, null);
                    return;
                }
                Kb kb2 = Kb.f21625a;
                if (kb2.i() == 1) {
                    r.f("InMobiSdk", "TAG");
                } else if (!Kb.b(context, a10)) {
                    r.f("InMobiSdk", "TAG");
                    kb2.s();
                    INSTANCE.getClass();
                    b(sdkInitializationListener, SdkInitializationListener.MISSING_WEBVIEW_DEPENDENCY);
                } else {
                    Tc.f21981a.e(context);
                    INSTANCE.getClass();
                    a();
                    Kb.a(new Runnable() { // from class: bf.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            InMobiSdk.a(context, a10, sdkInitializationListener, elapsedRealtime);
                        }
                    });
                }
            } catch (Exception unused) {
                r.f("InMobiSdk", "TAG");
                Kb.f21625a.s();
                INSTANCE.getClass();
                b(sdkInitializationListener, "SDK could not be initialized; an unexpected error was encountered.");
            }
        }
    }

    public static final String getToken(Map<String, String> map, String str) {
        return Fc.a(map, str);
    }

    public static final void b() {
        String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE"};
        StringBuilder sb2 = new StringBuilder("Permissions granted to SDK are :\nandroid.permission.INTERNET\nandroid.permission.ACCESS_NETWORK_STATE");
        for (int i10 = 0; i10 < 4; i10++) {
            String str = strArr[i10];
            if (P9.a(Kb.d(), str)) {
                sb2.append("\n");
                sb2.append(str);
            }
        }
        r.f("InMobiSdk", "TAG");
        I6.a((byte) 2, "InMobiSdk", sb2.toString());
    }

    public static final void a(Context context, String str, SdkInitializationListener sdkInitializationListener, long j10) {
        try {
            Tc tc2 = Tc.f21981a;
            tc2.a(context);
            Kb kb2 = Kb.f21625a;
            kb2.a();
            kb2.b(str);
            tc2.c(context);
            kb2.t();
            INSTANCE.getClass();
            b(sdkInitializationListener, null);
            LinkedHashMap a10 = a(j10);
            C0931ic c0931ic = C0931ic.f22580a;
            C0931ic.b("SdkInitialized", a10, EnumC0991mc.f22736a);
            InMobiUnifiedIdService.push(null);
        } catch (Exception unused) {
            r.f("InMobiSdk", "TAG");
            Kb.f21625a.s();
            INSTANCE.getClass();
            b(sdkInitializationListener, "SDK could not be initialized; an unexpected error was encountered.");
        }
    }

    public final void a(SdkInitializationListener sdkInitializationListener, String str) {
        sdkInitializationListener.onInitializationComplete(str == null ? null : new Error(str));
    }

    public static LinkedHashMap a(long j10) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j10));
        r.f("InMobiSdk", "TAG");
        Objects.toString(linkedHashMap.get("latency"));
        linkedHashMap.put("networkType", E3.q());
        linkedHashMap.put("integrationType", "InMobi");
        return linkedHashMap;
    }

    public static void a() {
        Kb.a(new Runnable() { // from class: bf.c
            @Override // java.lang.Runnable
            public final void run() {
                InMobiSdk.b();
            }
        });
    }
}
