package androidx.compose.foundation.lazy;
/* compiled from: LazyListIntervalContent.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001e\u0012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\u0002\u0010\bJ?\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u001c\u0010\u0004\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u0007H\u0016¢\u0006\u0002\u0010\u001aJ\u0092\u0001\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u000b2#\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00052#\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u000521\u0010 \u001a-\u0012\u0004\u0012\u00020\u0018\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00060!¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u0007H\u0016¢\u0006\u0002\u0010\"J?\u0010#\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u001c\u0010\u0004\u001a\u0018\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0019¢\u0006\u0002\b\u0007H\u0017¢\u0006\u0002\u0010\u001aR\u0016\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006$"}, d2 = {"Landroidx/compose/foundation/lazy/LazyListIntervalContent;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent;", "Landroidx/compose/foundation/lazy/LazyListInterval;", "Landroidx/compose/foundation/lazy/LazyListScope;", "content", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)V", "_headerIndexes", "", "", "headerIndexes", "", "getHeaderIndexes", "()Ljava/util/List;", "intervals", "Landroidx/compose/foundation/lazy/layout/MutableIntervalList;", "getIntervals", "()Landroidx/compose/foundation/lazy/layout/MutableIntervalList;", "item", "key", "", "contentType", "Landroidx/compose/foundation/lazy/LazyItemScope;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "items", "count", "Lkotlin/ParameterName;", "name", "index", "itemContent", "Lkotlin/Function2;", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "stickyHeader", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyListIntervalContent extends androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent<androidx.compose.foundation.lazy.LazyListInterval> implements androidx.compose.foundation.lazy.LazyListScope {
    public static final int $stable = 8;
    private java.util.List<java.lang.Integer> _headerIndexes;
    private final androidx.compose.foundation.lazy.layout.MutableIntervalList<androidx.compose.foundation.lazy.LazyListInterval> intervals;

    static {
            return
    }

    public LazyListIntervalContent(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.LazyListScope, kotlin.Unit> r2) {
            r1 = this;
            r1.<init>()
            androidx.compose.foundation.lazy.layout.MutableIntervalList r0 = new androidx.compose.foundation.lazy.layout.MutableIntervalList
            r0.<init>()
            r1.intervals = r0
            r2.invoke(r1)
            return
    }

    public final java.util.List<java.lang.Integer> getHeaderIndexes() {
            r1 = this;
            java.util.List<java.lang.Integer> r0 = r1._headerIndexes
            if (r0 != 0) goto L8
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L8:
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.layout.IntervalList<androidx.compose.foundation.lazy.LazyListInterval> getIntervals() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.MutableIntervalList r0 = r1.getIntervals2()
            androidx.compose.foundation.lazy.layout.IntervalList r0 = (androidx.compose.foundation.lazy.layout.IntervalList) r0
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent
    /* renamed from: getIntervals  reason: avoid collision after fix types in other method */
    public androidx.compose.foundation.lazy.layout.IntervalList<androidx.compose.foundation.lazy.LazyListInterval> getIntervals2() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.MutableIntervalList<androidx.compose.foundation.lazy.LazyListInterval> r0 = r1.intervals
            return r0
    }

    @Override // androidx.compose.foundation.lazy.LazyListScope
    public void item(java.lang.Object r5, java.lang.Object r6, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.lazy.LazyItemScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r7) {
            r4 = this;
            androidx.compose.foundation.lazy.layout.MutableIntervalList r0 = r4.getIntervals2()
            androidx.compose.foundation.lazy.LazyListInterval r1 = new androidx.compose.foundation.lazy.LazyListInterval
            if (r5 == 0) goto L10
            androidx.compose.foundation.lazy.LazyListIntervalContent$item$1 r2 = new androidx.compose.foundation.lazy.LazyListIntervalContent$item$1
            r2.<init>(r5)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            goto L11
        L10:
            r2 = 0
        L11:
            androidx.compose.foundation.lazy.LazyListIntervalContent$item$2 r5 = new androidx.compose.foundation.lazy.LazyListIntervalContent$item$2
            r5.<init>(r6)
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.foundation.lazy.LazyListIntervalContent$item$3 r6 = new androidx.compose.foundation.lazy.LazyListIntervalContent$item$3
            r6.<init>(r7)
            r7 = -1010194746(0xffffffffc3c9a6c6, float:-403.30292)
            r3 = 1
            androidx.compose.runtime.internal.ComposableLambda r6 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r7, r3, r6)
            kotlin.jvm.functions.Function4 r6 = (kotlin.jvm.functions.Function4) r6
            r1.<init>(r2, r5, r6)
            r0.addInterval(r3, r1)
            return
    }

    @Override // androidx.compose.foundation.lazy.LazyListScope
    public void items(int r3, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r4, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.LazyItemScope, ? super java.lang.Integer, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r6) {
            r2 = this;
            androidx.compose.foundation.lazy.layout.MutableIntervalList r0 = r2.getIntervals2()
            androidx.compose.foundation.lazy.LazyListInterval r1 = new androidx.compose.foundation.lazy.LazyListInterval
            r1.<init>(r4, r5, r6)
            r0.addInterval(r3, r1)
            return
    }

    @Override // androidx.compose.foundation.lazy.LazyListScope
    public void stickyHeader(java.lang.Object r3, java.lang.Object r4, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.lazy.LazyItemScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r5) {
            r2 = this;
            java.util.List<java.lang.Integer> r0 = r2._headerIndexes
            if (r0 != 0) goto Ld
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.List r0 = (java.util.List) r0
            r2._headerIndexes = r0
        Ld:
            androidx.compose.foundation.lazy.layout.MutableIntervalList r1 = r2.getIntervals2()
            int r1 = r1.getSize()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            r2.item(r3, r4, r5)
            return
    }
}
