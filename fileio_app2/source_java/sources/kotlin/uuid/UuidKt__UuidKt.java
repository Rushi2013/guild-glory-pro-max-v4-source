package kotlin.uuid;
/* compiled from: Uuid.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0001\u001a\u0019\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0002\b\t\u001a)\u0010\n\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0002\b\u000f\u001a!\u0010\u0010\u001a\u00020\u0005*\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0002\b\u0011\u001a\u0019\u0010\u0012\u001a\u00020\u000b*\u00020\u00032\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0002\b\u0014¨\u0006\u0015"}, d2 = {"uuidFromRandomBytes", "Lkotlin/uuid/Uuid;", "randomBytes", "", "checkHyphenAt", "", "", "index", "", "checkHyphenAt$UuidKt__UuidKt", "formatBytesInto", "", "dst", "dstOffset", "count", "formatBytesInto$UuidKt__UuidKt", "toByteArray", "toByteArray$UuidKt__UuidKt", "toLong", "startIndex", "toLong$UuidKt__UuidKt", "kotlin-stdlib"}, k = 5, mv = {1, 9, 0}, xi = 49, xs = "kotlin/uuid/UuidKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
class UuidKt__UuidKt extends kotlin.uuid.UuidKt__UuidJVMKt {
    public UuidKt__UuidKt() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ void access$checkHyphenAt(java.lang.String r0, int r1) {
            checkHyphenAt$UuidKt__UuidKt(r0, r1)
            return
    }

    public static final /* synthetic */ void access$formatBytesInto(long r0, byte[] r2, int r3, int r4) {
            formatBytesInto$UuidKt__UuidKt(r0, r2, r3, r4)
            return
    }

    public static final /* synthetic */ void access$toByteArray(long r0, byte[] r2, int r3) {
            toByteArray$UuidKt__UuidKt(r0, r2, r3)
            return
    }

    public static final /* synthetic */ long access$toLong(byte[] r0, int r1) {
            long r0 = toLong$UuidKt__UuidKt(r0, r1)
            return r0
    }

    private static final void checkHyphenAt$UuidKt__UuidKt(java.lang.String r2, int r3) {
            char r0 = r2.charAt(r3)
            r1 = 45
            if (r0 != r1) goto L9
            return
        L9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected '-' (hyphen) at index 8, but was "
            r0.<init>(r1)
            char r2 = r2.charAt(r3)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    private static final void formatBytesInto$UuidKt__UuidKt(long r4, byte[] r6, int r7, int r8) {
            int r0 = r8 * 2
            int r7 = r7 + r0
            r0 = 0
        L4:
            if (r0 >= r8) goto L21
            r1 = 255(0xff, double:1.26E-321)
            long r1 = r1 & r4
            int r1 = (int) r1
            int[] r2 = kotlin.text.HexExtensionsKt.getBYTE_TO_LOWER_CASE_HEX_DIGITS()
            r1 = r2[r1]
            int r2 = r7 + (-1)
            byte r3 = (byte) r1
            r6[r2] = r3
            int r7 = r7 + (-2)
            r2 = 8
            int r1 = r1 >> r2
            byte r1 = (byte) r1
            r6[r7] = r1
            long r4 = r4 >> r2
            int r0 = r0 + 1
            goto L4
        L21:
            return
    }

    private static final void toByteArray$UuidKt__UuidKt(long r4, byte[] r6, int r7) {
            r0 = 0
        L1:
            r1 = 8
            if (r0 >= r1) goto L13
            int r2 = 7 - r0
            int r2 = r2 * r1
            int r1 = r7 + r0
            long r2 = r4 >>> r2
            int r2 = (int) r2
            byte r2 = (byte) r2
            r6[r1] = r2
            int r0 = r0 + 1
            goto L1
        L13:
            return
    }

    private static final long toLong$UuidKt__UuidKt(byte[] r7, int r8) {
            r0 = r7[r8]
            long r0 = (long) r0
            r2 = 255(0xff, double:1.26E-321)
            long r0 = r0 & r2
            r4 = 56
            long r0 = r0 << r4
            int r4 = r8 + 1
            r4 = r7[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 48
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r8 + 2
            r4 = r7[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 40
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r8 + 3
            r4 = r7[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 32
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r8 + 4
            r4 = r7[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 24
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r8 + 5
            r4 = r7[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 16
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r4 = r8 + 6
            r4 = r7[r4]
            long r4 = (long) r4
            long r4 = r4 & r2
            r6 = 8
            long r4 = r4 << r6
            long r0 = r0 | r4
            int r8 = r8 + 7
            r7 = r7[r8]
            long r7 = (long) r7
            long r7 = r7 & r2
            long r7 = r7 | r0
            return r7
    }

    public static final kotlin.uuid.Uuid uuidFromRandomBytes(byte[] r2) {
            java.lang.String r0 = "randomBytes"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            r0 = 6
            r1 = r2[r0]
            r1 = r1 & 15
            byte r1 = (byte) r1
            r2[r0] = r1
            r1 = r1 | 64
            byte r1 = (byte) r1
            r2[r0] = r1
            r0 = 8
            r1 = r2[r0]
            r1 = r1 & 63
            byte r1 = (byte) r1
            r2[r0] = r1
            r1 = r1 | 128(0x80, float:1.8E-43)
            byte r1 = (byte) r1
            r2[r0] = r1
            kotlin.uuid.Uuid$Companion r0 = kotlin.uuid.Uuid.Companion
            kotlin.uuid.Uuid r2 = r0.fromByteArray(r2)
            return r2
    }
}
