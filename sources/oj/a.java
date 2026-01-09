package oj;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.d1;
import com.google.protobuf.t0;
import io.grpc.j0;
import io.grpc.t;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;
/* compiled from: ProtoInputStream.java */
/* loaded from: classes5.dex */
final class a extends InputStream implements t, j0 {

    /* renamed from: a  reason: collision with root package name */
    private t0 f49570a;

    /* renamed from: b  reason: collision with root package name */
    private final d1<?> f49571b;

    /* renamed from: c  reason: collision with root package name */
    private ByteArrayInputStream f49572c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(t0 t0Var, d1<?> d1Var) {
        this.f49570a = t0Var;
        this.f49571b = d1Var;
    }

    @Override // java.io.InputStream
    public int available() {
        t0 t0Var = this.f49570a;
        if (t0Var != null) {
            return t0Var.getSerializedSize();
        }
        ByteArrayInputStream byteArrayInputStream = this.f49572c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.available();
        }
        return 0;
    }

    @Override // io.grpc.t
    public int b(OutputStream outputStream) {
        t0 t0Var = this.f49570a;
        if (t0Var != null) {
            int serializedSize = t0Var.getSerializedSize();
            this.f49570a.writeTo(outputStream);
            this.f49570a = null;
            return serializedSize;
        }
        ByteArrayInputStream byteArrayInputStream = this.f49572c;
        if (byteArrayInputStream != null) {
            int a10 = (int) b.a(byteArrayInputStream, outputStream);
            this.f49572c = null;
            return a10;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public t0 c() {
        t0 t0Var = this.f49570a;
        if (t0Var != null) {
            return t0Var;
        }
        throw new IllegalStateException("message not available");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d1<?> d() {
        return this.f49571b;
    }

    @Override // java.io.InputStream
    public int read() {
        if (this.f49570a != null) {
            this.f49572c = new ByteArrayInputStream(this.f49570a.toByteArray());
            this.f49570a = null;
        }
        ByteArrayInputStream byteArrayInputStream = this.f49572c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read();
        }
        return -1;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        t0 t0Var = this.f49570a;
        if (t0Var != null) {
            int serializedSize = t0Var.getSerializedSize();
            if (serializedSize == 0) {
                this.f49570a = null;
                this.f49572c = null;
                return -1;
            } else if (i11 >= serializedSize) {
                CodedOutputStream newInstance = CodedOutputStream.newInstance(bArr, i10, serializedSize);
                this.f49570a.writeTo(newInstance);
                newInstance.flush();
                newInstance.checkNoSpaceLeft();
                this.f49570a = null;
                this.f49572c = null;
                return serializedSize;
            } else {
                this.f49572c = new ByteArrayInputStream(this.f49570a.toByteArray());
                this.f49570a = null;
            }
        }
        ByteArrayInputStream byteArrayInputStream = this.f49572c;
        if (byteArrayInputStream != null) {
            return byteArrayInputStream.read(bArr, i10, i11);
        }
        return -1;
    }
}
