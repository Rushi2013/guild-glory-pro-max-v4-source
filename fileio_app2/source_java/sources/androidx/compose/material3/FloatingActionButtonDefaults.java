package androidx.compose.material3;
/* compiled from: FloatingActionButton.kt */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J8\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ:\u0010\u001e\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 J:\u0010!\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u001a\u001a\u00020\u00042\b\b\u0002\u0010\u001b\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\"\u0010 R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0017\u0010\b\u001a\u00020\t8Gø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0014\u001a\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, d2 = {"Landroidx/compose/material3/FloatingActionButtonDefaults;", "", "()V", "LargeIconSize", "Landroidx/compose/ui/unit/Dp;", "getLargeIconSize-D9Ej5fM", "()F", "F", "containerColor", "Landroidx/compose/ui/graphics/Color;", "getContainerColor", "(Landroidx/compose/runtime/Composer;I)J", "extendedFabShape", "Landroidx/compose/ui/graphics/Shape;", "getExtendedFabShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "largeShape", "getLargeShape", "shape", "getShape", "smallShape", "getSmallShape", "bottomAppBarFabElevation", "Landroidx/compose/material3/FloatingActionButtonElevation;", "defaultElevation", "pressedElevation", "focusedElevation", "hoveredElevation", "bottomAppBarFabElevation-a9UjIt4", "(FFFF)Landroidx/compose/material3/FloatingActionButtonElevation;", "elevation", "elevation-xZ9-QkE", "(FFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/FloatingActionButtonElevation;", "loweredElevation", "loweredElevation-xZ9-QkE", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FloatingActionButtonDefaults {
    public static final int $stable = 0;
    public static final androidx.compose.material3.FloatingActionButtonDefaults INSTANCE = null;
    private static final float LargeIconSize = 0.0f;

    static {
            androidx.compose.material3.FloatingActionButtonDefaults r0 = new androidx.compose.material3.FloatingActionButtonDefaults
            r0.<init>()
            androidx.compose.material3.FloatingActionButtonDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.FabPrimaryLargeTokens r0 = androidx.compose.material3.tokens.FabPrimaryLargeTokens.INSTANCE
            float r0 = r0.m2874getIconSizeD9Ej5fM()
            androidx.compose.material3.FloatingActionButtonDefaults.LargeIconSize = r0
            return
    }

    private FloatingActionButtonDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    /* renamed from: bottomAppBarFabElevation-a9UjIt4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.FloatingActionButtonElevation m1795bottomAppBarFabElevationa9UjIt4$default(androidx.compose.material3.FloatingActionButtonDefaults r1, float r2, float r3, float r4, float r5, int r6, java.lang.Object r7) {
            r7 = r6 & 1
            r0 = 0
            if (r7 == 0) goto La
            float r2 = (float) r0
            float r2 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r2)
        La:
            r7 = r6 & 2
            if (r7 == 0) goto L13
            float r3 = (float) r0
            float r3 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r3)
        L13:
            r7 = r6 & 4
            if (r7 == 0) goto L1c
            float r4 = (float) r0
            float r4 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r4)
        L1c:
            r6 = r6 & 8
            if (r6 == 0) goto L25
            float r5 = (float) r0
            float r5 = androidx.compose.ui.unit.Dp.m6299constructorimpl(r5)
        L25:
            androidx.compose.material3.FloatingActionButtonElevation r1 = r1.m1796bottomAppBarFabElevationa9UjIt4(r2, r3, r4, r5)
            return r1
    }

    /* renamed from: bottomAppBarFabElevation-a9UjIt4  reason: not valid java name */
    public final androidx.compose.material3.FloatingActionButtonElevation m1796bottomAppBarFabElevationa9UjIt4(float r8, float r9, float r10, float r11) {
            r7 = this;
            androidx.compose.material3.FloatingActionButtonElevation r6 = new androidx.compose.material3.FloatingActionButtonElevation
            r5 = 0
            r0 = r6
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    /* renamed from: elevation-xZ9-QkE  reason: not valid java name */
    public final androidx.compose.material3.FloatingActionButtonElevation m1797elevationxZ9QkE(float r9, float r10, float r11, float r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            r8 = this;
            java.lang.String r0 = "C(elevation)P(0:c#ui.unit.Dp,3:c#ui.unit.Dp,1:c#ui.unit.Dp,2:c#ui.unit.Dp):FloatingActionButton.kt#uh7d8r"
            r1 = -241106249(0xfffffffff1a102b7, float:-1.5945718E30)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            r0 = r15 & 1
            if (r0 == 0) goto L12
            androidx.compose.material3.tokens.FabPrimaryTokens r9 = androidx.compose.material3.tokens.FabPrimaryTokens.INSTANCE
            float r9 = r9.m2891getContainerElevationD9Ej5fM()
        L12:
            r3 = r9
            r9 = r15 & 2
            if (r9 == 0) goto L1d
            androidx.compose.material3.tokens.FabPrimaryTokens r9 = androidx.compose.material3.tokens.FabPrimaryTokens.INSTANCE
            float r10 = r9.m2901getPressedContainerElevationD9Ej5fM()
        L1d:
            r4 = r10
            r9 = r15 & 4
            if (r9 == 0) goto L28
            androidx.compose.material3.tokens.FabPrimaryTokens r9 = androidx.compose.material3.tokens.FabPrimaryTokens.INSTANCE
            float r11 = r9.m2894getFocusContainerElevationD9Ej5fM()
        L28:
            r5 = r11
            r9 = r15 & 8
            if (r9 == 0) goto L33
            androidx.compose.material3.tokens.FabPrimaryTokens r9 = androidx.compose.material3.tokens.FabPrimaryTokens.INSTANCE
            float r12 = r9.m2895getHoverContainerElevationD9Ej5fM()
        L33:
            r6 = r12
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L40
            r9 = -1
            java.lang.String r10 = "androidx.compose.material3.FloatingActionButtonDefaults.elevation (FloatingActionButton.kt:446)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r9, r10)
        L40:
            androidx.compose.material3.FloatingActionButtonElevation r9 = new androidx.compose.material3.FloatingActionButtonElevation
            r7 = 0
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L50
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L50:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r9
    }

    public final long getContainerColor(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C426@19954L5:FloatingActionButton.kt#uh7d8r"
            r1 = 1855656391(0x6e9b11c7, float:2.3995834E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.FloatingActionButtonDefaults.<get-containerColor> (FloatingActionButton.kt:426)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.FabPrimaryTokens r5 = androidx.compose.material3.tokens.FabPrimaryTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r5 = r5.getContainerColor()
            r0 = 6
            long r0 = androidx.compose.material3.ColorSchemeKt.getValue(r5, r4, r0)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getExtendedFabShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C422@19792L5:FloatingActionButton.kt#uh7d8r"
            r1 = -536021915(0xffffffffe00cf465, float:-4.0627416E19)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.FloatingActionButtonDefaults.<get-extendedFabShape> (FloatingActionButton.kt:422)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.ExtendedFabPrimaryTokens r5 = androidx.compose.material3.tokens.ExtendedFabPrimaryTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getContainerShape()
            r0 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: getLargeIconSize-D9Ej5fM  reason: not valid java name */
    public final float m1798getLargeIconSizeD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.FloatingActionButtonDefaults.LargeIconSize
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getLargeShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C418@19620L5:FloatingActionButton.kt#uh7d8r"
            r1 = -1835912187(0xffffffff92923405, float:-9.226719E-28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.FloatingActionButtonDefaults.<get-largeShape> (FloatingActionButton.kt:418)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.FabPrimaryLargeTokens r5 = androidx.compose.material3.tokens.FabPrimaryLargeTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getContainerShape()
            r0 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    public final androidx.compose.ui.graphics.Shape getShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C410@19302L5:FloatingActionButton.kt#uh7d8r"
            r1 = -53247565(0xfffffffffcd381b3, float:-8.785642E36)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.FloatingActionButtonDefaults.<get-shape> (FloatingActionButton.kt:410)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.FabPrimaryTokens r5 = androidx.compose.material3.tokens.FabPrimaryTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getContainerShape()
            r0 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    public final androidx.compose.ui.graphics.Shape getSmallShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C414@19461L5:FloatingActionButton.kt#uh7d8r"
            r1 = 394933381(0x178a3485, float:8.931299E-25)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.FloatingActionButtonDefaults.<get-smallShape> (FloatingActionButton.kt:414)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.FabPrimarySmallTokens r5 = androidx.compose.material3.tokens.FabPrimarySmallTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getContainerShape()
            r0 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: loweredElevation-xZ9-QkE  reason: not valid java name */
    public final androidx.compose.material3.FloatingActionButtonElevation m1799loweredElevationxZ9QkE(float r9, float r10, float r11, float r12, androidx.compose.runtime.Composer r13, int r14, int r15) {
            r8 = this;
            java.lang.String r0 = "C(loweredElevation)P(0:c#ui.unit.Dp,3:c#ui.unit.Dp,1:c#ui.unit.Dp,2:c#ui.unit.Dp):FloatingActionButton.kt#uh7d8r"
            r1 = -285065125(0xffffffffef02405b, float:-4.031085E28)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r13, r1, r0)
            r0 = r15 & 1
            if (r0 == 0) goto L12
            androidx.compose.material3.tokens.FabPrimaryTokens r9 = androidx.compose.material3.tokens.FabPrimaryTokens.INSTANCE
            float r9 = r9.m2897getLoweredContainerElevationD9Ej5fM()
        L12:
            r3 = r9
            r9 = r15 & 2
            if (r9 == 0) goto L1d
            androidx.compose.material3.tokens.FabPrimaryTokens r9 = androidx.compose.material3.tokens.FabPrimaryTokens.INSTANCE
            float r10 = r9.m2900getLoweredPressedContainerElevationD9Ej5fM()
        L1d:
            r4 = r10
            r9 = r15 & 4
            if (r9 == 0) goto L28
            androidx.compose.material3.tokens.FabPrimaryTokens r9 = androidx.compose.material3.tokens.FabPrimaryTokens.INSTANCE
            float r11 = r9.m2898getLoweredFocusContainerElevationD9Ej5fM()
        L28:
            r5 = r11
            r9 = r15 & 8
            if (r9 == 0) goto L33
            androidx.compose.material3.tokens.FabPrimaryTokens r9 = androidx.compose.material3.tokens.FabPrimaryTokens.INSTANCE
            float r12 = r9.m2899getLoweredHoverContainerElevationD9Ej5fM()
        L33:
            r6 = r12
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto L40
            r9 = -1
            java.lang.String r10 = "androidx.compose.material3.FloatingActionButtonDefaults.loweredElevation (FloatingActionButton.kt:470)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r14, r9, r10)
        L40:
            androidx.compose.material3.FloatingActionButtonElevation r9 = new androidx.compose.material3.FloatingActionButtonElevation
            r7 = 0
            r2 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L50
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L50:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r13)
            return r9
    }
}
