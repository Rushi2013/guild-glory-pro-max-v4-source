package androidx.compose.foundation.lazy.staggeredgrid;
/* compiled from: LazyStaggeredGridItemProvider.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u001d\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0017¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u0010\u0010\u001d\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\nH\u0016J\b\u0010\u001f\u001a\u00020\nH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProviderImpl;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "intervalContent", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridIntervalContent;", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridIntervalContent;Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;)V", "itemCount", "", "getItemCount", "()I", "getKeyIndexMap", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "spanProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;", "getSpanProvider", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSpanProvider;", "Item", "", "index", "key", "", "(ILjava/lang/Object;Landroidx/compose/runtime/Composer;I)V", "equals", "", "other", "getContentType", "getIndex", "getKey", "hashCode", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LazyStaggeredGridItemProviderImpl implements androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider {
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent intervalContent;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap keyIndexMap;
    private final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState state;

    public LazyStaggeredGridItemProviderImpl(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r1, androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent r2, androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r3) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.intervalContent = r2
            r0.keyIndexMap = r3
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent access$getIntervalContent$p(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl r0) {
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent r0 = r0.intervalContent
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public void Item(int r8, java.lang.Object r9, androidx.compose.runtime.Composer r10, int r11) {
            r7 = this;
            r0 = 89098518(0x54f8916, float:9.758272E-36)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(Item)77@3151L171,77@3097L225:LazyStaggeredGridItemProvider.kt#fzvcnm"
            androidx.compose.runtime.ComposerKt.sourceInformation(r10, r1)
            r1 = r11 & 6
            if (r1 != 0) goto L1b
            boolean r1 = r10.changed(r8)
            if (r1 == 0) goto L18
            r1 = 4
            goto L19
        L18:
            r1 = 2
        L19:
            r1 = r1 | r11
            goto L1c
        L1b:
            r1 = r11
        L1c:
            r2 = r11 & 48
            if (r2 != 0) goto L2c
            boolean r2 = r10.changedInstance(r9)
            if (r2 == 0) goto L29
            r2 = 32
            goto L2b
        L29:
            r2 = 16
        L2b:
            r1 = r1 | r2
        L2c:
            r2 = r11 & 384(0x180, float:5.38E-43)
            if (r2 != 0) goto L3c
            boolean r2 = r10.changed(r7)
            if (r2 == 0) goto L39
            r2 = 256(0x100, float:3.59E-43)
            goto L3b
        L39:
            r2 = 128(0x80, float:1.8E-43)
        L3b:
            r1 = r1 | r2
        L3c:
            r2 = r1 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r2 != r3) goto L4d
            boolean r2 = r10.getSkipping()
            if (r2 != 0) goto L49
            goto L4d
        L49:
            r10.skipToGroupEnd()
            goto L8c
        L4d:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L59
            r2 = -1
            java.lang.String r3 = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl.Item (LazyStaggeredGridItemProvider.kt:76)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L59:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r0 = r7.state
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r3 = r0.getPinnedItems$foundation_release()
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl$Item$1 r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl$Item$1
            r0.<init>(r7, r8)
            r2 = 54
            r4 = 608834466(0x244a13a2, float:4.3818397E-17)
            r5 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r4, r5, r0, r10, r2)
            r4 = r0
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            int r0 = r1 >> 3
            r0 = r0 & 14
            r0 = r0 | 3072(0xc00, float:4.305E-42)
            int r1 = r1 << 3
            r1 = r1 & 112(0x70, float:1.57E-43)
            r6 = r0 | r1
            r1 = r9
            r2 = r8
            r5 = r10
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt.LazyLayoutPinnableItem(r1, r2, r3, r4, r5, r6)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L8c
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8c:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto L9c
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl$Item$2 r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl$Item$2
            r0.<init>(r7, r8, r9, r11)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r10.updateScope(r0)
        L9c:
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r2 = 1
            return r2
        L4:
            boolean r0 = r2 instanceof androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent r0 = r1.intervalContent
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl r2 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl) r2
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent r2 = r2.intervalContent
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            return r2
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public java.lang.Object getContentType(int r2) {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent r0 = r1.intervalContent
            java.lang.Object r2 = r0.getContentType(r2)
            return r2
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public int getIndex(java.lang.Object r2) {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r0 = r1.getKeyIndexMap()
            int r2 = r0.getIndex(r2)
            return r2
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public int getItemCount() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent r0 = r1.intervalContent
            int r0 = r0.getItemCount()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public java.lang.Object getKey(int r2) {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r0 = r1.getKeyIndexMap()
            java.lang.Object r0 = r0.getKey(r2)
            if (r0 != 0) goto L10
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent r0 = r1.intervalContent
            java.lang.Object r0 = r0.getKey(r2)
        L10:
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider
    public androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap getKeyIndexMap() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r0 = r1.keyIndexMap
            return r0
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProvider
    public androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider getSpanProvider() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent r0 = r1.intervalContent
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridSpanProvider r0 = r0.getSpanProvider()
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridIntervalContent r0 = r1.intervalContent
            int r0 = r0.hashCode()
            return r0
    }
}
