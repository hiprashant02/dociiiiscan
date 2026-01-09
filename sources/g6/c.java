package g6;

import android.text.TextUtils;
import android.util.Log;
import com.cv.docscanner.R;
import com.cv.lufick.cloudsystem.CloudFileSystem;
import com.cv.lufick.cloudsystem.FSFileModel;
import com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC;
import com.cv.lufick.cloudsystem.sync.r0;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.misc.SType;
import com.microsoft.graph.core.ClientException;
import com.microsoft.graph.http.GraphServiceException;
import com.microsoft.graph.models.DriveItem;
import com.microsoft.graph.models.DriveItemUploadableProperties;
import com.microsoft.graph.models.Folder;
import com.microsoft.graph.requests.DriveItemCollectionPage;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
/* compiled from: OneDriveBusinessFileSystem.java */
/* loaded from: classes2.dex */
public class c extends CloudFileSystem {

    /* renamed from: e  reason: collision with root package name */
    com.cv.lufick.common.model.i f43676e;

    /* renamed from: f  reason: collision with root package name */
    boolean f43677f;

    /* renamed from: g  reason: collision with root package name */
    qg.j<Request> f43678g;

    /* renamed from: h  reason: collision with root package name */
    p f43679h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: OneDriveBusinessFileSystem.java */
    /* loaded from: classes2.dex */
    public class a extends ig.a {

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f43680c;

        a(String str) {
            this.f43680c = str;
        }

        @Override // ig.b
        public CompletableFuture<String> a(URL url) {
            if (b(url)) {
                return CompletableFuture.completedFuture(this.f43680c);
            }
            return CompletableFuture.completedFuture(null);
        }
    }

    public c(com.cv.lufick.common.model.i iVar) {
        super(iVar);
        this.f43677f = true;
        this.f43676e = iVar;
        this.f43679h = new p();
    }

    private String B(SYNC_REMOTE_LOC sync_remote_loc) {
        return "/" + sync_remote_loc.getPath();
    }

    private InputStream C(FSFileModel fSFileModel) {
        Response execute = new OkHttpClient.Builder().connectTimeout(60L, TimeUnit.SECONDS).readTimeout(0L, TimeUnit.MILLISECONDS).build().newCall(new Request.Builder().url(A().j().e().e(fSFileModel.getDocID()).f(new pg.c[0]).r("@microsoft.graph.downloadUrl").p().c().get("@microsoft.graph.downloadUrl").j()).build()).execute();
        if (execute.isSuccessful()) {
            return execute.body().byteStream();
        }
        throw new IOException("Download failed with HTTP " + execute.code());
    }

    private String D(SYNC_REMOTE_LOC sync_remote_loc) {
        return SYNC_REMOTE_LOC.ROOT_LOCATION.getPath() + B(sync_remote_loc) + "/sync_lock";
    }

    private DSException E(Exception exc) {
        String str;
        if (exc == null) {
            return DSException.F(exc);
        }
        if (w4.s(exc.getMessage(), "No refresh token was found.")) {
            return DSException.b(exc);
        }
        if (exc instanceof DSException) {
            return (DSException) exc;
        }
        if (exc instanceof ClientException) {
            if (exc.getCause() instanceof SocketTimeoutException) {
                return new DSException(q3.e(R.string.network_timeout), exc, true);
            }
            if (exc.getCause() instanceof UnknownHostException) {
                return DSException.s(exc);
            }
        }
        if (exc instanceof GraphServiceException) {
            GraphServiceException graphServiceException = (GraphServiceException) exc;
            kg.i f10 = graphServiceException.f();
            if (f10 != null && (str = f10.f47774b) != null) {
                String lowerCase = str.toLowerCase();
                lowerCase.hashCode();
                char c10 = 65535;
                switch (lowerCase.hashCode()) {
                    case -2039104373:
                        if (lowerCase.equals("servicenotavailable")) {
                            c10 = 0;
                            break;
                        }
                        break;
                    case -2024810774:
                        if (lowerCase.equals("badrequest")) {
                            c10 = 1;
                            break;
                        }
                        break;
                    case -1944590550:
                        if (lowerCase.equals("invalidauthenticationtoken")) {
                            c10 = 2;
                            break;
                        }
                        break;
                    case -1831830507:
                        if (lowerCase.equals("invaliduri")) {
                            c10 = 3;
                            break;
                        }
                        break;
                    case -1809672705:
                        if (lowerCase.equals("accessdenied")) {
                            c10 = 4;
                            break;
                        }
                        break;
                    case -1689367449:
                        if (lowerCase.equals("generalexception")) {
                            c10 = 5;
                            break;
                        }
                        break;
                    case -1222116745:
                        if (lowerCase.equals("toomanyrequests")) {
                            c10 = 6;
                            break;
                        }
                        break;
                    case -1195919677:
                        if (lowerCase.equals("userratelimitexceeded")) {
                            c10 = 7;
                            break;
                        }
                        break;
                    case -1061929349:
                        if (lowerCase.equals("serviceunavailable")) {
                            c10 = '\b';
                            break;
                        }
                        break;
                    case -975147211:
                        if (lowerCase.equals("parseerror")) {
                            c10 = '\t';
                            break;
                        }
                        break;
                    case -887083848:
                        if (lowerCase.equals("invalidrequest")) {
                            c10 = '\n';
                            break;
                        }
                        break;
                    case -760146128:
                        if (lowerCase.equals("storagequotaexceeded")) {
                            c10 = 11;
                            break;
                        }
                        break;
                    case -680477777:
                        if (lowerCase.equals("quotalimitreached")) {
                            c10 = '\f';
                            break;
                        }
                        break;
                    case -272724323:
                        if (lowerCase.equals("resourcenotfound")) {
                            c10 = '\r';
                            break;
                        }
                        break;
                    case 544205222:
                        if (lowerCase.equals("invalidrange")) {
                            c10 = 14;
                            break;
                        }
                        break;
                    case 620910836:
                        if (lowerCase.equals("unauthorized")) {
                            c10 = 15;
                            break;
                        }
                        break;
                    case 1005384494:
                        if (lowerCase.equals("ratelimitexceeded")) {
                            c10 = 16;
                            break;
                        }
                        break;
                    case 1259473266:
                        if (lowerCase.equals("entitynotfound")) {
                            c10 = 17;
                            break;
                        }
                        break;
                    case 1503566841:
                        if (lowerCase.equals("forbidden")) {
                            c10 = 18;
                            break;
                        }
                        break;
                    case 1719159919:
                        if (lowerCase.equals("downloadrangenotsatisfiable")) {
                            c10 = 19;
                            break;
                        }
                        break;
                    case 1832171883:
                        if (lowerCase.equals("internalerror")) {
                            c10 = 20;
                            break;
                        }
                        break;
                    case 2124732453:
                        if (lowerCase.equals("insufficientprivileges")) {
                            c10 = 21;
                            break;
                        }
                        break;
                    case 2146660514:
                        if (lowerCase.equals("itemnotfound")) {
                            c10 = 22;
                            break;
                        }
                        break;
                }
                switch (c10) {
                    case 0:
                    case 5:
                    case '\b':
                    case 20:
                        return DSException.z(exc);
                    case 1:
                    case 3:
                    case '\t':
                    case '\n':
                        return new DSException("Invalid request to the service.", exc, true);
                    case 2:
                    case 15:
                        return DSException.b(exc);
                    case 4:
                    case 18:
                    case 21:
                        return DSException.a(exc);
                    case 6:
                    case 7:
                    case 16:
                        return DSException.w(exc);
                    case 11:
                    case '\f':
                        return DSException.d(exc);
                    case '\r':
                    case 17:
                    case 22:
                        return new DSException.CloudFileNotFoundException(exc);
                    case 14:
                    case 19:
                        return new DSException("Invalid document size error.", exc, true);
                }
            }
            int d10 = graphServiceException.d();
            if (d10 != 400) {
                if (d10 != 401) {
                    if (d10 != 403) {
                        if (d10 != 404) {
                            if (d10 != 507) {
                                DSException k10 = DSException.k(d10, exc);
                                if (k10 != null) {
                                    return k10;
                                }
                            } else {
                                return DSException.d(exc);
                            }
                        }
                    } else {
                        return DSException.a(exc);
                    }
                } else {
                    return DSException.b(exc);
                }
            }
            return new DSException.CloudFileNotFoundException(exc);
        }
        DSException j10 = DSException.j(exc);
        if (j10 != null) {
            return j10;
        }
        return o6.a.l(exc);
    }

    private FSFileModel w(DriveItem driveItem) {
        String offsetDateTime;
        FSFileModel fSFileModel = new FSFileModel();
        fSFileModel.setDocID(driveItem.f33703c);
        fSFileModel.setDocName(driveItem.f31749j);
        fSFileModel.setDownloadUrl(driveItem.f31751l);
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            offsetDateTime = driveItem.f31748i.toString();
            fSFileModel.setModifiedDate(simpleDateFormat.parse(offsetDateTime).getTime());
        } catch (Throwable unused) {
        }
        Long l10 = driveItem.H;
        if (l10 != null) {
            fSFileModel.setFileSize(l10.longValue());
        }
        return fSFileModel;
    }

    private void x(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SType sType = SType.ONE_DRIVE;
        if (!TextUtils.isEmpty(CloudFileSystem.r(sType, str2))) {
            return;
        }
        DriveItem driveItem = new DriveItem();
        driveItem.f31749j = str2;
        driveItem.f33367u = new Folder();
        qg.h e10 = A().j().e().e(str);
        try {
            DriveItem p10 = e10.j(str2).f(new pg.c[0]).p();
            if (p10 != null) {
                CloudFileSystem.b(sType, str2, p10.f33703c);
                return;
            }
        } catch (Throwable unused) {
        }
        CloudFileSystem.b(SType.ONE_DRIVE, str2, e10.g().f(new pg.c[0]).j(driveItem).f33703c);
    }

    private void y() {
        try {
            String z10 = z(SYNC_REMOTE_LOC.ROOT_LOCATION.getPath());
            if (!TextUtils.isEmpty(z10)) {
                x(z10, SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION.getPath());
                x(z10, SYNC_REMOTE_LOC.RESULT_IMG_LOCATION.getPath());
                x(z10, SYNC_REMOTE_LOC.PDF_LOCATION.getPath());
                x(z10, SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION.getPath());
                z(SYNC_REMOTE_LOC.USER_DOC_SCANNER_LOCATION.getPath());
                this.f43677f = false;
            }
        } catch (Exception e10) {
            throw E(e10).A(CloudFileSystem.PROCESS_TYPE.CREATE_FOLDER.msg);
        }
    }

    private String z(String str) {
        SType sType = SType.ONE_DRIVE;
        String r10 = CloudFileSystem.r(sType, str);
        if (!TextUtils.isEmpty(r10)) {
            return r10;
        }
        DriveItem driveItem = new DriveItem();
        driveItem.f31749j = str;
        driveItem.f33367u = new Folder();
        qg.h f10 = A().j().e().f();
        try {
            DriveItem p10 = f10.j(str).f(new pg.c[0]).p();
            if (p10 != null) {
                CloudFileSystem.b(sType, str, p10.f33703c);
                return p10.f33703c;
            }
        } catch (Throwable unused) {
        }
        DriveItem j10 = f10.g().f(new pg.c[0]).j(driveItem);
        CloudFileSystem.b(SType.ONE_DRIVE, str, j10.f33703c);
        return j10.f33703c;
    }

    public qg.j<Request> A() {
        try {
            if (this.f43678g == null) {
                if (w4.U0()) {
                    String d10 = this.f43679h.d();
                    if (d10 != null) {
                        this.f43678g = qg.j.g().h(new a(d10)).i();
                    }
                    if (this.f43677f) {
                        y();
                    }
                } else {
                    throw DSException.q();
                }
            }
            return this.f43678g;
        } catch (Exception e10) {
            throw E(e10).A(CloudFileSystem.PROCESS_TYPE.GET_FILE_BY_ID.msg);
        }
    }

    public FSFileModel F(SYNC_REMOTE_LOC sync_remote_loc, File file) {
        qg.j<Request> A;
        long length;
        ArrayList arrayList;
        og.a a10;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            A = A();
            length = file.length();
            DriveItemUploadableProperties driveItemUploadableProperties = new DriveItemUploadableProperties();
            driveItemUploadableProperties.f33378f = file.getName();
            arrayList = new ArrayList();
            arrayList.add(new pg.d("fileSize", String.valueOf(length)));
            arrayList.add(new pg.d("@microsoft.graph.conflictBehavior", "replace"));
            a10 = og.a.a().b(driveItemUploadableProperties).a();
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            String str = SYNC_REMOTE_LOC.ROOT_LOCATION.getPath() + B(sync_remote_loc) + "/" + file.getName();
            if (str.startsWith("/")) {
                str = str.substring(1);
            }
            FSFileModel putIntoBundle = w((DriveItem) new rg.g(A.j().e().f().j(str.replace(TokenAuthenticationScheme.SCHEME_DELIMITER, "%20")).i(a10).e(arrayList).o(), A, fileInputStream, length, DriveItem.class).c(5242880, null, null).f51912b).putIntoBundle(FSFileModel.UPLOAD_TEMP_FILE_KEY, file.getPath());
            w4.q(fileInputStream);
            return putIntoBundle;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            w4.q(fileInputStream2);
            throw th;
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public FSFileModel c(SYNC_REMOTE_LOC sync_remote_loc, String str) {
        File file;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                file = new File(str);
                fileInputStream = new FileInputStream(file);
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            String name = file.getName();
            byte[] e11 = ml.a.e(fileInputStream);
            qg.h f10 = A().i().f();
            FSFileModel w10 = w(f10.j(B(sync_remote_loc) + "/" + name).h().f(new pg.c[0]).g(e11));
            w4.q(fileInputStream);
            return w10;
        } catch (Exception e12) {
            e = e12;
            fileInputStream2 = fileInputStream;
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
        try {
            return w(A().i().f().j(D(sync_remote_loc)).h().f(new pg.c[0]).g(ml.a.e(new ByteArrayInputStream(String.valueOf(System.currentTimeMillis()).getBytes()))));
        } catch (Exception e10) {
            throw E(e10).A(CloudFileSystem.PROCESS_TYPE.CREATE_LOCK_FILE.msg);
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public void i(FSFileModel fSFileModel) {
        try {
            A().j().e().e(fSFileModel.getDocID()).f(new pg.c[0]).o();
        } catch (Exception e10) {
            DSException A = E(e10).A(CloudFileSystem.PROCESS_TYPE.DELETE.msg);
            if (A instanceof DSException.CloudFileNotFoundException) {
                return;
            }
            throw A;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.io.OutputStream, java.io.Closeable, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public void k(FSFileModel fSFileModel, File file) {
        InputStream inputStream;
        ?? r32;
        File file2 = new File(x3.F(com.cv.lufick.common.helper.c.d()), fSFileModel.getDocName());
        InputStream inputStream2 = null;
        try {
            inputStream = C(fSFileModel);
            try {
                r32 = new FileOutputStream(file2);
            } catch (Exception e10) {
                e = e10;
                r32 = 0;
            } catch (Throwable th2) {
                th = th2;
                w4.q(inputStream2);
                w4.q(inputStream);
                throw th;
            }
            try {
                byte[] bArr = new byte[131072];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    r32.write(bArr, 0, read);
                }
                r32.flush();
                w4.q(r32);
                w4.q(inputStream);
                if (file2.length() != fSFileModel.getFileSize() && (fSFileModel = n(fSFileModel.getDocID())) == null) {
                    throw new DSException("An unknown error occurred while retrieving file information from OneDrive cloud storage.", true);
                }
                if (file2.length() == fSFileModel.getFileSize()) {
                    w4.u(file2, file);
                    Log.e("FILE", "downloadFSFileModel: ");
                    r0.h(file2);
                    w4.q(r32);
                    w4.q(inputStream);
                    return;
                }
                throw new DSException("File download incomplete due to network error.", true);
            } catch (Exception e11) {
                e = e11;
                inputStream2 = inputStream;
                r32 = r32;
                try {
                    throw E(e).A(CloudFileSystem.PROCESS_TYPE.DOWNLOAD.msg);
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = inputStream2;
                    inputStream2 = r32;
                    w4.q(inputStream2);
                    w4.q(inputStream);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream2 = r32;
                w4.q(inputStream2);
                w4.q(inputStream);
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            r32 = 0;
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public FSFileModel n(String str) {
        try {
            DriveItem p10 = A().i().e(str).f(new pg.c[0]).p();
            if (p10 != null) {
                return w(p10);
            }
            throw new DSException("An unknown error occurred while retrieving file information from OneDrive cloud storage.", true);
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
            ArrayList<FSFileModel> arrayList = new ArrayList<>();
            qg.h f10 = A().j().e().f();
            for (DriveItemCollectionPage i10 = f10.j(SYNC_REMOTE_LOC.ROOT_LOCATION.getPath() + B(sync_remote_loc)).g().f(new pg.c[0]).i(); i10 != null; i10 = i10.b().f(new pg.c[0]).i()) {
                for (DriveItem driveItem : i10.a()) {
                    arrayList.add(w(driveItem));
                }
                if (i10.b() == null) {
                    break;
                }
            }
            return arrayList;
        } catch (Exception e10) {
            throw E(e10).A(CloudFileSystem.PROCESS_TYPE.LIST.msg);
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public FSFileModel v(SYNC_REMOTE_LOC sync_remote_loc, String str) {
        try {
            try {
                return F(sync_remote_loc, r0.b(new File(str)));
            } catch (Exception e10) {
                throw E(e10).A(CloudFileSystem.PROCESS_TYPE.UPLOAD.msg);
            }
        } finally {
            w4.q(null);
        }
    }
}
