package androidx.compose.ui.viewinterop;
/* compiled from: AndroidViewHolder.android.kt */
@kotlin.Metadata(d1 = {"\u0000/\n\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002*\u0001\u0001\u001a\u0015\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0002\u0010\b\u001a\u0014\u0010\t\u001a\u00020\n*\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002\u001a\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0004H\u0002\u001a\f\u0010\u0010\u001a\u00020\u000f*\u00020\u000fH\u0002\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"NoOpScrollConnection", "androidx/compose/ui/viewinterop/AndroidViewHolder_androidKt$NoOpScrollConnection$1", "Landroidx/compose/ui/viewinterop/AndroidViewHolder_androidKt$NoOpScrollConnection$1;", "Unmeasured", "", "toNestedScrollSource", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "type", "(I)I", "layoutAccordingTo", "", "Landroid/view/View;", "layoutNode", "Landroidx/compose/ui/node/LayoutNode;", "toComposeOffset", "", "toComposeVelocity", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidViewHolder_androidKt {
    private static final androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt$NoOpScrollConnection$1 NoOpScrollConnection = null;
    private static final int Unmeasured = Integer.MIN_VALUE;

    static {
            androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt$NoOpScrollConnection$1 r0 = new androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt$NoOpScrollConnection$1
            r0.<init>()
            androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.NoOpScrollConnection = r0
            return
    }

    public static final /* synthetic */ androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt$NoOpScrollConnection$1 access$getNoOpScrollConnection$p() {
            androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt$NoOpScrollConnection$1 r0 = androidx.compose.ui.viewinterop.AndroidViewHolder_androidKt.NoOpScrollConnection
            return r0
    }

    public static final /* synthetic */ void access$layoutAccordingTo(android.view.View r0, androidx.compose.ui.node.LayoutNode r1) {
            layoutAccordingTo(r0, r1)
            return
    }

    public static final /* synthetic */ float access$toComposeOffset(int r0) {
            float r0 = toComposeOffset(r0)
            return r0
    }

    public static final /* synthetic */ float access$toComposeVelocity(float r0) {
            float r0 = toComposeVelocity(r0)
            return r0
    }

    public static final /* synthetic */ int access$toNestedScrollSource(int r0) {
            int r0 = toNestedScrollSource(r0)
            return r0
    }

    private static final void layoutAccordingTo(android.view.View r3, androidx.compose.ui.node.LayoutNode r4) {
            androidx.compose.ui.layout.LayoutCoordinates r4 = r4.getCoordinates()
            long r0 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInRoot(r4)
            float r4 = androidx.compose.ui.geometry.Offset.m3599getXimpl(r0)
            int r4 = java.lang.Math.round(r4)
            float r0 = androidx.compose.ui.geometry.Offset.m3600getYimpl(r0)
            int r0 = java.lang.Math.round(r0)
            int r1 = r3.getMeasuredWidth()
            int r1 = r1 + r4
            int r2 = r3.getMeasuredHeight()
            int r2 = r2 + r0
            r3.layout(r4, r0, r1, r2)
            return
    }

    private static final float toComposeOffset(int r1) {
            float r1 = (float) r1
            r0 = -1
            float r0 = (float) r0
            float r1 = r1 * r0
            return r1
    }

    private static final float toComposeVelocity(float r1) {
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r1 = r1 * r0
            return r1
    }

    private static final int toNestedScrollSource(int r0) {
            if (r0 != 0) goto L9
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion
            int r0 = r0.m4941getUserInputWNlRxjI()
            goto Lf
        L9:
            androidx.compose.ui.input.nestedscroll.NestedScrollSource$Companion r0 = androidx.compose.ui.input.nestedscroll.NestedScrollSource.Companion
            int r0 = r0.m4940getSideEffectWNlRxjI()
        Lf:
            return r0
    }
}
