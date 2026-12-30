package com.android.apksig.internal.util;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class X509CertificateUtils {
    public static final byte[] BEGIN_CERT_HEADER = null;
    public static final byte[] END_CERT_FOOTER = null;
    private static java.security.cert.CertificateFactory sCertFactory;

    static {
            r0 = 0
            com.android.apksig.internal.util.X509CertificateUtils.sCertFactory = r0
            java.lang.String r0 = "-----BEGIN CERTIFICATE-----"
            byte[] r0 = r0.getBytes()
            com.android.apksig.internal.util.X509CertificateUtils.BEGIN_CERT_HEADER = r0
            java.lang.String r0 = "-----END CERTIFICATE-----"
            byte[] r0 = r0.getBytes()
            com.android.apksig.internal.util.X509CertificateUtils.END_CERT_FOOTER = r0
            return
    }

    public X509CertificateUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    private static void buildCertFactory() {
            java.security.cert.CertificateFactory r0 = com.android.apksig.internal.util.X509CertificateUtils.sCertFactory
            if (r0 == 0) goto L5
            return
        L5:
            java.lang.String r0 = "X.509"
            java.security.cert.CertificateFactory r0 = java.security.cert.CertificateFactory.getInstance(r0)     // Catch: java.security.cert.CertificateException -> Lf
            com.android.apksig.internal.util.X509CertificateUtils.sCertFactory = r0     // Catch: java.security.cert.CertificateException -> Lf
            return
        Lf:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Failed to create X.509 CertificateFactory"
            r1.<init>(r2, r0)
            throw r1
    }

    public static java.security.cert.X509Certificate generateCertificate(java.io.InputStream r3) throws java.security.cert.CertificateException {
            byte[] r0 = com.android.apksig.internal.util.ByteStreams.toByteArray(r3)     // Catch: java.io.IOException -> La
            java.security.cert.X509Certificate r1 = generateCertificate(r0)
            return r1
        La:
            r0 = move-exception
            java.security.cert.CertificateException r1 = new java.security.cert.CertificateException
            java.lang.String r2 = "Failed to parse certificate"
            r1.<init>(r2, r0)
            throw r1
    }

    public static java.security.cert.X509Certificate generateCertificate(byte[] r1) throws java.security.cert.CertificateException {
            java.security.cert.CertificateFactory r0 = com.android.apksig.internal.util.X509CertificateUtils.sCertFactory
            if (r0 != 0) goto L7
            buildCertFactory()
        L7:
            java.security.cert.CertificateFactory r0 = com.android.apksig.internal.util.X509CertificateUtils.sCertFactory
            java.security.cert.X509Certificate r0 = generateCertificate(r1, r0)
            return r0
    }

    public static java.security.cert.X509Certificate generateCertificate(byte[] r7, java.security.cert.CertificateFactory r8) throws java.security.cert.CertificateException {
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: java.security.cert.CertificateException -> Lc
            r0.<init>(r7)     // Catch: java.security.cert.CertificateException -> Lc
            java.security.cert.Certificate r0 = r8.generateCertificate(r0)     // Catch: java.security.cert.CertificateException -> Lc
            java.security.cert.X509Certificate r0 = (java.security.cert.X509Certificate) r0     // Catch: java.security.cert.CertificateException -> Lc
            return r0
        Lc:
            r0 = move-exception
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r7)     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            java.nio.ByteBuffer r0 = getNextDEREncodedCertificateBlock(r0)     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            int r1 = r0.position()     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            java.lang.Class<com.android.apksig.internal.x509.Certificate> r2 = com.android.apksig.internal.x509.Certificate.class
            java.lang.Object r2 = com.android.apksig.internal.asn1.Asn1BerParser.parse(r0, r2)     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            com.android.apksig.internal.x509.Certificate r2 = (com.android.apksig.internal.x509.Certificate) r2     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            byte[] r3 = com.android.apksig.internal.asn1.Asn1DerEncoder.encode(r2)     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            r4.<init>(r3)     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            java.security.cert.Certificate r4 = r8.generateCertificate(r4)     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            java.security.cert.X509Certificate r4 = (java.security.cert.X509Certificate) r4     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            int r5 = r0.position()     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            int r5 = r5 - r1
            byte[] r5 = new byte[r5]     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            r0.position(r1)     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            r0.get(r5)     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate r6 = new com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            r6.<init>(r4, r5)     // Catch: java.security.cert.CertificateException -> L44 com.android.apksig.internal.asn1.Asn1EncodingException -> L46 com.android.apksig.internal.asn1.Asn1DecodingException -> L48
            return r6
        L44:
            r0 = move-exception
            goto L49
        L46:
            r0 = move-exception
            goto L49
        L48:
            r0 = move-exception
        L49:
            java.security.cert.CertificateException r1 = new java.security.cert.CertificateException
            java.lang.String r2 = "Failed to parse certificate"
            r1.<init>(r2, r0)
            throw r1
    }

    public static java.util.Collection<? extends java.security.cert.Certificate> generateCertificates(java.io.InputStream r1) throws java.security.cert.CertificateException {
            java.security.cert.CertificateFactory r0 = com.android.apksig.internal.util.X509CertificateUtils.sCertFactory
            if (r0 != 0) goto L7
            buildCertFactory()
        L7:
            java.security.cert.CertificateFactory r0 = com.android.apksig.internal.util.X509CertificateUtils.sCertFactory
            java.util.Collection r0 = generateCertificates(r1, r0)
            return r0
    }

    public static java.util.Collection<? extends java.security.cert.Certificate> generateCertificates(java.io.InputStream r10, java.security.cert.CertificateFactory r11) throws java.security.cert.CertificateException {
            byte[] r0 = com.android.apksig.internal.util.ByteStreams.toByteArray(r10)     // Catch: java.io.IOException -> L62
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.security.cert.CertificateException -> Lf
            r1.<init>(r0)     // Catch: java.security.cert.CertificateException -> Lf
            java.util.Collection r1 = r11.generateCertificates(r1)     // Catch: java.security.cert.CertificateException -> Lf
            return r1
        Lf:
            r1 = move-exception
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            r2 = 1
            r1.<init>(r2)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r0)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
        L1a:
            boolean r3 = r2.hasRemaining()     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            if (r3 == 0) goto L56
            java.nio.ByteBuffer r3 = getNextDEREncodedCertificateBlock(r2)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            int r4 = r3.position()     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            java.lang.Class<com.android.apksig.internal.x509.Certificate> r5 = com.android.apksig.internal.x509.Certificate.class
            java.lang.Object r5 = com.android.apksig.internal.asn1.Asn1BerParser.parse(r3, r5)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            com.android.apksig.internal.x509.Certificate r5 = (com.android.apksig.internal.x509.Certificate) r5     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            byte[] r6 = com.android.apksig.internal.asn1.Asn1DerEncoder.encode(r5)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            java.io.ByteArrayInputStream r7 = new java.io.ByteArrayInputStream     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            r7.<init>(r6)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            java.security.cert.Certificate r7 = r11.generateCertificate(r7)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            java.security.cert.X509Certificate r7 = (java.security.cert.X509Certificate) r7     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            int r8 = r3.position()     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            int r8 = r8 - r4
            byte[] r8 = new byte[r8]     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            r3.position(r4)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            r3.get(r8)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate r9 = new com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            r9.<init>(r7, r8)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            r1.add(r9)     // Catch: com.android.apksig.internal.asn1.Asn1EncodingException -> L57 com.android.apksig.internal.asn1.Asn1DecodingException -> L59
            goto L1a
        L56:
            return r1
        L57:
            r1 = move-exception
            goto L5a
        L59:
            r1 = move-exception
        L5a:
            java.security.cert.CertificateException r2 = new java.security.cert.CertificateException
            java.lang.String r3 = "Failed to parse certificates"
            r2.<init>(r3, r1)
            throw r2
        L62:
            r0 = move-exception
            java.security.cert.CertificateException r1 = new java.security.cert.CertificateException
            java.lang.String r2 = "Failed to read the input stream"
            r1.<init>(r2, r0)
            throw r1
    }

    private static java.nio.ByteBuffer getNextDEREncodedCertificateBlock(java.nio.ByteBuffer r5) throws java.security.cert.CertificateException {
            if (r5 == 0) goto L9c
            int r0 = r5.remaining()
            byte[] r1 = com.android.apksig.internal.util.X509CertificateUtils.BEGIN_CERT_HEADER
            int r1 = r1.length
            if (r0 >= r1) goto Lc
            return r5
        Lc:
            r5.mark()
            r0 = 0
        L10:
            byte[] r1 = com.android.apksig.internal.util.X509CertificateUtils.BEGIN_CERT_HEADER
            int r1 = r1.length
            if (r0 >= r1) goto L26
            byte r1 = r5.get()
            byte[] r2 = com.android.apksig.internal.util.X509CertificateUtils.BEGIN_CERT_HEADER
            r2 = r2[r0]
            if (r1 == r2) goto L23
            r5.reset()
            return r5
        L23:
            int r0 = r0 + 1
            goto L10
        L26:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
        L2b:
            boolean r1 = r5.hasRemaining()
            if (r1 == 0) goto L46
            byte r1 = r5.get()
            char r1 = (char) r1
            r2 = 45
            if (r1 != r2) goto L3b
            goto L46
        L3b:
            boolean r2 = java.lang.Character.isWhitespace(r1)
            if (r2 == 0) goto L42
            goto L2b
        L42:
            r0.append(r1)
            goto L2b
        L46:
            r1 = 1
        L47:
            byte[] r2 = com.android.apksig.internal.util.X509CertificateUtils.END_CERT_FOOTER
            int r2 = r2.length
            if (r1 >= r2) goto L6f
            boolean r2 = r5.hasRemaining()
            if (r2 == 0) goto L67
            byte r2 = r5.get()
            byte[] r3 = com.android.apksig.internal.util.X509CertificateUtils.END_CERT_FOOTER
            r3 = r3[r1]
            if (r2 != r3) goto L5f
            int r1 = r1 + 1
            goto L47
        L5f:
            java.security.cert.CertificateException r2 = new java.security.cert.CertificateException
            java.lang.String r3 = "The provided input contains the PEM certificate header without a valid certificate footer"
            r2.<init>(r3)
            throw r2
        L67:
            java.security.cert.CertificateException r2 = new java.security.cert.CertificateException
            java.lang.String r3 = "The provided input contains the PEM certificate header but does not contain sufficient data for the footer"
            r2.<init>(r3)
            throw r2
        L6f:
            java.util.Base64$Decoder r1 = java.util.Base64.getDecoder()
            java.lang.String r2 = r0.toString()
            byte[] r1 = r1.decode(r2)
            int r2 = r5.position()
        L7f:
            boolean r3 = r5.hasRemaining()
            if (r3 == 0) goto L94
            byte r3 = r5.get()
            char r3 = (char) r3
            boolean r4 = java.lang.Character.isWhitespace(r3)
            if (r4 == 0) goto L94
        L91:
            int r2 = r2 + 1
            goto L7f
        L94:
            r5.position(r2)
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r1)
            return r3
        L9c:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "The certificateBuffer cannot be null"
            r0.<init>(r1)
            throw r0
    }
}
