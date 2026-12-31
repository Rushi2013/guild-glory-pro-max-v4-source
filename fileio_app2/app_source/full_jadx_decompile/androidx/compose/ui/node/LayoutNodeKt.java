package androidx.compose.ui.node;
/* compiled from: LayoutNode.kt */
@kotlin.Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u001a\f\u0010\b\u001a\u00020\t*\u00020\u0006H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"DebugChanges", "", "DefaultDensity", "Landroidx/compose/ui/unit/Density;", "add", "", "Landroidx/compose/ui/node/LayoutNode;", "child", "requireOwner", "Landroidx/compose/ui/node/Owner;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutNodeKt {
    private static final boolean DebugChanges = false;
    private static final androidx.compose.ui.unit.Density DefaultDensity = null;

    static {
            r0 = 2
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            r3 = 0
            androidx.compose.ui.unit.Density r0 = androidx.compose.ui.unit.DensityKt.Density$default(r2, r3, r0, r1)
            androidx.compose.ui.node.LayoutNodeKt.DefaultDensity = r0
            return
    }

    public static final /* synthetic */ androidx.compose.ui.unit.Density access$getDefaultDensity$p() {
            androidx.compose.ui.unit.Density r0 = androidx.compose.ui.node.LayoutNodeKt.DefaultDensity
            return r0
    }

    public static final void add(androidx.compose.ui.node.LayoutNode r1, androidx.compose.ui.node.LayoutNode r2) {
            java.util.List r0 = r1.getChildren$ui_release()
            int r0 = r0.size()
            r1.insertAt$ui_release(r0, r2)
            return
    }

    public static final androidx.compose.ui.node.Owner requireOwner(androidx.compose.ui.node.LayoutNode r0) {
            androidx.compose.ui.node.Owner r0 = r0.getOwner$ui_release()
            if (r0 == 0) goto L7
            return r0
        L7:
            java.lang.String r0 = "LayoutNode should be attached to an owner"
            androidx.compose.ui.internal.InlineClassHelperKt.throwIllegalStateExceptionForNullCheck(r0)
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
    }
}
