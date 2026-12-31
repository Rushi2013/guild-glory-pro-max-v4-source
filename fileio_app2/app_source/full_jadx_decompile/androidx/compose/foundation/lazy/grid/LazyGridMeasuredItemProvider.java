package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridMeasuredItemProvider.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJb\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH&ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ8\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J2\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016ø\u0001\u0000¢\u0006\u0004\b!\u0010\"R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItemProvider;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasuredItemProvider;", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "itemProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;", "measureScope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "defaultMainAxisSpacing", "", "(Landroidx/compose/foundation/lazy/grid/LazyGridItemProvider;Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;I)V", "keyIndexMap", "Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "getKeyIndexMap", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutKeyIndexMap;", "createItem", "index", "key", "", "contentType", "crossAxisSize", "mainAxisSpacing", "placeables", "", "Landroidx/compose/ui/layout/Placeable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "lane", "span", "createItem-O3s9Psw", "(ILjava/lang/Object;Ljava/lang/Object;IILjava/util/List;JII)Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "getAndMeasure", "getAndMeasure-m8Kt_7k", "(IJIII)Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "getAndMeasure--hBUhpc", "(IIIJ)Landroidx/compose/foundation/lazy/grid/LazyGridMeasuredItem;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public abstract class LazyGridMeasuredItemProvider implements androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider<androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem> {
    public static final int $stable = 0;
    private final int defaultMainAxisSpacing;
    private final androidx.compose.foundation.lazy.grid.LazyGridItemProvider itemProvider;
    private final androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope measureScope;

    static {
            return
    }

    public LazyGridMeasuredItemProvider(androidx.compose.foundation.lazy.grid.LazyGridItemProvider r1, androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.itemProvider = r1
            r0.measureScope = r2
            r0.defaultMainAxisSpacing = r3
            return
    }

    /* renamed from: createItem-O3s9Psw */
    public abstract androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem mo820createItemO3s9Psw(int r1, java.lang.Object r2, java.lang.Object r3, int r4, int r5, java.util.List<? extends androidx.compose.ui.layout.Placeable> r6, long r7, int r9, int r10);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider
    /* renamed from: getAndMeasure--hBUhpc */
    public androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem mo795getAndMeasurehBUhpc(int r8, int r9, int r10, long r11) {
            r7 = this;
            int r6 = r7.defaultMainAxisSpacing
            r0 = r7
            r1 = r8
            r2 = r11
            r4 = r9
            r5 = r10
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r8 = r0.m825getAndMeasurem8Kt_7k(r1, r2, r4, r5, r6)
            return r8
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItemProvider
    /* renamed from: getAndMeasure--hBUhpc */
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem mo795getAndMeasurehBUhpc(int r1, int r2, int r3, long r4) {
            r0 = this;
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r1 = r0.mo795getAndMeasurehBUhpc(r1, r2, r3, r4)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem r1 = (androidx.compose.foundation.lazy.layout.LazyLayoutMeasuredItem) r1
            return r1
    }

    /* renamed from: getAndMeasure-m8Kt_7k  reason: not valid java name */
    public final androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem m825getAndMeasurem8Kt_7k(int r13, long r14, int r16, int r17, int r18) {
            r12 = this;
            r11 = r12
            r1 = r13
            androidx.compose.foundation.lazy.grid.LazyGridItemProvider r0 = r11.itemProvider
            java.lang.Object r2 = r0.getKey(r13)
            androidx.compose.foundation.lazy.grid.LazyGridItemProvider r0 = r11.itemProvider
            java.lang.Object r3 = r0.getContentType(r13)
            androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope r0 = r11.measureScope
            r7 = r14
            java.util.List r6 = r0.mo852measure0kLqBqw(r13, r14)
            boolean r0 = androidx.compose.ui.unit.Constraints.m6250getHasFixedWidthimpl(r14)
            if (r0 == 0) goto L21
            int r0 = androidx.compose.ui.unit.Constraints.m6254getMinWidthimpl(r14)
        L1f:
            r4 = r0
            goto L2c
        L21:
            boolean r0 = androidx.compose.ui.unit.Constraints.m6249getHasFixedHeightimpl(r14)
            if (r0 == 0) goto L3a
            int r0 = androidx.compose.ui.unit.Constraints.m6253getMinHeightimpl(r14)
            goto L1f
        L2c:
            r0 = r12
            r1 = r13
            r5 = r18
            r7 = r14
            r9 = r16
            r10 = r17
            androidx.compose.foundation.lazy.grid.LazyGridMeasuredItem r0 = r0.mo820createItemO3s9Psw(r1, r2, r3, r4, r5, r6, r7, r9, r10)
            return r0
        L3a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "does not have fixed height"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap getKeyIndexMap() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridItemProvider r0 = r1.itemProvider
            androidx.compose.foundation.lazy.layout.LazyLayoutKeyIndexMap r0 = r0.getKeyIndexMap()
            return r0
    }
}
