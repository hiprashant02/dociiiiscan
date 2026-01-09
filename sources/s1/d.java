package s1;

import com.microsoft.identity.client.internal.MsalUtils;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import kotlin.jvm.internal.r;
/* compiled from: StringUtil.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f52157a = new String[0];

    public static final void a(StringBuilder builder, int i10) {
        r.g(builder, "builder");
        for (int i11 = 0; i11 < i10; i11++) {
            builder.append(MsalUtils.QUERY_STRING_SYMBOL);
            if (i11 < i10 - 1) {
                builder.append(SchemaConstants.SEPARATOR_COMMA);
            }
        }
    }

    public static final StringBuilder b() {
        return new StringBuilder();
    }
}
