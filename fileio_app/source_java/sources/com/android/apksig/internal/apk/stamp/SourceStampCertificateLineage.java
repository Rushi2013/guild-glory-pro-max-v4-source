package com.android.apksig.internal.apk.stamp;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class SourceStampCertificateLineage {
    private static final int CURRENT_VERSION = 1;
    private static final int FIRST_VERSION = 1;

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class SigningCertificateNode {
        public int flags;
        public final com.android.apksig.internal.apk.SignatureAlgorithm parentSigAlgorithm;
        public com.android.apksig.internal.apk.SignatureAlgorithm sigAlgorithm;
        public final byte[] signature;
        public final java.security.cert.X509Certificate signingCert;

        public SigningCertificateNode(java.security.cert.X509Certificate r1, com.android.apksig.internal.apk.SignatureAlgorithm r2, com.android.apksig.internal.apk.SignatureAlgorithm r3, byte[] r4, int r5) {
                r0 = this;
                r0.<init>()
                r0.signingCert = r1
                r0.parentSigAlgorithm = r2
                r0.sigAlgorithm = r3
                r0.signature = r4
                r0.flags = r5
                return
        }

        public boolean equals(java.lang.Object r6) {
                r5 = this;
                r0 = 1
                if (r5 != r6) goto L4
                return r0
            L4:
                boolean r1 = r6 instanceof com.android.apksig.internal.apk.stamp.SourceStampCertificateLineage.SigningCertificateNode
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                r1 = r6
                com.android.apksig.internal.apk.stamp.SourceStampCertificateLineage$SigningCertificateNode r1 = (com.android.apksig.internal.apk.stamp.SourceStampCertificateLineage.SigningCertificateNode) r1
                java.security.cert.X509Certificate r3 = r5.signingCert
                java.security.cert.X509Certificate r4 = r1.signingCert
                boolean r3 = r3.equals(r4)
                if (r3 != 0) goto L18
                return r2
            L18:
                com.android.apksig.internal.apk.SignatureAlgorithm r3 = r5.parentSigAlgorithm
                com.android.apksig.internal.apk.SignatureAlgorithm r4 = r1.parentSigAlgorithm
                if (r3 == r4) goto L1f
                return r2
            L1f:
                com.android.apksig.internal.apk.SignatureAlgorithm r3 = r5.sigAlgorithm
                com.android.apksig.internal.apk.SignatureAlgorithm r4 = r1.sigAlgorithm
                if (r3 == r4) goto L26
                return r2
            L26:
                byte[] r3 = r5.signature
                byte[] r4 = r1.signature
                boolean r3 = java.util.Arrays.equals(r3, r4)
                if (r3 != 0) goto L31
                return r2
            L31:
                int r3 = r5.flags
                int r4 = r1.flags
                if (r3 == r4) goto L38
                return r2
            L38:
                return r0
        }

        public int hashCode() {
                r5 = this;
                r0 = 31
                r1 = 1
                int r2 = r1 * 31
                java.security.cert.X509Certificate r3 = r5.signingCert
                r4 = 0
                if (r3 != 0) goto Lc
                r3 = r4
                goto L12
            Lc:
                java.security.cert.X509Certificate r3 = r5.signingCert
                int r3 = r3.hashCode()
            L12:
                int r2 = r2 + r3
                int r1 = r2 * 31
                com.android.apksig.internal.apk.SignatureAlgorithm r3 = r5.parentSigAlgorithm
                if (r3 != 0) goto L1b
                r3 = r4
                goto L21
            L1b:
                com.android.apksig.internal.apk.SignatureAlgorithm r3 = r5.parentSigAlgorithm
                int r3 = r3.hashCode()
            L21:
                int r1 = r1 + r3
                int r2 = r1 * 31
                com.android.apksig.internal.apk.SignatureAlgorithm r3 = r5.sigAlgorithm
                if (r3 != 0) goto L29
                goto L2f
            L29:
                com.android.apksig.internal.apk.SignatureAlgorithm r3 = r5.sigAlgorithm
                int r4 = r3.hashCode()
            L2f:
                int r2 = r2 + r4
                int r1 = r2 * 31
                byte[] r3 = r5.signature
                int r3 = java.util.Arrays.hashCode(r3)
                int r1 = r1 + r3
                int r2 = r1 * 31
                int r3 = r5.flags
                int r2 = r2 + r3
                return r2
        }
    }

    public SourceStampCertificateLineage() {
            r0 = this;
            r0.<init>()
            return
    }

    public static java.util.List<com.android.apksig.internal.apk.stamp.SourceStampCertificateLineage.SigningCertificateNode> readSigningCertificateLineage(java.nio.ByteBuffer r23) throws java.io.IOException {
            java.lang.String r1 = " when parsing SourceStampCertificateLineage object"
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 0
            if (r23 == 0) goto L2b4
            boolean r4 = r23.hasRemaining()
            if (r4 != 0) goto L12
            goto L2b4
        L12:
            com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.checkByteOrderLittleEndian(r23)
            java.lang.String r4 = "X.509"
            java.security.cert.CertificateFactory r4 = java.security.cert.CertificateFactory.getInstance(r4)     // Catch: java.security.cert.CertificateException -> L2aa
            r5 = 0
            r6 = 0
            int r7 = r23.getInt()     // Catch: java.security.cert.CertificateException -> L248 java.security.SignatureException -> L269 java.security.InvalidAlgorithmParameterException -> L26e java.security.InvalidKeyException -> L273 java.security.NoSuchAlgorithmException -> L278 java.nio.BufferUnderflowException -> L299 com.android.apksig.apk.ApkFormatException -> L29e
            r8 = 1
            if (r7 != r8) goto L228
            java.util.HashSet r8 = new java.util.HashSet     // Catch: java.security.cert.CertificateException -> L248 java.security.SignatureException -> L269 java.security.InvalidAlgorithmParameterException -> L26e java.security.InvalidKeyException -> L273 java.security.NoSuchAlgorithmException -> L278 java.nio.BufferUnderflowException -> L299 com.android.apksig.apk.ApkFormatException -> L29e
            r8.<init>()     // Catch: java.security.cert.CertificateException -> L248 java.security.SignatureException -> L269 java.security.InvalidAlgorithmParameterException -> L26e java.security.InvalidKeyException -> L273 java.security.NoSuchAlgorithmException -> L278 java.nio.BufferUnderflowException -> L299 com.android.apksig.apk.ApkFormatException -> L29e
        L2a:
            boolean r9 = r23.hasRemaining()     // Catch: java.security.cert.CertificateException -> L209 java.security.SignatureException -> L210 java.security.InvalidAlgorithmParameterException -> L212 java.security.InvalidKeyException -> L214 java.security.NoSuchAlgorithmException -> L216 java.nio.BufferUnderflowException -> L21e com.android.apksig.apk.ApkFormatException -> L220
            if (r9 == 0) goto L201
            int r3 = r3 + 1
            java.nio.ByteBuffer r9 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r23)     // Catch: java.security.cert.CertificateException -> L209 java.security.SignatureException -> L210 java.security.InvalidAlgorithmParameterException -> L212 java.security.InvalidKeyException -> L214 java.security.NoSuchAlgorithmException -> L216 java.nio.BufferUnderflowException -> L21e com.android.apksig.apk.ApkFormatException -> L220
            java.nio.ByteBuffer r10 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r9)     // Catch: java.security.cert.CertificateException -> L209 java.security.SignatureException -> L210 java.security.InvalidAlgorithmParameterException -> L212 java.security.InvalidKeyException -> L214 java.security.NoSuchAlgorithmException -> L216 java.nio.BufferUnderflowException -> L21e com.android.apksig.apk.ApkFormatException -> L220
            int r16 = r9.getInt()     // Catch: java.security.cert.CertificateException -> L209 java.security.SignatureException -> L210 java.security.InvalidAlgorithmParameterException -> L212 java.security.InvalidKeyException -> L214 java.security.NoSuchAlgorithmException -> L216 java.nio.BufferUnderflowException -> L21e com.android.apksig.apk.ApkFormatException -> L220
            int r11 = r9.getInt()     // Catch: java.security.cert.CertificateException -> L209 java.security.SignatureException -> L210 java.security.InvalidAlgorithmParameterException -> L212 java.security.InvalidKeyException -> L214 java.security.NoSuchAlgorithmException -> L216 java.nio.BufferUnderflowException -> L21e com.android.apksig.apk.ApkFormatException -> L220
            r17 = r11
            com.android.apksig.internal.apk.SignatureAlgorithm r11 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r6)     // Catch: java.security.cert.CertificateException -> L209 java.security.SignatureException -> L210 java.security.InvalidAlgorithmParameterException -> L212 java.security.InvalidKeyException -> L214 java.security.NoSuchAlgorithmException -> L216 java.nio.BufferUnderflowException -> L21e com.android.apksig.apk.ApkFormatException -> L220
            r18 = r11
            byte[] r11 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.readLengthPrefixedByteArray(r9)     // Catch: java.security.cert.CertificateException -> L209 java.security.SignatureException -> L210 java.security.InvalidAlgorithmParameterException -> L212 java.security.InvalidKeyException -> L214 java.security.NoSuchAlgorithmException -> L216 java.nio.BufferUnderflowException -> L21e com.android.apksig.apk.ApkFormatException -> L220
            r15 = r11
            java.lang.String r11 = " when verifying SourceStampCertificateLineage object"
            if (r5 == 0) goto Ldc
        L54:
            com.android.apksig.internal.util.Pair r12 = r18.getJcaSignatureAlgorithmAndParams()     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            java.lang.Object r12 = r12.getFirst()     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            java.lang.String r12 = (java.lang.String) r12     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            com.android.apksig.internal.util.Pair r13 = r18.getJcaSignatureAlgorithmAndParams()     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            java.lang.Object r13 = r13.getSecond()     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            java.security.spec.AlgorithmParameterSpec r13 = (java.security.spec.AlgorithmParameterSpec) r13     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            java.security.PublicKey r14 = r5.getPublicKey()     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            java.security.Signature r19 = java.security.Signature.getInstance(r12)     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            r20 = r19
            r19 = r7
            r7 = r20
            r7.initVerify(r14)     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            if (r13 == 0) goto L7f
            r7.setParameter(r13)     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
        L7f:
            r7.update(r10)     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            boolean r20 = r7.verify(r15)     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            if (r20 == 0) goto L89
            goto Lde
        L89:
            r20 = r7
            java.lang.SecurityException r7 = new java.lang.SecurityException     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            r21 = r13
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            r13.<init>()     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            r22 = r14
            java.lang.String r14 = "Unable to verify signature of certificate #"
            java.lang.StringBuilder r13 = r13.append(r14)     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            java.lang.StringBuilder r13 = r13.append(r3)     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            java.lang.String r14 = " using "
            java.lang.StringBuilder r13 = r13.append(r14)     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            java.lang.StringBuilder r13 = r13.append(r12)     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            java.lang.StringBuilder r11 = r13.append(r11)     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            java.lang.String r11 = r11.toString()     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            r7.<init>(r11)     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
            throw r7     // Catch: java.security.cert.CertificateException -> Lb6 java.security.SignatureException -> Lbc java.security.InvalidAlgorithmParameterException -> Lc2 java.security.InvalidKeyException -> Lc8 java.security.NoSuchAlgorithmException -> Lce java.nio.BufferUnderflowException -> Ld4 com.android.apksig.apk.ApkFormatException -> Ld6
        Lb6:
            r0 = move-exception
            r22 = r4
            r4 = r0
            goto L24c
        Lbc:
            r0 = move-exception
            r22 = r4
            r4 = r0
            goto L27c
        Lc2:
            r0 = move-exception
            r22 = r4
            r4 = r0
            goto L27c
        Lc8:
            r0 = move-exception
            r22 = r4
            r4 = r0
            goto L27c
        Lce:
            r0 = move-exception
            r22 = r4
            r4 = r0
            goto L27c
        Ld4:
            r0 = move-exception
            goto Ld7
        Ld6:
            r0 = move-exception
        Ld7:
            r1 = r0
            r22 = r4
            goto L2a2
        Ldc:
            r19 = r7
        Lde:
            r10.rewind()     // Catch: java.security.cert.CertificateException -> L209 java.security.SignatureException -> L210 java.security.InvalidAlgorithmParameterException -> L212 java.security.InvalidKeyException -> L214 java.security.NoSuchAlgorithmException -> L216 java.nio.BufferUnderflowException -> L21e com.android.apksig.apk.ApkFormatException -> L220
            byte[] r7 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.readLengthPrefixedByteArray(r10)     // Catch: java.security.cert.CertificateException -> L209 java.security.SignatureException -> L210 java.security.InvalidAlgorithmParameterException -> L212 java.security.InvalidKeyException -> L214 java.security.NoSuchAlgorithmException -> L216 java.nio.BufferUnderflowException -> L21e com.android.apksig.apk.ApkFormatException -> L220
            int r12 = r10.getInt()     // Catch: java.security.cert.CertificateException -> L209 java.security.SignatureException -> L210 java.security.InvalidAlgorithmParameterException -> L212 java.security.InvalidKeyException -> L214 java.security.NoSuchAlgorithmException -> L216 java.nio.BufferUnderflowException -> L21e com.android.apksig.apk.ApkFormatException -> L220
            r14 = r12
            if (r5 == 0) goto L163
            if (r6 != r14) goto Lf2
            r20 = r5
            goto L165
        Lf2:
            java.lang.SecurityException r12 = new java.lang.SecurityException     // Catch: java.security.cert.CertificateException -> L143 java.security.SignatureException -> L14b java.security.InvalidAlgorithmParameterException -> L14d java.security.InvalidKeyException -> L14f java.security.NoSuchAlgorithmException -> L151 java.nio.BufferUnderflowException -> L159 com.android.apksig.apk.ApkFormatException -> L15b
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch: java.security.cert.CertificateException -> L143 java.security.SignatureException -> L14b java.security.InvalidAlgorithmParameterException -> L14d java.security.InvalidKeyException -> L14f java.security.NoSuchAlgorithmException -> L151 java.nio.BufferUnderflowException -> L159 com.android.apksig.apk.ApkFormatException -> L15b
            r13.<init>()     // Catch: java.security.cert.CertificateException -> L143 java.security.SignatureException -> L14b java.security.InvalidAlgorithmParameterException -> L14d java.security.InvalidKeyException -> L14f java.security.NoSuchAlgorithmException -> L151 java.nio.BufferUnderflowException -> L159 com.android.apksig.apk.ApkFormatException -> L15b
            r20 = r5
            java.lang.String r5 = "Signing algorithm ID mismatch for certificate #"
            java.lang.StringBuilder r5 = r13.append(r5)     // Catch: java.security.cert.CertificateException -> L111 java.security.SignatureException -> L119 java.security.InvalidAlgorithmParameterException -> L121 java.security.InvalidKeyException -> L129 java.security.NoSuchAlgorithmException -> L131 java.nio.BufferUnderflowException -> L139 com.android.apksig.apk.ApkFormatException -> L13b
            java.lang.StringBuilder r5 = r5.append(r9)     // Catch: java.security.cert.CertificateException -> L111 java.security.SignatureException -> L119 java.security.InvalidAlgorithmParameterException -> L121 java.security.InvalidKeyException -> L129 java.security.NoSuchAlgorithmException -> L131 java.nio.BufferUnderflowException -> L139 com.android.apksig.apk.ApkFormatException -> L13b
            java.lang.StringBuilder r5 = r5.append(r11)     // Catch: java.security.cert.CertificateException -> L111 java.security.SignatureException -> L119 java.security.InvalidAlgorithmParameterException -> L121 java.security.InvalidKeyException -> L129 java.security.NoSuchAlgorithmException -> L131 java.nio.BufferUnderflowException -> L139 com.android.apksig.apk.ApkFormatException -> L13b
            java.lang.String r5 = r5.toString()     // Catch: java.security.cert.CertificateException -> L111 java.security.SignatureException -> L119 java.security.InvalidAlgorithmParameterException -> L121 java.security.InvalidKeyException -> L129 java.security.NoSuchAlgorithmException -> L131 java.nio.BufferUnderflowException -> L139 com.android.apksig.apk.ApkFormatException -> L13b
            r12.<init>(r5)     // Catch: java.security.cert.CertificateException -> L111 java.security.SignatureException -> L119 java.security.InvalidAlgorithmParameterException -> L121 java.security.InvalidKeyException -> L129 java.security.NoSuchAlgorithmException -> L131 java.nio.BufferUnderflowException -> L139 com.android.apksig.apk.ApkFormatException -> L13b
            throw r12     // Catch: java.security.cert.CertificateException -> L111 java.security.SignatureException -> L119 java.security.InvalidAlgorithmParameterException -> L121 java.security.InvalidKeyException -> L129 java.security.NoSuchAlgorithmException -> L131 java.nio.BufferUnderflowException -> L139 com.android.apksig.apk.ApkFormatException -> L13b
        L111:
            r0 = move-exception
            r22 = r4
            r5 = r20
            r4 = r0
            goto L24c
        L119:
            r0 = move-exception
            r22 = r4
            r5 = r20
            r4 = r0
            goto L27c
        L121:
            r0 = move-exception
            r22 = r4
            r5 = r20
            r4 = r0
            goto L27c
        L129:
            r0 = move-exception
            r22 = r4
            r5 = r20
            r4 = r0
            goto L27c
        L131:
            r0 = move-exception
            r22 = r4
            r5 = r20
            r4 = r0
            goto L27c
        L139:
            r0 = move-exception
            goto L13c
        L13b:
            r0 = move-exception
        L13c:
            r1 = r0
            r22 = r4
            r5 = r20
            goto L2a2
        L143:
            r0 = move-exception
            r20 = r5
            r22 = r4
            r4 = r0
            goto L24c
        L14b:
            r0 = move-exception
            goto L152
        L14d:
            r0 = move-exception
            goto L152
        L14f:
            r0 = move-exception
            goto L152
        L151:
            r0 = move-exception
        L152:
            r20 = r5
            r22 = r4
            r4 = r0
            goto L27c
        L159:
            r0 = move-exception
            goto L15c
        L15b:
            r0 = move-exception
        L15c:
            r20 = r5
            r1 = r0
            r22 = r4
            goto L2a2
        L163:
            r20 = r5
        L165:
            java.io.ByteArrayInputStream r5 = new java.io.ByteArrayInputStream     // Catch: java.security.cert.CertificateException -> L1c9 java.security.SignatureException -> L1d1 java.security.InvalidAlgorithmParameterException -> L1d9 java.security.InvalidKeyException -> L1e1 java.security.NoSuchAlgorithmException -> L1e9 java.nio.BufferUnderflowException -> L1f1 com.android.apksig.apk.ApkFormatException -> L1f9
            r5.<init>(r7)     // Catch: java.security.cert.CertificateException -> L1c9 java.security.SignatureException -> L1d1 java.security.InvalidAlgorithmParameterException -> L1d9 java.security.InvalidKeyException -> L1e1 java.security.NoSuchAlgorithmException -> L1e9 java.nio.BufferUnderflowException -> L1f1 com.android.apksig.apk.ApkFormatException -> L1f9
            java.security.cert.Certificate r5 = r4.generateCertificate(r5)     // Catch: java.security.cert.CertificateException -> L1c9 java.security.SignatureException -> L1d1 java.security.InvalidAlgorithmParameterException -> L1d9 java.security.InvalidKeyException -> L1e1 java.security.NoSuchAlgorithmException -> L1e9 java.nio.BufferUnderflowException -> L1f1 com.android.apksig.apk.ApkFormatException -> L1f9
            java.security.cert.X509Certificate r5 = (java.security.cert.X509Certificate) r5     // Catch: java.security.cert.CertificateException -> L1c9 java.security.SignatureException -> L1d1 java.security.InvalidAlgorithmParameterException -> L1d9 java.security.InvalidKeyException -> L1e1 java.security.NoSuchAlgorithmException -> L1e9 java.nio.BufferUnderflowException -> L1f1 com.android.apksig.apk.ApkFormatException -> L1f9
            com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate r11 = new com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate     // Catch: java.security.cert.CertificateException -> L248 java.security.SignatureException -> L269 java.security.InvalidAlgorithmParameterException -> L26e java.security.InvalidKeyException -> L273 java.security.NoSuchAlgorithmException -> L278 java.nio.BufferUnderflowException -> L299 com.android.apksig.apk.ApkFormatException -> L29e
            r11.<init>(r5, r7)     // Catch: java.security.cert.CertificateException -> L248 java.security.SignatureException -> L269 java.security.InvalidAlgorithmParameterException -> L26e java.security.InvalidKeyException -> L273 java.security.NoSuchAlgorithmException -> L278 java.nio.BufferUnderflowException -> L299 com.android.apksig.apk.ApkFormatException -> L29e
            r5 = r11
            boolean r11 = r8.contains(r5)     // Catch: java.security.cert.CertificateException -> L248 java.security.SignatureException -> L269 java.security.InvalidAlgorithmParameterException -> L26e java.security.InvalidKeyException -> L273 java.security.NoSuchAlgorithmException -> L278 java.nio.BufferUnderflowException -> L299 com.android.apksig.apk.ApkFormatException -> L29e
            if (r11 != 0) goto L1a4
            r8.add(r5)     // Catch: java.security.cert.CertificateException -> L248 java.security.SignatureException -> L269 java.security.InvalidAlgorithmParameterException -> L26e java.security.InvalidKeyException -> L273 java.security.NoSuchAlgorithmException -> L278 java.nio.BufferUnderflowException -> L299 com.android.apksig.apk.ApkFormatException -> L29e
            r6 = r17
            com.android.apksig.internal.apk.stamp.SourceStampCertificateLineage$SigningCertificateNode r13 = new com.android.apksig.internal.apk.stamp.SourceStampCertificateLineage$SigningCertificateNode     // Catch: java.security.cert.CertificateException -> L248 java.security.SignatureException -> L269 java.security.InvalidAlgorithmParameterException -> L26e java.security.InvalidKeyException -> L273 java.security.NoSuchAlgorithmException -> L278 java.nio.BufferUnderflowException -> L299 com.android.apksig.apk.ApkFormatException -> L29e
            com.android.apksig.internal.apk.SignatureAlgorithm r20 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r14)     // Catch: java.security.cert.CertificateException -> L248 java.security.SignatureException -> L269 java.security.InvalidAlgorithmParameterException -> L26e java.security.InvalidKeyException -> L273 java.security.NoSuchAlgorithmException -> L278 java.nio.BufferUnderflowException -> L299 com.android.apksig.apk.ApkFormatException -> L29e
            com.android.apksig.internal.apk.SignatureAlgorithm r21 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r17)     // Catch: java.security.cert.CertificateException -> L248 java.security.SignatureException -> L269 java.security.InvalidAlgorithmParameterException -> L26e java.security.InvalidKeyException -> L273 java.security.NoSuchAlgorithmException -> L278 java.nio.BufferUnderflowException -> L299 com.android.apksig.apk.ApkFormatException -> L29e
            r11 = r13
            r12 = r5
            r22 = r4
            r4 = r13
            r13 = r20
            r20 = r14
            r14 = r21
            r21 = r15
            r11.<init>(r12, r13, r14, r15, r16)     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
            r2.add(r4)     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
            r7 = r19
            r4 = r22
            goto L2a
        L1a4:
            r22 = r4
            r20 = r14
            r21 = r15
            java.lang.SecurityException r4 = new java.lang.SecurityException     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
            r11.<init>()     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
            java.lang.String r12 = "Encountered duplicate entries in SigningCertificateLineage at certificate #"
            java.lang.StringBuilder r11 = r11.append(r12)     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
            java.lang.StringBuilder r11 = r11.append(r3)     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
            java.lang.String r12 = ".  All signing certificates should be unique"
            java.lang.StringBuilder r11 = r11.append(r12)     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
            java.lang.String r11 = r11.toString()     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
            r4.<init>(r11)     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
            throw r4     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
        L1c9:
            r0 = move-exception
            r22 = r4
            r4 = r0
            r5 = r20
            goto L24c
        L1d1:
            r0 = move-exception
            r22 = r4
            r4 = r0
            r5 = r20
            goto L27c
        L1d9:
            r0 = move-exception
            r22 = r4
            r4 = r0
            r5 = r20
            goto L27c
        L1e1:
            r0 = move-exception
            r22 = r4
            r4 = r0
            r5 = r20
            goto L27c
        L1e9:
            r0 = move-exception
            r22 = r4
            r4 = r0
            r5 = r20
            goto L27c
        L1f1:
            r0 = move-exception
            r22 = r4
            r1 = r0
            r5 = r20
            goto L2a2
        L1f9:
            r0 = move-exception
            r22 = r4
            r1 = r0
            r5 = r20
            goto L2a2
        L201:
            r22 = r4
            r20 = r5
            r19 = r7
            return r2
        L209:
            r0 = move-exception
            r22 = r4
            r20 = r5
            r4 = r0
            goto L24c
        L210:
            r0 = move-exception
            goto L217
        L212:
            r0 = move-exception
            goto L217
        L214:
            r0 = move-exception
            goto L217
        L216:
            r0 = move-exception
        L217:
            r22 = r4
            r20 = r5
            r4 = r0
            goto L27c
        L21e:
            r0 = move-exception
            goto L221
        L220:
            r0 = move-exception
        L221:
            r22 = r4
            r20 = r5
            r1 = r0
            goto L2a2
        L228:
            r22 = r4
            r19 = r7
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
            java.lang.String r7 = "Encoded SigningCertificateLineage has a version different than any of which we are aware"
            r4.<init>(r7)     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
            throw r4     // Catch: java.security.cert.CertificateException -> L234 java.security.SignatureException -> L237 java.security.InvalidAlgorithmParameterException -> L23a java.security.InvalidKeyException -> L23d java.security.NoSuchAlgorithmException -> L240 java.nio.BufferUnderflowException -> L243 com.android.apksig.apk.ApkFormatException -> L245
        L234:
            r0 = move-exception
            r4 = r0
            goto L24c
        L237:
            r0 = move-exception
            r4 = r0
            goto L27c
        L23a:
            r0 = move-exception
            r4 = r0
            goto L27c
        L23d:
            r0 = move-exception
            r4 = r0
            goto L27c
        L240:
            r0 = move-exception
            r4 = r0
            goto L27c
        L243:
            r0 = move-exception
            goto L246
        L245:
            r0 = move-exception
        L246:
            r1 = r0
            goto L2a2
        L248:
            r0 = move-exception
            r22 = r4
            r4 = r0
        L24c:
            java.lang.SecurityException r7 = new java.lang.SecurityException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Failed to decode certificate #"
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r3)
            java.lang.StringBuilder r1 = r8.append(r1)
            java.lang.String r1 = r1.toString()
            r7.<init>(r1, r4)
            throw r7
        L269:
            r0 = move-exception
            r22 = r4
            r4 = r0
            goto L27c
        L26e:
            r0 = move-exception
            r22 = r4
            r4 = r0
            goto L27c
        L273:
            r0 = move-exception
            r22 = r4
            r4 = r0
            goto L27c
        L278:
            r0 = move-exception
            r22 = r4
            r4 = r0
        L27c:
            java.lang.SecurityException r7 = new java.lang.SecurityException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Failed to verify signature over signed data for certificate #"
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r3)
            java.lang.StringBuilder r1 = r8.append(r1)
            java.lang.String r1 = r1.toString()
            r7.<init>(r1, r4)
            throw r7
        L299:
            r0 = move-exception
            r22 = r4
            r1 = r0
            goto L2a2
        L29e:
            r0 = move-exception
            r22 = r4
            r1 = r0
        L2a2:
            java.io.IOException r4 = new java.io.IOException
            java.lang.String r7 = "Failed to parse SourceStampCertificateLineage object"
            r4.<init>(r7, r1)
            throw r4
        L2aa:
            r0 = move-exception
            r1 = r0
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Failed to obtain X.509 CertificateFactory"
            r4.<init>(r5, r1)
            throw r4
        L2b4:
            r1 = 0
            return r1
    }
}
