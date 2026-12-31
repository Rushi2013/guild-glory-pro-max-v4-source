package kotlin.collections;
/* compiled from: ReversedViews.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001\u001a#\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007¢\u0006\u0002\b\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0002\b\b\u001a\u001d\u0010\t\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0002\b\n\u001a\u001d\u0010\u000b\u001a\u00020\u0006*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0002\b\f¨\u0006\r"}, d2 = {"asReversed", "", "T", "", "asReversedMutable", "reverseElementIndex", "", "index", "reverseElementIndex$CollectionsKt__ReversedViewsKt", "reverseIteratorIndex", "reverseIteratorIndex$CollectionsKt__ReversedViewsKt", "reversePositionIndex", "reversePositionIndex$CollectionsKt__ReversedViewsKt", "kotlin-stdlib"}, k = 5, mv = {1, 9, 0}, xi = 49, xs = "kotlin/collections/CollectionsKt")
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
class CollectionsKt__ReversedViewsKt extends kotlin.collections.CollectionsKt__MutableCollectionsKt {
    public CollectionsKt__ReversedViewsKt() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ int access$reverseElementIndex(java.util.List r0, int r1) {
            int r0 = reverseElementIndex$CollectionsKt__ReversedViewsKt(r0, r1)
            return r0
    }

    public static final /* synthetic */ int access$reverseIteratorIndex(java.util.List r0, int r1) {
            int r0 = reverseIteratorIndex$CollectionsKt__ReversedViewsKt(r0, r1)
            return r0
    }

    public static final /* synthetic */ int access$reversePositionIndex(java.util.List r0, int r1) {
            int r0 = reversePositionIndex$CollectionsKt__ReversedViewsKt(r0, r1)
            return r0
    }

    public static final <T> java.util.List<T> asReversed(java.util.List<? extends T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.collections.ReversedListReadOnly r0 = new kotlin.collections.ReversedListReadOnly
            r0.<init>(r1)
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    public static final <T> java.util.List<T> asReversedMutable(java.util.List<T> r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            kotlin.collections.ReversedList r0 = new kotlin.collections.ReversedList
            r0.<init>(r1)
            java.util.List r0 = (java.util.List) r0
            return r0
    }

    private static final int reverseElementIndex$CollectionsKt__ReversedViewsKt(java.util.List<?> r3, int r4) {
            if (r4 < 0) goto Le
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r3)
            if (r4 > r0) goto Le
            int r3 = kotlin.collections.CollectionsKt.getLastIndex(r3)
            int r3 = r3 - r4
            return r3
        Le:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Element index "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " must be in range ["
            java.lang.StringBuilder r4 = r4.append(r1)
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            r2 = 0
            int r3 = kotlin.collections.CollectionsKt.getLastIndex(r3)
            r1.<init>(r2, r3)
            java.lang.StringBuilder r3 = r4.append(r1)
            java.lang.String r4 = "]."
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    private static final int reverseIteratorIndex$CollectionsKt__ReversedViewsKt(java.util.List<?> r0, int r1) {
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r0)
            int r0 = r0 - r1
            return r0
    }

    private static final int reversePositionIndex$CollectionsKt__ReversedViewsKt(java.util.List<?> r3, int r4) {
            if (r4 < 0) goto Le
            int r0 = r3.size()
            if (r4 > r0) goto Le
            int r3 = r3.size()
            int r3 = r3 - r4
            return r3
        Le:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Position index "
            r1.<init>(r2)
            java.lang.StringBuilder r4 = r1.append(r4)
            java.lang.String r1 = " must be in range ["
            java.lang.StringBuilder r4 = r4.append(r1)
            kotlin.ranges.IntRange r1 = new kotlin.ranges.IntRange
            r2 = 0
            int r3 = r3.size()
            r1.<init>(r2, r3)
            java.lang.StringBuilder r3 = r4.append(r1)
            java.lang.String r4 = "]."
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }
}
