package androidx.compose.material3;
/* compiled from: InteractiveComponentSize.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000e"}, d2 = {"Landroidx/compose/material3/MinimumInteractiveModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "()V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MinimumInteractiveModifierNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.CompositionLocalConsumerModifierNode, androidx.compose.ui.node.LayoutModifierNode {
    public static final int $stable = 0;

    static {
            return
    }

    public MinimumInteractiveModifierNode() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* renamed from: measure-3p2s80s */
    public androidx.compose.ui.layout.MeasureResult mo91measure3p2s80s(androidx.compose.ui.layout.MeasureScope r10, androidx.compose.ui.layout.Measurable r11, long r12) {
            r9 = this;
            r0 = r9
            androidx.compose.ui.node.CompositionLocalConsumerModifierNode r0 = (androidx.compose.ui.node.CompositionLocalConsumerModifierNode) r0
            androidx.compose.runtime.ProvidableCompositionLocal r1 = androidx.compose.material3.InteractiveComponentSizeKt.getLocalMinimumInteractiveComponentSize()
            androidx.compose.runtime.CompositionLocal r1 = (androidx.compose.runtime.CompositionLocal) r1
            java.lang.Object r0 = androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt.currentValueOf(r0, r1)
            androidx.compose.ui.unit.Dp r0 = (androidx.compose.ui.unit.Dp) r0
            float r0 = r0.m6313unboximpl()
            r1 = 0
            float r2 = (float) r1
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            float r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r3)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.ui.layout.Placeable r11 = r11.mo5175measureBRTryo0(r12)
            boolean r12 = r9.isAttached()
            if (r12 == 0) goto L3d
            boolean r12 = java.lang.Float.isNaN(r0)
            if (r12 != 0) goto L3d
            float r12 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            int r12 = androidx.compose.ui.unit.Dp.m6298compareTo0680j_4(r0, r12)
            if (r12 <= 0) goto L3d
            r12 = 1
            goto L3e
        L3d:
            r12 = r1
        L3e:
            boolean r13 = java.lang.Float.isNaN(r0)
            if (r13 != 0) goto L48
            int r1 = r10.mo367roundToPx0680j_4(r0)
        L48:
            if (r12 == 0) goto L53
            int r13 = r11.getWidth()
            int r13 = java.lang.Math.max(r13, r1)
            goto L57
        L53:
            int r13 = r11.getWidth()
        L57:
            r3 = r13
            if (r12 == 0) goto L63
            int r12 = r11.getHeight()
            int r12 = java.lang.Math.max(r12, r1)
            goto L67
        L63:
            int r12 = r11.getHeight()
        L67:
            r4 = r12
            androidx.compose.material3.MinimumInteractiveModifierNode$measure$1 r12 = new androidx.compose.material3.MinimumInteractiveModifierNode$measure$1
            r12.<init>(r3, r11, r4)
            r6 = r12
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7 = 4
            r8 = 0
            r5 = 0
            r2 = r10
            androidx.compose.ui.layout.MeasureResult r10 = androidx.compose.ui.layout.MeasureScope.layout$default(r2, r3, r4, r5, r6, r7, r8)
            return r10
    }
}
