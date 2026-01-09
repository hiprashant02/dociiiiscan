package com.cv.lufick.common.exceptions;

import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import java.io.IOException;
import java.net.UnknownHostException;
/* loaded from: classes2.dex */
public class DSException extends Exception {

    /* renamed from: a  reason: collision with root package name */
    public boolean f13256a;

    /* renamed from: b  reason: collision with root package name */
    public String f13257b;

    /* loaded from: classes2.dex */
    public static class AuthException extends DSException {
        public AuthException(String str, Exception exc) {
            super(str, exc, false);
        }
    }

    /* loaded from: classes2.dex */
    public static class CloudClearLocalFilesException extends DSException {
        public CloudClearLocalFilesException(Exception exc) {
            super("Error: Sync Failed due to data mismatch, please try again.", exc, true);
        }
    }

    /* loaded from: classes2.dex */
    public static class CloudFileNotFoundException extends DSException {
        public CloudFileNotFoundException(Exception exc) {
            super("Error: File not found on cloud storage, please try again.", exc, true);
        }
    }

    /* loaded from: classes2.dex */
    public static class FileAlreadyExist extends DSException {
        public FileAlreadyExist(String str, Exception exc) {
            super(str, exc, false);
        }
    }

    /* loaded from: classes2.dex */
    public static class FileCurruptException extends DSException {
    }

    /* loaded from: classes2.dex */
    public static class HighResolutionCaptureException extends DSException {
        public HighResolutionCaptureException(String str) {
            super(str, true);
        }
    }

    /* loaded from: classes2.dex */
    public static class InvalidValueException extends DSException {
        public InvalidValueException(String str) {
            super(str, false);
        }
    }

    /* loaded from: classes2.dex */
    public static class LongImageCreateLimitException extends DSException {
        public LongImageCreateLimitException(String str) {
            super(str, false);
        }
    }

    /* loaded from: classes2.dex */
    public static class LowResolutionCaptureException extends DSException {
        public LowResolutionCaptureException(String str) {
            super(str, true);
        }
    }

    /* loaded from: classes2.dex */
    public static class RemoteDBModifiedBYOtherClient extends DSException {
        public RemoteDBModifiedBYOtherClient() {
            super("Sync process is already running by other client, Please retry after some time.", false);
        }
    }

    /* loaded from: classes2.dex */
    public static class SyncConflictResolutionNeeded extends DSException {
        public SyncConflictResolutionNeeded() {
            super(q3.e(R.string.conflict_resolution_needed), false);
        }
    }

    /* loaded from: classes2.dex */
    public static class WorkerStoppedException extends DSException {
        public WorkerStoppedException() {
            super("Worker has stopped, Skip sync.", false);
        }
    }

    public DSException(String str, Throwable th2, boolean z10) {
        super(str, th2);
        this.f13257b = null;
        this.f13256a = z10;
    }

    public static DSException B(Throwable th2) {
        return new DSException(q3.e(R.string.temporarily_unavailable), th2, false);
    }

    public static DSException C(String str) {
        return new DSException(q3.e(R.string.unable_to_decode_image_file), new Exception(str), true);
    }

    public static DSException D(String str) {
        return new DSException(q3.e(R.string.unable_to_process_request), new Exception(str), true);
    }

    public static DSException E(String str, Throwable th2, boolean z10) {
        return new DSException(str, th2, z10);
    }

    public static DSException F(Throwable th2) {
        return new DSException(q3.e(R.string.unknown_error), th2, true);
    }

    public static DSException G() {
        return new DSException(q3.e(R.string.unsupported_file_type), null, true);
    }

    public static DSException a(Exception exc) {
        try {
            if (exc instanceof GoogleJsonResponseException) {
                String message = ((GoogleJsonResponseException) exc).getDetails().getMessage();
                if (message.contains("The user has exceeded their Drive storage quota")) {
                    return d(exc);
                }
                return new DSException(message, exc, true);
            }
            return new DSException(q3.e(R.string.access_denied) + "\nPlease try sync after some time. \n( " + exc.getMessage() + " ) ", exc, true);
        } catch (Exception unused) {
            return new DSException(q3.e(R.string.access_denied) + "\nPlease try sync after some time. \n( " + exc.getMessage() + " ) ", exc, true);
        }
    }

    public static DSException b(Exception exc) {
        return new AuthException(q3.e(R.string.auth_error), exc);
    }

    public static DSException c(Throwable th2) {
        return new DSException(q3.e(R.string.query_limit_exceeded_msg), th2, false);
    }

    public static DSException d(Throwable th2) {
        return new DSException(q3.e(R.string.cloud_storage_quota_limit_exceeded), th2, false);
    }

    public static DSException e(Exception exc, String str) {
        return new FileAlreadyExist(q3.e(R.string.fileexist) + "\n" + str, exc);
    }

    public static DSException f(String str, boolean z10) {
        return new DSException(str, new Exception(str), z10);
    }

    public static DSException g(Throwable th2) {
        return new DSException(q3.e(R.string.file_not_found), th2, true);
    }

    public static DSException h(Throwable th2, String str, boolean z10) {
        return new DSException(str, th2, z10);
    }

    public static Exception i(int i10, Exception exc) {
        if (i10 != 203 && i10 != 301 && i10 != 401 && i10 != 403 && i10 != 407) {
            if (i10 != 400 && i10 != 503 && i10 != 502) {
                if (i10 == 404) {
                    return g(null);
                }
                if (i10 == 405) {
                    return t();
                }
                if (i10 == 415) {
                    return G();
                }
                if (i10 != 419 && i10 != 507) {
                    return exc;
                }
                return l(exc);
            }
            return n(exc);
        }
        return b(exc);
    }

    public static DSException j(Exception exc) {
        if (exc instanceof DSException) {
            return (DSException) exc;
        }
        if (exc instanceof IOException) {
            return o(exc, true);
        }
        return null;
    }

    public static DSException k(int i10, Exception exc) {
        int i11 = i10 / 100;
        if (i11 == 5) {
            return z(exc);
        }
        if (i11 != 4) {
            return F(exc);
        }
        if (i10 != 400) {
            if (i10 != 401) {
                if (i10 != 403) {
                    if (i10 != 404) {
                        if (i10 != 408) {
                            if (i10 != 409) {
                                if (i10 == 503) {
                                    return new DSException("Could not download the file because the server is temporarily busy. Please check your internet connection and try again in a few moments.", exc, true);
                                }
                            } else {
                                return e(exc, null);
                            }
                        } else {
                            return s(exc);
                        }
                    } else {
                        return y(exc);
                    }
                } else {
                    return a(exc);
                }
            } else {
                return b(exc);
            }
        } else if (exc.getMessage() != null && exc.getMessage().contains("invalid_grant")) {
            return b(exc);
        }
        return null;
    }

    public static DSException l(Throwable th2) {
        return new DSException(q3.e(R.string.insufficient_space), th2, false);
    }

    public static DSException m(boolean z10) {
        return new DSException(q3.e(R.string.invalid_image_format), z10);
    }

    public static DSException n(Exception exc) {
        return new DSException(q3.e(R.string.invalid_server_response), exc, true);
    }

    public static DSException o(Exception exc, boolean z10) {
        if (z10) {
            if (!w4.U0()) {
                return r(exc);
            }
            if (exc instanceof UnknownHostException) {
                return new DSException(q3.e(R.string.network_not_available), exc, false);
            }
            return null;
        }
        return new DSException(q3.e(R.string.error_io), exc, false);
    }

    public static DSException p(Throwable th2) {
        return new DSException(q3.e(R.string.network_error), th2, false);
    }

    public static DSException q() {
        return new DSException(q3.e(R.string.network_not_available), false);
    }

    public static DSException r(Exception exc) {
        return new DSException(q3.e(R.string.network_not_available), exc, false);
    }

    public static DSException s(Exception exc) {
        return new DSException(q3.e(R.string.network_timeout), exc, true);
    }

    public static DSException t() {
        return new DSException(q3.e(R.string.operation_not_allowed_here), true);
    }

    public static DSException u(Throwable th2, String str) {
        return new DSException(str, th2, true);
    }

    public static DSException v(Throwable th2) {
        return new DSException(q3.e(R.string.nnf_permission_external_write_denied), th2, false);
    }

    public static DSException w(Exception exc) {
        return new DSException("Request limit reached. Please wait a moment before trying again.", exc, true);
    }

    public static DSException y(Exception exc) {
        return new DSException(q3.e(R.string.not_found), exc, false);
    }

    public static DSException z(Exception exc) {
        return new DSException(q3.e(R.string.server_error), exc, true);
    }

    public DSException A(String str) {
        this.f13257b = str;
        return this;
    }

    public DSException x(boolean z10) {
        this.f13256a = z10;
        return this;
    }

    public DSException(String str, boolean z10) {
        super(str);
        this.f13257b = null;
        this.f13256a = z10;
    }
}
