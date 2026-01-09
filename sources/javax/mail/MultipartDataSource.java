package javax.mail;

import javax.activation.DataSource;
/* loaded from: classes5.dex */
public interface MultipartDataSource extends DataSource {
    BodyPart getBodyPart(int i10);

    int getCount();
}
