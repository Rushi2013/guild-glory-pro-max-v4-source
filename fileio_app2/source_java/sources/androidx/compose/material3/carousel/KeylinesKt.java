package androidx.compose.material3.carousel;
/* compiled from: Keylines.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a \u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002\u001a0\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\fH\u0000\u001aD\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u0001H\u0000\u001a(\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u0001H\u0000¨\u0006\u0017"}, d2 = {"calculateMediumChildSize", "", "minimumMediumSize", "largeItemSize", "remainingSpace", "createLeftAlignedKeylineList", "Landroidx/compose/material3/carousel/KeylineList;", "carouselMainAxisSize", "itemSpacing", "leftAnchorSize", "rightAnchorSize", "arrangement", "Landroidx/compose/material3/carousel/Arrangement;", "multiBrowseKeylineList", "density", "Landroidx/compose/ui/unit/Density;", "preferredItemSize", "itemCount", "", "minSmallItemSize", "maxSmallItemSize", "uncontainedKeylineList", "itemSize", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class KeylinesKt {
    private static final float calculateMediumChildSize(float r1, float r2, float r3) {
            r0 = 1069547520(0x3fc00000, float:1.5)
            float r0 = r0 * r3
            float r1 = java.lang.Math.max(r0, r1)
            r0 = 1062836634(0x3f59999a, float:0.85)
            float r2 = r2 * r0
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 <= 0) goto L17
            r1 = 1067030938(0x3f99999a, float:1.2)
            float r3 = r3 * r1
            float r1 = java.lang.Math.max(r2, r3)
        L17:
            return r1
    }

    public static final androidx.compose.material3.carousel.KeylineList createLeftAlignedKeylineList(float r2, float r3, float r4, float r5, androidx.compose.material3.carousel.Arrangement r6) {
            androidx.compose.material3.carousel.CarouselAlignment$Companion r0 = androidx.compose.material3.carousel.CarouselAlignment.Companion
            int r0 = r0.m2558getStartNUL3oTo()
            androidx.compose.material3.carousel.KeylinesKt$createLeftAlignedKeylineList$1 r1 = new androidx.compose.material3.carousel.KeylinesKt$createLeftAlignedKeylineList$1
            r1.<init>(r4, r6, r5)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.material3.carousel.KeylineList r2 = androidx.compose.material3.carousel.KeylineListKt.m2567keylineListOfWNYm7Xg(r2, r3, r0, r1)
            return r2
    }

    public static final androidx.compose.material3.carousel.KeylineList multiBrowseKeylineList(androidx.compose.ui.unit.Density r21, float r22, float r23, float r24, int r25, float r26, float r27) {
            r11 = r22
            r0 = r23
            r12 = r25
            r13 = r26
            r14 = r27
            r1 = 0
            int r2 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r2 != 0) goto L10
            goto L14
        L10:
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 != 0) goto L19
        L14:
            androidx.compose.material3.carousel.KeylineList r0 = androidx.compose.material3.carousel.KeylineListKt.emptyKeylineList()
            return r0
        L19:
            r15 = 1
            int[] r1 = new int[r15]
            r2 = 0
            r1[r2] = r15
            int[] r8 = new int[]{r15, r2}
            float r16 = java.lang.Math.min(r0, r11)
            r0 = 1077936128(0x40400000, float:3.0)
            float r0 = r16 / r0
            float r17 = kotlin.ranges.RangesKt.coerceIn(r0, r13, r14)
            float r0 = r16 + r17
            r3 = 1073741824(0x40000000, float:2.0)
            float r18 = r0 / r3
            r0 = 2
            float r0 = (float) r0
            float r0 = r0 * r13
            int r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r0 >= 0) goto L42
            int[] r0 = new int[r15]
            r0[r2] = r2
            r6 = r0
            goto L43
        L42:
            r6 = r1
        L43:
            int r0 = kotlin.collections.ArraysKt.maxOrThrow(r8)
            float r0 = (float) r0
            float r0 = r0 * r18
            float r0 = r11 - r0
            int r1 = kotlin.collections.ArraysKt.maxOrThrow(r6)
            float r1 = (float) r1
            float r1 = r1 * r14
            float r0 = r0 - r1
            float r0 = r0 / r16
            double r0 = (double) r0
            double r0 = java.lang.Math.floor(r0)
            float r0 = (float) r0
            int r0 = (int) r0
            int r0 = java.lang.Math.max(r15, r0)
            float r1 = r11 / r16
            double r3 = (double) r1
            double r3 = java.lang.Math.ceil(r3)
            float r1 = (float) r3
            int r1 = (int) r1
            int r0 = r1 - r0
            int r0 = r0 + r15
            int[] r10 = new int[r0]
        L6e:
            if (r2 >= r0) goto L77
            int r3 = r1 - r2
            r10[r2] = r3
            int r2 = r2 + 1
            goto L6e
        L77:
            androidx.compose.material3.carousel.CarouselDefaults r0 = androidx.compose.material3.carousel.CarouselDefaults.INSTANCE
            float r0 = r0.m2559getAnchorSizeD9Ej5fM$material3_release()
            r1 = r21
            float r9 = r1.mo373toPx0680j_4(r0)
            androidx.compose.material3.carousel.Arrangement$Companion r0 = androidx.compose.material3.carousel.Arrangement.Companion
            r1 = r22
            r2 = r24
            r3 = r17
            r4 = r26
            r5 = r27
            r7 = r18
            r19 = r9
            r9 = r16
            r20 = r10
            androidx.compose.material3.carousel.Arrangement r0 = r0.findLowestCostArrangement(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 == 0) goto Ldd
            int r1 = r0.itemCount()
            if (r1 <= r12) goto Ldd
            int r1 = r0.itemCount()
            int r1 = r1 - r12
            int r2 = r0.getSmallCount()
            int r0 = r0.getMediumCount()
        Lb0:
            if (r1 <= 0) goto Lbe
            if (r2 <= 0) goto Lb7
            int r2 = r2 + (-1)
            goto Lbb
        Lb7:
            if (r0 <= r15) goto Lbb
            int r0 = r0 + (-1)
        Lbb:
            int r1 = r1 + (-1)
            goto Lb0
        Lbe:
            androidx.compose.material3.carousel.Arrangement$Companion r1 = androidx.compose.material3.carousel.Arrangement.Companion
            int[] r6 = new int[]{r2}
            int[] r8 = new int[]{r0}
            r0 = r1
            r1 = r22
            r2 = r24
            r3 = r17
            r4 = r26
            r5 = r27
            r7 = r18
            r9 = r16
            r10 = r20
            androidx.compose.material3.carousel.Arrangement r0 = r0.findLowestCostArrangement(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
        Ldd:
            if (r0 != 0) goto Le4
            androidx.compose.material3.carousel.KeylineList r0 = androidx.compose.material3.carousel.KeylineListKt.emptyKeylineList()
            return r0
        Le4:
            r1 = r24
            r2 = r19
            androidx.compose.material3.carousel.KeylineList r0 = createLeftAlignedKeylineList(r11, r1, r2, r2, r0)
            return r0
    }

    public static /* synthetic */ androidx.compose.material3.carousel.KeylineList multiBrowseKeylineList$default(androidx.compose.ui.unit.Density r7, float r8, float r9, float r10, int r11, float r12, float r13, int r14, java.lang.Object r15) {
            r15 = r14 & 32
            if (r15 == 0) goto Le
            androidx.compose.material3.carousel.CarouselDefaults r12 = androidx.compose.material3.carousel.CarouselDefaults.INSTANCE
            float r12 = r12.m2561getMinSmallItemSizeD9Ej5fM$material3_release()
            float r12 = r7.mo373toPx0680j_4(r12)
        Le:
            r5 = r12
            r12 = r14 & 64
            if (r12 == 0) goto L1d
            androidx.compose.material3.carousel.CarouselDefaults r12 = androidx.compose.material3.carousel.CarouselDefaults.INSTANCE
            float r12 = r12.m2560getMaxSmallItemSizeD9Ej5fM$material3_release()
            float r13 = r7.mo373toPx0680j_4(r12)
        L1d:
            r6 = r13
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            androidx.compose.material3.carousel.KeylineList r7 = multiBrowseKeylineList(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }

    public static final androidx.compose.material3.carousel.KeylineList uncontainedKeylineList(androidx.compose.ui.unit.Density r10, float r11, float r12, float r13) {
            r0 = 0
            int r1 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r1 != 0) goto L6
            goto La
        L6:
            int r1 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r1 != 0) goto Lf
        La:
            androidx.compose.material3.carousel.KeylineList r10 = androidx.compose.material3.carousel.KeylineListKt.emptyKeylineList()
            return r10
        Lf:
            float r1 = r12 + r13
            float r8 = java.lang.Math.min(r1, r11)
            float r1 = r11 / r8
            double r1 = (double) r1
            double r1 = java.lang.Math.floor(r1)
            float r1 = (float) r1
            int r1 = (int) r1
            r2 = 1
            int r9 = java.lang.Math.max(r2, r1)
            float r1 = (float) r9
            float r1 = r1 * r8
            float r1 = r11 - r1
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L2d
            r7 = r2
            goto L2f
        L2d:
            r0 = 0
            r7 = r0
        L2f:
            androidx.compose.material3.carousel.CarouselDefaults r0 = androidx.compose.material3.carousel.CarouselDefaults.INSTANCE
            float r0 = r0.m2559getAnchorSizeD9Ej5fM$material3_release()
            float r10 = r10.mo373toPx0680j_4(r0)
            float r0 = calculateMediumChildSize(r10, r8, r1)
            androidx.compose.material3.carousel.Arrangement r1 = new androidx.compose.material3.carousel.Arrangement
            r4 = 0
            r5 = 0
            r3 = 0
            r2 = r1
            r6 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            float r12 = java.lang.Math.min(r10, r12)
            r2 = 1056964608(0x3f000000, float:0.5)
            float r0 = r0 * r2
            float r12 = java.lang.Math.max(r12, r0)
            androidx.compose.material3.carousel.KeylineList r10 = createLeftAlignedKeylineList(r11, r13, r12, r10, r1)
            return r10
    }
}
