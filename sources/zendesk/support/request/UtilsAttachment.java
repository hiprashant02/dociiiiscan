package zendesk.support.request;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import bj.g;
import com.facebook.spectrum.image.ImageSize;
import com.vungle.ads.internal.ui.b;
import com.zendesk.sdk.R$string;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import zendesk.belvedere.a;
import zendesk.belvedere.t;
import zendesk.support.IdUtil;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class UtilsAttachment {
    private static final String ATTACHMENT_SEPARATOR = ", ";
    private static final String ATTACHMENT_TEXT_BODY = "[%s]";
    private static final String PATH_PLACEHOLDER = "%s%s%s";
    private static final AttachmentNameComparator REQUEST_ATTACHMENT_COMPARATOR;
    private static final String REQUEST_BELVEDERE_PATH;
    private static final String SUPPORT_BELVEDERE_BASE_PATH;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes5.dex */
    public static class AttachmentNameComparator implements Comparator<StateRequestAttachment> {
        private AttachmentNameComparator() {
        }

        @Override // java.util.Comparator
        public int compare(StateRequestAttachment stateRequestAttachment, StateRequestAttachment stateRequestAttachment2) {
            return stateRequestAttachment.getName().compareTo(stateRequestAttachment2.getName());
        }
    }

    static {
        Locale locale = Locale.US;
        String str = File.separator;
        String format = String.format(locale, PATH_PLACEHOLDER, "zendesk", str, "support");
        SUPPORT_BELVEDERE_BASE_PATH = format;
        REQUEST_BELVEDERE_PATH = String.format(locale, PATH_PLACEHOLDER, format, str, b.REQUEST_KEY_EXTRA);
        REQUEST_ATTACHMENT_COMPARATOR = new AttachmentNameComparator();
    }

    private UtilsAttachment() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Drawable getAppIcon(Context context, ResolveInfo resolveInfo) {
        Drawable drawable;
        if (resolveInfo != null) {
            drawable = resolveInfo.loadIcon(context.getPackageManager());
        } else {
            drawable = null;
        }
        if (drawable != null) {
            return drawable;
        }
        return androidx.core.content.b.getDrawable(context, 17301651);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ResolveInfo getAppInfoForFile(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        t d10 = a.c(context).d("tmp", str);
        if (d10 == null) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(d10.m());
        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, ImageSize.MAX_IMAGE_SIDE_DIMENSION);
        if (bj.a.g(queryIntentActivities)) {
            return null;
        }
        return queryIntentActivities.get(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static CharSequence getAppName(Context context, ResolveInfo resolveInfo) {
        CharSequence charSequence;
        if (resolveInfo != null) {
            charSequence = resolveInfo.loadLabel(context.getPackageManager());
        } else {
            charSequence = "";
        }
        if (!TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        return context.getString(R$string.request_attachment_generic_unknown_app);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getAttachmentSubDir(String str, long j10) {
        return String.format(Locale.US, PATH_PLACEHOLDER, str, File.separator, Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getCacheDirForRequestId(String str) {
        return String.format(Locale.US, PATH_PLACEHOLDER, REQUEST_BELVEDERE_PATH, File.separator, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getContentDescriptionForAttachmentButton(Context context, int i10) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getString(R$string.request_menu_button_label_add_attachments));
        sb2.append(". ");
        if (i10 == 0) {
            sb2.append(context.getString(R$string.zs_request_attachment_indicator_no_attachments_selected_accessibility));
        } else if (i10 == 1) {
            sb2.append(context.getString(R$string.zs_request_attachment_indicator_one_attachments_selected_accessibility));
        } else {
            sb2.append(context.getString(R$string.zs_request_attachment_indicator_n_attachments_selected_accessibility, Integer.valueOf(i10)));
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static t getLocalFile(a aVar, String str, long j10, String str2) {
        return aVar.d(getAttachmentSubDir(getCacheDirForRequestId(str), j10), str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getMessageBodyForAttachments(List<StateRequestAttachment> list) {
        List c10 = bj.a.c(list);
        Collections.sort(c10, REQUEST_ATTACHMENT_COMPARATOR);
        StringBuilder sb2 = new StringBuilder();
        int size = c10.size();
        for (int i10 = 0; i10 < size; i10++) {
            sb2.append(((StateRequestAttachment) c10.get(i10)).getName());
            if (i10 < size - 1) {
                sb2.append(ATTACHMENT_SEPARATOR);
            }
        }
        return String.format(Locale.US, ATTACHMENT_TEXT_BODY, sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String getTemporaryRequestCacheDir() {
        return String.format(Locale.US, PATH_PLACEHOLDER, REQUEST_BELVEDERE_PATH, File.separator, IdUtil.newStringId());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean hasAttachmentBody(StateMessage stateMessage) {
        if (bj.a.i(stateMessage.getAttachments())) {
            return stateMessage.getBody().equals(getMessageBodyForAttachments(stateMessage.getAttachments()));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean isImageAttachment(StateRequestAttachment stateRequestAttachment) {
        String mimeType = stateRequestAttachment.getMimeType();
        if (g.b(mimeType) && mimeType.toLowerCase(Locale.US).startsWith("image")) {
            return true;
        }
        return false;
    }
}
