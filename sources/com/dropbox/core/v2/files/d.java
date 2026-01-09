package com.dropbox.core.v2.files;

import com.dropbox.core.DbxWrappedException;
import com.dropbox.core.v2.files.CreateFolderError;
import com.dropbox.core.v2.files.DeleteError;
import com.dropbox.core.v2.files.DownloadError;
import com.dropbox.core.v2.files.GetMetadataError;
import com.dropbox.core.v2.files.ListFolderContinueError;
import com.dropbox.core.v2.files.ListFolderError;
import com.dropbox.core.v2.files.a;
import com.dropbox.core.v2.files.b;
import com.dropbox.core.v2.files.b0;
import com.dropbox.core.v2.files.c;
import com.dropbox.core.v2.files.e;
import com.dropbox.core.v2.files.e0;
import com.dropbox.core.v2.files.f;
import com.dropbox.core.v2.files.h0;
import com.dropbox.core.v2.files.i;
import com.dropbox.core.v2.files.l;
import com.dropbox.core.v2.files.p;
import com.dropbox.core.v2.files.r;
import com.dropbox.core.v2.files.s;
import com.dropbox.core.v2.files.t;
import com.dropbox.core.v2.files.v;
import java.util.Collections;
import java.util.List;
import o8.a;
/* compiled from: DbxUserFilesRequests.java */
/* loaded from: classes2.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private final s8.c f15752a;

    public d(s8.c cVar) {
        this.f15752a = cVar;
    }

    c a(b bVar) {
        try {
            s8.c cVar = this.f15752a;
            return (c) cVar.n(cVar.g().h(), "2/files/create_folder_v2", bVar, false, b.a.f15746b, c.a.f15751b, CreateFolderError.b.f15628b);
        } catch (DbxWrappedException e10) {
            throw new CreateFolderErrorException("2/files/create_folder_v2", e10.e(), e10.f(), (CreateFolderError) e10.d());
        }
    }

    public c b(String str) {
        return a(new b(str));
    }

    f c(e eVar) {
        try {
            s8.c cVar = this.f15752a;
            return (f) cVar.n(cVar.g().h(), "2/files/delete_v2", eVar, false, e.a.f15758b, f.a.f15763b, DeleteError.b.f15637b);
        } catch (DbxWrappedException e10) {
            throw new DeleteErrorException("2/files/delete_v2", e10.e(), e10.f(), (DeleteError) e10.d());
        }
    }

    public f d(String str) {
        return c(new e(str));
    }

    n8.c<l> e(i iVar, List<a.C0650a> list) {
        try {
            s8.c cVar = this.f15752a;
            return cVar.d(cVar.g().i(), "2/files/download", iVar, false, list, i.a.f15774b, l.a.f15801b, DownloadError.b.f15644b);
        } catch (DbxWrappedException e10) {
            throw new DownloadErrorException("2/files/download", e10.e(), e10.f(), (DownloadError) e10.d());
        }
    }

    public n8.c<l> f(String str) {
        return e(new i(str), Collections.emptyList());
    }

    v g(p pVar) {
        try {
            s8.c cVar = this.f15752a;
            return (v) cVar.n(cVar.g().h(), "2/files/get_metadata", pVar, false, p.a.f15820b, v.a.f15849b, GetMetadataError.b.f15649b);
        } catch (DbxWrappedException e10) {
            throw new GetMetadataErrorException("2/files/get_metadata", e10.e(), e10.f(), (GetMetadataError) e10.d());
        }
    }

    public v h(String str) {
        return g(new p(str));
    }

    t i(r rVar) {
        try {
            s8.c cVar = this.f15752a;
            return (t) cVar.n(cVar.g().h(), "2/files/list_folder", rVar, false, r.a.f15834b, t.a.f15840b, ListFolderError.b.f15663b);
        } catch (DbxWrappedException e10) {
            throw new ListFolderErrorException("2/files/list_folder", e10.e(), e10.f(), (ListFolderError) e10.d());
        }
    }

    public t j(String str) {
        return i(new r(str));
    }

    t k(s sVar) {
        try {
            s8.c cVar = this.f15752a;
            return (t) cVar.n(cVar.g().h(), "2/files/list_folder/continue", sVar, false, s.a.f15836b, t.a.f15840b, ListFolderContinueError.b.f15656b);
        } catch (DbxWrappedException e10) {
            throw new ListFolderContinueErrorException("2/files/list_folder/continue", e10.e(), e10.f(), (ListFolderContinueError) e10.d());
        }
    }

    public t l(String str) {
        return k(new s(str));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i0 m(a aVar) {
        s8.c cVar = this.f15752a;
        return new i0(cVar.p(cVar.g().i(), "2/files/upload", aVar, false, a.b.f15741b), this.f15752a.i());
    }

    public a0 n(String str) {
        return new a0(this, a.a(str));
    }

    c0 o(b0 b0Var) {
        s8.c cVar = this.f15752a;
        return new c0(cVar.p(cVar.g().i(), "2/files/upload_session/append_v2", b0Var, false, b0.a.f15749b), this.f15752a.i());
    }

    public c0 p(d0 d0Var) {
        return o(new b0(d0Var));
    }

    public f0 q(d0 d0Var, a aVar) {
        return r(new e0(d0Var, aVar));
    }

    f0 r(e0 e0Var) {
        s8.c cVar = this.f15752a;
        return new f0(cVar.p(cVar.g().i(), "2/files/upload_session/finish", e0Var, false, e0.a.f15761b), this.f15752a.i());
    }

    public b9.c s() {
        return t(new h0());
    }

    b9.c t(h0 h0Var) {
        s8.c cVar = this.f15752a;
        return new b9.c(cVar.p(cVar.g().i(), "2/files/upload_session/start", h0Var, false, h0.a.f15771b), this.f15752a.i());
    }
}
