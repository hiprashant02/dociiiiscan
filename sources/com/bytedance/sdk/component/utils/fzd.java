package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.text.TextUtils;
import com.microsoft.identity.client.internal.MsalUtils;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public class fzd {
    private static volatile fzd zJ;
    private Context LbE;
    private Map<String, String> Ry;
    private volatile boolean tU = false;

    private fzd(Context context) {
        if (context != null && this.LbE == null) {
            this.LbE = context.getApplicationContext();
            Ry();
        }
        this.LbE = context;
    }

    private void KN(String str) {
        String trim = str.trim();
        if (!trim.isEmpty()) {
            if (trim.charAt(0) != '#') {
                String replaceAll = trim.replaceAll("\\s*#.*", "");
                if (replaceAll.indexOf(61) > 0) {
                    Matcher matcher = Pattern.compile("\\btype=(\"\\p{Graph}+?/\\p{Graph}+?\"|\\p{Graph}+/\\p{Graph}+\\b)").matcher(replaceAll);
                    if (matcher.find()) {
                        String substring = matcher.group().substring(5);
                        if (substring.charAt(0) == '\"') {
                            substring = substring.substring(1, substring.length() - 1);
                        }
                        Matcher matcher2 = Pattern.compile("\\bexts=(\"[\\p{Graph}|\\p{Blank}]+?\"|\\p{Graph}+\\b)").matcher(replaceAll);
                        if (matcher2.find()) {
                            String substring2 = matcher2.group().substring(5);
                            if (substring2.charAt(0) == '\"') {
                                substring2 = substring2.substring(1, substring2.length() - 1);
                            }
                            for (String str2 : substring2.split("[\\p{Blank}|\\p{Punct}]+")) {
                                Ry(str2, substring);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                String[] split = replaceAll.split("\\s+");
                for (int i10 = 1; i10 < split.length; i10++) {
                    Ry(split[i10], split[0]);
                }
            }
        }
    }

    private String LbE(String str) {
        String str2;
        String QlQ = QlQ(str);
        if (QlQ.isEmpty()) {
            return null;
        }
        Ry();
        Map<String, String> map = this.Ry;
        if (map == null || map.isEmpty()) {
            return null;
        }
        do {
            str2 = this.Ry.get(QlQ);
            if (str2 == null) {
                QlQ = QlQ(QlQ);
            }
            if (str2 != null) {
                break;
            }
        } while (!QlQ.isEmpty());
        return str2;
    }

    private static String QlQ(String str) {
        int indexOf;
        if (str != null && !str.isEmpty() && (indexOf = str.indexOf(46)) >= 0 && indexOf < str.length() - 1) {
            return str.substring(indexOf + 1);
        }
        return "";
    }

    private static String tU(String str) {
        String substring;
        int indexOf = str.indexOf(47);
        int indexOf2 = str.indexOf(59);
        if (indexOf < 0) {
            return null;
        }
        String trim = str.substring(0, indexOf).trim();
        Locale locale = Locale.ENGLISH;
        String lowerCase = trim.toLowerCase(locale);
        if (!zJ(lowerCase)) {
            return null;
        }
        int i10 = indexOf + 1;
        if (indexOf2 < 0) {
            substring = str.substring(i10);
        } else {
            substring = str.substring(i10, indexOf2);
        }
        String lowerCase2 = substring.trim().toLowerCase(locale);
        if (!zJ(lowerCase2)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(lowerCase.length() + lowerCase2.length() + 1);
        sb2.append(lowerCase);
        sb2.append('/');
        sb2.append(lowerCase2);
        return sb2.toString();
    }

    private static boolean zJ(String str) {
        int length = str.length();
        if (length == 0) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (!Ry(str.charAt(i10))) {
                return false;
            }
        }
        return true;
    }

    public static String Ry(Context context, String str) {
        if (str != null) {
            try {
                if (str.startsWith("http") && str.contains(MsalUtils.QUERY_STRING_SYMBOL)) {
                    str = str.split("\\?")[0];
                    if (str.endsWith("/")) {
                        str = str.substring(0, str.length() - 1);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return Ry(context).Ry(str);
    }

    static fzd Ry(Context context) {
        if (zJ == null) {
            synchronized (fzd.class) {
                if (zJ == null) {
                    zJ = new fzd(context);
                }
            }
        }
        return zJ;
    }

    public final String Ry(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String LbE = LbE(str);
        if (TextUtils.isEmpty(LbE)) {
            return null;
        }
        return tU(LbE);
    }

    private static boolean Ry(char c10) {
        return c10 > ' ' && c10 < 127 && "()<>@,;:/[]?=\\\"".indexOf(c10) < 0;
    }

    private void Ry() {
        if (this.LbE == null || this.tU) {
            return;
        }
        synchronized (this) {
            if (!this.tU) {
                List list = (List) AccessController.doPrivileged(new PrivilegedAction<List<String>>() { // from class: com.bytedance.sdk.component.utils.fzd.1
                    @Override // java.security.PrivilegedAction
                    /* renamed from: Ry */
                    public List<String> run() {
                        BufferedReader bufferedReader;
                        InputStream inputStream = null;
                        try {
                            ArrayList arrayList = new ArrayList();
                            InputStream open = fzd.this.LbE.getAssets().open("tt_mime_type.pro");
                            try {
                                bufferedReader = new BufferedReader(new InputStreamReader(open));
                                while (true) {
                                    try {
                                        String readLine = bufferedReader.readLine();
                                        if (readLine == null) {
                                            break;
                                        } else if (!TextUtils.isEmpty(readLine)) {
                                            arrayList.add(readLine);
                                        }
                                    } catch (Throwable unused) {
                                        inputStream = open;
                                        try {
                                            List<String> emptyList = Collections.emptyList();
                                            if (bufferedReader != null) {
                                                try {
                                                    bufferedReader.close();
                                                } catch (Throwable unused2) {
                                                }
                                            }
                                            return emptyList;
                                        } finally {
                                            if (inputStream != null) {
                                                try {
                                                    inputStream.close();
                                                } catch (Throwable unused3) {
                                                }
                                            }
                                            if (bufferedReader != null) {
                                                try {
                                                    bufferedReader.close();
                                                } catch (Throwable unused4) {
                                                }
                                            }
                                        }
                                    }
                                }
                                if (open != null) {
                                    try {
                                        open.close();
                                    } catch (Throwable unused5) {
                                    }
                                }
                                try {
                                    bufferedReader.close();
                                } catch (Throwable unused6) {
                                }
                                return arrayList;
                            } catch (Throwable unused7) {
                                bufferedReader = null;
                            }
                        } catch (Throwable unused8) {
                            bufferedReader = null;
                        }
                    }
                });
                this.Ry = new HashMap(list.size());
                String str = "";
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    String str2 = str + ((String) it2.next());
                    if (str2.endsWith("\\")) {
                        str = str2.substring(0, str2.length() - 1);
                    } else {
                        KN(str2);
                        str = "";
                    }
                }
                if (!str.isEmpty()) {
                    KN(str);
                }
                this.tU = true;
            }
        }
    }

    private void Ry(String str, String str2) {
        if (str == null || str.isEmpty() || str2 == null || str2.isEmpty() || this.Ry.containsKey(str)) {
            return;
        }
        this.Ry.put(str, str2);
    }
}
