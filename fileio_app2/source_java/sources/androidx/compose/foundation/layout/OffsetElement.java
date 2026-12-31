package androidx.compose.foundation.layout;
/* compiled from: Offset.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B6\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\u0010\rJ\b\u0010\u0016\u001a\u00020\u0002H\u0016J\u0013\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u0002H\u0016J\f\u0010 \u001a\u00020\u000b*\u00020\nH\u0016R\"\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006!"}, d2 = {"Landroidx/compose/foundation/layout/OffsetElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/OffsetNode;", "x", "Landroidx/compose/ui/unit/Dp;", "y", "rtlAware", "", "inspectorInfo", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "(FFZLkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getInspectorInfo", "()Lkotlin/jvm/functions/Function1;", "getRtlAware", "()Z", "getX-D9Ej5fM", "()F", "F", "getY-D9Ej5fM", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "node", "inspectableProperties", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class OffsetElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.layout.OffsetNode> {
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> inspectorInfo;
    private final boolean rtlAware;
    private final float x;
    private final float y;

    private OffsetElement(float r1, float r2, boolean r3, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r4) {
            r0 = this;
            r0.<init>()
            r0.x = r1
            r0.y = r2
            r0.rtlAware = r3
            r0.inspectorInfo = r4
            return
    }

    public /* synthetic */ OffsetElement(float r1, float r2, boolean r3, kotlin.jvm.functions.Function1 r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.layout.OffsetNode create() {
            r5 = this;
            androidx.compose.foundation.layout.OffsetNode r0 = new androidx.compose.foundation.layout.OffsetNode
            float r1 = r5.x
            float r2 = r5.y
            boolean r3 = r5.rtlAware
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.OffsetNode create() {
            r1 = this;
            androidx.compose.foundation.layout.OffsetNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.OffsetElement
            if (r1 == 0) goto Lb
            androidx.compose.foundation.layout.OffsetElement r5 = (androidx.compose.foundation.layout.OffsetElement) r5
            goto Lc
        Lb:
            r5 = 0
        Lc:
            r1 = 0
            if (r5 != 0) goto L10
            return r1
        L10:
            float r2 = r4.x
            float r3 = r5.x
            boolean r2 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r2, r3)
            if (r2 == 0) goto L2b
            float r2 = r4.y
            float r3 = r5.y
            boolean r2 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r2, r3)
            if (r2 == 0) goto L2b
            boolean r2 = r4.rtlAware
            boolean r5 = r5.rtlAware
            if (r2 != r5) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            return r0
    }

    public final kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> getInspectorInfo() {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r0 = r1.inspectorInfo
            return r0
    }

    public final boolean getRtlAware() {
            r1 = this;
            boolean r0 = r1.rtlAware
            return r0
    }

    /* renamed from: getX-D9Ej5fM  reason: not valid java name */
    public final float m637getXD9Ej5fM() {
            r1 = this;
            float r0 = r1.x
            return r0
    }

    /* renamed from: getY-D9Ej5fM  reason: not valid java name */
    public final float m638getYD9Ej5fM() {
            r1 = this;
            float r0 = r1.y
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            float r0 = r2.x
            int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
            int r0 = r0 * 31
            float r1 = r2.y
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.rtlAware
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r2) {
            r1 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r0 = r1.inspectorInfo
            r0.invoke(r2)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "OffsetModifierElement(x="
            r0.<init>(r1)
            float r1 = r2.x
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", y="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.y
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", rtlAware="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.rtlAware
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.layout.OffsetNode r2) {
            r1 = this;
            float r0 = r1.x
            r2.m645setX0680j_4(r0)
            float r0 = r1.y
            r2.m646setY0680j_4(r0)
            boolean r0 = r1.rtlAware
            r2.setRtlAware(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.layout.OffsetNode r1) {
            r0 = this;
            androidx.compose.foundation.layout.OffsetNode r1 = (androidx.compose.foundation.layout.OffsetNode) r1
            r0.update2(r1)
            return
    }
}
