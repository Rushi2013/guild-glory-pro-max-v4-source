package androidx.compose.foundation.lazy.layout;
/* compiled from: LazyLayout.kt */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u001c\u0010\u0005\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutItemReusePolicy;", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy;", "factory", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutItemContentFactory;)V", "countPerType", "", "", "", "areCompatible", "", "slotId", "reusableSlotId", "getSlotsToRetain", "", "slotIds", "Landroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LazyLayoutItemReusePolicy implements androidx.compose.ui.layout.SubcomposeSlotReusePolicy {
    private final java.util.Map<java.lang.Object, java.lang.Integer> countPerType;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory factory;

    public LazyLayoutItemReusePolicy(androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r1) {
            r0 = this;
            r0.<init>()
            r0.factory = r1
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.util.Map r1 = (java.util.Map) r1
            r0.countPerType = r1
            return
    }

    @Override // androidx.compose.ui.layout.SubcomposeSlotReusePolicy
    public boolean areCompatible(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r0 = r1.factory
            java.lang.Object r2 = r0.getContentType(r2)
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r0 = r1.factory
            java.lang.Object r3 = r0.getContentType(r3)
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r3)
            return r2
    }

    @Override // androidx.compose.ui.layout.SubcomposeSlotReusePolicy
    public void getSlotsToRetain(androidx.compose.ui.layout.SubcomposeSlotReusePolicy.SlotIdsSet r4) {
            r3 = this;
            java.util.Map<java.lang.Object, java.lang.Integer> r0 = r3.countPerType
            r0.clear()
            java.util.Iterator r4 = r4.iterator()
        L9:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r4.next()
            androidx.compose.foundation.lazy.layout.LazyLayoutItemContentFactory r1 = r3.factory
            java.lang.Object r0 = r1.getContentType(r0)
            java.util.Map<java.lang.Object, java.lang.Integer> r1 = r3.countPerType
            java.lang.Object r1 = r1.get(r0)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L28
            int r1 = r1.intValue()
            goto L29
        L28:
            r1 = 0
        L29:
            r2 = 7
            if (r1 != r2) goto L30
            r4.remove()
            goto L9
        L30:
            java.util.Map<java.lang.Object, java.lang.Integer> r2 = r3.countPerType
            int r1 = r1 + 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r2.put(r0, r1)
            goto L9
        L3c:
            return
    }
}
