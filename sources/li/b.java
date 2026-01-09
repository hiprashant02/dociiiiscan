package li;

import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.r;
/* compiled from: SystemLocaleInfo.kt */
/* loaded from: classes5.dex */
public final class b implements a {
    @Override // li.a
    public String getLanguage() {
        String language = Locale.getDefault().getLanguage();
        r.f(language, "getDefault().language");
        return language;
    }

    @Override // li.a
    public String getTimeZoneId() {
        String id2 = TimeZone.getDefault().getID();
        r.f(id2, "getDefault().id");
        return id2;
    }
}
