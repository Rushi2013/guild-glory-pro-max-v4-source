package androidx.compose.material.ripple;
/* compiled from: CommonRipple.kt */
@kotlin.Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\rJ*\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u0013H\u0016J\u0010\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0010H\u0016J\f\u0010\u001d\u001a\u00020\u0013*\u00020\u001eH\u0016R\u001a\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, d2 = {"Landroidx/compose/material/ripple/CommonRippleNode;", "Landroidx/compose/material/ripple/RippleNode;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "bounded", "", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "rippleAlpha", "Lkotlin/Function0;", "Landroidx/compose/material/ripple/RippleAlpha;", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "ripples", "Landroidx/collection/MutableScatterMap;", "Landroidx/compose/foundation/interaction/PressInteraction$Press;", "Landroidx/compose/material/ripple/RippleAnimation;", "addRipple", "", "interaction", "size", "Landroidx/compose/ui/geometry/Size;", "targetRadius", "", "addRipple-12SF9DM", "(Landroidx/compose/foundation/interaction/PressInteraction$Press;JF)V", "onDetach", "removeRipple", "drawRipples", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "material-ripple_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class CommonRippleNode extends androidx.compose.material.ripple.RippleNode {
    public static final int $stable = 8;
    private final androidx.collection.MutableScatterMap<androidx.compose.foundation.interaction.PressInteraction.Press, androidx.compose.material.ripple.RippleAnimation> ripples;

    static {
            return
    }

    private CommonRippleNode(androidx.compose.foundation.interaction.InteractionSource r8, boolean r9, float r10, androidx.compose.ui.graphics.ColorProducer r11, kotlin.jvm.functions.Function0<androidx.compose.material.ripple.RippleAlpha> r12) {
            r7 = this;
            r6 = 0
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.collection.MutableScatterMap r8 = new androidx.collection.MutableScatterMap
            r9 = 1
            r10 = 0
            r11 = 0
            r8.<init>(r11, r9, r10)
            r7.ripples = r8
            return
    }

    public /* synthetic */ CommonRippleNode(androidx.compose.foundation.interaction.InteractionSource r1, boolean r2, float r3, androidx.compose.ui.graphics.ColorProducer r4, kotlin.jvm.functions.Function0 r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ androidx.collection.MutableScatterMap access$getRipples$p(androidx.compose.material.ripple.CommonRippleNode r0) {
            androidx.collection.MutableScatterMap<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.material.ripple.RippleAnimation> r0 = r0.ripples
            return r0
    }

    @Override // androidx.compose.material.ripple.RippleNode
    /* renamed from: addRipple-12SF9DM */
    public void mo1413addRipple12SF9DM(androidx.compose.foundation.interaction.PressInteraction.Press r18, long r19, float r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            androidx.collection.MutableScatterMap<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.material.ripple.RippleAnimation> r2 = r0.ripples
            androidx.collection.ScatterMap r2 = (androidx.collection.ScatterMap) r2
            java.lang.Object[] r3 = r2.keys
            java.lang.Object[] r4 = r2.values
            long[] r2 = r2.metadata
            int r5 = r2.length
            int r5 = r5 + (-2)
            if (r5 < 0) goto L53
            r6 = 0
            r7 = r6
        L15:
            r8 = r2[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L4e
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r6
        L2f:
            if (r12 >= r10) goto L4c
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L48
            int r13 = r7 << 3
            int r13 = r13 + r12
            r14 = r3[r13]
            r13 = r4[r13]
            androidx.compose.material.ripple.RippleAnimation r13 = (androidx.compose.material.ripple.RippleAnimation) r13
            androidx.compose.foundation.interaction.PressInteraction$Press r14 = (androidx.compose.foundation.interaction.PressInteraction.Press) r14
            r13.finish()
        L48:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L2f
        L4c:
            if (r10 != r11) goto L53
        L4e:
            if (r7 == r5) goto L53
            int r7 = r7 + 1
            goto L15
        L53:
            boolean r2 = r17.getBounded()
            r3 = 0
            if (r2 == 0) goto L63
            long r4 = r18.m528getPressPositionF1C5BW0()
            androidx.compose.ui.geometry.Offset r2 = androidx.compose.ui.geometry.Offset.m3588boximpl(r4)
            goto L64
        L63:
            r2 = r3
        L64:
            androidx.compose.material.ripple.RippleAnimation r4 = new androidx.compose.material.ripple.RippleAnimation
            boolean r5 = r17.getBounded()
            r6 = r21
            r4.<init>(r2, r6, r5, r3)
            androidx.collection.MutableScatterMap<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.material.ripple.RippleAnimation> r2 = r0.ripples
            r2.set(r1, r4)
            kotlinx.coroutines.CoroutineScope r5 = r17.getCoroutineScope()
            androidx.compose.material.ripple.CommonRippleNode$addRipple$2 r2 = new androidx.compose.material.ripple.CommonRippleNode$addRipple$2
            r2.<init>(r4, r0, r1, r3)
            r8 = r2
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            r9 = 3
            r10 = 0
            r6 = 0
            r7 = 0
            kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
            r1 = r0
            androidx.compose.ui.node.DrawModifierNode r1 = (androidx.compose.ui.node.DrawModifierNode) r1
            androidx.compose.ui.node.DrawModifierNodeKt.invalidateDraw(r1)
            return
    }

    @Override // androidx.compose.material.ripple.RippleNode
    public void drawRipples(androidx.compose.ui.graphics.drawscope.DrawScope r24) {
            r23 = this;
            kotlin.jvm.functions.Function0 r0 = r23.getRippleAlpha()
            java.lang.Object r0 = r0.invoke()
            androidx.compose.material.ripple.RippleAlpha r0 = (androidx.compose.material.ripple.RippleAlpha) r0
            float r0 = r0.getPressedAlpha()
            r1 = 0
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 != 0) goto L17
            r9 = r23
            goto Lad
        L17:
            r9 = r23
            androidx.collection.MutableScatterMap<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.material.ripple.RippleAnimation> r1 = r9.ripples
            androidx.collection.ScatterMap r1 = (androidx.collection.ScatterMap) r1
            java.lang.Object[] r10 = r1.keys
            java.lang.Object[] r11 = r1.values
            long[] r12 = r1.metadata
            int r1 = r12.length
            int r13 = r1 + (-2)
            if (r13 < 0) goto Lad
            r15 = 0
        L29:
            r1 = r12[r15]
            long r3 = ~r1
            r5 = 7
            long r3 = r3 << r5
            long r3 = r3 & r1
            r5 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r3 = r3 & r5
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 == 0) goto La1
            int r3 = r15 - r13
            int r3 = ~r3
            int r3 = r3 >>> 31
            r8 = 8
            int r7 = 8 - r3
            r16 = r1
            r6 = 0
        L45:
            if (r6 >= r7) goto L98
            r1 = 255(0xff, double:1.26E-321)
            long r1 = r16 & r1
            r3 = 128(0x80, double:6.3E-322)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L85
            int r1 = r15 << 3
            int r1 = r1 + r6
            r2 = r10[r1]
            r1 = r11[r1]
            r5 = r1
            androidx.compose.material.ripple.RippleAnimation r5 = (androidx.compose.material.ripple.RippleAnimation) r5
            androidx.compose.foundation.interaction.PressInteraction$Press r2 = (androidx.compose.foundation.interaction.PressInteraction.Press) r2
            long r1 = r23.m1426getRippleColor0d7_KjU()
            r18 = 14
            r19 = 0
            r4 = 0
            r20 = 0
            r21 = 0
            r3 = r0
            r14 = r5
            r5 = r20
            r20 = r6
            r6 = r21
            r22 = r7
            r7 = r18
            r18 = r0
            r0 = r8
            r8 = r19
            long r1 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r1, r3, r4, r5, r6, r7, r8)
            r3 = r24
            r14.m1417draw4WTKRHQ(r3, r1)
            goto L8e
        L85:
            r3 = r24
            r18 = r0
            r20 = r6
            r22 = r7
            r0 = r8
        L8e:
            long r16 = r16 >> r0
            int r6 = r20 + 1
            r8 = r0
            r0 = r18
            r7 = r22
            goto L45
        L98:
            r3 = r24
            r18 = r0
            r0 = r8
            r8 = r7
            if (r8 != r0) goto Lad
            goto La5
        La1:
            r3 = r24
            r18 = r0
        La5:
            if (r15 == r13) goto Lad
            int r15 = r15 + 1
            r0 = r18
            goto L29
        Lad:
            return
    }

    @Override // androidx.compose.ui.Modifier.Node
    public void onDetach() {
            r1 = this;
            androidx.collection.MutableScatterMap<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.material.ripple.RippleAnimation> r0 = r1.ripples
            r0.clear()
            return
    }

    @Override // androidx.compose.material.ripple.RippleNode
    public void removeRipple(androidx.compose.foundation.interaction.PressInteraction.Press r2) {
            r1 = this;
            androidx.collection.MutableScatterMap<androidx.compose.foundation.interaction.PressInteraction$Press, androidx.compose.material.ripple.RippleAnimation> r0 = r1.ripples
            java.lang.Object r2 = r0.get(r2)
            androidx.compose.material.ripple.RippleAnimation r2 = (androidx.compose.material.ripple.RippleAnimation) r2
            if (r2 == 0) goto Ld
            r2.finish()
        Ld:
            return
    }
}
