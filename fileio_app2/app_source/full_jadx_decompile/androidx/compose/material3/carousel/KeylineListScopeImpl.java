package androidx.compose.material3.carousel;
/* compiled from: KeylineList.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001:\u0001#B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0010H\u0016JT\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0012H\u0002J(\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u001bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ&\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006J\b\u0010\u001f\u001a\u00020\u0004H\u0002J\u0018\u0010 \u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0002J \u0010\"\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, d2 = {"Landroidx/compose/material3/carousel/KeylineListScopeImpl;", "Landroidx/compose/material3/carousel/KeylineListScope;", "()V", "firstFocalIndex", "", "focalItemSize", "", "pivotIndex", "pivotOffset", "tmpKeylines", "", "Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;", "add", "", "size", "isAnchor", "", "createKeylinesWithPivot", "", "Landroidx/compose/material3/carousel/Keyline;", "lastFocalIndex", "itemMainAxisSize", "carouselMainAxisSize", "itemSpacing", "createWithAlignment", "Landroidx/compose/material3/carousel/KeylineList;", "carouselAlignment", "Landroidx/compose/material3/carousel/CarouselAlignment;", "createWithAlignment-waks0t8", "(FFI)Landroidx/compose/material3/carousel/KeylineList;", "createWithPivot", "findLastFocalIndex", "isCutoffLeft", "offset", "isCutoffRight", "TmpKeyline", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class KeylineListScopeImpl implements androidx.compose.material3.carousel.KeylineListScope {
    private int firstFocalIndex;
    private float focalItemSize;
    private int pivotIndex;
    private float pivotOffset;
    private final java.util.List<androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline> tmpKeylines;

    /* compiled from: KeylineList.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/carousel/KeylineListScopeImpl$TmpKeyline;", "", "size", "", "isAnchor", "", "(FZ)V", "()Z", "getSize", "()F", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class TmpKeyline {
        private final boolean isAnchor;
        private final float size;

        public TmpKeyline(float r1, boolean r2) {
                r0 = this;
                r0.<init>()
                r0.size = r1
                r0.isAnchor = r2
                return
        }

        public static /* synthetic */ androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline copy$default(androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline r0, float r1, boolean r2, int r3, java.lang.Object r4) {
                r4 = r3 & 1
                if (r4 == 0) goto L6
                float r1 = r0.size
            L6:
                r3 = r3 & 2
                if (r3 == 0) goto Lc
                boolean r2 = r0.isAnchor
            Lc:
                androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline r0 = r0.copy(r1, r2)
                return r0
        }

        public final float component1() {
                r1 = this;
                float r0 = r1.size
                return r0
        }

        public final boolean component2() {
                r1 = this;
                boolean r0 = r1.isAnchor
                return r0
        }

        public final androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline copy(float r2, boolean r3) {
                r1 = this;
                androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline r0 = new androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline
                r0.<init>(r2, r3)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline r5 = (androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline) r5
                float r1 = r4.size
                float r3 = r5.size
                int r1 = java.lang.Float.compare(r1, r3)
                if (r1 == 0) goto L17
                return r2
            L17:
                boolean r1 = r4.isAnchor
                boolean r5 = r5.isAnchor
                if (r1 == r5) goto L1e
                return r2
            L1e:
                return r0
        }

        public final float getSize() {
                r1 = this;
                float r0 = r1.size
                return r0
        }

        public int hashCode() {
                r2 = this;
                float r0 = r2.size
                int r0 = java.lang.Float.hashCode(r0)
                int r0 = r0 * 31
                boolean r1 = r2.isAnchor
                int r1 = java.lang.Boolean.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public final boolean isAnchor() {
                r1 = this;
                boolean r0 = r1.isAnchor
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "TmpKeyline(size="
                r0.<init>(r1)
                float r1 = r2.size
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", isAnchor="
                java.lang.StringBuilder r0 = r0.append(r1)
                boolean r1 = r2.isAnchor
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    public KeylineListScopeImpl() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.firstFocalIndex = r0
            r1.pivotIndex = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r1.tmpKeylines = r0
            return
    }

    private final java.util.List<androidx.compose.material3.carousel.Keyline> createKeylinesWithPivot(int r29, float r30, int r31, int r32, float r33, float r34, float r35, java.util.List<androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline> r36) {
            r28 = this;
            r0 = r28
            r1 = r29
            r10 = r30
            r11 = r31
            r12 = r32
            r13 = r34
            r14 = r36
            java.lang.Object r2 = r14.get(r1)
            androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline r2 = (androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r15 = r3
            java.util.List r15 = (java.util.List) r15
            float r3 = r2.getSize()
            boolean r3 = r0.isCutoffLeft(r3, r10)
            r16 = 0
            r9 = 2
            if (r3 == 0) goto L34
            float r3 = r2.getSize()
            float r4 = (float) r9
            float r3 = r3 / r4
            float r3 = r10 - r3
        L31:
            r17 = r3
            goto L49
        L34:
            float r3 = r2.getSize()
            boolean r3 = r0.isCutoffRight(r3, r10, r13)
            if (r3 == 0) goto L47
            float r3 = r2.getSize()
            float r4 = (float) r9
            float r3 = r3 / r4
            float r3 = r3 + r10
            float r3 = r3 - r13
            goto L31
        L47:
            r17 = r16
        L49:
            androidx.compose.material3.carousel.Keyline r8 = new androidx.compose.material3.carousel.Keyline
            float r3 = r2.getSize()
            r18 = 1
            r7 = 0
            if (r11 > r1) goto L59
            if (r1 > r12) goto L59
            r6 = r18
            goto L5a
        L59:
            r6 = r7
        L5a:
            boolean r19 = r2.isAnchor()
            r20 = 1
            r2 = r8
            r4 = r30
            r5 = r30
            r13 = r7
            r7 = r19
            r13 = r8
            r8 = r20
            r12 = r9
            r9 = r17
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            r15.add(r13)
            float r2 = (float) r12
            float r3 = r33 / r2
            float r4 = r10 - r3
            float r4 = r4 - r35
            int r5 = r1 + (-1)
            r6 = 0
            kotlin.ranges.IntProgression r5 = kotlin.ranges.RangesKt.downTo(r5, r6)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
            r6 = r4
        L89:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto Lec
            r7 = r5
            kotlin.collections.IntIterator r7 = (kotlin.collections.IntIterator) r7
            int r7 = r7.nextInt()
            java.lang.Object r8 = r14.get(r7)
            androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline r8 = (androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline) r8
            float r9 = r8.getSize()
            float r9 = r9 / r2
            float r9 = r4 - r9
            float r23 = r6 - r3
            float r12 = r8.getSize()
            boolean r12 = r0.isCutoffLeft(r12, r9)
            if (r12 == 0) goto Lbd
            float r12 = r8.getSize()
            float r12 = r12 / r2
            float r12 = r9 - r12
            float r12 = java.lang.Math.abs(r12)
            r27 = r12
            goto Lbf
        Lbd:
            r27 = r16
        Lbf:
            androidx.compose.material3.carousel.Keyline r12 = new androidx.compose.material3.carousel.Keyline
            float r21 = r8.getSize()
            r13 = r32
            if (r11 > r7) goto Lce
            if (r7 > r13) goto Lce
            r24 = r18
            goto Ld0
        Lce:
            r24 = 0
        Ld0:
            boolean r25 = r8.isAnchor()
            r26 = 0
            r20 = r12
            r22 = r9
            r20.<init>(r21, r22, r23, r24, r25, r26, r27)
            r7 = 0
            r15.add(r7, r12)
            float r8 = r8.getSize()
            float r8 = r8 + r35
            float r4 = r4 - r8
            float r8 = r33 + r35
            float r6 = r6 - r8
            goto L89
        Lec:
            r13 = r32
            r7 = 0
            float r4 = r10 + r3
            float r4 = r4 + r35
            int r1 = r1 + 1
            int r5 = r36.size()
            kotlin.ranges.IntRange r1 = kotlin.ranges.RangesKt.until(r1, r5)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
            r5 = r4
        L104:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L163
            r6 = r1
            kotlin.collections.IntIterator r6 = (kotlin.collections.IntIterator) r6
            int r6 = r6.nextInt()
            java.lang.Object r8 = r14.get(r6)
            androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline r8 = (androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline) r8
            float r9 = r8.getSize()
            float r9 = r9 / r2
            float r9 = r9 + r4
            float r22 = r5 + r3
            float r10 = r8.getSize()
            r12 = r7
            r7 = r34
            boolean r10 = r0.isCutoffRight(r10, r9, r7)
            if (r10 == 0) goto L136
            float r10 = r8.getSize()
            float r10 = r10 / r2
            float r10 = r10 + r9
            float r10 = r10 - r7
            r26 = r10
            goto L138
        L136:
            r26 = r16
        L138:
            androidx.compose.material3.carousel.Keyline r10 = new androidx.compose.material3.carousel.Keyline
            float r20 = r8.getSize()
            if (r11 > r6) goto L145
            if (r6 > r13) goto L145
            r23 = r18
            goto L147
        L145:
            r23 = r12
        L147:
            boolean r24 = r8.isAnchor()
            r25 = 0
            r19 = r10
            r21 = r9
            r19.<init>(r20, r21, r22, r23, r24, r25, r26)
            r15.add(r10)
            float r6 = r8.getSize()
            float r6 = r6 + r35
            float r4 = r4 + r6
            float r6 = r33 + r35
            float r5 = r5 + r6
            r7 = r12
            goto L104
        L163:
            return r15
    }

    private final int findLastFocalIndex() {
            r4 = this;
            int r0 = r4.firstFocalIndex
        L2:
            java.util.List<androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline> r1 = r4.tmpKeylines
            int r1 = kotlin.collections.CollectionsKt.getLastIndex(r1)
            if (r0 >= r1) goto L20
            java.util.List<androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline> r1 = r4.tmpKeylines
            int r2 = r0 + 1
            java.lang.Object r1 = r1.get(r2)
            androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline r1 = (androidx.compose.material3.carousel.KeylineListScopeImpl.TmpKeyline) r1
            float r1 = r1.getSize()
            float r3 = r4.focalItemSize
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L20
            r0 = r2
            goto L2
        L20:
            return r0
    }

    private final boolean isCutoffLeft(float r3, float r4) {
            r2 = this;
            r0 = 2
            float r0 = (float) r0
            float r3 = r3 / r0
            float r0 = r4 - r3
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L11
            float r4 = r4 + r3
            int r3 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r3 <= 0) goto L11
            r3 = 1
            goto L12
        L11:
            r3 = 0
        L12:
            return r3
    }

    private final boolean isCutoffRight(float r2, float r3, float r4) {
            r1 = this;
            r0 = 2
            float r0 = (float) r0
            float r2 = r2 / r0
            float r0 = r3 - r2
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 >= 0) goto L10
            float r3 = r3 + r2
            int r2 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r2 <= 0) goto L10
            r2 = 1
            goto L11
        L10:
            r2 = 0
        L11:
            return r2
    }

    @Override // androidx.compose.material3.carousel.KeylineListScope
    public void add(float r3, boolean r4) {
            r2 = this;
            java.util.List<androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline> r0 = r2.tmpKeylines
            androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline r1 = new androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline
            r1.<init>(r3, r4)
            r0.add(r1)
            float r4 = r2.focalItemSize
            int r4 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r4 <= 0) goto L1a
            java.util.List<androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline> r4 = r2.tmpKeylines
            int r4 = kotlin.collections.CollectionsKt.getLastIndex(r4)
            r2.firstFocalIndex = r4
            r2.focalItemSize = r3
        L1a:
            return
    }

    /* renamed from: createWithAlignment-waks0t8  reason: not valid java name */
    public final androidx.compose.material3.carousel.KeylineList m2568createWithAlignmentwaks0t8(float r10, float r11, int r12) {
            r9 = this;
            int r4 = r9.findLastFocalIndex()
            int r0 = r9.firstFocalIndex
            int r1 = r4 - r0
            r9.pivotIndex = r0
            androidx.compose.material3.carousel.CarouselAlignment$Companion r0 = androidx.compose.material3.carousel.CarouselAlignment.Companion
            int r0 = r0.m2556getCenterNUL3oTo()
            boolean r0 = androidx.compose.material3.carousel.CarouselAlignment.m2552equalsimpl0(r12, r0)
            r2 = 2
            if (r0 == 0) goto L3a
            r12 = 0
            int r0 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r0 != 0) goto L1d
            goto L2f
        L1d:
            int r0 = r1 % 2
            r3 = r0 ^ 2
            int r5 = -r0
            r5 = r5 | r0
            r3 = r3 & r5
            int r3 = r3 >> 31
            r3 = r3 & r2
            int r0 = r0 + r3
            if (r0 != 0) goto L2b
            goto L2f
        L2b:
            r12 = 1073741824(0x40000000, float:2.0)
            float r12 = r11 / r12
        L2f:
            float r0 = (float) r2
            float r2 = r10 / r0
            float r3 = r9.focalItemSize
            float r3 = r3 / r0
            float r0 = (float) r1
            float r3 = r3 * r0
            float r2 = r2 - r3
            float r2 = r2 - r12
            goto L52
        L3a:
            androidx.compose.material3.carousel.CarouselAlignment$Companion r0 = androidx.compose.material3.carousel.CarouselAlignment.Companion
            int r0 = r0.m2557getEndNUL3oTo()
            boolean r12 = androidx.compose.material3.carousel.CarouselAlignment.m2552equalsimpl0(r12, r0)
            if (r12 == 0) goto L4d
            float r12 = r9.focalItemSize
            float r0 = (float) r2
            float r12 = r12 / r0
            float r12 = r10 - r12
            goto L51
        L4d:
            float r12 = r9.focalItemSize
            float r0 = (float) r2
            float r12 = r12 / r0
        L51:
            r2 = r12
        L52:
            r9.pivotOffset = r2
            int r1 = r9.pivotIndex
            int r3 = r9.firstFocalIndex
            float r5 = r9.focalItemSize
            java.util.List<androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline> r8 = r9.tmpKeylines
            r0 = r9
            r6 = r10
            r7 = r11
            java.util.List r10 = r0.createKeylinesWithPivot(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.material3.carousel.KeylineList r11 = new androidx.compose.material3.carousel.KeylineList
            r11.<init>(r10)
            return r11
    }

    public final androidx.compose.material3.carousel.KeylineList createWithPivot(float r10, float r11, int r12, float r13) {
            r9 = this;
            int r3 = r9.firstFocalIndex
            int r4 = r9.findLastFocalIndex()
            float r5 = r9.focalItemSize
            java.util.List<androidx.compose.material3.carousel.KeylineListScopeImpl$TmpKeyline> r8 = r9.tmpKeylines
            r0 = r9
            r1 = r12
            r2 = r13
            r6 = r10
            r7 = r11
            java.util.List r10 = r0.createKeylinesWithPivot(r1, r2, r3, r4, r5, r6, r7, r8)
            androidx.compose.material3.carousel.KeylineList r11 = new androidx.compose.material3.carousel.KeylineList
            r11.<init>(r10)
            return r11
    }
}
