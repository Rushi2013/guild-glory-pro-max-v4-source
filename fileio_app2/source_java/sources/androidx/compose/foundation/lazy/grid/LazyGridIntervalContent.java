package androidx.compose.foundation.lazy.grid;
/* compiled from: LazyGridIntervalContent.kt */
@kotlin.Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 *2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001*B\u001e\u0012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u0007¢\u0006\u0002\u0010\bJZ\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0019\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u0005¢\u0006\u0002\b\u00072\b\u0010\u001d\u001a\u0004\u0018\u00010\u00192\u001c\u0010\u0004\u001a\u0018\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\b\u001f¢\u0006\u0002\b\u0007H\u0016¢\u0006\u0002\u0010 J³\u0001\u0010!\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020#2#\u0010\u0018\u001a\u001f\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00052\u001f\u0010\u001a\u001a\u001b\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001c\u0018\u00010'¢\u0006\u0002\b\u00072#\u0010\u001d\u001a\u001f\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u000521\u0010(\u001a-\u0012\u0004\u0012\u00020\u001e\u0012\u0013\u0012\u00110#¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(&\u0012\u0004\u0012\u00020\u00060'¢\u0006\u0002\b\u001f¢\u0006\u0002\b\u0007H\u0016¢\u0006\u0002\u0010)R\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006+"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent;", "Landroidx/compose/foundation/lazy/grid/LazyGridScope;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent;", "Landroidx/compose/foundation/lazy/grid/LazyGridInterval;", "content", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function1;)V", "hasCustomSpans", "", "getHasCustomSpans$foundation_release", "()Z", "setHasCustomSpans$foundation_release", "(Z)V", "intervals", "Landroidx/compose/foundation/lazy/layout/MutableIntervalList;", "getIntervals", "()Landroidx/compose/foundation/lazy/layout/MutableIntervalList;", "spanLayoutProvider", "Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "getSpanLayoutProvider$foundation_release", "()Landroidx/compose/foundation/lazy/grid/LazyGridSpanLayoutProvider;", "item", "key", "", "span", "Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "contentType", "Landroidx/compose/foundation/lazy/grid/LazyGridItemScope;", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "items", "count", "", "Lkotlin/ParameterName;", "name", "index", "Lkotlin/Function2;", "itemContent", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;)V", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LazyGridIntervalContent extends androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent<androidx.compose.foundation.lazy.grid.LazyGridInterval> implements androidx.compose.foundation.lazy.grid.LazyGridScope {
    public static final int $stable = 0;
    private static final androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.Companion Companion = null;
    private static final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope, java.lang.Integer, androidx.compose.foundation.lazy.grid.GridItemSpan> DefaultSpan = null;
    private boolean hasCustomSpans;
    private final androidx.compose.foundation.lazy.layout.MutableIntervalList<androidx.compose.foundation.lazy.grid.LazyGridInterval> intervals;
    private final androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider spanLayoutProvider;

    /* compiled from: LazyGridIntervalContent.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R(\u0010\u0003\u001a\u0019\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0002\b\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridIntervalContent$Companion;", "", "()V", "DefaultSpan", "Lkotlin/Function2;", "Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", "Lkotlin/ExtensionFunctionType;", "getDefaultSpan", "()Lkotlin/jvm/functions/Function2;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope, java.lang.Integer, androidx.compose.foundation.lazy.grid.GridItemSpan> getDefaultSpan() {
                r1 = this;
                kotlin.jvm.functions.Function2 r0 = androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.access$getDefaultSpan$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$Companion r0 = new androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.Companion = r0
            r0 = 8
            androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.$stable = r0
            androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$Companion$DefaultSpan$1 r0 = androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$Companion$DefaultSpan$1.INSTANCE
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.DefaultSpan = r0
            return
    }

    public LazyGridIntervalContent(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.grid.LazyGridScope, kotlin.Unit> r2) {
            r1 = this;
            r1.<init>()
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider r0 = new androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider
            r0.<init>(r1)
            r1.spanLayoutProvider = r0
            androidx.compose.foundation.lazy.layout.MutableIntervalList r0 = new androidx.compose.foundation.lazy.layout.MutableIntervalList
            r0.<init>()
            r1.intervals = r0
            r2.invoke(r1)
            return
    }

    public static final /* synthetic */ kotlin.jvm.functions.Function2 access$getDefaultSpan$cp() {
            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope, java.lang.Integer, androidx.compose.foundation.lazy.grid.GridItemSpan> r0 = androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.DefaultSpan
            return r0
    }

    public final boolean getHasCustomSpans$foundation_release() {
            r1 = this;
            boolean r0 = r1.hasCustomSpans
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent
    public /* bridge */ /* synthetic */ androidx.compose.foundation.lazy.layout.IntervalList<androidx.compose.foundation.lazy.grid.LazyGridInterval> getIntervals() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.MutableIntervalList r0 = r1.getIntervals2()
            androidx.compose.foundation.lazy.layout.IntervalList r0 = (androidx.compose.foundation.lazy.layout.IntervalList) r0
            return r0
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutIntervalContent
    /* renamed from: getIntervals  reason: avoid collision after fix types in other method */
    public androidx.compose.foundation.lazy.layout.IntervalList<androidx.compose.foundation.lazy.grid.LazyGridInterval> getIntervals2() {
            r1 = this;
            androidx.compose.foundation.lazy.layout.MutableIntervalList<androidx.compose.foundation.lazy.grid.LazyGridInterval> r0 = r1.intervals
            return r0
    }

    public final androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider getSpanLayoutProvider$foundation_release() {
            r1 = this;
            androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider r0 = r1.spanLayoutProvider
            return r0
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridScope
    public void item(java.lang.Object r5, kotlin.jvm.functions.Function1<? super androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope, androidx.compose.foundation.lazy.grid.GridItemSpan> r6, java.lang.Object r7, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.lazy.grid.LazyGridItemScope, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r8) {
            r4 = this;
            androidx.compose.foundation.lazy.layout.MutableIntervalList r0 = r4.getIntervals2()
            if (r5 == 0) goto Le
            androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$item$1$1 r1 = new androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$item$1$1
            r1.<init>(r5)
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            goto Lf
        Le:
            r1 = 0
        Lf:
            if (r6 == 0) goto L19
            androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$item$2$1 r5 = new androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$item$2$1
            r5.<init>(r6)
            kotlin.jvm.functions.Function2 r5 = (kotlin.jvm.functions.Function2) r5
            goto L1b
        L19:
            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope, java.lang.Integer, androidx.compose.foundation.lazy.grid.GridItemSpan> r5 = androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.DefaultSpan
        L1b:
            androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$item$3 r2 = new androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$item$3
            r2.<init>(r7)
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$item$4 r7 = new androidx.compose.foundation.lazy.grid.LazyGridIntervalContent$item$4
            r7.<init>(r8)
            r8 = -34608120(0xfffffffffdefec08, float:-3.986388E37)
            r3 = 1
            androidx.compose.runtime.internal.ComposableLambda r7 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r8, r3, r7)
            kotlin.jvm.functions.Function4 r7 = (kotlin.jvm.functions.Function4) r7
            androidx.compose.foundation.lazy.grid.LazyGridInterval r8 = new androidx.compose.foundation.lazy.grid.LazyGridInterval
            r8.<init>(r1, r5, r2, r7)
            r0.addInterval(r3, r8)
            if (r6 == 0) goto L3d
            r4.hasCustomSpans = r3
        L3d:
            return
    }

    @Override // androidx.compose.foundation.lazy.grid.LazyGridScope
    public void items(int r4, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r5, kotlin.jvm.functions.Function2<? super androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope, ? super java.lang.Integer, androidx.compose.foundation.lazy.grid.GridItemSpan> r6, kotlin.jvm.functions.Function1<? super java.lang.Integer, ? extends java.lang.Object> r7, kotlin.jvm.functions.Function4<? super androidx.compose.foundation.lazy.grid.LazyGridItemScope, ? super java.lang.Integer, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r8) {
            r3 = this;
            androidx.compose.foundation.lazy.layout.MutableIntervalList r0 = r3.getIntervals2()
            androidx.compose.foundation.lazy.grid.LazyGridInterval r1 = new androidx.compose.foundation.lazy.grid.LazyGridInterval
            if (r6 != 0) goto Lb
            kotlin.jvm.functions.Function2<androidx.compose.foundation.lazy.grid.LazyGridItemSpanScope, java.lang.Integer, androidx.compose.foundation.lazy.grid.GridItemSpan> r2 = androidx.compose.foundation.lazy.grid.LazyGridIntervalContent.DefaultSpan
            goto Lc
        Lb:
            r2 = r6
        Lc:
            r1.<init>(r5, r2, r7, r8)
            r0.addInterval(r4, r1)
            if (r6 == 0) goto L17
            r4 = 1
            r3.hasCustomSpans = r4
        L17:
            return
    }

    public final void setHasCustomSpans$foundation_release(boolean r1) {
            r0 = this;
            r0.hasCustomSpans = r1
            return
    }
}
