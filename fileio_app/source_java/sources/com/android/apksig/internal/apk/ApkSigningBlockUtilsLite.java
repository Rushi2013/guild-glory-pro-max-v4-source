package com.android.apksig.internal.apk;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public class ApkSigningBlockUtilsLite {
    private static final char[] HEX_DIGITS = null;

    /* renamed from: com.android.apksig.internal.apk.ApkSigningBlockUtilsLite$1  reason: invalid class name */
    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm = null;

        static {
                com.android.apksig.internal.apk.ContentDigestAlgorithm[] r0 = com.android.apksig.internal.apk.ContentDigestAlgorithm.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm = r0
                int[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm     // Catch: java.lang.NoSuchFieldError -> L15
                com.android.apksig.internal.apk.ContentDigestAlgorithm r1 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA256     // Catch: java.lang.NoSuchFieldError -> L15
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L15
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L15
                goto L16
            L15:
                r0 = move-exception
            L16:
                int[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm     // Catch: java.lang.NoSuchFieldError -> L22
                com.android.apksig.internal.apk.ContentDigestAlgorithm r1 = com.android.apksig.internal.apk.ContentDigestAlgorithm.CHUNKED_SHA512     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
                goto L23
            L22:
                r0 = move-exception
            L23:
                int[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm     // Catch: java.lang.NoSuchFieldError -> L2f
                com.android.apksig.internal.apk.ContentDigestAlgorithm r1 = com.android.apksig.internal.apk.ContentDigestAlgorithm.VERITY_CHUNKED_SHA256     // Catch: java.lang.NoSuchFieldError -> L2f
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2f
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2f
                goto L30
            L2f:
                r0 = move-exception
            L30:
                return
        }
    }

    static {
            java.lang.String r0 = "0123456789abcdef"
            char[] r0 = r0.toCharArray()
            com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.HEX_DIGITS = r0
            return
    }

    private ApkSigningBlockUtilsLite() {
            r0 = this;
            r0.<init>()
            return
    }

    public static void checkByteOrderLittleEndian(java.nio.ByteBuffer r2) {
            java.nio.ByteOrder r0 = r2.order()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            if (r0 != r1) goto L9
            return
        L9:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "ByteBuffer byte order must be little endian"
            r0.<init>(r1)
            throw r0
    }

    private static int compareContentDigestAlgorithm(com.android.apksig.internal.apk.ContentDigestAlgorithm r6, com.android.apksig.internal.apk.ContentDigestAlgorithm r7) {
            int[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm
            int r1 = r6.ordinal()
            r0 = r0[r1]
            r1 = 1
            r2 = -1
            java.lang.String r3 = "Unknown alg2: "
            r4 = 0
            switch(r0) {
                case 1: goto L72;
                case 2: goto L4e;
                case 3: goto L29;
                default: goto L10;
            }
        L10:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unknown alg1: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L29:
            int[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm
            int r5 = r7.ordinal()
            r0 = r0[r5]
            switch(r0) {
                case 1: goto L4d;
                case 2: goto L4c;
                case 3: goto L4b;
                default: goto L34;
            }
        L34:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L4b:
            return r4
        L4c:
            return r2
        L4d:
            return r1
        L4e:
            int[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm
            int r2 = r7.ordinal()
            r0 = r0[r2]
            switch(r0) {
                case 1: goto L71;
                case 2: goto L70;
                case 3: goto L71;
                default: goto L59;
            }
        L59:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L70:
            return r4
        L71:
            return r1
        L72:
            int[] r0 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.AnonymousClass1.$SwitchMap$com$android$apksig$internal$apk$ContentDigestAlgorithm
            int r1 = r7.ordinal()
            r0 = r0[r1]
            switch(r0) {
                case 1: goto L95;
                case 2: goto L94;
                case 3: goto L94;
                default: goto L7d;
            }
        L7d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.StringBuilder r1 = r1.append(r3)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L94:
            return r2
        L95:
            return r4
    }

    public static int compareSignatureAlgorithm(com.android.apksig.internal.apk.SignatureAlgorithm r3, com.android.apksig.internal.apk.SignatureAlgorithm r4) {
            com.android.apksig.internal.apk.ContentDigestAlgorithm r0 = r3.getContentDigestAlgorithm()
            com.android.apksig.internal.apk.ContentDigestAlgorithm r1 = r4.getContentDigestAlgorithm()
            int r2 = compareContentDigestAlgorithm(r0, r1)
            return r2
    }

    public static byte[] encodeAsSequenceOfLengthPrefixedPairsOfIntAndLengthPrefixedBytes(java.util.List<com.android.apksig.internal.util.Pair<java.lang.Integer, byte[]>> r6) {
            r0 = 0
            java.util.Iterator r1 = r6.iterator()
        L5:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L1c
            java.lang.Object r2 = r1.next()
            com.android.apksig.internal.util.Pair r2 = (com.android.apksig.internal.util.Pair) r2
            java.lang.Object r3 = r2.getSecond()
            byte[] r3 = (byte[]) r3
            int r3 = r3.length
            int r3 = r3 + 12
            int r0 = r0 + r3
            goto L5
        L1c:
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r0)
            java.nio.ByteOrder r2 = java.nio.ByteOrder.LITTLE_ENDIAN
            r1.order(r2)
            java.util.Iterator r2 = r6.iterator()
        L29:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L56
            java.lang.Object r3 = r2.next()
            com.android.apksig.internal.util.Pair r3 = (com.android.apksig.internal.util.Pair) r3
            java.lang.Object r4 = r3.getSecond()
            byte[] r4 = (byte[]) r4
            int r5 = r4.length
            int r5 = r5 + 8
            r1.putInt(r5)
            java.lang.Object r5 = r3.getFirst()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            r1.putInt(r5)
            int r5 = r4.length
            r1.putInt(r5)
            r1.put(r4)
            goto L29
        L56:
            byte[] r2 = r1.array()
            return r2
    }

    public static java.nio.ByteBuffer findApkSignatureSchemeBlock(java.nio.ByteBuffer r10, int r11) throws com.android.apksig.internal.apk.SignatureNotFoundException {
            checkByteOrderLittleEndian(r10)
            int r0 = r10.capacity()
            int r0 = r0 + (-24)
            r1 = 8
            java.nio.ByteBuffer r0 = sliceFromTo(r10, r1, r0)
            r2 = 0
        L10:
            boolean r3 = r0.hasRemaining()
            if (r3 == 0) goto Lb5
            int r2 = r2 + 1
            int r3 = r0.remaining()
            if (r3 < r1) goto L9c
            long r3 = r0.getLong()
            r5 = 4
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            java.lang.String r6 = " size out of range: "
            java.lang.String r7 = "APK Signing Block entry #"
            if (r5 < 0) goto L7d
            r8 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r5 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r5 > 0) goto L7d
            int r5 = (int) r3
            int r8 = r0.position()
            int r8 = r8 + r5
            int r9 = r0.remaining()
            if (r5 > r9) goto L50
            int r6 = r0.getInt()
            if (r6 != r11) goto L4c
            int r1 = r5 + (-4)
            java.nio.ByteBuffer r1 = getByteBuffer(r0, r1)
            return r1
        L4c:
            r0.position(r8)
            goto L10
        L50:
            com.android.apksig.internal.apk.SignatureNotFoundException r1 = new com.android.apksig.internal.apk.SignatureNotFoundException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.StringBuilder r7 = r9.append(r7)
            java.lang.StringBuilder r7 = r7.append(r2)
            java.lang.StringBuilder r6 = r7.append(r6)
            java.lang.StringBuilder r6 = r6.append(r5)
            java.lang.String r7 = ", available: "
            java.lang.StringBuilder r6 = r6.append(r7)
            int r7 = r0.remaining()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r6 = r6.toString()
            r1.<init>(r6)
            throw r1
        L7d:
            com.android.apksig.internal.apk.SignatureNotFoundException r1 = new com.android.apksig.internal.apk.SignatureNotFoundException
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.StringBuilder r5 = r5.append(r2)
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r3)
            java.lang.String r5 = r5.toString()
            r1.<init>(r5)
            throw r1
        L9c:
            com.android.apksig.internal.apk.SignatureNotFoundException r1 = new com.android.apksig.internal.apk.SignatureNotFoundException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Insufficient data to read size of APK Signing Block entry #"
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r2)
            java.lang.String r3 = r3.toString()
            r1.<init>(r3)
            throw r1
        Lb5:
            com.android.apksig.internal.apk.SignatureNotFoundException r1 = new com.android.apksig.internal.apk.SignatureNotFoundException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "No APK Signature Scheme block in APK Signing Block with ID: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r11)
            java.lang.String r3 = r3.toString()
            r1.<init>(r3)
            throw r1
    }

    public static com.android.apksig.internal.apk.SignatureInfo findSignature(com.android.apksig.util.DataSource r13, com.android.apksig.zip.ZipSections r14, int r15) throws java.io.IOException, com.android.apksig.internal.apk.SignatureNotFoundException {
            com.android.apksig.apk.ApkUtilsLite$ApkSigningBlock r0 = com.android.apksig.apk.ApkUtilsLite.findApkSigningBlock(r13, r14)     // Catch: com.android.apksig.apk.ApkSigningBlockNotFoundException -> L39
            long r3 = r0.getStartOffset()     // Catch: com.android.apksig.apk.ApkSigningBlockNotFoundException -> L39
            com.android.apksig.util.DataSource r1 = r0.getContents()     // Catch: com.android.apksig.apk.ApkSigningBlockNotFoundException -> L39
            r0 = r1
            long r1 = r0.size()
            int r1 = (int) r1
            r5 = 0
            java.nio.ByteBuffer r10 = r0.getByteBuffer(r5, r1)
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            r10.order(r1)
            java.nio.ByteBuffer r11 = findApkSignatureSchemeBlock(r10, r15)
            com.android.apksig.internal.apk.SignatureInfo r12 = new com.android.apksig.internal.apk.SignatureInfo
            long r5 = r14.getZipCentralDirectoryOffset()
            long r7 = r14.getZipEndOfCentralDirectoryOffset()
            java.nio.ByteBuffer r9 = r14.getZipEndOfCentralDirectory()
            r1 = r12
            r2 = r11
            r1.<init>(r2, r3, r5, r7, r9)
            return r12
        L39:
            r0 = move-exception
            com.android.apksig.internal.apk.SignatureNotFoundException r1 = new com.android.apksig.internal.apk.SignatureNotFoundException
            java.lang.String r2 = r0.getMessage()
            r1.<init>(r2, r0)
            throw r1
    }

    private static java.nio.ByteBuffer getByteBuffer(java.nio.ByteBuffer r5, int r6) {
            if (r6 < 0) goto L31
            int r0 = r5.limit()
            int r1 = r5.position()
            int r2 = r1 + r6
            if (r2 < r1) goto L2b
            if (r2 > r0) goto L2b
            r5.limit(r2)
            java.nio.ByteBuffer r3 = r5.slice()     // Catch: java.lang.Throwable -> L26
            java.nio.ByteOrder r4 = r5.order()     // Catch: java.lang.Throwable -> L26
            r3.order(r4)     // Catch: java.lang.Throwable -> L26
            r5.position(r2)     // Catch: java.lang.Throwable -> L26
            r5.limit(r0)
            return r3
        L26:
            r3 = move-exception
            r5.limit(r0)
            throw r3
        L2b:
            java.nio.BufferUnderflowException r3 = new java.nio.BufferUnderflowException
            r3.<init>()
            throw r3
        L31:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "size: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r6)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static java.nio.ByteBuffer getLengthPrefixedSlice(java.nio.ByteBuffer r4) throws com.android.apksig.apk.ApkFormatException {
            int r0 = r4.remaining()
            r1 = 4
            if (r0 < r1) goto L47
            int r0 = r4.getInt()
            if (r0 < 0) goto L3f
            int r1 = r4.remaining()
            if (r0 > r1) goto L18
            java.nio.ByteBuffer r1 = getByteBuffer(r4, r0)
            return r1
        L18:
            com.android.apksig.apk.ApkFormatException r1 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Length-prefixed field longer than remaining buffer. Field length: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r3 = ", remaining: "
            java.lang.StringBuilder r2 = r2.append(r3)
            int r3 = r4.remaining()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L3f:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Negative length"
            r1.<init>(r2)
            throw r1
        L47:
            com.android.apksig.apk.ApkFormatException r0 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Remaining buffer too short to contain length of length-prefixed field. Remaining: "
            java.lang.StringBuilder r1 = r1.append(r2)
            int r2 = r4.remaining()
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static <T extends com.android.apksig.internal.apk.ApkSupportedSignature> java.util.List<T> getSignaturesToVerify(java.util.List<T> r1, int r2, int r3) throws com.android.apksig.internal.apk.NoApkSupportedSignaturesException {
            r0 = 0
            java.util.List r0 = getSignaturesToVerify(r1, r2, r3, r0)
            return r0
    }

    public static <T extends com.android.apksig.internal.apk.ApkSupportedSignature> java.util.List<T> getSignaturesToVerify(java.util.List<T> r8, int r9, int r10, boolean r11) throws com.android.apksig.internal.apk.NoApkSupportedSignaturesException {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 2147483647(0x7fffffff, float:NaN)
            java.util.Iterator r2 = r8.iterator()
        Lc:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L48
            java.lang.Object r3 = r2.next()
            com.android.apksig.internal.apk.ApkSupportedSignature r3 = (com.android.apksig.internal.apk.ApkSupportedSignature) r3
            com.android.apksig.internal.apk.SignatureAlgorithm r4 = r3.algorithm
            if (r11 == 0) goto L21
            int r5 = r4.getJcaSigAlgMinSdkVersion()
            goto L25
        L21:
            int r5 = r4.getMinSdkVersion()
        L25:
            if (r5 <= r10) goto L29
            goto Lc
        L29:
            if (r5 >= r1) goto L2c
            r1 = r5
        L2c:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r5)
            java.lang.Object r6 = r0.get(r6)
            com.android.apksig.internal.apk.ApkSupportedSignature r6 = (com.android.apksig.internal.apk.ApkSupportedSignature) r6
            if (r6 == 0) goto L40
            com.android.apksig.internal.apk.SignatureAlgorithm r7 = r6.algorithm
            int r7 = compareSignatureAlgorithm(r4, r7)
            if (r7 <= 0) goto L47
        L40:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r5)
            r0.put(r7, r3)
        L47:
            goto Lc
        L48:
            if (r9 < r1) goto L6a
            boolean r2 = r0.isEmpty()
            if (r2 != 0) goto L62
            java.util.ArrayList r2 = new java.util.ArrayList
            java.util.Collection r3 = r0.values()
            r2.<init>(r3)
            com.android.apksig.internal.apk.ApkSigningBlockUtilsLite$$ExternalSyntheticLambda0 r3 = new com.android.apksig.internal.apk.ApkSigningBlockUtilsLite$$ExternalSyntheticLambda0
            r3.<init>()
            java.util.Collections.sort(r2, r3)
            return r2
        L62:
            com.android.apksig.internal.apk.NoApkSupportedSignaturesException r2 = new com.android.apksig.internal.apk.NoApkSupportedSignaturesException
            java.lang.String r3 = "No supported signature"
            r2.<init>(r3)
            throw r2
        L6a:
            com.android.apksig.internal.apk.NoApkSupportedSignaturesException r2 = new com.android.apksig.internal.apk.NoApkSupportedSignaturesException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Minimum provided signature version "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r1)
            java.lang.String r4 = " > minSdkVersion "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r9)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    static /* synthetic */ int lambda$getSignaturesToVerify$0(com.android.apksig.internal.apk.ApkSupportedSignature r2, com.android.apksig.internal.apk.ApkSupportedSignature r3) {
            com.android.apksig.internal.apk.SignatureAlgorithm r0 = r2.algorithm
            int r0 = r0.getId()
            com.android.apksig.internal.apk.SignatureAlgorithm r1 = r3.algorithm
            int r1 = r1.getId()
            int r0 = java.lang.Integer.compare(r0, r1)
            return r0
    }

    public static byte[] readLengthPrefixedByteArray(java.nio.ByteBuffer r4) throws com.android.apksig.apk.ApkFormatException {
            int r0 = r4.getInt()
            if (r0 < 0) goto L39
            int r1 = r4.remaining()
            if (r0 > r1) goto L12
            byte[] r1 = new byte[r0]
            r4.get(r1)
            return r1
        L12:
            com.android.apksig.apk.ApkFormatException r1 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Underflow while reading length-prefixed value. Length: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r3 = ", available: "
            java.lang.StringBuilder r2 = r2.append(r3)
            int r3 = r4.remaining()
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L39:
            com.android.apksig.apk.ApkFormatException r1 = new com.android.apksig.apk.ApkFormatException
            java.lang.String r2 = "Negative length"
            r1.<init>(r2)
            throw r1
    }

    private static java.nio.ByteBuffer sliceFromTo(java.nio.ByteBuffer r6, int r7, int r8) {
            if (r7 < 0) goto L87
            if (r8 < r7) goto L64
            int r0 = r6.capacity()
            int r1 = r6.capacity()
            if (r8 > r1) goto L41
            int r1 = r6.limit()
            int r2 = r6.position()
            r3 = 0
            r6.position(r3)     // Catch: java.lang.Throwable -> L36
            r6.limit(r8)     // Catch: java.lang.Throwable -> L36
            r6.position(r7)     // Catch: java.lang.Throwable -> L36
            java.nio.ByteBuffer r4 = r6.slice()     // Catch: java.lang.Throwable -> L36
            java.nio.ByteOrder r5 = r6.order()     // Catch: java.lang.Throwable -> L36
            r4.order(r5)     // Catch: java.lang.Throwable -> L36
            r6.position(r3)
            r6.limit(r1)
            r6.position(r2)
            return r4
        L36:
            r4 = move-exception
            r6.position(r3)
            r6.limit(r1)
            r6.position(r2)
            throw r4
        L41:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "end > capacity: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r8)
            java.lang.String r3 = " > "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L64:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "end < start: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r8)
            java.lang.String r2 = " < "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L87:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "start: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r7)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static java.lang.String toHex(byte[] r7) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r7.length
            int r1 = r1 * 2
            r0.<init>(r1)
            int r1 = r7.length
            r2 = 0
        La:
            if (r2 >= r1) goto L28
            r3 = r7[r2]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 >>> 4
            r4 = r7[r2]
            r4 = r4 & 15
            char[] r5 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.HEX_DIGITS
            char r5 = r5[r3]
            java.lang.StringBuilder r5 = r0.append(r5)
            char[] r6 = com.android.apksig.internal.apk.ApkSigningBlockUtilsLite.HEX_DIGITS
            char r6 = r6[r4]
            r5.append(r6)
            int r2 = r2 + 1
            goto La
        L28:
            java.lang.String r2 = r0.toString()
            return r2
    }
}
