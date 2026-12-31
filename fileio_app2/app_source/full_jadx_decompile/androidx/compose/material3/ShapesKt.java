package androidx.compose.material3;
/* compiled from: Shapes.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\u000bH\u0000\u001a\f\u0010\f\u001a\u00020\u000b*\u00020\u000bH\u0000\u001a\u0014\u0010\r\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0007H\u0000\u001a\f\u0010\u000e\u001a\u00020\u000b*\u00020\u000bH\u0000\u001a\f\u0010\u000f\u001a\u00020\u000b*\u00020\u000bH\u0000\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u0010"}, d2 = {"LocalShapes", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material3/Shapes;", "getLocalShapes", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "value", "Landroidx/compose/ui/graphics/Shape;", "Landroidx/compose/material3/tokens/ShapeKeyTokens;", "getValue", "(Landroidx/compose/material3/tokens/ShapeKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "bottom", "Landroidx/compose/foundation/shape/CornerBasedShape;", "end", "fromToken", "start", "top", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ShapesKt {
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.Shapes> LocalShapes = null;

    /* compiled from: Shapes.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.material3.tokens.ShapeKeyTokens[] r0 = androidx.compose.material3.tokens.ShapeKeyTokens.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.material3.tokens.ShapeKeyTokens r1 = androidx.compose.material3.tokens.ShapeKeyTokens.CornerExtraLarge     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.material3.tokens.ShapeKeyTokens r1 = androidx.compose.material3.tokens.ShapeKeyTokens.CornerExtraLargeTop     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.material3.tokens.ShapeKeyTokens r1 = androidx.compose.material3.tokens.ShapeKeyTokens.CornerExtraSmall     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.material3.tokens.ShapeKeyTokens r1 = androidx.compose.material3.tokens.ShapeKeyTokens.CornerExtraSmallTop     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.material3.tokens.ShapeKeyTokens r1 = androidx.compose.material3.tokens.ShapeKeyTokens.CornerFull     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                androidx.compose.material3.tokens.ShapeKeyTokens r1 = androidx.compose.material3.tokens.ShapeKeyTokens.CornerLarge     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                androidx.compose.material3.tokens.ShapeKeyTokens r1 = androidx.compose.material3.tokens.ShapeKeyTokens.CornerLargeEnd     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                androidx.compose.material3.tokens.ShapeKeyTokens r1 = androidx.compose.material3.tokens.ShapeKeyTokens.CornerLargeTop     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                androidx.compose.material3.tokens.ShapeKeyTokens r1 = androidx.compose.material3.tokens.ShapeKeyTokens.CornerMedium     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                androidx.compose.material3.tokens.ShapeKeyTokens r1 = androidx.compose.material3.tokens.ShapeKeyTokens.CornerNone     // Catch: java.lang.NoSuchFieldError -> L64
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                androidx.compose.material3.tokens.ShapeKeyTokens r1 = androidx.compose.material3.tokens.ShapeKeyTokens.CornerSmall     // Catch: java.lang.NoSuchFieldError -> L6e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6e
            L6e:
                androidx.compose.material3.ShapesKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            androidx.compose.material3.ShapesKt$LocalShapes$1 r0 = androidx.compose.material3.ShapesKt$LocalShapes$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.material3.ShapesKt.LocalShapes = r0
            return
    }

    public static final androidx.compose.foundation.shape.CornerBasedShape bottom(androidx.compose.foundation.shape.CornerBasedShape r9) {
            r0 = 0
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.shape.CornerSize r3 = androidx.compose.foundation.shape.CornerSizeKt.m956CornerSize0680j_4(r1)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.shape.CornerSize r4 = androidx.compose.foundation.shape.CornerSizeKt.m956CornerSize0680j_4(r0)
            r7 = 12
            r8 = 0
            r5 = 0
            r6 = 0
            r2 = r9
            androidx.compose.foundation.shape.CornerBasedShape r9 = androidx.compose.foundation.shape.CornerBasedShape.copy$default(r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    public static final androidx.compose.foundation.shape.CornerBasedShape end(androidx.compose.foundation.shape.CornerBasedShape r9) {
            r0 = 0
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.shape.CornerSize r3 = androidx.compose.foundation.shape.CornerSizeKt.m956CornerSize0680j_4(r1)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.shape.CornerSize r6 = androidx.compose.foundation.shape.CornerSizeKt.m956CornerSize0680j_4(r0)
            r7 = 6
            r8 = 0
            r4 = 0
            r5 = 0
            r2 = r9
            androidx.compose.foundation.shape.CornerBasedShape r9 = androidx.compose.foundation.shape.CornerBasedShape.copy$default(r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    public static final androidx.compose.ui.graphics.Shape fromToken(androidx.compose.material3.Shapes r1, androidx.compose.material3.tokens.ShapeKeyTokens r2) {
            int[] r0 = androidx.compose.material3.ShapesKt.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            switch(r2) {
                case 1: goto L65;
                case 2: goto L5a;
                case 3: goto L53;
                case 4: goto L48;
                case 5: goto L41;
                case 6: goto L3a;
                case 7: goto L2f;
                case 8: goto L24;
                case 9: goto L1d;
                case 10: goto L18;
                case 11: goto L11;
                default: goto Lb;
            }
        Lb:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L11:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r1.getSmall()
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
            goto L6b
        L18:
            androidx.compose.ui.graphics.Shape r1 = androidx.compose.ui.graphics.RectangleShapeKt.getRectangleShape()
            goto L6b
        L1d:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r1.getMedium()
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
            goto L6b
        L24:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r1.getLarge()
            androidx.compose.foundation.shape.CornerBasedShape r1 = top(r1)
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
            goto L6b
        L2f:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r1.getLarge()
            androidx.compose.foundation.shape.CornerBasedShape r1 = end(r1)
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
            goto L6b
        L3a:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r1.getLarge()
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
            goto L6b
        L41:
            androidx.compose.foundation.shape.RoundedCornerShape r1 = androidx.compose.foundation.shape.RoundedCornerShapeKt.getCircleShape()
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
            goto L6b
        L48:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r1.getExtraSmall()
            androidx.compose.foundation.shape.CornerBasedShape r1 = top(r1)
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
            goto L6b
        L53:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r1.getExtraSmall()
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
            goto L6b
        L5a:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r1.getExtraLarge()
            androidx.compose.foundation.shape.CornerBasedShape r1 = top(r1)
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
            goto L6b
        L65:
            androidx.compose.foundation.shape.CornerBasedShape r1 = r1.getExtraLarge()
            androidx.compose.ui.graphics.Shape r1 = (androidx.compose.ui.graphics.Shape) r1
        L6b:
            return r1
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.Shapes> getLocalShapes() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.Shapes> r0 = androidx.compose.material3.ShapesKt.LocalShapes
            return r0
    }

    public static final androidx.compose.ui.graphics.Shape getValue(androidx.compose.material3.tokens.ShapeKeyTokens r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C191@7815L6:Shapes.kt#uh7d8r"
            r1 = 1629172543(0x611b333f, float:1.7893363E20)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.<get-value> (Shapes.kt:191)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.Shapes r5 = r5.getShapes(r4, r0)
            androidx.compose.ui.graphics.Shape r3 = fromToken(r5, r3)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r3
    }

    public static final androidx.compose.foundation.shape.CornerBasedShape start(androidx.compose.foundation.shape.CornerBasedShape r9) {
            r0 = 0
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.shape.CornerSize r4 = androidx.compose.foundation.shape.CornerSizeKt.m956CornerSize0680j_4(r1)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.shape.CornerSize r5 = androidx.compose.foundation.shape.CornerSizeKt.m956CornerSize0680j_4(r0)
            r7 = 9
            r8 = 0
            r3 = 0
            r6 = 0
            r2 = r9
            androidx.compose.foundation.shape.CornerBasedShape r9 = androidx.compose.foundation.shape.CornerBasedShape.copy$default(r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    public static final androidx.compose.foundation.shape.CornerBasedShape top(androidx.compose.foundation.shape.CornerBasedShape r9) {
            r0 = 0
            float r0 = (float) r0
            float r1 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.shape.CornerSize r6 = androidx.compose.foundation.shape.CornerSizeKt.m956CornerSize0680j_4(r1)
            float r0 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r0)
            androidx.compose.foundation.shape.CornerSize r5 = androidx.compose.foundation.shape.CornerSizeKt.m956CornerSize0680j_4(r0)
            r7 = 3
            r8 = 0
            r3 = 0
            r4 = 0
            r2 = r9
            androidx.compose.foundation.shape.CornerBasedShape r9 = androidx.compose.foundation.shape.CornerBasedShape.copy$default(r2, r3, r4, r5, r6, r7, r8)
            return r9
    }
}
