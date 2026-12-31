package androidx.compose.ui.draw;
/* compiled from: PainterModifier.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aF\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¨\u0006\u000e"}, d2 = {"paint", "Landroidx/compose/ui/Modifier;", "painter", "Landroidx/compose/ui/graphics/painter/Painter;", "sizeToIntrinsics", "", "alignment", "Landroidx/compose/ui/Alignment;", "contentScale", "Landroidx/compose/ui/layout/ContentScale;", "alpha", "", "colorFilter", "Landroidx/compose/ui/graphics/ColorFilter;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PainterModifierKt {
    public static final androidx.compose.ui.Modifier paint(androidx.compose.ui.Modifier r8, androidx.compose.ui.graphics.painter.Painter r9, boolean r10, androidx.compose.ui.Alignment r11, androidx.compose.ui.layout.ContentScale r12, float r13, androidx.compose.ui.graphics.ColorFilter r14) {
            androidx.compose.ui.draw.PainterElement r7 = new androidx.compose.ui.draw.PainterElement
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
            androidx.compose.ui.Modifier r8 = r8.then(r7)
            return r8
    }

    public static /* synthetic */ androidx.compose.ui.Modifier paint$default(androidx.compose.ui.Modifier r7, androidx.compose.ui.graphics.painter.Painter r8, boolean r9, androidx.compose.ui.Alignment r10, androidx.compose.ui.layout.ContentScale r11, float r12, androidx.compose.ui.graphics.ColorFilter r13, int r14, java.lang.Object r15) {
            r15 = r14 & 2
            if (r15 == 0) goto L5
            r9 = 1
        L5:
            r2 = r9
            r9 = r14 & 4
            if (r9 == 0) goto L10
            androidx.compose.ui.Alignment$Companion r9 = androidx.compose.ui.Alignment.Companion
            androidx.compose.ui.Alignment r10 = r9.getCenter()
        L10:
            r3 = r10
            r9 = r14 & 8
            if (r9 == 0) goto L1b
            androidx.compose.ui.layout.ContentScale$Companion r9 = androidx.compose.ui.layout.ContentScale.Companion
            androidx.compose.ui.layout.ContentScale r11 = r9.getInside()
        L1b:
            r4 = r11
            r9 = r14 & 16
            if (r9 == 0) goto L22
            r12 = 1065353216(0x3f800000, float:1.0)
        L22:
            r5 = r12
            r9 = r14 & 32
            if (r9 == 0) goto L28
            r13 = 0
        L28:
            r6 = r13
            r0 = r7
            r1 = r8
            androidx.compose.ui.Modifier r7 = paint(r0, r1, r2, r3, r4, r5, r6)
            return r7
    }
}
