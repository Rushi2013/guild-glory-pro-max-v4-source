package androidx.compose.foundation.lazy;
/* compiled from: LazyListHeaders.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0004\u001aF\u0010\u0000\u001a\u0004\u0018\u00010\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\bH\u0000¨\u0006\f"}, d2 = {"findOrComposeLazyListHeader", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "composedVisibleItems", "", "itemProvider", "Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "headerIndexes", "", "", "beforeContentPadding", "layoutWidth", "layoutHeight", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyListHeadersKt {
    public static final androidx.compose.foundation.lazy.LazyListMeasuredItem findOrComposeLazyListHeader(java.util.List<androidx.compose.foundation.lazy.LazyListMeasuredItem> r16, androidx.compose.foundation.lazy.LazyListMeasuredItemProvider r17, java.util.List<java.lang.Integer> r18, int r19, int r20, int r21) {
            r0 = r16
            r1 = r18
            r2 = r19
            java.lang.Object r3 = kotlin.collections.CollectionsKt.first(r16)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r3 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r3
            int r3 = r3.getIndex()
            int r4 = r18.size()
            r5 = -1
            r6 = 0
            r8 = r5
            r9 = r8
            r7 = r6
        L19:
            if (r7 >= r4) goto L4b
            java.lang.Object r10 = r1.get(r7)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            if (r10 > r3) goto L4b
            java.lang.Object r8 = r1.get(r7)
            java.lang.Number r8 = (java.lang.Number) r8
            int r9 = r8.intValue()
            int r7 = r7 + 1
            if (r7 < 0) goto L40
            int r8 = kotlin.collections.CollectionsKt.getLastIndex(r18)
            if (r7 > r8) goto L40
            java.lang.Object r8 = r1.get(r7)
            goto L44
        L40:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r5)
        L44:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            goto L19
        L4b:
            int r1 = r16.size()
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r3
            r14 = r7
            r15 = r5
            r4 = r6
        L55:
            if (r4 >= r1) goto L76
            java.lang.Object r10 = r0.get(r4)
            androidx.compose.foundation.lazy.LazyListMeasuredItem r10 = (androidx.compose.foundation.lazy.LazyListMeasuredItem) r10
            int r11 = r10.getIndex()
            if (r11 != r9) goto L69
            int r7 = r10.getOffset()
            r15 = r4
            goto L73
        L69:
            int r11 = r10.getIndex()
            if (r11 != r8) goto L73
            int r14 = r10.getOffset()
        L73:
            int r4 = r4 + 1
            goto L55
        L76:
            if (r9 != r5) goto L7a
            r0 = 0
            return r0
        L7a:
            r12 = 2
            r13 = 0
            r10 = 0
            r8 = r17
            androidx.compose.foundation.lazy.LazyListMeasuredItem r1 = androidx.compose.foundation.lazy.LazyListMeasuredItemProvider.m794getAndMeasure0kLqBqw$default(r8, r9, r10, r12, r13)
            r4 = 1
            r1.setNonScrollableItem(r4)
            if (r7 == r3) goto L90
            int r2 = -r2
            int r2 = java.lang.Math.max(r2, r7)
            goto L91
        L90:
            int r2 = -r2
        L91:
            if (r14 == r3) goto L9c
            int r3 = r1.getSize()
            int r14 = r14 - r3
            int r2 = java.lang.Math.min(r2, r14)
        L9c:
            r3 = r20
            r4 = r21
            r1.position(r2, r3, r4)
            if (r15 == r5) goto La9
            r0.set(r15, r1)
            goto Lac
        La9:
            r0.add(r6, r1)
        Lac:
            return r1
    }
}
