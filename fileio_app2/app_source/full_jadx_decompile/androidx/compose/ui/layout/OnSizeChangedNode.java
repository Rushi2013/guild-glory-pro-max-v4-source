package androidx.compose.ui.layout;
/* compiled from: OnRemeasuredModifier.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\u0010\u0007J\u001a\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0005H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\u00020\u0005X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\tR\u0014\u0010\n\u001a\u00020\u000bX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/layout/OnSizeChangedNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/LayoutAwareModifierNode;", "onSizeChanged", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/IntSize;", "", "(Lkotlin/jvm/functions/Function1;)V", "previousSize", "J", "shouldAutoInvalidate", "", "getShouldAutoInvalidate", "()Z", "onRemeasured", "size", "onRemeasured-ozmzZPI", "(J)V", "update", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class OnSizeChangedNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.LayoutAwareModifierNode {
    private kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, kotlin.Unit> onSizeChanged;
    private long previousSize;
    private final boolean shouldAutoInvalidate;

    public OnSizeChangedNode(kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r3) {
            r2 = this;
            r2.<init>()
            r2.onSizeChanged = r3
            r3 = 1
            r2.shouldAutoInvalidate = r3
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r3, r3)
            r2.previousSize = r0
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public boolean getShouldAutoInvalidate() {
            r1 = this;
            boolean r0 = r1.shouldAutoInvalidate
            return r0
    }

    @Override // androidx.compose.ui.node.LayoutAwareModifierNode
    /* renamed from: onRemeasured-ozmzZPI */
    public void mo363onRemeasuredozmzZPI(long r3) {
            r2 = this;
            long r0 = r2.previousSize
            boolean r0 = androidx.compose.ui.unit.IntSize.m6467equalsimpl0(r0, r3)
            if (r0 != 0) goto L13
            kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r0 = r2.onSizeChanged
            androidx.compose.ui.unit.IntSize r1 = androidx.compose.ui.unit.IntSize.m6461boximpl(r3)
            r0.invoke(r1)
            r2.previousSize = r3
        L13:
            return
    }

    public final void update(kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.IntSize, kotlin.Unit> r3) {
            r2 = this;
            r2.onSizeChanged = r3
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            long r0 = androidx.compose.ui.unit.IntSizeKt.IntSize(r3, r3)
            r2.previousSize = r0
            return
    }
}
