package androidx.compose.ui.draw;
/* compiled from: PainterModifier.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000eHÆ\u0003JG\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001J\b\u0010#\u001a\u00020\u0002H\u0016J\u0013\u0010$\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001J\u0010\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0002H\u0016J\f\u0010.\u001a\u00020,*\u00020/H\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00060"}, d2 = {"Landroidx/compose/ui/draw/PainterElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/draw/PainterNode;", "painter", "Landroidx/compose/ui/graphics/painter/Painter;", "sizeToIntrinsics", "", "alignment", "Landroidx/compose/ui/Alignment;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "alpha", "", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "(Landroidx/compose/ui/graphics/painter/Painter;ZLandroidx/compose/ui/Alignment;Landroidx/compose/ui/layout/ContentScale;FLandroidx/compose/ui/graphics/ColorFilter;)V", "getAlignment", "()Landroidx/compose/ui/Alignment;", "getAlpha", "()F", "getColorFilter", "()Landroidx/compose/ui/graphics/ColorFilter;", "getContentScale", "()Landroidx/compose/ui/layout/ContentScale;", "getPainter", "()Landroidx/compose/ui/graphics/painter/Painter;", "getSizeToIntrinsics", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class PainterElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.draw.PainterNode> {
    private final androidx.compose.ui.Alignment alignment;
    private final float alpha;
    private final androidx.compose.ui.graphics.ColorFilter colorFilter;
    private final androidx.compose.ui.layout.ContentScale contentScale;
    private final androidx.compose.ui.graphics.painter.Painter painter;
    private final boolean sizeToIntrinsics;

    public PainterElement(androidx.compose.ui.graphics.painter.Painter r1, boolean r2, androidx.compose.ui.Alignment r3, androidx.compose.ui.layout.ContentScale r4, float r5, androidx.compose.ui.graphics.ColorFilter r6) {
            r0 = this;
            r0.<init>()
            r0.painter = r1
            r0.sizeToIntrinsics = r2
            r0.alignment = r3
            r0.contentScale = r4
            r0.alpha = r5
            r0.colorFilter = r6
            return
    }

    public static /* synthetic */ androidx.compose.ui.draw.PainterElement copy$default(androidx.compose.ui.draw.PainterElement r4, androidx.compose.ui.graphics.painter.Painter r5, boolean r6, androidx.compose.ui.Alignment r7, androidx.compose.ui.layout.ContentScale r8, float r9, androidx.compose.ui.graphics.ColorFilter r10, int r11, java.lang.Object r12) {
            r12 = r11 & 1
            if (r12 == 0) goto L6
            androidx.compose.ui.graphics.painter.Painter r5 = r4.painter
        L6:
            r12 = r11 & 2
            if (r12 == 0) goto Lc
            boolean r6 = r4.sizeToIntrinsics
        Lc:
            r12 = r6
            r6 = r11 & 4
            if (r6 == 0) goto L13
            androidx.compose.ui.Alignment r7 = r4.alignment
        L13:
            r0 = r7
            r6 = r11 & 8
            if (r6 == 0) goto L1a
            androidx.compose.ui.layout.ContentScale r8 = r4.contentScale
        L1a:
            r1 = r8
            r6 = r11 & 16
            if (r6 == 0) goto L21
            float r9 = r4.alpha
        L21:
            r2 = r9
            r6 = r11 & 32
            if (r6 == 0) goto L28
            androidx.compose.ui.graphics.ColorFilter r10 = r4.colorFilter
        L28:
            r3 = r10
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r0
            r10 = r1
            r11 = r2
            r12 = r3
            androidx.compose.ui.draw.PainterElement r4 = r6.copy(r7, r8, r9, r10, r11, r12)
            return r4
    }

    public final androidx.compose.ui.graphics.painter.Painter component1() {
            r1 = this;
            androidx.compose.ui.graphics.painter.Painter r0 = r1.painter
            return r0
    }

    public final boolean component2() {
            r1 = this;
            boolean r0 = r1.sizeToIntrinsics
            return r0
    }

    public final androidx.compose.ui.Alignment component3() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.alignment
            return r0
    }

    public final androidx.compose.ui.layout.ContentScale component4() {
            r1 = this;
            androidx.compose.ui.layout.ContentScale r0 = r1.contentScale
            return r0
    }

    public final float component5() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    public final androidx.compose.ui.graphics.ColorFilter component6() {
            r1 = this;
            androidx.compose.ui.graphics.ColorFilter r0 = r1.colorFilter
            return r0
    }

    public final androidx.compose.ui.draw.PainterElement copy(androidx.compose.ui.graphics.painter.Painter r9, boolean r10, androidx.compose.ui.Alignment r11, androidx.compose.ui.layout.ContentScale r12, float r13, androidx.compose.ui.graphics.ColorFilter r14) {
            r8 = this;
            androidx.compose.ui.draw.PainterElement r7 = new androidx.compose.ui.draw.PainterElement
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.draw.PainterNode create() {
            r1 = this;
            androidx.compose.ui.draw.PainterNode r0 = r1.create2()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    /* renamed from: create  reason: avoid collision after fix types in other method */
    public androidx.compose.ui.draw.PainterNode create2() {
            r8 = this;
            androidx.compose.ui.draw.PainterNode r7 = new androidx.compose.ui.draw.PainterNode
            androidx.compose.ui.graphics.painter.Painter r1 = r8.painter
            boolean r2 = r8.sizeToIntrinsics
            androidx.compose.ui.Alignment r3 = r8.alignment
            androidx.compose.ui.layout.ContentScale r4 = r8.contentScale
            float r5 = r8.alpha
            androidx.compose.ui.graphics.ColorFilter r6 = r8.colorFilter
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.draw.PainterElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.draw.PainterElement r5 = (androidx.compose.ui.draw.PainterElement) r5
            androidx.compose.ui.graphics.painter.Painter r1 = r4.painter
            androidx.compose.ui.graphics.painter.Painter r3 = r5.painter
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.sizeToIntrinsics
            boolean r3 = r5.sizeToIntrinsics
            if (r1 == r3) goto L1e
            return r2
        L1e:
            androidx.compose.ui.Alignment r1 = r4.alignment
            androidx.compose.ui.Alignment r3 = r5.alignment
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            androidx.compose.ui.layout.ContentScale r1 = r4.contentScale
            androidx.compose.ui.layout.ContentScale r3 = r5.contentScale
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L34
            return r2
        L34:
            float r1 = r4.alpha
            float r3 = r5.alpha
            int r1 = java.lang.Float.compare(r1, r3)
            if (r1 == 0) goto L3f
            return r2
        L3f:
            androidx.compose.ui.graphics.ColorFilter r1 = r4.colorFilter
            androidx.compose.ui.graphics.ColorFilter r5 = r5.colorFilter
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L4a
            return r2
        L4a:
            return r0
    }

    public final androidx.compose.ui.Alignment getAlignment() {
            r1 = this;
            androidx.compose.ui.Alignment r0 = r1.alignment
            return r0
    }

    public final float getAlpha() {
            r1 = this;
            float r0 = r1.alpha
            return r0
    }

    public final androidx.compose.ui.graphics.ColorFilter getColorFilter() {
            r1 = this;
            androidx.compose.ui.graphics.ColorFilter r0 = r1.colorFilter
            return r0
    }

    public final androidx.compose.ui.layout.ContentScale getContentScale() {
            r1 = this;
            androidx.compose.ui.layout.ContentScale r0 = r1.contentScale
            return r0
    }

    public final androidx.compose.ui.graphics.painter.Painter getPainter() {
            r1 = this;
            androidx.compose.ui.graphics.painter.Painter r0 = r1.painter
            return r0
    }

    public final boolean getSizeToIntrinsics() {
            r1 = this;
            boolean r0 = r1.sizeToIntrinsics
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.ui.graphics.painter.Painter r0 = r2.painter
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r2.sizeToIntrinsics
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.Alignment r1 = r2.alignment
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.layout.ContentScale r1 = r2.contentScale
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.alpha
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.ColorFilter r1 = r2.colorFilter
            if (r1 != 0) goto L32
            r1 = 0
            goto L36
        L32:
            int r1 = r1.hashCode()
        L36:
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "paint"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "painter"
            androidx.compose.ui.graphics.painter.Painter r2 = r3.painter
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.sizeToIntrinsics
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "sizeToIntrinsics"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "alignment"
            androidx.compose.ui.Alignment r2 = r3.alignment
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "contentScale"
            androidx.compose.ui.layout.ContentScale r2 = r3.contentScale
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.alpha
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "alpha"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            java.lang.String r0 = "colorFilter"
            androidx.compose.ui.graphics.ColorFilter r1 = r3.colorFilter
            r4.set(r0, r1)
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PainterElement(painter="
            r0.<init>(r1)
            androidx.compose.ui.graphics.painter.Painter r1 = r2.painter
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", sizeToIntrinsics="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.sizeToIntrinsics
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", alignment="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.Alignment r1 = r2.alignment
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", contentScale="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.layout.ContentScale r1 = r2.contentScale
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", alpha="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.alpha
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", colorFilter="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.graphics.ColorFilter r1 = r2.colorFilter
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.draw.PainterNode r1) {
            r0 = this;
            androidx.compose.ui.draw.PainterNode r1 = (androidx.compose.ui.draw.PainterNode) r1
            r0.update2(r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.ui.draw.PainterNode r5) {
            r4 = this;
            boolean r0 = r5.getSizeToIntrinsics()
            boolean r1 = r4.sizeToIntrinsics
            if (r0 != r1) goto L21
            if (r1 == 0) goto L1f
            androidx.compose.ui.graphics.painter.Painter r0 = r5.getPainter()
            long r0 = r0.mo4516getIntrinsicSizeNHjbRc()
            androidx.compose.ui.graphics.painter.Painter r2 = r4.painter
            long r2 = r2.mo4516getIntrinsicSizeNHjbRc()
            boolean r0 = androidx.compose.ui.geometry.Size.m3664equalsimpl0(r0, r2)
            if (r0 != 0) goto L1f
            goto L21
        L1f:
            r0 = 0
            goto L22
        L21:
            r0 = 1
        L22:
            androidx.compose.ui.graphics.painter.Painter r1 = r4.painter
            r5.setPainter(r1)
            boolean r1 = r4.sizeToIntrinsics
            r5.setSizeToIntrinsics(r1)
            androidx.compose.ui.Alignment r1 = r4.alignment
            r5.setAlignment(r1)
            androidx.compose.ui.layout.ContentScale r1 = r4.contentScale
            r5.setContentScale(r1)
            float r1 = r4.alpha
            r5.setAlpha(r1)
            androidx.compose.ui.graphics.ColorFilter r1 = r4.colorFilter
            r5.setColorFilter(r1)
            if (r0 == 0) goto L48
            r0 = r5
            androidx.compose.ui.node.LayoutModifierNode r0 = (androidx.compose.ui.node.LayoutModifierNode) r0
            androidx.compose.ui.node.LayoutModifierNodeKt.invalidateMeasurement(r0)
        L48:
            androidx.compose.ui.node.DrawModifierNode r5 = (androidx.compose.ui.node.DrawModifierNode) r5
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r5)
            return
    }
}
