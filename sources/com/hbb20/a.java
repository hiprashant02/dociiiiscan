package com.hbb20;

import android.content.Context;
import android.util.Log;
import com.box.androidsdk.content.models.BoxOrder;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.hbb20.CountryCodePicker;
import com.ironsource.cc;
import com.ironsource.ge;
import com.ironsource.io;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.eststelemetry.PublicApiId;
import com.nimbusds.jose.shaded.json.parser.JSONParser;
import java.text.Collator;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
/* compiled from: CCPCountry.java */
/* loaded from: classes2.dex */
public class a implements Comparable<a> {

    /* renamed from: f  reason: collision with root package name */
    static int f20625f = -99;

    /* renamed from: g  reason: collision with root package name */
    static String f20626g = "Class Country";

    /* renamed from: h  reason: collision with root package name */
    static CountryCodePicker.Language f20627h;

    /* renamed from: i  reason: collision with root package name */
    static String f20628i;

    /* renamed from: j  reason: collision with root package name */
    static String f20629j;

    /* renamed from: k  reason: collision with root package name */
    static String f20630k;

    /* renamed from: l  reason: collision with root package name */
    static List<a> f20631l;

    /* renamed from: a  reason: collision with root package name */
    String f20632a;

    /* renamed from: b  reason: collision with root package name */
    String f20633b;

    /* renamed from: c  reason: collision with root package name */
    String f20634c;

    /* renamed from: d  reason: collision with root package name */
    String f20635d;

    /* renamed from: e  reason: collision with root package name */
    int f20636e;

    public a() {
        this.f20636e = f20625f;
    }

    private boolean b(String str, String str2, String str3) {
        if (str2 != null && str3 != null) {
            try {
                return str2.toLowerCase(Locale.ROOT).contains(str3);
            } catch (Exception unused) {
                Log.w("CCPCountry", str + ":" + str2 + " failed to execute toLowerCase(Locale.ROOT).contains(query) for query:" + str3);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a c(Context context, CountryCodePicker.Language language, List<a> list, int i10) {
        return d(context, language, list, i10 + "");
    }

    public static a d(Context context, CountryCodePicker.Language language, List<a> list, String str) {
        if (list != null && !list.isEmpty()) {
            for (a aVar : list) {
                if (aVar.u().equals(str)) {
                    return aVar;
                }
            }
        }
        for (a aVar2 : q(context, language)) {
            if (aVar2.u().equals(str)) {
                return aVar2;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a e(String str) {
        for (a aVar : p()) {
            if (aVar.u().equals(str)) {
                return aVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a f(Context context, List<a> list, CountryCodePicker.Language language, String str) {
        if (list != null && list.size() != 0) {
            for (a aVar : list) {
                if (aVar.s().equalsIgnoreCase(str)) {
                    return aVar;
                }
            }
            return null;
        }
        return h(context, language, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a g(String str) {
        for (a aVar : p()) {
            if (aVar.s().equalsIgnoreCase(str)) {
                return aVar;
            }
        }
        return null;
    }

    public static a h(Context context, CountryCodePicker.Language language, String str) {
        for (a aVar : q(context, language)) {
            if (aVar.s().equalsIgnoreCase(str)) {
                return aVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static a i(Context context, CountryCodePicker.Language language, List<a> list, String str) {
        b bVar;
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() != 0) {
            int i10 = 0;
            if (trim.charAt(0) == '+') {
                i10 = 1;
            }
            for (int i11 = i10; i11 <= trim.length(); i11++) {
                String substring = trim.substring(i10, i11);
                try {
                    bVar = b.e(Integer.parseInt(substring));
                } catch (Exception unused) {
                    bVar = null;
                }
                if (bVar != null) {
                    int length = i10 + substring.length();
                    int length2 = trim.length();
                    int i12 = bVar.f20639b;
                    if (length2 >= length + i12) {
                        return bVar.d(context, language, trim.substring(length, i12 + length));
                    }
                    return h(context, language, bVar.f20638a);
                }
                a d10 = d(context, language, list, substring);
                if (d10 != null) {
                    return d10;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<a> j(Context context, CountryCodePicker countryCodePicker) {
        countryCodePicker.C();
        List<a> list = countryCodePicker.f20574d0;
        if (list != null && list.size() > 0) {
            return countryCodePicker.getCustomMasterCountriesList();
        }
        return q(context, countryCodePicker.getLanguageToApply());
    }

    public static String k(Context context, CountryCodePicker.Language language) {
        String str;
        CountryCodePicker.Language language2 = f20627h;
        if (language2 == null || language2 != language || (str = f20628i) == null || str.length() == 0) {
            x(context, language);
        }
        return f20628i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String m(a aVar) {
        String lowerCase = aVar.s().toLowerCase();
        lowerCase.hashCode();
        char c10 = 65535;
        switch (lowerCase.hashCode()) {
            case 3107:
                if (lowerCase.equals("ad")) {
                    c10 = 0;
                    break;
                }
                break;
            case 3108:
                if (lowerCase.equals("ae")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3109:
                if (lowerCase.equals("af")) {
                    c10 = 2;
                    break;
                }
                break;
            case IronSourceConstants.BN_CALLBACK_LOAD_SUCCESS /* 3110 */:
                if (lowerCase.equals("ag")) {
                    c10 = 3;
                    break;
                }
                break;
            case IronSourceConstants.BN_CALLBACK_CLICK /* 3112 */:
                if (lowerCase.equals("ai")) {
                    c10 = 4;
                    break;
                }
                break;
            case IronSourceConstants.BN_CALLBACK_LEAVE_APP /* 3115 */:
                if (lowerCase.equals("al")) {
                    c10 = 5;
                    break;
                }
                break;
            case IronSourceConstants.BN_CALLBACK_RELOAD_SUCCESS /* 3116 */:
                if (lowerCase.equals("am")) {
                    c10 = 6;
                    break;
                }
                break;
            case 3118:
                if (lowerCase.equals("ao")) {
                    c10 = 7;
                    break;
                }
                break;
            case 3120:
                if (lowerCase.equals("aq")) {
                    c10 = '\b';
                    break;
                }
                break;
            case 3121:
                if (lowerCase.equals("ar")) {
                    c10 = '\t';
                    break;
                }
                break;
            case 3122:
                if (lowerCase.equals("as")) {
                    c10 = '\n';
                    break;
                }
                break;
            case 3123:
                if (lowerCase.equals("at")) {
                    c10 = 11;
                    break;
                }
                break;
            case 3124:
                if (lowerCase.equals("au")) {
                    c10 = '\f';
                    break;
                }
                break;
            case 3126:
                if (lowerCase.equals("aw")) {
                    c10 = '\r';
                    break;
                }
                break;
            case 3127:
                if (lowerCase.equals("ax")) {
                    c10 = 14;
                    break;
                }
                break;
            case 3129:
                if (lowerCase.equals("az")) {
                    c10 = 15;
                    break;
                }
                break;
            case 3135:
                if (lowerCase.equals("ba")) {
                    c10 = 16;
                    break;
                }
                break;
            case 3136:
                if (lowerCase.equals("bb")) {
                    c10 = 17;
                    break;
                }
                break;
            case 3138:
                if (lowerCase.equals("bd")) {
                    c10 = 18;
                    break;
                }
                break;
            case 3139:
                if (lowerCase.equals("be")) {
                    c10 = 19;
                    break;
                }
                break;
            case 3140:
                if (lowerCase.equals("bf")) {
                    c10 = 20;
                    break;
                }
                break;
            case 3141:
                if (lowerCase.equals("bg")) {
                    c10 = 21;
                    break;
                }
                break;
            case 3142:
                if (lowerCase.equals("bh")) {
                    c10 = 22;
                    break;
                }
                break;
            case 3143:
                if (lowerCase.equals("bi")) {
                    c10 = 23;
                    break;
                }
                break;
            case 3144:
                if (lowerCase.equals("bj")) {
                    c10 = 24;
                    break;
                }
                break;
            case 3146:
                if (lowerCase.equals("bl")) {
                    c10 = 25;
                    break;
                }
                break;
            case 3147:
                if (lowerCase.equals("bm")) {
                    c10 = 26;
                    break;
                }
                break;
            case 3148:
                if (lowerCase.equals("bn")) {
                    c10 = 27;
                    break;
                }
                break;
            case 3149:
                if (lowerCase.equals("bo")) {
                    c10 = 28;
                    break;
                }
                break;
            case 3151:
                if (lowerCase.equals("bq")) {
                    c10 = 29;
                    break;
                }
                break;
            case 3152:
                if (lowerCase.equals("br")) {
                    c10 = 30;
                    break;
                }
                break;
            case 3153:
                if (lowerCase.equals("bs")) {
                    c10 = 31;
                    break;
                }
                break;
            case 3154:
                if (lowerCase.equals("bt")) {
                    c10 = ' ';
                    break;
                }
                break;
            case 3156:
                if (lowerCase.equals("bv")) {
                    c10 = '!';
                    break;
                }
                break;
            case 3157:
                if (lowerCase.equals("bw")) {
                    c10 = '\"';
                    break;
                }
                break;
            case 3159:
                if (lowerCase.equals(BoxOrder.FIELD_BY)) {
                    c10 = '#';
                    break;
                }
                break;
            case 3160:
                if (lowerCase.equals("bz")) {
                    c10 = '$';
                    break;
                }
                break;
            case 3166:
                if (lowerCase.equals("ca")) {
                    c10 = '%';
                    break;
                }
                break;
            case 3168:
                if (lowerCase.equals("cc")) {
                    c10 = '&';
                    break;
                }
                break;
            case 3169:
                if (lowerCase.equals("cd")) {
                    c10 = '\'';
                    break;
                }
                break;
            case 3171:
                if (lowerCase.equals("cf")) {
                    c10 = '(';
                    break;
                }
                break;
            case 3172:
                if (lowerCase.equals("cg")) {
                    c10 = ')';
                    break;
                }
                break;
            case 3173:
                if (lowerCase.equals("ch")) {
                    c10 = '*';
                    break;
                }
                break;
            case 3174:
                if (lowerCase.equals("ci")) {
                    c10 = '+';
                    break;
                }
                break;
            case 3176:
                if (lowerCase.equals("ck")) {
                    c10 = ',';
                    break;
                }
                break;
            case 3177:
                if (lowerCase.equals("cl")) {
                    c10 = '-';
                    break;
                }
                break;
            case 3178:
                if (lowerCase.equals("cm")) {
                    c10 = '.';
                    break;
                }
                break;
            case 3179:
                if (lowerCase.equals("cn")) {
                    c10 = '/';
                    break;
                }
                break;
            case 3180:
                if (lowerCase.equals("co")) {
                    c10 = '0';
                    break;
                }
                break;
            case 3183:
                if (lowerCase.equals("cr")) {
                    c10 = '1';
                    break;
                }
                break;
            case 3186:
                if (lowerCase.equals("cu")) {
                    c10 = '2';
                    break;
                }
                break;
            case 3187:
                if (lowerCase.equals("cv")) {
                    c10 = '3';
                    break;
                }
                break;
            case 3188:
                if (lowerCase.equals("cw")) {
                    c10 = '4';
                    break;
                }
                break;
            case 3189:
                if (lowerCase.equals("cx")) {
                    c10 = '5';
                    break;
                }
                break;
            case 3190:
                if (lowerCase.equals("cy")) {
                    c10 = '6';
                    break;
                }
                break;
            case 3191:
                if (lowerCase.equals("cz")) {
                    c10 = '7';
                    break;
                }
                break;
            case IronSourceConstants.BN_CALLBACK_RELOAD_ERROR /* 3201 */:
                if (lowerCase.equals("de")) {
                    c10 = '8';
                    break;
                }
                break;
            case 3206:
                if (lowerCase.equals("dj")) {
                    c10 = '9';
                    break;
                }
                break;
            case 3207:
                if (lowerCase.equals("dk")) {
                    c10 = ':';
                    break;
                }
                break;
            case 3209:
                if (lowerCase.equals("dm")) {
                    c10 = ';';
                    break;
                }
                break;
            case 3211:
                if (lowerCase.equals(ge.f24558t1)) {
                    c10 = '<';
                    break;
                }
                break;
            case 3222:
                if (lowerCase.equals("dz")) {
                    c10 = cc.T;
                    break;
                }
                break;
            case 3230:
                if (lowerCase.equals("ec")) {
                    c10 = '>';
                    break;
                }
                break;
            case 3232:
                if (lowerCase.equals("ee")) {
                    c10 = '?';
                    break;
                }
                break;
            case 3234:
                if (lowerCase.equals("eg")) {
                    c10 = '@';
                    break;
                }
                break;
            case 3235:
                if (lowerCase.equals("eh")) {
                    c10 = 'A';
                    break;
                }
                break;
            case 3245:
                if (lowerCase.equals("er")) {
                    c10 = 'B';
                    break;
                }
                break;
            case 3246:
                if (lowerCase.equals("es")) {
                    c10 = 'C';
                    break;
                }
                break;
            case 3247:
                if (lowerCase.equals("et")) {
                    c10 = 'D';
                    break;
                }
                break;
            case 3267:
                if (lowerCase.equals("fi")) {
                    c10 = 'E';
                    break;
                }
                break;
            case 3268:
                if (lowerCase.equals("fj")) {
                    c10 = 'F';
                    break;
                }
                break;
            case 3269:
                if (lowerCase.equals("fk")) {
                    c10 = 'G';
                    break;
                }
                break;
            case 3271:
                if (lowerCase.equals("fm")) {
                    c10 = 'H';
                    break;
                }
                break;
            case 3273:
                if (lowerCase.equals("fo")) {
                    c10 = 'I';
                    break;
                }
                break;
            case 3276:
                if (lowerCase.equals("fr")) {
                    c10 = 'J';
                    break;
                }
                break;
            case 3290:
                if (lowerCase.equals("ga")) {
                    c10 = 'K';
                    break;
                }
                break;
            case 3291:
                if (lowerCase.equals("gb")) {
                    c10 = 'L';
                    break;
                }
                break;
            case 3293:
                if (lowerCase.equals("gd")) {
                    c10 = 'M';
                    break;
                }
                break;
            case 3294:
                if (lowerCase.equals("ge")) {
                    c10 = 'N';
                    break;
                }
                break;
            case 3295:
                if (lowerCase.equals("gf")) {
                    c10 = 'O';
                    break;
                }
                break;
            case 3296:
                if (lowerCase.equals("gg")) {
                    c10 = 'P';
                    break;
                }
                break;
            case 3297:
                if (lowerCase.equals("gh")) {
                    c10 = 'Q';
                    break;
                }
                break;
            case 3298:
                if (lowerCase.equals("gi")) {
                    c10 = 'R';
                    break;
                }
                break;
            case IronSourceConstants.BN_INSTANCE_RELOAD_ERROR /* 3301 */:
                if (lowerCase.equals("gl")) {
                    c10 = 'S';
                    break;
                }
                break;
            case IronSourceConstants.BN_INSTANCE_PRESENT_SCREEN /* 3302 */:
                if (lowerCase.equals("gm")) {
                    c10 = 'T';
                    break;
                }
                break;
            case IronSourceConstants.BN_INSTANCE_DISMISS_SCREEN /* 3303 */:
                if (lowerCase.equals("gn")) {
                    c10 = 'U';
                    break;
                }
                break;
            case 3305:
                if (lowerCase.equals("gp")) {
                    c10 = 'V';
                    break;
                }
                break;
            case 3306:
                if (lowerCase.equals("gq")) {
                    c10 = 'W';
                    break;
                }
                break;
            case IronSourceConstants.BN_INSTANCE_RELOAD_NO_FILL /* 3307 */:
                if (lowerCase.equals("gr")) {
                    c10 = 'X';
                    break;
                }
                break;
            case IronSourceConstants.BN_INSTANCE_BOUND /* 3308 */:
                if (lowerCase.equals("gs")) {
                    c10 = 'Y';
                    break;
                }
                break;
            case 3309:
                if (lowerCase.equals("gt")) {
                    c10 = 'Z';
                    break;
                }
                break;
            case 3310:
                if (lowerCase.equals("gu")) {
                    c10 = '[';
                    break;
                }
                break;
            case 3312:
                if (lowerCase.equals("gw")) {
                    c10 = '\\';
                    break;
                }
                break;
            case 3314:
                if (lowerCase.equals("gy")) {
                    c10 = ']';
                    break;
                }
                break;
            case 3331:
                if (lowerCase.equals("hk")) {
                    c10 = '^';
                    break;
                }
                break;
            case 3333:
                if (lowerCase.equals("hm")) {
                    c10 = '_';
                    break;
                }
                break;
            case 3334:
                if (lowerCase.equals("hn")) {
                    c10 = '`';
                    break;
                }
                break;
            case 3338:
                if (lowerCase.equals("hr")) {
                    c10 = 'a';
                    break;
                }
                break;
            case 3340:
                if (lowerCase.equals("ht")) {
                    c10 = 'b';
                    break;
                }
                break;
            case 3341:
                if (lowerCase.equals("hu")) {
                    c10 = 'c';
                    break;
                }
                break;
            case 3355:
                if (lowerCase.equals("id")) {
                    c10 = 'd';
                    break;
                }
                break;
            case 3356:
                if (lowerCase.equals("ie")) {
                    c10 = 'e';
                    break;
                }
                break;
            case 3363:
                if (lowerCase.equals("il")) {
                    c10 = 'f';
                    break;
                }
                break;
            case 3364:
                if (lowerCase.equals("im")) {
                    c10 = 'g';
                    break;
                }
                break;
            case 3365:
                if (lowerCase.equals("in")) {
                    c10 = 'h';
                    break;
                }
                break;
            case 3366:
                if (lowerCase.equals("io")) {
                    c10 = 'i';
                    break;
                }
                break;
            case 3368:
                if (lowerCase.equals("iq")) {
                    c10 = 'j';
                    break;
                }
                break;
            case 3369:
                if (lowerCase.equals("ir")) {
                    c10 = 'k';
                    break;
                }
                break;
            case 3370:
                if (lowerCase.equals("is")) {
                    c10 = 'l';
                    break;
                }
                break;
            case 3371:
                if (lowerCase.equals("it")) {
                    c10 = 'm';
                    break;
                }
                break;
            case 3387:
                if (lowerCase.equals("je")) {
                    c10 = 'n';
                    break;
                }
                break;
            case 3395:
                if (lowerCase.equals("jm")) {
                    c10 = 'o';
                    break;
                }
                break;
            case 3397:
                if (lowerCase.equals("jo")) {
                    c10 = 'p';
                    break;
                }
                break;
            case 3398:
                if (lowerCase.equals("jp")) {
                    c10 = 'q';
                    break;
                }
                break;
            case 3418:
                if (lowerCase.equals("ke")) {
                    c10 = 'r';
                    break;
                }
                break;
            case 3420:
                if (lowerCase.equals("kg")) {
                    c10 = 's';
                    break;
                }
                break;
            case 3421:
                if (lowerCase.equals("kh")) {
                    c10 = 't';
                    break;
                }
                break;
            case 3422:
                if (lowerCase.equals("ki")) {
                    c10 = 'u';
                    break;
                }
                break;
            case 3426:
                if (lowerCase.equals("km")) {
                    c10 = 'v';
                    break;
                }
                break;
            case 3427:
                if (lowerCase.equals("kn")) {
                    c10 = 'w';
                    break;
                }
                break;
            case 3429:
                if (lowerCase.equals("kp")) {
                    c10 = 'x';
                    break;
                }
                break;
            case 3431:
                if (lowerCase.equals("kr")) {
                    c10 = 'y';
                    break;
                }
                break;
            case 3436:
                if (lowerCase.equals("kw")) {
                    c10 = 'z';
                    break;
                }
                break;
            case 3438:
                if (lowerCase.equals("ky")) {
                    c10 = '{';
                    break;
                }
                break;
            case 3439:
                if (lowerCase.equals("kz")) {
                    c10 = '|';
                    break;
                }
                break;
            case 3445:
                if (lowerCase.equals("la")) {
                    c10 = '}';
                    break;
                }
                break;
            case 3446:
                if (lowerCase.equals("lb")) {
                    c10 = '~';
                    break;
                }
                break;
            case 3447:
                if (lowerCase.equals("lc")) {
                    c10 = 127;
                    break;
                }
                break;
            case 3453:
                if (lowerCase.equals("li")) {
                    c10 = 128;
                    break;
                }
                break;
            case 3455:
                if (lowerCase.equals("lk")) {
                    c10 = 129;
                    break;
                }
                break;
            case 3462:
                if (lowerCase.equals("lr")) {
                    c10 = 130;
                    break;
                }
                break;
            case 3463:
                if (lowerCase.equals("ls")) {
                    c10 = 131;
                    break;
                }
                break;
            case 3464:
                if (lowerCase.equals("lt")) {
                    c10 = 132;
                    break;
                }
                break;
            case 3465:
                if (lowerCase.equals("lu")) {
                    c10 = 133;
                    break;
                }
                break;
            case 3466:
                if (lowerCase.equals("lv")) {
                    c10 = 134;
                    break;
                }
                break;
            case 3469:
                if (lowerCase.equals("ly")) {
                    c10 = 135;
                    break;
                }
                break;
            case 3476:
                if (lowerCase.equals("ma")) {
                    c10 = 136;
                    break;
                }
                break;
            case 3478:
                if (lowerCase.equals("mc")) {
                    c10 = 137;
                    break;
                }
                break;
            case 3479:
                if (lowerCase.equals(ge.f24559u)) {
                    c10 = 138;
                    break;
                }
                break;
            case 3480:
                if (lowerCase.equals("me")) {
                    c10 = 139;
                    break;
                }
                break;
            case 3481:
                if (lowerCase.equals("mf")) {
                    c10 = 140;
                    break;
                }
                break;
            case 3482:
                if (lowerCase.equals("mg")) {
                    c10 = 141;
                    break;
                }
                break;
            case 3483:
                if (lowerCase.equals("mh")) {
                    c10 = 142;
                    break;
                }
                break;
            case 3486:
                if (lowerCase.equals("mk")) {
                    c10 = 143;
                    break;
                }
                break;
            case 3487:
                if (lowerCase.equals("ml")) {
                    c10 = 144;
                    break;
                }
                break;
            case 3488:
                if (lowerCase.equals("mm")) {
                    c10 = 145;
                    break;
                }
                break;
            case 3489:
                if (lowerCase.equals("mn")) {
                    c10 = 146;
                    break;
                }
                break;
            case 3490:
                if (lowerCase.equals("mo")) {
                    c10 = 147;
                    break;
                }
                break;
            case 3491:
                if (lowerCase.equals("mp")) {
                    c10 = 148;
                    break;
                }
                break;
            case 3492:
                if (lowerCase.equals("mq")) {
                    c10 = 149;
                    break;
                }
                break;
            case 3493:
                if (lowerCase.equals("mr")) {
                    c10 = 150;
                    break;
                }
                break;
            case 3494:
                if (lowerCase.equals("ms")) {
                    c10 = 151;
                    break;
                }
                break;
            case 3495:
                if (lowerCase.equals(ge.X0)) {
                    c10 = 152;
                    break;
                }
                break;
            case 3496:
                if (lowerCase.equals("mu")) {
                    c10 = 153;
                    break;
                }
                break;
            case 3497:
                if (lowerCase.equals("mv")) {
                    c10 = 154;
                    break;
                }
                break;
            case 3498:
                if (lowerCase.equals("mw")) {
                    c10 = 155;
                    break;
                }
                break;
            case 3499:
                if (lowerCase.equals("mx")) {
                    c10 = 156;
                    break;
                }
                break;
            case IronSourceConstants.BN_AUCTION_REQUEST /* 3500 */:
                if (lowerCase.equals("my")) {
                    c10 = 157;
                    break;
                }
                break;
            case IronSourceConstants.BN_AUCTION_FAILED /* 3501 */:
                if (lowerCase.equals("mz")) {
                    c10 = 158;
                    break;
                }
                break;
            case IronSourceConstants.BN_DO_INSTANCE_NOT_FOUND_IN_DESTROY /* 3507 */:
                if (lowerCase.equals("na")) {
                    c10 = 159;
                    break;
                }
                break;
            case 3509:
                if (lowerCase.equals("nc")) {
                    c10 = 160;
                    break;
                }
                break;
            case IronSourceConstants.BN_AUCTION_RESPONSE_WATERFALL /* 3511 */:
                if (lowerCase.equals("ne")) {
                    c10 = 161;
                    break;
                }
                break;
            case 3512:
                if (lowerCase.equals("nf")) {
                    c10 = 162;
                    break;
                }
                break;
            case 3513:
                if (lowerCase.equals("ng")) {
                    c10 = 163;
                    break;
                }
                break;
            case 3515:
                if (lowerCase.equals("ni")) {
                    c10 = 164;
                    break;
                }
                break;
            case 3518:
                if (lowerCase.equals("nl")) {
                    c10 = 165;
                    break;
                }
                break;
            case IronSourceConstants.BN_COLLECT_TOKENS_COMPLETED /* 3521 */:
                if (lowerCase.equals("no")) {
                    c10 = 166;
                    break;
                }
                break;
            case IronSourceConstants.BN_COLLECT_TOKENS_FAILED /* 3522 */:
                if (lowerCase.equals("np")) {
                    c10 = 167;
                    break;
                }
                break;
            case 3524:
                if (lowerCase.equals("nr")) {
                    c10 = 168;
                    break;
                }
                break;
            case 3527:
                if (lowerCase.equals("nu")) {
                    c10 = 169;
                    break;
                }
                break;
            case 3532:
                if (lowerCase.equals("nz")) {
                    c10 = 170;
                    break;
                }
                break;
            case 3550:
                if (lowerCase.equals("om")) {
                    c10 = 171;
                    break;
                }
                break;
            case 3569:
                if (lowerCase.equals("pa")) {
                    c10 = 172;
                    break;
                }
                break;
            case 3573:
                if (lowerCase.equals("pe")) {
                    c10 = 173;
                    break;
                }
                break;
            case 3574:
                if (lowerCase.equals("pf")) {
                    c10 = 174;
                    break;
                }
                break;
            case 3575:
                if (lowerCase.equals("pg")) {
                    c10 = 175;
                    break;
                }
                break;
            case 3576:
                if (lowerCase.equals("ph")) {
                    c10 = 176;
                    break;
                }
                break;
            case 3579:
                if (lowerCase.equals("pk")) {
                    c10 = 177;
                    break;
                }
                break;
            case 3580:
                if (lowerCase.equals("pl")) {
                    c10 = 178;
                    break;
                }
                break;
            case 3581:
                if (lowerCase.equals("pm")) {
                    c10 = 179;
                    break;
                }
                break;
            case 3582:
                if (lowerCase.equals("pn")) {
                    c10 = 180;
                    break;
                }
                break;
            case 3586:
                if (lowerCase.equals("pr")) {
                    c10 = 181;
                    break;
                }
                break;
            case 3587:
                if (lowerCase.equals("ps")) {
                    c10 = 182;
                    break;
                }
                break;
            case 3588:
                if (lowerCase.equals("pt")) {
                    c10 = 183;
                    break;
                }
                break;
            case 3591:
                if (lowerCase.equals("pw")) {
                    c10 = 184;
                    break;
                }
                break;
            case 3593:
                if (lowerCase.equals("py")) {
                    c10 = 185;
                    break;
                }
                break;
            case 3600:
                if (lowerCase.equals("qa")) {
                    c10 = 186;
                    break;
                }
                break;
            case 3635:
                if (lowerCase.equals("re")) {
                    c10 = 187;
                    break;
                }
                break;
            case 3645:
                if (lowerCase.equals("ro")) {
                    c10 = 188;
                    break;
                }
                break;
            case 3649:
                if (lowerCase.equals("rs")) {
                    c10 = 189;
                    break;
                }
                break;
            case 3651:
                if (lowerCase.equals("ru")) {
                    c10 = 190;
                    break;
                }
                break;
            case 3653:
                if (lowerCase.equals("rw")) {
                    c10 = 191;
                    break;
                }
                break;
            case 3662:
                if (lowerCase.equals("sa")) {
                    c10 = 192;
                    break;
                }
                break;
            case 3663:
                if (lowerCase.equals("sb")) {
                    c10 = 193;
                    break;
                }
                break;
            case 3664:
                if (lowerCase.equals("sc")) {
                    c10 = 194;
                    break;
                }
                break;
            case 3665:
                if (lowerCase.equals(ge.f24566w0)) {
                    c10 = 195;
                    break;
                }
                break;
            case 3666:
                if (lowerCase.equals("se")) {
                    c10 = 196;
                    break;
                }
                break;
            case 3668:
                if (lowerCase.equals(ge.f24519g1)) {
                    c10 = 197;
                    break;
                }
                break;
            case 3669:
                if (lowerCase.equals("sh")) {
                    c10 = 198;
                    break;
                }
                break;
            case 3670:
                if (lowerCase.equals("si")) {
                    c10 = 199;
                    break;
                }
                break;
            case 3671:
                if (lowerCase.equals("sj")) {
                    c10 = 200;
                    break;
                }
                break;
            case 3672:
                if (lowerCase.equals("sk")) {
                    c10 = 201;
                    break;
                }
                break;
            case 3673:
                if (lowerCase.equals("sl")) {
                    c10 = 202;
                    break;
                }
                break;
            case 3674:
                if (lowerCase.equals("sm")) {
                    c10 = 203;
                    break;
                }
                break;
            case 3675:
                if (lowerCase.equals("sn")) {
                    c10 = 204;
                    break;
                }
                break;
            case 3676:
                if (lowerCase.equals("so")) {
                    c10 = 205;
                    break;
                }
                break;
            case 3679:
                if (lowerCase.equals("sr")) {
                    c10 = 206;
                    break;
                }
                break;
            case 3680:
                if (lowerCase.equals("ss")) {
                    c10 = 207;
                    break;
                }
                break;
            case 3681:
                if (lowerCase.equals("st")) {
                    c10 = 208;
                    break;
                }
                break;
            case 3683:
                if (lowerCase.equals("sv")) {
                    c10 = 209;
                    break;
                }
                break;
            case 3685:
                if (lowerCase.equals("sx")) {
                    c10 = 210;
                    break;
                }
                break;
            case 3686:
                if (lowerCase.equals("sy")) {
                    c10 = 211;
                    break;
                }
                break;
            case 3687:
                if (lowerCase.equals("sz")) {
                    c10 = 212;
                    break;
                }
                break;
            case 3695:
                if (lowerCase.equals("tc")) {
                    c10 = 213;
                    break;
                }
                break;
            case 3696:
                if (lowerCase.equals("td")) {
                    c10 = 214;
                    break;
                }
                break;
            case 3698:
                if (lowerCase.equals("tf")) {
                    c10 = 215;
                    break;
                }
                break;
            case 3699:
                if (lowerCase.equals("tg")) {
                    c10 = 216;
                    break;
                }
                break;
            case 3700:
                if (lowerCase.equals("th")) {
                    c10 = 217;
                    break;
                }
                break;
            case 3702:
                if (lowerCase.equals("tj")) {
                    c10 = 218;
                    break;
                }
                break;
            case 3703:
                if (lowerCase.equals("tk")) {
                    c10 = 219;
                    break;
                }
                break;
            case 3704:
                if (lowerCase.equals("tl")) {
                    c10 = 220;
                    break;
                }
                break;
            case 3705:
                if (lowerCase.equals("tm")) {
                    c10 = 221;
                    break;
                }
                break;
            case 3706:
                if (lowerCase.equals("tn")) {
                    c10 = 222;
                    break;
                }
                break;
            case 3707:
                if (lowerCase.equals("to")) {
                    c10 = 223;
                    break;
                }
                break;
            case 3710:
                if (lowerCase.equals("tr")) {
                    c10 = 224;
                    break;
                }
                break;
            case 3712:
                if (lowerCase.equals("tt")) {
                    c10 = 225;
                    break;
                }
                break;
            case 3714:
                if (lowerCase.equals("tv")) {
                    c10 = 226;
                    break;
                }
                break;
            case 3715:
                if (lowerCase.equals("tw")) {
                    c10 = 227;
                    break;
                }
                break;
            case 3718:
                if (lowerCase.equals("tz")) {
                    c10 = 228;
                    break;
                }
                break;
            case 3724:
                if (lowerCase.equals(ge.f24506c0)) {
                    c10 = 229;
                    break;
                }
                break;
            case 3730:
                if (lowerCase.equals("ug")) {
                    c10 = 230;
                    break;
                }
                break;
            case 3736:
                if (lowerCase.equals("um")) {
                    c10 = 231;
                    break;
                }
                break;
            case 3742:
                if (lowerCase.equals("us")) {
                    c10 = 232;
                    break;
                }
                break;
            case 3748:
                if (lowerCase.equals("uy")) {
                    c10 = 233;
                    break;
                }
                break;
            case 3749:
                if (lowerCase.equals("uz")) {
                    c10 = 234;
                    break;
                }
                break;
            case 3755:
                if (lowerCase.equals("va")) {
                    c10 = 235;
                    break;
                }
                break;
            case 3757:
                if (lowerCase.equals("vc")) {
                    c10 = 236;
                    break;
                }
                break;
            case 3759:
                if (lowerCase.equals("ve")) {
                    c10 = 237;
                    break;
                }
                break;
            case 3761:
                if (lowerCase.equals("vg")) {
                    c10 = 238;
                    break;
                }
                break;
            case 3763:
                if (lowerCase.equals("vi")) {
                    c10 = 239;
                    break;
                }
                break;
            case 3768:
                if (lowerCase.equals("vn")) {
                    c10 = 240;
                    break;
                }
                break;
            case 3775:
                if (lowerCase.equals("vu")) {
                    c10 = 241;
                    break;
                }
                break;
            case 3791:
                if (lowerCase.equals("wf")) {
                    c10 = 242;
                    break;
                }
                break;
            case 3804:
                if (lowerCase.equals("ws")) {
                    c10 = 243;
                    break;
                }
                break;
            case 3827:
                if (lowerCase.equals("xk")) {
                    c10 = 244;
                    break;
                }
                break;
            case 3852:
                if (lowerCase.equals("ye")) {
                    c10 = 245;
                    break;
                }
                break;
            case 3867:
                if (lowerCase.equals("yt")) {
                    c10 = 246;
                    break;
                }
                break;
            case 3879:
                if (lowerCase.equals("za")) {
                    c10 = 247;
                    break;
                }
                break;
            case 3891:
                if (lowerCase.equals("zm")) {
                    c10 = 248;
                    break;
                }
                break;
            case 3901:
                if (lowerCase.equals("zw")) {
                    c10 = 249;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return "🇦🇩";
            case 1:
                return "🇦🇪";
            case 2:
                return "🇦🇫";
            case 3:
                return "🇦🇬";
            case 4:
                return "🇦🇮";
            case 5:
                return "🇦🇱";
            case 6:
                return "🇦🇲";
            case 7:
                return "🇦🇴";
            case '\b':
                return "🇦🇶";
            case '\t':
                return "🇦🇷";
            case '\n':
                return "🇦🇸";
            case 11:
                return "🇦🇹";
            case '\f':
                return "🇦🇺";
            case '\r':
                return "🇦🇼";
            case 14:
                return "🇦🇽";
            case 15:
                return "🇦🇿";
            case 16:
                return "🇧🇦";
            case 17:
                return "🇧🇧";
            case 18:
                return "🇧🇩";
            case 19:
                return "🇧🇪";
            case 20:
                return "🇧🇫";
            case 21:
                return "🇧🇬";
            case 22:
                return "🇧🇭";
            case 23:
                return "🇧🇮";
            case 24:
                return "🇧🇯";
            case 25:
                return "🇧🇱";
            case 26:
                return "🇧🇲";
            case 27:
                return "🇧🇳";
            case 28:
                return "🇧🇴";
            case 29:
                return "🇧🇶";
            case 30:
                return "🇧🇷";
            case 31:
                return "🇧🇸";
            case ' ':
                return "🇧🇹";
            case '!':
                return "🇧🇻";
            case '\"':
                return "🇧🇼";
            case '#':
                return "🇧🇾";
            case '$':
                return "🇧🇿";
            case '%':
                return "🇨🇦";
            case '&':
                return "🇨🇨";
            case '\'':
                return "🇨🇩";
            case '(':
                return "🇨🇫";
            case ')':
                return "🇨🇬";
            case '*':
                return "🇨🇭";
            case '+':
                return "🇨🇮";
            case ',':
                return "🇨🇰";
            case '-':
                return "🇨🇱";
            case '.':
                return "🇨🇲";
            case '/':
                return "🇨🇳";
            case '0':
                return "🇨🇴";
            case '1':
                return "🇨🇷";
            case '2':
                return "🇨🇺";
            case '3':
                return "🇨🇻";
            case '4':
                return "🇨🇼";
            case '5':
                return "🇨🇽";
            case '6':
                return "🇨🇾";
            case '7':
                return "🇨🇿";
            case '8':
                return "🇩🇪";
            case '9':
                return "🇩🇯";
            case ':':
                return "🇩🇰";
            case ';':
                return "🇩🇲";
            case '<':
                return "🇩🇴";
            case '=':
                return "🇩🇿";
            case '>':
                return "🇪🇨";
            case '?':
                return "🇪🇪";
            case '@':
                return "🇪🇬";
            case 'A':
                return "🇪🇭";
            case 'B':
                return "🇪🇷";
            case 'C':
                return "🇪🇸";
            case 'D':
                return "🇪🇹";
            case 'E':
                return "🇫🇮";
            case 'F':
                return "🇫🇯";
            case 'G':
                return "🇫🇰";
            case 'H':
                return "🇫🇲";
            case 'I':
                return "🇫🇴";
            case 'J':
                return "🇫🇷";
            case 'K':
                return "🇬🇦";
            case 'L':
                return "🇬🇧";
            case 'M':
                return "🇬🇩";
            case 'N':
                return "🇬🇪";
            case 'O':
                return "🇬🇫";
            case 'P':
                return "🇬🇬";
            case 'Q':
                return "🇬🇭";
            case 'R':
                return "🇬🇮";
            case 'S':
                return "🇬🇱";
            case 'T':
                return "🇬🇲";
            case 'U':
                return "🇬🇳";
            case 'V':
                return "🇬🇵";
            case 'W':
                return "🇬🇶";
            case 'X':
                return "🇬🇷";
            case 'Y':
                return "🇬🇸";
            case 'Z':
                return "🇬🇹";
            case '[':
                return "🇬🇺";
            case '\\':
                return "🇬🇼";
            case ']':
                return "🇬🇾";
            case '^':
                return "🇭🇰";
            case '_':
                return "🇭🇲";
            case '`':
                return "🇭🇳";
            case 'a':
                return "🇭🇷";
            case 'b':
                return "🇭🇹";
            case 'c':
                return "🇭🇺";
            case 'd':
                return "🇮🇩";
            case 'e':
                return "🇮🇪";
            case 'f':
                return "🇮🇱";
            case 'g':
                return "🇮🇲";
            case 'h':
                return "🇮🇳";
            case 'i':
                return "🇮🇴";
            case 'j':
                return "🇮🇶";
            case 'k':
                return "🇮🇷";
            case 'l':
                return "🇮🇸";
            case 'm':
                return "🇮🇹";
            case 'n':
                return "🇯🇪";
            case 'o':
                return "🇯🇲";
            case 'p':
                return "🇯🇴";
            case 'q':
                return "🇯🇵";
            case 'r':
                return "🇰🇪";
            case 's':
                return "🇰🇬";
            case 't':
                return "🇰🇭";
            case 'u':
                return "🇰🇮";
            case 'v':
                return "🇰🇲";
            case 'w':
                return "🇰🇳";
            case 'x':
                return "🇰🇵";
            case 'y':
                return "🇰🇷";
            case 'z':
                return "🇰🇼";
            case '{':
                return "🇰🇾";
            case '|':
                return "🇰🇿";
            case '}':
                return "🇱🇦";
            case '~':
                return "🇱🇧";
            case 127:
                return "🇱🇨";
            case 128:
                return "🇱🇮";
            case EMPTY_TPAT_ERROR_VALUE:
                return "🇱🇰";
            case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                return "🇱🇷";
            case MRAID_JS_WRITE_FAILED_VALUE:
                return "🇱🇸";
            case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                return "🇱🇹";
            case OMSDK_JS_WRITE_FAILED_VALUE:
                return "🇱🇺";
            case STORE_REGION_CODE_ERROR_VALUE:
                return "🇱🇻";
            case INVALID_CONFIG_RESPONSE_VALUE:
                return "🇱🇾";
            case PRIVACY_URL_ERROR_VALUE:
                return "🇲🇦";
            case TPAT_RETRY_FAILED_VALUE:
                return "🇲🇨";
            case CONFIG_REFRESH_FAILED_VALUE:
                return "🇲🇩";
            case 139:
                return "🇲🇪";
            case IronSourceConstants.USING_CACHE_FOR_INIT_EVENT /* 140 */:
                return "🇲🇫";
            case 141:
                return "🇲🇬";
            case 142:
                return "🇲🇭";
            case 143:
                return "🇲🇰";
            case JSONParser.MODE_STRICTEST /* 144 */:
                return "🇲🇱";
            case 145:
                return "🇲🇲";
            case 146:
                return "🇲🇳";
            case 147:
                return "🇲🇴";
            case 148:
                return "🇲🇵";
            case 149:
                return "🇲🇶";
            case IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED /* 150 */:
                return "🇲🇷";
            case 151:
                return "🇲🇸";
            case 152:
                return "🇲🇹";
            case 153:
                return "🇲🇺";
            case 154:
                return "🇲🇻";
            case 155:
                return "🇲🇼";
            case 156:
                return "🇲🇽";
            case 157:
                return "🇲🇾";
            case 158:
                return "🇲🇿";
            case 159:
                return "🇳🇦";
            case 160:
                return "🇳🇨";
            case 161:
                return "🇳🇪";
            case 162:
                return "🇳🇫";
            case 163:
                return "🇳🇬";
            case 164:
                return "🇳🇮";
            case 165:
                return "🇳🇱";
            case 166:
                return "🇳🇴";
            case 167:
                return "🇳🇵";
            case 168:
                return "🇳🇷";
            case 169:
                return "🇳🇺";
            case 170:
                return "🇳🇿";
            case 171:
                return "🇴🇲";
            case 172:
                return "🇵🇦";
            case 173:
                return "🇵🇪";
            case 174:
                return "🇵🇫";
            case 175:
                return "🇵🇬";
            case 176:
                return "🇵🇭";
            case 177:
                return "🇵🇰";
            case 178:
                return "🇵🇱";
            case 179:
                return "🇵🇲";
            case SubsamplingScaleImageView.ORIENTATION_180 /* 180 */:
                return "🇵🇳";
            case 181:
                return "🇵🇷";
            case 182:
                return "🇵🇸";
            case 183:
                return "🇵🇹";
            case 184:
                return "🇵🇼";
            case 185:
                return "🇵🇾";
            case 186:
                return "🇶🇦";
            case 187:
                return "🇷🇪";
            case 188:
                return "🇷🇴";
            case 189:
                return "🇷🇸";
            case 190:
                return "🇷🇺";
            case 191:
                return "🇷🇼";
            case 192:
                return "🇸🇦";
            case 193:
                return "🇸🇧";
            case 194:
                return "🇸🇨";
            case 195:
                return "🇸🇩";
            case 196:
                return "🇸🇪";
            case 197:
                return "🇸🇬";
            case 198:
                return "🇸🇭";
            case 199:
                return "🇸🇮";
            case 200:
                return "🇸🇯";
            case 201:
                return "🇸🇰";
            case 202:
                return "🇸🇱";
            case 203:
                return "🇸🇲";
            case 204:
                return "🇸🇳";
            case 205:
                return "🇸🇴";
            case 206:
                return "🇸🇷";
            case 207:
                return "🇸🇸";
            case INVALID_BID_PAYLOAD_VALUE:
                return "🇸🇹";
            case INVALID_JSON_BID_PAYLOAD_VALUE:
                return "🇸🇻";
            case AD_NOT_LOADED_VALUE:
                return "🇸🇽";
            case 211:
                return "🇸🇾";
            case PLACEMENT_SLEEP_VALUE:
                return "🇸🇿";
            case INVALID_ADUNIT_BID_PAYLOAD_VALUE:
                return "🇹🇨";
            case INVALID_GZIP_BID_PAYLOAD_VALUE:
                return "🇹🇩";
            case AD_RESPONSE_EMPTY_VALUE:
                return "🇹🇫";
            case AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE:
                return "🇹🇬";
            case AD_RESPONSE_TIMED_OUT_VALUE:
                return "🇹🇭";
            case MRAID_JS_DOES_NOT_EXIST_VALUE:
                return "🇹🇯";
            case MRAID_JS_COPY_FAILED_VALUE:
                return "🇹🇰";
            case AD_RESPONSE_RETRY_AFTER_VALUE:
                return "🇹🇱";
            case AD_LOAD_FAIL_RETRY_AFTER_VALUE:
                return "🇹🇲";
            case INVALID_WATERFALL_PLACEMENT_ID_VALUE:
                return "🇹🇳";
            case STALE_CACHED_RESPONSE_VALUE:
                return "🇹🇴";
            case 224:
                return "🇹🇷";
            case 225:
                return "🇹🇹";
            case 226:
                return "🇹🇻";
            case 227:
                return "🇹🇼";
            case 228:
                return "🇹🇿";
            case 229:
                return "🇺🇦";
            case 230:
                return "🇺🇬";
            case 231:
                return "🇺🇲";
            case 232:
                return "🇺🇸";
            case 233:
                return "🇺🇾";
            case 234:
                return "🇺🇿";
            case 235:
                return "🇻🇦";
            case 236:
                return "🇻🇨";
            case 237:
                return "🇻🇪";
            case 238:
                return "🇻🇬";
            case 239:
                return "🇻🇮";
            case 240:
                return "🇻🇳";
            case 241:
                return "🇻🇺";
            case 242:
                return "🇼🇫";
            case 243:
                return "🇼🇸";
            case 244:
                return "🇽🇰";
            case 245:
                return "🇾🇪";
            case 246:
                return "🇾🇹";
            case 247:
                return "🇿🇦";
            case 248:
                return "🇿🇲";
            case 249:
                return "🇿🇼";
            default:
                return TokenAuthenticationScheme.SCHEME_DELIMITER;
        }
    }

    static int o(a aVar) {
        String lowerCase = aVar.s().toLowerCase();
        lowerCase.hashCode();
        char c10 = 65535;
        switch (lowerCase.hashCode()) {
            case 3107:
                if (lowerCase.equals("ad")) {
                    c10 = 0;
                    break;
                }
                break;
            case 3108:
                if (lowerCase.equals("ae")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3109:
                if (lowerCase.equals("af")) {
                    c10 = 2;
                    break;
                }
                break;
            case IronSourceConstants.BN_CALLBACK_LOAD_SUCCESS /* 3110 */:
                if (lowerCase.equals("ag")) {
                    c10 = 3;
                    break;
                }
                break;
            case IronSourceConstants.BN_CALLBACK_CLICK /* 3112 */:
                if (lowerCase.equals("ai")) {
                    c10 = 4;
                    break;
                }
                break;
            case IronSourceConstants.BN_CALLBACK_LEAVE_APP /* 3115 */:
                if (lowerCase.equals("al")) {
                    c10 = 5;
                    break;
                }
                break;
            case IronSourceConstants.BN_CALLBACK_RELOAD_SUCCESS /* 3116 */:
                if (lowerCase.equals("am")) {
                    c10 = 6;
                    break;
                }
                break;
            case 3118:
                if (lowerCase.equals("ao")) {
                    c10 = 7;
                    break;
                }
                break;
            case 3120:
                if (lowerCase.equals("aq")) {
                    c10 = '\b';
                    break;
                }
                break;
            case 3121:
                if (lowerCase.equals("ar")) {
                    c10 = '\t';
                    break;
                }
                break;
            case 3122:
                if (lowerCase.equals("as")) {
                    c10 = '\n';
                    break;
                }
                break;
            case 3123:
                if (lowerCase.equals("at")) {
                    c10 = 11;
                    break;
                }
                break;
            case 3124:
                if (lowerCase.equals("au")) {
                    c10 = '\f';
                    break;
                }
                break;
            case 3126:
                if (lowerCase.equals("aw")) {
                    c10 = '\r';
                    break;
                }
                break;
            case 3127:
                if (lowerCase.equals("ax")) {
                    c10 = 14;
                    break;
                }
                break;
            case 3129:
                if (lowerCase.equals("az")) {
                    c10 = 15;
                    break;
                }
                break;
            case 3135:
                if (lowerCase.equals("ba")) {
                    c10 = 16;
                    break;
                }
                break;
            case 3136:
                if (lowerCase.equals("bb")) {
                    c10 = 17;
                    break;
                }
                break;
            case 3138:
                if (lowerCase.equals("bd")) {
                    c10 = 18;
                    break;
                }
                break;
            case 3139:
                if (lowerCase.equals("be")) {
                    c10 = 19;
                    break;
                }
                break;
            case 3140:
                if (lowerCase.equals("bf")) {
                    c10 = 20;
                    break;
                }
                break;
            case 3141:
                if (lowerCase.equals("bg")) {
                    c10 = 21;
                    break;
                }
                break;
            case 3142:
                if (lowerCase.equals("bh")) {
                    c10 = 22;
                    break;
                }
                break;
            case 3143:
                if (lowerCase.equals("bi")) {
                    c10 = 23;
                    break;
                }
                break;
            case 3144:
                if (lowerCase.equals("bj")) {
                    c10 = 24;
                    break;
                }
                break;
            case 3146:
                if (lowerCase.equals("bl")) {
                    c10 = 25;
                    break;
                }
                break;
            case 3147:
                if (lowerCase.equals("bm")) {
                    c10 = 26;
                    break;
                }
                break;
            case 3148:
                if (lowerCase.equals("bn")) {
                    c10 = 27;
                    break;
                }
                break;
            case 3149:
                if (lowerCase.equals("bo")) {
                    c10 = 28;
                    break;
                }
                break;
            case 3152:
                if (lowerCase.equals("br")) {
                    c10 = 29;
                    break;
                }
                break;
            case 3153:
                if (lowerCase.equals("bs")) {
                    c10 = 30;
                    break;
                }
                break;
            case 3154:
                if (lowerCase.equals("bt")) {
                    c10 = 31;
                    break;
                }
                break;
            case 3157:
                if (lowerCase.equals("bw")) {
                    c10 = ' ';
                    break;
                }
                break;
            case 3159:
                if (lowerCase.equals(BoxOrder.FIELD_BY)) {
                    c10 = '!';
                    break;
                }
                break;
            case 3160:
                if (lowerCase.equals("bz")) {
                    c10 = '\"';
                    break;
                }
                break;
            case 3166:
                if (lowerCase.equals("ca")) {
                    c10 = '#';
                    break;
                }
                break;
            case 3168:
                if (lowerCase.equals("cc")) {
                    c10 = '$';
                    break;
                }
                break;
            case 3169:
                if (lowerCase.equals("cd")) {
                    c10 = '%';
                    break;
                }
                break;
            case 3171:
                if (lowerCase.equals("cf")) {
                    c10 = '&';
                    break;
                }
                break;
            case 3172:
                if (lowerCase.equals("cg")) {
                    c10 = '\'';
                    break;
                }
                break;
            case 3173:
                if (lowerCase.equals("ch")) {
                    c10 = '(';
                    break;
                }
                break;
            case 3174:
                if (lowerCase.equals("ci")) {
                    c10 = ')';
                    break;
                }
                break;
            case 3176:
                if (lowerCase.equals("ck")) {
                    c10 = '*';
                    break;
                }
                break;
            case 3177:
                if (lowerCase.equals("cl")) {
                    c10 = '+';
                    break;
                }
                break;
            case 3178:
                if (lowerCase.equals("cm")) {
                    c10 = ',';
                    break;
                }
                break;
            case 3179:
                if (lowerCase.equals("cn")) {
                    c10 = '-';
                    break;
                }
                break;
            case 3180:
                if (lowerCase.equals("co")) {
                    c10 = '.';
                    break;
                }
                break;
            case 3183:
                if (lowerCase.equals("cr")) {
                    c10 = '/';
                    break;
                }
                break;
            case 3186:
                if (lowerCase.equals("cu")) {
                    c10 = '0';
                    break;
                }
                break;
            case 3187:
                if (lowerCase.equals("cv")) {
                    c10 = '1';
                    break;
                }
                break;
            case 3188:
                if (lowerCase.equals("cw")) {
                    c10 = '2';
                    break;
                }
                break;
            case 3189:
                if (lowerCase.equals("cx")) {
                    c10 = '3';
                    break;
                }
                break;
            case 3190:
                if (lowerCase.equals("cy")) {
                    c10 = '4';
                    break;
                }
                break;
            case 3191:
                if (lowerCase.equals("cz")) {
                    c10 = '5';
                    break;
                }
                break;
            case IronSourceConstants.BN_CALLBACK_RELOAD_ERROR /* 3201 */:
                if (lowerCase.equals("de")) {
                    c10 = '6';
                    break;
                }
                break;
            case 3206:
                if (lowerCase.equals("dj")) {
                    c10 = '7';
                    break;
                }
                break;
            case 3207:
                if (lowerCase.equals("dk")) {
                    c10 = '8';
                    break;
                }
                break;
            case 3209:
                if (lowerCase.equals("dm")) {
                    c10 = '9';
                    break;
                }
                break;
            case 3211:
                if (lowerCase.equals(ge.f24558t1)) {
                    c10 = ':';
                    break;
                }
                break;
            case 3222:
                if (lowerCase.equals("dz")) {
                    c10 = ';';
                    break;
                }
                break;
            case 3230:
                if (lowerCase.equals("ec")) {
                    c10 = '<';
                    break;
                }
                break;
            case 3232:
                if (lowerCase.equals("ee")) {
                    c10 = cc.T;
                    break;
                }
                break;
            case 3234:
                if (lowerCase.equals("eg")) {
                    c10 = '>';
                    break;
                }
                break;
            case 3245:
                if (lowerCase.equals("er")) {
                    c10 = '?';
                    break;
                }
                break;
            case 3246:
                if (lowerCase.equals("es")) {
                    c10 = '@';
                    break;
                }
                break;
            case 3247:
                if (lowerCase.equals("et")) {
                    c10 = 'A';
                    break;
                }
                break;
            case 3267:
                if (lowerCase.equals("fi")) {
                    c10 = 'B';
                    break;
                }
                break;
            case 3268:
                if (lowerCase.equals("fj")) {
                    c10 = 'C';
                    break;
                }
                break;
            case 3269:
                if (lowerCase.equals("fk")) {
                    c10 = 'D';
                    break;
                }
                break;
            case 3271:
                if (lowerCase.equals("fm")) {
                    c10 = 'E';
                    break;
                }
                break;
            case 3273:
                if (lowerCase.equals("fo")) {
                    c10 = 'F';
                    break;
                }
                break;
            case 3276:
                if (lowerCase.equals("fr")) {
                    c10 = 'G';
                    break;
                }
                break;
            case 3290:
                if (lowerCase.equals("ga")) {
                    c10 = 'H';
                    break;
                }
                break;
            case 3291:
                if (lowerCase.equals("gb")) {
                    c10 = 'I';
                    break;
                }
                break;
            case 3293:
                if (lowerCase.equals("gd")) {
                    c10 = 'J';
                    break;
                }
                break;
            case 3294:
                if (lowerCase.equals("ge")) {
                    c10 = 'K';
                    break;
                }
                break;
            case 3295:
                if (lowerCase.equals("gf")) {
                    c10 = 'L';
                    break;
                }
                break;
            case 3296:
                if (lowerCase.equals("gg")) {
                    c10 = 'M';
                    break;
                }
                break;
            case 3297:
                if (lowerCase.equals("gh")) {
                    c10 = 'N';
                    break;
                }
                break;
            case 3298:
                if (lowerCase.equals("gi")) {
                    c10 = 'O';
                    break;
                }
                break;
            case IronSourceConstants.BN_INSTANCE_RELOAD_ERROR /* 3301 */:
                if (lowerCase.equals("gl")) {
                    c10 = 'P';
                    break;
                }
                break;
            case IronSourceConstants.BN_INSTANCE_PRESENT_SCREEN /* 3302 */:
                if (lowerCase.equals("gm")) {
                    c10 = 'Q';
                    break;
                }
                break;
            case IronSourceConstants.BN_INSTANCE_DISMISS_SCREEN /* 3303 */:
                if (lowerCase.equals("gn")) {
                    c10 = 'R';
                    break;
                }
                break;
            case 3305:
                if (lowerCase.equals("gp")) {
                    c10 = 'S';
                    break;
                }
                break;
            case 3306:
                if (lowerCase.equals("gq")) {
                    c10 = 'T';
                    break;
                }
                break;
            case IronSourceConstants.BN_INSTANCE_RELOAD_NO_FILL /* 3307 */:
                if (lowerCase.equals("gr")) {
                    c10 = 'U';
                    break;
                }
                break;
            case 3309:
                if (lowerCase.equals("gt")) {
                    c10 = 'V';
                    break;
                }
                break;
            case 3310:
                if (lowerCase.equals("gu")) {
                    c10 = 'W';
                    break;
                }
                break;
            case 3312:
                if (lowerCase.equals("gw")) {
                    c10 = 'X';
                    break;
                }
                break;
            case 3314:
                if (lowerCase.equals("gy")) {
                    c10 = 'Y';
                    break;
                }
                break;
            case 3331:
                if (lowerCase.equals("hk")) {
                    c10 = 'Z';
                    break;
                }
                break;
            case 3334:
                if (lowerCase.equals("hn")) {
                    c10 = '[';
                    break;
                }
                break;
            case 3338:
                if (lowerCase.equals("hr")) {
                    c10 = '\\';
                    break;
                }
                break;
            case 3340:
                if (lowerCase.equals("ht")) {
                    c10 = ']';
                    break;
                }
                break;
            case 3341:
                if (lowerCase.equals("hu")) {
                    c10 = '^';
                    break;
                }
                break;
            case 3355:
                if (lowerCase.equals("id")) {
                    c10 = '_';
                    break;
                }
                break;
            case 3356:
                if (lowerCase.equals("ie")) {
                    c10 = '`';
                    break;
                }
                break;
            case 3363:
                if (lowerCase.equals("il")) {
                    c10 = 'a';
                    break;
                }
                break;
            case 3364:
                if (lowerCase.equals("im")) {
                    c10 = 'b';
                    break;
                }
                break;
            case 3365:
                if (lowerCase.equals("in")) {
                    c10 = 'c';
                    break;
                }
                break;
            case 3366:
                if (lowerCase.equals("io")) {
                    c10 = 'd';
                    break;
                }
                break;
            case 3368:
                if (lowerCase.equals("iq")) {
                    c10 = 'e';
                    break;
                }
                break;
            case 3369:
                if (lowerCase.equals("ir")) {
                    c10 = 'f';
                    break;
                }
                break;
            case 3370:
                if (lowerCase.equals("is")) {
                    c10 = 'g';
                    break;
                }
                break;
            case 3371:
                if (lowerCase.equals("it")) {
                    c10 = 'h';
                    break;
                }
                break;
            case 3387:
                if (lowerCase.equals("je")) {
                    c10 = 'i';
                    break;
                }
                break;
            case 3395:
                if (lowerCase.equals("jm")) {
                    c10 = 'j';
                    break;
                }
                break;
            case 3397:
                if (lowerCase.equals("jo")) {
                    c10 = 'k';
                    break;
                }
                break;
            case 3398:
                if (lowerCase.equals("jp")) {
                    c10 = 'l';
                    break;
                }
                break;
            case 3418:
                if (lowerCase.equals("ke")) {
                    c10 = 'm';
                    break;
                }
                break;
            case 3420:
                if (lowerCase.equals("kg")) {
                    c10 = 'n';
                    break;
                }
                break;
            case 3421:
                if (lowerCase.equals("kh")) {
                    c10 = 'o';
                    break;
                }
                break;
            case 3422:
                if (lowerCase.equals("ki")) {
                    c10 = 'p';
                    break;
                }
                break;
            case 3426:
                if (lowerCase.equals("km")) {
                    c10 = 'q';
                    break;
                }
                break;
            case 3427:
                if (lowerCase.equals("kn")) {
                    c10 = 'r';
                    break;
                }
                break;
            case 3429:
                if (lowerCase.equals("kp")) {
                    c10 = 's';
                    break;
                }
                break;
            case 3431:
                if (lowerCase.equals("kr")) {
                    c10 = 't';
                    break;
                }
                break;
            case 3436:
                if (lowerCase.equals("kw")) {
                    c10 = 'u';
                    break;
                }
                break;
            case 3438:
                if (lowerCase.equals("ky")) {
                    c10 = 'v';
                    break;
                }
                break;
            case 3439:
                if (lowerCase.equals("kz")) {
                    c10 = 'w';
                    break;
                }
                break;
            case 3445:
                if (lowerCase.equals("la")) {
                    c10 = 'x';
                    break;
                }
                break;
            case 3446:
                if (lowerCase.equals("lb")) {
                    c10 = 'y';
                    break;
                }
                break;
            case 3447:
                if (lowerCase.equals("lc")) {
                    c10 = 'z';
                    break;
                }
                break;
            case 3453:
                if (lowerCase.equals("li")) {
                    c10 = '{';
                    break;
                }
                break;
            case 3455:
                if (lowerCase.equals("lk")) {
                    c10 = '|';
                    break;
                }
                break;
            case 3462:
                if (lowerCase.equals("lr")) {
                    c10 = '}';
                    break;
                }
                break;
            case 3463:
                if (lowerCase.equals("ls")) {
                    c10 = '~';
                    break;
                }
                break;
            case 3464:
                if (lowerCase.equals("lt")) {
                    c10 = 127;
                    break;
                }
                break;
            case 3465:
                if (lowerCase.equals("lu")) {
                    c10 = 128;
                    break;
                }
                break;
            case 3466:
                if (lowerCase.equals("lv")) {
                    c10 = 129;
                    break;
                }
                break;
            case 3469:
                if (lowerCase.equals("ly")) {
                    c10 = 130;
                    break;
                }
                break;
            case 3476:
                if (lowerCase.equals("ma")) {
                    c10 = 131;
                    break;
                }
                break;
            case 3478:
                if (lowerCase.equals("mc")) {
                    c10 = 132;
                    break;
                }
                break;
            case 3479:
                if (lowerCase.equals(ge.f24559u)) {
                    c10 = 133;
                    break;
                }
                break;
            case 3480:
                if (lowerCase.equals("me")) {
                    c10 = 134;
                    break;
                }
                break;
            case 3481:
                if (lowerCase.equals("mf")) {
                    c10 = 135;
                    break;
                }
                break;
            case 3482:
                if (lowerCase.equals("mg")) {
                    c10 = 136;
                    break;
                }
                break;
            case 3483:
                if (lowerCase.equals("mh")) {
                    c10 = 137;
                    break;
                }
                break;
            case 3486:
                if (lowerCase.equals("mk")) {
                    c10 = 138;
                    break;
                }
                break;
            case 3487:
                if (lowerCase.equals("ml")) {
                    c10 = 139;
                    break;
                }
                break;
            case 3488:
                if (lowerCase.equals("mm")) {
                    c10 = 140;
                    break;
                }
                break;
            case 3489:
                if (lowerCase.equals("mn")) {
                    c10 = 141;
                    break;
                }
                break;
            case 3490:
                if (lowerCase.equals("mo")) {
                    c10 = 142;
                    break;
                }
                break;
            case 3491:
                if (lowerCase.equals("mp")) {
                    c10 = 143;
                    break;
                }
                break;
            case 3492:
                if (lowerCase.equals("mq")) {
                    c10 = 144;
                    break;
                }
                break;
            case 3493:
                if (lowerCase.equals("mr")) {
                    c10 = 145;
                    break;
                }
                break;
            case 3494:
                if (lowerCase.equals("ms")) {
                    c10 = 146;
                    break;
                }
                break;
            case 3495:
                if (lowerCase.equals(ge.X0)) {
                    c10 = 147;
                    break;
                }
                break;
            case 3496:
                if (lowerCase.equals("mu")) {
                    c10 = 148;
                    break;
                }
                break;
            case 3497:
                if (lowerCase.equals("mv")) {
                    c10 = 149;
                    break;
                }
                break;
            case 3498:
                if (lowerCase.equals("mw")) {
                    c10 = 150;
                    break;
                }
                break;
            case 3499:
                if (lowerCase.equals("mx")) {
                    c10 = 151;
                    break;
                }
                break;
            case IronSourceConstants.BN_AUCTION_REQUEST /* 3500 */:
                if (lowerCase.equals("my")) {
                    c10 = 152;
                    break;
                }
                break;
            case IronSourceConstants.BN_AUCTION_FAILED /* 3501 */:
                if (lowerCase.equals("mz")) {
                    c10 = 153;
                    break;
                }
                break;
            case IronSourceConstants.BN_DO_INSTANCE_NOT_FOUND_IN_DESTROY /* 3507 */:
                if (lowerCase.equals("na")) {
                    c10 = 154;
                    break;
                }
                break;
            case 3509:
                if (lowerCase.equals("nc")) {
                    c10 = 155;
                    break;
                }
                break;
            case IronSourceConstants.BN_AUCTION_RESPONSE_WATERFALL /* 3511 */:
                if (lowerCase.equals("ne")) {
                    c10 = 156;
                    break;
                }
                break;
            case 3512:
                if (lowerCase.equals("nf")) {
                    c10 = 157;
                    break;
                }
                break;
            case 3513:
                if (lowerCase.equals("ng")) {
                    c10 = 158;
                    break;
                }
                break;
            case 3515:
                if (lowerCase.equals("ni")) {
                    c10 = 159;
                    break;
                }
                break;
            case 3518:
                if (lowerCase.equals("nl")) {
                    c10 = 160;
                    break;
                }
                break;
            case IronSourceConstants.BN_COLLECT_TOKENS_COMPLETED /* 3521 */:
                if (lowerCase.equals("no")) {
                    c10 = 161;
                    break;
                }
                break;
            case IronSourceConstants.BN_COLLECT_TOKENS_FAILED /* 3522 */:
                if (lowerCase.equals("np")) {
                    c10 = 162;
                    break;
                }
                break;
            case 3524:
                if (lowerCase.equals("nr")) {
                    c10 = 163;
                    break;
                }
                break;
            case 3527:
                if (lowerCase.equals("nu")) {
                    c10 = 164;
                    break;
                }
                break;
            case 3532:
                if (lowerCase.equals("nz")) {
                    c10 = 165;
                    break;
                }
                break;
            case 3550:
                if (lowerCase.equals("om")) {
                    c10 = 166;
                    break;
                }
                break;
            case 3569:
                if (lowerCase.equals("pa")) {
                    c10 = 167;
                    break;
                }
                break;
            case 3573:
                if (lowerCase.equals("pe")) {
                    c10 = 168;
                    break;
                }
                break;
            case 3574:
                if (lowerCase.equals("pf")) {
                    c10 = 169;
                    break;
                }
                break;
            case 3575:
                if (lowerCase.equals("pg")) {
                    c10 = 170;
                    break;
                }
                break;
            case 3576:
                if (lowerCase.equals("ph")) {
                    c10 = 171;
                    break;
                }
                break;
            case 3579:
                if (lowerCase.equals("pk")) {
                    c10 = 172;
                    break;
                }
                break;
            case 3580:
                if (lowerCase.equals("pl")) {
                    c10 = 173;
                    break;
                }
                break;
            case 3581:
                if (lowerCase.equals("pm")) {
                    c10 = 174;
                    break;
                }
                break;
            case 3582:
                if (lowerCase.equals("pn")) {
                    c10 = 175;
                    break;
                }
                break;
            case 3586:
                if (lowerCase.equals("pr")) {
                    c10 = 176;
                    break;
                }
                break;
            case 3587:
                if (lowerCase.equals("ps")) {
                    c10 = 177;
                    break;
                }
                break;
            case 3588:
                if (lowerCase.equals("pt")) {
                    c10 = 178;
                    break;
                }
                break;
            case 3591:
                if (lowerCase.equals("pw")) {
                    c10 = 179;
                    break;
                }
                break;
            case 3593:
                if (lowerCase.equals("py")) {
                    c10 = 180;
                    break;
                }
                break;
            case 3600:
                if (lowerCase.equals("qa")) {
                    c10 = 181;
                    break;
                }
                break;
            case 3635:
                if (lowerCase.equals("re")) {
                    c10 = 182;
                    break;
                }
                break;
            case 3645:
                if (lowerCase.equals("ro")) {
                    c10 = 183;
                    break;
                }
                break;
            case 3649:
                if (lowerCase.equals("rs")) {
                    c10 = 184;
                    break;
                }
                break;
            case 3651:
                if (lowerCase.equals("ru")) {
                    c10 = 185;
                    break;
                }
                break;
            case 3653:
                if (lowerCase.equals("rw")) {
                    c10 = 186;
                    break;
                }
                break;
            case 3662:
                if (lowerCase.equals("sa")) {
                    c10 = 187;
                    break;
                }
                break;
            case 3663:
                if (lowerCase.equals("sb")) {
                    c10 = 188;
                    break;
                }
                break;
            case 3664:
                if (lowerCase.equals("sc")) {
                    c10 = 189;
                    break;
                }
                break;
            case 3665:
                if (lowerCase.equals(ge.f24566w0)) {
                    c10 = 190;
                    break;
                }
                break;
            case 3666:
                if (lowerCase.equals("se")) {
                    c10 = 191;
                    break;
                }
                break;
            case 3668:
                if (lowerCase.equals(ge.f24519g1)) {
                    c10 = 192;
                    break;
                }
                break;
            case 3669:
                if (lowerCase.equals("sh")) {
                    c10 = 193;
                    break;
                }
                break;
            case 3670:
                if (lowerCase.equals("si")) {
                    c10 = 194;
                    break;
                }
                break;
            case 3672:
                if (lowerCase.equals("sk")) {
                    c10 = 195;
                    break;
                }
                break;
            case 3673:
                if (lowerCase.equals("sl")) {
                    c10 = 196;
                    break;
                }
                break;
            case 3674:
                if (lowerCase.equals("sm")) {
                    c10 = 197;
                    break;
                }
                break;
            case 3675:
                if (lowerCase.equals("sn")) {
                    c10 = 198;
                    break;
                }
                break;
            case 3676:
                if (lowerCase.equals("so")) {
                    c10 = 199;
                    break;
                }
                break;
            case 3679:
                if (lowerCase.equals("sr")) {
                    c10 = 200;
                    break;
                }
                break;
            case 3680:
                if (lowerCase.equals("ss")) {
                    c10 = 201;
                    break;
                }
                break;
            case 3681:
                if (lowerCase.equals("st")) {
                    c10 = 202;
                    break;
                }
                break;
            case 3683:
                if (lowerCase.equals("sv")) {
                    c10 = 203;
                    break;
                }
                break;
            case 3685:
                if (lowerCase.equals("sx")) {
                    c10 = 204;
                    break;
                }
                break;
            case 3686:
                if (lowerCase.equals("sy")) {
                    c10 = 205;
                    break;
                }
                break;
            case 3687:
                if (lowerCase.equals("sz")) {
                    c10 = 206;
                    break;
                }
                break;
            case 3695:
                if (lowerCase.equals("tc")) {
                    c10 = 207;
                    break;
                }
                break;
            case 3696:
                if (lowerCase.equals("td")) {
                    c10 = 208;
                    break;
                }
                break;
            case 3699:
                if (lowerCase.equals("tg")) {
                    c10 = 209;
                    break;
                }
                break;
            case 3700:
                if (lowerCase.equals("th")) {
                    c10 = 210;
                    break;
                }
                break;
            case 3702:
                if (lowerCase.equals("tj")) {
                    c10 = 211;
                    break;
                }
                break;
            case 3703:
                if (lowerCase.equals("tk")) {
                    c10 = 212;
                    break;
                }
                break;
            case 3704:
                if (lowerCase.equals("tl")) {
                    c10 = 213;
                    break;
                }
                break;
            case 3705:
                if (lowerCase.equals("tm")) {
                    c10 = 214;
                    break;
                }
                break;
            case 3706:
                if (lowerCase.equals("tn")) {
                    c10 = 215;
                    break;
                }
                break;
            case 3707:
                if (lowerCase.equals("to")) {
                    c10 = 216;
                    break;
                }
                break;
            case 3710:
                if (lowerCase.equals("tr")) {
                    c10 = 217;
                    break;
                }
                break;
            case 3712:
                if (lowerCase.equals("tt")) {
                    c10 = 218;
                    break;
                }
                break;
            case 3714:
                if (lowerCase.equals("tv")) {
                    c10 = 219;
                    break;
                }
                break;
            case 3715:
                if (lowerCase.equals("tw")) {
                    c10 = 220;
                    break;
                }
                break;
            case 3718:
                if (lowerCase.equals("tz")) {
                    c10 = 221;
                    break;
                }
                break;
            case 3724:
                if (lowerCase.equals(ge.f24506c0)) {
                    c10 = 222;
                    break;
                }
                break;
            case 3730:
                if (lowerCase.equals("ug")) {
                    c10 = 223;
                    break;
                }
                break;
            case 3742:
                if (lowerCase.equals("us")) {
                    c10 = 224;
                    break;
                }
                break;
            case 3748:
                if (lowerCase.equals("uy")) {
                    c10 = 225;
                    break;
                }
                break;
            case 3749:
                if (lowerCase.equals("uz")) {
                    c10 = 226;
                    break;
                }
                break;
            case 3755:
                if (lowerCase.equals("va")) {
                    c10 = 227;
                    break;
                }
                break;
            case 3757:
                if (lowerCase.equals("vc")) {
                    c10 = 228;
                    break;
                }
                break;
            case 3759:
                if (lowerCase.equals("ve")) {
                    c10 = 229;
                    break;
                }
                break;
            case 3761:
                if (lowerCase.equals("vg")) {
                    c10 = 230;
                    break;
                }
                break;
            case 3763:
                if (lowerCase.equals("vi")) {
                    c10 = 231;
                    break;
                }
                break;
            case 3768:
                if (lowerCase.equals("vn")) {
                    c10 = 232;
                    break;
                }
                break;
            case 3775:
                if (lowerCase.equals("vu")) {
                    c10 = 233;
                    break;
                }
                break;
            case 3791:
                if (lowerCase.equals("wf")) {
                    c10 = 234;
                    break;
                }
                break;
            case 3804:
                if (lowerCase.equals("ws")) {
                    c10 = 235;
                    break;
                }
                break;
            case 3827:
                if (lowerCase.equals("xk")) {
                    c10 = 236;
                    break;
                }
                break;
            case 3852:
                if (lowerCase.equals("ye")) {
                    c10 = 237;
                    break;
                }
                break;
            case 3867:
                if (lowerCase.equals("yt")) {
                    c10 = 238;
                    break;
                }
                break;
            case 3879:
                if (lowerCase.equals("za")) {
                    c10 = 239;
                    break;
                }
                break;
            case 3891:
                if (lowerCase.equals("zm")) {
                    c10 = 240;
                    break;
                }
                break;
            case 3901:
                if (lowerCase.equals("zw")) {
                    c10 = 241;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return R$drawable.flag_andorra;
            case 1:
                return R$drawable.flag_uae;
            case 2:
                return R$drawable.flag_afghanistan;
            case 3:
                return R$drawable.flag_antigua_and_barbuda;
            case 4:
                return R$drawable.flag_anguilla;
            case 5:
                return R$drawable.flag_albania;
            case 6:
                return R$drawable.flag_armenia;
            case 7:
                return R$drawable.flag_angola;
            case '\b':
                return R$drawable.flag_antarctica;
            case '\t':
                return R$drawable.flag_argentina;
            case '\n':
                return R$drawable.flag_american_samoa;
            case 11:
                return R$drawable.flag_austria;
            case '\f':
                return R$drawable.flag_australia;
            case '\r':
                return R$drawable.flag_aruba;
            case 14:
                return R$drawable.flag_aland;
            case 15:
                return R$drawable.flag_azerbaijan;
            case 16:
                return R$drawable.flag_bosnia;
            case 17:
                return R$drawable.flag_barbados;
            case 18:
                return R$drawable.flag_bangladesh;
            case 19:
                return R$drawable.flag_belgium;
            case 20:
                return R$drawable.flag_burkina_faso;
            case 21:
                return R$drawable.flag_bulgaria;
            case 22:
                return R$drawable.flag_bahrain;
            case 23:
                return R$drawable.flag_burundi;
            case 24:
                return R$drawable.flag_benin;
            case 25:
                return R$drawable.flag_saint_barthelemy;
            case 26:
                return R$drawable.flag_bermuda;
            case 27:
                return R$drawable.flag_brunei;
            case 28:
                return R$drawable.flag_bolivia;
            case 29:
                return R$drawable.flag_brazil;
            case 30:
                return R$drawable.flag_bahamas;
            case 31:
                return R$drawable.flag_bhutan;
            case ' ':
                return R$drawable.flag_botswana;
            case '!':
                return R$drawable.flag_belarus;
            case '\"':
                return R$drawable.flag_belize;
            case '#':
                return R$drawable.flag_canada;
            case '$':
                return R$drawable.flag_cocos;
            case '%':
                return R$drawable.flag_democratic_republic_of_the_congo;
            case '&':
                return R$drawable.flag_central_african_republic;
            case '\'':
                return R$drawable.flag_republic_of_the_congo;
            case '(':
                return R$drawable.flag_switzerland;
            case ')':
                return R$drawable.flag_cote_divoire;
            case '*':
                return R$drawable.flag_cook_islands;
            case '+':
                return R$drawable.flag_chile;
            case ',':
                return R$drawable.flag_cameroon;
            case '-':
                return R$drawable.flag_china;
            case '.':
                return R$drawable.flag_colombia;
            case '/':
                return R$drawable.flag_costa_rica;
            case '0':
                return R$drawable.flag_cuba;
            case '1':
                return R$drawable.flag_cape_verde;
            case '2':
                return R$drawable.flag_curacao;
            case '3':
                return R$drawable.flag_christmas_island;
            case '4':
                return R$drawable.flag_cyprus;
            case '5':
                return R$drawable.flag_czech_republic;
            case '6':
                return R$drawable.flag_germany;
            case '7':
                return R$drawable.flag_djibouti;
            case '8':
                return R$drawable.flag_denmark;
            case '9':
                return R$drawable.flag_dominica;
            case ':':
                return R$drawable.flag_dominican_republic;
            case ';':
                return R$drawable.flag_algeria;
            case '<':
                return R$drawable.flag_ecuador;
            case '=':
                return R$drawable.flag_estonia;
            case '>':
                return R$drawable.flag_egypt;
            case '?':
                return R$drawable.flag_eritrea;
            case '@':
                return R$drawable.flag_spain;
            case 'A':
                return R$drawable.flag_ethiopia;
            case 'B':
                return R$drawable.flag_finland;
            case 'C':
                return R$drawable.flag_fiji;
            case 'D':
                return R$drawable.flag_falkland_islands;
            case 'E':
                return R$drawable.flag_micronesia;
            case 'F':
                return R$drawable.flag_faroe_islands;
            case 'G':
                return R$drawable.flag_france;
            case 'H':
                return R$drawable.flag_gabon;
            case 'I':
                return R$drawable.flag_united_kingdom;
            case 'J':
                return R$drawable.flag_grenada;
            case 'K':
                return R$drawable.flag_georgia;
            case 'L':
                return R$drawable.flag_guyane;
            case 'M':
                return R$drawable.flag_guernsey;
            case 'N':
                return R$drawable.flag_ghana;
            case 'O':
                return R$drawable.flag_gibraltar;
            case 'P':
                return R$drawable.flag_greenland;
            case 'Q':
                return R$drawable.flag_gambia;
            case 'R':
                return R$drawable.flag_guinea;
            case 'S':
                return R$drawable.flag_guadeloupe;
            case 'T':
                return R$drawable.flag_equatorial_guinea;
            case 'U':
                return R$drawable.flag_greece;
            case 'V':
                return R$drawable.flag_guatemala;
            case 'W':
                return R$drawable.flag_guam;
            case 'X':
                return R$drawable.flag_guinea_bissau;
            case 'Y':
                return R$drawable.flag_guyana;
            case 'Z':
                return R$drawable.flag_hong_kong;
            case '[':
                return R$drawable.flag_honduras;
            case '\\':
                return R$drawable.flag_croatia;
            case ']':
                return R$drawable.flag_haiti;
            case '^':
                return R$drawable.flag_hungary;
            case '_':
                return R$drawable.flag_indonesia;
            case '`':
                return R$drawable.flag_ireland;
            case 'a':
                return R$drawable.flag_israel;
            case 'b':
                return R$drawable.flag_isleof_man;
            case 'c':
                return R$drawable.flag_india;
            case 'd':
                return R$drawable.flag_british_indian_ocean_territory;
            case 'e':
                return R$drawable.flag_iraq_new;
            case 'f':
                return R$drawable.flag_iran;
            case 'g':
                return R$drawable.flag_iceland;
            case 'h':
                return R$drawable.flag_italy;
            case 'i':
                return R$drawable.flag_jersey;
            case 'j':
                return R$drawable.flag_jamaica;
            case 'k':
                return R$drawable.flag_jordan;
            case 'l':
                return R$drawable.flag_japan;
            case 'm':
                return R$drawable.flag_kenya;
            case 'n':
                return R$drawable.flag_kyrgyzstan;
            case 'o':
                return R$drawable.flag_cambodia;
            case 'p':
                return R$drawable.flag_kiribati;
            case 'q':
                return R$drawable.flag_comoros;
            case 'r':
                return R$drawable.flag_saint_kitts_and_nevis;
            case 's':
                return R$drawable.flag_north_korea;
            case 't':
                return R$drawable.flag_south_korea;
            case 'u':
                return R$drawable.flag_kuwait;
            case 'v':
                return R$drawable.flag_cayman_islands;
            case 'w':
                return R$drawable.flag_kazakhstan;
            case 'x':
                return R$drawable.flag_laos;
            case 'y':
                return R$drawable.flag_lebanon;
            case 'z':
                return R$drawable.flag_saint_lucia;
            case '{':
                return R$drawable.flag_liechtenstein;
            case '|':
                return R$drawable.flag_sri_lanka;
            case '}':
                return R$drawable.flag_liberia;
            case '~':
                return R$drawable.flag_lesotho;
            case 127:
                return R$drawable.flag_lithuania;
            case 128:
                return R$drawable.flag_luxembourg;
            case EMPTY_TPAT_ERROR_VALUE:
                return R$drawable.flag_latvia;
            case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                return R$drawable.flag_libya;
            case MRAID_JS_WRITE_FAILED_VALUE:
                return R$drawable.flag_morocco;
            case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
                return R$drawable.flag_monaco;
            case OMSDK_JS_WRITE_FAILED_VALUE:
                return R$drawable.flag_moldova;
            case STORE_REGION_CODE_ERROR_VALUE:
                return R$drawable.flag_of_montenegro;
            case INVALID_CONFIG_RESPONSE_VALUE:
                return R$drawable.flag_saint_martin;
            case PRIVACY_URL_ERROR_VALUE:
                return R$drawable.flag_madagascar;
            case TPAT_RETRY_FAILED_VALUE:
                return R$drawable.flag_marshall_islands;
            case CONFIG_REFRESH_FAILED_VALUE:
                return R$drawable.flag_macedonia;
            case 139:
                return R$drawable.flag_mali;
            case IronSourceConstants.USING_CACHE_FOR_INIT_EVENT /* 140 */:
                return R$drawable.flag_myanmar;
            case 141:
                return R$drawable.flag_mongolia;
            case 142:
                return R$drawable.flag_macao;
            case 143:
                return R$drawable.flag_northern_mariana_islands;
            case JSONParser.MODE_STRICTEST /* 144 */:
                return R$drawable.flag_martinique;
            case 145:
                return R$drawable.flag_mauritania;
            case 146:
                return R$drawable.flag_montserrat;
            case 147:
                return R$drawable.flag_malta;
            case 148:
                return R$drawable.flag_mauritius;
            case 149:
                return R$drawable.flag_maldives;
            case IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED /* 150 */:
                return R$drawable.flag_malawi;
            case 151:
                return R$drawable.flag_mexico;
            case 152:
                return R$drawable.flag_malaysia;
            case 153:
                return R$drawable.flag_mozambique;
            case 154:
                return R$drawable.flag_namibia;
            case 155:
                return R$drawable.flag_new_caledonia;
            case 156:
                return R$drawable.flag_niger;
            case 157:
                return R$drawable.flag_norfolk_island;
            case 158:
                return R$drawable.flag_nigeria;
            case 159:
                return R$drawable.flag_nicaragua;
            case 160:
                return R$drawable.flag_netherlands;
            case 161:
                return R$drawable.flag_norway;
            case 162:
                return R$drawable.flag_nepal;
            case 163:
                return R$drawable.flag_nauru;
            case 164:
                return R$drawable.flag_niue;
            case 165:
                return R$drawable.flag_new_zealand;
            case 166:
                return R$drawable.flag_oman;
            case 167:
                return R$drawable.flag_panama;
            case 168:
                return R$drawable.flag_peru;
            case 169:
                return R$drawable.flag_french_polynesia;
            case 170:
                return R$drawable.flag_papua_new_guinea;
            case 171:
                return R$drawable.flag_philippines;
            case 172:
                return R$drawable.flag_pakistan;
            case 173:
                return R$drawable.flag_poland;
            case 174:
                return R$drawable.flag_saint_pierre;
            case 175:
                return R$drawable.flag_pitcairn_islands;
            case 176:
                return R$drawable.flag_puerto_rico;
            case 177:
                return R$drawable.flag_palestine;
            case 178:
                return R$drawable.flag_portugal;
            case 179:
                return R$drawable.flag_palau;
            case SubsamplingScaleImageView.ORIENTATION_180 /* 180 */:
                return R$drawable.flag_paraguay;
            case 181:
                return R$drawable.flag_qatar;
            case 182:
                return R$drawable.flag_martinique;
            case 183:
                return R$drawable.flag_romania;
            case 184:
                return R$drawable.flag_serbia;
            case 185:
                return R$drawable.flag_russian_federation;
            case 186:
                return R$drawable.flag_rwanda;
            case 187:
                return R$drawable.flag_saudi_arabia;
            case 188:
                return R$drawable.flag_soloman_islands;
            case 189:
                return R$drawable.flag_seychelles;
            case 190:
                return R$drawable.flag_sudan;
            case 191:
                return R$drawable.flag_sweden;
            case 192:
                return R$drawable.flag_singapore;
            case 193:
                return R$drawable.flag_saint_helena;
            case 194:
                return R$drawable.flag_slovenia;
            case 195:
                return R$drawable.flag_slovakia;
            case 196:
                return R$drawable.flag_sierra_leone;
            case 197:
                return R$drawable.flag_san_marino;
            case 198:
                return R$drawable.flag_senegal;
            case 199:
                return R$drawable.flag_somalia;
            case 200:
                return R$drawable.flag_suriname;
            case 201:
                return R$drawable.flag_south_sudan;
            case 202:
                return R$drawable.flag_sao_tome_and_principe;
            case 203:
                return R$drawable.flag_el_salvador;
            case 204:
                return R$drawable.flag_sint_maarten;
            case 205:
                return R$drawable.flag_syria;
            case 206:
                return R$drawable.flag_swaziland;
            case 207:
                return R$drawable.flag_turks_and_caicos_islands;
            case INVALID_BID_PAYLOAD_VALUE:
                return R$drawable.flag_chad;
            case INVALID_JSON_BID_PAYLOAD_VALUE:
                return R$drawable.flag_togo;
            case AD_NOT_LOADED_VALUE:
                return R$drawable.flag_thailand;
            case 211:
                return R$drawable.flag_tajikistan;
            case PLACEMENT_SLEEP_VALUE:
                return R$drawable.flag_tokelau;
            case INVALID_ADUNIT_BID_PAYLOAD_VALUE:
                return R$drawable.flag_timor_leste;
            case INVALID_GZIP_BID_PAYLOAD_VALUE:
                return R$drawable.flag_turkmenistan;
            case AD_RESPONSE_EMPTY_VALUE:
                return R$drawable.flag_tunisia;
            case AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE:
                return R$drawable.flag_tonga;
            case AD_RESPONSE_TIMED_OUT_VALUE:
                return R$drawable.flag_turkey;
            case MRAID_JS_DOES_NOT_EXIST_VALUE:
                return R$drawable.flag_trinidad_and_tobago;
            case MRAID_JS_COPY_FAILED_VALUE:
                return R$drawable.flag_tuvalu;
            case AD_RESPONSE_RETRY_AFTER_VALUE:
                return R$drawable.flag_taiwan;
            case AD_LOAD_FAIL_RETRY_AFTER_VALUE:
                return R$drawable.flag_tanzania;
            case INVALID_WATERFALL_PLACEMENT_ID_VALUE:
                return R$drawable.flag_ukraine;
            case STALE_CACHED_RESPONSE_VALUE:
                return R$drawable.flag_uganda;
            case 224:
                return R$drawable.flag_united_states_of_america;
            case 225:
                return R$drawable.flag_uruguay;
            case 226:
                return R$drawable.flag_uzbekistan;
            case 227:
                return R$drawable.flag_vatican_city;
            case 228:
                return R$drawable.flag_saint_vicent_and_the_grenadines;
            case 229:
                return R$drawable.flag_venezuela;
            case 230:
                return R$drawable.flag_british_virgin_islands;
            case 231:
                return R$drawable.flag_us_virgin_islands;
            case 232:
                return R$drawable.flag_vietnam;
            case 233:
                return R$drawable.flag_vanuatu;
            case 234:
                return R$drawable.flag_wallis_and_futuna;
            case 235:
                return R$drawable.flag_samoa;
            case 236:
                return R$drawable.flag_kosovo;
            case 237:
                return R$drawable.flag_yemen;
            case 238:
                return R$drawable.flag_martinique;
            case 239:
                return R$drawable.flag_south_africa;
            case 240:
                return R$drawable.flag_zambia;
            case 241:
                return R$drawable.flag_zimbabwe;
            default:
                return R$drawable.flag_transparent;
        }
    }

    public static List<a> p() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a("ad", "376", "Andorra", f20625f));
        arrayList.add(new a("ae", "971", "United Arab Emirates (UAE)", f20625f));
        arrayList.add(new a("af", "93", "Afghanistan", f20625f));
        arrayList.add(new a("ag", "1", "Antigua and Barbuda", f20625f));
        arrayList.add(new a("ai", "1", "Anguilla", f20625f));
        arrayList.add(new a("al", "355", "Albania", f20625f));
        arrayList.add(new a("am", "374", "Armenia", f20625f));
        arrayList.add(new a("ao", "244", "Angola", f20625f));
        arrayList.add(new a("aq", "672", "Antarctica", f20625f));
        arrayList.add(new a("ar", "54", "Argentina", f20625f));
        arrayList.add(new a("as", "1", "American Samoa", f20625f));
        arrayList.add(new a("at", "43", "Austria", f20625f));
        arrayList.add(new a("au", "61", "Australia", f20625f));
        arrayList.add(new a("aw", "297", "Aruba", f20625f));
        arrayList.add(new a("ax", "358", "Åland Islands", f20625f));
        arrayList.add(new a("az", "994", "Azerbaijan", f20625f));
        arrayList.add(new a("ba", "387", "Bosnia And Herzegovina", f20625f));
        arrayList.add(new a("bb", "1", "Barbados", f20625f));
        arrayList.add(new a("bd", "880", "Bangladesh", f20625f));
        arrayList.add(new a("be", "32", "Belgium", f20625f));
        arrayList.add(new a("bf", "226", "Burkina Faso", f20625f));
        arrayList.add(new a("bg", "359", "Bulgaria", f20625f));
        arrayList.add(new a("bh", "973", "Bahrain", f20625f));
        arrayList.add(new a("bi", "257", "Burundi", f20625f));
        arrayList.add(new a("bj", "229", "Benin", f20625f));
        arrayList.add(new a("bl", "590", "Saint Barthélemy", f20625f));
        arrayList.add(new a("bm", "1", "Bermuda", f20625f));
        arrayList.add(new a("bn", "673", "Brunei Darussalam", f20625f));
        arrayList.add(new a("bo", "591", "Bolivia, Plurinational State Of", f20625f));
        arrayList.add(new a("br", "55", "Brazil", f20625f));
        arrayList.add(new a("bs", "1", "Bahamas", f20625f));
        arrayList.add(new a("bt", "975", "Bhutan", f20625f));
        arrayList.add(new a("bw", "267", "Botswana", f20625f));
        arrayList.add(new a(BoxOrder.FIELD_BY, "375", "Belarus", f20625f));
        arrayList.add(new a("bz", "501", "Belize", f20625f));
        arrayList.add(new a("ca", "1", "Canada", f20625f));
        arrayList.add(new a("cc", "61", "Cocos (keeling) Islands", f20625f));
        arrayList.add(new a("cd", "243", "Congo, The Democratic Republic Of The", f20625f));
        arrayList.add(new a("cf", "236", "Central African Republic", f20625f));
        arrayList.add(new a("cg", "242", "Congo", f20625f));
        arrayList.add(new a("ch", "41", "Switzerland", f20625f));
        arrayList.add(new a("ci", "225", "Côte D'ivoire", f20625f));
        arrayList.add(new a("ck", "682", "Cook Islands", f20625f));
        arrayList.add(new a("cl", "56", "Chile", f20625f));
        arrayList.add(new a("cm", "237", "Cameroon", f20625f));
        arrayList.add(new a("cn", "86", "China", f20625f));
        arrayList.add(new a("co", "57", "Colombia", f20625f));
        arrayList.add(new a("cr", "506", "Costa Rica", f20625f));
        arrayList.add(new a("cu", "53", "Cuba", f20625f));
        arrayList.add(new a("cv", "238", "Cape Verde", f20625f));
        arrayList.add(new a("cw", "599", "Curaçao", f20625f));
        arrayList.add(new a("cx", "61", "Christmas Island", f20625f));
        arrayList.add(new a("cy", "357", "Cyprus", f20625f));
        arrayList.add(new a("cz", "420", "Czech Republic", f20625f));
        arrayList.add(new a("de", "49", "Germany", f20625f));
        arrayList.add(new a("dj", "253", "Djibouti", f20625f));
        arrayList.add(new a("dk", "45", "Denmark", f20625f));
        arrayList.add(new a("dm", "1", "Dominica", f20625f));
        arrayList.add(new a(ge.f24558t1, "1", "Dominican Republic", f20625f));
        arrayList.add(new a("dz", "213", "Algeria", f20625f));
        arrayList.add(new a("ec", "593", "Ecuador", f20625f));
        arrayList.add(new a("ee", "372", "Estonia", f20625f));
        arrayList.add(new a("eg", "20", "Egypt", f20625f));
        arrayList.add(new a("er", "291", "Eritrea", f20625f));
        arrayList.add(new a("es", "34", "Spain", f20625f));
        arrayList.add(new a("et", "251", "Ethiopia", f20625f));
        arrayList.add(new a("fi", "358", "Finland", f20625f));
        arrayList.add(new a("fj", "679", "Fiji", f20625f));
        arrayList.add(new a("fk", "500", "Falkland Islands (malvinas)", f20625f));
        arrayList.add(new a("fm", "691", "Micronesia, Federated States Of", f20625f));
        arrayList.add(new a("fo", "298", "Faroe Islands", f20625f));
        arrayList.add(new a("fr", "33", "France", f20625f));
        arrayList.add(new a("ga", "241", "Gabon", f20625f));
        arrayList.add(new a("gb", "44", "United Kingdom", f20625f));
        arrayList.add(new a("gd", "1", "Grenada", f20625f));
        arrayList.add(new a("ge", "995", "Georgia", f20625f));
        arrayList.add(new a("gf", "594", "French Guyana", f20625f));
        arrayList.add(new a("gh", "233", "Ghana", f20625f));
        arrayList.add(new a("gi", "350", "Gibraltar", f20625f));
        arrayList.add(new a("gl", "299", "Greenland", f20625f));
        arrayList.add(new a("gm", "220", "Gambia", f20625f));
        arrayList.add(new a("gn", "224", "Guinea", f20625f));
        arrayList.add(new a("gp", "450", "Guadeloupe", f20625f));
        arrayList.add(new a("gq", "240", "Equatorial Guinea", f20625f));
        arrayList.add(new a("gr", PublicApiId.MULTIPLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS, "Greece", f20625f));
        arrayList.add(new a("gt", "502", "Guatemala", f20625f));
        arrayList.add(new a("gu", "1", "Guam", f20625f));
        arrayList.add(new a("gw", "245", "Guinea-bissau", f20625f));
        arrayList.add(new a("gy", "592", "Guyana", f20625f));
        arrayList.add(new a("hk", "852", "Hong Kong", f20625f));
        arrayList.add(new a("hn", "504", "Honduras", f20625f));
        arrayList.add(new a("hr", "385", "Croatia", f20625f));
        arrayList.add(new a("ht", "509", "Haiti", f20625f));
        arrayList.add(new a("hu", "36", "Hungary", f20625f));
        arrayList.add(new a("id", "62", "Indonesia", f20625f));
        arrayList.add(new a("ie", "353", "Ireland", f20625f));
        arrayList.add(new a("il", "972", "Israel", f20625f));
        arrayList.add(new a("im", "44", "Isle Of Man", f20625f));
        arrayList.add(new a("is", "354", "Iceland", f20625f));
        arrayList.add(new a("in", "91", "India", f20625f));
        arrayList.add(new a("io", "246", "British Indian Ocean Territory", f20625f));
        arrayList.add(new a("iq", "964", "Iraq", f20625f));
        arrayList.add(new a("ir", "98", "Iran, Islamic Republic Of", f20625f));
        arrayList.add(new a("it", "39", "Italy", f20625f));
        arrayList.add(new a("je", "44", "Jersey ", f20625f));
        arrayList.add(new a("jm", "1", "Jamaica", f20625f));
        arrayList.add(new a("jo", "962", "Jordan", f20625f));
        arrayList.add(new a("jp", "81", "Japan", f20625f));
        arrayList.add(new a("ke", "254", "Kenya", f20625f));
        arrayList.add(new a("kg", "996", "Kyrgyzstan", f20625f));
        arrayList.add(new a("kh", "855", "Cambodia", f20625f));
        arrayList.add(new a("ki", "686", "Kiribati", f20625f));
        arrayList.add(new a("km", "269", "Comoros", f20625f));
        arrayList.add(new a("kn", "1", "Saint Kitts and Nevis", f20625f));
        arrayList.add(new a("kp", "850", "North Korea", f20625f));
        arrayList.add(new a("kr", "82", "South Korea", f20625f));
        arrayList.add(new a("kw", "965", "Kuwait", f20625f));
        arrayList.add(new a("ky", "1", "Cayman Islands", f20625f));
        arrayList.add(new a("kz", io.f24811e, "Kazakhstan", f20625f));
        arrayList.add(new a("la", "856", "Lao People's Democratic Republic", f20625f));
        arrayList.add(new a("lb", "961", "Lebanon", f20625f));
        arrayList.add(new a("lc", "1", "Saint Lucia", f20625f));
        arrayList.add(new a("li", "423", "Liechtenstein", f20625f));
        arrayList.add(new a("lk", "94", "Sri Lanka", f20625f));
        arrayList.add(new a("lr", "231", "Liberia", f20625f));
        arrayList.add(new a("ls", "266", "Lesotho", f20625f));
        arrayList.add(new a("lt", "370", "Lithuania", f20625f));
        arrayList.add(new a("lu", "352", "Luxembourg", f20625f));
        arrayList.add(new a("lv", "371", "Latvia", f20625f));
        arrayList.add(new a("ly", "218", "Libya", f20625f));
        arrayList.add(new a("ma", "212", "Morocco", f20625f));
        arrayList.add(new a("mc", "377", "Monaco", f20625f));
        arrayList.add(new a(ge.f24559u, "373", "Moldova, Republic Of", f20625f));
        arrayList.add(new a("me", "382", "Montenegro", f20625f));
        arrayList.add(new a("mf", "590", "Saint Martin", f20625f));
        arrayList.add(new a("mg", "261", "Madagascar", f20625f));
        arrayList.add(new a("mh", "692", "Marshall Islands", f20625f));
        arrayList.add(new a("mk", "389", "Macedonia (FYROM)", f20625f));
        arrayList.add(new a("ml", "223", "Mali", f20625f));
        arrayList.add(new a("mm", "95", "Myanmar", f20625f));
        arrayList.add(new a("mn", "976", "Mongolia", f20625f));
        arrayList.add(new a("mo", "853", "Macau", f20625f));
        arrayList.add(new a("mp", "1", "Northern Mariana Islands", f20625f));
        arrayList.add(new a("mq", "596", "Martinique", f20625f));
        arrayList.add(new a("mr", "222", "Mauritania", f20625f));
        arrayList.add(new a("ms", "1", "Montserrat", f20625f));
        arrayList.add(new a(ge.X0, "356", "Malta", f20625f));
        arrayList.add(new a("mu", "230", "Mauritius", f20625f));
        arrayList.add(new a("mv", "960", "Maldives", f20625f));
        arrayList.add(new a("mw", "265", "Malawi", f20625f));
        arrayList.add(new a("mx", "52", "Mexico", f20625f));
        arrayList.add(new a("my", "60", "Malaysia", f20625f));
        arrayList.add(new a("mz", "258", "Mozambique", f20625f));
        arrayList.add(new a("na", "264", "Namibia", f20625f));
        arrayList.add(new a("nc", "687", "New Caledonia", f20625f));
        arrayList.add(new a("ne", "227", "Niger", f20625f));
        arrayList.add(new a("nf", "672", "Norfolk Islands", f20625f));
        arrayList.add(new a("ng", "234", "Nigeria", f20625f));
        arrayList.add(new a("ni", "505", "Nicaragua", f20625f));
        arrayList.add(new a("nl", PublicApiId.MULTIPLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS, "Netherlands", f20625f));
        arrayList.add(new a("no", "47", "Norway", f20625f));
        arrayList.add(new a("np", "977", "Nepal", f20625f));
        arrayList.add(new a("nr", "674", "Nauru", f20625f));
        arrayList.add(new a("nu", "683", "Niue", f20625f));
        arrayList.add(new a("nz", "64", "New Zealand", f20625f));
        arrayList.add(new a("om", "968", "Oman", f20625f));
        arrayList.add(new a("pa", "507", "Panama", f20625f));
        arrayList.add(new a("pe", "51", "Peru", f20625f));
        arrayList.add(new a("pf", "689", "French Polynesia", f20625f));
        arrayList.add(new a("pg", "675", "Papua New Guinea", f20625f));
        arrayList.add(new a("ph", "63", "Philippines", f20625f));
        arrayList.add(new a("pk", "92", "Pakistan", f20625f));
        arrayList.add(new a("pl", "48", "Poland", f20625f));
        arrayList.add(new a("pm", "508", "Saint Pierre And Miquelon", f20625f));
        arrayList.add(new a("pn", "870", "Pitcairn Islands", f20625f));
        arrayList.add(new a("pr", "1", "Puerto Rico", f20625f));
        arrayList.add(new a("ps", "970", "Palestine", f20625f));
        arrayList.add(new a("pt", "351", "Portugal", f20625f));
        arrayList.add(new a("pw", "680", "Palau", f20625f));
        arrayList.add(new a("py", "595", "Paraguay", f20625f));
        arrayList.add(new a("qa", "974", "Qatar", f20625f));
        arrayList.add(new a("re", "262", "Réunion", f20625f));
        arrayList.add(new a("ro", "40", "Romania", f20625f));
        arrayList.add(new a("rs", "381", "Serbia", f20625f));
        arrayList.add(new a("ru", io.f24811e, "Russian Federation", f20625f));
        arrayList.add(new a("rw", "250", "Rwanda", f20625f));
        arrayList.add(new a("sa", "966", "Saudi Arabia", f20625f));
        arrayList.add(new a("sb", "677", "Solomon Islands", f20625f));
        arrayList.add(new a("sc", "248", "Seychelles", f20625f));
        arrayList.add(new a(ge.f24566w0, "249", "Sudan", f20625f));
        arrayList.add(new a("se", "46", "Sweden", f20625f));
        arrayList.add(new a(ge.f24519g1, "65", "Singapore", f20625f));
        arrayList.add(new a("sh", "290", "Saint Helena, Ascension And Tristan Da Cunha", f20625f));
        arrayList.add(new a("si", "386", "Slovenia", f20625f));
        arrayList.add(new a("sk", "421", "Slovakia", f20625f));
        arrayList.add(new a("sl", "232", "Sierra Leone", f20625f));
        arrayList.add(new a("sm", "378", "San Marino", f20625f));
        arrayList.add(new a("sn", "221", "Senegal", f20625f));
        arrayList.add(new a("so", "252", "Somalia", f20625f));
        arrayList.add(new a("sr", "597", "Suriname", f20625f));
        arrayList.add(new a("ss", "211", "South Sudan", f20625f));
        arrayList.add(new a("st", "239", "Sao Tome And Principe", f20625f));
        arrayList.add(new a("sv", "503", "El Salvador", f20625f));
        arrayList.add(new a("sx", "1", "Sint Maarten", f20625f));
        arrayList.add(new a("sy", "963", "Syrian Arab Republic", f20625f));
        arrayList.add(new a("sz", "268", "Swaziland", f20625f));
        arrayList.add(new a("tc", "1", "Turks and Caicos Islands", f20625f));
        arrayList.add(new a("td", "235", "Chad", f20625f));
        arrayList.add(new a("tg", "228", "Togo", f20625f));
        arrayList.add(new a("th", "66", "Thailand", f20625f));
        arrayList.add(new a("tj", "992", "Tajikistan", f20625f));
        arrayList.add(new a("tk", "690", "Tokelau", f20625f));
        arrayList.add(new a("tl", "670", "Timor-leste", f20625f));
        arrayList.add(new a("tm", "993", "Turkmenistan", f20625f));
        arrayList.add(new a("tn", "216", "Tunisia", f20625f));
        arrayList.add(new a("to", "676", "Tonga", f20625f));
        arrayList.add(new a("tr", "90", "Turkey", f20625f));
        arrayList.add(new a("tt", "1", "Trinidad &amp; Tobago", f20625f));
        arrayList.add(new a("tv", "688", "Tuvalu", f20625f));
        arrayList.add(new a("tw", "886", "Taiwan", f20625f));
        arrayList.add(new a("tz", "255", "Tanzania, United Republic Of", f20625f));
        arrayList.add(new a(ge.f24506c0, "380", "Ukraine", f20625f));
        arrayList.add(new a("ug", "256", "Uganda", f20625f));
        arrayList.add(new a("us", "1", "United States", f20625f));
        arrayList.add(new a("uy", "598", "Uruguay", f20625f));
        arrayList.add(new a("uz", "998", "Uzbekistan", f20625f));
        arrayList.add(new a("va", "379", "Holy See (vatican City State)", f20625f));
        arrayList.add(new a("vc", "1", "Saint Vincent &amp; The Grenadines", f20625f));
        arrayList.add(new a("ve", "58", "Venezuela, Bolivarian Republic Of", f20625f));
        arrayList.add(new a("vg", "1", "British Virgin Islands", f20625f));
        arrayList.add(new a("vi", "1", "US Virgin Islands", f20625f));
        arrayList.add(new a("vn", "84", "Vietnam", f20625f));
        arrayList.add(new a("vu", "678", "Vanuatu", f20625f));
        arrayList.add(new a("wf", "681", "Wallis And Futuna", f20625f));
        arrayList.add(new a("ws", "685", "Samoa", f20625f));
        arrayList.add(new a("xk", "383", "Kosovo", f20625f));
        arrayList.add(new a("ye", "967", "Yemen", f20625f));
        arrayList.add(new a("yt", "262", "Mayotte", f20625f));
        arrayList.add(new a("za", PublicApiId.MULTIPLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_SCOPES_ACCOUNT_AUTHORITY, "South Africa", f20625f));
        arrayList.add(new a("zm", "260", "Zambia", f20625f));
        arrayList.add(new a("zw", "263", "Zimbabwe", f20625f));
        return arrayList;
    }

    public static List<a> q(Context context, CountryCodePicker.Language language) {
        List<a> list;
        CountryCodePicker.Language language2 = f20627h;
        if (language2 == null || language != language2 || (list = f20631l) == null || list.size() == 0) {
            x(context, language);
        }
        return f20631l;
    }

    public static String t(Context context, CountryCodePicker.Language language) {
        String str;
        CountryCodePicker.Language language2 = f20627h;
        if (language2 == null || language2 != language || (str = f20630k) == null || str.length() == 0) {
            x(context, language);
        }
        return f20630k;
    }

    public static String v(Context context, CountryCodePicker.Language language) {
        String str;
        CountryCodePicker.Language language2 = f20627h;
        if (language2 == null || language2 != language || (str = f20629j) == null || str.length() == 0) {
            x(context, language);
        }
        return f20629j;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static void x(android.content.Context r8, com.hbb20.CountryCodePicker.Language r9) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hbb20.a.x(android.content.Context, com.hbb20.CountryCodePicker$Language):void");
    }

    public void A(String str) {
        this.f20634c = str;
    }

    public void B(String str) {
        this.f20632a = str;
    }

    public void C(String str) {
        this.f20633b = str;
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(a aVar) {
        return Collator.getInstance().compare(r(), aVar.r());
    }

    public String l() {
        return this.f20635d;
    }

    public int n() {
        if (this.f20636e == -99) {
            this.f20636e = o(this);
        }
        return this.f20636e;
    }

    public String r() {
        return this.f20634c;
    }

    public String s() {
        return this.f20632a;
    }

    public String u() {
        return this.f20633b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean w(String str) {
        String lowerCase = str.toLowerCase();
        if (!b("Name", r(), lowerCase) && !b("NameCode", s(), lowerCase) && !b("PhoneCode", u(), lowerCase) && !b("EnglishName", l(), lowerCase)) {
            return false;
        }
        return true;
    }

    public void y() {
        try {
            String str = f20626g;
            Log.d(str, "Country->" + this.f20632a + ":" + this.f20633b + ":" + this.f20634c);
        } catch (NullPointerException unused) {
            Log.d(f20626g, "Null");
        }
    }

    public void z(String str) {
        this.f20635d = str;
    }

    public a(String str, String str2, String str3, int i10) {
        this.f20636e = f20625f;
        this.f20632a = str.toUpperCase(Locale.ROOT);
        this.f20633b = str2;
        this.f20634c = str3;
        this.f20636e = i10;
    }
}
