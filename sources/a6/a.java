package a6;

import android.text.TextUtils;
import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.models.BoxError;
import com.box.androidsdk.content.models.BoxFile;
import com.box.androidsdk.content.models.BoxFolder;
import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxIteratorItems;
import com.box.androidsdk.content.models.BoxSession;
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
import com.cv.lufick.common.model.i;
import com.google.gson.k;
import com.google.gson.l;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
/* compiled from: BoxDriveCloudFileSystem.java */
/* loaded from: classes2.dex */
public class a extends CloudFileSystem {

    /* renamed from: o  reason: collision with root package name */
    public static final String[] f50o = {"id", "name", "created_at", "modified_at", "size", BoxFolder.FIELD_ITEM_COLLECTION};

    /* renamed from: e  reason: collision with root package name */
    String f51e;

    /* renamed from: f  reason: collision with root package name */
    String f52f;

    /* renamed from: g  reason: collision with root package name */
    String f53g;

    /* renamed from: h  reason: collision with root package name */
    String f54h;

    /* renamed from: i  reason: collision with root package name */
    String f55i;

    /* renamed from: j  reason: collision with root package name */
    String f56j;

    /* renamed from: k  reason: collision with root package name */
    i f57k;

    /* renamed from: l  reason: collision with root package name */
    BoxSession f58l;

    /* renamed from: m  reason: collision with root package name */
    private com.box.androidsdk.content.c f59m;

    /* renamed from: n  reason: collision with root package name */
    private com.box.androidsdk.content.b f60n;

    public a(i iVar) {
        super(iVar);
        this.f57k = iVar;
    }

    private BoxSession A() {
        if (this.f58l == null) {
            if (w4.U0()) {
                try {
                    w();
                    this.f58l = new BoxSession(com.cv.lufick.common.helper.c.d(), this.f57k.l());
                } catch (Exception e10) {
                    throw I(e10);
                }
            } else {
                throw DSException.q();
            }
        }
        return this.f58l;
    }

    private com.box.androidsdk.content.b B() {
        if (this.f60n == null) {
            this.f60n = new com.box.androidsdk.content.b(A());
        }
        return this.f60n;
    }

    private String C(Exception exc) {
        BoxError b10;
        BoxError.ErrorContext contextInfo;
        try {
            BoxException boxException = (BoxException) exc.getCause();
            if (boxException != null && (b10 = boxException.b()) != null && boxException.e() == 409 && "item_name_in_use".equals(b10.getError()) && (contextInfo = b10.getContextInfo()) != null && !contextInfo.getConflicts().isEmpty()) {
                return contextInfo.getConflicts().get(0).getId();
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private String D(String str) {
        try {
            int lastIndexOf = str.lastIndexOf(".");
            String substring = str.substring(0, lastIndexOf);
            String substring2 = str.substring(lastIndexOf + 1);
            return substring + "_" + w4.L0() + "." + substring2;
        } catch (Exception e10) {
            throw I(e10);
        }
    }

    private com.box.androidsdk.content.c E() {
        if (this.f59m == null) {
            this.f59m = new com.box.androidsdk.content.c(A());
        }
        return this.f59m;
    }

    private InputStream F(FSFileModel fSFileModel) {
        try {
            return y("https://api.box.com/2.0/files/" + fSFileModel.getDocID() + "/content", A().getAuthInfo().a());
        } catch (Exception e10) {
            throw I(e10).A(CloudFileSystem.PROCESS_TYPE.GET_INPUT_STREAM.msg);
        }
    }

    private ArrayList<FSFileModel> G(String str) {
        ArrayList<FSFileModel> arrayList = new ArrayList<>();
        Iterator<E> it2 = ((BoxIteratorItems) E().h(str).a(f50o).send()).iterator();
        while (it2.hasNext()) {
            BoxItem boxItem = (BoxItem) it2.next();
            if (boxItem instanceof BoxFolder) {
                arrayList.add(x(boxItem));
            }
        }
        return arrayList;
    }

    private String H(String str, ArrayList<FSFileModel> arrayList, SYNC_REMOTE_LOC sync_remote_loc) {
        String str2;
        String r10 = CloudFileSystem.r(SType.BOX_DRIVE, sync_remote_loc.getPath());
        if (!TextUtils.isEmpty(r10)) {
            return r10;
        }
        Iterator<FSFileModel> it2 = arrayList.iterator();
        while (true) {
            if (it2.hasNext()) {
                FSFileModel next = it2.next();
                if (TextUtils.equals(next.getDocName(), sync_remote_loc.getPath())) {
                    str2 = next.getDocID();
                    break;
                }
            } else {
                str2 = null;
                break;
            }
        }
        if (TextUtils.isEmpty(str2)) {
            BoxFolder boxFolder = (BoxFolder) E().c(str, sync_remote_loc.getPath()).send();
            CloudFileSystem.b(SType.BOX_DRIVE, sync_remote_loc.getPath(), boxFolder.getId());
            return boxFolder.getId();
        }
        return str2;
    }

    private BoxFile J(SYNC_REMOTE_LOC sync_remote_loc, Exception exc, InputStream inputStream, String str) {
        DSException A = I(exc).A(CloudFileSystem.PROCESS_TYPE.UPLOAD.msg);
        if (A instanceof DSException.CloudFileNotFoundException) {
            return (BoxFile) B().j(inputStream, str, z(sync_remote_loc)).send();
        }
        if (A instanceof DSException.FileAlreadyExist) {
            String C = C(A);
            if (C != null) {
                return (BoxFile) B().i(inputStream, C).send();
            }
            throw new DSException.CloudClearLocalFilesException(A);
        }
        throw A;
    }

    public static void w() {
        com.box.androidsdk.content.f.f9376c = "4joqipepvjnkz25kon7shqfo70n3rqsp";
        com.box.androidsdk.content.f.f9377d = "S8hliVagjRad3QceeUioEMAin3sZxQCf";
        com.box.androidsdk.content.f.f9379f = "https://app.box.com/static/sync_redirect.html";
    }

    private FSFileModel x(BoxItem boxItem) {
        FSFileModel fSFileModel = new FSFileModel();
        fSFileModel.setDocID(boxItem.getId());
        fSFileModel.setDocName(boxItem.getName());
        fSFileModel.setModifiedDate(boxItem.getModifiedAt().getTime());
        fSFileModel.setFileSize(boxItem.getSize().longValue());
        return fSFileModel;
    }

    private String z(SYNC_REMOTE_LOC sync_remote_loc) {
        String str;
        try {
            if (this.f52f == null || this.f53g == null || this.f54h == null || this.f56j == null || this.f55i == null) {
                ArrayList<FSFileModel> G = G("0");
                this.f51e = H("0", G, SYNC_REMOTE_LOC.ROOT_LOCATION);
                this.f56j = H("0", G, SYNC_REMOTE_LOC.USER_DOC_SCANNER_LOCATION);
                ArrayList<FSFileModel> G2 = G(this.f51e);
                this.f52f = H(this.f51e, G2, SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION);
                this.f53g = H(this.f51e, G2, SYNC_REMOTE_LOC.RESULT_IMG_LOCATION);
                this.f54h = H(this.f51e, G2, SYNC_REMOTE_LOC.PDF_LOCATION);
                this.f55i = H(this.f51e, G2, SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION);
            }
            if (sync_remote_loc == SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION) {
                str = this.f52f;
            } else if (sync_remote_loc == SYNC_REMOTE_LOC.RESULT_IMG_LOCATION) {
                str = this.f53g;
            } else if (sync_remote_loc == SYNC_REMOTE_LOC.PDF_LOCATION) {
                str = this.f54h;
            } else if (sync_remote_loc == SYNC_REMOTE_LOC.USER_DOC_SCANNER_LOCATION) {
                str = this.f56j;
            } else if (sync_remote_loc == SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION) {
                str = this.f55i;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            throw new DSException("Unable to create directory in box drive:" + sync_remote_loc.name(), true);
        } catch (Exception e10) {
            throw I(e10);
        }
    }

    public DSException I(Exception exc) {
        String d10;
        k g10;
        com.google.gson.i s10;
        if (exc == null) {
            return DSException.F(null);
        }
        if (exc instanceof DSException) {
            return (DSException) exc;
        }
        boolean z10 = exc instanceof BoxException;
        if (z10) {
            BoxException boxException = (BoxException) exc;
            BoxException.ErrorType c10 = boxException.c();
            if (c10 == null) {
                return DSException.F(exc);
            }
            if (c10 != BoxException.ErrorType.INVALID_GRANT_TOKEN_EXPIRED && c10 != BoxException.ErrorType.INVALID_GRANT_INVALID_TOKEN && c10 != BoxException.ErrorType.INVALID_CLIENT && c10 != BoxException.ErrorType.UNAUTHORIZED_DEVICE && c10 != BoxException.ErrorType.UNAUTHORIZED) {
                if (c10 != BoxException.ErrorType.ACCESS_DENIED && c10 != BoxException.ErrorType.SERVICE_BLOCKED && c10 != BoxException.ErrorType.NEW_OWNER_NOT_COLLABORATOR) {
                    if (c10 != BoxException.ErrorType.PASSWORD_RESET_REQUIRED && c10 != BoxException.ErrorType.GRACE_PERIOD_EXPIRED) {
                        if (c10 == BoxException.ErrorType.TEMPORARILY_UNAVAILABLE) {
                            return DSException.B(exc);
                        }
                        if (c10 == BoxException.ErrorType.NETWORK_ERROR) {
                            return DSException.p(exc);
                        }
                        if (c10 != BoxException.ErrorType.LOCATION_BLOCKED && c10 != BoxException.ErrorType.IP_BLOCKED) {
                            try {
                                if (c10 == BoxException.ErrorType.OTHER && (d10 = ((BoxException) exc).d()) != null && (g10 = l.d(d10).g()) != null && (s10 = g10.s("code")) != null && TextUtils.equals(s10.j(), "storage_limit_exceeded")) {
                                    return DSException.d(exc);
                                }
                            } catch (Exception unused) {
                            }
                            int e10 = boxException.e();
                            if (e10 == 404) {
                                return new DSException.CloudFileNotFoundException(exc);
                            }
                            if (e10 == 409) {
                                return new DSException.FileAlreadyExist(exc.getMessage(), exc);
                            }
                            Exception i10 = DSException.i(e10, exc);
                            if (i10 instanceof DSException) {
                                return (DSException) i10;
                            }
                        } else {
                            return DSException.a(exc);
                        }
                    } else {
                        return DSException.a(exc);
                    }
                } else {
                    return DSException.a(exc);
                }
            } else {
                return DSException.b(exc);
            }
        }
        if (w4.s(exc.getMessage(), "network error")) {
            return DSException.p(exc);
        }
        if (w4.s(exc.getMessage(), "after 20000ms")) {
            return DSException.s(exc);
        }
        DSException j10 = DSException.j(exc);
        if (j10 != null) {
            return j10;
        }
        if (z10) {
            String str = exc.getMessage() + "\n\n" + ((BoxException) exc).d();
            if (TextUtils.isEmpty(str)) {
                str = q3.e(R.string.unknown_error);
            }
            return new DSException(str, exc, true);
        }
        return o6.a.l(exc);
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
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            String z10 = z(sync_remote_loc);
            FSFileModel x10 = x((BoxFile) B().j(fileInputStream, D(file.getName()), z10).send());
            w4.q(fileInputStream);
            return x10;
        } catch (Exception e11) {
            e = e11;
            throw I(e).A(CloudFileSystem.PROCESS_TYPE.AUTO_UPLOAD.msg);
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            w4.q(fileInputStream2);
            throw th;
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public FSFileModel f(SYNC_REMOTE_LOC sync_remote_loc) {
        BoxFile J;
        try {
            FSFileModel o10 = o("sync_lock", sync_remote_loc);
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(String.valueOf(System.currentTimeMillis()).getBytes());
            try {
                if (o10 != null) {
                    J = (BoxFile) B().i(byteArrayInputStream, o10.getDocID()).send();
                } else {
                    J = (BoxFile) B().j(byteArrayInputStream, "sync_lock", z(sync_remote_loc)).send();
                }
            } catch (Exception e10) {
                J = J(sync_remote_loc, e10, byteArrayInputStream, "sync_lock");
            }
            return x(J);
        } catch (Exception e11) {
            throw I(e11).A(CloudFileSystem.PROCESS_TYPE.CREATE_LOCK_FILE.msg);
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public void i(FSFileModel fSFileModel) {
        try {
            B().c(fSFileModel.getDocID()).send();
        } catch (Exception e10) {
            DSException A = I(e10).A(CloudFileSystem.PROCESS_TYPE.DELETE.msg);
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
            inputStream = F(fSFileModel);
            try {
                r32 = new FileOutputStream(file2);
                try {
                    byte[] bArr = new byte[4096];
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
                        throw new DSException("An unknown error occurred while retrieving file information from cloud storage.", true);
                    }
                    if (file2.length() == fSFileModel.getFileSize()) {
                        w4.u(file2, file);
                        r0.h(file2);
                        w4.q(r32);
                        w4.q(inputStream);
                        return;
                    }
                    throw new DSException("File download incomplete due to network error.", true);
                } catch (Exception e10) {
                    e = e10;
                    inputStream2 = inputStream;
                    r32 = r32;
                    try {
                        throw I(e).A(CloudFileSystem.PROCESS_TYPE.DOWNLOAD.msg);
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStream2;
                        inputStream2 = r32;
                        w4.q(inputStream2);
                        w4.q(inputStream);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStream2 = r32;
                    w4.q(inputStream2);
                    w4.q(inputStream);
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                r32 = 0;
            } catch (Throwable th4) {
                th = th4;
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
            return x((BoxFile) B().h(str).send());
        } catch (Exception e10) {
            DSException A = I(e10).A(CloudFileSystem.PROCESS_TYPE.GET_FILE_BY_ID.msg);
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
            Iterator<E> it2 = ((BoxFolder) E().f(z(sync_remote_loc)).a(f50o).d(-1).send()).getItemCollection().iterator();
            while (it2.hasNext()) {
                BoxItem boxItem = (BoxItem) it2.next();
                if (boxItem instanceof BoxFile) {
                    arrayList.add(x(boxItem));
                }
            }
            return arrayList;
        } catch (Exception e10) {
            throw I(e10).A(CloudFileSystem.PROCESS_TYPE.LIST.msg);
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public FSFileModel v(SYNC_REMOTE_LOC sync_remote_loc, String str) {
        File b10;
        FileInputStream fileInputStream;
        BoxFile J;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                b10 = r0.b(new File(str));
                fileInputStream = new FileInputStream(b10);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            try {
                FSFileModel o10 = o(b10.getName(), sync_remote_loc);
                try {
                    if (o10 != null) {
                        J = (BoxFile) B().i(fileInputStream, o10.getDocID()).send();
                    } else {
                        J = (BoxFile) B().j(fileInputStream, b10.getName(), z(sync_remote_loc)).send();
                    }
                } catch (Exception e11) {
                    J = J(sync_remote_loc, e11, fileInputStream, b10.getName());
                }
                FSFileModel putIntoBundle = x(J).putIntoBundle(FSFileModel.UPLOAD_TEMP_FILE_KEY, b10.getPath());
                w4.q(fileInputStream);
                return putIntoBundle;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream2 = fileInputStream;
                w4.q(fileInputStream2);
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            throw I(e).A(CloudFileSystem.PROCESS_TYPE.UPLOAD.msg);
        }
    }

    public InputStream y(String str, String str2) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient build = builder.connectTimeout(60L, timeUnit).writeTimeout(60L, timeUnit).readTimeout(60L, timeUnit).cache(null).build();
        Request.Builder addHeader = new Request.Builder().url(str).get().addHeader("cache-control", "no-cache");
        Response execute = build.newCall(addHeader.addHeader("Authorization", "Bearer " + str2).build()).execute();
        if (execute.isSuccessful()) {
            return execute.body().byteStream();
        }
        if (execute.code() == 404) {
            throw new DSException.CloudFileNotFoundException(new DSException("File not found on cloud storage", false));
        }
        throw DSException.i(execute.code(), new DSException(q3.e(R.string.unknown_error), false));
    }
}
