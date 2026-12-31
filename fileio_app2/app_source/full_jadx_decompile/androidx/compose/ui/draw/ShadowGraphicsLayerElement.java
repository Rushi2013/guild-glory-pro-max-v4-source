package androidx.compose.ui.draw;
/* compiled from: Shadow.kt */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0002\u0010\fJ\u0016\u0010\u0018\u001a\u00020\u0004HÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0013J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u0016\u0010\u001c\u001a\u00020\nHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u000eJ\u0016\u0010\u001e\u001a\u00020\nHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u000eJE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b!\u0010\"J\b\u0010#\u001a\u00020\u0002H\u0016J\u0019\u0010$\u001a\u0013\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%¢\u0006\u0002\b(H\u0002J\u0013\u0010)\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010+HÖ\u0003J\t\u0010,\u001a\u00020-HÖ\u0001J\t\u0010.\u001a\u00020/HÖ\u0001J\u0010\u00100\u001a\u00020'2\u0006\u00101\u001a\u00020\u0002H\u0016J\f\u00102\u001a\u00020'*\u000203H\u0016R\u0019\u0010\t\u001a\u00020\nø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u000b\u001a\u00020\nø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0017\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00064"}, d2 = {"Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/ui/graphics/BlockGraphicsLayerModifier;", "elevation", "Landroidx/compose/ui/unit/Dp;", "shape", "Landroidx/compose/ui/graphics/Shape;", "clip", "", "ambientColor", "Landroidx/compose/ui/graphics/Color;", "spotColor", "(FLandroidx/compose/ui/graphics/Shape;ZJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAmbientColor-0d7_KjU", "()J", "J", "getClip", "()Z", "getElevation-D9Ej5fM", "()F", "F", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "getSpotColor-0d7_KjU", "component1", "component1-D9Ej5fM", "component2", "component3", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "copy", "copy-gNMxBKI", "(FLandroidx/compose/ui/graphics/Shape;ZJJ)Landroidx/compose/ui/draw/ShadowGraphicsLayerElement;", "create", "createBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", "Lkotlin/ExtensionFunctionType;", "equals", "other", "", "hashCode", "", "toString", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ShadowGraphicsLayerElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.ui.graphics.BlockGraphicsLayerModifier> {
    public static final int $stable = 0;
    private final long ambientColor;
    private final boolean clip;
    private final float elevation;
    private final androidx.compose.ui.graphics.Shape shape;
    private final long spotColor;

    static {
            return
    }

    private ShadowGraphicsLayerElement(float r1, androidx.compose.ui.graphics.Shape r2, boolean r3, long r4, long r6) {
            r0 = this;
            r0.<init>()
            r0.elevation = r1
            r0.shape = r2
            r0.clip = r3
            r0.ambientColor = r4
            r0.spotColor = r6
            return
    }

    public /* synthetic */ ShadowGraphicsLayerElement(float r1, androidx.compose.ui.graphics.Shape r2, boolean r3, long r4, long r6, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r6)
            return
    }

    /* renamed from: copy-gNMxBKI$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.draw.ShadowGraphicsLayerElement m3495copygNMxBKI$default(androidx.compose.ui.draw.ShadowGraphicsLayerElement r5, float r6, androidx.compose.ui.graphics.Shape r7, boolean r8, long r9, long r11, int r13, java.lang.Object r14) {
            r14 = r13 & 1
            if (r14 == 0) goto L6
            float r6 = r5.elevation
        L6:
            r14 = r13 & 2
            if (r14 == 0) goto Lc
            androidx.compose.ui.graphics.Shape r7 = r5.shape
        Lc:
            r14 = r7
            r7 = r13 & 4
            if (r7 == 0) goto L13
            boolean r8 = r5.clip
        L13:
            r0 = r8
            r7 = r13 & 8
            if (r7 == 0) goto L1a
            long r9 = r5.ambientColor
        L1a:
            r1 = r9
            r7 = r13 & 16
            if (r7 == 0) goto L21
            long r11 = r5.spotColor
        L21:
            r3 = r11
            r7 = r5
            r8 = r6
            r9 = r14
            r10 = r0
            r11 = r1
            r13 = r3
            androidx.compose.ui.draw.ShadowGraphicsLayerElement r5 = r7.m3499copygNMxBKI(r8, r9, r10, r11, r13)
            return r5
    }

    private final kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> createBlock() {
            r1 = this;
            androidx.compose.ui.draw.ShadowGraphicsLayerElement$createBlock$1 r0 = new androidx.compose.ui.draw.ShadowGraphicsLayerElement$createBlock$1
            r0.<init>(r1)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            return r0
    }

    /* renamed from: component1-D9Ej5fM  reason: not valid java name */
    public final float m3496component1D9Ej5fM() {
            r1 = this;
            float r0 = r1.elevation
            return r0
    }

    public final androidx.compose.ui.graphics.Shape component2() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            return r0
    }

    public final boolean component3() {
            r1 = this;
            boolean r0 = r1.clip
            return r0
    }

    /* renamed from: component4-0d7_KjU  reason: not valid java name */
    public final long m3497component40d7_KjU() {
            r2 = this;
            long r0 = r2.ambientColor
            return r0
    }

    /* renamed from: component5-0d7_KjU  reason: not valid java name */
    public final long m3498component50d7_KjU() {
            r2 = this;
            long r0 = r2.spotColor
            return r0
    }

    /* renamed from: copy-gNMxBKI  reason: not valid java name */
    public final androidx.compose.ui.draw.ShadowGraphicsLayerElement m3499copygNMxBKI(float r11, androidx.compose.ui.graphics.Shape r12, boolean r13, long r14, long r16) {
            r10 = this;
            androidx.compose.ui.draw.ShadowGraphicsLayerElement r9 = new androidx.compose.ui.draw.ShadowGraphicsLayerElement
            r8 = 0
            r0 = r9
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r6 = r16
            r0.<init>(r1, r2, r3, r4, r6, r8)
            return r9
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.ui.graphics.BlockGraphicsLayerModifier create() {
            r1 = this;
            androidx.compose.ui.graphics.BlockGraphicsLayerModifier r0 = r1.create2()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    /* renamed from: create  reason: avoid collision after fix types in other method */
    public androidx.compose.ui.graphics.BlockGraphicsLayerModifier create2() {
            r2 = this;
            androidx.compose.ui.graphics.BlockGraphicsLayerModifier r0 = new androidx.compose.ui.graphics.BlockGraphicsLayerModifier
            kotlin.jvm.functions.Function1 r1 = r2.createBlock()
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.ui.draw.ShadowGraphicsLayerElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.ui.draw.ShadowGraphicsLayerElement r8 = (androidx.compose.ui.draw.ShadowGraphicsLayerElement) r8
            float r1 = r7.elevation
            float r3 = r8.elevation
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            androidx.compose.ui.graphics.Shape r1 = r7.shape
            androidx.compose.ui.graphics.Shape r3 = r8.shape
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            boolean r1 = r7.clip
            boolean r3 = r8.clip
            if (r1 == r3) goto L29
            return r2
        L29:
            long r3 = r7.ambientColor
            long r5 = r8.ambientColor
            boolean r1 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r1 != 0) goto L34
            return r2
        L34:
            long r3 = r7.spotColor
            long r5 = r8.spotColor
            boolean r8 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r3, r5)
            if (r8 != 0) goto L3f
            return r2
        L3f:
            return r0
    }

    /* renamed from: getAmbientColor-0d7_KjU  reason: not valid java name */
    public final long m3500getAmbientColor0d7_KjU() {
            r2 = this;
            long r0 = r2.ambientColor
            return r0
    }

    public final boolean getClip() {
            r1 = this;
            boolean r0 = r1.clip
            return r0
    }

    /* renamed from: getElevation-D9Ej5fM  reason: not valid java name */
    public final float m3501getElevationD9Ej5fM() {
            r1 = this;
            float r0 = r1.elevation
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getShape() {
            r1 = this;
            androidx.compose.ui.graphics.Shape r0 = r1.shape
            return r0
    }

    /* renamed from: getSpotColor-0d7_KjU  reason: not valid java name */
    public final long m3502getSpotColor0d7_KjU() {
            r2 = this;
            long r0 = r2.spotColor
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r3 = this;
            float r0 = r3.elevation
            int r0 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r0)
            int r0 = r0 * 31
            androidx.compose.ui.graphics.Shape r1 = r3.shape
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r3.clip
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.ambientColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.spotColor
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "shadow"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.elevation
            androidx.compose.ui.unit.Dp r1 = androidx.compose.ui.unit.Dp.m6297boximpl(r1)
            java.lang.String r2 = "elevation"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "shape"
            androidx.compose.ui.graphics.Shape r2 = r3.shape
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.clip
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "clip"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            long r1 = r3.ambientColor
            androidx.compose.ui.graphics.Color r1 = androidx.compose.ui.graphics.Color.m3830boximpl(r1)
            java.lang.String r2 = "ambientColor"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            long r0 = r3.spotColor
            androidx.compose.ui.graphics.Color r0 = androidx.compose.ui.graphics.Color.m3830boximpl(r0)
            java.lang.String r1 = "spotColor"
            r4.set(r1, r0)
            return
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ShadowGraphicsLayerElement(elevation="
            r0.<init>(r1)
            float r1 = r3.elevation
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", shape="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.graphics.Shape r1 = r3.shape
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", clip="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r3.clip
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", ambientColor="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.ambientColor
            java.lang.String r1 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", spotColor="
            java.lang.StringBuilder r0 = r0.append(r1)
            long r1 = r3.spotColor
            java.lang.String r1 = androidx.compose.ui.graphics.Color.m3848toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.ui.graphics.BlockGraphicsLayerModifier r1) {
            r0 = this;
            androidx.compose.ui.graphics.BlockGraphicsLayerModifier r1 = (androidx.compose.ui.graphics.BlockGraphicsLayerModifier) r1
            r0.update2(r1)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.ui.graphics.BlockGraphicsLayerModifier r2) {
            r1 = this;
            kotlin.jvm.functions.Function1 r0 = r1.createBlock()
            r2.setLayerBlock(r0)
            r2.invalidateLayerBlock()
            return
    }
}
