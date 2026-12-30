package com.android.apksig.internal.apk.v2;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class V2SchemeVerifier {
    private V2SchemeVerifier() {
            r0 = this;
            r0.<init>()
            return
    }

    private static void parseSigner(java.nio.ByteBuffer r32, java.security.cert.CertificateFactory r33, com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo r34, java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> r35, java.util.Map<java.lang.Integer, java.lang.String> r36, java.util.Set<java.lang.Integer> r37, int r38, int r39) throws com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException {
            r1 = r34
            java.nio.ByteBuffer r2 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r32)
            int r0 = r2.remaining()
            byte[] r3 = new byte[r0]
            r2.get(r3)
            r2.flip()
            r1.signedData = r3
            java.nio.ByteBuffer r4 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r32)
            byte[] r5 = com.android.apksig.internal.apk.ApkSigningBlockUtils.readLengthPrefixedByteArray(r32)
            r0 = 0
            java.util.ArrayList r6 = new java.util.ArrayList
            r7 = 1
            r6.<init>(r7)
            r8 = r0
        L24:
            boolean r0 = r4.hasRemaining()
            r9 = 0
            if (r0 == 0) goto L72
            int r8 = r8 + 1
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r4)     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            int r10 = r0.getInt()     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            byte[] r11 = com.android.apksig.internal.apk.ApkSigningBlockUtils.readLengthPrefixedByteArray(r0)     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature> r12 = r1.signatures     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature r13 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            r13.<init>(r10, r11)     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            r12.add(r13)     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            com.android.apksig.internal.apk.SignatureAlgorithm r12 = com.android.apksig.internal.apk.SignatureAlgorithm.findById(r10)     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            if (r12 != 0) goto L57
            com.android.apksig.ApkVerifier$Issue r13 = com.android.apksig.ApkVerifier.Issue.V2_SIG_UNKNOWN_SIG_ALGORITHM     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            java.lang.Object[] r14 = new java.lang.Object[r7]     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            java.lang.Integer r15 = java.lang.Integer.valueOf(r10)     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            r14[r9] = r15     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            r1.addWarning(r13, r14)     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            goto L24
        L57:
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SupportedSignature r9 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$SupportedSignature     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            r9.<init>(r12, r11)     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            r6.add(r9)     // Catch: java.nio.BufferUnderflowException -> L61 com.android.apksig.apk.ApkFormatException -> L63
            goto L24
        L61:
            r0 = move-exception
            goto L64
        L63:
            r0 = move-exception
        L64:
            com.android.apksig.ApkVerifier$Issue r7 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_SIGNATURE
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            java.lang.Object[] r9 = new java.lang.Object[]{r9}
            r1.addError(r7, r9)
            return
        L72:
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature> r0 = r1.signatures
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L82
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_SIGNATURES
            java.lang.Object[] r7 = new java.lang.Object[r9]
            r1.addError(r0, r7)
            return
        L82:
            r10 = 0
            r11 = r38
            r12 = r39
            java.util.List r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getSignaturesToVerify(r6, r11, r12)     // Catch: com.android.apksig.internal.apk.ApkSigningBlockUtils.NoSupportedSignaturesException -> L415
            r10 = r0
            java.util.Iterator r0 = r10.iterator()
        L92:
            boolean r13 = r0.hasNext()
            if (r13 == 0) goto L172
            java.lang.Object r13 = r0.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$SupportedSignature r13 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.SupportedSignature) r13
            com.android.apksig.internal.apk.SignatureAlgorithm r14 = r13.algorithm
            com.android.apksig.internal.util.Pair r15 = r14.getJcaSignatureAlgorithmAndParams()
            java.lang.Object r15 = r15.getFirst()
            java.lang.String r15 = (java.lang.String) r15
            com.android.apksig.internal.util.Pair r16 = r14.getJcaSignatureAlgorithmAndParams()
            java.lang.Object r16 = r16.getSecond()
            r7 = r16
            java.security.spec.AlgorithmParameterSpec r7 = (java.security.spec.AlgorithmParameterSpec) r7
            java.lang.String r16 = r14.getJcaKeyAlgorithm()
            java.security.KeyFactory r9 = java.security.KeyFactory.getInstance(r16)     // Catch: java.lang.Exception -> L163
            r19 = r0
            java.security.spec.X509EncodedKeySpec r0 = new java.security.spec.X509EncodedKeySpec     // Catch: java.lang.Exception -> L163
            r0.<init>(r5)     // Catch: java.lang.Exception -> L163
            java.security.PublicKey r0 = r9.generatePublic(r0)     // Catch: java.lang.Exception -> L163
            r9 = r0
            java.security.Signature r0 = java.security.Signature.getInstance(r15)     // Catch: java.security.SignatureException -> L14e java.security.InvalidAlgorithmParameterException -> L150 java.security.InvalidKeyException -> L152
            r0.initVerify(r9)     // Catch: java.security.SignatureException -> L14e java.security.InvalidAlgorithmParameterException -> L150 java.security.InvalidKeyException -> L152
            if (r7 == 0) goto Lf6
            r0.setParameter(r7)     // Catch: java.security.SignatureException -> Ldb java.security.InvalidAlgorithmParameterException -> Le4 java.security.InvalidKeyException -> Led
            goto Lf6
        Ldb:
            r0 = move-exception
            r20 = r3
            r22 = r4
            r4 = r35
            goto L159
        Le4:
            r0 = move-exception
            r20 = r3
            r22 = r4
            r4 = r35
            goto L159
        Led:
            r0 = move-exception
            r20 = r3
            r22 = r4
            r4 = r35
            goto L159
        Lf6:
            r20 = r3
            r3 = 0
            r2.position(r3)     // Catch: java.security.SignatureException -> L144 java.security.InvalidAlgorithmParameterException -> L146 java.security.InvalidKeyException -> L148
            r0.update(r2)     // Catch: java.security.SignatureException -> L144 java.security.InvalidAlgorithmParameterException -> L146 java.security.InvalidKeyException -> L148
            byte[] r3 = r13.signature     // Catch: java.security.SignatureException -> L144 java.security.InvalidAlgorithmParameterException -> L146 java.security.InvalidKeyException -> L148
            boolean r21 = r0.verify(r3)     // Catch: java.security.SignatureException -> L144 java.security.InvalidAlgorithmParameterException -> L146 java.security.InvalidKeyException -> L148
            if (r21 != 0) goto L115
            r21 = r0
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V2_SIG_DID_NOT_VERIFY     // Catch: java.security.SignatureException -> L144 java.security.InvalidAlgorithmParameterException -> L146 java.security.InvalidKeyException -> L148
            r22 = r4
            java.lang.Object[] r4 = new java.lang.Object[]{r14}     // Catch: java.security.SignatureException -> L138 java.security.InvalidAlgorithmParameterException -> L13c java.security.InvalidKeyException -> L140
            r1.addError(r0, r4)     // Catch: java.security.SignatureException -> L138 java.security.InvalidAlgorithmParameterException -> L13c java.security.InvalidKeyException -> L140
            return
        L115:
            r21 = r0
            r22 = r4
            java.util.Map<com.android.apksig.internal.apk.SignatureAlgorithm, byte[]> r0 = r1.verifiedSignatures     // Catch: java.security.SignatureException -> L138 java.security.InvalidAlgorithmParameterException -> L13c java.security.InvalidKeyException -> L140
            r0.put(r14, r3)     // Catch: java.security.SignatureException -> L138 java.security.InvalidAlgorithmParameterException -> L13c java.security.InvalidKeyException -> L140
            com.android.apksig.internal.apk.ContentDigestAlgorithm r0 = r14.getContentDigestAlgorithm()     // Catch: java.security.SignatureException -> L138 java.security.InvalidAlgorithmParameterException -> L13c java.security.InvalidKeyException -> L140
            r4 = r35
            r4.add(r0)     // Catch: java.security.SignatureException -> L132 java.security.InvalidAlgorithmParameterException -> L134 java.security.InvalidKeyException -> L136
            r0 = r19
            r3 = r20
            r4 = r22
            r7 = 1
            r9 = 0
            goto L92
        L132:
            r0 = move-exception
            goto L159
        L134:
            r0 = move-exception
            goto L159
        L136:
            r0 = move-exception
            goto L159
        L138:
            r0 = move-exception
            r4 = r35
            goto L159
        L13c:
            r0 = move-exception
            r4 = r35
            goto L159
        L140:
            r0 = move-exception
            r4 = r35
            goto L159
        L144:
            r0 = move-exception
            goto L149
        L146:
            r0 = move-exception
            goto L149
        L148:
            r0 = move-exception
        L149:
            r22 = r4
            r4 = r35
            goto L159
        L14e:
            r0 = move-exception
            goto L153
        L150:
            r0 = move-exception
            goto L153
        L152:
            r0 = move-exception
        L153:
            r20 = r3
            r22 = r4
            r4 = r35
        L159:
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V2_SIG_VERIFY_EXCEPTION
            java.lang.Object[] r4 = new java.lang.Object[]{r14, r0}
            r1.addError(r3, r4)
            return
        L163:
            r0 = move-exception
            r20 = r3
            r22 = r4
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_PUBLIC_KEY
            java.lang.Object[] r4 = new java.lang.Object[]{r0}
            r1.addError(r3, r4)
            return
        L172:
            r20 = r3
            r22 = r4
            r3 = 0
            r2.position(r3)
            java.nio.ByteBuffer r3 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r2)
            java.nio.ByteBuffer r4 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r2)
            java.nio.ByteBuffer r7 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r2)
            r0 = -1
            r9 = r0
        L188:
            boolean r0 = r4.hasRemaining()
            if (r0 == 0) goto L1c2
            int r9 = r9 + 1
            byte[] r13 = com.android.apksig.internal.apk.ApkSigningBlockUtils.readLengthPrefixedByteArray(r4)
            r14 = r33
            java.security.cert.X509Certificate r0 = com.android.apksig.internal.util.X509CertificateUtils.generateCertificate(r13, r14)     // Catch: java.security.cert.CertificateException -> L1a7
            com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate r15 = new com.android.apksig.internal.util.GuaranteedEncodedFormX509Certificate
            r15.<init>(r0, r13)
            r0 = r15
            java.util.List<java.security.cert.X509Certificate> r15 = r1.certs
            r15.add(r0)
            goto L188
        L1a7:
            r0 = move-exception
            r15 = r0
            r0 = r15
            com.android.apksig.ApkVerifier$Issue r15 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_CERTIFICATE
            r16 = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r9)
            int r17 = r9 + 1
            r19 = r4
            java.lang.Integer r4 = java.lang.Integer.valueOf(r17)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r4, r0}
            r1.addError(r15, r2)
            return
        L1c2:
            r14 = r33
            r16 = r2
            r19 = r4
            java.util.List<java.security.cert.X509Certificate> r0 = r1.certs
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1d9
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_CERTIFICATES
            r2 = 0
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.addError(r0, r2)
            return
        L1d9:
            r2 = 0
            java.util.List<java.security.cert.X509Certificate> r0 = r1.certs
            java.lang.Object r0 = r0.get(r2)
            r2 = r0
            java.security.cert.X509Certificate r2 = (java.security.cert.X509Certificate) r2
            java.security.PublicKey r0 = r2.getPublicKey()     // Catch: java.security.InvalidKeyException -> L1ee
            byte[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.encodePublicKey(r0)     // Catch: java.security.InvalidKeyException -> L1ee
            r4 = r0
            goto L212
        L1ee:
            r0 = move-exception
            java.io.PrintStream r4 = java.lang.System.out
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r15 = "Caught an exception encoding the public key: "
            java.lang.StringBuilder r13 = r13.append(r15)
            java.lang.StringBuilder r13 = r13.append(r0)
            java.lang.String r13 = r13.toString()
            r4.println(r13)
            r0.printStackTrace()
            java.security.PublicKey r4 = r2.getPublicKey()
            byte[] r4 = r4.getEncoded()
        L212:
            boolean r0 = java.util.Arrays.equals(r5, r4)
            if (r0 != 0) goto L22a
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V2_SIG_PUBLIC_KEY_MISMATCH_BETWEEN_CERTIFICATE_AND_SIGNATURES_RECORD
            java.lang.String r13 = com.android.apksig.internal.apk.ApkSigningBlockUtils.toHex(r4)
            java.lang.String r15 = com.android.apksig.internal.apk.ApkSigningBlockUtils.toHex(r5)
            java.lang.Object[] r13 = new java.lang.Object[]{r13, r15}
            r1.addError(r0, r13)
            return
        L22a:
            r0 = 0
            r13 = r0
        L22c:
            boolean r0 = r3.hasRemaining()
            if (r0 == 0) goto L278
            int r13 = r13 + 1
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r3)     // Catch: java.nio.BufferUnderflowException -> L263 com.android.apksig.apk.ApkFormatException -> L265
            int r15 = r0.getInt()     // Catch: java.nio.BufferUnderflowException -> L263 com.android.apksig.apk.ApkFormatException -> L265
            byte[] r21 = com.android.apksig.internal.apk.ApkSigningBlockUtils.readLengthPrefixedByteArray(r0)     // Catch: java.nio.BufferUnderflowException -> L263 com.android.apksig.apk.ApkFormatException -> L265
            r23 = r21
            r21 = r0
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r0 = r1.contentDigests     // Catch: java.nio.BufferUnderflowException -> L263 com.android.apksig.apk.ApkFormatException -> L265
            r24 = r2
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest r2 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest     // Catch: java.nio.BufferUnderflowException -> L25d com.android.apksig.apk.ApkFormatException -> L25f
            r25 = r3
            r3 = r23
            r2.<init>(r15, r3)     // Catch: java.nio.BufferUnderflowException -> L259 com.android.apksig.apk.ApkFormatException -> L25b
            r0.add(r2)     // Catch: java.nio.BufferUnderflowException -> L259 com.android.apksig.apk.ApkFormatException -> L25b
            r2 = r24
            r3 = r25
            goto L22c
        L259:
            r0 = move-exception
            goto L26a
        L25b:
            r0 = move-exception
            goto L26a
        L25d:
            r0 = move-exception
            goto L260
        L25f:
            r0 = move-exception
        L260:
            r25 = r3
            goto L26a
        L263:
            r0 = move-exception
            goto L266
        L265:
            r0 = move-exception
        L266:
            r24 = r2
            r25 = r3
        L26a:
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_DIGEST
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r1.addError(r2, r3)
            return
        L278:
            r24 = r2
            r25 = r3
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature> r2 = r1.signatures
            int r2 = r2.size()
            r0.<init>(r2)
            r2 = r0
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature> r0 = r1.signatures
            java.util.Iterator r0 = r0.iterator()
        L28e:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L2a6
            java.lang.Object r3 = r0.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$Signature r3 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.Signature) r3
            int r15 = r3.getAlgorithmId()
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            r2.add(r15)
            goto L28e
        L2a6:
            java.util.ArrayList r0 = new java.util.ArrayList
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r3 = r1.contentDigests
            int r3 = r3.size()
            r0.<init>(r3)
            r3 = r0
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest> r0 = r1.contentDigests
            java.util.Iterator r0 = r0.iterator()
        L2b8:
            boolean r15 = r0.hasNext()
            if (r15 == 0) goto L2d4
            java.lang.Object r15 = r0.next()
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$ContentDigest r15 = (com.android.apksig.internal.apk.ApkSigningBlockUtils.Result.SignerInfo.ContentDigest) r15
            int r21 = r15.getSignatureAlgorithmId()
            r23 = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r21)
            r3.add(r0)
            r0 = r23
            goto L2b8
        L2d4:
            boolean r0 = r2.equals(r3)
            if (r0 != 0) goto L2e4
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V2_SIG_SIG_ALG_MISMATCH_BETWEEN_SIGNATURES_AND_DIGESTS_RECORDS
            java.lang.Object[] r15 = new java.lang.Object[]{r2, r3}
            r1.addError(r0, r15)
            return
        L2e4:
            r0 = 0
            java.util.Set r15 = r36.keySet()
            r21 = r0
            java.util.HashSet r0 = new java.util.HashSet
            r23 = r2
            r2 = 1
            r0.<init>(r2)
            r2 = r0
            r0 = r21
        L2f6:
            boolean r21 = r7.hasRemaining()
            if (r21 == 0) goto L3c3
            int r21 = r0 + 1
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r7)     // Catch: java.nio.BufferUnderflowException -> L3aa com.android.apksig.apk.ApkFormatException -> L3ac
            int r26 = r0.getInt()     // Catch: java.nio.BufferUnderflowException -> L3aa com.android.apksig.apk.ApkFormatException -> L3ac
            r27 = r26
            byte[] r26 = com.android.apksig.internal.util.ByteBufferUtils.toByteArray(r0)     // Catch: java.nio.BufferUnderflowException -> L3aa com.android.apksig.apk.ApkFormatException -> L3ac
            r28 = r26
            r26 = r0
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$AdditionalAttribute> r0 = r1.additionalAttributes     // Catch: java.nio.BufferUnderflowException -> L3aa com.android.apksig.apk.ApkFormatException -> L3ac
            r29 = r3
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$AdditionalAttribute r3 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo$AdditionalAttribute     // Catch: java.nio.BufferUnderflowException -> L3a0 com.android.apksig.apk.ApkFormatException -> L3a2
            r30 = r4
            r4 = r27
            r27 = r5
            r5 = r28
            r3.<init>(r4, r5)     // Catch: java.nio.BufferUnderflowException -> L39a com.android.apksig.apk.ApkFormatException -> L39c
            r0.add(r3)     // Catch: java.nio.BufferUnderflowException -> L39a com.android.apksig.apk.ApkFormatException -> L39c
            switch(r4) {
                case -1091571699: goto L32f;
                default: goto L328;
            }
        L328:
            r28 = r5
            r31 = r6
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V2_SIG_UNKNOWN_ADDITIONAL_ATTRIBUTE     // Catch: java.nio.BufferUnderflowException -> L396 com.android.apksig.apk.ApkFormatException -> L398
            goto L37c
        L32f:
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.wrap(r5)     // Catch: java.nio.BufferUnderflowException -> L39a com.android.apksig.apk.ApkFormatException -> L39c
            java.nio.ByteOrder r3 = java.nio.ByteOrder.LITTLE_ENDIAN     // Catch: java.nio.BufferUnderflowException -> L39a com.android.apksig.apk.ApkFormatException -> L39c
            java.nio.ByteBuffer r0 = r0.order(r3)     // Catch: java.nio.BufferUnderflowException -> L39a com.android.apksig.apk.ApkFormatException -> L39c
            int r0 = r0.getInt()     // Catch: java.nio.BufferUnderflowException -> L39a com.android.apksig.apk.ApkFormatException -> L39c
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)     // Catch: java.nio.BufferUnderflowException -> L39a com.android.apksig.apk.ApkFormatException -> L39c
            boolean r3 = r15.contains(r3)     // Catch: java.nio.BufferUnderflowException -> L39a com.android.apksig.apk.ApkFormatException -> L39c
            if (r3 == 0) goto L35a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)     // Catch: java.nio.BufferUnderflowException -> L354 com.android.apksig.apk.ApkFormatException -> L356
            r2.add(r3)     // Catch: java.nio.BufferUnderflowException -> L354 com.android.apksig.apk.ApkFormatException -> L356
            r31 = r6
            r3 = 1
            r17 = 0
            goto L38a
        L354:
            r0 = move-exception
            goto L357
        L356:
            r0 = move-exception
        L357:
            r31 = r6
            goto L3b5
        L35a:
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V2_SIG_UNKNOWN_APK_SIG_SCHEME_ID     // Catch: java.nio.BufferUnderflowException -> L39a com.android.apksig.apk.ApkFormatException -> L39c
            r28 = r5
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.nio.BufferUnderflowException -> L39a com.android.apksig.apk.ApkFormatException -> L39c
            r31 = r6
            int r6 = r1.index     // Catch: java.nio.BufferUnderflowException -> L396 com.android.apksig.apk.ApkFormatException -> L398
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch: java.nio.BufferUnderflowException -> L396 com.android.apksig.apk.ApkFormatException -> L398
            r18 = 0
            r5[r18] = r6     // Catch: java.nio.BufferUnderflowException -> L396 com.android.apksig.apk.ApkFormatException -> L398
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)     // Catch: java.nio.BufferUnderflowException -> L396 com.android.apksig.apk.ApkFormatException -> L398
            r17 = 1
            r5[r17] = r6     // Catch: java.nio.BufferUnderflowException -> L396 com.android.apksig.apk.ApkFormatException -> L398
            r1.addWarning(r3, r5)     // Catch: java.nio.BufferUnderflowException -> L396 com.android.apksig.apk.ApkFormatException -> L398
            r3 = 1
            r17 = 0
            goto L38a
        L37c:
            r3 = 1
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch: java.nio.BufferUnderflowException -> L396 com.android.apksig.apk.ApkFormatException -> L398
            java.lang.Integer r6 = java.lang.Integer.valueOf(r4)     // Catch: java.nio.BufferUnderflowException -> L396 com.android.apksig.apk.ApkFormatException -> L398
            r17 = 0
            r5[r17] = r6     // Catch: java.nio.BufferUnderflowException -> L396 com.android.apksig.apk.ApkFormatException -> L398
            r1.addWarning(r0, r5)     // Catch: java.nio.BufferUnderflowException -> L396 com.android.apksig.apk.ApkFormatException -> L398
        L38a:
            r0 = r21
            r5 = r27
            r3 = r29
            r4 = r30
            r6 = r31
            goto L2f6
        L396:
            r0 = move-exception
            goto L3b5
        L398:
            r0 = move-exception
            goto L3b5
        L39a:
            r0 = move-exception
            goto L39d
        L39c:
            r0 = move-exception
        L39d:
            r31 = r6
            goto L3b5
        L3a0:
            r0 = move-exception
            goto L3a3
        L3a2:
            r0 = move-exception
        L3a3:
            r30 = r4
            r27 = r5
            r31 = r6
            goto L3b5
        L3aa:
            r0 = move-exception
            goto L3ad
        L3ac:
            r0 = move-exception
        L3ad:
            r29 = r3
            r30 = r4
            r27 = r5
            r31 = r6
        L3b5:
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_ADDITIONAL_ATTRIBUTE
            java.lang.Integer r4 = java.lang.Integer.valueOf(r21)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            r1.addError(r3, r4)
            return
        L3c3:
            r29 = r3
            r30 = r4
            r27 = r5
            r31 = r6
            java.util.Iterator r3 = r2.iterator()
        L3cf:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L414
            java.lang.Object r4 = r3.next()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r6 = r37
            boolean r5 = r6.contains(r5)
            if (r5 != 0) goto L40b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            r17 = r2
            r2 = r36
            java.lang.Object r5 = r2.get(r5)
            java.lang.String r5 = (java.lang.String) r5
            r18 = r0
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MISSING_APK_SIG_REFERENCED
            int r2 = r1.index
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r5}
            r1.addError(r0, r2)
            goto L40f
        L40b:
            r18 = r0
            r17 = r2
        L40f:
            r2 = r17
            r0 = r18
            goto L3cf
        L414:
            return
        L415:
            r0 = move-exception
            r14 = r33
            r16 = r2
            r20 = r3
            r22 = r4
            r27 = r5
            r31 = r6
            r6 = r37
            r2 = r0
            r0 = r2
            com.android.apksig.ApkVerifier$Issue r2 = com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_SUPPORTED_SIGNATURES
            java.lang.Object[] r3 = new java.lang.Object[]{r0}
            r1.addError(r2, r3)
            return
    }

    public static void parseSigners(java.nio.ByteBuffer r15, java.util.Set<com.android.apksig.internal.apk.ContentDigestAlgorithm> r16, java.util.Map<java.lang.Integer, java.lang.String> r17, java.util.Set<java.lang.Integer> r18, int r19, int r20, com.android.apksig.internal.apk.ApkSigningBlockUtils.Result r21) throws java.security.NoSuchAlgorithmException {
            r1 = r21
            r2 = 0
            java.nio.ByteBuffer r0 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r15)     // Catch: com.android.apksig.apk.ApkFormatException -> L5f
            r3 = r0
            boolean r0 = r3.hasRemaining()
            if (r0 != 0) goto L17
            com.android.apksig.ApkVerifier$Issue r0 = com.android.apksig.ApkVerifier.Issue.V2_SIG_NO_SIGNERS
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.addError(r0, r2)
            return
        L17:
            java.lang.String r0 = "X.509"
            java.security.cert.CertificateFactory r5 = java.security.cert.CertificateFactory.getInstance(r0)     // Catch: java.security.cert.CertificateException -> L56
            r0 = 0
        L1f:
            boolean r4 = r3.hasRemaining()
            if (r4 == 0) goto L55
            r12 = r0
            int r13 = r0 + 1
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo r0 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo
            r0.<init>()
            r14 = r0
            r14.index = r12
            java.util.List<com.android.apksig.internal.apk.ApkSigningBlockUtils$Result$SignerInfo> r0 = r1.signers
            r0.add(r14)
            java.nio.ByteBuffer r4 = com.android.apksig.internal.apk.ApkSigningBlockUtils.getLengthPrefixedSlice(r3)     // Catch: java.nio.BufferUnderflowException -> L4a com.android.apksig.apk.ApkFormatException -> L4c
            r6 = r14
            r7 = r16
            r8 = r17
            r9 = r18
            r10 = r19
            r11 = r20
            parseSigner(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.nio.BufferUnderflowException -> L4a com.android.apksig.apk.ApkFormatException -> L4c
            r0 = r13
            goto L1f
        L4a:
            r0 = move-exception
            goto L4d
        L4c:
            r0 = move-exception
        L4d:
            com.android.apksig.ApkVerifier$Issue r4 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_SIGNER
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r14.addError(r4, r2)
            return
        L55:
            return
        L56:
            r0 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException
            java.lang.String r4 = "Failed to obtain X.509 CertificateFactory"
            r2.<init>(r4, r0)
            throw r2
        L5f:
            r0 = move-exception
            r3 = r0
            r0 = r3
            com.android.apksig.ApkVerifier$Issue r3 = com.android.apksig.ApkVerifier.Issue.V2_SIG_MALFORMED_SIGNERS
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r1.addError(r3, r2)
            return
    }

    public static com.android.apksig.internal.apk.ApkSigningBlockUtils.Result verify(com.android.apksig.util.RunnablesExecutor r17, com.android.apksig.util.DataSource r18, com.android.apksig.apk.ApkUtils.ZipSections r19, java.util.Map<java.lang.Integer, java.lang.String> r20, java.util.Set<java.lang.Integer> r21, int r22, int r23) throws java.io.IOException, com.android.apksig.apk.ApkFormatException, java.security.NoSuchAlgorithmException, com.android.apksig.internal.apk.ApkSigningBlockUtils.SignatureNotFoundException {
            r0 = r18
            com.android.apksig.internal.apk.ApkSigningBlockUtils$Result r1 = new com.android.apksig.internal.apk.ApkSigningBlockUtils$Result
            r2 = 2
            r1.<init>(r2)
            r2 = 1896449818(0x7109871a, float:6.810044E29)
            r13 = r19
            com.android.apksig.internal.apk.SignatureInfo r2 = com.android.apksig.internal.apk.ApkSigningBlockUtils.findSignature(r0, r13, r2, r1)
            r3 = 0
            long r5 = r2.apkSigningBlockOffset
            com.android.apksig.util.DataSource r14 = r0.slice(r3, r5)
            long r3 = r2.centralDirOffset
            long r5 = r2.eocdOffset
            long r7 = r2.centralDirOffset
            long r5 = r5 - r7
            com.android.apksig.util.DataSource r15 = r0.slice(r3, r5)
            java.nio.ByteBuffer r12 = r2.eocd
            java.nio.ByteBuffer r5 = r2.signatureBlock
            r3 = r17
            r4 = r14
            r6 = r15
            r7 = r12
            r8 = r20
            r9 = r21
            r10 = r22
            r11 = r23
            r16 = r12
            r12 = r1
            verify(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r1
    }

    private static void verify(com.android.apksig.util.RunnablesExecutor r14, com.android.apksig.util.DataSource r15, java.nio.ByteBuffer r16, com.android.apksig.util.DataSource r17, java.nio.ByteBuffer r18, java.util.Map<java.lang.Integer, java.lang.String> r19, java.util.Set<java.lang.Integer> r20, int r21, int r22, com.android.apksig.internal.apk.ApkSigningBlockUtils.Result r23) throws java.io.IOException, java.security.NoSuchAlgorithmException {
            java.util.HashSet r1 = new java.util.HashSet
            r7 = 1
            r1.<init>(r7)
            r0 = r16
            r2 = r19
            r3 = r20
            r4 = r21
            r5 = r22
            r6 = r23
            parseSigners(r0, r1, r2, r3, r4, r5, r6)
            boolean r0 = r23.containsErrors()
            if (r0 == 0) goto L1c
            return
        L1c:
            r8 = r14
            r9 = r15
            r10 = r17
            r11 = r18
            r12 = r1
            r13 = r23
            com.android.apksig.internal.apk.ApkSigningBlockUtils.verifyIntegrity(r8, r9, r10, r11, r12, r13)
            boolean r0 = r23.containsErrors()
            if (r0 != 0) goto L33
            r0 = r23
            r0.verified = r7
            goto L35
        L33:
            r0 = r23
        L35:
            return
    }
}
