package androidx.compose.material3.pulltorefresh;
/* compiled from: PullToRefresh.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0004HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J\u0016\u0010\u001b\u001a\u00020\fHÆ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u0015JK\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\b\u0010 \u001a\u00020\u0002H\u0016J\u0013\u0010!\u001a\u00020\u00042\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001J\u0010\u0010(\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0002H\u0016J\f\u0010*\u001a\u00020\u0007*\u00020+H\u0016R\u0011\u0010\b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u000fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u000b\u001a\u00020\fø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006,"}, d2 = {"Landroidx/compose/material3/pulltorefresh/PullToRefreshElement;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/material3/pulltorefresh/PullToRefreshModifierNode;", "isRefreshing", "", "onRefresh", "Lkotlin/Function0;", "", "enabled", "state", "Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "threshold", "Landroidx/compose/ui/unit/Dp;", "(ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/material3/pulltorefresh/PullToRefreshState;FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getEnabled", "()Z", "getOnRefresh", "()Lkotlin/jvm/functions/Function0;", "getState", "()Landroidx/compose/material3/pulltorefresh/PullToRefreshState;", "getThreshold-D9Ej5fM", "()F", "F", "component1", "component2", "component3", "component4", "component5", "component5-D9Ej5fM", "copy", "copy-M2VBTUQ", "(ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/material3/pulltorefresh/PullToRefreshState;F)Landroidx/compose/material3/pulltorefresh/PullToRefreshElement;", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PullToRefreshElement extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode> {
    public static final int $stable = 0;
    private final boolean enabled;
    private final boolean isRefreshing;
    private final kotlin.jvm.functions.Function0<kotlin.Unit> onRefresh;
    private final androidx.compose.material3.pulltorefresh.PullToRefreshState state;
    private final float threshold;

    static {
            return
    }

    private PullToRefreshElement(boolean r1, kotlin.jvm.functions.Function0<kotlin.Unit> r2, boolean r3, androidx.compose.material3.pulltorefresh.PullToRefreshState r4, float r5) {
            r0 = this;
            r0.<init>()
            r0.isRefreshing = r1
            r0.onRefresh = r2
            r0.enabled = r3
            r0.state = r4
            r0.threshold = r5
            return
    }

    public /* synthetic */ PullToRefreshElement(boolean r1, kotlin.jvm.functions.Function0 r2, boolean r3, androidx.compose.material3.pulltorefresh.PullToRefreshState r4, float r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    /* renamed from: copy-M2VBTUQ$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.pulltorefresh.PullToRefreshElement m2667copyM2VBTUQ$default(androidx.compose.material3.pulltorefresh.PullToRefreshElement r3, boolean r4, kotlin.jvm.functions.Function0 r5, boolean r6, androidx.compose.material3.pulltorefresh.PullToRefreshState r7, float r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            boolean r4 = r3.isRefreshing
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r3.onRefresh
        Lc:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L13
            boolean r6 = r3.enabled
        L13:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L1a
            androidx.compose.material3.pulltorefresh.PullToRefreshState r7 = r3.state
        L1a:
            r1 = r7
            r5 = r9 & 16
            if (r5 == 0) goto L21
            float r8 = r3.threshold
        L21:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            androidx.compose.material3.pulltorefresh.PullToRefreshElement r3 = r5.m2669copyM2VBTUQ(r6, r7, r8, r9, r10)
            return r3
    }

    public final boolean component1() {
            r1 = this;
            boolean r0 = r1.isRefreshing
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> component2() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onRefresh
            return r0
    }

    public final boolean component3() {
            r1 = this;
            boolean r0 = r1.enabled
            return r0
    }

    public final androidx.compose.material3.pulltorefresh.PullToRefreshState component4() {
            r1 = this;
            androidx.compose.material3.pulltorefresh.PullToRefreshState r0 = r1.state
            return r0
    }

    /* renamed from: component5-D9Ej5fM  reason: not valid java name */
    public final float m2668component5D9Ej5fM() {
            r1 = this;
            float r0 = r1.threshold
            return r0
    }

    /* renamed from: copy-M2VBTUQ  reason: not valid java name */
    public final androidx.compose.material3.pulltorefresh.PullToRefreshElement m2669copyM2VBTUQ(boolean r9, kotlin.jvm.functions.Function0<kotlin.Unit> r10, boolean r11, androidx.compose.material3.pulltorefresh.PullToRefreshState r12, float r13) {
            r8 = this;
            androidx.compose.material3.pulltorefresh.PullToRefreshElement r7 = new androidx.compose.material3.pulltorefresh.PullToRefreshElement
            r6 = 0
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode create() {
            r8 = this;
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r7 = new androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode
            boolean r1 = r8.isRefreshing
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r8.onRefresh
            boolean r3 = r8.enabled
            androidx.compose.material3.pulltorefresh.PullToRefreshState r4 = r8.state
            float r5 = r8.threshold
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r7
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode create() {
            r1 = this;
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r0 = r1.create()
            androidx.compose.ui.Modifier$Node r0 = (androidx.compose.ui.Modifier.Node) r0
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.material3.pulltorefresh.PullToRefreshElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.material3.pulltorefresh.PullToRefreshElement r5 = (androidx.compose.material3.pulltorefresh.PullToRefreshElement) r5
            boolean r1 = r4.isRefreshing
            boolean r3 = r5.isRefreshing
            if (r1 == r3) goto L13
            return r2
        L13:
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r4.onRefresh
            kotlin.jvm.functions.Function0<kotlin.Unit> r3 = r5.onRefresh
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            boolean r1 = r4.enabled
            boolean r3 = r5.enabled
            if (r1 == r3) goto L25
            return r2
        L25:
            androidx.compose.material3.pulltorefresh.PullToRefreshState r1 = r4.state
            androidx.compose.material3.pulltorefresh.PullToRefreshState r3 = r5.state
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L30
            return r2
        L30:
            float r1 = r4.threshold
            float r5 = r5.threshold
            boolean r5 = androidx.compose.ui.unit.Dp.m6304equalsimpl0(r1, r5)
            if (r5 != 0) goto L3b
            return r2
        L3b:
            return r0
    }

    public final boolean getEnabled() {
            r1 = this;
            boolean r0 = r1.enabled
            return r0
    }

    public final kotlin.jvm.functions.Function0<kotlin.Unit> getOnRefresh() {
            r1 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r1.onRefresh
            return r0
    }

    public final androidx.compose.material3.pulltorefresh.PullToRefreshState getState() {
            r1 = this;
            androidx.compose.material3.pulltorefresh.PullToRefreshState r0 = r1.state
            return r0
    }

    /* renamed from: getThreshold-D9Ej5fM  reason: not valid java name */
    public final float m2670getThresholdD9Ej5fM() {
            r1 = this;
            float r0 = r1.threshold
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            boolean r0 = r2.isRefreshing
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r2.onRefresh
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.enabled
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.material3.pulltorefresh.PullToRefreshState r1 = r2.state
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            float r1 = r2.threshold
            int r1 = androidx.compose.ui.unit.Dp.m6305hashCodeimpl(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r4) {
            r3 = this;
            java.lang.String r0 = "PullToRefreshModifierNode"
            r4.setName(r0)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.isRefreshing
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "isRefreshing"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "onRefresh"
            kotlin.jvm.functions.Function0<kotlin.Unit> r2 = r3.onRefresh
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            boolean r1 = r3.enabled
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            java.lang.String r2 = "enabled"
            r0.set(r2, r1)
            androidx.compose.ui.platform.ValueElementSequence r0 = r4.getProperties()
            java.lang.String r1 = "state"
            androidx.compose.material3.pulltorefresh.PullToRefreshState r2 = r3.state
            r0.set(r1, r2)
            androidx.compose.ui.platform.ValueElementSequence r4 = r4.getProperties()
            float r0 = r3.threshold
            androidx.compose.ui.unit.Dp r0 = androidx.compose.ui.unit.Dp.m6297boximpl(r0)
            java.lang.String r1 = "threshold"
            r4.set(r1, r0)
            return
    }

    public final boolean isRefreshing() {
            r1 = this;
            boolean r0 = r1.isRefreshing
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PullToRefreshElement(isRefreshing="
            r0.<init>(r1)
            boolean r1 = r2.isRefreshing
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", onRefresh="
            java.lang.StringBuilder r0 = r0.append(r1)
            kotlin.jvm.functions.Function0<kotlin.Unit> r1 = r2.onRefresh
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", enabled="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.enabled
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", state="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.material3.pulltorefresh.PullToRefreshState r1 = r2.state
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", threshold="
            java.lang.StringBuilder r0 = r0.append(r1)
            float r1 = r2.threshold
            java.lang.String r1 = androidx.compose.ui.unit.Dp.m6310toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r3) {
            r2 = this;
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r2.onRefresh
            r3.setOnRefresh(r0)
            boolean r0 = r2.enabled
            r3.setEnabled(r0)
            androidx.compose.material3.pulltorefresh.PullToRefreshState r0 = r2.state
            r3.setState(r0)
            float r0 = r2.threshold
            r3.m2683setThreshold0680j_4(r0)
            boolean r0 = r3.isRefreshing()
            boolean r1 = r2.isRefreshing
            if (r0 == r1) goto L22
            r3.setRefreshing(r1)
            r3.update()
        L22:
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r1) {
            r0 = this;
            androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode r1 = (androidx.compose.material3.pulltorefresh.PullToRefreshModifierNode) r1
            r0.update2(r1)
            return
    }
}
