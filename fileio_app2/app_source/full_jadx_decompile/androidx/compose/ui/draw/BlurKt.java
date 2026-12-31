package androidx.compose.ui.draw;
/* compiled from: Blur.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a0\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"blur", "Landroidx/compose/ui/Modifier;", "radius", "Landroidx/compose/ui/unit/Dp;", "edgeTreatment", "Landroidx/compose/ui/draw/BlurredEdgeTreatment;", "blur-F8QBwvs", "(Landroidx/compose/ui/Modifier;FLandroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;", "radiusX", "radiusY", "blur-1fqS-gw", "(Landroidx/compose/ui/Modifier;FFLandroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BlurKt {
    /* renamed from: blur-1fqS-gw  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m3474blur1fqSgw(androidx.compose.ui.Modifier r8, float r9, float r10, androidx.compose.ui.graphics.Shape r11) {
            r0 = 0
            if (r11 == 0) goto Ld
            androidx.compose.ui.graphics.TileMode$Companion r1 = androidx.compose.ui.graphics.TileMode.Companion
            int r1 = r1.m4213getClamp3opZhB0()
            r2 = 1
            r5 = r1
            r7 = r2
            goto L15
        Ld:
            androidx.compose.ui.graphics.TileMode$Companion r1 = androidx.compose.ui.graphics.TileMode.Companion
            int r1 = r1.m4214getDecal3opZhB0()
            r7 = r0
            r5 = r1
        L15:
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            int r1 = androidx.compose.ui.unit.Dp.m6298compareTo0680j_4(r9, r1)
            if (r1 <= 0) goto L2a
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            int r0 = androidx.compose.ui.unit.Dp.m6298compareTo0680j_4(r10, r0)
            if (r0 > 0) goto L2c
        L2a:
            if (r7 == 0) goto L3b
        L2c:
            androidx.compose.ui.draw.BlurKt$blur$1 r0 = new androidx.compose.ui.draw.BlurKt$blur$1
            r2 = r0
            r3 = r9
            r4 = r10
            r6 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.graphicsLayer(r8, r0)
        L3b:
            return r8
    }

    /* renamed from: blur-1fqS-gw$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m3475blur1fqSgw$default(androidx.compose.ui.Modifier r0, float r1, float r2, androidx.compose.ui.draw.BlurredEdgeTreatment r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto Le
            androidx.compose.ui.draw.BlurredEdgeTreatment$Companion r3 = androidx.compose.ui.draw.BlurredEdgeTreatment.Companion
            androidx.compose.ui.graphics.Shape r3 = r3.m3485getRectangleGoahg()
            androidx.compose.ui.draw.BlurredEdgeTreatment r3 = androidx.compose.ui.draw.BlurredEdgeTreatment.m3478boximpl(r3)
        Le:
            androidx.compose.ui.graphics.Shape r3 = r3.m3484unboximpl()
            androidx.compose.ui.Modifier r0 = m3474blur1fqSgw(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: blur-F8QBwvs  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m3476blurF8QBwvs(androidx.compose.ui.Modifier r0, float r1, androidx.compose.ui.graphics.Shape r2) {
            androidx.compose.ui.Modifier r0 = m3474blur1fqSgw(r0, r1, r1, r2)
            return r0
    }

    /* renamed from: blur-F8QBwvs$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m3477blurF8QBwvs$default(androidx.compose.ui.Modifier r0, float r1, androidx.compose.ui.draw.BlurredEdgeTreatment r2, int r3, java.lang.Object r4) {
            r3 = r3 & 2
            if (r3 == 0) goto Le
            androidx.compose.ui.draw.BlurredEdgeTreatment$Companion r2 = androidx.compose.ui.draw.BlurredEdgeTreatment.Companion
            androidx.compose.ui.graphics.Shape r2 = r2.m3485getRectangleGoahg()
            androidx.compose.ui.draw.BlurredEdgeTreatment r2 = androidx.compose.ui.draw.BlurredEdgeTreatment.m3478boximpl(r2)
        Le:
            androidx.compose.ui.graphics.Shape r2 = r2.m3484unboximpl()
            androidx.compose.ui.Modifier r0 = m3476blurF8QBwvs(r0, r1, r2)
            return r0
    }
}
