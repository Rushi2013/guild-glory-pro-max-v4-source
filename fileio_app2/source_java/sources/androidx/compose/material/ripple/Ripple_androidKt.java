package androidx.compose.material.ripple;
/* compiled from: Ripple.android.kt */
@kotlin.Metadata(d1 = {"\u0000@\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a@\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0010\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0016H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, d2 = {"IsRunningInPreview", "", "createAndAttachRippleContainerIfNeeded", "Landroidx/compose/material/ripple/RippleContainer;", "view", "Landroid/view/ViewGroup;", "createPlatformRippleNode", "Landroidx/compose/ui/node/DelegatableNode;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "bounded", "radius", "Landroidx/compose/ui/unit/Dp;", "color", "Landroidx/compose/ui/graphics/ColorProducer;", "rippleAlpha", "Lkotlin/Function0;", "Landroidx/compose/material/ripple/RippleAlpha;", "createPlatformRippleNode-TDGSqEk", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/ui/graphics/ColorProducer;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/node/DelegatableNode;", "findNearestViewGroup", "initialView", "Landroid/view/View;", "material-ripple_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Ripple_androidKt {
    private static final boolean IsRunningInPreview = false;

    static {
            java.lang.String r0 = android.os.Build.DEVICE
            java.lang.String r1 = "layoutlib"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            androidx.compose.material.ripple.Ripple_androidKt.IsRunningInPreview = r0
            return
    }

    public static final /* synthetic */ androidx.compose.material.ripple.RippleContainer access$createAndAttachRippleContainerIfNeeded(android.view.ViewGroup r0) {
            androidx.compose.material.ripple.RippleContainer r0 = createAndAttachRippleContainerIfNeeded(r0)
            return r0
    }

    public static final /* synthetic */ android.view.ViewGroup access$findNearestViewGroup(android.view.View r0) {
            android.view.ViewGroup r0 = findNearestViewGroup(r0)
            return r0
    }

    private static final androidx.compose.material.ripple.RippleContainer createAndAttachRippleContainerIfNeeded(android.view.ViewGroup r4) {
            int r0 = r4.getChildCount()
            r1 = 0
        L5:
            if (r1 >= r0) goto L15
            android.view.View r2 = r4.getChildAt(r1)
            boolean r3 = r2 instanceof androidx.compose.material.ripple.RippleContainer
            if (r3 == 0) goto L12
            androidx.compose.material.ripple.RippleContainer r2 = (androidx.compose.material.ripple.RippleContainer) r2
            return r2
        L12:
            int r1 = r1 + 1
            goto L5
        L15:
            androidx.compose.material.ripple.RippleContainer r0 = new androidx.compose.material.ripple.RippleContainer
            android.content.Context r1 = r4.getContext()
            r0.<init>(r1)
            r1 = r0
            android.view.View r1 = (android.view.View) r1
            r4.addView(r1)
            return r0
    }

    /* renamed from: createPlatformRippleNode-TDGSqEk  reason: not valid java name */
    public static final androidx.compose.ui.node.DelegatableNode m1430createPlatformRippleNodeTDGSqEk(androidx.compose.foundation.interaction.InteractionSource r8, boolean r9, float r10, androidx.compose.ui.graphics.ColorProducer r11, kotlin.jvm.functions.Function0<androidx.compose.material.ripple.RippleAlpha> r12) {
            boolean r0 = androidx.compose.material.ripple.Ripple_androidKt.IsRunningInPreview
            if (r0 == 0) goto L13
            androidx.compose.material.ripple.CommonRippleNode r0 = new androidx.compose.material.ripple.CommonRippleNode
            r7 = 0
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
            goto L21
        L13:
            androidx.compose.material.ripple.AndroidRippleNode r0 = new androidx.compose.material.ripple.AndroidRippleNode
            r7 = 0
            r1 = r0
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            androidx.compose.ui.node.DelegatableNode r0 = (androidx.compose.ui.node.DelegatableNode) r0
        L21:
            return r0
    }

    private static final android.view.ViewGroup findNearestViewGroup(android.view.View r2) {
        L0:
            boolean r0 = r2 instanceof android.view.ViewGroup
            if (r0 != 0) goto L30
            r0 = r2
            android.view.View r0 = (android.view.View) r0
            android.view.ViewParent r0 = r0.getParent()
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L11
            r2 = r0
            goto L0
        L11:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Couldn't find a valid parent for "
            r0.<init>(r1)
            java.lang.StringBuilder r2 = r0.append(r2)
            java.lang.String r0 = ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?"
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L30:
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            return r2
    }
}
