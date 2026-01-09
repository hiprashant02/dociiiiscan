package o6;

import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.util.Base64;
import android.util.Log;
import com.cv.docscanner.R;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.lufick.globalappsmodule.exception.GlobalException;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.io.FileNotFoundException;
import java.net.ConnectException;
import java.util.HashSet;
import java.util.Set;
/* compiled from: ExceptionHandler.java */
/* loaded from: classes2.dex */
public class a {
    private static SpannableStringBuilder a(Throwable th2, SpannableStringBuilder spannableStringBuilder, String str, Set<Throwable> set) {
        if (th2 != null && !set.contains(th2)) {
            set.add(th2);
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) str).append((CharSequence) th2.getClass().getName()).append(": ").append((CharSequence) String.valueOf(th2.getMessage())).append("\n");
            spannableStringBuilder.setSpan(new StyleSpan(1), length, spannableStringBuilder.length(), 33);
            StackTraceElement[] stackTrace = th2.getStackTrace();
            if (stackTrace != null) {
                for (StackTraceElement stackTraceElement : stackTrace) {
                    int length2 = spannableStringBuilder.length();
                    spannableStringBuilder.append((CharSequence) str).append("\tat ").append((CharSequence) stackTraceElement.toString()).append("\n");
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.6f), length2, spannableStringBuilder.length(), 33);
                }
            }
            Throwable[] suppressed = th2.getSuppressed();
            if (suppressed != null && suppressed.length > 0) {
                for (Throwable th3 : suppressed) {
                    spannableStringBuilder.append((CharSequence) str).append("Suppressed:").append("\n");
                    a(th3, spannableStringBuilder, str + "  ", set);
                }
            }
            Throwable cause = th2.getCause();
            if (cause != null) {
                spannableStringBuilder.append((CharSequence) str).append("Caused by:").append("\n");
                a(cause, spannableStringBuilder, str + "  ", set);
            }
        }
        return spannableStringBuilder;
    }

    public static String b(String str) {
        return new String(Base64.encode(str.getBytes(), 0));
    }

    private static String c(Throwable th2) {
        if (th2 != null && !TextUtils.isEmpty(th2.getMessage())) {
            return th2.getMessage();
        }
        return "";
    }

    public static String d(Throwable th2) {
        try {
            StringBuilder sb2 = new StringBuilder(c(th2));
            int i10 = 0;
            while (true) {
                Throwable cause = th2.getCause();
                if (cause == null || th2 == cause) {
                    break;
                }
                sb2.append("\n");
                sb2.append(c(cause));
                i10++;
                if (i10 > 20) {
                    break;
                }
                th2 = cause;
            }
            return sb2.toString();
        } catch (Exception e10) {
            Log.e(a.class.getSimpleName(), "Error:", e10);
            return "";
        }
    }

    public static SpannableStringBuilder e(String str, Throwable th2) {
        if (th2 == null) {
            return new SpannableStringBuilder("No exception to display.");
        }
        try {
            return a(th2, new SpannableStringBuilder(str), "", new HashSet());
        } catch (Throwable th3) {
            return new SpannableStringBuilder("Failed to format exception: " + th3);
        }
    }

    public static String f(Throwable th2, String str) {
        String message;
        if (th2 == null) {
            return q3.e(R.string.unknown_error);
        }
        DSException l10 = l(th2);
        if (!w4.a1()) {
            Log.e("DOC_SCANNER", "Error:" + l10.getMessage(), l10);
            l10.printStackTrace();
        }
        if (l10 instanceof DSException) {
            message = l10.getMessage();
            if (l10.f13256a) {
                if (!TextUtils.isEmpty(str)) {
                    k(str);
                }
                j(l10);
            }
        } else {
            if (!TextUtils.isEmpty(str)) {
                k(str);
            }
            message = l10.getMessage();
            j(l10);
        }
        if (TextUtils.isEmpty(message)) {
            return q3.e(R.string.unknown_error);
        }
        return message;
    }

    public static void g(String str, Uri uri) {
        if (uri == null) {
            return;
        }
        try {
            String uri2 = uri.toString();
            if (TextUtils.isEmpty(uri2)) {
                return;
            }
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            String b10 = b(str + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + uri2);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("ERR");
            sb2.append(b10);
            k(sb2.toString());
        } catch (Exception unused) {
        }
    }

    public static String h(Throwable th2) {
        try {
            return f(th2, null);
        } catch (Throwable th3) {
            Log.e("DOC_SCANNER", "ExceptionHandler:logException:", th3);
            return q3.e(R.string.unknown_error);
        }
    }

    public static String i(Throwable th2, String str) {
        return f(th2, str);
    }

    public static void j(Throwable th2) {
        if (w4.a1()) {
            FirebaseCrashlytics.getInstance().recordException(th2);
        }
    }

    public static void k(String str) {
        FirebaseCrashlytics.getInstance().log(str);
        Log.d("FIREBASE_LOG_MSG", str);
    }

    public static DSException l(Throwable th2) {
        if (th2 == null) {
            return new DSException(q3.e(R.string.unable_to_process_request), false);
        }
        if (w4.s(d(th2), "File name too long")) {
            return new DSException(q3.e(R.string.file_name_too_long), false);
        }
        if (th2 instanceof DSException) {
            return (DSException) th2;
        }
        if (w4.s(d(th2), "Permission denied")) {
            return DSException.v(th2);
        }
        if (w4.s(d(th2), "Failed to get document because the client is offline")) {
            return DSException.p(th2);
        }
        if (w4.s(d(th2), "EINVAL (Invalid argument)")) {
            return new DSException(q3.e(R.string.remove_special_char_msg), th2, true);
        }
        if (th2 instanceof FileNotFoundException) {
            return DSException.g(th2);
        }
        if (th2 instanceof SecurityException) {
            return new DSException(q3.e(R.string.permission_error_failed_to_read_file), th2, true);
        }
        if (w4.s(d(th2), "No such file or directory")) {
            return DSException.g(th2);
        }
        if (w4.s(d(th2), "No space left on device")) {
            return DSException.l(th2);
        }
        if (w4.s(d(th2), "PDF header signature not found")) {
            return new DSException(q3.e(R.string.file_is_not_pdf_file), false);
        }
        if (w4.s(d(th2), "File not in PDF format or corrupted")) {
            return new DSException(q3.e(R.string.unable_to_decode_pdf_file), false);
        }
        if (w4.s(d(th2), "Waiting for the text recognition model to be downloaded")) {
            return new DSException(q3.e(R.string.ocr_support_error), false);
        }
        if (w4.s(d(th2), "Fingerprint operation cancelled by user")) {
            return new DSException("Fingerprint operation cancelled by user", false);
        }
        if (!w4.s(d(th2), "Software caused connection abort") && !w4.s(d(th2), "Network is unreachable") && !w4.s(d(th2), "No address associated with hostname") && !w4.s(th2.getClass().getName(), "ServerError") && !w4.s(th2.getClass().getName(), "TimeoutError") && !w4.s(th2.getClass().getName(), "com.android.volley.NoConnectionError") && !w4.s(d(th2), "<!DOCTYPE") && !w4.s(d(th2), "timed out") && !(th2 instanceof ConnectException)) {
            if (w4.s(d(th2), "The user has exceeded their Drive storage quota")) {
                return DSException.d(th2);
            }
            if (w4.s(d(th2), "insufficient_space")) {
                return DSException.d(th2);
            }
            if (w4.s(d(th2).toLowerCase(), "Quota exceeded for quota metric 'Queries' and limit".toLowerCase())) {
                return DSException.c(th2);
            }
            if (w4.s(d(th2), "No Activity found to handle Intent")) {
                return new DSException(q3.e(R.string.activity_not_found_exception), th2, false);
            }
            if (w4.s(d(th2), "to be downloaded. Please wait")) {
                return new DSException("Waiting for the module to be downloaded. Please retry after some time.", th2, false);
            }
            if (th2 instanceof OutOfMemoryError) {
                return DSException.u(th2, q3.e(R.string.out_of_memory_error_exact));
            }
            if (th2 instanceof GlobalException) {
                return new DSException(th2.getMessage(), th2, ((GlobalException) th2).f30215a);
            }
            String message = th2.getMessage();
            if (TextUtils.isEmpty(message)) {
                message = q3.e(R.string.unable_to_process_request);
            }
            return new DSException(message, th2, true);
        }
        return DSException.p(th2);
    }
}
