package androidx.compose.material3;
/* compiled from: NavigationDrawer.kt */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0018\u001a\u00020\u0019J6\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0004R+\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\tR+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Landroidx/compose/material3/DrawerPredictiveBackState;", "", "()V", "<set-?>", "", "scaleXDistance", "getScaleXDistance", "()F", "setScaleXDistance", "(F)V", "scaleXDistance$delegate", "Landroidx/compose/runtime/MutableFloatState;", "scaleYDistance", "getScaleYDistance", "setScaleYDistance", "scaleYDistance$delegate", "", "swipeEdgeMatchesDrawer", "getSwipeEdgeMatchesDrawer", "()Z", "setSwipeEdgeMatchesDrawer", "(Z)V", "swipeEdgeMatchesDrawer$delegate", "Landroidx/compose/runtime/MutableState;", "clear", "", "update", "progress", "swipeEdgeLeft", "isRtl", "maxScaleXDistanceGrow", "maxScaleXDistanceShrink", "maxScaleYDistance", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DrawerPredictiveBackState {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableFloatState scaleXDistance$delegate;
    private final androidx.compose.runtime.MutableFloatState scaleYDistance$delegate;
    private final androidx.compose.runtime.MutableState swipeEdgeMatchesDrawer$delegate;

    static {
            return
    }

    public DrawerPredictiveBackState() {
            r3 = this;
            r3.<init>()
            r0 = 1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 0
            r2 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r1, r2, r1)
            r3.swipeEdgeMatchesDrawer$delegate = r0
            r0 = 0
            androidx.compose.runtime.MutableFloatState r1 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r0)
            r3.scaleXDistance$delegate = r1
            androidx.compose.runtime.MutableFloatState r0 = androidx.compose.runtime.PrimitiveSnapshotStateKt.mutableFloatStateOf(r0)
            r3.scaleYDistance$delegate = r0
            return
    }

    public final void clear() {
            r1 = this;
            r0 = 1
            r1.setSwipeEdgeMatchesDrawer(r0)
            r0 = 0
            r1.setScaleXDistance(r0)
            r1.setScaleYDistance(r0)
            return
    }

    public final float getScaleXDistance() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.scaleXDistance$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final float getScaleYDistance() {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.scaleYDistance$delegate
            androidx.compose.runtime.FloatState r0 = (androidx.compose.runtime.FloatState) r0
            float r0 = r0.getFloatValue()
            return r0
    }

    public final boolean getSwipeEdgeMatchesDrawer() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.swipeEdgeMatchesDrawer$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final void setScaleXDistance(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.scaleXDistance$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void setScaleYDistance(float r2) {
            r1 = this;
            androidx.compose.runtime.MutableFloatState r0 = r1.scaleYDistance$delegate
            r0.setFloatValue(r2)
            return
    }

    public final void setSwipeEdgeMatchesDrawer(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.swipeEdgeMatchesDrawer$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void update(float r1, boolean r2, boolean r3, float r4, float r5, float r6) {
            r0 = this;
            if (r2 == r3) goto L4
            r2 = 1
            goto L5
        L4:
            r2 = 0
        L5:
            r0.setSwipeEdgeMatchesDrawer(r2)
            boolean r2 = r0.getSwipeEdgeMatchesDrawer()
            if (r2 == 0) goto Lf
            goto L10
        Lf:
            r4 = r5
        L10:
            r2 = 0
            float r3 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r4, r1)
            r0.setScaleXDistance(r3)
            float r1 = androidx.compose.ui.util.MathHelpersKt.lerp(r2, r6, r1)
            r0.setScaleYDistance(r1)
            return
    }
}
