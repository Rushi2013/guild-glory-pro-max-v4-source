package androidx.compose.foundation;
/* compiled from: Magnifier.android.kt */
@kotlin.Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0097\u0001\u0012\u0017\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007\u0012\u001b\b\u0002\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\b\u0007\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\n\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0002\u0010\u0017J\b\u0010\u001a\u001a\u00020\u0002H\u0016J\u0013\u0010\u001b\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0096\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0002H\u0016J\f\u0010\"\u001a\u00020\u000b*\u00020#H\u0016R\u000e\u0010\u0014\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\u00020\u0012X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0018R\u0016\u0010\u0013\u001a\u00020\u0012X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0018R!\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0002\b\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\u00020\nX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u0019R\u001f\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006$"}, d2 = {"Landroidx/compose/foundation/MagnifierElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/foundation/MagnifierNode;", "sourceCenter", "Lkotlin/Function1;", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/geometry/Offset;", "Lkotlin/ExtensionFunctionType;", "magnifierCenter", "onSizeChanged", "Landroidx/compose/ui/unit/DpSize;", "", "zoom", "", "useTextDefault", "", "size", "cornerRadius", "Landroidx/compose/ui/unit/Dp;", "elevation", "clippingEnabled", "platformMagnifierFactory", "Landroidx/compose/foundation/PlatformMagnifierFactory;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;FZJFFZLandroidx/compose/foundation/PlatformMagnifierFactory;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "F", "J", "create", "equals", "other", "", "hashCode", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MagnifierElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.foundation.MagnifierNode> {
    public static final int $stable = 0;
    private final boolean clippingEnabled;
    private final float cornerRadius;
    private final float elevation;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> magnifierCenter;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.DpSize, kotlin.Unit> onSizeChanged;
    private final androidx.compose.foundation.PlatformMagnifierFactory platformMagnifierFactory;
    private final long size;
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> sourceCenter;
    private final boolean useTextDefault;
    private final float zoom;

    static {
            return
    }

    private MagnifierElement(kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r1, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r2, kotlin.jvm.functions.Function1<? super androidx.compose.ui.unit.DpSize, kotlin.Unit> r3, float r4, boolean r5, long r6, float r8, float r9, boolean r10, androidx.compose.foundation.PlatformMagnifierFactory r11) {
            r0 = this;
            r0.<init>()
            r0.sourceCenter = r1
            r0.magnifierCenter = r2
            r0.onSizeChanged = r3
            r0.zoom = r4
            r0.useTextDefault = r5
            r0.size = r6
            r0.cornerRadius = r8
            r0.elevation = r9
            r0.clippingEnabled = r10
            r0.platformMagnifierFactory = r11
            return
    }

    public /* synthetic */ MagnifierElement(kotlin.jvm.functions.Function1 r17, kotlin.jvm.functions.Function1 r18, kotlin.jvm.functions.Function1 r19, float r20, boolean r21, long r22, float r24, float r25, boolean r26, androidx.compose.foundation.PlatformMagnifierFactory r27, int r28, kotlin.jvm.internal.DefaultConstructorMarker r29) {
            r16 = this;
            r0 = r28
            r1 = r0 & 2
            r2 = 0
            if (r1 == 0) goto L9
            r5 = r2
            goto Lb
        L9:
            r5 = r18
        Lb:
            r1 = r0 & 4
            if (r1 == 0) goto L11
            r6 = r2
            goto L13
        L11:
            r6 = r19
        L13:
            r1 = r0 & 8
            if (r1 == 0) goto L1b
            r1 = 2143289344(0x7fc00000, float:NaN)
            r7 = r1
            goto L1d
        L1b:
            r7 = r20
        L1d:
            r1 = r0 & 16
            if (r1 == 0) goto L24
            r1 = 0
            r8 = r1
            goto L26
        L24:
            r8 = r21
        L26:
            r1 = r0 & 32
            if (r1 == 0) goto L32
            androidx.compose.ui.unit.DpSize$Companion r1 = androidx.compose.ui.unit.DpSize.Companion
            long r1 = r1.m6406getUnspecifiedMYxV2XQ()
            r9 = r1
            goto L34
        L32:
            r9 = r22
        L34:
            r1 = r0 & 64
            if (r1 == 0) goto L40
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
            r11 = r1
            goto L42
        L40:
            r11 = r24
        L42:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L4e
            androidx.compose.ui.unit.Dp$Companion r1 = androidx.compose.ui.unit.Dp.Companion
            float r1 = r1.m6319getUnspecifiedD9Ej5fM()
            r12 = r1
            goto L50
        L4e:
            r12 = r25
        L50:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L57
            r0 = 1
            r13 = r0
            goto L59
        L57:
            r13 = r26
        L59:
            r15 = 0
            r3 = r16
            r4 = r17
            r14 = r27
            r3.<init>(r4, r5, r6, r7, r8, r9, r11, r12, r13, r14, r15)
            return
    }

    public /* synthetic */ MagnifierElement(kotlin.jvm.functions.Function1 r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function1 r3, float r4, boolean r5, long r6, float r8, float r9, boolean r10, androidx.compose.foundation.PlatformMagnifierFactory r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.foundation.MagnifierNode create() {
            r14 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r1 = r14.sourceCenter
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r2 = r14.magnifierCenter
            float r4 = r14.zoom
            boolean r5 = r14.useTextDefault
            long r6 = r14.size
            float r8 = r14.cornerRadius
            float r9 = r14.elevation
            boolean r10 = r14.clippingEnabled
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.DpSize, kotlin.Unit> r3 = r14.onSizeChanged
            androidx.compose.foundation.PlatformMagnifierFactory r11 = r14.platformMagnifierFactory
            androidx.compose.foundation.MagnifierNode r13 = new androidx.compose.foundation.MagnifierNode
            r12 = 0
            r0 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11, r12)
            return r13
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.foundation.MagnifierNode create() {
            r1 = this;
            androidx.compose.foundation.MagnifierNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.foundation.MagnifierElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r1 = r7.sourceCenter
            androidx.compose.foundation.MagnifierElement r8 = (androidx.compose.foundation.MagnifierElement) r8
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r3 = r8.sourceCenter
            if (r1 == r3) goto L13
            return r2
        L13:
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r1 = r7.magnifierCenter
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r3 = r8.magnifierCenter
            if (r1 == r3) goto L1a
            return r2
        L1a:
            float r1 = r7.zoom
            float r3 = r8.zoom
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L64
            boolean r1 = r7.useTextDefault
            boolean r3 = r8.useTextDefault
            if (r1 == r3) goto L29
            return r2
        L29:
            long r3 = r7.size
            long r5 = r8.size
            boolean r1 = androidx.compose.ui.unit.DpSize.m6394equalsimpl0(r3, r5)
            if (r1 != 0) goto L34
            return r2
        L34:
            float r1 = r7.cornerRadius
            float r3 = r8.cornerRadius
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L3f
            return r2
        L3f:
            float r1 = r7.elevation
            float r3 = r8.elevation
            boolean r1 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r3)
            if (r1 != 0) goto L4a
            return r2
        L4a:
            boolean r1 = r7.clippingEnabled
            boolean r3 = r8.clippingEnabled
            if (r1 == r3) goto L51
            return r2
        L51:
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.DpSize, kotlin.Unit> r1 = r7.onSizeChanged
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.DpSize, kotlin.Unit> r3 = r8.onSizeChanged
            if (r1 == r3) goto L58
            return r2
        L58:
            androidx.compose.foundation.PlatformMagnifierFactory r1 = r7.platformMagnifierFactory
            androidx.compose.foundation.PlatformMagnifierFactory r8 = r8.platformMagnifierFactory
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)
            if (r8 != 0) goto L63
            return r2
        L63:
            return r0
        L64:
            return r2
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r5 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r0 = r5.sourceCenter
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r1 = r5.magnifierCenter
            r2 = 0
            if (r1 == 0) goto L12
            int r1 = r1.hashCode()
            goto L13
        L12:
            r1 = r2
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r5.zoom
            int r1 = java.lang.Float.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r5.useTextDefault
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r3 = r5.size
            int r1 = androidx.compose.ui.unit.DpSize.m6399hashCodeimpl(r3)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r5.cornerRadius
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r5.elevation
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r5.clippingEnabled
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.DpSize, kotlin.Unit> r1 = r5.onSizeChanged
            if (r1 == 0) goto L54
            int r2 = r1.hashCode()
        L54:
            int r0 = r0 + r2
            int r0 = r0 * 31
            androidx.compose.foundation.PlatformMagnifierFactory r1 = r5.platformMagnifierFactory
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "magnifier"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "sourceCenter"
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r2 = r3.sourceCenter
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "magnifierCenter"
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r2 = r3.magnifierCenter
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.zoom
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            java.lang.String r2 = "zoom"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            long r1 = r3.size
            androidx.compose.ui.unit.DpSize r1 = androidx.compose.ui.unit.DpSize.m6385boximpl(r1)
            java.lang.String r2 = "size"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.cornerRadius
            androidx.compose.ui.unit.Dp r1 = androidx.compose.ui.unit.Dp.m6297boximpl(r1)
            java.lang.String r2 = "cornerRadius"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            float r1 = r3.elevation
            androidx.compose.ui.unit.Dp r1 = androidx.compose.ui.unit.Dp.m6297boximpl(r1)
            java.lang.String r2 = "elevation"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            boolean r0 = r3.clippingEnabled
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.String r1 = "clippingEnabled"
            r4.set(r1, r0)
            return
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.foundation.MagnifierNode r13) {
            r12 = this;
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r1 = r12.sourceCenter
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.Density, androidx.compose.ui.geometry.Offset> r2 = r12.magnifierCenter
            float r3 = r12.zoom
            boolean r4 = r12.useTextDefault
            long r5 = r12.size
            float r7 = r12.cornerRadius
            float r8 = r12.elevation
            boolean r9 = r12.clippingEnabled
            kotlin.jvm.functions.Function1<androidx.compose.ui.unit.DpSize, kotlin.Unit> r10 = r12.onSizeChanged
            androidx.compose.foundation.PlatformMagnifierFactory r11 = r12.platformMagnifierFactory
            r0 = r13
            r0.m300update5F03MCQ(r1, r2, r3, r4, r5, r7, r8, r9, r10, r11)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.foundation.MagnifierNode r1) {
            r0 = this;
            androidx.compose.foundation.MagnifierNode r1 = (androidx.compose.foundation.MagnifierNode) r1
            r0.update2(r1)
            return
    }
}
