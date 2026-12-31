package androidx.compose.ui.platform;
/* compiled from: SemanticsUtils.android.kt */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00000\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0015R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010\u0012¨\u0006!"}, d2 = {"Landroidx/compose/ui/platform/ScrollObservationScope;", "Landroidx/compose/ui/node/OwnerScope;", "semanticsNodeId", "", "allScopes", "", "oldXValue", "", "oldYValue", "horizontalScrollAxisRange", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "verticalScrollAxisRange", "(ILjava/util/List;Ljava/lang/Float;Ljava/lang/Float;Landroidx/compose/ui/semantics/ScrollAxisRange;Landroidx/compose/ui/semantics/ScrollAxisRange;)V", "getAllScopes", "()Ljava/util/List;", "getHorizontalScrollAxisRange", "()Landroidx/compose/ui/semantics/ScrollAxisRange;", "setHorizontalScrollAxisRange", "(Landroidx/compose/ui/semantics/ScrollAxisRange;)V", "isValidOwnerScope", "", "()Z", "getOldXValue", "()Ljava/lang/Float;", "setOldXValue", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "getOldYValue", "setOldYValue", "getSemanticsNodeId", "()I", "getVerticalScrollAxisRange", "setVerticalScrollAxisRange", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ScrollObservationScope implements androidx.compose.ui.node.OwnerScope {
    public static final int $stable = 8;
    private final java.util.List<androidx.compose.ui.platform.ScrollObservationScope> allScopes;
    private androidx.compose.ui.semantics.ScrollAxisRange horizontalScrollAxisRange;
    private java.lang.Float oldXValue;
    private java.lang.Float oldYValue;
    private final int semanticsNodeId;
    private androidx.compose.ui.semantics.ScrollAxisRange verticalScrollAxisRange;

    static {
            return
    }

    public ScrollObservationScope(int r1, java.util.List<androidx.compose.ui.platform.ScrollObservationScope> r2, java.lang.Float r3, java.lang.Float r4, androidx.compose.ui.semantics.ScrollAxisRange r5, androidx.compose.ui.semantics.ScrollAxisRange r6) {
            r0 = this;
            r0.<init>()
            r0.semanticsNodeId = r1
            r0.allScopes = r2
            r0.oldXValue = r3
            r0.oldYValue = r4
            r0.horizontalScrollAxisRange = r5
            r0.verticalScrollAxisRange = r6
            return
    }

    public final java.util.List<androidx.compose.ui.platform.ScrollObservationScope> getAllScopes() {
            r1 = this;
            java.util.List<androidx.compose.ui.platform.ScrollObservationScope> r0 = r1.allScopes
            return r0
    }

    public final androidx.compose.ui.semantics.ScrollAxisRange getHorizontalScrollAxisRange() {
            r1 = this;
            androidx.compose.ui.semantics.ScrollAxisRange r0 = r1.horizontalScrollAxisRange
            return r0
    }

    public final java.lang.Float getOldXValue() {
            r1 = this;
            java.lang.Float r0 = r1.oldXValue
            return r0
    }

    public final java.lang.Float getOldYValue() {
            r1 = this;
            java.lang.Float r0 = r1.oldYValue
            return r0
    }

    public final int getSemanticsNodeId() {
            r1 = this;
            int r0 = r1.semanticsNodeId
            return r0
    }

    public final androidx.compose.ui.semantics.ScrollAxisRange getVerticalScrollAxisRange() {
            r1 = this;
            androidx.compose.ui.semantics.ScrollAxisRange r0 = r1.verticalScrollAxisRange
            return r0
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public boolean isValidOwnerScope() {
            r1 = this;
            java.util.List<androidx.compose.ui.platform.ScrollObservationScope> r0 = r1.allScopes
            boolean r0 = r0.contains(r1)
            return r0
    }

    public final void setHorizontalScrollAxisRange(androidx.compose.ui.semantics.ScrollAxisRange r1) {
            r0 = this;
            r0.horizontalScrollAxisRange = r1
            return
    }

    public final void setOldXValue(java.lang.Float r1) {
            r0 = this;
            r0.oldXValue = r1
            return
    }

    public final void setOldYValue(java.lang.Float r1) {
            r0 = this;
            r0.oldYValue = r1
            return
    }

    public final void setVerticalScrollAxisRange(androidx.compose.ui.semantics.ScrollAxisRange r1) {
            r0 = this;
            r0.verticalScrollAxisRange = r1
            return
    }
}
