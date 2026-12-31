package androidx.compose.foundation;
/* compiled from: Border.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0016\u0010\u0011\u001a\u00020\u0004HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u000fJ\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\b\u0010\u0018\u001a\u00020\u0002H\u0016J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0002H\u0016J\f\u0010$\u001a\u00020\"*\u00020%H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, d2 = {"Landroidx/compose/foundation/BorderModifierNodeElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/BorderModifierNode;", "width", "Landroidx/compose/ui/unit/Dp;", "brush", "Landroidx/compose/ui/graphics/Brush;", "shape", "Landroidx/compose/ui/graphics/Shape;", "(FLandroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Shape;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "getWidth-D9Ej5fM", "()F", "F", "component1", "component1-D9Ej5fM", "component2", "component3", "copy", "copy-8Feqmps", "(FLandroidx/compose/ui/graphics/Brush;Landroidx/compose/ui/graphics/Shape;)Landroidx/compose/foundation/BorderModifierNodeElement;", "create", "equals", "", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BorderModifierNodeElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.BorderModifierNode> {
    public static final int $stable = 0;
    private final androidx.compose.ui.graphics.Brush brush;
    private final androidx.compose.ui.graphics.Shape shape;
    private final float width;

    static {
            return
    }

    private BorderModifierNodeElement(float r1, androidx.compose.ui.graphics.Brush r2, androidx.compose.ui.graphics.Shape r3) {
            r0 = this;
            r0.<init>()
            r0.width = r1
            r0.brush = r2
            r0.shape = r3
            return
    }

    public /* synthetic */ BorderModifierNodeElement(float r1, androidx.compose.ui.graphics.Brush r2, androidx.compose.ui.graphics.Shape r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    /* renamed from: copy-8Feqmps$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.BorderModifierNodeElement m256copy8Feqmps$default(androidx.compose.foundation.BorderModifierNodeElement r0, float r1, androidx.compose.ui.graphics.Brush r2, androidx.compose.ui.graphics.Shape r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            float r1 = r0.width
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            androidx.compose.ui.graphics.Brush r2 = r0.brush
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            androidx.compose.ui.graphics.Shape r3 = r0.shape
        L12:
            androidx.compose.foundation.BorderModifierNodeElement r0 = r0.m258copy8Feqmps(r1, r2, r3)
            return r0
    }

    /* renamed from: component1-D9Ej5fM  reason: not valid java name */
    public final float m257component1D9Ej5fM() {
            r1 = this;
            float r0 = r1.width
            return r0
    }

    public final androidx.compose.ui.graphics.Brush component2() {
            r1 = this;
            androidx.compose.ui.graphics.Brush r0 = r1.brush
            return r0
    }

    public final androidx.compose.ui.graphics.Shape component3() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            return r0
    }

    /* renamed from: copy-8Feqmps  reason: not valid java name */
    public final androidx.compose.foundation.BorderModifierNodeElement m258copy8Feqmps(float r3, androidx.compose.ui.graphics.Brush r4, androidx.compose.ui.graphics.Shape r5) {
            r2 = this;
            androidx.compose.foundation.BorderModifierNodeElement r0 = new androidx.compose.foundation.BorderModifierNodeElement
            r1 = 0
            r0.<init>(r3, r4, r5, r1)
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.BorderModifierNode create() {
            r5 = this;
            androidx.compose.foundation.BorderModifierNode r0 = new androidx.compose.foundation.BorderModifierNode
            float r1 = r5.width
            androidx.compose.ui.graphics.Brush r2 = r5.brush
            androidx.compose.ui.graphics.Shape r3 = r5.shape
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.BorderModifierNode create() {
            r1 = this;
            androidx.compose.foundation.BorderModifierNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.foundation.BorderModifierNodeElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.BorderModifierNodeElement r5 = (androidx.compose.foundation.BorderModifierNodeElement) r5
            float r1 = r4.width
            float r3 = r5.width
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.graphics.Brush r1 = r4.brush
            androidx.compose.ui.graphics.Brush r3 = r5.brush
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            androidx.compose.ui.graphics.Shape r1 = r4.shape
            androidx.compose.ui.graphics.Shape r5 = r5.shape
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final androidx.compose.ui.graphics.Brush getBrush() {
            r1 = this;
            androidx.compose.ui.graphics.Brush r0 = r1.brush
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getShape() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            return r0
    }

    /* renamed from: getWidth-D9Ej5fM  reason: not valid java name */
    public final float m259getWidthD9Ej5fM() {
            r1 = this;
            float r0 = r1.width
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            float r0 = r2.width
            int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
            int r0 = r0 * 31
            androidx.compose.ui.graphics.Brush r1 = r2.brush
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.Shape r1 = r2.shape
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "border"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.width
            androidx.compose.ui.unit.Dp r1 = androidx.compose.ui.unit.Dp.m6297boximpl(r1)
            java.lang.String r2 = "width"
            r0.set(r2, r1)
            androidx.compose.ui.graphics.Brush r0 = r3.brush
            boolean r0 = r0 instanceof androidx.compose.ui.graphics.SolidColor
            if (r0 == 0) goto L40
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            androidx.compose.ui.graphics.Brush r1 = r3.brush
            androidx.compose.ui.graphics.SolidColor r1 = (androidx.compose.ui.graphics.SolidColor) r1
            long r1 = r1.m4175getValue0d7_KjU()
            androidx.compose.ui.graphics.Color r1 = androidx.compose.ui.graphics.Color.m3830boximpl(r1)
            java.lang.String r2 = "color"
            r0.set(r2, r1)
            androidx.compose.ui.graphics.Brush r0 = r3.brush
            androidx.compose.ui.graphics.SolidColor r0 = (androidx.compose.ui.graphics.SolidColor) r0
            long r0 = r0.m4175getValue0d7_KjU()
            androidx.compose.ui.graphics.Color r0 = androidx.compose.ui.graphics.Color.m3830boximpl(r0)
            r4.setValue(r0)
            goto L4b
        L40:
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "brush"
            androidx.compose.ui.graphics.Brush r2 = r3.brush
            r0.set(r1, r2)
        L4b:
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "shape"
            androidx.compose.ui.graphics.Shape r1 = r3.shape
            r4.set(r0, r1)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "BorderModifierNodeElement(width="
            r0.<init>(r1)
            float r1 = r2.width
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", brush="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.graphics.Brush r1 = r2.brush
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", shape="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.graphics.Shape r1 = r2.shape
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.BorderModifierNode r2) {
            r1 = this;
            float r0 = r1.width
            r2.m255setWidth0680j_4(r0)
            androidx.compose.ui.graphics.Brush r0 = r1.brush
            r2.setBrush(r0)
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            r2.setShape(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.BorderModifierNode r1) {
            r0 = this;
            androidx.compose.foundation.BorderModifierNode r1 = (androidx.compose.foundation.BorderModifierNode) r1
            r0.update2(r1)
            return
    }
}
