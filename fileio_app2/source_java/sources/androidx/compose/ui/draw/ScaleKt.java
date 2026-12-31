package androidx.compose.ui.draw;
/* compiled from: Scale.kt */
@kotlin.Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0000\u001a\u00020\u0002H\u0007\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0007¨\u0006\u0005"}, d2 = {"scale", "Landroidx/compose/ui/Modifier;", "", "scaleX", "scaleY", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScaleKt {
    public static final androidx.compose.ui.Modifier scale(androidx.compose.ui.Modifier r0, float r1) {
            androidx.compose.ui.Modifier r0 = scale(r0, r1, r1)
            return r0
    }

    public static final androidx.compose.ui.Modifier scale(androidx.compose.ui.Modifier r24, float r25, float r26) {
            r0 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r25 > r0 ? 1 : (r25 == r0 ? 0 : -1))
            if (r1 != 0) goto Ld
            int r0 = (r26 > r0 ? 1 : (r26 == r0 ? 0 : -1))
            if (r0 != 0) goto Ld
            r0 = r24
            goto L30
        Ld:
            r22 = 131068(0x1fffc, float:1.83665E-40)
            r23 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r21 = 0
            r1 = r24
            r2 = r25
            r3 = r26
            androidx.compose.ui.Modifier r0 = androidx.compose.ui.graphics.GraphicsLayerModifierKt.m4001graphicsLayerAp8cVGQ$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r19, r21, r22, r23)
        L30:
            return r0
    }
}
