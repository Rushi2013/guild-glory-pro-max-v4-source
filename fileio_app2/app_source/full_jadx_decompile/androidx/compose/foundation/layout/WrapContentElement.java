package androidx.compose.foundation.layout;
/* compiled from: Size.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001bB?\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0002H\u0016J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0002H\u0016J\f\u0010\u0019\u001a\u00020\u0017*\u00020\u001aH\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/WrapContentNode;", "direction", "Landroidx/compose/foundation/layout/Direction;", "unbounded", "", "alignmentCallback", "Lkotlin/Function2;", "Landroidx/compose/ui/unit/IntSize;", "Landroidx/compose/ui/unit/LayoutDirection;", "Landroidx/compose/ui/unit/IntOffset;", "align", "", "inspectorName", "", "(Landroidx/compose/foundation/layout/Direction;ZLkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/String;)V", "create", "equals", "other", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "Companion", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class WrapContentElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.layout.WrapContentNode> {
    public static final androidx.compose.foundation.layout.WrapContentElement.Companion Companion = null;
    private final java.lang.Object align;
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.IntOffset> alignmentCallback;
    private final androidx.compose.foundation.layout.Direction direction;
    private final java.lang.String inspectorName;
    private final boolean unbounded;

    /* compiled from: Size.kt */
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/layout/WrapContentElement$Companion;", "", "()V", "height", "Landroidx/compose/foundation/layout/WrapContentElement;", "align", "Landroidx/compose/ui/Alignment$Vertical;", "unbounded", "", "size", "Landroidx/compose/ui/Alignment;", "width", "Landroidx/compose/ui/Alignment$Horizontal;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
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

        public final androidx.compose.foundation.layout.WrapContentElement height(androidx.compose.ui.Alignment.Vertical r8, boolean r9) {
                r7 = this;
                androidx.compose.foundation.layout.WrapContentElement r6 = new androidx.compose.foundation.layout.WrapContentElement
                androidx.compose.foundation.layout.Direction r1 = androidx.compose.foundation.layout.Direction.Vertical
                androidx.compose.foundation.layout.WrapContentElement$Companion$height$1 r0 = new androidx.compose.foundation.layout.WrapContentElement$Companion$height$1
                r0.<init>(r8)
                r3 = r0
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
                java.lang.String r5 = "wrapContentHeight"
                r0 = r6
                r2 = r9
                r4 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r6
        }

        public final androidx.compose.foundation.layout.WrapContentElement size(androidx.compose.ui.Alignment r8, boolean r9) {
                r7 = this;
                androidx.compose.foundation.layout.WrapContentElement r6 = new androidx.compose.foundation.layout.WrapContentElement
                androidx.compose.foundation.layout.Direction r1 = androidx.compose.foundation.layout.Direction.Both
                androidx.compose.foundation.layout.WrapContentElement$Companion$size$1 r0 = new androidx.compose.foundation.layout.WrapContentElement$Companion$size$1
                r0.<init>(r8)
                r3 = r0
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
                java.lang.String r5 = "wrapContentSize"
                r0 = r6
                r2 = r9
                r4 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r6
        }

        public final androidx.compose.foundation.layout.WrapContentElement width(androidx.compose.ui.Alignment.Horizontal r8, boolean r9) {
                r7 = this;
                androidx.compose.foundation.layout.WrapContentElement r6 = new androidx.compose.foundation.layout.WrapContentElement
                androidx.compose.foundation.layout.Direction r1 = androidx.compose.foundation.layout.Direction.Horizontal
                androidx.compose.foundation.layout.WrapContentElement$Companion$width$1 r0 = new androidx.compose.foundation.layout.WrapContentElement$Companion$width$1
                r0.<init>(r8)
                r3 = r0
                kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
                java.lang.String r5 = "wrapContentWidth"
                r0 = r6
                r2 = r9
                r4 = r8
                r0.<init>(r1, r2, r3, r4, r5)
                return r6
        }
    }

    static {
            androidx.compose.foundation.layout.WrapContentElement$Companion r0 = new androidx.compose.foundation.layout.WrapContentElement$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.layout.WrapContentElement.Companion = r0
            return
    }

    public WrapContentElement(androidx.compose.foundation.layout.Direction r1, boolean r2, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.IntSize, ? super androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.IntOffset> r3, java.lang.Object r4, java.lang.String r5) {
            r0 = this;
            r0.<init>()
            r0.direction = r1
            r0.unbounded = r2
            r0.alignmentCallback = r3
            r0.align = r4
            r0.inspectorName = r5
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.layout.WrapContentNode create() {
            r4 = this;
            androidx.compose.foundation.layout.WrapContentNode r0 = new androidx.compose.foundation.layout.WrapContentNode
            androidx.compose.foundation.layout.Direction r1 = r4.direction
            boolean r2 = r4.unbounded
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.IntOffset> r3 = r4.alignmentCallback
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.WrapContentNode create() {
            r1 = this;
            androidx.compose.foundation.layout.WrapContentNode r0 = r1.create()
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
            r1 = 0
            if (r5 != 0) goto L8
            return r1
        L8:
            java.lang.Class r2 = r4.getClass()
            java.lang.Class r3 = r5.getClass()
            if (r2 == r3) goto L13
            return r1
        L13:
            androidx.compose.foundation.layout.WrapContentElement r5 = (androidx.compose.foundation.layout.WrapContentElement) r5
            androidx.compose.foundation.layout.Direction r2 = r4.direction
            androidx.compose.foundation.layout.Direction r3 = r5.direction
            if (r2 == r3) goto L1c
            return r1
        L1c:
            boolean r2 = r4.unbounded
            boolean r3 = r5.unbounded
            if (r2 == r3) goto L23
            return r1
        L23:
            java.lang.Object r2 = r4.align
            java.lang.Object r5 = r5.align
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r5)
            if (r5 != 0) goto L2e
            return r1
        L2e:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.layout.Direction r0 = r2.direction
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r2.unbounded
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Object r1 = r2.align
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = r3.inspectorName
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "align"
            java.lang.Object r2 = r3.align
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            boolean r0 = r3.unbounded
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = "unbounded"
            r4.set(r1, r0)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.layout.WrapContentNode r2) {
            r1 = this;
            androidx.compose.foundation.layout.Direction r0 = r1.direction
            r2.setDirection(r0)
            boolean r0 = r1.unbounded
            r2.setUnbounded(r0)
            kotlin.jvm.functions.Function2<androidx.compose.ui.unit.IntSize, androidx.compose.ui.unit.LayoutDirection, androidx.compose.ui.unit.IntOffset> r0 = r1.alignmentCallback
            r2.setAlignmentCallback(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.layout.WrapContentNode r1) {
            r0 = this;
            androidx.compose.foundation.layout.WrapContentNode r1 = (androidx.compose.foundation.layout.WrapContentNode) r1
            r0.update2(r1)
            return
    }
}
