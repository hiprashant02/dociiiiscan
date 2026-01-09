package kg;
/* compiled from: IHttpProvider.java */
/* loaded from: classes4.dex */
public interface k<nativeRequestType> {
    <Result, BodyType> Result a(l lVar, Class<Result> cls, BodyType bodytype);

    <Result, BodyType, DeserializeType> Result b(l lVar, Class<Result> cls, BodyType bodytype, m<Result, DeserializeType> mVar);
}
