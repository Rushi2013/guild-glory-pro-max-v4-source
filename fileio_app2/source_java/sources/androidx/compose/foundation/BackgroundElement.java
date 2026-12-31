package androidx.compose.foundation;
/* compiled from: Background.kt */
@kotlin.Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BD\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000f¢\u0006\u0002\u0010\u0010J\b\u0010\u0012\u001a\u00020\u0002H\u0016J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0002H\u0016J\f\u0010\u001b\u001a\u00020\u000e*\u00020\rH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0003\u001a\u00020\u0004X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0011R\u001f\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f¢\u0006\u0002\b\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/BackgroundElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/BackgroundNode;", "color", "Landroidx/compose/ui/graphics/Color;", "brush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "", "shape", "Landroidx/compose/ui/graphics/Shape;", "inspectorInfo", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "(JLandroidx/compose/ui/graphics/Brush;FLandroidx/compose/ui/graphics/Shape;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "J", "create", "equals", "", "other", "", "hashCode", "", "update", "node", "inspectableProperties", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BackgroundElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.BackgroundNode> {
    private final float alpha;
    private final androidx.compose.ui.graphics.Brush brush;
    private final long color;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> inspectorInfo;
    private final androidx.compose.ui.graphics.Shape shape;

    private BackgroundElement(long r1, androidx.compose.ui.graphics.Brush r3, float r4, androidx.compose.ui.graphics.Shape r5, kotlin.jvm.functions.Function1<? super androidx.compose.ui.platform.InspectorInfo, kotlin.Unit> r6) {
            r0 = this;
            r0.<init>()
            r0.color = r1
            r0.brush = r3
            r0.alpha = r4
            r0.shape = r5
            r0.inspectorInfo = r6
            return
    }

    public /* synthetic */ BackgroundElement(long r11, androidx.compose.ui.graphics.Brush r13, float r14, androidx.compose.ui.graphics.Shape r15, kotlin.jvm.functions.Function1 r16, int r17, kotlin.jvm.internal.DefaultConstructorMarker r18) {
            r10 = this;
            r0 = r17 & 1
            if (r0 == 0) goto Lc
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r0 = r0.m3876getUnspecified0d7_KjU()
            r3 = r0
            goto Ld
        Lc:
            r3 = r11
        Ld:
            r0 = r17 & 2
            if (r0 == 0) goto L14
            r0 = 0
            r5 = r0
            goto L15
        L14:
            r5 = r13
        L15:
            r9 = 0
            r2 = r10
            r6 = r14
            r7 = r15
            r8 = r16
            r2.<init>(r3, r5, r6, r7, r8, r9)
            return
    }

    public /* synthetic */ BackgroundElement(long r1, androidx.compose.ui.graphics.Brush r3, float r4, androidx.compose.ui.graphics.Shape r5, kotlin.jvm.functions.Function1 r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r3, r4, r5, r6)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.BackgroundNode create() {
            r8 = this;
            androidx.compose.foundation.BackgroundNode r7 = new androidx.compose.foundation.BackgroundNode
            long r1 = r8.color
            androidx.compose.ui.graphics.Brush r3 = r8.brush
            float r4 = r8.alpha
            androidx.compose.ui.graphics.Shape r5 = r8.shape
            r6 = 0
            r0 = r7
            r0.<init>(r1, r3, r4, r5, r6)
            return r7
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.BackgroundNode create() {
            r1 = this;
            androidx.compose.foundation.BackgroundNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r6) {
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.BackgroundElement
            if (r0 == 0) goto L7
            androidx.compose.foundation.BackgroundElement r6 = (androidx.compose.foundation.BackgroundElement) r6
            goto L8
        L7:
            r6 = 0
        L8:
            r0 = 0
            if (r6 != 0) goto Lc
            return r0
        Lc:
            long r1 = r5.color
            long r3 = r6.color
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r1, r3)
            if (r1 == 0) goto L33
            androidx.compose.ui.graphics.Brush r1 = r5.brush
            androidx.compose.ui.graphics.Brush r2 = r6.brush
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 == 0) goto L33
            float r1 = r5.alpha
            float r2 = r6.alpha
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L33
            androidx.compose.ui.graphics.Shape r1 = r5.shape
            androidx.compose.ui.graphics.Shape r6 = r6.shape
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r6 == 0) goto L33
            r0 = 1
        L33:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            long r0 = r2.color
            int r0 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r0)
            int r0 = r0 * 31
            androidx.compose.ui.graphics.Brush r1 = r2.brush
            if (r1 == 0) goto L11
            int r1 = r1.hashCode()
            goto L12
        L11:
            r1 = 0
        L12:
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.alpha
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.Shape r1 = r2.shape
            int r1 = r1.hashCode()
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

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.BackgroundNode r3) {
            r2 = this;
            long r0 = r2.color
            r3.m238setColor8_81llA(r0)
            androidx.compose.ui.graphics.Brush r0 = r2.brush
            r3.setBrush(r0)
            float r0 = r2.alpha
            r3.setAlpha(r0)
            androidx.compose.ui.graphics.Shape r0 = r2.shape
            r3.setShape(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.BackgroundNode r1) {
            r0 = this;
            androidx.compose.foundation.BackgroundNode r1 = (androidx.compose.foundation.BackgroundNode) r1
            r0.update2(r1)
            return
    }
}
