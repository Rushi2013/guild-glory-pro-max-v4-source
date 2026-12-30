package com.android.apksig.internal.x509;
@com.android.apksig.internal.asn1.Asn1Class(type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class Certificate {
    @com.android.apksig.internal.asn1.Asn1Field(index = 0, type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
    public com.android.apksig.internal.x509.TBSCertificate certificate;
    @com.android.apksig.internal.asn1.Asn1Field(index = 2, type = com.android.apksig.internal.asn1.Asn1Type.BIT_STRING)
    public java.nio.ByteBuffer signature;
    @com.android.apksig.internal.asn1.Asn1Field(index = 1, type = com.android.apksig.internal.asn1.Asn1Type.SEQUENCE)
    public com.android.apksig.internal.pkcs7.AlgorithmIdentifier signatureAlgorithm;

    public Certificate() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.security.cert.X509Certificate findCertificate(java.util.Collection<java.security.cert.X509Certificate> r3, com.android.apksig.internal.pkcs7.SignerIdentifier r4) {
            java.util.Iterator r0 = r3.iterator()
        L4:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L18
            java.lang.Object r1 = r0.next()
            java.security.cert.X509Certificate r1 = (java.security.cert.X509Certificate) r1
            boolean r2 = isMatchingCerticicate(r1, r4)
            if (r2 == 0) goto L17
            return r1
        L17:
            goto L4
        L18:
            r0 = 0
            return r0
    }

    private static boolean isMatchingCerticicate(java.security.cert.X509Certificate r6, com.android.apksig.internal.pkcs7.SignerIdentifier r7) {
            com.android.apksig.internal.pkcs7.IssuerAndSerialNumber r0 = r7.issuerAndSerialNumber
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            com.android.apksig.internal.pkcs7.IssuerAndSerialNumber r0 = r7.issuerAndSerialNumber
            com.android.apksig.internal.asn1.Asn1OpaqueObject r2 = r0.issuer
            java.nio.ByteBuffer r2 = r2.getEncoded()
            byte[] r2 = com.android.apksig.internal.util.ByteBufferUtils.toByteArray(r2)
            javax.security.auth.x500.X500Principal r3 = new javax.security.auth.x500.X500Principal
            r3.<init>(r2)
            java.math.BigInteger r4 = r0.certificateSerialNumber
            java.math.BigInteger r5 = r6.getSerialNumber()
            boolean r5 = r4.equals(r5)
            if (r5 == 0) goto L2f
            javax.security.auth.x500.X500Principal r5 = r6.getIssuerX500Principal()
            boolean r5 = r3.equals(r5)
            if (r5 == 0) goto L2f
            r1 = 1
            goto L30
        L2f:
        L30:
            return r1
    }

    public static java.util.List<java.security.cert.X509Certificate> parseCertificates(java.util.List<com.android.apksig.internal.asn1.Asn1OpaqueObject> r8) throws java.security.cert.CertificateException {
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto Lb
            java.util.List r0 = java.util.Collections.emptyList()
            return r0
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = r8.size()
            r0.<init>(r1)
            r1 = 0
        L15:
            int r2 = r8.size()
            if (r1 >= r2) goto L56
            java.lang.Object r2 = r8.get(r1)
            com.android.apksig.internal.asn1.Asn1OpaqueObject r2 = (com.android.apksig.internal.asn1.Asn1OpaqueObject) r2
            java.nio.ByteBuffer r3 = r2.getEncoded()
            byte[] r3 = com.android.apksig.internal.util.ByteBufferUtils.toByteArray(r3)
            java.security.cert.X509Certificate r4 = com.android.apksig.internal.util.X509CertificateUtils.generateCertificate(r3)     // Catch: java.security.cert.CertificateException -> L3a
            com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate r5 = new com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate
            r5.<init>(r4, r3)
            r4 = r5
            r0.add(r4)
            int r1 = r1 + 1
            goto L15
        L3a:
            r4 = move-exception
            java.security.cert.CertificateException r5 = new java.security.cert.CertificateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "Failed to parse certificate #"
            java.lang.StringBuilder r6 = r6.append(r7)
            int r7 = r1 + 1
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6, r4)
            throw r5
        L56:
            return r0
    }
}
