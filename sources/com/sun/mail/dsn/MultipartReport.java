package com.sun.mail.dsn;

import java.io.IOException;
import java.util.Vector;
import javax.activation.DataSource;
import javax.mail.BodyPart;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.internet.ContentType;
import javax.mail.internet.InternetHeaders;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
/* loaded from: classes3.dex */
public class MultipartReport extends MimeMultipart {
    protected boolean constructed;

    public MultipartReport() {
        super("report");
        setBodyPart(new MimeBodyPart(), 0);
        setBodyPart(new MimeBodyPart(), 1);
        this.constructed = true;
    }

    private synchronized void setBodyPart(BodyPart bodyPart, int i10) {
        if (this.parts == null) {
            this.parts = new Vector();
        }
        if (i10 < this.parts.size()) {
            super.removeBodyPart(i10);
        }
        super.addBodyPart(bodyPart, i10);
    }

    @Override // javax.mail.internet.MimeMultipart, javax.mail.Multipart
    public synchronized void addBodyPart(BodyPart bodyPart) {
        if (!this.constructed) {
            super.addBodyPart(bodyPart);
        } else {
            throw new MessagingException("Can't add body parts to multipart/report 1");
        }
    }

    public synchronized DeliveryStatus getDeliveryStatus() {
        if (getCount() < 2) {
            return null;
        }
        BodyPart bodyPart = getBodyPart(1);
        if (!bodyPart.isMimeType("message/delivery-status")) {
            return null;
        }
        try {
            return (DeliveryStatus) bodyPart.getContent();
        } catch (IOException e10) {
            throw new MessagingException("IOException getting DeliveryStatus", e10);
        }
    }

    public synchronized MimeMessage getReturnedMessage() {
        if (getCount() < 3) {
            return null;
        }
        BodyPart bodyPart = getBodyPart(2);
        if (!bodyPart.isMimeType("message/rfc822") && !bodyPart.isMimeType("text/rfc822-headers")) {
            return null;
        }
        try {
            return (MimeMessage) bodyPart.getContent();
        } catch (IOException e10) {
            throw new MessagingException("IOException getting ReturnedMessage", e10);
        }
    }

    public synchronized String getText() {
        try {
            BodyPart bodyPart = getBodyPart(0);
            if (bodyPart.isMimeType("text/plain")) {
                return (String) bodyPart.getContent();
            }
            if (bodyPart.isMimeType("multipart/alternative")) {
                Multipart multipart = (Multipart) bodyPart.getContent();
                for (int i10 = 0; i10 < multipart.getCount(); i10++) {
                    BodyPart bodyPart2 = multipart.getBodyPart(i10);
                    if (bodyPart2.isMimeType("text/plain")) {
                        return (String) bodyPart2.getContent();
                    }
                }
            }
            return null;
        } catch (IOException e10) {
            throw new MessagingException("Exception getting text content", e10);
        }
    }

    public synchronized MimeBodyPart getTextBodyPart() {
        return (MimeBodyPart) getBodyPart(0);
    }

    @Override // javax.mail.internet.MimeMultipart, javax.mail.Multipart
    public boolean removeBodyPart(BodyPart bodyPart) {
        throw new MessagingException("Can't remove body parts from multipart/report");
    }

    public synchronized void setDeliveryStatus(DeliveryStatus deliveryStatus) {
        MimeBodyPart mimeBodyPart = new MimeBodyPart();
        mimeBodyPart.setContent(deliveryStatus, "message/delivery-status");
        setBodyPart(mimeBodyPart, 2);
        ContentType contentType = new ContentType(this.contentType);
        contentType.setParameter("report-type", "delivery-status");
        this.contentType = contentType.toString();
    }

    public synchronized void setReturnedMessage(MimeMessage mimeMessage) {
        if (mimeMessage == null) {
            BodyPart bodyPart = (BodyPart) this.parts.elementAt(2);
            super.removeBodyPart(2);
            return;
        }
        MimeBodyPart mimeBodyPart = new MimeBodyPart();
        if (mimeMessage instanceof MessageHeaders) {
            mimeBodyPart.setContent(mimeMessage, "text/rfc822-headers");
        } else {
            mimeBodyPart.setContent(mimeMessage, "message/rfc822");
        }
        setBodyPart(mimeBodyPart, 2);
    }

    @Override // javax.mail.internet.MimeMultipart
    public synchronized void setSubType(String str) {
        throw new MessagingException("Can't change subtype of MultipartReport");
    }

    public synchronized void setText(String str) {
        MimeBodyPart mimeBodyPart = new MimeBodyPart();
        mimeBodyPart.setText(str);
        setBodyPart(mimeBodyPart, 0);
    }

    public synchronized void setTextBodyPart(MimeBodyPart mimeBodyPart) {
        setBodyPart(mimeBodyPart, 0);
    }

    @Override // javax.mail.internet.MimeMultipart, javax.mail.Multipart
    public void removeBodyPart(int i10) {
        throw new MessagingException("Can't remove body parts from multipart/report");
    }

    @Override // javax.mail.internet.MimeMultipart, javax.mail.Multipart
    public synchronized void addBodyPart(BodyPart bodyPart, int i10) {
        throw new MessagingException("Can't add body parts to multipart/report 2");
    }

    public MultipartReport(String str, DeliveryStatus deliveryStatus) {
        super("report");
        ContentType contentType = new ContentType(this.contentType);
        contentType.setParameter("report-type", "delivery-status");
        this.contentType = contentType.toString();
        MimeBodyPart mimeBodyPart = new MimeBodyPart();
        mimeBodyPart.setText(str);
        setBodyPart(mimeBodyPart, 0);
        MimeBodyPart mimeBodyPart2 = new MimeBodyPart();
        mimeBodyPart2.setContent(deliveryStatus, "message/delivery-status");
        setBodyPart(mimeBodyPart2, 1);
        this.constructed = true;
    }

    public MultipartReport(String str, DeliveryStatus deliveryStatus, MimeMessage mimeMessage) {
        this(str, deliveryStatus);
        if (mimeMessage != null) {
            MimeBodyPart mimeBodyPart = new MimeBodyPart();
            mimeBodyPart.setContent(mimeMessage, "message/rfc822");
            setBodyPart(mimeBodyPart, 2);
        }
    }

    public MultipartReport(String str, DeliveryStatus deliveryStatus, InternetHeaders internetHeaders) {
        this(str, deliveryStatus);
        if (internetHeaders != null) {
            MimeBodyPart mimeBodyPart = new MimeBodyPart();
            mimeBodyPart.setContent(new MessageHeaders(internetHeaders), "text/rfc822-headers");
            setBodyPart(mimeBodyPart, 2);
        }
    }

    public MultipartReport(DataSource dataSource) {
        super(dataSource);
        parse();
        this.constructed = true;
    }
}
