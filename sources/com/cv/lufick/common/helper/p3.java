package com.cv.lufick.common.helper;

import android.content.Context;
import android.text.TextUtils;
import com.cv.docscanner.R;
import com.cv.lufick.common.enums.DateFormatEnum;
import com.cv.lufick.common.enums.TimeFormatEnum;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.text.DateFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
/* compiled from: RenameSettingUtility.java */
/* loaded from: classes2.dex */
public class p3 {
    public static String a() {
        DateFormat dateFormat;
        try {
            Date date = new Date();
            DateFormatEnum c10 = c(c.d());
            if (c10 == DateFormatEnum.MEDIUM) {
                dateFormat = android.text.format.DateFormat.getMediumDateFormat(c.d());
            } else if (c10 == DateFormatEnum.LONG) {
                dateFormat = android.text.format.DateFormat.getLongDateFormat(c.d());
            } else if (c10 == DateFormatEnum.DD_MM_YYYY) {
                dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            } else if (c10 == DateFormatEnum.YYYY_MM_DD) {
                dateFormat = new SimpleDateFormat("yyyy/MM/dd");
            } else if (c10 == DateFormatEnum.MM_DD_YYYY) {
                dateFormat = new SimpleDateFormat("MM/dd/yyyy");
            } else {
                dateFormat = android.text.format.DateFormat.getDateFormat(c.d());
            }
            return dateFormat.format(date).replace("\\", CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR).replace("/", CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR).replace("_", CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
        } catch (Exception e10) {
            o6.a.h(e10);
            return "";
        }
    }

    public static String b() {
        Format timeFormat;
        try {
            TimeFormatEnum j10 = j(c.d());
            if (j10 == TimeFormatEnum.HH_MM_SS) {
                timeFormat = new SimpleDateFormat("hh-mm-ss aa");
            } else if (j10 == TimeFormatEnum.MM_HH_SS) {
                timeFormat = new SimpleDateFormat("mm-hh-ss aa");
            } else {
                timeFormat = android.text.format.DateFormat.getTimeFormat(c.d());
            }
            return timeFormat.format(new Date()).replaceAll(":", CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR).replaceAll("_", CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
        } catch (Exception e10) {
            o6.a.h(e10);
            return "";
        }
    }

    public static DateFormatEnum c(Context context) {
        try {
            return DateFormatEnum.valueOf(w4.H0(context).j("CURRENT_DATE_FORMAT", DateFormatEnum.SHORT.name()));
        } catch (Exception unused) {
            return DateFormatEnum.SHORT;
        }
    }

    public static int d(Context context) {
        if (c(context) == DateFormatEnum.SHORT) {
            return 0;
        }
        if (c(context) == DateFormatEnum.MEDIUM) {
            return 1;
        }
        if (c(context) == DateFormatEnum.LONG) {
            return 2;
        }
        if (c(context) == DateFormatEnum.DD_MM_YYYY) {
            return 3;
        }
        if (c(context) == DateFormatEnum.YYYY_MM_DD) {
            return 4;
        }
        if (c(context) != DateFormatEnum.MM_DD_YYYY) {
            return 0;
        }
        return 5;
    }

    public static String e() {
        String str;
        if (!TextUtils.isEmpty(g())) {
            str = g() + TokenAuthenticationScheme.SCHEME_DELIMITER;
        } else {
            str = "";
        }
        if (l() && !TextUtils.isEmpty(a())) {
            str = str + a() + TokenAuthenticationScheme.SCHEME_DELIMITER;
        }
        if (m() && !TextUtils.isEmpty(b())) {
            str = str + b() + TokenAuthenticationScheme.SCHEME_DELIMITER;
        }
        if (!TextUtils.isEmpty(f())) {
            str = str + f();
        }
        if (TextUtils.isEmpty(str)) {
            str = q3.e(R.string.doc_scanner);
        }
        return w4.y0(str.trim());
    }

    public static String f() {
        return c.d().f().j("POSTFIX_FOLDER_NAME", "");
    }

    public static String g() {
        return c.d().f().j("PREFIX_FOLDER_NAME", "");
    }

    public static String h() {
        return c.d().f().j("CURRENT_DATE_FORMAT", "");
    }

    public static String i() {
        return c.d().f().j("CURRENT_TIME_FORMAT", "");
    }

    public static TimeFormatEnum j(Context context) {
        try {
            return TimeFormatEnum.valueOf(w4.H0(context).j("CURRENT_TIME_FORMAT", TimeFormatEnum.DEFAULT.name()));
        } catch (Exception unused) {
            return TimeFormatEnum.HH_MM_SS;
        }
    }

    public static int k(Context context) {
        if (j(context) == TimeFormatEnum.DEFAULT) {
            return 0;
        }
        if (j(context) == TimeFormatEnum.HH_MM_SS) {
            return 1;
        }
        if (j(context) != TimeFormatEnum.MM_HH_SS) {
            return 0;
        }
        return 2;
    }

    public static boolean l() {
        return c.d().f().d("CURRENT_DATE", q3.a(R.bool.current_date_visibility_dv).booleanValue());
    }

    public static boolean m() {
        return c.d().f().d("CURRENT_TIME", q3.a(R.bool.current_time_visibility_dv).booleanValue());
    }
}
