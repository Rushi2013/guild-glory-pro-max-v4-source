package kotlin.io.encoding;
/* compiled from: Base64.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0001\"\u0016\u0010\u0000\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0002\u0010\u0003\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\"\u0016\u0010\u0006\u001a\u00020\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0003\"\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"base64DecodeMap", "", "getBase64DecodeMap$annotations", "()V", "base64EncodeMap", "", "base64UrlDecodeMap", "getBase64UrlDecodeMap$annotations", "base64UrlEncodeMap", "isInMimeAlphabet", "", "symbol", "", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public final class Base64Kt {
    private static final int[] base64DecodeMap = null;
    private static final byte[] base64EncodeMap = null;
    private static final int[] base64UrlDecodeMap = null;
    private static final byte[] base64UrlEncodeMap = null;

    static {
            r0 = 64
            byte[] r1 = new byte[r0]
            r1 = {x012c: FILL_ARRAY_DATA  , data: [65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47} // fill-array
            kotlin.io.encoding.Base64Kt.base64EncodeMap = r1
            r1 = 256(0x100, float:3.59E-43)
            int[] r2 = new int[r1]
            r9 = r2
            r10 = 0
            r4 = -1
            r5 = 0
            r6 = 0
            r7 = 6
            r8 = 0
            r3 = r9
            kotlin.collections.ArraysKt.fill$default(r3, r4, r5, r6, r7, r8)
            r3 = 61
            r4 = -2
            r9[r3] = r4
            byte[] r5 = kotlin.io.encoding.Base64Kt.base64EncodeMap
            r6 = 0
            r7 = 0
            int r8 = r5.length
            r11 = 0
            r12 = r11
        L85:
            if (r12 >= r8) goto L96
            r13 = r5[r12]
            int r14 = r7 + 1
            r15 = r13
            r16 = 0
            r9[r15] = r7
            int r12 = r12 + 1
            r7 = r14
            goto L85
        L96:
            kotlin.io.encoding.Base64Kt.base64DecodeMap = r2
            byte[] r0 = new byte[r0]
            r0 = {x0150: FILL_ARRAY_DATA  , data: [65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95} // fill-array
            kotlin.io.encoding.Base64Kt.base64UrlEncodeMap = r0
            int[] r0 = new int[r1]
            r1 = r0
            r2 = 0
            r6 = -1
            r7 = 0
            r8 = 0
            r9 = 6
            r10 = 0
            r5 = r1
            kotlin.collections.ArraysKt.fill$default(r5, r6, r7, r8, r9, r10)
            r1[r3] = r4
            byte[] r3 = kotlin.io.encoding.Base64Kt.base64UrlEncodeMap
            r4 = 0
            r5 = 0
            int r6 = r3.length
        L116:
            if (r11 >= r6) goto L126
            r7 = r3[r11]
            int r8 = r5 + 1
            r9 = r7
            r10 = 0
            r1[r9] = r5
            int r11 = r11 + 1
            r5 = r8
            goto L116
        L126:
            kotlin.io.encoding.Base64Kt.base64UrlDecodeMap = r0
            return
    }

    public static final /* synthetic */ int[] access$getBase64DecodeMap$p() {
            int[] r0 = kotlin.io.encoding.Base64Kt.base64DecodeMap
            return r0
    }

    public static final /* synthetic */ byte[] access$getBase64EncodeMap$p() {
            byte[] r0 = kotlin.io.encoding.Base64Kt.base64EncodeMap
            return r0
    }

    public static final /* synthetic */ int[] access$getBase64UrlDecodeMap$p() {
            int[] r0 = kotlin.io.encoding.Base64Kt.base64UrlDecodeMap
            return r0
    }

    public static final /* synthetic */ byte[] access$getBase64UrlEncodeMap$p() {
            byte[] r0 = kotlin.io.encoding.Base64Kt.base64UrlEncodeMap
            return r0
    }

    private static /* synthetic */ void getBase64DecodeMap$annotations() {
            return
    }

    private static /* synthetic */ void getBase64UrlDecodeMap$annotations() {
            return
    }

    public static final boolean isInMimeAlphabet(int r4) {
            r0 = 1
            r1 = 0
            if (r4 < 0) goto Lb
            int[] r2 = kotlin.io.encoding.Base64Kt.base64DecodeMap
            int r2 = r2.length
            if (r4 >= r2) goto Lb
            r2 = r0
            goto Lc
        Lb:
            r2 = r1
        Lc:
            if (r2 == 0) goto L16
            int[] r2 = kotlin.io.encoding.Base64Kt.base64DecodeMap
            r2 = r2[r4]
            r3 = -1
            if (r2 == r3) goto L16
            goto L17
        L16:
            r0 = r1
        L17:
            return r0
    }
}
