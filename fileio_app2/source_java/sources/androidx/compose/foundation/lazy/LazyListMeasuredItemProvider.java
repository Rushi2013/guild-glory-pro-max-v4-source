package androidx.compose.foundation.lazy;
/* compiled from: LazyListMeasuredItemProvider.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJB\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0003\u001a\u00020\u0004H&ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\"\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b \u0010!J2\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b$\u0010%R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListMeasuredItemProvider;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItemProvider;", "Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "isVertical", "", "itemProvider", "Landroidx/compose/foundation/lazy/LazyListItemProvider;", "measureScope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "(JZLandroidx/compose/foundation/lazy/LazyListItemProvider;Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "childConstraints", "getChildConstraints-msEJaDk", "()J", "J", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "getKeyIndexMap", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "createItem", "index", "", "key", "", "contentType", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "createItem-X9ElhV4", "(ILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "getAndMeasure", "getAndMeasure-0kLqBqw", "(IJ)Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "lane", "span", "getAndMeasure--hBUhpc", "(IIIJ)Landroidx/compose/foundation/lazy/LazyListMeasuredItem;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class LazyListMeasuredItemProvider implements androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider<androidx.compose.foundation.lazy.LazyListMeasuredItem> {
    public static final int $stable = 0;
    private final long childConstraints;
    private final androidx.compose.foundation.lazy.LazyListItemProvider itemProvider;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope measureScope;

    static {
            return
    }

    private LazyListMeasuredItemProvider(long r7, boolean r9, androidx.compose.foundation.lazy.LazyListItemProvider r10, androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r11) {
            r6 = this;
            r6.<init>()
            r6.itemProvider = r10
            r6.measureScope = r11
            r10 = 2147483647(0x7fffffff, float:NaN)
            if (r9 == 0) goto L12
            int r11 = androidx.compose.ui.unit.Constraints.m6252getMaxWidthimpl(r7)
            r1 = r11
            goto L13
        L12:
            r1 = r10
        L13:
            if (r9 != 0) goto L19
            int r10 = androidx.compose.ui.unit.Constraints.m6251getMaxHeightimpl(r7)
        L19:
            r3 = r10
            r4 = 5
            r5 = 0
            r0 = 0
            r2 = 0
            long r7 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r0, r1, r2, r3, r4, r5)
            r6.childConstraints = r7
            return
    }

    public /* synthetic */ LazyListMeasuredItemProvider(long r1, boolean r3, androidx.compose.foundation.lazy.LazyListItemProvider r4, androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r3, r4, r5)
            return
    }

    /* renamed from: getAndMeasure-0kLqBqw$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.lazy.LazyListMeasuredItem m794getAndMeasure0kLqBqw$default(androidx.compose.foundation.lazy.LazyListMeasuredItemProvider r0, int r1, long r2, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Ld
            r4 = r4 & 2
            if (r4 == 0) goto L8
            long r2 = r0.childConstraints
        L8:
            androidx.compose.foundation.lazy.LazyListMeasuredItem r0 = r0.m796getAndMeasure0kLqBqw(r1, r2)
            return r0
        Ld:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: getAndMeasure-0kLqBqw"
            r0.<init>(r1)
            throw r0
    }

    /* renamed from: createItem-X9ElhV4 */
    public abstract androidx.compose.foundation.lazy.LazyListMeasuredItem mo784createItemX9ElhV4(int r1, java.lang.Object r2, java.lang.Object r3, java.util.List<? extends androidx.compose.ui.layout.Placeable> r4, long r5);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider
    /* renamed from: getAndMeasure--hBUhpc  reason: not valid java name */
    public androidx.compose.foundation.lazy.LazyListMeasuredItem mo795getAndMeasurehBUhpc(int r1, int r2, int r3, long r4) {
            r0 = this;
            androidx.compose.foundation.lazy.LazyListMeasuredItem r1 = r0.m796getAndMeasure0kLqBqw(r1, r4)
            return r1
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider
    /* renamed from: getAndMeasure--hBUhpc */
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.LazyListMeasuredItem mo795getAndMeasurehBUhpc(int r1, int r2, int r3, long r4) {
            r0 = this;
            androidx.compose.foundation.lazy.LazyListMeasuredItem r1 = r0.mo795getAndMeasurehBUhpc(r1, r2, r3, r4)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem) r1
            return r1
    }

    /* renamed from: getAndMeasure-0kLqBqw  reason: not valid java name */
    public final androidx.compose.foundation.lazy.LazyListMeasuredItem m796getAndMeasure0kLqBqw(int r9, long r10) {
            r8 = this;
            androidx.compose.foundation.lazy.LazyListItemProvider r0 = r8.itemProvider
            java.lang.Object r3 = r0.getKey(r9)
            androidx.compose.foundation.lazy.LazyListItemProvider r0 = r8.itemProvider
            java.lang.Object r4 = r0.getContentType(r9)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r0 = r8.measureScope
            java.util.List r5 = r0.mo852measure0kLqBqw(r9, r10)
            r1 = r8
            r2 = r9
            r6 = r10
            androidx.compose.foundation.lazy.LazyListMeasuredItem r9 = r1.mo784createItemX9ElhV4(r2, r3, r4, r5, r6)
            return r9
    }

    /* renamed from: getChildConstraints-msEJaDk  reason: not valid java name */
    public final long m797getChildConstraintsmsEJaDk() {
            r2 = this;
            long r0 = r2.childConstraints
            return r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap getKeyIndexMap() {
            r1 = this;
            androidx.compose.foundation.lazy.LazyListItemProvider r0 = r1.itemProvider
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r0 = r0.getKeyIndexMap()
            return r0
    }
}
