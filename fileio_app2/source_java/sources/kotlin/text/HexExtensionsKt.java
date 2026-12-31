package kotlin.text;
/* compiled from: HexExtensions.kt */
@kotlin.Metadata(d1 = {"\u0000v\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\n\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a \u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u001a\u0010\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u000eH\u0002\u001a(\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0002\u001a@\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0000\u001a@\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0011H\u0000\u001a \u0010\u001f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u001a5\u0010 \u001a\u00020\u0011*\u00020\u000b2\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000bH\u0082\b\u001a\u001c\u0010'\u001a\u00020\u0011*\u00020\u000b2\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u0011H\u0002\u001a$\u0010(\u001a\u00020)*\u00020\u000b2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0011H\u0002\u001a<\u0010,\u001a\u00020)*\u00020\u000b2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020%2\u0006\u0010+\u001a\u00020\u0011H\u0002\u001a\u001c\u0010/\u001a\u00020)*\u00020\u000b2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u0011H\u0002\u001a\u0015\u00100\u001a\u00020\u0011*\u00020\u000b2\u0006\u0010!\u001a\u00020\u0011H\u0082\b\u001a,\u00101\u001a\u00020\u0011*\u0002022\u0006\u0010!\u001a\u00020\u00112\u0006\u00103\u001a\u00020\u00012\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0011H\u0002\u001a<\u00101\u001a\u00020\u0011*\u0002022\u0006\u0010!\u001a\u00020\u00112\u0006\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u00012\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0011H\u0002\u001a*\u00109\u001a\u00020:*\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010;\u001a\u00020<H\u0003\u001a\u0016\u00109\u001a\u00020:*\u00020\u000b2\b\b\u0002\u0010;\u001a\u00020<H\u0007\u001a*\u0010=\u001a\u000202*\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010;\u001a\u00020<H\u0003\u001a\u0016\u0010=\u001a\u000202*\u00020\u000b2\b\b\u0002\u0010;\u001a\u00020<H\u0007\u001a&\u0010>\u001a\u0004\u0018\u000102*\u00020\u000b2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010?\u001a\u00020@H\u0003\u001a&\u0010A\u001a\u0004\u0018\u000102*\u00020\u000b2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010?\u001a\u00020@H\u0003\u001a&\u0010B\u001a\u0004\u0018\u000102*\u00020\u000b2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010?\u001a\u00020@H\u0003\u001a$\u0010C\u001a\u000202*\u00020\u000b2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010?\u001a\u00020@H\u0003\u001a*\u0010D\u001a\u00020\u0011*\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010;\u001a\u00020<H\u0003\u001a\u0016\u0010D\u001a\u00020\u0011*\u00020\u000b2\b\b\u0002\u0010;\u001a\u00020<H\u0007\u001a,\u0010E\u001a\u00020\u0011*\u00020\u000b2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010;\u001a\u00020<2\u0006\u0010+\u001a\u00020\u0011H\u0003\u001a*\u0010F\u001a\u00020\u000e*\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010;\u001a\u00020<H\u0001\u001a\u0016\u0010F\u001a\u00020\u000e*\u00020\u000b2\b\b\u0002\u0010;\u001a\u00020<H\u0007\u001a,\u0010G\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010;\u001a\u00020<2\u0006\u0010+\u001a\u00020\u0011H\u0003\u001a*\u0010H\u001a\u00020I*\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010;\u001a\u00020<H\u0003\u001a\u0016\u0010H\u001a\u00020I*\u00020\u000b2\b\b\u0002\u0010;\u001a\u00020<H\u0007\u001a\u0015\u0010J\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010!\u001a\u00020\u0011H\u0082\b\u001a\u0014\u0010K\u001a\u00020:*\u00020\u000b2\u0006\u0010!\u001a\u00020\u0011H\u0002\u001a\u001c\u0010L\u001a\u00020\u0011*\u00020\u000b2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u0011H\u0002\u001a\u001c\u0010M\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u0011H\u0002\u001a\u0014\u0010N\u001a\u00020O*\u00020\u000b2\u0006\u0010!\u001a\u00020\u0011H\u0002\u001a,\u0010P\u001a\u00020)*\u00020\u000b2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010Q\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\u0011H\u0002\u001a,\u0010S\u001a\u00020)*\u00020\u000b2\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010-\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u000bH\u0002\u001a,\u0010T\u001a\u00020)*\u00020\u000b2\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010&\u001a\u00020\u000bH\u0002\u001a\u001c\u0010U\u001a\u00020\u0011*\u00020\u000b2\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0011H\u0002\u001a\u0016\u0010V\u001a\u00020\u000b*\u00020:2\b\b\u0002\u0010;\u001a\u00020<H\u0007\u001a*\u0010V\u001a\u00020\u000b*\u0002022\b\b\u0002\u0010*\u001a\u00020\u00112\b\b\u0002\u0010\"\u001a\u00020\u00112\b\b\u0002\u0010;\u001a\u00020<H\u0007\u001a\u0016\u0010V\u001a\u00020\u000b*\u0002022\b\b\u0002\u0010;\u001a\u00020<H\u0007\u001a\u0016\u0010V\u001a\u00020\u000b*\u00020\u00112\b\b\u0002\u0010;\u001a\u00020<H\u0007\u001a\u0016\u0010V\u001a\u00020\u000b*\u00020\u000e2\b\b\u0002\u0010;\u001a\u00020<H\u0007\u001a\u0016\u0010V\u001a\u00020\u000b*\u00020I2\b\b\u0002\u0010;\u001a\u00020<H\u0007\u001a$\u0010W\u001a\u00020\u000b*\u00020\u000e2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020\u0011H\u0003\u001a,\u0010\\\u001a\u00020\u000b*\u0002022\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010?\u001a\u00020@2\u0006\u00103\u001a\u00020\u0001H\u0003\u001a,\u0010]\u001a\u00020\u000b*\u0002022\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010?\u001a\u00020@2\u0006\u00103\u001a\u00020\u0001H\u0003\u001a,\u0010^\u001a\u00020\u000b*\u0002022\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010?\u001a\u00020@2\u0006\u00103\u001a\u00020\u0001H\u0003\u001a,\u0010_\u001a\u00020\u000b*\u0002022\u0006\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u00112\u0006\u0010?\u001a\u00020@2\u0006\u00103\u001a\u00020\u0001H\u0003\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006`"}, d2 = {"BYTE_TO_LOWER_CASE_HEX_DIGITS", "", "getBYTE_TO_LOWER_CASE_HEX_DIGITS$annotations", "()V", "getBYTE_TO_LOWER_CASE_HEX_DIGITS", "()[I", "BYTE_TO_UPPER_CASE_HEX_DIGITS", "HEX_DIGITS_TO_DECIMAL", "HEX_DIGITS_TO_LONG_DECIMAL", "", "LOWER_CASE_HEX_DIGITS", "", "UPPER_CASE_HEX_DIGITS", "charsPerSet", "", "charsPerElement", "elementsPerSet", "", "elementSeparatorLength", "checkFormatLength", "formatLength", "formattedStringLength", "numberOfBytes", "byteSeparatorLength", "bytePrefixLength", "byteSuffixLength", "bytesPerLine", "bytesPerGroup", "groupSeparatorLength", "parsedByteArrayMaxSize", "stringLength", "wholeElementsPerSet", "checkContainsAt", "index", "endIndex", "part", "ignoreCase", "", "partName", "checkNewLineAt", "checkNumberOfDigits", "", "startIndex", "typeHexLength", "checkPrefixSuffixNumberOfDigits", "prefix", "suffix", "checkZeroDigits", "decimalFromHexDigitAt", "formatByteAt", "", "byteToDigits", "destination", "", "destinationOffset", "bytePrefix", "byteSuffix", "hexToByte", "", "format", "Lkotlin/text/HexFormat;", "hexToByteArray", "hexToByteArrayNoLineAndGroupSeparator", "bytesFormat", "Lkotlin/text/HexFormat$BytesHexFormat;", "hexToByteArrayNoLineAndGroupSeparatorSlowPath", "hexToByteArrayShortByteSeparatorNoPrefixAndSuffix", "hexToByteArraySlowPath", "hexToInt", "hexToIntImpl", "hexToLong", "hexToLongImpl", "hexToShort", "", "longDecimalFromHexDigitAt", "parseByteAt", "parseInt", "parseLong", "throwInvalidDigitAt", "", "throwInvalidNumberOfDigits", "specifier", "expected", "throwInvalidPrefixSuffix", "throwNotContainedAt", "toCharArrayIfNotEmpty", "toHexString", "toHexStringImpl", "numberFormat", "Lkotlin/text/HexFormat$NumberHexFormat;", "digits", "bits", "toHexStringNoLineAndGroupSeparator", "toHexStringNoLineAndGroupSeparatorSlowPath", "toHexStringShortByteSeparatorNoPrefixAndSuffix", "toHexStringSlowPath", "kotlin-stdlib"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class HexExtensionsKt {
    private static final int[] BYTE_TO_LOWER_CASE_HEX_DIGITS = null;
    private static final int[] BYTE_TO_UPPER_CASE_HEX_DIGITS = null;
    private static final int[] HEX_DIGITS_TO_DECIMAL = null;
    private static final long[] HEX_DIGITS_TO_LONG_DECIMAL = null;
    private static final java.lang.String LOWER_CASE_HEX_DIGITS = "0123456789abcdef";
    private static final java.lang.String UPPER_CASE_HEX_DIGITS = "0123456789ABCDEF";

    static {
            r0 = 256(0x100, float:3.59E-43)
            int[] r1 = new int[r0]
            r2 = 0
            r3 = r2
        L6:
            java.lang.String r4 = "0123456789abcdef"
            if (r3 >= r0) goto L1e
            int r5 = r3 >> 4
            char r5 = r4.charAt(r5)
            int r5 = r5 << 8
            r6 = r3 & 15
            char r4 = r4.charAt(r6)
            r4 = r4 | r5
            r1[r3] = r4
            int r3 = r3 + 1
            goto L6
        L1e:
            kotlin.text.HexExtensionsKt.BYTE_TO_LOWER_CASE_HEX_DIGITS = r1
            int[] r1 = new int[r0]
            r3 = r2
        L23:
            java.lang.String r5 = "0123456789ABCDEF"
            if (r3 >= r0) goto L3b
            int r6 = r3 >> 4
            char r6 = r5.charAt(r6)
            int r6 = r6 << 8
            r7 = r3 & 15
            char r5 = r5.charAt(r7)
            r5 = r5 | r6
            r1[r3] = r5
            int r3 = r3 + 1
            goto L23
        L3b:
            kotlin.text.HexExtensionsKt.BYTE_TO_UPPER_CASE_HEX_DIGITS = r1
            int[] r1 = new int[r0]
            r3 = r2
        L40:
            if (r3 >= r0) goto L48
            r6 = -1
            r1[r3] = r6
            int r3 = r3 + 1
            goto L40
        L48:
            r3 = r4
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r6 = r2
            r7 = r6
        L4d:
            int r8 = r3.length()
            if (r6 >= r8) goto L5f
            char r8 = r3.charAt(r6)
            int r9 = r7 + 1
            r1[r8] = r7
            int r6 = r6 + 1
            r7 = r9
            goto L4d
        L5f:
            r3 = r5
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r6 = r2
            r7 = r6
        L64:
            int r8 = r3.length()
            if (r6 >= r8) goto L76
            char r8 = r3.charAt(r6)
            int r9 = r7 + 1
            r1[r8] = r7
            int r6 = r6 + 1
            r7 = r9
            goto L64
        L76:
            kotlin.text.HexExtensionsKt.HEX_DIGITS_TO_DECIMAL = r1
            long[] r1 = new long[r0]
            r3 = r2
        L7b:
            if (r3 >= r0) goto L84
            r6 = -1
            r1[r3] = r6
            int r3 = r3 + 1
            goto L7b
        L84:
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r0 = r2
            r3 = r0
        L88:
            int r6 = r4.length()
            if (r0 >= r6) goto L9b
            char r6 = r4.charAt(r0)
            int r7 = r3 + 1
            long r8 = (long) r3
            r1[r6] = r8
            int r0 = r0 + 1
            r3 = r7
            goto L88
        L9b:
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r0 = r2
        L9e:
            int r3 = r5.length()
            if (r2 >= r3) goto Lb1
            char r3 = r5.charAt(r2)
            int r4 = r0 + 1
            long r6 = (long) r0
            r1[r3] = r6
            int r2 = r2 + 1
            r0 = r4
            goto L9e
        Lb1:
            kotlin.text.HexExtensionsKt.HEX_DIGITS_TO_LONG_DECIMAL = r1
            return
    }

    private static final long charsPerSet(long r4, int r6, int r7) {
            if (r6 <= 0) goto Lb
            long r0 = (long) r6
            long r4 = r4 * r0
            long r6 = (long) r7
            r2 = 1
            long r0 = r0 - r2
            long r6 = r6 * r0
            long r4 = r4 + r6
            return r4
        Lb:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Failed requirement."
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    private static final int checkContainsAt(java.lang.String r4, int r5, int r6, java.lang.String r7, boolean r8, java.lang.String r9) {
            r0 = r7
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r1 = r0.length()
            if (r1 != 0) goto La
            return r5
        La:
            int r0 = r0.length()
            r1 = 0
        Lf:
            if (r1 >= r0) goto L27
            char r2 = r7.charAt(r1)
            int r3 = r5 + r1
            char r3 = r4.charAt(r3)
            boolean r2 = kotlin.text.CharsKt.equals(r2, r3, r8)
            if (r2 != 0) goto L24
            throwNotContainedAt(r4, r5, r6, r7, r9)
        L24:
            int r1 = r1 + 1
            goto Lf
        L27:
            int r4 = r7.length()
            int r5 = r5 + r4
            return r5
    }

    private static final int checkFormatLength(long r3) {
            r0 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 > 0) goto Lf
            r0 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto Lf
            int r3 = (int) r3
            return r3
        Lf:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "The resulting string length is too big: "
            r1.<init>(r2)
            long r3 = kotlin.ULong.m6797constructorimpl(r3)
            java.lang.String r3 = kotlin.ULong.m6843toStringimpl(r3)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    private static final int checkNewLineAt(java.lang.String r3, int r4, int r5) {
            char r0 = r3.charAt(r4)
            r1 = 13
            r2 = 10
            if (r0 != r1) goto L17
            int r0 = r4 + 1
            if (r0 >= r5) goto L1f
            char r3 = r3.charAt(r0)
            if (r3 != r2) goto L1f
            int r0 = r4 + 2
            goto L1f
        L17:
            char r5 = r3.charAt(r4)
            if (r5 != r2) goto L20
            int r0 = r4 + 1
        L1f:
            return r0
        L20:
            java.lang.NumberFormatException r5 = new java.lang.NumberFormatException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected a new line at index "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r4)
            java.lang.String r1 = ", but was "
            java.lang.StringBuilder r0 = r0.append(r1)
            char r3 = r3.charAt(r4)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            r5.<init>(r3)
            throw r5
    }

    private static final void checkNumberOfDigits(java.lang.String r2, int r3, int r4, int r5) {
            int r0 = r4 - r3
            r1 = 1
            if (r0 >= r1) goto Lb
            java.lang.String r5 = "at least"
            throwInvalidNumberOfDigits(r2, r3, r4, r5, r1)
            goto L12
        Lb:
            if (r0 <= r5) goto L12
            int r0 = r0 + r3
            int r0 = r0 - r5
            checkZeroDigits(r2, r3, r0)
        L12:
            return
    }

    private static final void checkPrefixSuffixNumberOfDigits(java.lang.String r5, int r6, int r7, java.lang.String r8, java.lang.String r9, boolean r10, int r11) {
            int r0 = r7 - r6
            int r1 = r8.length()
            int r0 = r0 - r1
            int r1 = r9.length()
            if (r0 > r1) goto L10
            throwInvalidPrefixSuffix(r5, r6, r7, r8, r9)
        L10:
            r0 = r8
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r1 = r0.length()
            r2 = 0
            if (r1 != 0) goto L1b
            goto L3f
        L1b:
            int r0 = r0.length()
            r1 = r2
        L20:
            if (r1 >= r0) goto L3a
            char r3 = r8.charAt(r1)
            int r4 = r6 + r1
            char r4 = r5.charAt(r4)
            boolean r3 = kotlin.text.CharsKt.equals(r3, r4, r10)
            if (r3 != 0) goto L37
            java.lang.String r3 = "prefix"
            throwNotContainedAt(r5, r6, r7, r8, r3)
        L37:
            int r1 = r1 + 1
            goto L20
        L3a:
            int r8 = r8.length()
            int r6 = r6 + r8
        L3f:
            int r8 = r9.length()
            int r8 = r7 - r8
            r0 = r9
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r1 = r0.length()
            if (r1 != 0) goto L4f
            goto L70
        L4f:
            int r0 = r0.length()
        L53:
            if (r2 >= r0) goto L6d
            char r1 = r9.charAt(r2)
            int r3 = r8 + r2
            char r3 = r5.charAt(r3)
            boolean r1 = kotlin.text.CharsKt.equals(r1, r3, r10)
            if (r1 != 0) goto L6a
            java.lang.String r1 = "suffix"
            throwNotContainedAt(r5, r8, r7, r9, r1)
        L6a:
            int r2 = r2 + 1
            goto L53
        L6d:
            r9.length()
        L70:
            checkNumberOfDigits(r5, r6, r8, r11)
            return
    }

    private static final void checkZeroDigits(java.lang.String r2, int r3, int r4) {
        L0:
            if (r3 >= r4) goto L36
            char r0 = r2.charAt(r3)
            r1 = 48
            if (r0 != r1) goto Ld
            int r3 = r3 + 1
            goto L0
        Ld:
            java.lang.NumberFormatException r4 = new java.lang.NumberFormatException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected the hexadecimal digit '0' at index "
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r3)
            java.lang.String r1 = ", but was '"
            java.lang.StringBuilder r0 = r0.append(r1)
            char r2 = r2.charAt(r3)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r3 = "'.\nThe result won't fit the type being parsed."
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.String r2 = r2.toString()
            r4.<init>(r2)
            throw r4
        L36:
            return
    }

    private static final int decimalFromHexDigitAt(java.lang.String r2, int r3) {
            char r0 = r2.charAt(r3)
            int r1 = r0 >>> 8
            if (r1 != 0) goto Lf
            int[] r1 = kotlin.text.HexExtensionsKt.HEX_DIGITS_TO_DECIMAL
            r0 = r1[r0]
            if (r0 < 0) goto Lf
            return r0
        Lf:
            throwInvalidDigitAt(r2, r3)
            kotlin.KotlinNothingValueException r2 = new kotlin.KotlinNothingValueException
            r2.<init>()
            throw r2
    }

    private static final int formatByteAt(byte[] r0, int r1, java.lang.String r2, java.lang.String r3, int[] r4, char[] r5, int r6) {
            int r2 = toCharArrayIfNotEmpty(r2, r5, r6)
            int r0 = formatByteAt(r0, r1, r4, r5, r2)
            int r0 = toCharArrayIfNotEmpty(r3, r5, r0)
            return r0
    }

    private static final int formatByteAt(byte[] r0, int r1, int[] r2, char[] r3, int r4) {
            r0 = r0[r1]
            r0 = r0 & 255(0xff, float:3.57E-43)
            r0 = r2[r0]
            int r1 = r0 >> 8
            char r1 = (char) r1
            r3[r4] = r1
            int r1 = r4 + 1
            r0 = r0 & 255(0xff, float:3.57E-43)
            char r0 = (char) r0
            r3[r1] = r0
            int r4 = r4 + 2
            return r4
    }

    private static final int formattedStringLength(int r4, int r5, int r6, int r7) {
            if (r4 <= 0) goto L12
            r0 = 2
            long r2 = (long) r6
            long r2 = r2 + r0
            long r6 = (long) r7
            long r2 = r2 + r6
            long r5 = (long) r5
            long r2 = r2 + r5
            long r0 = (long) r4
            long r0 = r0 * r2
            long r0 = r0 - r5
            int r4 = checkFormatLength(r0)
            return r4
        L12:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Failed requirement."
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    public static final int formattedStringLength(int r5, int r6, int r7, int r8, int r9, int r10, int r11) {
            if (r5 <= 0) goto L2d
            int r0 = r5 + (-1)
            int r1 = r0 / r6
            int r2 = r6 + (-1)
            int r2 = r2 / r7
            int r3 = r5 % r6
            if (r3 != 0) goto Le
            goto Lf
        Le:
            r6 = r3
        Lf:
            int r6 = r6 + (-1)
            int r6 = r6 / r7
            int r2 = r2 * r1
            int r2 = r2 + r6
            int r0 = r0 - r1
            int r0 = r0 - r2
            long r6 = (long) r1
            long r1 = (long) r2
            long r3 = (long) r8
            long r1 = r1 * r3
            long r6 = r6 + r1
            long r0 = (long) r0
            long r8 = (long) r9
            long r0 = r0 * r8
            long r6 = r6 + r0
            long r8 = (long) r5
            long r0 = (long) r10
            r2 = 2
            long r0 = r0 + r2
            long r10 = (long) r11
            long r0 = r0 + r10
            long r8 = r8 * r0
            long r6 = r6 + r8
            int r5 = checkFormatLength(r6)
            return r5
        L2d:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Failed requirement."
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
    }

    public static final int[] getBYTE_TO_LOWER_CASE_HEX_DIGITS() {
            int[] r0 = kotlin.text.HexExtensionsKt.BYTE_TO_LOWER_CASE_HEX_DIGITS
            return r0
    }

    public static /* synthetic */ void getBYTE_TO_LOWER_CASE_HEX_DIGITS$annotations() {
            return
    }

    private static final byte hexToByte(java.lang.String r1, int r2, int r3, kotlin.text.HexFormat r4) {
            r0 = 2
            int r1 = hexToIntImpl(r1, r2, r3, r4, r0)
            byte r1 = (byte) r1
            return r1
    }

    public static final byte hexToByte(java.lang.String r2, kotlin.text.HexFormat r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "format"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 0
            int r1 = r2.length()
            byte r2 = hexToByte(r2, r0, r1, r3)
            return r2
    }

    static /* synthetic */ byte hexToByte$default(java.lang.String r0, int r1, int r2, kotlin.text.HexFormat r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r1 = 0
        L5:
            r5 = r4 & 2
            if (r5 == 0) goto Ld
            int r2 = r0.length()
        Ld:
            r4 = r4 & 4
            if (r4 == 0) goto L17
            kotlin.text.HexFormat$Companion r3 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r3 = r3.getDefault()
        L17:
            byte r0 = hexToByte(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ byte hexToByte$default(java.lang.String r0, kotlin.text.HexFormat r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            kotlin.text.HexFormat$Companion r1 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r1 = r1.getDefault()
        La:
            byte r0 = hexToByte(r0, r1)
            return r0
    }

    private static final byte[] hexToByteArray(java.lang.String r2, int r3, int r4, kotlin.text.HexFormat r5) {
            kotlin.collections.AbstractList$Companion r0 = kotlin.collections.AbstractList.Companion
            int r1 = r2.length()
            r0.checkBoundsIndexes$kotlin_stdlib(r3, r4, r1)
            if (r3 != r4) goto Lf
            r2 = 0
            byte[] r2 = new byte[r2]
            return r2
        Lf:
            kotlin.text.HexFormat$BytesHexFormat r5 = r5.getBytes()
            boolean r0 = r5.getNoLineAndGroupSeparator$kotlin_stdlib()
            if (r0 == 0) goto L20
            byte[] r0 = hexToByteArrayNoLineAndGroupSeparator(r2, r3, r4, r5)
            if (r0 == 0) goto L20
            return r0
        L20:
            byte[] r2 = hexToByteArraySlowPath(r2, r3, r4, r5)
            return r2
    }

    public static final byte[] hexToByteArray(java.lang.String r2, kotlin.text.HexFormat r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "format"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 0
            int r1 = r2.length()
            byte[] r2 = hexToByteArray(r2, r0, r1, r3)
            return r2
    }

    static /* synthetic */ byte[] hexToByteArray$default(java.lang.String r0, int r1, int r2, kotlin.text.HexFormat r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r1 = 0
        L5:
            r5 = r4 & 2
            if (r5 == 0) goto Ld
            int r2 = r0.length()
        Ld:
            r4 = r4 & 4
            if (r4 == 0) goto L17
            kotlin.text.HexFormat$Companion r3 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r3 = r3.getDefault()
        L17:
            byte[] r0 = hexToByteArray(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ byte[] hexToByteArray$default(java.lang.String r0, kotlin.text.HexFormat r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            kotlin.text.HexFormat$Companion r1 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r1 = r1.getDefault()
        La:
            byte[] r0 = hexToByteArray(r0, r1)
            return r0
    }

    private static final byte[] hexToByteArrayNoLineAndGroupSeparator(java.lang.String r1, int r2, int r3, kotlin.text.HexFormat.BytesHexFormat r4) {
            boolean r0 = r4.getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib()
            if (r0 == 0) goto Lb
            byte[] r1 = hexToByteArrayShortByteSeparatorNoPrefixAndSuffix(r1, r2, r3, r4)
            return r1
        Lb:
            byte[] r1 = hexToByteArrayNoLineAndGroupSeparatorSlowPath(r1, r2, r3, r4)
            return r1
    }

    private static final byte[] hexToByteArrayNoLineAndGroupSeparatorSlowPath(java.lang.String r12, int r13, int r14, kotlin.text.HexFormat.BytesHexFormat r15) {
            java.lang.String r0 = r15.getBytePrefix()
            java.lang.String r1 = r15.getByteSuffix()
            java.lang.String r2 = r15.getByteSeparator()
            int r3 = r2.length()
            int r4 = r0.length()
            long r4 = (long) r4
            r6 = 2
            long r4 = r4 + r6
            int r6 = r1.length()
            long r6 = (long) r6
            long r4 = r4 + r6
            long r6 = (long) r3
            long r4 = r4 + r6
            int r3 = r14 - r13
            long r8 = (long) r3
            long r10 = r8 + r6
            long r10 = r10 / r4
            int r3 = (int) r10
            long r10 = (long) r3
            long r10 = r10 * r4
            long r10 = r10 - r6
            int r4 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r4 == 0) goto L30
            r12 = 0
            return r12
        L30:
            boolean r15 = r15.getIgnoreCase$kotlin_stdlib()
            byte[] r4 = new byte[r3]
            r5 = r0
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            int r6 = r5.length()
            r7 = 0
            if (r6 != 0) goto L41
            goto L65
        L41:
            int r5 = r5.length()
            r6 = r7
        L46:
            if (r6 >= r5) goto L60
            char r8 = r0.charAt(r6)
            int r9 = r13 + r6
            char r9 = r12.charAt(r9)
            boolean r8 = kotlin.text.CharsKt.equals(r8, r9, r15)
            if (r8 != 0) goto L5d
            java.lang.String r8 = "byte prefix"
            throwNotContainedAt(r12, r13, r14, r0, r8)
        L5d:
            int r6 = r6 + 1
            goto L46
        L60:
            int r5 = r0.length()
            int r13 = r13 + r5
        L65:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.StringBuilder r5 = r5.append(r1)
            java.lang.StringBuilder r2 = r5.append(r2)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            int r3 = r3 + (-1)
            r2 = r7
        L7d:
            if (r2 >= r3) goto Lb8
            byte r5 = parseByteAt(r12, r13)
            r4[r2] = r5
            int r13 = r13 + 2
            r5 = r0
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            int r6 = r5.length()
            if (r6 != 0) goto L91
            goto Lb5
        L91:
            int r5 = r5.length()
            r6 = r7
        L96:
            if (r6 >= r5) goto Lb0
            char r8 = r0.charAt(r6)
            int r9 = r13 + r6
            char r9 = r12.charAt(r9)
            boolean r8 = kotlin.text.CharsKt.equals(r8, r9, r15)
            if (r8 != 0) goto Lad
            java.lang.String r8 = "byte suffix + byte separator + byte prefix"
            throwNotContainedAt(r12, r13, r14, r0, r8)
        Lad:
            int r6 = r6 + 1
            goto L96
        Lb0:
            int r5 = r0.length()
            int r13 = r13 + r5
        Lb5:
            int r2 = r2 + 1
            goto L7d
        Lb8:
            byte r0 = parseByteAt(r12, r13)
            r4[r3] = r0
            int r13 = r13 + 2
            r0 = r1
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            int r2 = r0.length()
            if (r2 != 0) goto Lca
            goto Leb
        Lca:
            int r0 = r0.length()
        Lce:
            if (r7 >= r0) goto Le8
            char r2 = r1.charAt(r7)
            int r3 = r13 + r7
            char r3 = r12.charAt(r3)
            boolean r2 = kotlin.text.CharsKt.equals(r2, r3, r15)
            if (r2 != 0) goto Le5
            java.lang.String r2 = "byte suffix"
            throwNotContainedAt(r12, r13, r14, r1, r2)
        Le5:
            int r7 = r7 + 1
            goto Lce
        Le8:
            r1.length()
        Leb:
            return r4
    }

    private static final byte[] hexToByteArrayShortByteSeparatorNoPrefixAndSuffix(java.lang.String r11, int r12, int r13, kotlin.text.HexFormat.BytesHexFormat r14) {
            java.lang.String r0 = r14.getByteSeparator()
            int r0 = r0.length()
            r1 = 1
            if (r0 > r1) goto L8a
            int r12 = r13 - r12
            r2 = 0
            r3 = 2
            r4 = 0
            if (r0 != 0) goto L28
            r13 = r12 & 1
            if (r13 == 0) goto L17
            return r2
        L17:
            int r12 = r12 >> r1
            byte[] r13 = new byte[r12]
            r14 = r4
        L1b:
            if (r4 >= r12) goto L27
            byte r0 = parseByteAt(r11, r14)
            r13[r4] = r0
            int r14 = r14 + r3
            int r4 = r4 + 1
            goto L1b
        L27:
            return r13
        L28:
            int r0 = r12 % 3
            if (r0 == r3) goto L2d
            return r2
        L2d:
            int r12 = r12 / 3
            int r12 = r12 + r1
            byte[] r0 = new byte[r12]
            java.lang.String r2 = r14.getByteSeparator()
            char r2 = r2.charAt(r4)
            byte r5 = parseByteAt(r11, r4)
            r0[r4] = r5
        L40:
            if (r1 >= r12) goto L89
            char r5 = r11.charAt(r3)
            if (r5 == r2) goto L7c
            java.lang.String r5 = r14.getByteSeparator()
            boolean r6 = r14.getIgnoreCase$kotlin_stdlib()
            r7 = r5
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            int r8 = r7.length()
            if (r8 != 0) goto L5a
            goto L7c
        L5a:
            int r7 = r7.length()
            r8 = r4
        L5f:
            if (r8 >= r7) goto L79
            char r9 = r5.charAt(r8)
            int r10 = r3 + r8
            char r10 = r11.charAt(r10)
            boolean r9 = kotlin.text.CharsKt.equals(r9, r10, r6)
            if (r9 != 0) goto L76
            java.lang.String r9 = "byte separator"
            throwNotContainedAt(r11, r3, r13, r5, r9)
        L76:
            int r8 = r8 + 1
            goto L5f
        L79:
            r5.length()
        L7c:
            int r5 = r3 + 1
            byte r5 = parseByteAt(r11, r5)
            r0[r1] = r5
            int r3 = r3 + 3
            int r1 = r1 + 1
            goto L40
        L89:
            return r0
        L8a:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.String r12 = "Failed requirement."
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
    }

    private static final byte[] hexToByteArraySlowPath(java.lang.String r18, int r19, int r20, kotlin.text.HexFormat.BytesHexFormat r21) {
            r0 = r18
            r1 = r20
            int r9 = r21.getBytesPerLine()
            int r10 = r21.getBytesPerGroup()
            java.lang.String r11 = r21.getBytePrefix()
            java.lang.String r12 = r21.getByteSuffix()
            java.lang.String r13 = r21.getByteSeparator()
            java.lang.String r14 = r21.getGroupSeparator()
            boolean r15 = r21.getIgnoreCase$kotlin_stdlib()
            int r2 = r1 - r19
            int r5 = r14.length()
            int r6 = r13.length()
            int r7 = r11.length()
            int r8 = r12.length()
            r3 = r9
            r4 = r10
            int r2 = parsedByteArrayMaxSize(r2, r3, r4, r5, r6, r7, r8)
            byte[] r3 = new byte[r2]
            r5 = r19
            r6 = 0
            r7 = 0
            r8 = 0
        L3f:
            if (r5 >= r1) goto L165
            if (r7 != r9) goto L4b
            int r5 = checkNewLineAt(r0, r5, r1)
            r7 = 0
        L48:
            r8 = 0
            goto Ld1
        L4b:
            if (r8 != r10) goto L8a
            r8 = r14
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8
            int r16 = r8.length()
            if (r16 != 0) goto L59
            r16 = r7
            goto L87
        L59:
            int r8 = r8.length()
            r4 = 0
        L5e:
            if (r4 >= r8) goto L80
            r16 = r7
            char r7 = r14.charAt(r4)
            r19 = r8
            int r8 = r5 + r4
            char r8 = r0.charAt(r8)
            boolean r7 = kotlin.text.CharsKt.equals(r7, r8, r15)
            if (r7 != 0) goto L79
            java.lang.String r7 = "group separator"
            throwNotContainedAt(r0, r5, r1, r14, r7)
        L79:
            int r4 = r4 + 1
            r8 = r19
            r7 = r16
            goto L5e
        L80:
            r16 = r7
            int r4 = r14.length()
            int r5 = r5 + r4
        L87:
            r7 = r16
            goto L48
        L8a:
            r16 = r7
            if (r8 == 0) goto Lcd
            r4 = r13
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            int r7 = r4.length()
            if (r7 != 0) goto L9a
            r17 = r8
            goto Lc8
        L9a:
            int r4 = r4.length()
            r7 = 0
        L9f:
            if (r7 >= r4) goto Lc1
            r19 = r4
            char r4 = r13.charAt(r7)
            r17 = r8
            int r8 = r5 + r7
            char r8 = r0.charAt(r8)
            boolean r4 = kotlin.text.CharsKt.equals(r4, r8, r15)
            if (r4 != 0) goto Lba
            java.lang.String r4 = "byte separator"
            throwNotContainedAt(r0, r5, r1, r13, r4)
        Lba:
            int r7 = r7 + 1
            r4 = r19
            r8 = r17
            goto L9f
        Lc1:
            r17 = r8
            int r4 = r13.length()
            int r5 = r5 + r4
        Lc8:
            r7 = r16
            r8 = r17
            goto Ld1
        Lcd:
            r17 = r8
            r7 = r16
        Ld1:
            int r7 = r7 + 1
            int r8 = r8 + 1
            r4 = r11
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            int r16 = r4.length()
            if (r16 != 0) goto Le3
            r19 = r7
            r17 = r8
            goto L113
        Le3:
            int r4 = r4.length()
            r19 = r7
            r7 = 0
        Lea:
            if (r7 >= r4) goto L10c
            r16 = r4
            char r4 = r11.charAt(r7)
            r17 = r8
            int r8 = r5 + r7
            char r8 = r0.charAt(r8)
            boolean r4 = kotlin.text.CharsKt.equals(r4, r8, r15)
            if (r4 != 0) goto L105
            java.lang.String r4 = "byte prefix"
            throwNotContainedAt(r0, r5, r1, r11, r4)
        L105:
            int r7 = r7 + 1
            r4 = r16
            r8 = r17
            goto Lea
        L10c:
            r17 = r8
            int r4 = r11.length()
            int r5 = r5 + r4
        L113:
            int r4 = r1 + (-2)
            if (r4 >= r5) goto L11d
            java.lang.String r4 = "exactly"
            r7 = 2
            throwInvalidNumberOfDigits(r0, r5, r1, r4, r7)
        L11d:
            int r4 = r6 + 1
            byte r7 = parseByteAt(r0, r5)
            r3[r6] = r7
            int r5 = r5 + 2
            r6 = r12
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            int r7 = r6.length()
            if (r7 != 0) goto L133
            r16 = r4
            goto L15d
        L133:
            int r6 = r6.length()
            r7 = 0
        L138:
            if (r7 >= r6) goto L156
            char r8 = r12.charAt(r7)
            r16 = r4
            int r4 = r5 + r7
            char r4 = r0.charAt(r4)
            boolean r4 = kotlin.text.CharsKt.equals(r8, r4, r15)
            if (r4 != 0) goto L151
            java.lang.String r4 = "byte suffix"
            throwNotContainedAt(r0, r5, r1, r12, r4)
        L151:
            int r7 = r7 + 1
            r4 = r16
            goto L138
        L156:
            r16 = r4
            int r4 = r12.length()
            int r5 = r5 + r4
        L15d:
            r7 = r19
            r6 = r16
            r8 = r17
            goto L3f
        L165:
            if (r6 != r2) goto L168
            goto L171
        L168:
            byte[] r3 = java.util.Arrays.copyOf(r3, r6)
            java.lang.String r0 = "copyOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        L171:
            return r3
    }

    private static final int hexToInt(java.lang.String r1, int r2, int r3, kotlin.text.HexFormat r4) {
            r0 = 8
            int r1 = hexToIntImpl(r1, r2, r3, r4, r0)
            return r1
    }

    public static final int hexToInt(java.lang.String r2, kotlin.text.HexFormat r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "format"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 0
            int r1 = r2.length()
            int r2 = hexToInt(r2, r0, r1, r3)
            return r2
    }

    static /* synthetic */ int hexToInt$default(java.lang.String r0, int r1, int r2, kotlin.text.HexFormat r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r1 = 0
        L5:
            r5 = r4 & 2
            if (r5 == 0) goto Ld
            int r2 = r0.length()
        Ld:
            r4 = r4 & 4
            if (r4 == 0) goto L17
            kotlin.text.HexFormat$Companion r3 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r3 = r3.getDefault()
        L17:
            int r0 = hexToInt(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ int hexToInt$default(java.lang.String r0, kotlin.text.HexFormat r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            kotlin.text.HexFormat$Companion r1 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r1 = r1.getDefault()
        La:
            int r0 = hexToInt(r0, r1)
            return r0
    }

    private static final int hexToIntImpl(java.lang.String r9, int r10, int r11, kotlin.text.HexFormat r12, int r13) {
            kotlin.collections.AbstractList$Companion r0 = kotlin.collections.AbstractList.Companion
            int r1 = r9.length()
            r0.checkBoundsIndexes$kotlin_stdlib(r10, r11, r1)
            kotlin.text.HexFormat$NumberHexFormat r12 = r12.getNumber()
            boolean r0 = r12.isDigitsOnly$kotlin_stdlib()
            if (r0 == 0) goto L1b
            checkNumberOfDigits(r9, r10, r11, r13)
            int r9 = parseInt(r9, r10, r11)
            return r9
        L1b:
            java.lang.String r7 = r12.getPrefix()
            java.lang.String r8 = r12.getSuffix()
            boolean r5 = r12.getIgnoreCase$kotlin_stdlib()
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r7
            r4 = r8
            r6 = r13
            checkPrefixSuffixNumberOfDigits(r0, r1, r2, r3, r4, r5, r6)
            int r12 = r7.length()
            int r10 = r10 + r12
            int r12 = r8.length()
            int r11 = r11 - r12
            int r9 = parseInt(r9, r10, r11)
            return r9
    }

    public static final long hexToLong(java.lang.String r1, int r2, int r3, kotlin.text.HexFormat r4) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "format"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 16
            long r1 = hexToLongImpl(r1, r2, r3, r4, r0)
            return r1
    }

    public static final long hexToLong(java.lang.String r2, kotlin.text.HexFormat r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "format"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 0
            int r1 = r2.length()
            long r2 = hexToLong(r2, r0, r1, r3)
            return r2
    }

    public static /* synthetic */ long hexToLong$default(java.lang.String r0, int r1, int r2, kotlin.text.HexFormat r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r1 = 0
        L5:
            r5 = r4 & 2
            if (r5 == 0) goto Ld
            int r2 = r0.length()
        Ld:
            r4 = r4 & 4
            if (r4 == 0) goto L17
            kotlin.text.HexFormat$Companion r3 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r3 = r3.getDefault()
        L17:
            long r0 = hexToLong(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ long hexToLong$default(java.lang.String r0, kotlin.text.HexFormat r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            kotlin.text.HexFormat$Companion r1 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r1 = r1.getDefault()
        La:
            long r0 = hexToLong(r0, r1)
            return r0
    }

    private static final long hexToLongImpl(java.lang.String r9, int r10, int r11, kotlin.text.HexFormat r12, int r13) {
            kotlin.collections.AbstractList$Companion r0 = kotlin.collections.AbstractList.Companion
            int r1 = r9.length()
            r0.checkBoundsIndexes$kotlin_stdlib(r10, r11, r1)
            kotlin.text.HexFormat$NumberHexFormat r12 = r12.getNumber()
            boolean r0 = r12.isDigitsOnly$kotlin_stdlib()
            if (r0 == 0) goto L1b
            checkNumberOfDigits(r9, r10, r11, r13)
            long r9 = parseLong(r9, r10, r11)
            return r9
        L1b:
            java.lang.String r7 = r12.getPrefix()
            java.lang.String r8 = r12.getSuffix()
            boolean r5 = r12.getIgnoreCase$kotlin_stdlib()
            r0 = r9
            r1 = r10
            r2 = r11
            r3 = r7
            r4 = r8
            r6 = r13
            checkPrefixSuffixNumberOfDigits(r0, r1, r2, r3, r4, r5, r6)
            int r12 = r7.length()
            int r10 = r10 + r12
            int r12 = r8.length()
            int r11 = r11 - r12
            long r9 = parseLong(r9, r10, r11)
            return r9
    }

    private static final short hexToShort(java.lang.String r1, int r2, int r3, kotlin.text.HexFormat r4) {
            r0 = 4
            int r1 = hexToIntImpl(r1, r2, r3, r4, r0)
            short r1 = (short) r1
            return r1
    }

    public static final short hexToShort(java.lang.String r2, kotlin.text.HexFormat r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "format"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 0
            int r1 = r2.length()
            short r2 = hexToShort(r2, r0, r1, r3)
            return r2
    }

    static /* synthetic */ short hexToShort$default(java.lang.String r0, int r1, int r2, kotlin.text.HexFormat r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r1 = 0
        L5:
            r5 = r4 & 2
            if (r5 == 0) goto Ld
            int r2 = r0.length()
        Ld:
            r4 = r4 & 4
            if (r4 == 0) goto L17
            kotlin.text.HexFormat$Companion r3 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r3 = r3.getDefault()
        L17:
            short r0 = hexToShort(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ short hexToShort$default(java.lang.String r0, kotlin.text.HexFormat r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            kotlin.text.HexFormat$Companion r1 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r1 = r1.getDefault()
        La:
            short r0 = hexToShort(r0, r1)
            return r0
    }

    private static final long longDecimalFromHexDigitAt(java.lang.String r4, int r5) {
            char r0 = r4.charAt(r5)
            int r1 = r0 >>> 8
            if (r1 != 0) goto L13
            long[] r1 = kotlin.text.HexExtensionsKt.HEX_DIGITS_TO_LONG_DECIMAL
            r0 = r1[r0]
            r2 = 0
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 < 0) goto L13
            return r0
        L13:
            throwInvalidDigitAt(r4, r5)
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
    }

    private static final byte parseByteAt(java.lang.String r4, int r5) {
            char r0 = r4.charAt(r5)
            int r1 = r0 >>> 8
            if (r1 != 0) goto L2a
            int[] r1 = kotlin.text.HexExtensionsKt.HEX_DIGITS_TO_DECIMAL
            r0 = r1[r0]
            if (r0 < 0) goto L2a
            int r5 = r5 + 1
            char r2 = r4.charAt(r5)
            int r3 = r2 >>> 8
            if (r3 != 0) goto L21
            r1 = r1[r2]
            if (r1 < 0) goto L21
            int r4 = r0 << 4
            r4 = r4 | r1
            byte r4 = (byte) r4
            return r4
        L21:
            throwInvalidDigitAt(r4, r5)
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        L2a:
            throwInvalidDigitAt(r4, r5)
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
    }

    private static final int parseInt(java.lang.String r3, int r4, int r5) {
            r0 = 0
        L1:
            if (r4 >= r5) goto L20
            int r0 = r0 << 4
            char r1 = r3.charAt(r4)
            int r2 = r1 >>> 8
            if (r2 != 0) goto L17
            int[] r2 = kotlin.text.HexExtensionsKt.HEX_DIGITS_TO_DECIMAL
            r1 = r2[r1]
            if (r1 < 0) goto L17
            r0 = r0 | r1
            int r4 = r4 + 1
            goto L1
        L17:
            throwInvalidDigitAt(r3, r4)
            kotlin.KotlinNothingValueException r3 = new kotlin.KotlinNothingValueException
            r3.<init>()
            throw r3
        L20:
            return r0
    }

    private static final long parseLong(java.lang.String r7, int r8, int r9) {
            r0 = 0
            r2 = r0
        L3:
            if (r8 >= r9) goto L24
            r4 = 4
            long r2 = r2 << r4
            char r4 = r7.charAt(r8)
            int r5 = r4 >>> 8
            if (r5 != 0) goto L1b
            long[] r5 = kotlin.text.HexExtensionsKt.HEX_DIGITS_TO_LONG_DECIMAL
            r4 = r5[r4]
            int r6 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r6 < 0) goto L1b
            long r2 = r2 | r4
            int r8 = r8 + 1
            goto L3
        L1b:
            throwInvalidDigitAt(r7, r8)
            kotlin.KotlinNothingValueException r7 = new kotlin.KotlinNothingValueException
            r7.<init>()
            throw r7
        L24:
            return r2
    }

    public static final int parsedByteArrayMaxSize(int r17, int r18, int r19, int r20, int r21, int r22, int r23) {
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            if (r0 <= 0) goto L64
            r5 = r22
            long r5 = (long) r5
            r7 = 2
            long r5 = r5 + r7
            r7 = r23
            long r7 = (long) r7
            long r5 = r5 + r7
            long r7 = charsPerSet(r5, r2, r4)
            if (r1 > r2) goto L21
            long r9 = charsPerSet(r5, r1, r4)
            goto L32
        L21:
            int r9 = r1 / r2
            long r9 = charsPerSet(r7, r9, r3)
            int r11 = r1 % r2
            if (r11 == 0) goto L32
            long r12 = (long) r3
            long r9 = r9 + r12
            long r11 = charsPerSet(r5, r11, r4)
            long r9 = r9 + r11
        L32:
            long r11 = (long) r0
            r0 = 1
            long r13 = wholeElementsPerSet(r11, r9, r0)
            r15 = 1
            long r9 = r9 + r15
            long r9 = r9 * r13
            long r11 = r11 - r9
            long r9 = wholeElementsPerSet(r11, r7, r3)
            long r0 = (long) r3
            long r7 = r7 + r0
            long r7 = r7 * r9
            long r11 = r11 - r7
            long r0 = wholeElementsPerSet(r11, r5, r4)
            long r3 = (long) r4
            long r5 = r5 + r3
            long r5 = r5 * r0
            long r11 = r11 - r5
            r3 = 0
            int r3 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r3 <= 0) goto L57
            r4 = r18
            r3 = 1
            goto L5a
        L57:
            r3 = 0
            r4 = r18
        L5a:
            long r4 = (long) r4
            long r13 = r13 * r4
            long r4 = (long) r2
            long r9 = r9 * r4
            long r13 = r13 + r9
            long r13 = r13 + r0
            long r0 = (long) r3
            long r13 = r13 + r0
            int r0 = (int) r13
            return r0
        L64:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Failed requirement."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private static final java.lang.Void throwInvalidDigitAt(java.lang.String r3, int r4) {
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected a hexadecimal digit at index "
            r1.<init>(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r2 = ", but was "
            java.lang.StringBuilder r1 = r1.append(r2)
            char r3 = r3.charAt(r4)
            java.lang.StringBuilder r3 = r1.append(r3)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    private static final void throwInvalidNumberOfDigits(java.lang.String r3, int r4, int r5, java.lang.String r6, int r7) {
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
            java.lang.String r3 = r3.substring(r4, r5)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Expected "
            r1.<init>(r2)
            java.lang.StringBuilder r6 = r1.append(r6)
            r1 = 32
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.String r7 = " hexadecimal digits at index "
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r4)
            java.lang.String r7 = ", but was \""
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r3 = r6.append(r3)
            java.lang.String r6 = "\" of length "
            java.lang.StringBuilder r3 = r3.append(r6)
            int r5 = r5 - r4
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    private static final void throwInvalidPrefixSuffix(java.lang.String r1, int r2, int r3, java.lang.String r4, java.lang.String r5) {
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            java.lang.String r1 = r1.substring(r2, r3)
            java.lang.String r2 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.NumberFormatException r2 = new java.lang.NumberFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "Expected a hexadecimal number with prefix \""
            r3.<init>(r0)
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r4 = "\" and suffix \""
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.String r4 = "\", but was "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r1 = r3.append(r1)
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    private static final void throwNotContainedAt(java.lang.String r2, int r3, int r4, java.lang.String r5, java.lang.String r6) {
            int r0 = r5.length()
            int r0 = r0 + r3
            int r4 = kotlin.ranges.RangesKt.coerceAtMost(r0, r4)
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            java.lang.String r2 = r2.substring(r3, r4)
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            java.lang.NumberFormatException r4 = new java.lang.NumberFormatException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected "
            r0.<init>(r1)
            java.lang.StringBuilder r6 = r0.append(r6)
            java.lang.String r0 = " \""
            java.lang.StringBuilder r6 = r6.append(r0)
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.String r6 = "\" at index "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r3 = r5.append(r3)
            java.lang.String r5 = ", but was "
            java.lang.StringBuilder r3 = r3.append(r5)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            r4.<init>(r2)
            throw r4
    }

    private static final int toCharArrayIfNotEmpty(java.lang.String r3, char[] r4, int r5) {
            int r0 = r3.length()
            if (r0 == 0) goto L1d
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L17
            int r0 = r3.length()
            java.lang.String r1 = "null cannot be cast to non-null type java.lang.String"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r1)
            r3.getChars(r2, r0, r4, r5)
            goto L1d
        L17:
            char r0 = r3.charAt(r2)
            r4[r5] = r0
        L1d:
            int r3 = r3.length()
            int r5 = r5 + r3
            return r5
    }

    public static final java.lang.String toHexString(byte r5, kotlin.text.HexFormat r6) {
            java.lang.String r0 = "format"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r0 = r6.getUpperCase()
            if (r0 == 0) goto Le
            java.lang.String r0 = "0123456789ABCDEF"
            goto L10
        Le:
            java.lang.String r0 = "0123456789abcdef"
        L10:
            kotlin.text.HexFormat$NumberHexFormat r6 = r6.getNumber()
            boolean r1 = r6.isDigitsOnlyAndNoPadding$kotlin_stdlib()
            if (r1 == 0) goto L4f
            int r1 = r5 >> 4
            r1 = r1 & 15
            char r1 = r0.charAt(r1)
            r2 = r5 & 15
            char r0 = r0.charAt(r2)
            r2 = 2
            char[] r3 = new char[r2]
            r4 = 0
            r3[r4] = r1
            r1 = 1
            r3[r1] = r0
            boolean r6 = r6.getRemoveLeadingZeros()
            if (r6 == 0) goto L4a
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = java.lang.Integer.numberOfLeadingZeros(r5)
            int r5 = r5 + (-24)
            int r5 = r5 >> r2
            int r5 = kotlin.ranges.RangesKt.coerceAtMost(r5, r1)
            r6 = 0
            java.lang.String r5 = kotlin.text.StringsKt.concatToString$default(r3, r5, r4, r2, r6)
            goto L4e
        L4a:
            java.lang.String r5 = kotlin.text.StringsKt.concatToString(r3)
        L4e:
            return r5
        L4f:
            long r1 = (long) r5
            r5 = 8
            java.lang.String r5 = toHexStringImpl(r1, r6, r0, r5)
            return r5
    }

    public static final java.lang.String toHexString(int r10, kotlin.text.HexFormat r11) {
            java.lang.String r0 = "format"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = r11.getUpperCase()
            if (r0 == 0) goto Le
            java.lang.String r0 = "0123456789ABCDEF"
            goto L10
        Le:
            java.lang.String r0 = "0123456789abcdef"
        L10:
            kotlin.text.HexFormat$NumberHexFormat r11 = r11.getNumber()
            boolean r1 = r11.isDigitsOnlyAndNoPadding$kotlin_stdlib()
            if (r1 == 0) goto L8e
            int r1 = r10 >> 28
            r1 = r1 & 15
            char r1 = r0.charAt(r1)
            int r2 = r10 >> 24
            r2 = r2 & 15
            char r2 = r0.charAt(r2)
            int r3 = r10 >> 20
            r3 = r3 & 15
            char r3 = r0.charAt(r3)
            int r4 = r10 >> 16
            r4 = r4 & 15
            char r4 = r0.charAt(r4)
            int r5 = r10 >> 12
            r5 = r5 & 15
            char r5 = r0.charAt(r5)
            int r6 = r10 >> 8
            r6 = r6 & 15
            char r6 = r0.charAt(r6)
            int r7 = r10 >> 4
            r7 = r7 & 15
            char r7 = r0.charAt(r7)
            r8 = r10 & 15
            char r0 = r0.charAt(r8)
            r8 = 8
            char[] r8 = new char[r8]
            r9 = 0
            r8[r9] = r1
            r1 = 1
            r8[r1] = r2
            r1 = 2
            r8[r1] = r3
            r2 = 3
            r8[r2] = r4
            r2 = 4
            r8[r2] = r5
            r2 = 5
            r8[r2] = r6
            r2 = 6
            r8[r2] = r7
            r2 = 7
            r8[r2] = r0
            boolean r11 = r11.getRemoveLeadingZeros()
            if (r11 == 0) goto L89
            int r10 = java.lang.Integer.numberOfLeadingZeros(r10)
            int r10 = r10 >> r1
            int r10 = kotlin.ranges.RangesKt.coerceAtMost(r10, r2)
            r11 = 0
            java.lang.String r10 = kotlin.text.StringsKt.concatToString$default(r8, r10, r9, r1, r11)
            goto L8d
        L89:
            java.lang.String r10 = kotlin.text.StringsKt.concatToString(r8)
        L8d:
            return r10
        L8e:
            long r1 = (long) r10
            r10 = 32
            java.lang.String r10 = toHexStringImpl(r1, r11, r0, r10)
            return r10
    }

    public static final java.lang.String toHexString(long r23, kotlin.text.HexFormat r25) {
            r0 = r23
            java.lang.String r2 = "format"
            r3 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            boolean r2 = r25.getUpperCase()
            if (r2 == 0) goto L12
            java.lang.String r2 = "0123456789ABCDEF"
            goto L14
        L12:
            java.lang.String r2 = "0123456789abcdef"
        L14:
            kotlin.text.HexFormat$NumberHexFormat r3 = r25.getNumber()
            boolean r4 = r3.isDigitsOnlyAndNoPadding$kotlin_stdlib()
            if (r4 == 0) goto L123
            r4 = 60
            long r4 = r0 >> r4
            r6 = 15
            long r4 = r4 & r6
            int r4 = (int) r4
            char r4 = r2.charAt(r4)
            r5 = 56
            long r8 = r0 >> r5
            long r8 = r8 & r6
            int r5 = (int) r8
            char r5 = r2.charAt(r5)
            r8 = 52
            long r8 = r0 >> r8
            long r8 = r8 & r6
            int r8 = (int) r8
            char r8 = r2.charAt(r8)
            r9 = 48
            long r9 = r0 >> r9
            long r9 = r9 & r6
            int r9 = (int) r9
            char r9 = r2.charAt(r9)
            r10 = 44
            long r10 = r0 >> r10
            long r10 = r10 & r6
            int r10 = (int) r10
            char r10 = r2.charAt(r10)
            r11 = 40
            long r11 = r0 >> r11
            long r11 = r11 & r6
            int r11 = (int) r11
            char r11 = r2.charAt(r11)
            r12 = 36
            long r12 = r0 >> r12
            long r12 = r12 & r6
            int r12 = (int) r12
            char r12 = r2.charAt(r12)
            r13 = 32
            long r13 = r0 >> r13
            long r13 = r13 & r6
            int r13 = (int) r13
            char r13 = r2.charAt(r13)
            r14 = 28
            long r14 = r0 >> r14
            long r14 = r14 & r6
            int r14 = (int) r14
            char r14 = r2.charAt(r14)
            r15 = 24
            long r15 = r0 >> r15
            r25 = r14
            long r14 = r15 & r6
            int r14 = (int) r14
            char r14 = r2.charAt(r14)
            r15 = 20
            long r15 = r0 >> r15
            r17 = r14
            long r14 = r15 & r6
            int r14 = (int) r14
            char r14 = r2.charAt(r14)
            r15 = 16
            long r18 = r0 >> r15
            r16 = r13
            r20 = r14
            long r13 = r18 & r6
            int r13 = (int) r13
            char r13 = r2.charAt(r13)
            r14 = 12
            long r18 = r0 >> r14
            long r14 = r18 & r6
            int r14 = (int) r14
            char r14 = r2.charAt(r14)
            r15 = 8
            long r18 = r0 >> r15
            r21 = r13
            r22 = r14
            long r13 = r18 & r6
            int r13 = (int) r13
            char r13 = r2.charAt(r13)
            r14 = 4
            long r18 = r0 >> r14
            long r14 = r18 & r6
            int r14 = (int) r14
            char r14 = r2.charAt(r14)
            long r6 = r6 & r0
            int r6 = (int) r6
            char r2 = r2.charAt(r6)
            r6 = 16
            char[] r6 = new char[r6]
            r7 = 0
            r6[r7] = r4
            r4 = 1
            r6[r4] = r5
            r4 = 2
            r6[r4] = r8
            r5 = 3
            r6[r5] = r9
            r5 = 4
            r6[r5] = r10
            r5 = 5
            r6[r5] = r11
            r5 = 6
            r6[r5] = r12
            r5 = 7
            r6[r5] = r16
            r5 = 8
            r6[r5] = r25
            r5 = 9
            r6[r5] = r17
            r5 = 10
            r6[r5] = r20
            r5 = 11
            r6[r5] = r21
            r5 = 12
            r6[r5] = r22
            r5 = 13
            r6[r5] = r13
            r5 = 14
            r6[r5] = r14
            r5 = 15
            r6[r5] = r2
            boolean r2 = r3.getRemoveLeadingZeros()
            if (r2 == 0) goto L11e
            int r0 = java.lang.Long.numberOfLeadingZeros(r23)
            int r0 = r0 >> r4
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r5)
            r1 = 0
            java.lang.String r0 = kotlin.text.StringsKt.concatToString$default(r6, r0, r7, r4, r1)
            goto L122
        L11e:
            java.lang.String r0 = kotlin.text.StringsKt.concatToString(r6)
        L122:
            return r0
        L123:
            r4 = 64
            java.lang.String r0 = toHexStringImpl(r0, r3, r2, r4)
            return r0
    }

    public static final java.lang.String toHexString(short r7, kotlin.text.HexFormat r8) {
            java.lang.String r0 = "format"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r8.getUpperCase()
            if (r0 == 0) goto Le
            java.lang.String r0 = "0123456789ABCDEF"
            goto L10
        Le:
            java.lang.String r0 = "0123456789abcdef"
        L10:
            kotlin.text.HexFormat$NumberHexFormat r8 = r8.getNumber()
            boolean r1 = r8.isDigitsOnlyAndNoPadding$kotlin_stdlib()
            r2 = 16
            if (r1 == 0) goto L68
            int r1 = r7 >> 12
            r1 = r1 & 15
            char r1 = r0.charAt(r1)
            int r3 = r7 >> 8
            r3 = r3 & 15
            char r3 = r0.charAt(r3)
            int r4 = r7 >> 4
            r4 = r4 & 15
            char r4 = r0.charAt(r4)
            r5 = r7 & 15
            char r0 = r0.charAt(r5)
            r5 = 4
            char[] r5 = new char[r5]
            r6 = 0
            r5[r6] = r1
            r1 = 1
            r5[r1] = r3
            r1 = 2
            r5[r1] = r4
            r3 = 3
            r5[r3] = r0
            boolean r8 = r8.getRemoveLeadingZeros()
            if (r8 == 0) goto L63
            r8 = 65535(0xffff, float:9.1834E-41)
            r7 = r7 & r8
            int r7 = java.lang.Integer.numberOfLeadingZeros(r7)
            int r7 = r7 - r2
            int r7 = r7 >> r1
            int r7 = kotlin.ranges.RangesKt.coerceAtMost(r7, r3)
            r8 = 0
            java.lang.String r7 = kotlin.text.StringsKt.concatToString$default(r5, r7, r6, r1, r8)
            goto L67
        L63:
            java.lang.String r7 = kotlin.text.StringsKt.concatToString(r5)
        L67:
            return r7
        L68:
            long r3 = (long) r7
            java.lang.String r7 = toHexStringImpl(r3, r8, r0, r2)
            return r7
    }

    public static final java.lang.String toHexString(byte[] r2, int r3, int r4, kotlin.text.HexFormat r5) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "format"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.collections.AbstractList$Companion r0 = kotlin.collections.AbstractList.Companion
            int r1 = r2.length
            r0.checkBoundsIndexes$kotlin_stdlib(r3, r4, r1)
            if (r3 != r4) goto L15
            java.lang.String r2 = ""
            return r2
        L15:
            boolean r0 = r5.getUpperCase()
            if (r0 == 0) goto L1e
            int[] r0 = kotlin.text.HexExtensionsKt.BYTE_TO_UPPER_CASE_HEX_DIGITS
            goto L20
        L1e:
            int[] r0 = kotlin.text.HexExtensionsKt.BYTE_TO_LOWER_CASE_HEX_DIGITS
        L20:
            kotlin.text.HexFormat$BytesHexFormat r5 = r5.getBytes()
            boolean r1 = r5.getNoLineAndGroupSeparator$kotlin_stdlib()
            if (r1 == 0) goto L2f
            java.lang.String r2 = toHexStringNoLineAndGroupSeparator(r2, r3, r4, r5, r0)
            return r2
        L2f:
            java.lang.String r2 = toHexStringSlowPath(r2, r3, r4, r5, r0)
            return r2
    }

    public static final java.lang.String toHexString(byte[] r2, kotlin.text.HexFormat r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "format"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 0
            int r1 = r2.length
            java.lang.String r2 = toHexString(r2, r0, r1, r3)
            return r2
    }

    public static /* synthetic */ java.lang.String toHexString$default(byte r0, kotlin.text.HexFormat r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            kotlin.text.HexFormat$Companion r1 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r1 = r1.getDefault()
        La:
            java.lang.String r0 = toHexString(r0, r1)
            return r0
    }

    public static /* synthetic */ java.lang.String toHexString$default(int r0, kotlin.text.HexFormat r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            kotlin.text.HexFormat$Companion r1 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r1 = r1.getDefault()
        La:
            java.lang.String r0 = toHexString(r0, r1)
            return r0
    }

    public static /* synthetic */ java.lang.String toHexString$default(long r0, kotlin.text.HexFormat r2, int r3, java.lang.Object r4) {
            r3 = r3 & 1
            if (r3 == 0) goto La
            kotlin.text.HexFormat$Companion r2 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r2 = r2.getDefault()
        La:
            java.lang.String r0 = toHexString(r0, r2)
            return r0
    }

    public static /* synthetic */ java.lang.String toHexString$default(short r0, kotlin.text.HexFormat r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            kotlin.text.HexFormat$Companion r1 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r1 = r1.getDefault()
        La:
            java.lang.String r0 = toHexString(r0, r1)
            return r0
    }

    public static /* synthetic */ java.lang.String toHexString$default(byte[] r0, int r1, int r2, kotlin.text.HexFormat r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L5
            r1 = 0
        L5:
            r5 = r4 & 2
            if (r5 == 0) goto La
            int r2 = r0.length
        La:
            r4 = r4 & 4
            if (r4 == 0) goto L14
            kotlin.text.HexFormat$Companion r3 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r3 = r3.getDefault()
        L14:
            java.lang.String r0 = toHexString(r0, r1, r2, r3)
            return r0
    }

    public static /* synthetic */ java.lang.String toHexString$default(byte[] r0, kotlin.text.HexFormat r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto La
            kotlin.text.HexFormat$Companion r1 = kotlin.text.HexFormat.Companion
            kotlin.text.HexFormat r1 = r1.getDefault()
        La:
            java.lang.String r0 = toHexString(r0, r1)
            return r0
    }

    private static final java.lang.String toHexStringImpl(long r16, kotlin.text.HexFormat.NumberHexFormat r18, java.lang.String r19, int r20) {
            r0 = r19
            r1 = r20 & 3
            if (r1 != 0) goto L7b
            int r1 = r20 >> 2
            int r2 = r18.getMinLength()
            int r3 = r2 - r1
            r4 = 0
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r3, r4)
            java.lang.String r5 = r18.getPrefix()
            java.lang.String r6 = r18.getSuffix()
            boolean r7 = r18.getRemoveLeadingZeros()
            int r8 = r5.length()
            long r8 = (long) r8
            long r10 = (long) r3
            long r8 = r8 + r10
            long r10 = (long) r1
            long r8 = r8 + r10
            int r10 = r6.length()
            long r10 = (long) r10
            long r8 = r8 + r10
            int r8 = checkFormatLength(r8)
            char[] r9 = new char[r8]
            int r5 = toCharArrayIfNotEmpty(r5, r9, r4)
            if (r3 <= 0) goto L43
            char r10 = r0.charAt(r4)
            int r3 = r3 + r5
            kotlin.collections.ArraysKt.fill(r9, r10, r5, r3)
            r5 = r3
        L43:
            r3 = r20
            r10 = r4
        L46:
            r11 = 1
            if (r10 >= r1) goto L6a
            int r3 = r3 + (-4)
            long r12 = r16 >> r3
            r14 = 15
            long r12 = r12 & r14
            int r12 = (int) r12
            if (r7 == 0) goto L5b
            if (r12 != 0) goto L5b
            int r7 = r3 >> 2
            if (r7 < r2) goto L5b
            r7 = r11
            goto L5c
        L5b:
            r7 = r4
        L5c:
            if (r7 != 0) goto L67
            int r11 = r5 + 1
            char r12 = r0.charAt(r12)
            r9[r5] = r12
            r5 = r11
        L67:
            int r10 = r10 + 1
            goto L46
        L6a:
            int r0 = toCharArrayIfNotEmpty(r6, r9, r5)
            if (r0 != r8) goto L75
            java.lang.String r0 = kotlin.text.StringsKt.concatToString(r9)
            goto L7a
        L75:
            r1 = 0
            java.lang.String r0 = kotlin.text.StringsKt.concatToString$default(r9, r4, r0, r11, r1)
        L7a:
            return r0
        L7b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Failed requirement."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private static final java.lang.String toHexStringNoLineAndGroupSeparator(byte[] r1, int r2, int r3, kotlin.text.HexFormat.BytesHexFormat r4, int[] r5) {
            boolean r0 = r4.getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib()
            if (r0 == 0) goto Lb
            java.lang.String r1 = toHexStringShortByteSeparatorNoPrefixAndSuffix(r1, r2, r3, r4, r5)
            return r1
        Lb:
            java.lang.String r1 = toHexStringNoLineAndGroupSeparatorSlowPath(r1, r2, r3, r4, r5)
            return r1
    }

    private static final java.lang.String toHexStringNoLineAndGroupSeparatorSlowPath(byte[] r10, int r11, int r12, kotlin.text.HexFormat.BytesHexFormat r13, int[] r14) {
            java.lang.String r7 = r13.getBytePrefix()
            java.lang.String r8 = r13.getByteSuffix()
            java.lang.String r13 = r13.getByteSeparator()
            int r0 = r12 - r11
            int r1 = r13.length()
            int r2 = r7.length()
            int r3 = r8.length()
            int r0 = formattedStringLength(r0, r1, r2, r3)
            char[] r9 = new char[r0]
            r6 = 0
            r0 = r10
            r1 = r11
            r2 = r7
            r3 = r8
            r4 = r14
            r5 = r9
            int r0 = formatByteAt(r0, r1, r2, r3, r4, r5, r6)
        L2b:
            int r11 = r11 + 1
            if (r11 >= r12) goto L3e
            int r6 = toCharArrayIfNotEmpty(r13, r9, r0)
            r0 = r10
            r1 = r11
            r2 = r7
            r3 = r8
            r4 = r14
            r5 = r9
            int r0 = formatByteAt(r0, r1, r2, r3, r4, r5, r6)
            goto L2b
        L3e:
            java.lang.String r10 = kotlin.text.StringsKt.concatToString(r9)
            return r10
    }

    private static final java.lang.String toHexStringShortByteSeparatorNoPrefixAndSuffix(byte[] r8, int r9, int r10, kotlin.text.HexFormat.BytesHexFormat r11, int[] r12) {
            java.lang.String r0 = r11.getByteSeparator()
            int r0 = r0.length()
            r1 = 1
            if (r0 > r1) goto L54
            int r2 = r10 - r9
            r3 = 0
            if (r0 != 0) goto L28
            r0 = 2
            long r4 = (long) r2
            long r4 = r4 * r0
            int r11 = checkFormatLength(r4)
            char[] r11 = new char[r11]
        L1a:
            if (r9 >= r10) goto L23
            int r3 = formatByteAt(r8, r9, r12, r11, r3)
            int r9 = r9 + 1
            goto L1a
        L23:
            java.lang.String r8 = kotlin.text.StringsKt.concatToString(r11)
            return r8
        L28:
            r4 = 3
            long r6 = (long) r2
            long r6 = r6 * r4
            r4 = 1
            long r6 = r6 - r4
            int r0 = checkFormatLength(r6)
            char[] r0 = new char[r0]
            java.lang.String r11 = r11.getByteSeparator()
            char r11 = r11.charAt(r3)
            int r2 = formatByteAt(r8, r9, r12, r0, r3)
            int r9 = r9 + r1
        L42:
            if (r9 >= r10) goto L4f
            int r1 = r2 + 1
            r0[r2] = r11
            int r2 = formatByteAt(r8, r9, r12, r0, r1)
            int r9 = r9 + 1
            goto L42
        L4f:
            java.lang.String r8 = kotlin.text.StringsKt.concatToString(r0)
            return r8
        L54:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Failed requirement."
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
    }

    private static final java.lang.String toHexStringSlowPath(byte[] r21, int r22, int r23, kotlin.text.HexFormat.BytesHexFormat r24, int[] r25) {
            r0 = r23
            int r8 = r24.getBytesPerLine()
            int r9 = r24.getBytesPerGroup()
            java.lang.String r10 = r24.getBytePrefix()
            java.lang.String r11 = r24.getByteSuffix()
            java.lang.String r12 = r24.getByteSeparator()
            java.lang.String r13 = r24.getGroupSeparator()
            int r1 = r0 - r22
            int r4 = r13.length()
            int r5 = r12.length()
            int r6 = r10.length()
            int r7 = r11.length()
            r2 = r8
            r3 = r9
            int r14 = formattedStringLength(r1, r2, r3, r4, r5, r6, r7)
            char[] r15 = new char[r14]
            r16 = 0
            r7 = r22
            r1 = r16
            r2 = r1
            r3 = r2
        L3c:
            if (r7 >= r0) goto L7a
            if (r2 != r8) goto L4c
            int r2 = r1 + 1
            r3 = 10
            r15[r1] = r3
            r1 = r2
            r17 = r16
            r18 = r17
            goto L5b
        L4c:
            if (r3 != r9) goto L57
            int r1 = toCharArrayIfNotEmpty(r13, r15, r1)
            r17 = r2
            r18 = r16
            goto L5b
        L57:
            r17 = r2
            r18 = r3
        L5b:
            if (r18 == 0) goto L61
            int r1 = toCharArrayIfNotEmpty(r12, r15, r1)
        L61:
            r19 = r1
            r1 = r21
            r2 = r7
            r3 = r10
            r4 = r11
            r5 = r25
            r6 = r15
            r20 = r7
            r7 = r19
            int r1 = formatByteAt(r1, r2, r3, r4, r5, r6, r7)
            int r3 = r18 + 1
            int r2 = r17 + 1
            int r7 = r20 + 1
            goto L3c
        L7a:
            if (r1 != r14) goto L81
            java.lang.String r0 = kotlin.text.StringsKt.concatToString(r15)
            return r0
        L81:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    private static final long wholeElementsPerSet(long r3, long r5, int r7) {
            r0 = 0
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 <= 0) goto L10
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 > 0) goto Lb
            goto L10
        Lb:
            long r0 = (long) r7
            long r3 = r3 + r0
            long r5 = r5 + r0
            long r0 = r3 / r5
        L10:
            return r0
    }
}
