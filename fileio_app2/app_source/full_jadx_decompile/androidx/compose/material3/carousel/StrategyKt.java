package androidx.compose.material3.carousel;
/* compiled from: Strategy.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010!\n\u0000\u001a8\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002\u001a.\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0002\u001a\u001e\u0010\u000f\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002\u001a \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0004H\u0002\u001a.\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0002\u001a\u001e\u0010\u0019\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u0018\u001a\u00020\u0004H\u0002\u001a&\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00042\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\f2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002\u001a0\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H\u0002\u001a0\u0010&\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002\u001a(\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0**\b\u0012\u0004\u0012\u00020\b0*2\u0006\u0010'\u001a\u00020\n2\u0006\u0010(\u001a\u00020\nH\u0002¨\u0006+"}, d2 = {"createShiftedKeylineListForContentPadding", "Landroidx/compose/material3/carousel/KeylineList;", "from", "carouselMainAxisSize", "", "itemSpacing", "contentPadding", "pivot", "Landroidx/compose/material3/carousel/Keyline;", "pivotIndex", "", "getEndKeylineSteps", "", "defaultKeylines", "afterContentPadding", "getEndShiftDistance", "endKeylineSteps", "getShiftPointRange", "Landroidx/compose/material3/carousel/ShiftPointRange;", "stepsCount", "shiftPoint", "Landroidx/collection/FloatList;", "interpolation", "getStartKeylineSteps", "beforeContentPadding", "getStartShiftDistance", "startKeylineSteps", "getStepInterpolationPoints", "totalShiftDistance", "steps", "isShiftingLeft", "", "lerp", "outputMin", "outputMax", "inputMin", "inputMax", "value", "moveKeylineAndCreateShiftedKeylineList", "srcIndex", "dstIndex", "move", "", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class StrategyKt {
    public static final /* synthetic */ java.util.List access$getEndKeylineSteps(androidx.compose.material3.carousel.KeylineList r0, float r1, float r2, float r3) {
            java.util.List r0 = getEndKeylineSteps(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ float access$getEndShiftDistance(java.util.List r0, float r1) {
            float r0 = getEndShiftDistance(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.compose.material3.carousel.ShiftPointRange access$getShiftPointRange(int r0, androidx.collection.FloatList r1, float r2) {
            androidx.compose.material3.carousel.ShiftPointRange r0 = getShiftPointRange(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ java.util.List access$getStartKeylineSteps(androidx.compose.material3.carousel.KeylineList r0, float r1, float r2, float r3) {
            java.util.List r0 = getStartKeylineSteps(r0, r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ float access$getStartShiftDistance(java.util.List r0, float r1) {
            float r0 = getStartShiftDistance(r0, r1)
            return r0
    }

    public static final /* synthetic */ androidx.collection.FloatList access$getStepInterpolationPoints(float r0, java.util.List r1, boolean r2) {
            androidx.collection.FloatList r0 = getStepInterpolationPoints(r0, r1, r2)
            return r0
    }

    public static final /* synthetic */ float access$lerp(float r0, float r1, float r2, float r3, float r4) {
            float r0 = lerp(r0, r1, r2, r3, r4)
            return r0
    }

    public static final /* synthetic */ java.util.List access$move(java.util.List r0, int r1, int r2) {
            java.util.List r0 = move(r0, r1, r2)
            return r0
    }

    private static final androidx.compose.material3.carousel.KeylineList createShiftedKeylineListForContentPadding(androidx.compose.material3.carousel.KeylineList r17, float r18, float r19, float r20, androidx.compose.material3.carousel.Keyline r21, int r22) {
            r0 = r17
            r1 = r0
            java.util.List r1 = (java.util.List) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.size()
            r2.<init>(r3)
            int r3 = r1.size()
            r4 = 0
            r5 = r4
        L14:
            if (r5 >= r3) goto L2c
            java.lang.Object r6 = r1.get(r5)
            r7 = r6
            androidx.compose.material3.carousel.Keyline r7 = (androidx.compose.material3.carousel.Keyline) r7
            boolean r7 = r7.isAnchor()
            if (r7 != 0) goto L29
            r7 = r2
            java.util.Collection r7 = (java.util.Collection) r7
            r7.add(r6)
        L29:
            int r5 = r5 + 1
            goto L14
        L2c:
            java.util.List r2 = (java.util.List) r2
            java.util.Collection r2 = (java.util.Collection) r2
            int r1 = r2.size()
            float r1 = (float) r1
            float r1 = r20 / r1
            float r2 = r21.getOffset()
            r3 = 1073741824(0x40000000, float:2.0)
            float r3 = r1 / r3
            float r2 = r2 - r3
            float r2 = r2 + r20
            androidx.compose.material3.carousel.StrategyKt$createShiftedKeylineListForContentPadding$newKeylines$1 r3 = new androidx.compose.material3.carousel.StrategyKt$createShiftedKeylineListForContentPadding$newKeylines$1
            r3.<init>(r0, r1)
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r1 = r18
            r5 = r19
            r6 = r22
            androidx.compose.material3.carousel.KeylineList r1 = androidx.compose.material3.carousel.KeylineListKt.keylineListOf(r1, r5, r6, r2, r3)
            java.util.List r1 = (java.util.List) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r1.size()
            r2.<init>(r3)
            int r3 = r1.size()
        L62:
            if (r4 >= r3) goto L8a
            java.lang.Object r5 = r1.get(r4)
            r6 = r2
            java.util.Collection r6 = (java.util.Collection) r6
            r7 = r5
            androidx.compose.material3.carousel.Keyline r7 = (androidx.compose.material3.carousel.Keyline) r7
            androidx.compose.material3.carousel.Keyline r5 = r0.get(r4)
            float r10 = r5.getUnadjustedOffset()
            r15 = 123(0x7b, float:1.72E-43)
            r16 = 0
            r8 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            androidx.compose.material3.carousel.Keyline r5 = androidx.compose.material3.carousel.Keyline.copy$default(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r6.add(r5)
            int r4 = r4 + 1
            goto L62
        L8a:
            java.util.List r2 = (java.util.List) r2
            androidx.compose.material3.carousel.KeylineList r0 = new androidx.compose.material3.carousel.KeylineList
            r0.<init>(r2)
            return r0
    }

    private static final java.util.List<androidx.compose.material3.carousel.KeylineList> getEndKeylineSteps(androidx.compose.material3.carousel.KeylineList r9, float r10, float r11, float r12) {
            boolean r0 = r9.isEmpty()
            if (r0 == 0) goto Lb
            java.util.List r9 = kotlin.collections.CollectionsKt.emptyList()
            return r9
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r0.add(r9)
            boolean r1 = r9.isLastFocalItemAtEndOfContainer(r10)
            r2 = 0
            if (r1 == 0) goto L35
            int r1 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r1 != 0) goto L21
            goto L34
        L21:
            float r5 = -r12
            androidx.compose.material3.carousel.Keyline r6 = r9.getLastFocal()
            int r7 = r9.getLastFocalIndex()
            r2 = r9
            r3 = r10
            r4 = r11
            androidx.compose.material3.carousel.KeylineList r9 = createShiftedKeylineListForContentPadding(r2, r3, r4, r5, r6, r7)
            r0.add(r9)
        L34:
            return r0
        L35:
            int r1 = r9.getLastFocalIndex()
            int r3 = r9.getLastNonAnchorIndex()
            int r1 = r3 - r1
            r4 = 0
            if (r1 > 0) goto L56
            androidx.compose.material3.carousel.Keyline r5 = r9.getLastFocal()
            float r5 = r5.getCutoff()
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 <= 0) goto L56
            androidx.compose.material3.carousel.KeylineList r9 = moveKeylineAndCreateShiftedKeylineList(r9, r4, r4, r10, r11)
            r0.add(r9)
            return r0
        L56:
            r5 = r4
        L57:
            if (r5 >= r1) goto L8a
            java.lang.Object r6 = kotlin.collections.CollectionsKt.last(r0)
            androidx.compose.material3.carousel.KeylineList r6 = (androidx.compose.material3.carousel.KeylineList) r6
            int r7 = r3 - r5
            r8 = r9
            java.util.List r8 = (java.util.List) r8
            int r8 = kotlin.collections.CollectionsKt.getLastIndex(r8)
            if (r7 >= r8) goto L7b
            int r7 = r7 + 1
            androidx.compose.material3.carousel.Keyline r7 = r9.get(r7)
            float r7 = r7.getSize()
            int r7 = r6.lastIndexBeforeFocalRangeWithSize(r7)
            int r7 = r7 + 1
            goto L7c
        L7b:
            r7 = r4
        L7c:
            int r8 = r9.getLastNonAnchorIndex()
            androidx.compose.material3.carousel.KeylineList r6 = moveKeylineAndCreateShiftedKeylineList(r6, r8, r7, r10, r11)
            r0.add(r6)
            int r5 = r5 + 1
            goto L57
        L8a:
            int r9 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r9 != 0) goto L8f
            goto Lb8
        L8f:
            int r9 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r0)
            r2 = r1
            androidx.compose.material3.carousel.KeylineList r2 = (androidx.compose.material3.carousel.KeylineList) r2
            float r5 = -r12
            java.lang.Object r12 = kotlin.collections.CollectionsKt.last(r0)
            androidx.compose.material3.carousel.KeylineList r12 = (androidx.compose.material3.carousel.KeylineList) r12
            androidx.compose.material3.carousel.Keyline r6 = r12.getLastFocal()
            java.lang.Object r12 = kotlin.collections.CollectionsKt.last(r0)
            androidx.compose.material3.carousel.KeylineList r12 = (androidx.compose.material3.carousel.KeylineList) r12
            int r7 = r12.getLastFocalIndex()
            r3 = r10
            r4 = r11
            androidx.compose.material3.carousel.KeylineList r10 = createShiftedKeylineListForContentPadding(r2, r3, r4, r5, r6, r7)
            r0.set(r9, r10)
        Lb8:
            return r0
    }

    private static final float getEndShiftDistance(java.util.List<androidx.compose.material3.carousel.KeylineList> r1, float r2) {
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L8
            r1 = 0
            return r1
        L8:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r1)
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r0)
            androidx.compose.material3.carousel.Keyline r0 = (androidx.compose.material3.carousel.Keyline) r0
            float r0 = r0.getUnadjustedOffset()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r1)
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r1)
            androidx.compose.material3.carousel.Keyline r1 = (androidx.compose.material3.carousel.Keyline) r1
            float r1 = r1.getUnadjustedOffset()
            float r0 = r0 - r1
            float r1 = java.lang.Math.max(r0, r2)
            return r1
    }

    private static final androidx.compose.material3.carousel.ShiftPointRange getShiftPointRange(int r6, androidx.collection.FloatList r7, float r8) {
            r0 = 0
            float r1 = r7.get(r0)
            r2 = 1
            kotlin.ranges.IntRange r6 = kotlin.ranges.RangesKt.until(r2, r6)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L10:
            boolean r2 = r6.hasNext()
            r3 = 0
            if (r2 == 0) goto L36
            r2 = r6
            kotlin.collections.IntIterator r2 = (kotlin.collections.IntIterator) r2
            int r2 = r2.nextInt()
            float r4 = r7.get(r2)
            int r5 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r5 > 0) goto L34
            androidx.compose.material3.carousel.ShiftPointRange r6 = new androidx.compose.material3.carousel.ShiftPointRange
            int r7 = r2 + (-1)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r8 = lerp(r3, r0, r1, r4, r8)
            r6.<init>(r7, r2, r8)
            return r6
        L34:
            r1 = r4
            goto L10
        L36:
            androidx.compose.material3.carousel.ShiftPointRange r6 = new androidx.compose.material3.carousel.ShiftPointRange
            r6.<init>(r0, r0, r3)
            return r6
    }

    private static final java.util.List<androidx.compose.material3.carousel.KeylineList> getStartKeylineSteps(androidx.compose.material3.carousel.KeylineList r8, float r9, float r10, float r11) {
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto Lb
            java.util.List r8 = kotlin.collections.CollectionsKt.emptyList()
            return r8
        Lb:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r0.add(r8)
            boolean r1 = r8.isFirstFocalItemAtStartOfContainer()
            r2 = 0
            if (r1 == 0) goto L35
            int r1 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r1 != 0) goto L21
            goto L34
        L21:
            androidx.compose.material3.carousel.Keyline r6 = r8.getFirstFocal()
            int r7 = r8.getFirstFocalIndex()
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            androidx.compose.material3.carousel.KeylineList r8 = createShiftedKeylineListForContentPadding(r2, r3, r4, r5, r6, r7)
            r0.add(r8)
        L34:
            return r0
        L35:
            int r1 = r8.getFirstNonAnchorIndex()
            int r3 = r8.getFirstFocalIndex()
            int r3 = r3 - r1
            r4 = 0
            if (r3 > 0) goto L55
            androidx.compose.material3.carousel.Keyline r5 = r8.getFirstFocal()
            float r5 = r5.getCutoff()
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 <= 0) goto L55
            androidx.compose.material3.carousel.KeylineList r8 = moveKeylineAndCreateShiftedKeylineList(r8, r4, r4, r9, r10)
            r0.add(r8)
            return r0
        L55:
            if (r4 >= r3) goto L86
            java.lang.Object r5 = kotlin.collections.CollectionsKt.last(r0)
            androidx.compose.material3.carousel.KeylineList r5 = (androidx.compose.material3.carousel.KeylineList) r5
            int r6 = r1 + r4
            r7 = r8
            java.util.List r7 = (java.util.List) r7
            int r7 = kotlin.collections.CollectionsKt.getLastIndex(r7)
            if (r6 <= 0) goto L78
            int r6 = r6 + (-1)
            androidx.compose.material3.carousel.Keyline r6 = r8.get(r6)
            float r6 = r6.getSize()
            int r6 = r5.firstIndexAfterFocalRangeWithSize(r6)
            int r7 = r6 + (-1)
        L78:
            int r6 = r8.getFirstNonAnchorIndex()
            androidx.compose.material3.carousel.KeylineList r5 = moveKeylineAndCreateShiftedKeylineList(r5, r6, r7, r9, r10)
            r0.add(r5)
            int r4 = r4 + 1
            goto L55
        L86:
            int r8 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r8 != 0) goto L8b
            goto Lb4
        L8b:
            int r8 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r0)
            r2 = r1
            androidx.compose.material3.carousel.KeylineList r2 = (androidx.compose.material3.carousel.KeylineList) r2
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r0)
            androidx.compose.material3.carousel.KeylineList r1 = (androidx.compose.material3.carousel.KeylineList) r1
            androidx.compose.material3.carousel.Keyline r6 = r1.getFirstFocal()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.last(r0)
            androidx.compose.material3.carousel.KeylineList r1 = (androidx.compose.material3.carousel.KeylineList) r1
            int r7 = r1.getFirstFocalIndex()
            r3 = r9
            r4 = r10
            r5 = r11
            androidx.compose.material3.carousel.KeylineList r9 = createShiftedKeylineListForContentPadding(r2, r3, r4, r5, r6, r7)
            r0.set(r8, r9)
        Lb4:
            return r0
    }

    private static final float getStartShiftDistance(java.util.List<androidx.compose.material3.carousel.KeylineList> r1, float r2) {
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L8
            r1 = 0
            return r1
        L8:
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r1)
            java.util.List r0 = (java.util.List) r0
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            androidx.compose.material3.carousel.Keyline r0 = (androidx.compose.material3.carousel.Keyline) r0
            float r0 = r0.getUnadjustedOffset()
            java.lang.Object r1 = kotlin.collections.CollectionsKt.first(r1)
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r1 = kotlin.collections.CollectionsKt.first(r1)
            androidx.compose.material3.carousel.Keyline r1 = (androidx.compose.material3.carousel.Keyline) r1
            float r1 = r1.getUnadjustedOffset()
            float r0 = r0 - r1
            float r1 = java.lang.Math.max(r0, r2)
            return r1
    }

    private static final androidx.collection.FloatList getStepInterpolationPoints(float r7, java.util.List<androidx.compose.material3.carousel.KeylineList> r8, boolean r9) {
            r0 = 0
            androidx.collection.MutableFloatList r1 = androidx.collection.FloatListKt.mutableFloatListOf(r0)
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 != 0) goto La
            goto L10
        La:
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L13
        L10:
            androidx.collection.FloatList r1 = (androidx.collection.FloatList) r1
            return r1
        L13:
            int r0 = r8.size()
            r2 = 1
            kotlin.ranges.IntRange r0 = kotlin.ranges.RangesKt.until(r2, r0)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r0, r3)
            r2.<init>(r3)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r0 = r0.iterator()
        L2f:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L9b
            r3 = r0
            kotlin.collections.IntIterator r3 = (kotlin.collections.IntIterator) r3
            int r3 = r3.nextInt()
            int r4 = r3 + (-1)
            java.lang.Object r5 = r8.get(r4)
            androidx.compose.material3.carousel.KeylineList r5 = (androidx.compose.material3.carousel.KeylineList) r5
            java.lang.Object r6 = r8.get(r3)
            androidx.compose.material3.carousel.KeylineList r6 = (androidx.compose.material3.carousel.KeylineList) r6
            if (r9 == 0) goto L66
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r6 = kotlin.collections.CollectionsKt.first(r6)
            androidx.compose.material3.carousel.Keyline r6 = (androidx.compose.material3.carousel.Keyline) r6
            float r6 = r6.getUnadjustedOffset()
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r5 = kotlin.collections.CollectionsKt.first(r5)
            androidx.compose.material3.carousel.Keyline r5 = (androidx.compose.material3.carousel.Keyline) r5
            float r5 = r5.getUnadjustedOffset()
            float r6 = r6 - r5
            goto L80
        L66:
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r5 = kotlin.collections.CollectionsKt.last(r5)
            androidx.compose.material3.carousel.Keyline r5 = (androidx.compose.material3.carousel.Keyline) r5
            float r5 = r5.getUnadjustedOffset()
            java.util.List r6 = (java.util.List) r6
            java.lang.Object r6 = kotlin.collections.CollectionsKt.last(r6)
            androidx.compose.material3.carousel.Keyline r6 = (androidx.compose.material3.carousel.Keyline) r6
            float r6 = r6.getUnadjustedOffset()
            float r6 = r5 - r6
        L80:
            float r6 = r6 / r7
            int r5 = kotlin.collections.CollectionsKt.getLastIndex(r8)
            if (r3 != r5) goto L8a
            r3 = 1065353216(0x3f800000, float:1.0)
            goto L8f
        L8a:
            float r3 = r1.get(r4)
            float r3 = r3 + r6
        L8f:
            boolean r3 = r1.add(r3)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r2.add(r3)
            goto L2f
        L9b:
            java.util.List r2 = (java.util.List) r2
            androidx.collection.FloatList r1 = (androidx.collection.FloatList) r1
            return r1
    }

    private static final float lerp(float r1, float r2, float r3, float r4, float r5) {
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 > 0) goto L5
            return r1
        L5:
            int r0 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r0 < 0) goto La
            return r2
        La:
            float r5 = r5 - r3
            float r4 = r4 - r3
            float r5 = r5 / r4
            float r1 = androidx.compose.ui.util.MathHelpersKt.lerp(r1, r2, r5)
            return r1
    }

    private static final java.util.List<androidx.compose.material3.carousel.Keyline> move(java.util.List<androidx.compose.material3.carousel.Keyline> r1, int r2, int r3) {
            java.lang.Object r0 = r1.get(r2)
            androidx.compose.material3.carousel.Keyline r0 = (androidx.compose.material3.carousel.Keyline) r0
            r1.remove(r2)
            r1.add(r3, r0)
            return r1
    }

    private static final androidx.compose.material3.carousel.KeylineList moveKeylineAndCreateShiftedKeylineList(androidx.compose.material3.carousel.KeylineList r3, int r4, int r5, float r6, float r7) {
            if (r4 <= r5) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = -1
        L5:
            androidx.compose.material3.carousel.Keyline r1 = r3.get(r4)
            float r1 = r1.getSize()
            androidx.compose.material3.carousel.Keyline r2 = r3.get(r4)
            float r2 = r2.getCutoff()
            float r1 = r1 - r2
            float r1 = r1 + r7
            float r2 = (float) r0
            float r1 = r1 * r2
            int r2 = r3.getPivotIndex()
            int r2 = r2 + r0
            androidx.compose.material3.carousel.Keyline r0 = r3.getPivot()
            float r0 = r0.getOffset()
            float r0 = r0 + r1
            androidx.compose.material3.carousel.StrategyKt$moveKeylineAndCreateShiftedKeylineList$1 r1 = new androidx.compose.material3.carousel.StrategyKt$moveKeylineAndCreateShiftedKeylineList$1
            r1.<init>(r3, r4, r5)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.material3.carousel.KeylineList r3 = androidx.compose.material3.carousel.KeylineListKt.keylineListOf(r6, r7, r2, r0, r1)
            return r3
    }
}
