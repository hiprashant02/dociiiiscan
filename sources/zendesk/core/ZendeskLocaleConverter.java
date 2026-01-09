package zendesk.core;

import bj.g;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
/* loaded from: classes5.dex */
public class ZendeskLocaleConverter {
    private static final Map<String, String> forwardLookupMap;

    static {
        HashMap hashMap = new HashMap();
        forwardLookupMap = hashMap;
        hashMap.put("iw", "he");
        hashMap.put("nb", "no");
        hashMap.put("in", "id");
        hashMap.put("ji", "yi");
    }

    public String toHelpCenterLocaleString(Locale locale) {
        boolean z10;
        if (locale != null && g.b(locale.getLanguage())) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            locale = Locale.getDefault();
        }
        String str = forwardLookupMap.get(locale.getLanguage());
        if (!g.b(str)) {
            str = locale.getLanguage();
        }
        StringBuilder sb2 = new StringBuilder(str);
        if (g.b(locale.getCountry())) {
            sb2.append(CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR);
            sb2.append(locale.getCountry());
        }
        return sb2.toString().toLowerCase();
    }
}
