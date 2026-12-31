package androidx.compose.material3;
/* compiled from: Ripple.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bB)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0013\u0010\u0013\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\u00020\nX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\u00020\u0005X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0018"}, d2 = {"Landroidx/compose/material3/RippleNodeFactory;", "Landroidx/compose/foundation/IndicationNodeFactory;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", "colorProducer", "Landroidx/compose/ui/graphics/ColorProducer;", "(ZFLandroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "color", "Landroidx/compose/ui/graphics/Color;", "(ZFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(ZFLandroidx/compose/ui/graphics/ColorProducer;J)V", "J", "F", "create", "Landroidx/compose/ui/node/DelegatableNode;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "equals", "other", "", "hashCode", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class RippleNodeFactory implements androidx.compose.foundation.IndicationNodeFactory {
    private final boolean bounded;
    private final long color;
    private final androidx.compose.ui.graphics.ColorProducer colorProducer;
    private final float radius;

    private RippleNodeFactory(boolean r7, float r8, long r9) {
            r6 = this;
            r3 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r4 = r9
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public /* synthetic */ RippleNodeFactory(boolean r1, float r2, long r3, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    private RippleNodeFactory(boolean r8, float r9, androidx.compose.ui.graphics.ColorProducer r10) {
            r7 = this;
            androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
            long r5 = r0.m3876getUnspecified0d7_KjU()
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r1.<init>(r2, r3, r4, r5)
            return
    }

    private RippleNodeFactory(boolean r1, float r2, androidx.compose.ui.graphics.ColorProducer r3, long r4) {
            r0 = this;
            r0.<init>()
            r0.bounded = r1
            r0.radius = r2
            r0.colorProducer = r3
            r0.color = r4
            return
    }

    public /* synthetic */ RippleNodeFactory(boolean r1, float r2, androidx.compose.ui.graphics.ColorProducer r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    public static final /* synthetic */ long access$getColor$p(androidx.compose.material3.RippleNodeFactory r2) {
            long r0 = r2.color
            return r0
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public androidx.compose.ui.node.DelegatableNode create(androidx.compose.foundation.interaction.InteractionSource r8) {
            r7 = this;
            androidx.compose.ui.graphics.ColorProducer r0 = r7.colorProducer
            if (r0 != 0) goto Lb
            androidx.compose.material3.RippleNodeFactory$create$colorProducer$1 r0 = new androidx.compose.material3.RippleNodeFactory$create$colorProducer$1
            r0.<init>(r7)
            androidx.compose.ui.graphics.ColorProducer r0 = (androidx.compose.ui.graphics.ColorProducer) r0
        Lb:
            r5 = r0
            androidx.compose.material3.DelegatingThemeAwareRippleNode r0 = new androidx.compose.material3.DelegatingThemeAwareRippleNode
            boolean r3 = r7.bounded
            float r4 = r7.radius
            r6 = 0
            r1 = r0
            r2 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            return r0
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            if (r4 != r5) goto L4
            r5 = 1
            return r5
        L4:
            boolean r0 = r5 instanceof androidx.compose.material3.RippleNodeFactory
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            boolean r0 = r4.bounded
            androidx.compose.material3.RippleNodeFactory r5 = (androidx.compose.material3.RippleNodeFactory) r5
            boolean r2 = r5.bounded
            if (r0 == r2) goto L13
            return r1
        L13:
            float r0 = r4.radius
            float r2 = r5.radius
            boolean r0 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r0, r2)
            if (r0 != 0) goto L1e
            return r1
        L1e:
            androidx.compose.ui.graphics.ColorProducer r0 = r4.colorProducer
            androidx.compose.ui.graphics.ColorProducer r2 = r5.colorProducer
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L29
            return r1
        L29:
            long r0 = r4.color
            long r2 = r5.color
            boolean r5 = androidx.compose.ui.graphics.Color.m3841equalsimpl0(r0, r2)
            return r5
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public int hashCode() {
            r3 = this;
            boolean r0 = r3.bounded
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            float r1 = r3.radius
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.graphics.ColorProducer r1 = r3.colorProducer
            if (r1 == 0) goto L1a
            int r1 = r1.hashCode()
            goto L1b
        L1a:
            r1 = 0
        L1b:
            int r0 = r0 + r1
            int r0 = r0 * 31
            long r1 = r3.color
            int r1 = androidx.compose.ui.graphics.Color.m3847hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }
}
