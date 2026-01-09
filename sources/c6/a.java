package c6;

import android.text.TextUtils;
import com.cv.lufick.cloudsystem.CloudFileSystem;
import com.cv.lufick.cloudsystem.FSFileModel;
import com.cv.lufick.cloudsystem.sync.SYNC_REMOTE_LOC;
import com.cv.lufick.cloudsystem.sync.r0;
import com.cv.lufick.common.exceptions.DSException;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.x3;
import com.cv.lufick.common.misc.SType;
import com.cv.lufick.common.model.i;
import com.dropbox.core.DbxApiException;
import com.dropbox.core.InvalidAccessTokenException;
import com.dropbox.core.NetworkIOException;
import com.dropbox.core.RateLimitException;
import com.dropbox.core.RetryException;
import com.dropbox.core.ServerException;
import com.dropbox.core.android.DropboxParseException;
import com.dropbox.core.v2.files.DeleteError;
import com.dropbox.core.v2.files.DeleteErrorException;
import com.dropbox.core.v2.files.DownloadError;
import com.dropbox.core.v2.files.DownloadErrorException;
import com.dropbox.core.v2.files.GetMetadataErrorException;
import com.dropbox.core.v2.files.LookupError;
import com.dropbox.core.v2.files.WriteMode;
import com.dropbox.core.v2.files.a;
import com.dropbox.core.v2.files.d0;
import com.dropbox.core.v2.files.l;
import com.dropbox.core.v2.files.t;
import com.dropbox.core.v2.files.v;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import z5.o0;
/* compiled from: DropBoxCloudFileSystem.java */
/* loaded from: classes2.dex */
public class a extends CloudFileSystem {

    /* renamed from: e  reason: collision with root package name */
    private s8.a f7927e;

    /* renamed from: f  reason: collision with root package name */
    i f7928f;

    public a(i iVar) {
        super(iVar);
        this.f7927e = null;
        this.f7928f = iVar;
    }

    private String A(SYNC_REMOTE_LOC sync_remote_loc) {
        return "/" + sync_remote_loc.getPath().toLowerCase();
    }

    private o0 B(FSFileModel fSFileModel) {
        try {
            n8.c<l> f10 = z().b().f(fSFileModel.getDocID());
            return new o0(f10.c(), f10.d().e());
        } catch (Exception e10) {
            throw C(e10).A(CloudFileSystem.PROCESS_TYPE.GET_INPUT_STREAM.msg);
        }
    }

    private DSException C(Exception exc) {
        DeleteError deleteError;
        LookupError c10;
        DownloadError downloadError;
        LookupError b10;
        if ((exc instanceof DownloadErrorException) && (downloadError = ((DownloadErrorException) exc).f15645c) != null && (b10 = downloadError.b()) != null && b10.b()) {
            return new DSException.CloudFileNotFoundException(exc);
        }
        if ((exc instanceof DeleteErrorException) && (deleteError = ((DeleteErrorException) exc).f15638c) != null && (c10 = deleteError.c()) != null && c10.b()) {
            return new DSException.CloudFileNotFoundException(exc);
        }
        if (exc instanceof GetMetadataErrorException) {
            GetMetadataErrorException getMetadataErrorException = (GetMetadataErrorException) exc;
            if (getMetadataErrorException.f15650c.c() && getMetadataErrorException.f15650c.b().b()) {
                return new DSException.CloudFileNotFoundException(exc);
            }
        }
        if (exc == null) {
            return DSException.F(null);
        }
        if (exc instanceof ServerException) {
            return DSException.z(exc);
        }
        if (exc instanceof DSException) {
            return (DSException) exc;
        }
        if (exc instanceof DropboxParseException) {
            return DSException.n(exc);
        }
        if (exc instanceof NetworkIOException) {
            return DSException.o(exc, true);
        }
        if (exc instanceof InvalidAccessTokenException) {
            return DSException.b(exc);
        }
        if (exc instanceof RateLimitException) {
            return DSException.z(exc);
        }
        if (exc instanceof RetryException) {
            return DSException.s(exc);
        }
        if (w4.s(o6.a.d(exc), "insufficient_space")) {
            return DSException.d(exc);
        }
        DSException j10 = DSException.j(exc);
        if (j10 != null) {
            return j10;
        }
        if (exc instanceof DbxApiException) {
            DbxApiException dbxApiException = (DbxApiException) exc;
            if (dbxApiException.b() != null && !TextUtils.isEmpty(dbxApiException.b().a())) {
                return DSException.E(dbxApiException.b().a(), exc, true);
            }
        }
        return o6.a.l(exc);
    }

    private FSFileModel w(l lVar) {
        FSFileModel fSFileModel = new FSFileModel();
        fSFileModel.setDocID(lVar.a());
        fSFileModel.setDocName(lVar.c());
        fSFileModel.setDownloadUrl(lVar.a());
        fSFileModel.setModifiedDate(lVar.d().getTime());
        fSFileModel.setFileSize(lVar.e());
        return fSFileModel;
    }

    private void x(s8.a aVar, SYNC_REMOTE_LOC sync_remote_loc, ArrayList<String> arrayList) {
        SType sType = SType.DROP_BOX;
        if (!TextUtils.isEmpty(CloudFileSystem.r(sType, sync_remote_loc.getPath()))) {
            return;
        }
        if (!arrayList.contains(A(sync_remote_loc))) {
            CloudFileSystem.b(sType, sync_remote_loc.getPath(), aVar.b().b(A(sync_remote_loc)).a().a());
            r2.j("DROPBOX folder created:" + A(sync_remote_loc), 2);
            return;
        }
        Iterator<String> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String next = it2.next();
            if (next.contains(A(sync_remote_loc))) {
                CloudFileSystem.b(SType.DROP_BOX, sync_remote_loc.getPath(), next);
            }
        }
    }

    private void y(s8.a aVar) {
        try {
            ArrayList<String> arrayList = new ArrayList<>();
            t j10 = aVar.b().j("");
            while (true) {
                for (v vVar : j10.b()) {
                    arrayList.add(vVar.a());
                }
                if (!j10.c()) {
                    r2.j("DROPBOX Root list:" + arrayList.toString(), 2);
                    x(aVar, SYNC_REMOTE_LOC.ORIGINAL_IMG_LOCATION, arrayList);
                    x(aVar, SYNC_REMOTE_LOC.RESULT_IMG_LOCATION, arrayList);
                    x(aVar, SYNC_REMOTE_LOC.PDF_LOCATION, arrayList);
                    x(aVar, SYNC_REMOTE_LOC.USER_DOC_SCANNER_LOCATION, arrayList);
                    x(aVar, SYNC_REMOTE_LOC.DOCUMENT_MANAGER_LOCATION, arrayList);
                    return;
                }
                j10 = aVar.b().l(j10.a());
            }
        } catch (Exception e10) {
            throw C(e10);
        }
    }

    public FSFileModel D(SYNC_REMOTE_LOC sync_remote_loc, File file, boolean z10) {
        long length = file.length();
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[8388608];
            int read = fileInputStream.read(bArr);
            String a10 = z().b().s().f(new ByteArrayInputStream(bArr, 0, read)).a();
            long j10 = read;
            while (j10 < length) {
                int read2 = fileInputStream.read(bArr, 0, (int) Math.min(8388608L, length - j10));
                z().b().p(new d0(a10, j10)).f(new ByteArrayInputStream(bArr, 0, read2));
                j10 += read2;
            }
            d0 d0Var = new d0(a10, j10);
            a.C0309a a11 = com.dropbox.core.v2.files.a.a(A(sync_remote_loc) + "/" + file.getName());
            if (z10) {
                a11.c(WriteMode.f15722d);
            } else {
                a11.b(Boolean.TRUE);
                a11.c(WriteMode.f15721c);
            }
            FSFileModel w10 = w(z().b().q(d0Var, a11.a()).f(new ByteArrayInputStream(new byte[0])));
            fileInputStream.close();
            return w10;
        } catch (Exception e10) {
            throw C(e10).A(CloudFileSystem.PROCESS_TYPE.UPLOAD.msg);
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public FSFileModel c(SYNC_REMOTE_LOC sync_remote_loc, String str) {
        FileInputStream fileInputStream;
        File file = new File(str);
        if (file.length() > 104857600) {
            return D(sync_remote_loc, file, false);
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e10) {
            e = e10;
        }
        try {
            String name = file.getName();
            com.dropbox.core.v2.files.d b10 = z().b();
            FSFileModel w10 = w(b10.n(A(sync_remote_loc) + "/" + name).d(Boolean.TRUE).e(WriteMode.f15721c).b(fileInputStream));
            w4.q(fileInputStream);
            return w10;
        } catch (Exception e11) {
            e = e11;
            throw C(e).A(CloudFileSystem.PROCESS_TYPE.AUTO_UPLOAD.msg);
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
            com.dropbox.core.v2.files.d b10 = z().b();
            return w(b10.n(A(sync_remote_loc) + "/sync_lock").e(WriteMode.f15722d).b(new ByteArrayInputStream(String.valueOf(System.currentTimeMillis()).getBytes())));
        } catch (Exception e10) {
            throw C(e10).A(CloudFileSystem.PROCESS_TYPE.CREATE_LOCK_FILE.msg);
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public void i(FSFileModel fSFileModel) {
        try {
            z().b().d(fSFileModel.getDocID());
        } catch (Exception e10) {
            DSException A = C(e10).A(CloudFileSystem.PROCESS_TYPE.DELETE.msg);
            if (A instanceof DSException.CloudFileNotFoundException) {
                return;
            }
            throw A;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.io.OutputStream, java.io.Closeable, java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r8v8 */
    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public void k(FSFileModel fSFileModel, File file) {
        InputStream inputStream;
        ?? r82;
        long a10;
        File file2 = new File(x3.F(com.cv.lufick.common.helper.c.d()), fSFileModel.getDocName());
        InputStream inputStream2 = null;
        try {
            o0 B = B(fSFileModel);
            inputStream = B.b();
            try {
                a10 = B.a();
                r82 = new FileOutputStream(file2);
            } catch (Exception e10) {
                e = e10;
                r82 = 0;
            } catch (Throwable th2) {
                th = th2;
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
                    r82.write(bArr, 0, read);
                }
                r82.flush();
                w4.q(r82);
                w4.q(inputStream);
                if (file2.length() == a10) {
                    w4.u(file2, file);
                    r0.h(file2);
                    w4.q(r82);
                    w4.q(inputStream);
                    return;
                }
                throw new DSException("File download incomplete due to network error.", true);
            } catch (Exception e11) {
                e = e11;
                inputStream2 = inputStream;
                r82 = r82;
                try {
                    throw C(e).A(CloudFileSystem.PROCESS_TYPE.DOWNLOAD.msg);
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = inputStream2;
                    inputStream2 = r82;
                    w4.q(inputStream2);
                    w4.q(inputStream);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                inputStream2 = r82;
                w4.q(inputStream2);
                w4.q(inputStream);
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            r82 = 0;
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public FSFileModel n(String str) {
        try {
            v h10 = z().b().h(str);
            if (!(h10 instanceof l)) {
                return null;
            }
            return w((l) h10);
        } catch (Exception e10) {
            DSException A = C(e10).A(CloudFileSystem.PROCESS_TYPE.GET_FILE_BY_ID.msg);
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
            t j10 = z().b().j(A(sync_remote_loc));
            while (true) {
                for (v vVar : j10.b()) {
                    if (vVar instanceof l) {
                        arrayList.add(w((l) vVar));
                    }
                }
                if (!j10.c()) {
                    r2.j("Dropbox Remote dir:" + sync_remote_loc.name() + "| size:" + arrayList.size(), 3);
                    return arrayList;
                }
                j10 = z().b().l(j10.a());
            }
        } catch (Exception e10) {
            throw C(e10).A(CloudFileSystem.PROCESS_TYPE.LIST.msg);
        }
    }

    @Override // com.cv.lufick.cloudsystem.CloudFileSystem
    public FSFileModel v(SYNC_REMOTE_LOC sync_remote_loc, String str) {
        FileInputStream fileInputStream;
        File b10 = r0.b(new File(str));
        if (b10.length() > 104857600) {
            return D(sync_remote_loc, b10, true);
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(b10);
            } catch (Exception e10) {
                e = e10;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            String name = b10.getName();
            com.dropbox.core.v2.files.d b11 = z().b();
            FSFileModel putIntoBundle = w(b11.n(A(sync_remote_loc) + "/" + name).e(WriteMode.f15722d).b(fileInputStream)).putIntoBundle(FSFileModel.UPLOAD_TEMP_FILE_KEY, b10.getPath());
            w4.q(fileInputStream);
            return putIntoBundle;
        } catch (Exception e11) {
            e = e11;
            fileInputStream2 = fileInputStream;
            throw C(e).A(CloudFileSystem.PROCESS_TYPE.UPLOAD.msg);
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            w4.q(fileInputStream2);
            throw th;
        }
    }

    public s8.a z() {
        if (this.f7927e == null) {
            String l10 = this.f7928f.l();
            if (!TextUtils.isEmpty(l10)) {
                e eVar = new e();
                eVar.b(l10);
                s8.a a10 = eVar.a();
                this.f7927e = a10;
                y(a10);
            } else {
                throw DSException.b(null);
            }
        }
        return this.f7927e;
    }
}
