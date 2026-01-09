package b6;

import android.accounts.Account;
import android.text.TextUtils;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.CloudFileSystem;
import com.cv.lufick.cloudsystem.FSFileModel;
import com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC;
import com.cv.lufick.cloudsystem.sync.r0;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.misc.SType;
import com.cv.lufick.common.model.i;
import com.google.api.client.extensions.android.http.AndroidHttp;
import com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAccountCredential;
import com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAuthIOException;
import com.google.api.client.googleapis.json.GoogleJsonError;
import com.google.api.client.googleapis.json.GoogleJsonResponseException;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpResponseException;
import com.google.api.client.http.InputStreamContent;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.client.util.DateTime;
import com.google.api.client.util.ExponentialBackOff;
import com.google.api.services.drive.Drive;
import com.google.api.services.drive.DriveRequest;
import com.google.api.services.drive.model.File;
import com.google.api.services.drive.model.FileList;
import com.google.api.services.drive.model.ParentReference;
import com.microsoft.identity.common.java.commands.SilentTokenCommand;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import z5.o0;
/* compiled from: DriveCloudFileSystem.java */
/* loaded from: classes2.dex */
public class b extends CloudFileSystem {

    /* renamed from: m  reason: collision with root package name */
    private static final String[] f7573m = {"https://www.googleapis.com/auth/drive.file"};

    /* renamed from: e  reason: collision with root package name */
    GoogleAccountCredential f7574e;

    /* renamed from: f  reason: collision with root package name */
    private Drive f7575f;

    /* renamed from: g  reason: collision with root package name */
    i f7576g;

    /* renamed from: h  reason: collision with root package name */
    private List<ParentReference> f7577h;

    /* renamed from: i  reason: collision with root package name */
    private List<ParentReference> f7578i;

    /* renamed from: j  reason: collision with root package name */
    private List<ParentReference> f7579j;

    /* renamed from: k  reason: collision with root package name */
    private List<ParentReference> f7580k;

    /* renamed from: l  reason: collision with root package name */
    private List<ParentReference> f7581l;

    public b(i iVar) {
        super(iVar);
        this.f7576g = iVar;
        GoogleAccountCredential backOff = GoogleAccountCredential.usingOAuth2(com.cv.lufick.common.helper.c.d(), Arrays.asList(f7573m)).setBackOff(new ExponentialBackOff());
        this.f7574e = backOff;
        backOff.setSelectedAccount(new Account(iVar.f13874b, "com.google"));
        this.f7575f = new Drive.Builder(AndroidHttp.newCompatibleTransport(), JacksonFactory.getDefaultInstance(), new HttpRequestInitializer() { // from class: b6.a
            @Override // com.google.api.client.http.HttpRequestInitializer
            public final void initialize(HttpRequest httpRequest) {
                b.this.I(httpRequest);
            }
        }).setApplicationName("Doc Scanner Pro").build();
    }

    private static String A(Drive drive, SYNC_REMOTE_LOC sync_remote_loc, String str) {
        SType sType = SType.GOOGLE_DRIVE;
        String r10 = CloudFileSystem.r(sType, sync_remote_loc.getPath());
        if (!TextUtils.isEmpty(r10)) {
            return r10;
        }
        Drive.Files.List list = drive.files().list();
        FileList execute = list.setQ("mimeType='application/vnd.google-apps.folder' AND trashed=false AND title='" + sync_remote_loc.getPath() + "' AND '" + str + "' in parents").execute();
        if (execute.getItems().size() == 0) {
            return null;
        }
        File file = execute.getItems().get(0);
        CloudFileSystem.b(sType, sync_remote_loc.getPath(), file.getId());
        return file.getId();
    }

    private FSFileModel B(String str, SYNC_REMOTE_LOC sync_remote_loc) {
        try {
            ArrayList<FSFileModel> J = J(String.format("title='%s' and '%s' in parents and trashed=false", str, D(sync_remote_loc, this.f7575f).get(0).getId()));
            if (J.size() > 0) {
                return J.get(0);
            }
            return null;
        } catch (Exception e10) {
            throw E(e10).A(CloudFileSystem.PROCESS_TYPE.GET_FILE_BY_NAME.msg);
        }
    }

    private o0 C(FSFileModel fSFileModel) {
        try {
            String downloadUrl = fSFileModel.getDownloadUrl();
            if (TextUtils.isEmpty(downloadUrl)) {
                o6.a.h(new DSException("Download url is empty", true));
                downloadUrl = this.f7575f.files().get(fSFileModel.getDocID()).execute().getDownloadUrl();
                if (!TextUtils.isEmpty(downloadUrl)) {
                    fSFileModel.setDownloadUrl(downloadUrl);
                } else {
                    throw new DSException(q3.e(R.string.file_not_found), true);
                }
            }
            HttpHeaders httpHeaders = new HttpHeaders();
            long j10 = 0;
            if (fSFileModel.getFileSize() > 0) {
                httpHeaders.setRange("bytes=0-");
                j10 = -1;
            }
            HttpResponse execute = this.f7575f.getRequestFactory().buildGetRequest(new GenericUrl(downloadUrl)).setHeaders(httpHeaders).execute();
            InputStream content = execute.getContent();
            String firstHeaderStringValue = execute.getHeaders().getFirstHeaderStringValue("Content-Range");
            if (firstHeaderStringValue != null && firstHeaderStringValue.contains("/")) {
                j10 = Long.parseLong(firstHeaderStringValue.split("/")[1]);
            }
            return new o0(content, j10);
        } catch (Exception e10) {
            throw E(e10).A(CloudFileSystem.PROCESS_TYPE.GET_INPUT_STREAM.msg);
        }
    }

    private DSException E(Exception exc) {
        DSException F;
        if (exc == null) {
            return DSException.F(null);
        }
        if (exc instanceof DSException) {
            return (DSException) exc;
        }
        if ((exc instanceof HttpResponseException) && (F = F(exc)) != null) {
            return F;
        }
        if (exc instanceof GoogleAuthIOException) {
            return DSException.b(exc);
        }
        if (exc instanceof SocketTimeoutException) {
            return new DSException(q3.e(R.string.network_timeout) + ". Please try again after sometime.", exc, true);
        }
        DSException j10 = DSException.j(exc);
        if (j10 != null) {
            return j10;
        }
        return o6.a.l(exc);
    }

    public static DSException F(Exception exc) {
        if (exc instanceof GoogleJsonResponseException) {
            GoogleJsonResponseException googleJsonResponseException = (GoogleJsonResponseException) exc;
            GoogleJsonError details = googleJsonResponseException.getDetails();
            if (details != null && details.getErrors() != null) {
                String message = details.getMessage();
                if (message != null && message.contains("The user has exceeded their Drive storage quota")) {
                    return DSException.d(exc);
                }
                for (GoogleJsonError.ErrorInfo errorInfo : details.getErrors()) {
                    String reason = errorInfo.getReason();
                    reason.hashCode();
                    char c10 = 65535;
                    switch (reason.hashCode()) {
                        case -2078062178:
                            if (reason.equals("uploadFailed")) {
                                c10 = 0;
                                continue;
                            } else {
                                continue;
                            }
                        case -1966938570:
                            if (reason.equals("unauthenticated")) {
                                c10 = 1;
                                continue;
                            } else {
                                continue;
                            }
                        case -1935085868:
                            if (reason.equals("alreadyExists")) {
                                c10 = 2;
                                continue;
                            } else {
                                continue;
                            }
                        case -1263493653:
                            if (reason.equals("quotaExceeded")) {
                                c10 = 3;
                                continue;
                            } else {
                                continue;
                            }
                        case -1071482219:
                            if (reason.equals("dailyLimitExceeded")) {
                                c10 = 4;
                                continue;
                            } else {
                                continue;
                            }
                        case -993152329:
                            if (reason.equals("tooManyRequests")) {
                                c10 = 5;
                                continue;
                            } else {
                                continue;
                            }
                        case -756179560:
                            if (reason.equals("invalidQueryParameter")) {
                                c10 = 6;
                                continue;
                            } else {
                                continue;
                            }
                        case -688551261:
                            if (reason.equals("userRateLimitExceeded")) {
                                c10 = 7;
                                continue;
                            } else {
                                continue;
                            }
                        case -393139297:
                            if (reason.equals("required")) {
                                c10 = '\b';
                                continue;
                            } else {
                                continue;
                            }
                        case -360157494:
                            if (reason.equals("badRequest")) {
                                c10 = '\t';
                                continue;
                            } else {
                                continue;
                            }
                        case -174911723:
                            if (reason.equals("uploadSizeExceeded")) {
                                c10 = '\n';
                                continue;
                            } else {
                                continue;
                            }
                        case 272569061:
                            if (reason.equals("insufficientFilePermissions")) {
                                c10 = 11;
                                continue;
                            } else {
                                continue;
                            }
                        case 409842285:
                            if (reason.equals("accessNotConfigured")) {
                                c10 = '\f';
                                continue;
                            } else {
                                continue;
                            }
                        case 504988005:
                            if (reason.equals("invalidGrant")) {
                                c10 = '\r';
                                continue;
                            } else {
                                continue;
                            }
                        case 605939291:
                            if (reason.equals("serviceUnavailable")) {
                                c10 = 14;
                                continue;
                            } else {
                                continue;
                            }
                        case 773386517:
                            if (reason.equals("projectRateLimitExceeded")) {
                                c10 = 15;
                                continue;
                            } else {
                                continue;
                            }
                        case 857003988:
                            if (reason.equals("backendError")) {
                                c10 = 16;
                                continue;
                            } else {
                                continue;
                            }
                        case 1180444530:
                            if (reason.equals("invalidParameter")) {
                                c10 = 17;
                                continue;
                            } else {
                                continue;
                            }
                        case 1436831040:
                            if (reason.equals("authError")) {
                                c10 = 18;
                                continue;
                            } else {
                                continue;
                            }
                        case 1503566841:
                            if (reason.equals("forbidden")) {
                                c10 = 19;
                                continue;
                            } else {
                                continue;
                            }
                        case 1553320047:
                            if (reason.equals("notFound")) {
                                c10 = 20;
                                continue;
                            } else {
                                continue;
                            }
                        case 1802619211:
                            if (reason.equals("internalError")) {
                                c10 = 21;
                                continue;
                            } else {
                                continue;
                            }
                        case 1868990254:
                            if (reason.equals("rateLimitExceeded")) {
                                c10 = 22;
                                continue;
                            } else {
                                continue;
                            }
                        case 1959784951:
                            if (reason.equals("invalid")) {
                                c10 = 23;
                                continue;
                            } else {
                                continue;
                            }
                    }
                    switch (c10) {
                        case 0:
                            return new DSException("File upload failed. Please check your connection and try again.", exc, true);
                        case 1:
                        case '\f':
                        case '\r':
                        case 18:
                            return DSException.b(exc);
                        case 2:
                            return DSException.e(exc, null).x(true);
                        case 3:
                        case 4:
                            return DSException.d(exc);
                        case 5:
                        case 7:
                        case 22:
                            return DSException.w(exc);
                        case 6:
                        case '\b':
                        case '\t':
                        case 17:
                        case 23:
                            return new DSException("Google drive unknown error", exc, true);
                        case '\n':
                            return new DSException("Google drive file too large to upload", exc, true);
                        case 11:
                        case 19:
                            return DSException.a(exc);
                        case 14:
                        case 16:
                        case 21:
                            return DSException.z(exc);
                        case 15:
                            return DSException.w(exc);
                        case 20:
                            return new DSException.CloudFileNotFoundException(exc);
                    }
                }
            }
            return G(googleJsonResponseException.getStatusCode(), exc);
        } else if (!(exc instanceof HttpResponseException)) {
            return null;
        } else {
            HttpResponseException httpResponseException = (HttpResponseException) exc;
            if (httpResponseException.getStatusCode() == 404) {
                return new DSException.CloudFileNotFoundException(exc);
            }
            return G(httpResponseException.getStatusCode(), exc);
        }
    }

    private static DSException G(int i10, Exception exc) {
        if (i10 >= 500) {
            return DSException.z(exc);
        }
        if (i10 != 400) {
            if (i10 != 401) {
                if (i10 != 403) {
                    if (i10 != 404) {
                        if (i10 != 408) {
                            if (i10 != 409) {
                                if (i10 != 412) {
                                    if (i10 != 429) {
                                        if (i10 != 415) {
                                            if (i10 != 416) {
                                                return null;
                                            }
                                            if (exc.getMessage() != null && exc.getMessage().contains("Requested range not satisfiable")) {
                                                return new DSException("Invalid document size error", exc, true);
                                            }
                                        } else {
                                            return new DSException("Unsupported format error", exc, true);
                                        }
                                    }
                                    return DSException.w(exc);
                                }
                                return new DSException("Internal conflict error", exc, true);
                            }
                            return DSException.e(exc, null);
                        }
                        return DSException.s(exc);
                    }
                    return new DSException.CloudFileNotFoundException(exc);
                }
                return DSException.a(exc);
            }
        } else if (exc.getMessage() != null && exc.getMessage().contains("invalid_grant")) {
            return DSException.b(exc);
        }
        return DSException.b(exc);
    }

    private File H(DriveRequest<File> driveRequest) {
        driveRequest.getMediaHttpUploader().setDirectUploadEnabled(false);
        return driveRequest.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I(HttpRequest httpRequest) {
        this.f7574e.initialize(httpRequest);
        httpRequest.setConnectTimeout(SilentTokenCommand.ACQUIRE_TOKEN_SILENT_DEFAULT_TIMEOUT_MILLISECONDS);
        httpRequest.setReadTimeout(90000);
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [com.google.api.services.drive.Drive$Files$List, com.google.api.client.googleapis.services.AbstractGoogleClientRequest] */
    private ArrayList<FSFileModel> J(String str) {
        ArrayList<FSFileModel> arrayList = new ArrayList<>();
        ?? fields2 = this.f7575f.files().list().setQ(str).set("orderBy", (Object) "modifiedDate desc").setFields2("nextPageToken,items(id,title,downloadUrl,modifiedDate,fileSize,mimeType)");
        fields2.setMaxResults(1000);
        do {
            FileList fileList = (FileList) fields2.execute();
            for (File file : fileList.getItems()) {
                arrayList.add(x(file));
            }
            fields2.setPageToken(fileList.getNextPageToken());
            if (fields2.getPageToken() == null) {
                break;
            }
            Thread.sleep(500L);
        } while (fields2.getPageToken().length() > 0);
        return arrayList;
    }

    private File K(String str, SYNC_REMOTE_LOC sync_remote_loc, File file, InputStreamContent inputStreamContent) {
        DriveRequest<File> insert;
        if (TextUtils.equals(str, "CvDocScanner")) {
            FSFileModel B = B(str, sync_remote_loc);
            if (B != null) {
                insert = this.f7575f.files().update(B.getDocID(), file, inputStreamContent);
            } else {
                insert = this.f7575f.files().insert(file, inputStreamContent);
            }
        } else {
            insert = this.f7575f.files().insert(file, inputStreamContent);
        }
        return H(insert);
    }

    private FSFileModel x(File file) {
        FSFileModel fSFileModel = new FSFileModel();
        fSFileModel.setDocID(file.getId());
        fSFileModel.setDocName(file.getTitle());
        fSFileModel.setDownloadUrl(file.getDownloadUrl());
        fSFileModel.setModifiedDate(file.getModifiedDate().getValue());
        if (file.getFileSize() != null) {
            fSFileModel.setFileSize(file.getFileSize().longValue());
        }
        return fSFileModel;
    }

    private static String y(Drive drive, SYNC_REMOTE_LOC sync_remote_loc, String str) {
        File file = new File();
        file.setTitle(sync_remote_loc.getPath());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ParentReference().setId(str));
        file.setParents(arrayList);
        file.setMimeType("application/vnd.google-apps.folder");
        File execute = drive.files().insert(file).execute();
        CloudFileSystem.b(SType.GOOGLE_DRIVE, sync_remote_loc.getPath(), execute.getId());
        return execute.getId();
    }

    private static String z(Drive drive, SYNC_REMOTE_LOC sync_remote_loc, List<ParentReference> list) {
        File file = new File();
        file.setTitle(sync_remote_loc.getPath());
        file.setParents(list);
        file.setMimeType("application/vnd.google-apps.folder");
        File execute = drive.files().insert(file).execute();
        CloudFileSystem.b(SType.GOOGLE_DRIVE, sync_remote_loc.getPath(), execute.getId());
        return execute.getId();
    }

    public List<ParentReference> D(SYNC_REMOTE_LOC sync_remote_loc, Drive drive) {
        if (this.f7577h == null || this.f7578i == null || this.f7579j == null || this.f7580k == null || this.f7581l == null) {
            w4.v("Creating and selecting drive folder:" + sync_remote_loc.name());
            ArrayList arrayList = new ArrayList();
            SYNC_REMOTE_LOC sync_remote_loc2 = SYNC_REMOTE_LOC.ROOT_LOCATION;
            String A = A(drive, sync_remote_loc2, "root");
            if (TextUtils.isEmpty(A)) {
                A = z(drive, sync_remote_loc2, arrayList);
            }
            if (!TextUtils.isEmpty(A)) {
                SYNC_REMOTE_LOC sync_remote_loc3 = SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION;
                String A2 = A(drive, sync_remote_loc3, A);
                if (TextUtils.isEmpty(A2)) {
                    A2 = y(drive, sync_remote_loc3, A);
                }
                ArrayList arrayList2 = new ArrayList();
                this.f7577h = arrayList2;
                arrayList2.add(new ParentReference().setId(A2));
                SYNC_REMOTE_LOC sync_remote_loc4 = SYNC_REMOTE_LOC.RESULT_IMG_LOCATION;
                String A3 = A(drive, sync_remote_loc4, A);
                if (TextUtils.isEmpty(A3)) {
                    A3 = y(drive, sync_remote_loc4, A);
                }
                ArrayList arrayList3 = new ArrayList();
                this.f7578i = arrayList3;
                arrayList3.add(new ParentReference().setId(A3));
                SYNC_REMOTE_LOC sync_remote_loc5 = SYNC_REMOTE_LOC.PDF_LOCATION;
                String A4 = A(drive, sync_remote_loc5, A);
                if (TextUtils.isEmpty(A4)) {
                    A4 = y(drive, sync_remote_loc5, A);
                }
                ArrayList arrayList4 = new ArrayList();
                this.f7579j = arrayList4;
                arrayList4.add(new ParentReference().setId(A4));
                SYNC_REMOTE_LOC sync_remote_loc6 = SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION;
                String A5 = A(drive, sync_remote_loc6, A);
                if (TextUtils.isEmpty(A5)) {
                    A5 = y(drive, sync_remote_loc6, A);
                }
                ArrayList arrayList5 = new ArrayList();
                this.f7581l = arrayList5;
                arrayList5.add(new ParentReference().setId(A5));
            }
            SYNC_REMOTE_LOC sync_remote_loc7 = SYNC_REMOTE_LOC.USER_DOC_SCANNER_LOCATION;
            String A6 = A(drive, sync_remote_loc7, "root");
            if (TextUtils.isEmpty(A6)) {
                A6 = z(drive, sync_remote_loc7, arrayList);
            }
            ArrayList arrayList6 = new ArrayList();
            this.f7580k = arrayList6;
            arrayList6.add(new ParentReference().setId(A6));
        }
        if (sync_remote_loc == SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION) {
            return this.f7577h;
        }
        if (sync_remote_loc == SYNC_REMOTE_LOC.RESULT_IMG_LOCATION) {
            return this.f7578i;
        }
        if (sync_remote_loc == SYNC_REMOTE_LOC.PDF_LOCATION) {
            return this.f7579j;
        }
        if (sync_remote_loc == SYNC_REMOTE_LOC.USER_DOC_SCANNER_LOCATION) {
            return this.f7580k;
        }
        if (sync_remote_loc == SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION) {
            return this.f7581l;
        }
        throw new DSException("Wrong directory path:" + sync_remote_loc.name(), true);
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public FSFileModel c(SYNC_REMOTE_LOC sync_remote_loc, String str) {
        java.io.File file;
        File file2;
        FileInputStream fileInputStream;
        boolean z10;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                file = new java.io.File(str);
                file2 = new File();
                file2.setParents(D(sync_remote_loc, this.f7575f));
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            file2.setTitle(file.getName());
            String r02 = w4.r0(file.getName());
            if (w4.X0(r02)) {
                r02 = "application/pdf";
                z10 = false;
            } else {
                z10 = true;
            }
            InputStreamContent inputStreamContent = new InputStreamContent(r02, new BufferedInputStream(fileInputStream));
            if (z10) {
                inputStreamContent.setLength(file.length());
            }
            FSFileModel x10 = x(H(this.f7575f.files().insert(file2, inputStreamContent)));
            w4.q(fileInputStream);
            return x10;
        } catch (Exception e11) {
            e = e11;
            throw E(e).A(CloudFileSystem.PROCESS_TYPE.AUTO_UPLOAD.msg);
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            w4.q(fileInputStream2);
            throw th;
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public FSFileModel f(SYNC_REMOTE_LOC sync_remote_loc) {
        File execute;
        File file;
        try {
            File file2 = new File();
            file2.setParents(D(sync_remote_loc, this.f7575f));
            file2.setTitle("sync_lock");
            file2.setModifiedDate(new DateTime(System.currentTimeMillis()));
            FSFileModel o10 = o("sync_lock", sync_remote_loc);
            if (o10 != null) {
                try {
                    file = this.f7575f.files().update(o10.getDocID(), file2).setSetModifiedDate(Boolean.TRUE).execute();
                } catch (Exception e10) {
                    DSException E = E(e10);
                    if (E instanceof DSException.CloudFileNotFoundException) {
                        FSFileModel B = B("sync_lock", sync_remote_loc);
                        if (B != null) {
                            execute = this.f7575f.files().update(B.getDocID(), file2).setSetModifiedDate(Boolean.TRUE).execute();
                        } else {
                            execute = this.f7575f.files().insert(file2).execute();
                        }
                        file = execute;
                    } else {
                        throw E.A(CloudFileSystem.PROCESS_TYPE.CREATE_LOCK_FILE.msg);
                    }
                }
            } else {
                FSFileModel B2 = B("sync_lock", sync_remote_loc);
                if (B2 != null) {
                    file = this.f7575f.files().update(B2.getDocID(), file2).setSetModifiedDate(Boolean.TRUE).execute();
                } else {
                    file = this.f7575f.files().insert(file2).execute();
                }
            }
            return x(file);
        } catch (Exception e11) {
            throw E(e11).A(CloudFileSystem.PROCESS_TYPE.CREATE_LOCK_FILE.msg);
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public void i(FSFileModel fSFileModel) {
        try {
            this.f7575f.files().delete(fSFileModel.getDocID()).execute();
        } catch (Exception e10) {
            DSException A = E(e10).A(CloudFileSystem.PROCESS_TYPE.DELETE.msg);
            if (A instanceof DSException.CloudFileNotFoundException) {
                return;
            }
            throw A;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.io.OutputStream, java.io.Closeable, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public void k(FSFileModel fSFileModel, java.io.File file) {
        InputStream inputStream;
        ?? r42;
        o0 C;
        java.io.File file2 = new java.io.File(x3.F(com.cv.lufick.common.helper.c.d()), fSFileModel.getDocName());
        InputStream inputStream2 = null;
        try {
            C = C(fSFileModel);
            inputStream = C.b();
        } catch (Exception e10) {
            e = e10;
            r42 = 0;
        } catch (Throwable th2) {
            th = th2;
            inputStream = null;
        }
        try {
            r42 = new FileOutputStream(file2);
        } catch (Exception e11) {
            e = e11;
            r42 = 0;
        } catch (Throwable th3) {
            th = th3;
            w4.q(inputStream2);
            w4.q(inputStream);
            throw th;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                r42.write(bArr, 0, read);
            }
            r42.flush();
            w4.q(r42);
            w4.q(inputStream);
            if (file2.length() != C.a() && file2.length() != fSFileModel.getFileSize()) {
                throw new DSException("File download incomplete due to network error.", true);
            }
            w4.u(file2, file);
            r0.h(file2);
            w4.q(r42);
            w4.q(inputStream);
        } catch (Exception e12) {
            e = e12;
            inputStream2 = inputStream;
            r42 = r42;
            try {
                throw E(e).A(CloudFileSystem.PROCESS_TYPE.DOWNLOAD.msg);
            } catch (Throwable th4) {
                th = th4;
                inputStream = inputStream2;
                inputStream2 = r42;
                w4.q(inputStream2);
                w4.q(inputStream);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            inputStream2 = r42;
            w4.q(inputStream2);
            w4.q(inputStream);
            throw th;
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public FSFileModel n(String str) {
        try {
            File execute = this.f7575f.files().get(str).setFields2("id,title,downloadUrl,modifiedDate,fileSize,mimeType,labels/trashed").execute();
            if (execute.getLabels() != null && execute.getLabels().getTrashed().booleanValue()) {
                return null;
            }
            return x(execute);
        } catch (Exception e10) {
            DSException A = E(e10).A(CloudFileSystem.PROCESS_TYPE.GET_FILE_BY_ID.msg);
            if (A instanceof DSException.CloudFileNotFoundException) {
                return null;
            }
            throw A;
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public ArrayList<FSFileModel> t(SYNC_REMOTE_LOC sync_remote_loc) {
        try {
            ArrayList<FSFileModel> J = J(String.format("'%s' in parents and trashed=false", D(sync_remote_loc, this.f7575f).get(0).getId()));
            r2.j("Drive Remote dir:" + sync_remote_loc.name() + "| size:" + J.size(), 3);
            return J;
        } catch (Exception e10) {
            throw E(e10).A(CloudFileSystem.PROCESS_TYPE.LIST.msg);
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public FSFileModel v(SYNC_REMOTE_LOC sync_remote_loc, String str) {
        java.io.File b10;
        File file;
        FileInputStream fileInputStream;
        boolean z10;
        File K;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                b10 = r0.b(new java.io.File(str));
                file = new File();
                file.setParents(D(sync_remote_loc, this.f7575f));
                fileInputStream = new FileInputStream(b10);
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            file.setTitle(b10.getName());
            String r02 = w4.r0(b10.getName());
            if (w4.X0(r02)) {
                r02 = "application/pdf";
                z10 = false;
            } else {
                z10 = true;
            }
            InputStreamContent inputStreamContent = new InputStreamContent(r02, new BufferedInputStream(fileInputStream));
            if (z10) {
                inputStreamContent.setLength(b10.length());
            }
            FSFileModel o10 = o(b10.getName(), sync_remote_loc);
            if (o10 != null) {
                try {
                    K = H(this.f7575f.files().update(o10.getDocID(), file, inputStreamContent));
                } catch (GoogleJsonResponseException e11) {
                    if (e11.getStatusCode() == 404) {
                        K = K(b10.getName(), sync_remote_loc, file, inputStreamContent);
                    } else {
                        throw e11;
                    }
                }
            } else {
                K = K(b10.getName(), sync_remote_loc, file, inputStreamContent);
            }
            FSFileModel putIntoBundle = x(K).putIntoBundle(FSFileModel.UPLOAD_TEMP_FILE_KEY, b10.getPath());
            w4.q(fileInputStream);
            return putIntoBundle;
        } catch (Exception e12) {
            e = e12;
            fileInputStream2 = fileInputStream;
            throw E(e).A(CloudFileSystem.PROCESS_TYPE.UPLOAD.msg);
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            w4.q(fileInputStream2);
            throw th;
        }
    }
}
