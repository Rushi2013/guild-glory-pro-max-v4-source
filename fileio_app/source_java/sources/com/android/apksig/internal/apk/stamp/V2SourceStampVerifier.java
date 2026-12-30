package com.android.apksig.internal.apk.stamp;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class V2SourceStampVerifier {


    private V2SourceStampVerifier() {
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
            com.android.apksig.internal.apk.stamp.V2SourceStampVerifier$1 r1 = new com.android.apksig.internal.apk.stamp.V2SourceStampVerifier$1
            r1.<init>()
            java.util.Collections.sort(r0, r1)
            return r0
    }

    private static java.util.Map<java.lang.Integer, byte[]> getSignatureSchemeDigests(java.util.Map<java.lang.Integer, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> r6) {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.util.Set r1 = r6.entrySet()
            java.util.Iterator r1 = r1.iterator()
        Ld:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L33
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getValue()
            java.util.Map r3 = (java.util.Map) r3
            java.util.List r3 = getApkDigests(r3)
            java.lang.Object r4 = r2.getKey()
            java.lang.Integer r4 = (java.lang.Integer) r4
            byte[] r5 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(r3)
            r0.put(r4, r5)
            goto Ld
        L33:
            return r0
    }

    public static com.android.apksig.internal.apk.ApkSigResult verify(com.android.apksig.util.DataSource r8, com.android.apksig.zip.ZipSections r9, byte[] r10, java.util.Map<java.lang.Integer, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> r11, int r12, int r13) throws java.io.IOException, java.security.NoSuchAlgorithmException, com.android.apksig.internal.apk.SignatureNotFoundException {
            com.android.apksig.internal.apk.ApkSigResult r0 = new com.android.apksig.internal.apk.ApkSigResult
            r1 = 0
            r0.<init>(r1)
            r1 = 1845461005(0x6dff800d, float:9.884185E27)
            com.android.apksig.internal.apk.SignatureInfo r1 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.findSignature(r8, r9, r1)
            java.nio.ByteBuffer r2 = r1.signatureBlock
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            r7 = r0
            verify(r2, r3, r4, r5, r6, r7)
            return r0
    }

    private static void verify(java.nio.ByteBuffer r9, byte[] r10, java.util.Map<java.lang.Integer, java.util.Map<com.android.apksig.internal.apk.ContentDigestAlgorithm, byte[]>> r11, int r12, int r13, com.android.apksig.internal.apk.ApkSigResult r14) throws java.security.NoSuchAlgorithmException {
            com.android.apksig.internal.apk.ApkSignerInfo r0 = new com.android.apksig.internal.apk.ApkSignerInfo
            r0.<init>()
            java.util.List<com.android.apksig.internal.apk.ApkSignerInfo> r1 = r14.mSigners
            r1.add(r0)
            r8 = 0
            java.lang.String r1 = "X.509"
            java.security.cert.CertificateFactory r2 = java.security.cert.CertificateFactory.getInstance(r1)     // Catch: java.nio.BufferUnderflowException -> L34 com.android.apksig.apk.ApkFormatException -> L36 java.security.cert.CertificateException -> L3f
            java.nio.ByteBuffer r1 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r9)     // Catch: java.nio.BufferUnderflowException -> L34 com.android.apksig.apk.ApkFormatException -> L36 java.security.cert.CertificateException -> L3f
            java.util.Map r4 = getSignatureSchemeDigests(r11)     // Catch: java.nio.BufferUnderflowException -> L34 com.android.apksig.apk.ApkFormatException -> L36 java.security.cert.CertificateException -> L3f
            r3 = r0
            r5 = r10
            r6 = r12
            r7 = r13
            com.android.apksig.internal.apk.stamp.SourceStampVerifier.verifyV2SourceStamp(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.nio.BufferUnderflowException -> L34 com.android.apksig.apk.ApkFormatException -> L36 java.security.cert.CertificateException -> L3f
            boolean r3 = r14.containsErrors()     // Catch: java.nio.BufferUnderflowException -> L34 com.android.apksig.apk.ApkFormatException -> L36 java.security.cert.CertificateException -> L3f
            if (r3 != 0) goto L30
            boolean r3 = r14.containsWarnings()     // Catch: java.nio.BufferUnderflowException -> L34 com.android.apksig.apk.ApkFormatException -> L36 java.security.cert.CertificateException -> L3f
            if (r3 != 0) goto L30
            r3 = 1
            goto L31
        L30:
            r3 = r8
        L31:
            r14.verified = r3     // Catch: java.nio.BufferUnderflowException -> L34 com.android.apksig.apk.ApkFormatException -> L36 java.security.cert.CertificateException -> L3f
            goto L3e
        L34:
            r1 = move-exception
            goto L37
        L36:
            r1 = move-exception
        L37:
            r2 = 20
            java.lang.Object[] r3 = new java.lang.Object[r8]
            r0.addWarning(r2, r3)
        L3e:
            return
        L3f:
            r1 = move-exception
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Failed to obtain X.509 CertificateFactory"
            r2.<init>(r3, r1)
            throw r2
    }
}
