package com.android.apksig.internal.apk.stamp;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class V1SourceStampVerifier {
    private V1SourceStampVerifier() {
            r0 = this;
            r0.<init>()
            return
    }

    private static java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> getApkDigests(java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r5) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Set r1 = r5.entrySet()
            java.util.Iterator r1 = r1.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L35
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            com.android.apksig.internal.apk.ContentDigestAlgorithm r3 = (com.android.apksig.internal.apk.ContentDigestAlgorithm) r3
            int r3 = r3.getId()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object r4 = r2.getValue()
            byte[] r4 = (byte[]) r4
            com.android.apksig.internal.util.Pair r3 = com.android.apksig.internal.util.Pair.of(r3, r4)
            r0.add(r3)
            goto Ld
        L35:
            com.android.apksig.internal.apk.stamp.V1SourceStampSigner$$ExternalSyntheticLambda0 r1 = new com.android.apksig.internal.apk.stamp.V1SourceStampSigner$$ExternalSyntheticLambda0
            r1.<init>()
            java.util.Comparator r1 = java.util.Comparator.comparing(r1)
            java.util.Collections.sort(r0, r1)
            return r0
    }

    public static com.android.apksig.internal.apk.ApkSigningBlockUtils.Result verify(com.android.apksig.util.DataSource r8, com.android.apksig.apk.ApkUtils.ZipSections r9, byte[] r10, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r11, int r12, int r13) throws java.io.IOException, java.security.NoSuchAlgorithmException, com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException {
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r0 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result
            r1 = 0
            r0.<init>(r1)
            r1 = 722016414(0x2b09189e, float:4.870634E-13)
            com.android.apksig.internal.apk.SignatureInfo r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.findSignature(r8, r9, r1, r0)
            java.nio.ByteBuffer r2 = r1.signatureBlock
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r0
            verify(r2, r3, r4, r5, r6, r7)
            return r0
    }

    private static void verify(java.nio.ByteBuffer r9, byte[] r10, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]> r11, int r12, int r13, com.android.apksig.internal.apk.ApkSigningBlockUtils.Result r14) throws java.security.NoSuchAlgorithmException {
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r0 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo
            r0.<init>()
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r1 = r14.signers
            r1.add(r0)
            r8 = 0
            java.lang.String r1 = "X.509"
            java.security.cert.CertificateFactory r2 = java.security.cert.CertificateFactory.getInstance(r1)     // Catch: java.nio.BufferUnderflowException -> L38 com.android.apksig.apk.ApkFormatException -> L3a java.security.cert.CertificateException -> L43
            java.nio.ByteBuffer r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r9)     // Catch: java.nio.BufferUnderflowException -> L38 com.android.apksig.apk.ApkFormatException -> L3a java.security.cert.CertificateException -> L43
            java.util.List r3 = getApkDigests(r11)     // Catch: java.nio.BufferUnderflowException -> L38 com.android.apksig.apk.ApkFormatException -> L3a java.security.cert.CertificateException -> L43
            byte[] r4 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(r3)     // Catch: java.nio.BufferUnderflowException -> L38 com.android.apksig.apk.ApkFormatException -> L3a java.security.cert.CertificateException -> L43
            r3 = r0
            r5 = r10
            r6 = r12
            r7 = r13
            com.android.apksig.internal.apk.stamp.SourceStampVerifier.verifyV1SourceStamp(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.nio.BufferUnderflowException -> L38 com.android.apksig.apk.ApkFormatException -> L3a java.security.cert.CertificateException -> L43
            boolean r3 = r14.containsErrors()     // Catch: java.nio.BufferUnderflowException -> L38 com.android.apksig.apk.ApkFormatException -> L3a java.security.cert.CertificateException -> L43
            if (r3 != 0) goto L34
            boolean r3 = r14.containsWarnings()     // Catch: java.nio.BufferUnderflowException -> L38 com.android.apksig.apk.ApkFormatException -> L3a java.security.cert.CertificateException -> L43
            if (r3 != 0) goto L34
            r3 = 1
            goto L35
        L34:
            r3 = r8
        L35:
            r14.verified = r3     // Catch: java.nio.BufferUnderflowException -> L38 com.android.apksig.apk.ApkFormatException -> L3a java.security.cert.CertificateException -> L43
            goto L42
        L38:
            r1 = move-exception
            goto L3b
        L3a:
            r1 = move-exception
        L3b:
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.SOURCE_STAMP_MALFORMED_SIGNATURE
            java.lang.Object[] r3 = new java.lang.Object[r8]
            r0.addWarning(r2, r3)
        L42:
            return
        L43:
            r1 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Failed to obtain X.509 CertificateFactory"
            r2.<init>(r3, r1)
            throw r2
    }
}
