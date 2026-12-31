package androidx.compose.foundation.lazy;
/* compiled from: LazyListItemProvider.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001d\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0017¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\u0012\u0010 \u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0019\u001a\u00020\rH\u0016J\u0010\u0010!\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0019\u001a\u00020\rH\u0016J\b\u0010#\u001a\u00020\rH\u0016R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListItemProviderImpl;", "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "state", "Landroidx/compose/foundation/lazy/LazyListState;", "intervalContent", "Landroidx/compose/foundation/lazy/LazyListIntervalContent;", "itemScope", "Landroidx/compose/foundation/lazy/LazyItemScopeImpl;", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "(Landroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/lazy/LazyListIntervalContent;Landroidx/compose/foundation/lazy/LazyItemScopeImpl;Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;)V", "headerIndexes", "", "", "getHeaderIndexes", "()Ljava/util/List;", "itemCount", "getItemCount", "()I", "getItemScope", "()Landroidx/compose/foundation/lazy/LazyItemScopeImpl;", "getKeyIndexMap", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "Item", "", "index", "key", "", "(ILjava/lang/Object;Landroidx/compose/runtime/Composer;I)V", "equals", "", "other", "getContentType", "getIndex", "getKey", "hashCode", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class LazyListItemProviderImpl implements androidx.compose.foundation.lazy.LazyListItemProvider {
    private final androidx.compose.foundation.lazy.LazyListIntervalContent intervalContent;
    private final androidx.compose.foundation.lazy.LazyItemScopeImpl itemScope;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap keyIndexMap;
    private final androidx.compose.foundation.lazy.LazyListState state;

    public LazyListItemProviderImpl(androidx.compose.foundation.lazy.LazyListState r1, androidx.compose.foundation.lazy.LazyListIntervalContent r2, androidx.compose.foundation.lazy.LazyItemScopeImpl r3, androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r4) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.intervalContent = r2
            r0.itemScope = r3
            r0.keyIndexMap = r4
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.lazy.LazyListIntervalContent access$getIntervalContent$p(androidx.compose.foundation.lazy.LazyListItemProviderImpl r0) {
            androidx.compose.foundation.lazy.LazyListIntervalContent r0 = r0.intervalContent
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public void Item(int r8, java.lang.Object r9, androidx.compose.runtime.Composer r10, int r11) {
            r7 = this;
            r0 = -462424778(0xffffffffe46ff536, float:-1.7705765E22)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            java.lang.String r1 = "C(Item)76@3005L150,76@2951L204:LazyListItemProvider.kt#428nma"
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
            java.lang.String r3 = "androidx.compose.foundation.lazy.LazyListItemProviderImpl.Item (LazyListItemProvider.kt:75)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0, r1, r2, r3)
        L59:
            androidx.compose.foundation.lazy.LazyListState r0 = r7.state
            androidx.compose.foundation.lazy.layout.LazyLayoutPinnedItemList r3 = r0.getPinnedItems$foundation_release()
            androidx.compose.foundation.lazy.LazyListItemProviderImpl$Item$1 r0 = new androidx.compose.foundation.lazy.LazyListItemProviderImpl$Item$1
            r0.<init>(r7, r8)
            r2 = 54
            r4 = -824725566(0xffffffffced7afc2, float:-1.80931E9)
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
            androidx.compose.foundation.lazy.LazyListItemProviderImpl$Item$2 r0 = new androidx.compose.foundation.lazy.LazyListItemProviderImpl$Item$2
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
            boolean r0 = r2 instanceof androidx.compose.foundation.lazy.LazyListItemProviderImpl
            if (r0 != 0) goto La
            r2 = 0
            return r2
        La:
            androidx.compose.foundation.lazy.LazyListIntervalContent r0 = r1.intervalContent
            androidx.compose.foundation.lazy.LazyListItemProviderImpl r2 = (androidx.compose.foundation.lazy.LazyListItemProviderImpl) r2
            androidx.compose.foundation.lazy.LazyListIntervalContent r2 = r2.intervalContent
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            return r2
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public java.lang.Object getContentType(int r2) {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListIntervalContent r0 = r1.intervalContent
            java.lang.Object r2 = r0.getContentType(r2)
            return r2
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemProvider
    public java.util.List<java.lang.Integer> getHeaderIndexes() {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListIntervalContent r0 = r1.intervalContent
            java.util.List r0 = r0.getHeaderIndexes()
            return r0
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
            androidx.compose.foundation.lazy.LazyListIntervalContent r0 = r1.intervalContent
            int r0 = r0.getItemCount()
            return r0
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemProvider
    public androidx.compose.foundation.lazy.LazyItemScopeImpl getItemScope() {
            r1 = this;
            androidx.compose.foundation.lazy.LazyItemScopeImpl r0 = r1.itemScope
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutItemProvider
    public java.lang.Object getKey(int r2) {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r0 = r1.getKeyIndexMap()
            java.lang.Object r0 = r0.getKey(r2)
            if (r0 != 0) goto L10
            androidx.compose.foundation.lazy.LazyListIntervalContent r0 = r1.intervalContent
            java.lang.Object r0 = r0.getKey(r2)
        L10:
            return r0
    }

    @Override // androidx.compose.foundation.lazy.LazyListItemProvider
    public androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap getKeyIndexMap() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r0 = r1.keyIndexMap
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListIntervalContent r0 = r1.intervalContent
            int r0 = r0.hashCode()
            return r0
    }
}
