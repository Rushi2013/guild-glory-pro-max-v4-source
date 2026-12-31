package kotlin.collections.unsigned;
/* compiled from: _UArraysJvm.kt */
@kotlin.Metadata(d1 = {"\u0000h\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b \n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0019\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\n0\u0001*\u00020\u000bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0001*\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a/\u0010\u0012\u001a\u00020\u0013*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a/\u0010\u0012\u001a\u00020\u0013*\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u0012\u001a\u00020\u0013*\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010\u0012\u001a\u00020\u0013*\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001c\u0010\u001f\u001a\u00020\u0002*\u00020\u00032\u0006\u0010 \u001a\u00020\u0013H\u0087\b¢\u0006\u0004\b!\u0010\"\u001a\u001c\u0010\u001f\u001a\u00020\u0006*\u00020\u00072\u0006\u0010 \u001a\u00020\u0013H\u0087\b¢\u0006\u0004\b#\u0010$\u001a\u001c\u0010\u001f\u001a\u00020\n*\u00020\u000b2\u0006\u0010 \u001a\u00020\u0013H\u0087\b¢\u0006\u0004\b%\u0010&\u001a\u001c\u0010\u001f\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010 \u001a\u00020\u0013H\u0087\b¢\u0006\u0004\b'\u0010(\u001a\u0015\u0010)\u001a\u0004\u0018\u00010\u0002*\u00020\u0003H\u0007¢\u0006\u0004\b*\u0010+\u001a\u0015\u0010)\u001a\u0004\u0018\u00010\u0006*\u00020\u0007H\u0007¢\u0006\u0004\b,\u0010-\u001a\u0015\u0010)\u001a\u0004\u0018\u00010\n*\u00020\u000bH\u0007¢\u0006\u0004\b.\u0010/\u001a\u0015\u0010)\u001a\u0004\u0018\u00010\u000e*\u00020\u000fH\u0007¢\u0006\u0004\b0\u00101\u001a=\u00102\u001a\u0004\u0018\u00010\u0002\"\u000e\b\u0000\u00103*\b\u0012\u0004\u0012\u0002H304*\u00020\u00032\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H306H\u0087\bø\u0001\u0000¢\u0006\u0004\b7\u00108\u001a=\u00102\u001a\u0004\u0018\u00010\u0006\"\u000e\b\u0000\u00103*\b\u0012\u0004\u0012\u0002H304*\u00020\u00072\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H306H\u0087\bø\u0001\u0000¢\u0006\u0004\b9\u0010:\u001a=\u00102\u001a\u0004\u0018\u00010\n\"\u000e\b\u0000\u00103*\b\u0012\u0004\u0012\u0002H304*\u00020\u000b2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H306H\u0087\bø\u0001\u0000¢\u0006\u0004\b;\u0010<\u001a=\u00102\u001a\u0004\u0018\u00010\u000e\"\u000e\b\u0000\u00103*\b\u0012\u0004\u0012\u0002H304*\u00020\u000f2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u0002H306H\u0087\bø\u0001\u0000¢\u0006\u0004\b=\u0010>\u001a1\u0010?\u001a\u0004\u0018\u00010\u0002*\u00020\u00032\u001a\u0010@\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00020Aj\n\u0012\u0006\b\u0000\u0012\u00020\u0002`BH\u0007¢\u0006\u0004\bC\u0010D\u001a1\u0010?\u001a\u0004\u0018\u00010\u0006*\u00020\u00072\u001a\u0010@\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00060Aj\n\u0012\u0006\b\u0000\u0012\u00020\u0006`BH\u0007¢\u0006\u0004\bE\u0010F\u001a1\u0010?\u001a\u0004\u0018\u00010\n*\u00020\u000b2\u001a\u0010@\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\n0Aj\n\u0012\u0006\b\u0000\u0012\u00020\n`BH\u0007¢\u0006\u0004\bG\u0010H\u001a1\u0010?\u001a\u0004\u0018\u00010\u000e*\u00020\u000f2\u001a\u0010@\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u000e0Aj\n\u0012\u0006\b\u0000\u0012\u00020\u000e`BH\u0007¢\u0006\u0004\bI\u0010J\u001a\u0015\u0010K\u001a\u0004\u0018\u00010\u0002*\u00020\u0003H\u0007¢\u0006\u0004\bL\u0010+\u001a\u0015\u0010K\u001a\u0004\u0018\u00010\u0006*\u00020\u0007H\u0007¢\u0006\u0004\bM\u0010-\u001a\u0015\u0010K\u001a\u0004\u0018\u00010\n*\u00020\u000bH\u0007¢\u0006\u0004\bN\u0010/\u001a\u0015\u0010K\u001a\u0004\u0018\u00010\u000e*\u00020\u000fH\u0007¢\u0006\u0004\bO\u00101\u001a=\u0010P\u001a\u0004\u0018\u00010\u0002\"\u000e\b\u0000\u00103*\b\u0012\u0004\u0012\u0002H304*\u00020\u00032\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u0002H306H\u0087\bø\u0001\u0000¢\u0006\u0004\bQ\u00108\u001a=\u0010P\u001a\u0004\u0018\u00010\u0006\"\u000e\b\u0000\u00103*\b\u0012\u0004\u0012\u0002H304*\u00020\u00072\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H306H\u0087\bø\u0001\u0000¢\u0006\u0004\bR\u0010:\u001a=\u0010P\u001a\u0004\u0018\u00010\n\"\u000e\b\u0000\u00103*\b\u0012\u0004\u0012\u0002H304*\u00020\u000b2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u0002H306H\u0087\bø\u0001\u0000¢\u0006\u0004\bS\u0010<\u001a=\u0010P\u001a\u0004\u0018\u00010\u000e\"\u000e\b\u0000\u00103*\b\u0012\u0004\u0012\u0002H304*\u00020\u000f2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u0002H306H\u0087\bø\u0001\u0000¢\u0006\u0004\bT\u0010>\u001a1\u0010U\u001a\u0004\u0018\u00010\u0002*\u00020\u00032\u001a\u0010@\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00020Aj\n\u0012\u0006\b\u0000\u0012\u00020\u0002`BH\u0007¢\u0006\u0004\bV\u0010D\u001a1\u0010U\u001a\u0004\u0018\u00010\u0006*\u00020\u00072\u001a\u0010@\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u00060Aj\n\u0012\u0006\b\u0000\u0012\u00020\u0006`BH\u0007¢\u0006\u0004\bW\u0010F\u001a1\u0010U\u001a\u0004\u0018\u00010\n*\u00020\u000b2\u001a\u0010@\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\n0Aj\n\u0012\u0006\b\u0000\u0012\u00020\n`BH\u0007¢\u0006\u0004\bX\u0010H\u001a1\u0010U\u001a\u0004\u0018\u00010\u000e*\u00020\u000f2\u001a\u0010@\u001a\u0016\u0012\u0006\b\u0000\u0012\u00020\u000e0Aj\n\u0012\u0006\b\u0000\u0012\u00020\u000e`BH\u0007¢\u0006\u0004\bY\u0010J\u001a+\u0010Z\u001a\u00020[*\u00020\u00032\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020[06H\u0087\bø\u0001\u0000¢\u0006\u0004\b\\\u0010]\u001a+\u0010Z\u001a\u00020^*\u00020\u00032\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020^06H\u0087\bø\u0001\u0000¢\u0006\u0004\b_\u0010`\u001a+\u0010Z\u001a\u00020[*\u00020\u00072\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020[06H\u0087\bø\u0001\u0000¢\u0006\u0004\b\\\u0010a\u001a+\u0010Z\u001a\u00020^*\u00020\u00072\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020^06H\u0087\bø\u0001\u0000¢\u0006\u0004\b_\u0010b\u001a+\u0010Z\u001a\u00020[*\u00020\u000b2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020[06H\u0087\bø\u0001\u0000¢\u0006\u0004\b\\\u0010c\u001a+\u0010Z\u001a\u00020^*\u00020\u000b2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020^06H\u0087\bø\u0001\u0000¢\u0006\u0004\b_\u0010d\u001a+\u0010Z\u001a\u00020[*\u00020\u000f2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020[06H\u0087\bø\u0001\u0000¢\u0006\u0004\b\\\u0010e\u001a+\u0010Z\u001a\u00020^*\u00020\u000f2\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020^06H\u0087\bø\u0001\u0000¢\u0006\u0004\b_\u0010f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006g"}, d2 = {"asList", "", "Lkotlin/UByte;", "Lkotlin/UByteArray;", "asList-GBYM_sE", "([B)Ljava/util/List;", "Lkotlin/UInt;", "Lkotlin/UIntArray;", "asList--ajY-9A", "([I)Ljava/util/List;", "Lkotlin/ULong;", "Lkotlin/ULongArray;", "asList-QwZRm1k", "([J)Ljava/util/List;", "Lkotlin/UShort;", "Lkotlin/UShortArray;", "asList-rL5Bavg", "([S)Ljava/util/List;", "binarySearch", "", "element", "fromIndex", "toIndex", "binarySearch-WpHrYlw", "([BBII)I", "binarySearch-2fe2U9s", "([IIII)I", "binarySearch-K6DWlUc", "([JJII)I", "binarySearch-EtDCXyQ", "([SSII)I", "elementAt", "index", "elementAt-PpDY95g", "([BI)B", "elementAt-qFRl0hI", "([II)I", "elementAt-r7IrZao", "([JI)J", "elementAt-nggk6HY", "([SI)S", "max", "max-GBYM_sE", "([B)Lkotlin/UByte;", "max--ajY-9A", "([I)Lkotlin/UInt;", "max-QwZRm1k", "([J)Lkotlin/ULong;", "max-rL5Bavg", "([S)Lkotlin/UShort;", "maxBy", "R", "", "selector", "Lkotlin/Function1;", "maxBy-JOV_ifY", "([BLkotlin/jvm/functions/Function1;)Lkotlin/UByte;", "maxBy-jgv0xPQ", "([ILkotlin/jvm/functions/Function1;)Lkotlin/UInt;", "maxBy-MShoTSo", "([JLkotlin/jvm/functions/Function1;)Lkotlin/ULong;", "maxBy-xTcfx_M", "([SLkotlin/jvm/functions/Function1;)Lkotlin/UShort;", "maxWith", "comparator", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "maxWith-XMRcp5o", "([BLjava/util/Comparator;)Lkotlin/UByte;", "maxWith-YmdZ_VM", "([ILjava/util/Comparator;)Lkotlin/UInt;", "maxWith-zrEWJaI", "([JLjava/util/Comparator;)Lkotlin/ULong;", "maxWith-eOHTfZs", "([SLjava/util/Comparator;)Lkotlin/UShort;", "min", "min-GBYM_sE", "min--ajY-9A", "min-QwZRm1k", "min-rL5Bavg", "minBy", "minBy-JOV_ifY", "minBy-jgv0xPQ", "minBy-MShoTSo", "minBy-xTcfx_M", "minWith", "minWith-XMRcp5o", "minWith-YmdZ_VM", "minWith-zrEWJaI", "minWith-eOHTfZs", "sumOf", "Ljava/math/BigDecimal;", "sumOfBigDecimal", "([BLkotlin/jvm/functions/Function1;)Ljava/math/BigDecimal;", "Ljava/math/BigInteger;", "sumOfBigInteger", "([BLkotlin/jvm/functions/Function1;)Ljava/math/BigInteger;", "([ILkotlin/jvm/functions/Function1;)Ljava/math/BigDecimal;", "([ILkotlin/jvm/functions/Function1;)Ljava/math/BigInteger;", "([JLkotlin/jvm/functions/Function1;)Ljava/math/BigDecimal;", "([JLkotlin/jvm/functions/Function1;)Ljava/math/BigInteger;", "([SLkotlin/jvm/functions/Function1;)Ljava/math/BigDecimal;", "([SLkotlin/jvm/functions/Function1;)Ljava/math/BigInteger;", "kotlin-stdlib"}, k = 5, mv = {1, 9, 0}, pn = "kotlin.collections", xi = 49, xs = "kotlin/collections/unsigned/UArraysKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
class UArraysKt___UArraysJvmKt {
    public UArraysKt___UArraysJvmKt() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: asList--ajY-9A  reason: not valid java name */
    public static final java.util.List<kotlin.UInt> m7091asListajY9A(int[] r1) {
            java.lang.String r0 = "$this$asList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$asList$1 r0 = new kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$asList$1
            r0.<init>(r1)
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    /* renamed from: asList-GBYM_sE  reason: not valid java name */
    public static final java.util.List<kotlin.UByte> m7092asListGBYM_sE(byte[] r1) {
            java.lang.String r0 = "$this$asList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$asList$3 r0 = new kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$asList$3
            r0.<init>(r1)
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    /* renamed from: asList-QwZRm1k  reason: not valid java name */
    public static final java.util.List<kotlin.ULong> m7093asListQwZRm1k(long[] r1) {
            java.lang.String r0 = "$this$asList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$asList$2 r0 = new kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$asList$2
            r0.<init>(r1)
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    /* renamed from: asList-rL5Bavg  reason: not valid java name */
    public static final java.util.List<kotlin.UShort> m7094asListrL5Bavg(short[] r1) {
            java.lang.String r0 = "$this$asList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$asList$4 r0 = new kotlin.collections.unsigned.UArraysKt___UArraysJvmKt$asList$4
            r0.<init>(r1)
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    /* renamed from: binarySearch-2fe2U9s  reason: not valid java name */
    public static final int m7095binarySearch2fe2U9s(int[] r2, int r3, int r4, int r5) {
            java.lang.String r0 = "$this$binarySearch"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.collections.AbstractList$Companion r0 = kotlin.collections.AbstractList.Companion
            int r1 = kotlin.UIntArray.m6779getSizeimpl(r2)
            r0.checkRangeIndexes$kotlin_stdlib(r4, r5, r1)
            int r5 = r5 + (-1)
        L10:
            if (r4 > r5) goto L27
            int r0 = r4 + r5
            int r0 = r0 >>> 1
            r1 = r2[r0]
            int r1 = kotlin.UnsignedKt.uintCompare(r1, r3)
            if (r1 >= 0) goto L21
            int r4 = r0 + 1
            goto L10
        L21:
            if (r1 <= 0) goto L26
            int r5 = r0 + (-1)
            goto L10
        L26:
            return r0
        L27:
            int r4 = r4 + 1
            int r2 = -r4
            return r2
    }

    /* renamed from: binarySearch-2fe2U9s$default  reason: not valid java name */
    public static /* synthetic */ int m7096binarySearch2fe2U9s$default(int[] r0, int r1, int r2, int r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto Ld
            int r3 = kotlin.UIntArray.m6779getSizeimpl(r0)
        Ld:
            int r0 = kotlin.collections.unsigned.UArraysKt.m7095binarySearch2fe2U9s(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: binarySearch-EtDCXyQ  reason: not valid java name */
    public static final int m7097binarySearchEtDCXyQ(short[] r2, short r3, int r4, int r5) {
            java.lang.String r0 = "$this$binarySearch"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.collections.AbstractList$Companion r0 = kotlin.collections.AbstractList.Companion
            int r1 = kotlin.UShortArray.m6963getSizeimpl(r2)
            r0.checkRangeIndexes$kotlin_stdlib(r4, r5, r1)
            r0 = 65535(0xffff, float:9.1834E-41)
            r3 = r3 & r0
            int r5 = r5 + (-1)
        L14:
            if (r4 > r5) goto L2b
            int r0 = r4 + r5
            int r0 = r0 >>> 1
            short r1 = r2[r0]
            int r1 = kotlin.UnsignedKt.uintCompare(r1, r3)
            if (r1 >= 0) goto L25
            int r4 = r0 + 1
            goto L14
        L25:
            if (r1 <= 0) goto L2a
            int r5 = r0 + (-1)
            goto L14
        L2a:
            return r0
        L2b:
            int r4 = r4 + 1
            int r2 = -r4
            return r2
    }

    /* renamed from: binarySearch-EtDCXyQ$default  reason: not valid java name */
    public static /* synthetic */ int m7098binarySearchEtDCXyQ$default(short[] r0, short r1, int r2, int r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto Ld
            int r3 = kotlin.UShortArray.m6963getSizeimpl(r0)
        Ld:
            int r0 = kotlin.collections.unsigned.UArraysKt.m7097binarySearchEtDCXyQ(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: binarySearch-K6DWlUc  reason: not valid java name */
    public static final int m7099binarySearchK6DWlUc(long[] r3, long r4, int r6, int r7) {
            java.lang.String r0 = "$this$binarySearch"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.collections.AbstractList$Companion r0 = kotlin.collections.AbstractList.Companion
            int r1 = kotlin.ULongArray.m6858getSizeimpl(r3)
            r0.checkRangeIndexes$kotlin_stdlib(r6, r7, r1)
            int r7 = r7 + (-1)
        L10:
            if (r6 > r7) goto L27
            int r0 = r6 + r7
            int r0 = r0 >>> 1
            r1 = r3[r0]
            int r1 = kotlin.UnsignedKt.ulongCompare(r1, r4)
            if (r1 >= 0) goto L21
            int r6 = r0 + 1
            goto L10
        L21:
            if (r1 <= 0) goto L26
            int r7 = r0 + (-1)
            goto L10
        L26:
            return r0
        L27:
            int r6 = r6 + 1
            int r3 = -r6
            return r3
    }

    /* renamed from: binarySearch-K6DWlUc$default  reason: not valid java name */
    public static /* synthetic */ int m7100binarySearchK6DWlUc$default(long[] r0, long r1, int r3, int r4, int r5, java.lang.Object r6) {
            r6 = r5 & 2
            if (r6 == 0) goto L5
            r3 = 0
        L5:
            r5 = r5 & 4
            if (r5 == 0) goto Ld
            int r4 = kotlin.ULongArray.m6858getSizeimpl(r0)
        Ld:
            int r0 = kotlin.collections.unsigned.UArraysKt.m7099binarySearchK6DWlUc(r0, r1, r3, r4)
            return r0
    }

    /* renamed from: binarySearch-WpHrYlw  reason: not valid java name */
    public static final int m7101binarySearchWpHrYlw(byte[] r2, byte r3, int r4, int r5) {
            java.lang.String r0 = "$this$binarySearch"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.collections.AbstractList$Companion r0 = kotlin.collections.AbstractList.Companion
            int r1 = kotlin.UByteArray.m6700getSizeimpl(r2)
            r0.checkRangeIndexes$kotlin_stdlib(r4, r5, r1)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r5 = r5 + (-1)
        L12:
            if (r4 > r5) goto L29
            int r0 = r4 + r5
            int r0 = r0 >>> 1
            r1 = r2[r0]
            int r1 = kotlin.UnsignedKt.uintCompare(r1, r3)
            if (r1 >= 0) goto L23
            int r4 = r0 + 1
            goto L12
        L23:
            if (r1 <= 0) goto L28
            int r5 = r0 + (-1)
            goto L12
        L28:
            return r0
        L29:
            int r4 = r4 + 1
            int r2 = -r4
            return r2
    }

    /* renamed from: binarySearch-WpHrYlw$default  reason: not valid java name */
    public static /* synthetic */ int m7102binarySearchWpHrYlw$default(byte[] r0, byte r1, int r2, int r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L5
            r2 = 0
        L5:
            r4 = r4 & 4
            if (r4 == 0) goto Ld
            int r3 = kotlin.UByteArray.m6700getSizeimpl(r0)
        Ld:
            int r0 = kotlin.collections.unsigned.UArraysKt.m7101binarySearchWpHrYlw(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: elementAt-PpDY95g  reason: not valid java name */
    private static final byte m7103elementAtPpDY95g(byte[] r1, int r2) {
            java.lang.String r0 = "$this$elementAt"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            byte r1 = kotlin.UByteArray.m6699getw2LRezQ(r1, r2)
            return r1
    }

    /* renamed from: elementAt-nggk6HY  reason: not valid java name */
    private static final short m7104elementAtnggk6HY(short[] r1, int r2) {
            java.lang.String r0 = "$this$elementAt"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            short r1 = kotlin.UShortArray.m6962getMh2AYeg(r1, r2)
            return r1
    }

    /* renamed from: elementAt-qFRl0hI  reason: not valid java name */
    private static final int m7105elementAtqFRl0hI(int[] r1, int r2) {
            java.lang.String r0 = "$this$elementAt"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r1 = kotlin.UIntArray.m6778getpVg5ArA(r1, r2)
            return r1
    }

    /* renamed from: elementAt-r7IrZao  reason: not valid java name */
    private static final long m7106elementAtr7IrZao(long[] r1, int r2) {
            java.lang.String r0 = "$this$elementAt"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            long r1 = kotlin.ULongArray.m6857getsVKNKU(r1, r2)
            return r1
    }

    @kotlin.Deprecated(message = "Use maxOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.maxOrNull()", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: max--ajY-9A  reason: not valid java name */
    public static final /* synthetic */ kotlin.UInt m7107maxajY9A(int[] r1) {
            java.lang.String r0 = "$this$max"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.UInt r1 = kotlin.collections.unsigned.UArraysKt.m7475maxOrNullajY9A(r1)
            return r1
    }

    @kotlin.Deprecated(message = "Use maxOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.maxOrNull()", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: max-GBYM_sE  reason: not valid java name */
    public static final /* synthetic */ kotlin.UByte m7108maxGBYM_sE(byte[] r1) {
            java.lang.String r0 = "$this$max"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.UByte r1 = kotlin.collections.unsigned.UArraysKt.m7476maxOrNullGBYM_sE(r1)
            return r1
    }

    @kotlin.Deprecated(message = "Use maxOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.maxOrNull()", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: max-QwZRm1k  reason: not valid java name */
    public static final /* synthetic */ kotlin.ULong m7109maxQwZRm1k(long[] r1) {
            java.lang.String r0 = "$this$max"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.ULong r1 = kotlin.collections.unsigned.UArraysKt.m7477maxOrNullQwZRm1k(r1)
            return r1
    }

    @kotlin.Deprecated(message = "Use maxOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.maxOrNull()", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: max-rL5Bavg  reason: not valid java name */
    public static final /* synthetic */ kotlin.UShort m7110maxrL5Bavg(short[] r1) {
            java.lang.String r0 = "$this$max"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.UShort r1 = kotlin.collections.unsigned.UArraysKt.m7478maxOrNullrL5Bavg(r1)
            return r1
    }

    @kotlin.Deprecated(message = "Use maxByOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.maxByOrNull(selector)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: maxBy-JOV_ifY  reason: not valid java name */
    private static final /* synthetic */ <R extends java.lang.Comparable<? super R>> kotlin.UByte m7111maxByJOV_ifY(byte[] r7, kotlin.jvm.functions.Function1<? super kotlin.UByte, ? extends R> r8) {
            java.lang.String r0 = "$this$maxBy"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = kotlin.UByteArray.m6702isEmptyimpl(r7)
            if (r0 == 0) goto L12
            r7 = 0
            goto L4a
        L12:
            r0 = 0
            byte r0 = kotlin.UByteArray.m6699getw2LRezQ(r7, r0)
            int r1 = kotlin.collections.ArraysKt.getLastIndex(r7)
            if (r1 != 0) goto L22
        L1d:
            kotlin.UByte r7 = kotlin.UByte.m6634boximpl(r0)
            goto L4a
        L22:
            kotlin.UByte r2 = kotlin.UByte.m6634boximpl(r0)
            java.lang.Object r2 = r8.invoke(r2)
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            r3 = 1
            if (r3 > r1) goto L1d
        L2f:
            byte r4 = kotlin.UByteArray.m6699getw2LRezQ(r7, r3)
            kotlin.UByte r5 = kotlin.UByte.m6634boximpl(r4)
            java.lang.Object r5 = r8.invoke(r5)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            int r6 = r2.compareTo(r5)
            if (r6 >= 0) goto L45
            r0 = r4
            r2 = r5
        L45:
            if (r3 == r1) goto L1d
            int r3 = r3 + 1
            goto L2f
        L4a:
            return r7
    }

    @kotlin.Deprecated(message = "Use maxByOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.maxByOrNull(selector)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: maxBy-MShoTSo  reason: not valid java name */
    private static final /* synthetic */ <R extends java.lang.Comparable<? super R>> kotlin.ULong m7112maxByMShoTSo(long[] r9, kotlin.jvm.functions.Function1<? super kotlin.ULong, ? extends R> r10) {
            java.lang.String r0 = "$this$maxBy"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = kotlin.ULongArray.m6860isEmptyimpl(r9)
            if (r0 == 0) goto L12
            r9 = 0
            goto L4a
        L12:
            r0 = 0
            long r0 = kotlin.ULongArray.m6857getsVKNKU(r9, r0)
            int r2 = kotlin.collections.ArraysKt.getLastIndex(r9)
            if (r2 != 0) goto L22
        L1d:
            kotlin.ULong r9 = kotlin.ULong.m6791boximpl(r0)
            goto L4a
        L22:
            kotlin.ULong r3 = kotlin.ULong.m6791boximpl(r0)
            java.lang.Object r3 = r10.invoke(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = 1
            if (r4 > r2) goto L1d
        L2f:
            long r5 = kotlin.ULongArray.m6857getsVKNKU(r9, r4)
            kotlin.ULong r7 = kotlin.ULong.m6791boximpl(r5)
            java.lang.Object r7 = r10.invoke(r7)
            java.lang.Comparable r7 = (java.lang.Comparable) r7
            int r8 = r3.compareTo(r7)
            if (r8 >= 0) goto L45
            r0 = r5
            r3 = r7
        L45:
            if (r4 == r2) goto L1d
            int r4 = r4 + 1
            goto L2f
        L4a:
            return r9
    }

    @kotlin.Deprecated(message = "Use maxByOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.maxByOrNull(selector)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: maxBy-jgv0xPQ  reason: not valid java name */
    private static final /* synthetic */ <R extends java.lang.Comparable<? super R>> kotlin.UInt m7113maxByjgv0xPQ(int[] r7, kotlin.jvm.functions.Function1<? super kotlin.UInt, ? extends R> r8) {
            java.lang.String r0 = "$this$maxBy"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = kotlin.UIntArray.m6781isEmptyimpl(r7)
            if (r0 == 0) goto L12
            r7 = 0
            goto L4a
        L12:
            r0 = 0
            int r0 = kotlin.UIntArray.m6778getpVg5ArA(r7, r0)
            int r1 = kotlin.collections.ArraysKt.getLastIndex(r7)
            if (r1 != 0) goto L22
        L1d:
            kotlin.UInt r7 = kotlin.UInt.m6712boximpl(r0)
            goto L4a
        L22:
            kotlin.UInt r2 = kotlin.UInt.m6712boximpl(r0)
            java.lang.Object r2 = r8.invoke(r2)
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            r3 = 1
            if (r3 > r1) goto L1d
        L2f:
            int r4 = kotlin.UIntArray.m6778getpVg5ArA(r7, r3)
            kotlin.UInt r5 = kotlin.UInt.m6712boximpl(r4)
            java.lang.Object r5 = r8.invoke(r5)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            int r6 = r2.compareTo(r5)
            if (r6 >= 0) goto L45
            r0 = r4
            r2 = r5
        L45:
            if (r3 == r1) goto L1d
            int r3 = r3 + 1
            goto L2f
        L4a:
            return r7
    }

    @kotlin.Deprecated(message = "Use maxByOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.maxByOrNull(selector)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: maxBy-xTcfx_M  reason: not valid java name */
    private static final /* synthetic */ <R extends java.lang.Comparable<? super R>> kotlin.UShort m7114maxByxTcfx_M(short[] r7, kotlin.jvm.functions.Function1<? super kotlin.UShort, ? extends R> r8) {
            java.lang.String r0 = "$this$maxBy"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = kotlin.UShortArray.m6965isEmptyimpl(r7)
            if (r0 == 0) goto L12
            r7 = 0
            goto L4a
        L12:
            r0 = 0
            short r0 = kotlin.UShortArray.m6962getMh2AYeg(r7, r0)
            int r1 = kotlin.collections.ArraysKt.getLastIndex(r7)
            if (r1 != 0) goto L22
        L1d:
            kotlin.UShort r7 = kotlin.UShort.m6898boximpl(r0)
            goto L4a
        L22:
            kotlin.UShort r2 = kotlin.UShort.m6898boximpl(r0)
            java.lang.Object r2 = r8.invoke(r2)
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            r3 = 1
            if (r3 > r1) goto L1d
        L2f:
            short r4 = kotlin.UShortArray.m6962getMh2AYeg(r7, r3)
            kotlin.UShort r5 = kotlin.UShort.m6898boximpl(r4)
            java.lang.Object r5 = r8.invoke(r5)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            int r6 = r2.compareTo(r5)
            if (r6 >= 0) goto L45
            r0 = r4
            r2 = r5
        L45:
            if (r3 == r1) goto L1d
            int r3 = r3 + 1
            goto L2f
        L4a:
            return r7
    }

    @kotlin.Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: maxWith-XMRcp5o  reason: not valid java name */
    public static final /* synthetic */ kotlin.UByte m7115maxWithXMRcp5o(byte[] r1, java.util.Comparator r2) {
            java.lang.String r0 = "$this$maxWith"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "comparator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.UByte r1 = kotlin.collections.unsigned.UArraysKt.m7483maxWithOrNullXMRcp5o(r1, r2)
            return r1
    }

    @kotlin.Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: maxWith-YmdZ_VM  reason: not valid java name */
    public static final /* synthetic */ kotlin.UInt m7116maxWithYmdZ_VM(int[] r1, java.util.Comparator r2) {
            java.lang.String r0 = "$this$maxWith"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "comparator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.UInt r1 = kotlin.collections.unsigned.UArraysKt.m7484maxWithOrNullYmdZ_VM(r1, r2)
            return r1
    }

    @kotlin.Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: maxWith-eOHTfZs  reason: not valid java name */
    public static final /* synthetic */ kotlin.UShort m7117maxWitheOHTfZs(short[] r1, java.util.Comparator r2) {
            java.lang.String r0 = "$this$maxWith"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "comparator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.UShort r1 = kotlin.collections.unsigned.UArraysKt.m7485maxWithOrNulleOHTfZs(r1, r2)
            return r1
    }

    @kotlin.Deprecated(message = "Use maxWithOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: maxWith-zrEWJaI  reason: not valid java name */
    public static final /* synthetic */ kotlin.ULong m7118maxWithzrEWJaI(long[] r1, java.util.Comparator r2) {
            java.lang.String r0 = "$this$maxWith"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "comparator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.ULong r1 = kotlin.collections.unsigned.UArraysKt.m7486maxWithOrNullzrEWJaI(r1, r2)
            return r1
    }

    @kotlin.Deprecated(message = "Use minOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minOrNull()", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: min--ajY-9A  reason: not valid java name */
    public static final /* synthetic */ kotlin.UInt m7119minajY9A(int[] r1) {
            java.lang.String r0 = "$this$min"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.UInt r1 = kotlin.collections.unsigned.UArraysKt.m7531minOrNullajY9A(r1)
            return r1
    }

    @kotlin.Deprecated(message = "Use minOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minOrNull()", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: min-GBYM_sE  reason: not valid java name */
    public static final /* synthetic */ kotlin.UByte m7120minGBYM_sE(byte[] r1) {
            java.lang.String r0 = "$this$min"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.UByte r1 = kotlin.collections.unsigned.UArraysKt.m7532minOrNullGBYM_sE(r1)
            return r1
    }

    @kotlin.Deprecated(message = "Use minOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minOrNull()", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: min-QwZRm1k  reason: not valid java name */
    public static final /* synthetic */ kotlin.ULong m7121minQwZRm1k(long[] r1) {
            java.lang.String r0 = "$this$min"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.ULong r1 = kotlin.collections.unsigned.UArraysKt.m7533minOrNullQwZRm1k(r1)
            return r1
    }

    @kotlin.Deprecated(message = "Use minOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minOrNull()", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: min-rL5Bavg  reason: not valid java name */
    public static final /* synthetic */ kotlin.UShort m7122minrL5Bavg(short[] r1) {
            java.lang.String r0 = "$this$min"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.UShort r1 = kotlin.collections.unsigned.UArraysKt.m7534minOrNullrL5Bavg(r1)
            return r1
    }

    @kotlin.Deprecated(message = "Use minByOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minByOrNull(selector)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: minBy-JOV_ifY  reason: not valid java name */
    private static final /* synthetic */ <R extends java.lang.Comparable<? super R>> kotlin.UByte m7123minByJOV_ifY(byte[] r7, kotlin.jvm.functions.Function1<? super kotlin.UByte, ? extends R> r8) {
            java.lang.String r0 = "$this$minBy"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = kotlin.UByteArray.m6702isEmptyimpl(r7)
            if (r0 == 0) goto L12
            r7 = 0
            goto L4a
        L12:
            r0 = 0
            byte r0 = kotlin.UByteArray.m6699getw2LRezQ(r7, r0)
            int r1 = kotlin.collections.ArraysKt.getLastIndex(r7)
            if (r1 != 0) goto L22
        L1d:
            kotlin.UByte r7 = kotlin.UByte.m6634boximpl(r0)
            goto L4a
        L22:
            kotlin.UByte r2 = kotlin.UByte.m6634boximpl(r0)
            java.lang.Object r2 = r8.invoke(r2)
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            r3 = 1
            if (r3 > r1) goto L1d
        L2f:
            byte r4 = kotlin.UByteArray.m6699getw2LRezQ(r7, r3)
            kotlin.UByte r5 = kotlin.UByte.m6634boximpl(r4)
            java.lang.Object r5 = r8.invoke(r5)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            int r6 = r2.compareTo(r5)
            if (r6 <= 0) goto L45
            r0 = r4
            r2 = r5
        L45:
            if (r3 == r1) goto L1d
            int r3 = r3 + 1
            goto L2f
        L4a:
            return r7
    }

    @kotlin.Deprecated(message = "Use minByOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minByOrNull(selector)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: minBy-MShoTSo  reason: not valid java name */
    private static final /* synthetic */ <R extends java.lang.Comparable<? super R>> kotlin.ULong m7124minByMShoTSo(long[] r9, kotlin.jvm.functions.Function1<? super kotlin.ULong, ? extends R> r10) {
            java.lang.String r0 = "$this$minBy"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = kotlin.ULongArray.m6860isEmptyimpl(r9)
            if (r0 == 0) goto L12
            r9 = 0
            goto L4a
        L12:
            r0 = 0
            long r0 = kotlin.ULongArray.m6857getsVKNKU(r9, r0)
            int r2 = kotlin.collections.ArraysKt.getLastIndex(r9)
            if (r2 != 0) goto L22
        L1d:
            kotlin.ULong r9 = kotlin.ULong.m6791boximpl(r0)
            goto L4a
        L22:
            kotlin.ULong r3 = kotlin.ULong.m6791boximpl(r0)
            java.lang.Object r3 = r10.invoke(r3)
            java.lang.Comparable r3 = (java.lang.Comparable) r3
            r4 = 1
            if (r4 > r2) goto L1d
        L2f:
            long r5 = kotlin.ULongArray.m6857getsVKNKU(r9, r4)
            kotlin.ULong r7 = kotlin.ULong.m6791boximpl(r5)
            java.lang.Object r7 = r10.invoke(r7)
            java.lang.Comparable r7 = (java.lang.Comparable) r7
            int r8 = r3.compareTo(r7)
            if (r8 <= 0) goto L45
            r0 = r5
            r3 = r7
        L45:
            if (r4 == r2) goto L1d
            int r4 = r4 + 1
            goto L2f
        L4a:
            return r9
    }

    @kotlin.Deprecated(message = "Use minByOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minByOrNull(selector)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: minBy-jgv0xPQ  reason: not valid java name */
    private static final /* synthetic */ <R extends java.lang.Comparable<? super R>> kotlin.UInt m7125minByjgv0xPQ(int[] r7, kotlin.jvm.functions.Function1<? super kotlin.UInt, ? extends R> r8) {
            java.lang.String r0 = "$this$minBy"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = kotlin.UIntArray.m6781isEmptyimpl(r7)
            if (r0 == 0) goto L12
            r7 = 0
            goto L4a
        L12:
            r0 = 0
            int r0 = kotlin.UIntArray.m6778getpVg5ArA(r7, r0)
            int r1 = kotlin.collections.ArraysKt.getLastIndex(r7)
            if (r1 != 0) goto L22
        L1d:
            kotlin.UInt r7 = kotlin.UInt.m6712boximpl(r0)
            goto L4a
        L22:
            kotlin.UInt r2 = kotlin.UInt.m6712boximpl(r0)
            java.lang.Object r2 = r8.invoke(r2)
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            r3 = 1
            if (r3 > r1) goto L1d
        L2f:
            int r4 = kotlin.UIntArray.m6778getpVg5ArA(r7, r3)
            kotlin.UInt r5 = kotlin.UInt.m6712boximpl(r4)
            java.lang.Object r5 = r8.invoke(r5)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            int r6 = r2.compareTo(r5)
            if (r6 <= 0) goto L45
            r0 = r4
            r2 = r5
        L45:
            if (r3 == r1) goto L1d
            int r3 = r3 + 1
            goto L2f
        L4a:
            return r7
    }

    @kotlin.Deprecated(message = "Use minByOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minByOrNull(selector)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: minBy-xTcfx_M  reason: not valid java name */
    private static final /* synthetic */ <R extends java.lang.Comparable<? super R>> kotlin.UShort m7126minByxTcfx_M(short[] r7, kotlin.jvm.functions.Function1<? super kotlin.UShort, ? extends R> r8) {
            java.lang.String r0 = "$this$minBy"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = kotlin.UShortArray.m6965isEmptyimpl(r7)
            if (r0 == 0) goto L12
            r7 = 0
            goto L4a
        L12:
            r0 = 0
            short r0 = kotlin.UShortArray.m6962getMh2AYeg(r7, r0)
            int r1 = kotlin.collections.ArraysKt.getLastIndex(r7)
            if (r1 != 0) goto L22
        L1d:
            kotlin.UShort r7 = kotlin.UShort.m6898boximpl(r0)
            goto L4a
        L22:
            kotlin.UShort r2 = kotlin.UShort.m6898boximpl(r0)
            java.lang.Object r2 = r8.invoke(r2)
            java.lang.Comparable r2 = (java.lang.Comparable) r2
            r3 = 1
            if (r3 > r1) goto L1d
        L2f:
            short r4 = kotlin.UShortArray.m6962getMh2AYeg(r7, r3)
            kotlin.UShort r5 = kotlin.UShort.m6898boximpl(r4)
            java.lang.Object r5 = r8.invoke(r5)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            int r6 = r2.compareTo(r5)
            if (r6 <= 0) goto L45
            r0 = r4
            r2 = r5
        L45:
            if (r3 == r1) goto L1d
            int r3 = r3 + 1
            goto L2f
        L4a:
            return r7
    }

    @kotlin.Deprecated(message = "Use minWithOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minWithOrNull(comparator)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: minWith-XMRcp5o  reason: not valid java name */
    public static final /* synthetic */ kotlin.UByte m7127minWithXMRcp5o(byte[] r1, java.util.Comparator r2) {
            java.lang.String r0 = "$this$minWith"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "comparator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.UByte r1 = kotlin.collections.unsigned.UArraysKt.m7539minWithOrNullXMRcp5o(r1, r2)
            return r1
    }

    @kotlin.Deprecated(message = "Use minWithOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minWithOrNull(comparator)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: minWith-YmdZ_VM  reason: not valid java name */
    public static final /* synthetic */ kotlin.UInt m7128minWithYmdZ_VM(int[] r1, java.util.Comparator r2) {
            java.lang.String r0 = "$this$minWith"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "comparator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.UInt r1 = kotlin.collections.unsigned.UArraysKt.m7540minWithOrNullYmdZ_VM(r1, r2)
            return r1
    }

    @kotlin.Deprecated(message = "Use minWithOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minWithOrNull(comparator)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: minWith-eOHTfZs  reason: not valid java name */
    public static final /* synthetic */ kotlin.UShort m7129minWitheOHTfZs(short[] r1, java.util.Comparator r2) {
            java.lang.String r0 = "$this$minWith"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "comparator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.UShort r1 = kotlin.collections.unsigned.UArraysKt.m7541minWithOrNulleOHTfZs(r1, r2)
            return r1
    }

    @kotlin.Deprecated(message = "Use minWithOrNull instead.", replaceWith = @kotlin.ReplaceWith(expression = "this.minWithOrNull(comparator)", imports = {}))
    @kotlin.DeprecatedSinceKotlin(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* renamed from: minWith-zrEWJaI  reason: not valid java name */
    public static final /* synthetic */ kotlin.ULong m7130minWithzrEWJaI(long[] r1, java.util.Comparator r2) {
            java.lang.String r0 = "$this$minWith"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "comparator"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.ULong r1 = kotlin.collections.unsigned.UArraysKt.m7542minWithOrNullzrEWJaI(r1, r2)
            return r1
    }

    private static final java.math.BigDecimal sumOfBigDecimal(byte[] r4, kotlin.jvm.functions.Function1<? super kotlin.UByte, ? extends java.math.BigDecimal> r5) {
            java.lang.String r0 = "$this$sumOf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 0
            java.math.BigDecimal r0 = java.math.BigDecimal.valueOf(r0)
            java.lang.String r1 = "valueOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r1 = kotlin.UByteArray.m6700getSizeimpl(r4)
            r2 = 0
        L1a:
            if (r2 >= r1) goto L36
            byte r3 = kotlin.UByteArray.m6699getw2LRezQ(r4, r2)
            kotlin.UByte r3 = kotlin.UByte.m6634boximpl(r3)
            java.lang.Object r3 = r5.invoke(r3)
            java.math.BigDecimal r3 = (java.math.BigDecimal) r3
            java.math.BigDecimal r0 = r0.add(r3)
            java.lang.String r3 = "add(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r2 = r2 + 1
            goto L1a
        L36:
            return r0
    }

    private static final java.math.BigDecimal sumOfBigDecimal(int[] r4, kotlin.jvm.functions.Function1<? super kotlin.UInt, ? extends java.math.BigDecimal> r5) {
            java.lang.String r0 = "$this$sumOf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 0
            java.math.BigDecimal r0 = java.math.BigDecimal.valueOf(r0)
            java.lang.String r1 = "valueOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r1 = kotlin.UIntArray.m6779getSizeimpl(r4)
            r2 = 0
        L1a:
            if (r2 >= r1) goto L36
            int r3 = kotlin.UIntArray.m6778getpVg5ArA(r4, r2)
            kotlin.UInt r3 = kotlin.UInt.m6712boximpl(r3)
            java.lang.Object r3 = r5.invoke(r3)
            java.math.BigDecimal r3 = (java.math.BigDecimal) r3
            java.math.BigDecimal r0 = r0.add(r3)
            java.lang.String r3 = "add(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r2 = r2 + 1
            goto L1a
        L36:
            return r0
    }

    private static final java.math.BigDecimal sumOfBigDecimal(long[] r5, kotlin.jvm.functions.Function1<? super kotlin.ULong, ? extends java.math.BigDecimal> r6) {
            java.lang.String r0 = "$this$sumOf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = 0
            java.math.BigDecimal r0 = java.math.BigDecimal.valueOf(r0)
            java.lang.String r1 = "valueOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r1 = kotlin.ULongArray.m6858getSizeimpl(r5)
            r2 = 0
        L1a:
            if (r2 >= r1) goto L36
            long r3 = kotlin.ULongArray.m6857getsVKNKU(r5, r2)
            kotlin.ULong r3 = kotlin.ULong.m6791boximpl(r3)
            java.lang.Object r3 = r6.invoke(r3)
            java.math.BigDecimal r3 = (java.math.BigDecimal) r3
            java.math.BigDecimal r0 = r0.add(r3)
            java.lang.String r3 = "add(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r2 = r2 + 1
            goto L1a
        L36:
            return r0
    }

    private static final java.math.BigDecimal sumOfBigDecimal(short[] r4, kotlin.jvm.functions.Function1<? super kotlin.UShort, ? extends java.math.BigDecimal> r5) {
            java.lang.String r0 = "$this$sumOf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 0
            java.math.BigDecimal r0 = java.math.BigDecimal.valueOf(r0)
            java.lang.String r1 = "valueOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r1 = kotlin.UShortArray.m6963getSizeimpl(r4)
            r2 = 0
        L1a:
            if (r2 >= r1) goto L36
            short r3 = kotlin.UShortArray.m6962getMh2AYeg(r4, r2)
            kotlin.UShort r3 = kotlin.UShort.m6898boximpl(r3)
            java.lang.Object r3 = r5.invoke(r3)
            java.math.BigDecimal r3 = (java.math.BigDecimal) r3
            java.math.BigDecimal r0 = r0.add(r3)
            java.lang.String r3 = "add(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r2 = r2 + 1
            goto L1a
        L36:
            return r0
    }

    private static final java.math.BigInteger sumOfBigInteger(byte[] r4, kotlin.jvm.functions.Function1<? super kotlin.UByte, ? extends java.math.BigInteger> r5) {
            java.lang.String r0 = "$this$sumOf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 0
            java.math.BigInteger r0 = java.math.BigInteger.valueOf(r0)
            java.lang.String r1 = "valueOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r1 = kotlin.UByteArray.m6700getSizeimpl(r4)
            r2 = 0
        L1a:
            if (r2 >= r1) goto L36
            byte r3 = kotlin.UByteArray.m6699getw2LRezQ(r4, r2)
            kotlin.UByte r3 = kotlin.UByte.m6634boximpl(r3)
            java.lang.Object r3 = r5.invoke(r3)
            java.math.BigInteger r3 = (java.math.BigInteger) r3
            java.math.BigInteger r0 = r0.add(r3)
            java.lang.String r3 = "add(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r2 = r2 + 1
            goto L1a
        L36:
            return r0
    }

    private static final java.math.BigInteger sumOfBigInteger(int[] r4, kotlin.jvm.functions.Function1<? super kotlin.UInt, ? extends java.math.BigInteger> r5) {
            java.lang.String r0 = "$this$sumOf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 0
            java.math.BigInteger r0 = java.math.BigInteger.valueOf(r0)
            java.lang.String r1 = "valueOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r1 = kotlin.UIntArray.m6779getSizeimpl(r4)
            r2 = 0
        L1a:
            if (r2 >= r1) goto L36
            int r3 = kotlin.UIntArray.m6778getpVg5ArA(r4, r2)
            kotlin.UInt r3 = kotlin.UInt.m6712boximpl(r3)
            java.lang.Object r3 = r5.invoke(r3)
            java.math.BigInteger r3 = (java.math.BigInteger) r3
            java.math.BigInteger r0 = r0.add(r3)
            java.lang.String r3 = "add(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r2 = r2 + 1
            goto L1a
        L36:
            return r0
    }

    private static final java.math.BigInteger sumOfBigInteger(long[] r5, kotlin.jvm.functions.Function1<? super kotlin.ULong, ? extends java.math.BigInteger> r6) {
            java.lang.String r0 = "$this$sumOf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r0 = 0
            java.math.BigInteger r0 = java.math.BigInteger.valueOf(r0)
            java.lang.String r1 = "valueOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r1 = kotlin.ULongArray.m6858getSizeimpl(r5)
            r2 = 0
        L1a:
            if (r2 >= r1) goto L36
            long r3 = kotlin.ULongArray.m6857getsVKNKU(r5, r2)
            kotlin.ULong r3 = kotlin.ULong.m6791boximpl(r3)
            java.lang.Object r3 = r6.invoke(r3)
            java.math.BigInteger r3 = (java.math.BigInteger) r3
            java.math.BigInteger r0 = r0.add(r3)
            java.lang.String r3 = "add(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r2 = r2 + 1
            goto L1a
        L36:
            return r0
    }

    private static final java.math.BigInteger sumOfBigInteger(short[] r4, kotlin.jvm.functions.Function1<? super kotlin.UShort, ? extends java.math.BigInteger> r5) {
            java.lang.String r0 = "$this$sumOf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "selector"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 0
            java.math.BigInteger r0 = java.math.BigInteger.valueOf(r0)
            java.lang.String r1 = "valueOf(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            int r1 = kotlin.UShortArray.m6963getSizeimpl(r4)
            r2 = 0
        L1a:
            if (r2 >= r1) goto L36
            short r3 = kotlin.UShortArray.m6962getMh2AYeg(r4, r2)
            kotlin.UShort r3 = kotlin.UShort.m6898boximpl(r3)
            java.lang.Object r3 = r5.invoke(r3)
            java.math.BigInteger r3 = (java.math.BigInteger) r3
            java.math.BigInteger r0 = r0.add(r3)
            java.lang.String r3 = "add(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            int r2 = r2 + 1
            goto L1a
        L36:
            return r0
    }
}
