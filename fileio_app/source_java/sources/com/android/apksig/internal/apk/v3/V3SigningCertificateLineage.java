package com.android.apksig.internal.apk.v3;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class V3SigningCertificateLineage {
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
                boolean r1 = r6 instanceof com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                r1 = r6
                com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode r1 = (com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode) r1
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
                r4 = this;
                java.security.cert.X509Certificate r0 = r4.signingCert
                com.android.apksig.internal.apk.SignatureAlgorithm r1 = r4.parentSigAlgorithm
                com.android.apksig.internal.apk.SignatureAlgorithm r2 = r4.sigAlgorithm
                int r3 = r4.flags
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                java.lang.Object[] r0 = new java.lang.Object[]{r0, r1, r2, r3}
                int r0 = java.util.Objects.hash(r0)
                int r1 = r0 * 31
                byte[] r2 = r4.signature
                int r2 = java.util.Arrays.hashCode(r2)
                int r1 = r1 + r2
                return r1
        }
    }

    public V3SigningCertificateLineage() {
            r0 = this;
            r0.<init>()
            return
    }

    public static byte[] encodeSignedData(java.security.cert.X509Certificate r4, int r5) {
            byte[] r0 = r4.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L23
            byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsLengthPrefixedElement(r0)     // Catch: java.security.cert.CertificateEncodingException -> L23
            int r1 = r0.length     // Catch: java.security.cert.CertificateEncodingException -> L23
            int r1 = r1 + 4
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocate(r1)     // Catch: java.security.cert.CertificateEncodingException -> L23
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.security.cert.CertificateEncodingException -> L23
            r2.order(r3)     // Catch: java.security.cert.CertificateEncodingException -> L23
            r2.put(r0)     // Catch: java.security.cert.CertificateEncodingException -> L23
            r2.putInt(r5)     // Catch: java.security.cert.CertificateEncodingException -> L23
            byte[] r3 = r2.array()     // Catch: java.security.cert.CertificateEncodingException -> L23
            byte[] r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsLengthPrefixedElement(r3)     // Catch: java.security.cert.CertificateEncodingException -> L23
            return r3
        L23:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Failed to encode V3SigningCertificateLineage certificate"
            r1.<init>(r2, r0)
            throw r1
    }

    public static byte[] encodeSigningCertificateLineage(java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode> r5) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r5.iterator()
        L9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1d
            java.lang.Object r2 = r1.next()
            com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode r2 = (com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode) r2
            byte[] r3 = encodeSigningCertificateNode(r2)
            r0.add(r3)
            goto L9
        L1d:
            byte[] r1 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsSequenceOfLengthPrefixedElements(r0)
            int r2 = r1.length
            int r2 = r2 + 4
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.allocate(r2)
            java.nio.ByteOrder r4 = java.nio.ByteOrder.LITTLE_ENDIAN
            r3.order(r4)
            r4 = 1
            r3.putInt(r4)
            r3.put(r1)
            byte[] r4 = r3.array()
            return r4
    }

    public static byte[] encodeSigningCertificateNode(com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode r7) {
            r0 = 0
            com.android.apksig.internal.apk.SignatureAlgorithm r1 = r7.parentSigAlgorithm
            if (r1 == 0) goto Lb
            com.android.apksig.internal.apk.SignatureAlgorithm r1 = r7.parentSigAlgorithm
            int r0 = r1.getId()
        Lb:
            r1 = 0
            com.android.apksig.internal.apk.SignatureAlgorithm r2 = r7.sigAlgorithm
            if (r2 == 0) goto L16
            com.android.apksig.internal.apk.SignatureAlgorithm r2 = r7.sigAlgorithm
            int r1 = r2.getId()
        L16:
            java.security.cert.X509Certificate r2 = r7.signingCert
            byte[] r2 = encodeSignedData(r2, r0)
            byte[] r3 = r7.signature
            byte[] r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodeAsLengthPrefixedElement(r3)
            int r4 = r2.length
            int r4 = r4 + 4
            int r4 = r4 + 4
            int r5 = r3.length
            int r4 = r4 + r5
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.allocate(r4)
            java.nio.ByteOrder r6 = java.nio.ByteOrder.LITTLE_ENDIAN
            r5.order(r6)
            r5.put(r2)
            int r6 = r7.flags
            r5.putInt(r6)
            r5.putInt(r1)
            r5.put(r3)
            byte[] r6 = r5.array()
            return r6
    }

    public static java.util.List<com.android.apksig.internal.apk.v3.V3SigningCertificateLineage.SigningCertificateNode> readSigningCertificateLineage(java.nio.ByteBuffer r22) throws java.io.IOException {
            java.lang.String r1 = " when parsing V3SigningCertificateLineage object"
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r3 = 0
            if (r22 == 0) goto L206
            boolean r4 = r22.hasRemaining()
            if (r4 != 0) goto L12
            goto L206
        L12:
            com.android.apksig.internal.apk.ApkSigningBlockUtils.checkByteOrderLittleEndian(r22)
            r4 = 0
            r5 = 0
            int r6 = r22.getInt()     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            r7 = 1
            if (r6 != r7) goto L1ac
            java.util.HashSet r7 = new java.util.HashSet     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            r7.<init>()     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
        L23:
            boolean r8 = r22.hasRemaining()     // Catch: java.security.cert.CertificateException -> L195 java.security.SignatureException -> L19a java.security.InvalidAlgorithmParameterException -> L19c java.security.InvalidKeyException -> L19e java.security.NoSuchAlgorithmException -> L1a0 java.nio.BufferUnderflowException -> L1a5 com.android.apksig.apk.ApkFormatException -> L1a7
            if (r8 == 0) goto L18f
            int r3 = r3 + 1
            java.nio.ByteBuffer r8 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r22)     // Catch: java.security.cert.CertificateException -> L195 java.security.SignatureException -> L19a java.security.InvalidAlgorithmParameterException -> L19c java.security.InvalidKeyException -> L19e java.security.NoSuchAlgorithmException -> L1a0 java.nio.BufferUnderflowException -> L1a5 com.android.apksig.apk.ApkFormatException -> L1a7
            java.nio.ByteBuffer r9 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r8)     // Catch: java.security.cert.CertificateException -> L195 java.security.SignatureException -> L19a java.security.InvalidAlgorithmParameterException -> L19c java.security.InvalidKeyException -> L19e java.security.NoSuchAlgorithmException -> L1a0 java.nio.BufferUnderflowException -> L1a5 com.android.apksig.apk.ApkFormatException -> L1a7
            int r15 = r8.getInt()     // Catch: java.security.cert.CertificateException -> L195 java.security.SignatureException -> L19a java.security.InvalidAlgorithmParameterException -> L19c java.security.InvalidKeyException -> L19e java.security.NoSuchAlgorithmException -> L1a0 java.nio.BufferUnderflowException -> L1a5 com.android.apksig.apk.ApkFormatException -> L1a7
            int r10 = r8.getInt()     // Catch: java.security.cert.CertificateException -> L195 java.security.SignatureException -> L19a java.security.InvalidAlgorithmParameterException -> L19c java.security.InvalidKeyException -> L19e java.security.NoSuchAlgorithmException -> L1a0 java.nio.BufferUnderflowException -> L1a5 com.android.apksig.apk.ApkFormatException -> L1a7
            r16 = r10
            com.android.apksig.internal.apk.SignatureAlgorithm r10 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r5)     // Catch: java.security.cert.CertificateException -> L195 java.security.SignatureException -> L19a java.security.InvalidAlgorithmParameterException -> L19c java.security.InvalidKeyException -> L19e java.security.NoSuchAlgorithmException -> L1a0 java.nio.BufferUnderflowException -> L1a5 com.android.apksig.apk.ApkFormatException -> L1a7
            r17 = r10
            byte[] r10 = com.android.apksig.internal.apk.ApkSigningBlockUtils.readLengthPrefixedByteArray(r8)     // Catch: java.security.cert.CertificateException -> L195 java.security.SignatureException -> L19a java.security.InvalidAlgorithmParameterException -> L19c java.security.InvalidKeyException -> L19e java.security.NoSuchAlgorithmException -> L1a0 java.nio.BufferUnderflowException -> L1a5 com.android.apksig.apk.ApkFormatException -> L1a7
            r14 = r10
            java.lang.String r10 = " when verifying V3SigningCertificateLineage object"
            if (r4 == 0) goto Laf
        L4d:
            com.android.apksig.internal.util.Pair r11 = r17.getJcaSignatureAlgorithmAndParams()     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            java.lang.Object r11 = r11.getFirst()     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            java.lang.String r11 = (java.lang.String) r11     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            com.android.apksig.internal.util.Pair r12 = r17.getJcaSignatureAlgorithmAndParams()     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            java.lang.Object r12 = r12.getSecond()     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            java.security.spec.AlgorithmParameterSpec r12 = (java.security.spec.AlgorithmParameterSpec) r12     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            java.security.PublicKey r13 = r4.getPublicKey()     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            java.security.Signature r18 = java.security.Signature.getInstance(r11)     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            r19 = r18
            r18 = r6
            r6 = r19
            r6.initVerify(r13)     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            if (r12 == 0) goto L78
            r6.setParameter(r12)     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
        L78:
            r6.update(r9)     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            boolean r19 = r6.verify(r14)     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            if (r19 == 0) goto L82
            goto Lb1
        L82:
            r19 = r6
            java.lang.SecurityException r6 = new java.lang.SecurityException     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            r20 = r12
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            r12.<init>()     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            r21 = r13
            java.lang.String r13 = "Unable to verify signature of certificate #"
            java.lang.StringBuilder r12 = r12.append(r13)     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            java.lang.StringBuilder r12 = r12.append(r3)     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            java.lang.String r13 = " using "
            java.lang.StringBuilder r12 = r12.append(r13)     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            java.lang.StringBuilder r12 = r12.append(r11)     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            java.lang.StringBuilder r10 = r12.append(r10)     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            java.lang.String r10 = r10.toString()     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            r6.<init>(r10)     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            throw r6     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
        Laf:
            r18 = r6
        Lb1:
            r9.rewind()     // Catch: java.security.cert.CertificateException -> L195 java.security.SignatureException -> L19a java.security.InvalidAlgorithmParameterException -> L19c java.security.InvalidKeyException -> L19e java.security.NoSuchAlgorithmException -> L1a0 java.nio.BufferUnderflowException -> L1a5 com.android.apksig.apk.ApkFormatException -> L1a7
            byte[] r6 = com.android.apksig.internal.apk.ApkSigningBlockUtils.readLengthPrefixedByteArray(r9)     // Catch: java.security.cert.CertificateException -> L195 java.security.SignatureException -> L19a java.security.InvalidAlgorithmParameterException -> L19c java.security.InvalidKeyException -> L19e java.security.NoSuchAlgorithmException -> L1a0 java.nio.BufferUnderflowException -> L1a5 com.android.apksig.apk.ApkFormatException -> L1a7
            int r11 = r9.getInt()     // Catch: java.security.cert.CertificateException -> L195 java.security.SignatureException -> L19a java.security.InvalidAlgorithmParameterException -> L19c java.security.InvalidKeyException -> L19e java.security.NoSuchAlgorithmException -> L1a0 java.nio.BufferUnderflowException -> L1a5 com.android.apksig.apk.ApkFormatException -> L1a7
            r13 = r11
            if (r4 == 0) goto Le3
            if (r5 != r13) goto Lc4
            r19 = r4
            goto Le5
        Lc4:
            java.lang.SecurityException r11 = new java.lang.SecurityException     // Catch: java.security.cert.CertificateException -> L195 java.security.SignatureException -> L19a java.security.InvalidAlgorithmParameterException -> L19c java.security.InvalidKeyException -> L19e java.security.NoSuchAlgorithmException -> L1a0 java.nio.BufferUnderflowException -> L1a5 com.android.apksig.apk.ApkFormatException -> L1a7
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.security.cert.CertificateException -> L195 java.security.SignatureException -> L19a java.security.InvalidAlgorithmParameterException -> L19c java.security.InvalidKeyException -> L19e java.security.NoSuchAlgorithmException -> L1a0 java.nio.BufferUnderflowException -> L1a5 com.android.apksig.apk.ApkFormatException -> L1a7
            r12.<init>()     // Catch: java.security.cert.CertificateException -> L195 java.security.SignatureException -> L19a java.security.InvalidAlgorithmParameterException -> L19c java.security.InvalidKeyException -> L19e java.security.NoSuchAlgorithmException -> L1a0 java.nio.BufferUnderflowException -> L1a5 com.android.apksig.apk.ApkFormatException -> L1a7
            r19 = r4
            java.lang.String r4 = "Signing algorithm ID mismatch for certificate #"
            java.lang.StringBuilder r4 = r12.append(r4)     // Catch: java.security.cert.CertificateException -> L176 java.security.SignatureException -> L17b java.security.InvalidAlgorithmParameterException -> L17d java.security.InvalidKeyException -> L17f java.security.NoSuchAlgorithmException -> L181 java.nio.BufferUnderflowException -> L187 com.android.apksig.apk.ApkFormatException -> L189
            java.lang.StringBuilder r4 = r4.append(r8)     // Catch: java.security.cert.CertificateException -> L176 java.security.SignatureException -> L17b java.security.InvalidAlgorithmParameterException -> L17d java.security.InvalidKeyException -> L17f java.security.NoSuchAlgorithmException -> L181 java.nio.BufferUnderflowException -> L187 com.android.apksig.apk.ApkFormatException -> L189
            java.lang.StringBuilder r4 = r4.append(r10)     // Catch: java.security.cert.CertificateException -> L176 java.security.SignatureException -> L17b java.security.InvalidAlgorithmParameterException -> L17d java.security.InvalidKeyException -> L17f java.security.NoSuchAlgorithmException -> L181 java.nio.BufferUnderflowException -> L187 com.android.apksig.apk.ApkFormatException -> L189
            java.lang.String r4 = r4.toString()     // Catch: java.security.cert.CertificateException -> L176 java.security.SignatureException -> L17b java.security.InvalidAlgorithmParameterException -> L17d java.security.InvalidKeyException -> L17f java.security.NoSuchAlgorithmException -> L181 java.nio.BufferUnderflowException -> L187 com.android.apksig.apk.ApkFormatException -> L189
            r11.<init>(r4)     // Catch: java.security.cert.CertificateException -> L176 java.security.SignatureException -> L17b java.security.InvalidAlgorithmParameterException -> L17d java.security.InvalidKeyException -> L17f java.security.NoSuchAlgorithmException -> L181 java.nio.BufferUnderflowException -> L187 com.android.apksig.apk.ApkFormatException -> L189
            throw r11     // Catch: java.security.cert.CertificateException -> L176 java.security.SignatureException -> L17b java.security.InvalidAlgorithmParameterException -> L17d java.security.InvalidKeyException -> L17f java.security.NoSuchAlgorithmException -> L181 java.nio.BufferUnderflowException -> L187 com.android.apksig.apk.ApkFormatException -> L189
        Le3:
            r19 = r4
        Le5:
            java.security.cert.X509Certificate r4 = com.android.apksig.internal.util.X509CertificateUtils.generateCertificate(r6)     // Catch: java.security.cert.CertificateException -> L176 java.security.SignatureException -> L17b java.security.InvalidAlgorithmParameterException -> L17d java.security.InvalidKeyException -> L17f java.security.NoSuchAlgorithmException -> L181 java.nio.BufferUnderflowException -> L187 com.android.apksig.apk.ApkFormatException -> L189
            com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate r10 = new com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            r10.<init>(r4, r6)     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            r4 = r10
            boolean r10 = r7.contains(r4)     // Catch: java.security.cert.CertificateException -> L15c java.security.SignatureException -> L162 java.security.InvalidAlgorithmParameterException -> L164 java.security.InvalidKeyException -> L166 java.security.NoSuchAlgorithmException -> L168 java.nio.BufferUnderflowException -> L16e com.android.apksig.apk.ApkFormatException -> L170
            if (r10 != 0) goto L11d
            r7.add(r4)     // Catch: java.security.cert.CertificateException -> L15c java.security.SignatureException -> L162 java.security.InvalidAlgorithmParameterException -> L164 java.security.InvalidKeyException -> L166 java.security.NoSuchAlgorithmException -> L168 java.nio.BufferUnderflowException -> L16e com.android.apksig.apk.ApkFormatException -> L170
            r5 = r16
            com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode r12 = new com.android.apksig.internal.apk.v3.V3SigningCertificateLineage$SigningCertificateNode     // Catch: java.security.cert.CertificateException -> L15c java.security.SignatureException -> L162 java.security.InvalidAlgorithmParameterException -> L164 java.security.InvalidKeyException -> L166 java.security.NoSuchAlgorithmException -> L168 java.nio.BufferUnderflowException -> L16e com.android.apksig.apk.ApkFormatException -> L170
            com.android.apksig.internal.apk.SignatureAlgorithm r19 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r13)     // Catch: java.security.cert.CertificateException -> L15c java.security.SignatureException -> L162 java.security.InvalidAlgorithmParameterException -> L164 java.security.InvalidKeyException -> L166 java.security.NoSuchAlgorithmException -> L168 java.nio.BufferUnderflowException -> L16e com.android.apksig.apk.ApkFormatException -> L170
            com.android.apksig.internal.apk.SignatureAlgorithm r20 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r16)     // Catch: java.security.cert.CertificateException -> L15c java.security.SignatureException -> L162 java.security.InvalidAlgorithmParameterException -> L164 java.security.InvalidKeyException -> L166 java.security.NoSuchAlgorithmException -> L168 java.nio.BufferUnderflowException -> L16e com.android.apksig.apk.ApkFormatException -> L170
            r10 = r12
            r11 = r4
            r21 = r4
            r4 = r12
            r12 = r19
            r19 = r13
            r13 = r20
            r20 = r14
            r10.<init>(r11, r12, r13, r14, r15)     // Catch: java.security.cert.CertificateException -> L142 java.security.SignatureException -> L148 java.security.InvalidAlgorithmParameterException -> L14a java.security.InvalidKeyException -> L14c java.security.NoSuchAlgorithmException -> L14e java.nio.BufferUnderflowException -> L154 com.android.apksig.apk.ApkFormatException -> L156
            r2.add(r4)     // Catch: java.security.cert.CertificateException -> L142 java.security.SignatureException -> L148 java.security.InvalidAlgorithmParameterException -> L14a java.security.InvalidKeyException -> L14c java.security.NoSuchAlgorithmException -> L14e java.nio.BufferUnderflowException -> L154 com.android.apksig.apk.ApkFormatException -> L156
            r6 = r18
            r4 = r21
            goto L23
        L11d:
            r21 = r4
            r19 = r13
            r20 = r14
            java.lang.SecurityException r4 = new java.lang.SecurityException     // Catch: java.security.cert.CertificateException -> L142 java.security.SignatureException -> L148 java.security.InvalidAlgorithmParameterException -> L14a java.security.InvalidKeyException -> L14c java.security.NoSuchAlgorithmException -> L14e java.nio.BufferUnderflowException -> L154 com.android.apksig.apk.ApkFormatException -> L156
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.security.cert.CertificateException -> L142 java.security.SignatureException -> L148 java.security.InvalidAlgorithmParameterException -> L14a java.security.InvalidKeyException -> L14c java.security.NoSuchAlgorithmException -> L14e java.nio.BufferUnderflowException -> L154 com.android.apksig.apk.ApkFormatException -> L156
            r10.<init>()     // Catch: java.security.cert.CertificateException -> L142 java.security.SignatureException -> L148 java.security.InvalidAlgorithmParameterException -> L14a java.security.InvalidKeyException -> L14c java.security.NoSuchAlgorithmException -> L14e java.nio.BufferUnderflowException -> L154 com.android.apksig.apk.ApkFormatException -> L156
            java.lang.String r11 = "Encountered duplicate entries in SigningCertificateLineage at certificate #"
            java.lang.StringBuilder r10 = r10.append(r11)     // Catch: java.security.cert.CertificateException -> L142 java.security.SignatureException -> L148 java.security.InvalidAlgorithmParameterException -> L14a java.security.InvalidKeyException -> L14c java.security.NoSuchAlgorithmException -> L14e java.nio.BufferUnderflowException -> L154 com.android.apksig.apk.ApkFormatException -> L156
            java.lang.StringBuilder r10 = r10.append(r3)     // Catch: java.security.cert.CertificateException -> L142 java.security.SignatureException -> L148 java.security.InvalidAlgorithmParameterException -> L14a java.security.InvalidKeyException -> L14c java.security.NoSuchAlgorithmException -> L14e java.nio.BufferUnderflowException -> L154 com.android.apksig.apk.ApkFormatException -> L156
            java.lang.String r11 = ".  All signing certificates should be unique"
            java.lang.StringBuilder r10 = r10.append(r11)     // Catch: java.security.cert.CertificateException -> L142 java.security.SignatureException -> L148 java.security.InvalidAlgorithmParameterException -> L14a java.security.InvalidKeyException -> L14c java.security.NoSuchAlgorithmException -> L14e java.nio.BufferUnderflowException -> L154 com.android.apksig.apk.ApkFormatException -> L156
            java.lang.String r10 = r10.toString()     // Catch: java.security.cert.CertificateException -> L142 java.security.SignatureException -> L148 java.security.InvalidAlgorithmParameterException -> L14a java.security.InvalidKeyException -> L14c java.security.NoSuchAlgorithmException -> L14e java.nio.BufferUnderflowException -> L154 com.android.apksig.apk.ApkFormatException -> L156
            r4.<init>(r10)     // Catch: java.security.cert.CertificateException -> L142 java.security.SignatureException -> L148 java.security.InvalidAlgorithmParameterException -> L14a java.security.InvalidKeyException -> L14c java.security.NoSuchAlgorithmException -> L14e java.nio.BufferUnderflowException -> L154 com.android.apksig.apk.ApkFormatException -> L156
            throw r4     // Catch: java.security.cert.CertificateException -> L142 java.security.SignatureException -> L148 java.security.InvalidAlgorithmParameterException -> L14a java.security.InvalidKeyException -> L14c java.security.NoSuchAlgorithmException -> L14e java.nio.BufferUnderflowException -> L154 com.android.apksig.apk.ApkFormatException -> L156
        L142:
            r0 = move-exception
            r6 = r0
            r4 = r21
            goto L1b8
        L148:
            r0 = move-exception
            goto L14f
        L14a:
            r0 = move-exception
            goto L14f
        L14c:
            r0 = move-exception
            goto L14f
        L14e:
            r0 = move-exception
        L14f:
            r6 = r0
            r4 = r21
            goto L1dd
        L154:
            r0 = move-exception
            goto L157
        L156:
            r0 = move-exception
        L157:
            r1 = r0
            r4 = r21
            goto L1fe
        L15c:
            r0 = move-exception
            r21 = r4
            r6 = r0
            goto L1b8
        L162:
            r0 = move-exception
            goto L169
        L164:
            r0 = move-exception
            goto L169
        L166:
            r0 = move-exception
            goto L169
        L168:
            r0 = move-exception
        L169:
            r21 = r4
            r6 = r0
            goto L1dd
        L16e:
            r0 = move-exception
            goto L171
        L170:
            r0 = move-exception
        L171:
            r21 = r4
            r1 = r0
            goto L1fe
        L176:
            r0 = move-exception
            r6 = r0
            r4 = r19
            goto L1b8
        L17b:
            r0 = move-exception
            goto L182
        L17d:
            r0 = move-exception
            goto L182
        L17f:
            r0 = move-exception
            goto L182
        L181:
            r0 = move-exception
        L182:
            r6 = r0
            r4 = r19
            goto L1dd
        L187:
            r0 = move-exception
            goto L18a
        L189:
            r0 = move-exception
        L18a:
            r1 = r0
            r4 = r19
            goto L1fe
        L18f:
            r19 = r4
            r18 = r6
            return r2
        L195:
            r0 = move-exception
            r19 = r4
            r6 = r0
            goto L1b8
        L19a:
            r0 = move-exception
            goto L1a1
        L19c:
            r0 = move-exception
            goto L1a1
        L19e:
            r0 = move-exception
            goto L1a1
        L1a0:
            r0 = move-exception
        L1a1:
            r19 = r4
            r6 = r0
            goto L1dd
        L1a5:
            r0 = move-exception
            goto L1a8
        L1a7:
            r0 = move-exception
        L1a8:
            r19 = r4
            r1 = r0
            goto L1fe
        L1ac:
            r18 = r6
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            java.lang.String r7 = "Encoded SigningCertificateLineage has a version different than any of which we are aware"
            r6.<init>(r7)     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
            throw r6     // Catch: java.security.cert.CertificateException -> L1b6 java.security.SignatureException -> L1d5 java.security.InvalidAlgorithmParameterException -> L1d7 java.security.InvalidKeyException -> L1d9 java.security.NoSuchAlgorithmException -> L1db java.nio.BufferUnderflowException -> L1fa com.android.apksig.apk.ApkFormatException -> L1fc
        L1b6:
            r0 = move-exception
            r6 = r0
        L1b8:
            java.lang.SecurityException r7 = new java.lang.SecurityException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Failed to decode certificate #"
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r3)
            java.lang.StringBuilder r1 = r8.append(r1)
            java.lang.String r1 = r1.toString()
            r7.<init>(r1, r6)
            throw r7
        L1d5:
            r0 = move-exception
            goto L1dc
        L1d7:
            r0 = move-exception
            goto L1dc
        L1d9:
            r0 = move-exception
            goto L1dc
        L1db:
            r0 = move-exception
        L1dc:
            r6 = r0
        L1dd:
            java.lang.SecurityException r7 = new java.lang.SecurityException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Failed to verify signature over signed data for certificate #"
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r3)
            java.lang.StringBuilder r1 = r8.append(r1)
            java.lang.String r1 = r1.toString()
            r7.<init>(r1, r6)
            throw r7
        L1fa:
            r0 = move-exception
            goto L1fd
        L1fc:
            r0 = move-exception
        L1fd:
            r1 = r0
        L1fe:
            java.io.IOException r6 = new java.io.IOException
            java.lang.String r7 = "Failed to parse V3SigningCertificateLineage object"
            r6.<init>(r7, r1)
            throw r6
        L206:
            r1 = 0
            return r1
    }
}
