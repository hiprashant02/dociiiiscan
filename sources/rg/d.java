package rg;

import com.microsoft.graph.core.ClientException;
import com.microsoft.graph.http.GraphServiceException;
import java.util.Objects;
/* compiled from: LargeFileUploadResponse.java */
/* loaded from: classes4.dex */
class d<UploadType> {

    /* renamed from: a  reason: collision with root package name */
    private final String f51905a;

    /* renamed from: b  reason: collision with root package name */
    private final UploadType f51906b;

    /* renamed from: c  reason: collision with root package name */
    private final b f51907c;

    /* renamed from: d  reason: collision with root package name */
    private final ClientException f51908d;

    /* JADX INFO: Access modifiers changed from: protected */
    public d(String str) {
        this.f51905a = str;
        this.f51908d = null;
        this.f51907c = null;
        this.f51906b = null;
    }

    public boolean a() {
        if (this.f51906b == null && this.f51907c == null) {
            return false;
        }
        return true;
    }

    public ClientException b() {
        return this.f51908d;
    }

    public UploadType c() {
        return this.f51906b;
    }

    public String d() {
        return this.f51905a;
    }

    public boolean e() {
        if (this.f51908d != null) {
            return true;
        }
        return false;
    }

    public boolean f() {
        if (this.f51906b == null && this.f51905a == null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d(UploadType uploadtype) {
        this.f51906b = uploadtype;
        this.f51907c = null;
        this.f51908d = null;
        this.f51905a = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d(b bVar) {
        this.f51907c = bVar;
        this.f51906b = null;
        this.f51908d = null;
        this.f51905a = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d(ClientException clientException) {
        this.f51908d = clientException;
        this.f51906b = null;
        this.f51907c = null;
        this.f51905a = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(GraphServiceException graphServiceException) {
        this(new ClientException(graphServiceException.getMessage(), graphServiceException));
        Objects.requireNonNull(graphServiceException, "parameter exception cannot be null");
    }
}
