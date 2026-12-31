package androidx.compose.foundation;
/* compiled from: Background.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u0007H\u0007\u001a(\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, d2 = {"background", "Landroidx/compose/ui/Modifier;", "brush", "Landroidx/compose/ui/graphics/Brush;", "shape", "Landroidx/compose/ui/graphics/Shape;", "alpha", "", "color", "Landroidx/compose/ui/graphics/Color;", "background-bw27NRU", "(Landroidx/compose/ui/Modifier;JLandroidx/compose/ui/graphics/Shape;)Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BackgroundKt {
    public static final androidx.compose.ui.Modifier background(androidx.compose.ui.Modifier r10, androidx.compose.ui.graphics.Brush r11, androidx.compose.ui.graphics.Shape r12, float r13) {
            androidx.compose.foundation.BackgroundElement r9 = new androidx.compose.foundation.BackgroundElement
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto L10
            androidx.compose.foundation.BackgroundKt$background$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.BackgroundKt$background$$inlined$debugInspectorInfo$1
            r0.<init>(r13, r11, r12)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L14
        L10:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L14:
            r6 = r0
            r7 = 1
            r8 = 0
            r1 = 0
            r0 = r9
            r3 = r11
            r4 = r13
            r5 = r12
            r0.<init>(r1, r3, r4, r5, r6, r7, r8)
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.ui.Modifier r10 = r10.then(r9)
            return r10
    }

    public static /* synthetic */ androidx.compose.ui.Modifier background$default(androidx.compose.ui.Modifier r0, androidx.compose.ui.graphics.Brush r1, androidx.compose.ui.graphics.Shape r2, float r3, int r4, java.lang.Object r5) {
            r5 = r4 & 2
            if (r5 == 0) goto L8
            androidx.compose.ui.graphics.Shape r2 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
        L8:
            r4 = r4 & 4
            if (r4 == 0) goto Le
            r3 = 1065353216(0x3f800000, float:1.0)
        Le:
            androidx.compose.ui.Modifier r0 = background(r0, r1, r2, r3)
            return r0
    }

    /* renamed from: background-bw27NRU  reason: not valid java name */
    public static final androidx.compose.ui.Modifier m235backgroundbw27NRU(androidx.compose.ui.Modifier r10, long r11, androidx.compose.ui.graphics.Shape r13) {
            boolean r0 = androidx.compose.ui.platform.InspectableValueKt.isDebugInspectorInfoEnabled()
            if (r0 == 0) goto Le
            androidx.compose.foundation.BackgroundKt$background-bw27NRU$$inlined$debugInspectorInfo$1 r0 = new androidx.compose.foundation.BackgroundKt$background-bw27NRU$$inlined$debugInspectorInfo$1
            r0.<init>(r11, r13)
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            goto L12
        Le:
            kotlin.jvm.functions.Function1 r0 = androidx.compose.ui.platform.InspectableValueKt.getNoInspectorInfo()
        L12:
            r7 = r0
            androidx.compose.foundation.BackgroundElement r0 = new androidx.compose.foundation.BackgroundElement
            r8 = 2
            r9 = 0
            r4 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            r1 = r0
            r2 = r11
            r6 = r13
            r1.<init>(r2, r4, r5, r6, r7, r8, r9)
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r10 = r10.then(r0)
            return r10
    }

    /* renamed from: background-bw27NRU$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.Modifier m236backgroundbw27NRU$default(androidx.compose.ui.Modifier r0, long r1, androidx.compose.ui.graphics.Shape r3, int r4, java.lang.Object r5) {
            r4 = r4 & 2
            if (r4 == 0) goto L8
            androidx.compose.ui.graphics.Shape r3 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
        L8:
            androidx.compose.ui.Modifier r0 = m235backgroundbw27NRU(r0, r1, r3)
            return r0
    }
}
