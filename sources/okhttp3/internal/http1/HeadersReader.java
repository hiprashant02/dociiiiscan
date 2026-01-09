package okhttp3.internal.http1;

import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import okhttp3.Headers;
import okio.g;
/* compiled from: HeadersReader.kt */
/* loaded from: classes5.dex */
public final class HeadersReader {
    public static final Companion Companion = new Companion(null);
    private static final int HEADER_LIMIT = 262144;
    private long headerLimit;
    private final g source;

    /* compiled from: HeadersReader.kt */
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(j jVar) {
            this();
        }
    }

    public HeadersReader(g source) {
        r.g(source, "source");
        this.source = source;
        this.headerLimit = 262144L;
    }

    public final g getSource() {
        return this.source;
    }

    public final Headers readHeaders() {
        boolean z10;
        Headers.Builder builder = new Headers.Builder();
        while (true) {
            String readLine = readLine();
            if (readLine.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                builder.addLenient$okhttp(readLine);
            } else {
                return builder.build();
            }
        }
    }

    public final String readLine() {
        String l10 = this.source.l(this.headerLimit);
        this.headerLimit -= l10.length();
        return l10;
    }
}
