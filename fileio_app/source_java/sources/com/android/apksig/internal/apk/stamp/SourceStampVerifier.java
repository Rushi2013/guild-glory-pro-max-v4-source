package com.android.apksig.internal.apk.stamp;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
class SourceStampVerifier {
    private SourceStampVerifier() {
            r0 = this;
            r0.<init>()
            return
    }

    private static void parseStampAttributes(java.nio.ByteBuffer r12, java.security.cert.X509Certificate r13, com.android.apksig.internal.apk.ApkSignerInfo r14) throws com.android.apksig.apk.ApkFormatException {
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r12)
            r1 = 0
        L5:
            boolean r2 = r0.hasRemaining()
            if (r2 == 0) goto L6e
            int r1 = r1 + 1
            java.nio.ByteBuffer r2 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r0)     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            int r3 = r2.getInt()     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            byte[] r4 = com.android.apksig.internal.util.ByteBufferUtils.toByteArray(r2)     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            r5 = -1654455305(0xffffffff9d6303f7, float:-3.004525E-21)
            if (r3 != r5) goto L22
            readStampCertificateLineage(r4, r13, r14)     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            goto L5b
        L22:
            r5 = -465807034(0xffffffffe43c5946, float:-1.3897683E22)
            r6 = 0
            r7 = 1
            if (r3 != r5) goto L4e
            java.nio.ByteBuffer r5 = java.nio.ByteBuffer.wrap(r4)     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            java.nio.ByteOrder r8 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            java.nio.ByteBuffer r5 = r5.order(r8)     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            long r8 = r5.getLong()     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            r10 = 0
            int r5 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r5 <= 0) goto L40
            r14.timestamp = r8     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            goto L4d
        L40:
            java.lang.Object[] r5 = new java.lang.Object[r7]     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            java.lang.Long r7 = java.lang.Long.valueOf(r8)     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            r5[r6] = r7     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            r6 = 38
            r14.addWarning(r6, r5)     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
        L4d:
            goto L5b
        L4e:
            java.lang.Object[] r5 = new java.lang.Object[r7]     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            r5[r6] = r7     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
            r6 = 32
            r14.addInfoMessage(r6, r5)     // Catch: java.nio.BufferUnderflowException -> L5c com.android.apksig.apk.ApkFormatException -> L5e
        L5b:
            goto L5
        L5c:
            r2 = move-exception
            goto L5f
        L5e:
            r2 = move-exception
        L5f:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r4 = 31
            r14.addWarning(r4, r3)
            return
        L6e:
            return
    }

    private static void readStampCertificateLineage(byte[] r6, java.security.cert.X509Certificate r7, com.android.apksig.internal.apk.ApkSignerInfo r8) {
            r0 = 34
            r1 = 0
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.wrap(r6)     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            java.nio.ByteBuffer r2 = r2.order(r3)     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            java.util.List r2 = com.android.apksig.internal.apk.stamp.SourceStampCertificateLineage.readSigningCertificateLineage(r2)     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            r3 = 0
        L13:
            int r4 = r2.size()     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            if (r3 >= r4) goto L29
            java.util.List<java.security.cert.X509Certificate> r4 = r8.certificateLineage     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            java.lang.Object r5 = r2.get(r3)     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            com.android.apksig.internal.apk.stamp.SourceStampCertificateLineage$SigningCertificateNode r5 = (com.android.apksig.internal.apk.stamp.SourceStampCertificateLineage.SigningCertificateNode) r5     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            java.security.cert.X509Certificate r5 = r5.signingCert     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            r4.add(r5)     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            int r3 = r3 + 1
            goto L13
        L29:
            java.util.List<java.security.cert.X509Certificate> r3 = r8.certificateLineage     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            java.util.List<java.security.cert.X509Certificate> r4 = r8.certificateLineage     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            int r4 = r4.size()     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            int r4 = r4 + (-1)
            java.lang.Object r3 = r3.get(r4)     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            boolean r3 = r7.equals(r3)     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            if (r3 != 0) goto L5b
            java.lang.Object[] r3 = new java.lang.Object[r1]     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            r8.addWarning(r0, r3)     // Catch: java.lang.Exception -> L43 java.lang.IllegalArgumentException -> L4c java.lang.SecurityException -> L53
            goto L5b
        L43:
            r0 = move-exception
            r2 = 33
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r8.addWarning(r2, r1)
            goto L5c
        L4c:
            r2 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r8.addWarning(r0, r1)
            goto L5b
        L53:
            r0 = move-exception
            r2 = 35
            java.lang.Object[] r1 = new java.lang.Object[r1]
            r8.addWarning(r2, r1)
        L5b:
        L5c:
            return
    }

    private static java.security.cert.X509Certificate verifySourceStampCertificate(java.nio.ByteBuffer r7, java.security.cert.CertificateFactory r8, byte[] r9, com.android.apksig.internal.apk.ApkSignerInfo r10) throws java.security.NoSuchAlgorithmException, com.android.apksig.apk.ApkFormatException {
            byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.readLengthPrefixedByteArray(r7)
            r1 = 0
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.security.cert.CertificateException -> L43
            r2.<init>(r0)     // Catch: java.security.cert.CertificateException -> L43
            java.security.cert.Certificate r2 = r8.generateCertificate(r2)     // Catch: java.security.cert.CertificateException -> L43
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2     // Catch: java.security.cert.CertificateException -> L43
            com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate r3 = new com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate
            r3.<init>(r2, r0)
            r2 = r3
            java.util.List<java.security.cert.X509Certificate> r3 = r10.certs
            r3.add(r2)
            java.lang.String r3 = "SHA-256"
            java.security.MessageDigest r3 = java.security.MessageDigest.getInstance(r3)
            r3.update(r0)
            byte[] r4 = r3.digest()
            boolean r5 = java.util.Arrays.equals(r9, r4)
            if (r5 != 0) goto L42
        L30:
            java.lang.String r5 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.toHex(r4)
            java.lang.String r6 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.toHex(r9)
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}
            r6 = 27
            r10.addWarning(r6, r5)
            return r1
        L42:
            return r2
        L43:
            r2 = move-exception
            r3 = 18
            java.lang.Object[] r4 = new java.lang.Object[]{r2}
            r10.addWarning(r3, r4)
            return r1
    }

    private static void verifySourceStampSignature(byte[] r16, int r17, int r18, java.security.cert.X509Certificate r19, java.nio.ByteBuffer r20, com.android.apksig.internal.apk.ApkSignerInfo r21) {
            r1 = r21
            r0 = 0
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 1
            r2.<init>(r3)
            r4 = r0
        La:
            boolean r0 = r20.hasRemaining()
            r5 = 0
            if (r0 == 0) goto L4f
            int r4 = r4 + 1
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r20)     // Catch: java.nio.BufferUnderflowException -> L3d com.android.apksig.apk.ApkFormatException -> L3f
            int r6 = r0.getInt()     // Catch: java.nio.BufferUnderflowException -> L3d com.android.apksig.apk.ApkFormatException -> L3f
            byte[] r7 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.readLengthPrefixedByteArray(r0)     // Catch: java.nio.BufferUnderflowException -> L3d com.android.apksig.apk.ApkFormatException -> L3f
            com.android.apksig.internal.apk.SignatureAlgorithm r8 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r6)     // Catch: java.nio.BufferUnderflowException -> L3d com.android.apksig.apk.ApkFormatException -> L3f
            if (r8 != 0) goto L33
            java.lang.Object[] r9 = new java.lang.Object[r3]     // Catch: java.nio.BufferUnderflowException -> L3d com.android.apksig.apk.ApkFormatException -> L3f
            java.lang.Integer r10 = java.lang.Integer.valueOf(r6)     // Catch: java.nio.BufferUnderflowException -> L3d com.android.apksig.apk.ApkFormatException -> L3f
            r9[r5] = r10     // Catch: java.nio.BufferUnderflowException -> L3d com.android.apksig.apk.ApkFormatException -> L3f
            r5 = 19
            r1.addInfoMessage(r5, r9)     // Catch: java.nio.BufferUnderflowException -> L3d com.android.apksig.apk.ApkFormatException -> L3f
            goto La
        L33:
            com.android.apksig.internal.apk.ApkSupportedSignature r5 = new com.android.apksig.internal.apk.ApkSupportedSignature     // Catch: java.nio.BufferUnderflowException -> L3d com.android.apksig.apk.ApkFormatException -> L3f
            r5.<init>(r8, r7)     // Catch: java.nio.BufferUnderflowException -> L3d com.android.apksig.apk.ApkFormatException -> L3f
            r2.add(r5)     // Catch: java.nio.BufferUnderflowException -> L3d com.android.apksig.apk.ApkFormatException -> L3f
            goto La
        L3d:
            r0 = move-exception
            goto L40
        L3f:
            r0 = move-exception
        L40:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r5 = 20
            r1.addWarning(r5, r3)
            return
        L4f:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L5d
            r0 = 17
            java.lang.Object[] r3 = new java.lang.Object[r5]
            r1.addWarning(r0, r3)
            return
        L5d:
            r5 = r17
            r6 = r18
            java.util.List r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getSignaturesToVerify(r2, r5, r6, r3)     // Catch: com.android.apksig.internal.apk.NoApkSupportedSignaturesException -> Ld7
            r3 = r0
            java.util.Iterator r0 = r3.iterator()
        L6c:
            boolean r7 = r0.hasNext()
            if (r7 == 0) goto Ld4
            java.lang.Object r7 = r0.next()
            com.android.apksig.internal.apk.ApkSupportedSignature r7 = (com.android.apksig.internal.apk.ApkSupportedSignature) r7
            com.android.apksig.internal.apk.SignatureAlgorithm r8 = r7.algorithm
            com.android.apksig.internal.util.Pair r9 = r8.getJcaSignatureAlgorithmAndParams()
            java.lang.Object r9 = r9.getFirst()
            java.lang.String r9 = (java.lang.String) r9
            com.android.apksig.internal.util.Pair r10 = r8.getJcaSignatureAlgorithmAndParams()
            java.lang.Object r10 = r10.getSecond()
            java.security.spec.AlgorithmParameterSpec r10 = (java.security.spec.AlgorithmParameterSpec) r10
            java.security.PublicKey r11 = r19.getPublicKey()
            java.security.Signature r12 = java.security.Signature.getInstance(r9)     // Catch: java.security.NoSuchAlgorithmException -> Lc1 java.security.SignatureException -> Lc3 java.security.InvalidAlgorithmParameterException -> Lc5 java.security.InvalidKeyException -> Lc7
            r12.initVerify(r11)     // Catch: java.security.NoSuchAlgorithmException -> Lc1 java.security.SignatureException -> Lc3 java.security.InvalidAlgorithmParameterException -> Lc5 java.security.InvalidKeyException -> Lc7
            if (r10 == 0) goto La0
            r12.setParameter(r10)     // Catch: java.security.NoSuchAlgorithmException -> Lc1 java.security.SignatureException -> Lc3 java.security.InvalidAlgorithmParameterException -> Lc5 java.security.InvalidKeyException -> Lc7
        La0:
            r13 = r16
            r12.update(r13)     // Catch: java.security.NoSuchAlgorithmException -> Lb9 java.security.SignatureException -> Lbb java.security.InvalidAlgorithmParameterException -> Lbd java.security.InvalidKeyException -> Lbf
            byte[] r14 = r7.signature     // Catch: java.security.NoSuchAlgorithmException -> Lb9 java.security.SignatureException -> Lbb java.security.InvalidAlgorithmParameterException -> Lbd java.security.InvalidKeyException -> Lbf
            boolean r15 = r12.verify(r14)     // Catch: java.security.NoSuchAlgorithmException -> Lb9 java.security.SignatureException -> Lbb java.security.InvalidAlgorithmParameterException -> Lbd java.security.InvalidKeyException -> Lbf
            if (r15 != 0) goto Lb7
            java.lang.Object[] r0 = new java.lang.Object[]{r8}     // Catch: java.security.NoSuchAlgorithmException -> Lb9 java.security.SignatureException -> Lbb java.security.InvalidAlgorithmParameterException -> Lbd java.security.InvalidKeyException -> Lbf
            r15 = 21
            r1.addWarning(r15, r0)     // Catch: java.security.NoSuchAlgorithmException -> Lb9 java.security.SignatureException -> Lbb java.security.InvalidAlgorithmParameterException -> Lbd java.security.InvalidKeyException -> Lbf
            return
        Lb7:
            goto L6c
        Lb9:
            r0 = move-exception
            goto Lca
        Lbb:
            r0 = move-exception
            goto Lca
        Lbd:
            r0 = move-exception
            goto Lca
        Lbf:
            r0 = move-exception
            goto Lca
        Lc1:
            r0 = move-exception
            goto Lc8
        Lc3:
            r0 = move-exception
            goto Lc8
        Lc5:
            r0 = move-exception
            goto Lc8
        Lc7:
            r0 = move-exception
        Lc8:
            r13 = r16
        Lca:
            r12 = 22
            java.lang.Object[] r14 = new java.lang.Object[]{r8, r0}
            r1.addWarning(r12, r14)
            return
        Ld4:
            r13 = r16
            return
        Ld7:
            r0 = move-exception
            r13 = r16
            r3 = r0
            r0 = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.util.Iterator r7 = r2.iterator()
        Le5:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L102
            java.lang.Object r8 = r7.next()
            com.android.apksig.internal.apk.ApkSupportedSignature r8 = (com.android.apksig.internal.apk.ApkSupportedSignature) r8
            int r9 = r3.length()
            if (r9 <= 0) goto Lfc
            java.lang.String r9 = ", "
            r3.append(r9)
        Lfc:
            com.android.apksig.internal.apk.SignatureAlgorithm r9 = r8.algorithm
            r3.append(r9)
            goto Le5
        L102:
            java.lang.String r7 = r3.toString()
            java.lang.Object[] r7 = new java.lang.Object[]{r7, r0}
            r8 = 26
            r1.addWarning(r8, r7)
            return
    }

    public static void verifyV1SourceStamp(java.nio.ByteBuffer r8, java.security.cert.CertificateFactory r9, com.android.apksig.internal.apk.ApkSignerInfo r10, byte[] r11, byte[] r12, int r13, int r14) throws com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException {
            java.security.cert.X509Certificate r6 = verifySourceStampCertificate(r8, r9, r12, r10)
            boolean r0 = r10.containsWarnings()
            if (r0 != 0) goto L20
            boolean r0 = r10.containsErrors()
            if (r0 == 0) goto L12
            goto L20
        L12:
            java.nio.ByteBuffer r7 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r8)
            r0 = r11
            r1 = r13
            r2 = r14
            r3 = r6
            r4 = r7
            r5 = r10
            verifySourceStampSignature(r0, r1, r2, r3, r4, r5)
            return
        L20:
            return
    }

    public static void verifyV2SourceStamp(java.nio.ByteBuffer r16, java.security.cert.CertificateFactory r17, com.android.apksig.internal.apk.ApkSignerInfo r18, java.util.Map<java.lang.Integer, byte[]> r19, byte[] r20, int r21, int r22) throws com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException {
            r6 = r18
            r7 = r16
            r8 = r17
            r9 = r20
            java.security.cert.X509Certificate r10 = verifySourceStampCertificate(r7, r8, r9, r6)
            boolean r0 = r18.containsWarnings()
            if (r0 != 0) goto Ld9
            boolean r0 = r18.containsErrors()
            if (r0 == 0) goto L1a
            goto Ld9
        L1a:
            java.nio.ByteBuffer r11 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r16)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r12 = r0
        L24:
            boolean r0 = r11.hasRemaining()
            if (r0 == 0) goto L3e
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r11)
            int r1 = r0.getInt()
            java.nio.ByteBuffer r2 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r0)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            r12.put(r3, r2)
            goto L24
        L3e:
            java.util.Set r0 = r19.entrySet()
            java.util.Iterator r13 = r0.iterator()
        L46:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r0 = r13.next()
            r14 = r0
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            java.lang.Object r0 = r14.getKey()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1 = 31
            if (r0 != r1) goto L62
            goto L46
        L62:
            java.lang.Object r0 = r14.getKey()
            boolean r0 = r12.containsKey(r0)
            if (r0 != 0) goto L75
            r0 = 0
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 17
            r6.addWarning(r1, r0)
            return
        L75:
            java.lang.Object r0 = r14.getValue()
            byte[] r0 = (byte[]) r0
            java.lang.Object r1 = r14.getKey()
            java.lang.Object r1 = r12.get(r1)
            r4 = r1
            java.nio.ByteBuffer r4 = (java.nio.ByteBuffer) r4
            r1 = r21
            r2 = r22
            r3 = r10
            r5 = r18
            verifySourceStampSignature(r0, r1, r2, r3, r4, r5)
            boolean r0 = r18.containsWarnings()
            if (r0 != 0) goto L9f
            boolean r0 = r18.containsErrors()
            if (r0 == 0) goto L9e
            goto L9f
        L9e:
            goto L46
        L9f:
            return
        La0:
            boolean r0 = r16.hasRemaining()
            if (r0 == 0) goto Ld8
            java.nio.ByteBuffer r13 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r16)
            java.nio.ByteBuffer r14 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.getLengthPrefixedSlice(r16)
            int r0 = r13.remaining()
            byte[] r15 = new byte[r0]
            r13.get(r15)
            r13.flip()
            r0 = r15
            r1 = r21
            r2 = r22
            r3 = r10
            r4 = r14
            r5 = r18
            verifySourceStampSignature(r0, r1, r2, r3, r4, r5)
            boolean r0 = r18.containsErrors()
            if (r0 != 0) goto Ld7
            boolean r0 = r18.containsWarnings()
            if (r0 == 0) goto Ld3
            goto Ld7
        Ld3:
            parseStampAttributes(r13, r10, r6)
            goto Ld8
        Ld7:
            return
        Ld8:
            return
        Ld9:
            return
    }
}
