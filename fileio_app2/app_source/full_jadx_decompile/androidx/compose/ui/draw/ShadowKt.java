package androidx.compose.ui.draw;
/* compiled from: Shadow.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a2\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aF\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, d2 = {"shadow", "Landroidx/compose/ui/Modifier;", "elevation", "Landroidx/compose/ui/unit/Dp;", "shape", "Landroidx/compose/ui/graphics/Shape;", "clip", "", "shadow-ziNgDLE", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/Shape;Z)Landroidx/compose/ui/Modifier;", "ambientColor", "Landroidx/compose/ui/graphics/Color;", "spotColor", "shadow-s4CzXII", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/Shape;ZJJ)Landroidx/compose/ui/Modifier;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ShadowKt {
    /* renamed from: shadow-s4CzXII  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m3503shadows4CzXII(androidx.compose.ui.Modifier r10, float r11, androidx.compose.ui.graphics.Shape r12, boolean r13, long r14, long r16) {
            r0 = 0
            float r0 = (float) r0
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            r2 = r11
            int r0 = androidx.compose.ui.unit.Dp.m6298compareTo0680j_4(r11, r0)
            if (r0 > 0) goto L12
            if (r13 == 0) goto L10
            goto L12
        L10:
            r0 = r10
            goto L26
        L12:
            androidx.compose.ui.draw.ShadowGraphicsLayerElement r0 = new androidx.compose.ui.draw.ShadowGraphicsLayerElement
            r9 = 0
            r1 = r0
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r7 = r16
            r1.<init>(r2, r3, r4, r5, r7, r9)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            r1 = r10
            androidx.compose.ui.Modifier r0 = r10.then(r0)
        L26:
            return r0
    }

    /* renamed from: shadow-s4CzXII$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m3504shadows4CzXII$default(androidx.compose.ui.Modifier r8, float r9, androidx.compose.ui.graphics.Shape r10, boolean r11, long r12, long r14, int r16, java.lang.Object r17) {
            r0 = r16 & 2
            if (r0 == 0) goto L9
            androidx.compose.ui.graphics.Shape r0 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            goto La
        L9:
            r0 = r10
        La:
            r1 = r16 & 4
            if (r1 == 0) goto L1d
            r1 = 0
            float r2 = (float) r1
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
            r3 = r9
            int r2 = androidx.compose.ui.unit.Dp.m6298compareTo0680j_4(r9, r2)
            if (r2 <= 0) goto L1f
            r1 = 1
            goto L1f
        L1d:
            r3 = r9
            r1 = r11
        L1f:
            r2 = r16 & 8
            if (r2 == 0) goto L28
            long r4 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            goto L29
        L28:
            r4 = r12
        L29:
            r2 = r16 & 16
            if (r2 == 0) goto L32
            long r6 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            goto L33
        L32:
            r6 = r14
        L33:
            r10 = r8
            r11 = r9
            r12 = r0
            r13 = r1
            r14 = r4
            r16 = r6
            androidx.compose.ui.Modifier r0 = m3503shadows4CzXII(r10, r11, r12, r13, r14, r16)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Replace with shadow which accepts ambientColor and spotColor parameters", replaceWith = @kotlin.ReplaceWith(expression = "Modifier.shadow(elevation, shape, clip, DefaultShadowColor, DefaultShadowColor)", imports = {"androidx.compose.ui.draw"}))
    /* renamed from: shadow-ziNgDLE  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.Modifier m3505shadowziNgDLE(androidx.compose.ui.Modifier r8, float r9, androidx.compose.ui.graphics.Shape r10, boolean r11) {
            long r4 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            long r6 = androidx.compose.ui.graphics.GraphicsLayerScopeKt.getDefaultShadowColor()
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            androidx.compose.ui.Modifier r8 = m3503shadows4CzXII(r0, r1, r2, r3, r4, r6)
            return r8
    }

    /* renamed from: shadow-ziNgDLE$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m3506shadowziNgDLE$default(androidx.compose.ui.Modifier r0, float r1, androidx.compose.ui.graphics.Shape r2, boolean r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L8
            androidx.compose.ui.graphics.Shape r2 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
        L8:
            r4 = r4 & 4
            if (r4 == 0) goto L19
            r3 = 0
            float r4 = (float) r3
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
            int r4 = androidx.compose.ui.unit.Dp.m6298compareTo0680j_4(r1, r4)
            if (r4 <= 0) goto L19
            r3 = 1
        L19:
            androidx.compose.ui.Modifier r0 = m3505shadowziNgDLE(r0, r1, r2, r3)
            return r0
    }
}
