package androidx.compose.foundation.layout;
/* compiled from: Size.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00162\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0016B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u0002H\u0016J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u0016J\f\u0010\u0014\u001a\u00020\u0012*\u00020\u0015H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/FillElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/layout/FillNode;", "direction", "Landroidx/compose/foundation/layout/Direction;", "fraction", "", "inspectorName", "", "(Landroidx/compose/foundation/layout/Direction;FLjava/lang/String;)V", "create", "equals", "", "other", "", "hashCode", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "Companion", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class FillElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.layout.FillNode> {
    public static final androidx.compose.foundation.layout.FillElement.Companion Companion = null;
    private final androidx.compose.foundation.layout.Direction direction;
    private final float fraction;
    private final java.lang.String inspectorName;

    /* compiled from: Size.kt */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/layout/FillElement$Companion;", "", "()V", "height", "Landroidx/compose/foundation/layout/FillElement;", "fraction", "", "size", "width", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.foundation.layout.FillElement height(float r4) {
                r3 = this;
                androidx.compose.foundation.layout.FillElement r0 = new androidx.compose.foundation.layout.FillElement
                androidx.compose.foundation.layout.Direction r1 = androidx.compose.foundation.layout.Direction.Vertical
                java.lang.String r2 = "fillMaxHeight"
                r0.<init>(r1, r4, r2)
                return r0
        }

        public final androidx.compose.foundation.layout.FillElement size(float r4) {
                r3 = this;
                androidx.compose.foundation.layout.FillElement r0 = new androidx.compose.foundation.layout.FillElement
                androidx.compose.foundation.layout.Direction r1 = androidx.compose.foundation.layout.Direction.Both
                java.lang.String r2 = "fillMaxSize"
                r0.<init>(r1, r4, r2)
                return r0
        }

        public final androidx.compose.foundation.layout.FillElement width(float r4) {
                r3 = this;
                androidx.compose.foundation.layout.FillElement r0 = new androidx.compose.foundation.layout.FillElement
                androidx.compose.foundation.layout.Direction r1 = androidx.compose.foundation.layout.Direction.Horizontal
                java.lang.String r2 = "fillMaxWidth"
                r0.<init>(r1, r4, r2)
                return r0
        }
    }

    static {
            androidx.compose.foundation.layout.FillElement$Companion r0 = new androidx.compose.foundation.layout.FillElement$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.layout.FillElement.Companion = r0
            return
    }

    public FillElement(androidx.compose.foundation.layout.Direction r1, float r2, java.lang.String r3) {
            r0 = this;
            r0.<init>()
            r0.direction = r1
            r0.fraction = r2
            r0.inspectorName = r3
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.layout.FillNode create() {
            r3 = this;
            androidx.compose.foundation.layout.FillNode r0 = new androidx.compose.foundation.layout.FillNode
            androidx.compose.foundation.layout.Direction r1 = r3.direction
            float r2 = r3.fraction
            r0.<init>(r1, r2)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.layout.FillNode create() {
            r1 = this;
            androidx.compose.foundation.layout.FillNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.layout.FillElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.layout.Direction r1 = r4.direction
            androidx.compose.foundation.layout.FillElement r5 = (androidx.compose.foundation.layout.FillElement) r5
            androidx.compose.foundation.layout.Direction r3 = r5.direction
            if (r1 == r3) goto L13
            return r2
        L13:
            float r1 = r4.fraction
            float r5 = r5.fraction
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto L1c
            return r0
        L1c:
            return r2
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.foundation.layout.Direction r0 = r2.direction
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            float r1 = r2.fraction
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r3) {
            r2 = this;
            java.lang.String r0 = r2.inspectorName
            r3.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r3 = r3.getProperties()
            float r0 = r2.fraction
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.String r1 = "fraction"
            r3.set(r1, r0)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.layout.FillNode r2) {
            r1 = this;
            androidx.compose.foundation.layout.Direction r0 = r1.direction
            r2.setDirection(r0)
            float r0 = r1.fraction
            r2.setFraction(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.layout.FillNode r1) {
            r0 = this;
            androidx.compose.foundation.layout.FillNode r1 = (androidx.compose.foundation.layout.FillNode) r1
            r0.update2(r1)
            return
    }
}
