package zendesk.classic.messaging.ui;

import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import okhttp3.internal.ws.RealWebSocket;
/* compiled from: UtilsAttachment.java */
/* loaded from: classes5.dex */
class d0 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static String a(Context context, long j10) {
        if (Build.VERSION.SDK_INT >= 26) {
            j10 = (((j10 * 1000) * 1000) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        }
        return Formatter.formatFileSize(context, j10);
    }
}
