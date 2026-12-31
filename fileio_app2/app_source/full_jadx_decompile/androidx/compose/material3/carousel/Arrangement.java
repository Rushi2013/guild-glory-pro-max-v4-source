package androidx.compose.material3.carousel;
/* compiled from: Arrangement.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\u0006\u0010\u0018\u001a\u00020\u0003R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006\u001a"}, d2 = {"Landroidx/compose/material3/carousel/Arrangement;", "", "priority", "", "smallSize", "", "smallCount", "mediumSize", "mediumCount", "largeSize", "largeCount", "(IFIFIFI)V", "getLargeCount", "()I", "getLargeSize", "()F", "getMediumCount", "getMediumSize", "getSmallCount", "getSmallSize", "cost", "targetLargeSize", "isValid", "", "itemCount", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Arrangement {
    public static final int $stable = 0;
    public static final androidx.compose.material3.carousel.Arrangement.Companion Companion = null;
    private static final float MediumItemFlexPercentage = 0.1f;
    private final int largeCount;
    private final float largeSize;
    private final int mediumCount;
    private final float mediumSize;
    private final int priority;
    private final int smallCount;
    private final float smallSize;

    /* compiled from: Arrangement.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0002JX\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0013J`\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Landroidx/compose/material3/carousel/Arrangement$Companion;", "", "()V", "MediumItemFlexPercentage", "", "calculateLargeSize", "availableSpace", "smallCount", "", "smallSize", "mediumCount", "largeCount", "findLowestCostArrangement", "Landroidx/compose/material3/carousel/Arrangement;", "itemSpacing", "targetSmallSize", "minSmallSize", "maxSmallSize", "smallCounts", "", "targetMediumSize", "mediumCounts", "targetLargeSize", "largeCounts", "fit", "priority", "mediumSize", "largeSize", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        private final float calculateLargeSize(float r2, int r3, float r4, int r5, int r6) {
                r1 = this;
                float r3 = (float) r3
                float r5 = (float) r5
                r0 = 1073741824(0x40000000, float:2.0)
                float r5 = r5 / r0
                float r3 = r3 + r5
                float r3 = r3 * r4
                float r2 = r2 - r3
                float r3 = (float) r6
                float r3 = r3 + r5
                float r2 = r2 / r3
                return r2
        }

        private final androidx.compose.material3.carousel.Arrangement fit(int r14, float r15, float r16, int r17, float r18, float r19, float r20, int r21, float r22, int r23, float r24) {
                r13 = this;
                r6 = r17
                r7 = r21
                r8 = r23
                int r0 = r8 + r7
                int r0 = r0 + r6
                int r0 = r0 + (-1)
                float r0 = (float) r0
                float r0 = r0 * r16
                float r1 = r15 - r0
                float r0 = kotlin.ranges.RangesKt.coerceIn(r18, r19, r20)
                float r9 = (float) r8
                float r2 = r24 * r9
                float r10 = (float) r7
                float r3 = r22 * r10
                float r2 = r2 + r3
                float r3 = (float) r6
                float r4 = r0 * r3
                float r2 = r2 + r4
                float r2 = r1 - r2
                r11 = 0
                if (r6 <= 0) goto L31
                int r4 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
                if (r4 <= 0) goto L31
                float r2 = r2 / r3
                float r3 = r20 - r0
                float r2 = java.lang.Math.min(r2, r3)
            L2f:
                float r0 = r0 + r2
                goto L3f
            L31:
                if (r6 <= 0) goto L3f
                int r4 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
                if (r4 >= 0) goto L3f
                float r2 = r2 / r3
                float r3 = r19 - r0
                float r2 = java.lang.Math.max(r2, r3)
                goto L2f
            L3f:
                if (r6 <= 0) goto L43
                r12 = r0
                goto L44
            L43:
                r12 = r11
            L44:
                r0 = r13
                r2 = r17
                r3 = r12
                r4 = r21
                r5 = r23
                float r0 = r0.calculateLargeSize(r1, r2, r3, r4, r5)
                float r1 = r0 + r12
                r2 = 1073741824(0x40000000, float:2.0)
                float r1 = r1 / r2
                if (r7 <= 0) goto L7b
                int r2 = (r0 > r24 ? 1 : (r0 == r24 ? 0 : -1))
                if (r2 != 0) goto L5c
                goto L7b
            L5c:
                float r2 = r24 - r0
                float r2 = r2 * r9
                r3 = 1036831949(0x3dcccccd, float:0.1)
                float r3 = r3 * r1
                float r3 = r3 * r10
                float r4 = java.lang.Math.abs(r2)
                float r3 = java.lang.Math.min(r4, r3)
                int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
                if (r2 <= 0) goto L76
                float r2 = r3 / r10
                float r1 = r1 - r2
                float r3 = r3 / r9
                float r0 = r0 + r3
                goto L7b
            L76:
                float r2 = r3 / r10
                float r1 = r1 + r2
                float r3 = r3 / r9
                float r0 = r0 - r3
            L7b:
                r9 = r0
                r4 = r1
                androidx.compose.material3.carousel.Arrangement r10 = new androidx.compose.material3.carousel.Arrangement
                r0 = r10
                r1 = r14
                r2 = r12
                r3 = r17
                r5 = r21
                r6 = r9
                r7 = r23
                r0.<init>(r1, r2, r3, r4, r5, r6, r7)
                return r10
        }

        public final androidx.compose.material3.carousel.Arrangement findLowestCostArrangement(float r27, float r28, float r29, float r30, float r31, int[] r32, float r33, int[] r34, float r35, int[] r36) {
                r26 = this;
                r0 = r32
                r1 = r34
                r14 = r35
                r15 = r36
                int r13 = r15.length
                r2 = 0
                r3 = 1
                r16 = 0
                r12 = r16
            Lf:
                if (r12 >= r13) goto L93
                r17 = r15[r12]
                int r11 = r1.length
                r10 = r16
            L16:
                if (r10 >= r11) goto L89
                r18 = r1[r10]
                int r9 = r0.length
                r8 = r2
                r19 = r3
                r7 = r16
            L20:
                if (r7 >= r9) goto L78
                r6 = r0[r7]
                r2 = r26
                r3 = r19
                r4 = r27
                r5 = r28
                r20 = r7
                r7 = r29
                r0 = r8
                r8 = r30
                r21 = r9
                r9 = r31
                r22 = r10
                r10 = r18
                r23 = r11
                r11 = r33
                r24 = r12
                r12 = r17
                r25 = r13
                r13 = r35
                androidx.compose.material3.carousel.Arrangement r2 = r2.fit(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
                if (r0 == 0) goto L5c
                float r3 = androidx.compose.material3.carousel.Arrangement.access$cost(r2, r14)
                float r4 = androidx.compose.material3.carousel.Arrangement.access$cost(r0, r14)
                int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
                if (r3 >= 0) goto L5a
                goto L5c
            L5a:
                r8 = r0
                goto L67
            L5c:
                float r0 = androidx.compose.material3.carousel.Arrangement.access$cost(r2, r14)
                r3 = 0
                int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
                if (r0 != 0) goto L66
                return r2
            L66:
                r8 = r2
            L67:
                int r19 = r19 + 1
                int r7 = r20 + 1
                r0 = r32
                r9 = r21
                r10 = r22
                r11 = r23
                r12 = r24
                r13 = r25
                goto L20
            L78:
                r0 = r8
                r22 = r10
                r23 = r11
                r24 = r12
                r25 = r13
                int r10 = r22 + 1
                r2 = r0
                r3 = r19
                r0 = r32
                goto L16
            L89:
                r24 = r12
                r25 = r13
                int r12 = r24 + 1
                r0 = r32
                goto Lf
            L93:
                return r2
        }
    }

    static {
            androidx.compose.material3.carousel.Arrangement$Companion r0 = new androidx.compose.material3.carousel.Arrangement$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.material3.carousel.Arrangement.Companion = r0
            return
    }

    public Arrangement(int r1, float r2, int r3, float r4, int r5, float r6, int r7) {
            r0 = this;
            r0.<init>()
            r0.priority = r1
            r0.smallSize = r2
            r0.smallCount = r3
            r0.mediumSize = r4
            r0.mediumCount = r5
            r0.largeSize = r6
            r0.largeCount = r7
            return
    }

    public static final /* synthetic */ float access$cost(androidx.compose.material3.carousel.Arrangement r0, float r1) {
            float r0 = r0.cost(r1)
            return r0
    }

    private final float cost(float r2) {
            r1 = this;
            boolean r0 = r1.isValid()
            if (r0 != 0) goto La
            r2 = 2139095039(0x7f7fffff, float:3.4028235E38)
            return r2
        La:
            float r0 = r1.largeSize
            float r2 = r2 - r0
            float r2 = java.lang.Math.abs(r2)
            int r0 = r1.priority
            float r0 = (float) r0
            float r2 = r2 * r0
            return r2
    }

    private final boolean isValid() {
            r4 = this;
            int r0 = r4.largeCount
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L1e
            int r3 = r4.smallCount
            if (r3 <= 0) goto L1e
            int r3 = r4.mediumCount
            if (r3 <= 0) goto L1e
            float r0 = r4.largeSize
            float r3 = r4.mediumSize
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L1d
            float r0 = r4.smallSize
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L1d
            r1 = r2
        L1d:
            return r1
        L1e:
            if (r0 <= 0) goto L2e
            int r0 = r4.smallCount
            if (r0 <= 0) goto L2e
            float r0 = r4.largeSize
            float r3 = r4.smallSize
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L2d
            r1 = r2
        L2d:
            return r1
        L2e:
            return r2
    }

    public final int getLargeCount() {
            r1 = this;
            int r0 = r1.largeCount
            return r0
    }

    public final float getLargeSize() {
            r1 = this;
            float r0 = r1.largeSize
            return r0
    }

    public final int getMediumCount() {
            r1 = this;
            int r0 = r1.mediumCount
            return r0
    }

    public final float getMediumSize() {
            r1 = this;
            float r0 = r1.mediumSize
            return r0
    }

    public final int getSmallCount() {
            r1 = this;
            int r0 = r1.smallCount
            return r0
    }

    public final float getSmallSize() {
            r1 = this;
            float r0 = r1.smallSize
            return r0
    }

    public final int itemCount() {
            r2 = this;
            int r0 = r2.largeCount
            int r1 = r2.mediumCount
            int r0 = r0 + r1
            int r1 = r2.smallCount
            int r0 = r0 + r1
            return r0
    }
}
