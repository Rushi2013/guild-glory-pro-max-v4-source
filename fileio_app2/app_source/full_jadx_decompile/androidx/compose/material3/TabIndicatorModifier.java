package androidx.compose.material3;
/* compiled from: TabRow.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B)\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0015\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004HÆ\u0003J\t\u0010\u0013\u001a\u00020\bHÆ\u0003J\t\u0010\u0014\u001a\u00020\nHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\b\u0010\u0016\u001a\u00020\u0002H\u0016J\u0013\u0010\u0017\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\bHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0002H\u0016J\f\u0010 \u001a\u00020\u001e*\u00020!H\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\""}, d2 = {"Landroidx/compose/material3/TabIndicatorModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/material3/TabIndicatorOffsetNode;", "tabPositionsState", "Landroidx/compose/runtime/State;", "", "Landroidx/compose/material3/TabPosition;", "selectedTabIndex", "", "followContentSize", "", "(Landroidx/compose/runtime/State;IZ)V", "getFollowContentSize", "()Z", "getSelectedTabIndex", "()I", "getTabPositionsState", "()Landroidx/compose/runtime/State;", "component1", "component2", "component3", "copy", "create", "equals", "other", "", "hashCode", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TabIndicatorModifier extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.material3.TabIndicatorOffsetNode> {
    public static final int $stable = 0;
    private final boolean followContentSize;
    private final int selectedTabIndex;
    private final androidx.compose.runtime.State<java.util.List<androidx.compose.material3.TabPosition>> tabPositionsState;

    static {
            return
    }

    public TabIndicatorModifier(androidx.compose.runtime.State<? extends java.util.List<androidx.compose.material3.TabPosition>> r1, int r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.tabPositionsState = r1
            r0.selectedTabIndex = r2
            r0.followContentSize = r3
            return
    }

    public static /* synthetic */ androidx.compose.material3.TabIndicatorModifier copy$default(androidx.compose.material3.TabIndicatorModifier r0, androidx.compose.runtime.State r1, int r2, boolean r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            androidx.compose.runtime.State<java.util.List<androidx.compose.material3.TabPosition>> r1 = r0.tabPositionsState
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            int r2 = r0.selectedTabIndex
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            boolean r3 = r0.followContentSize
        L12:
            androidx.compose.material3.TabIndicatorModifier r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final androidx.compose.runtime.State<java.util.List<androidx.compose.material3.TabPosition>> component1() {
            r1 = this;
            androidx.compose.runtime.State<java.util.List<androidx.compose.material3.TabPosition>> r0 = r1.tabPositionsState
            return r0
    }

    public final int component2() {
            r1 = this;
            int r0 = r1.selectedTabIndex
            return r0
    }

    public final boolean component3() {
            r1 = this;
            boolean r0 = r1.followContentSize
            return r0
    }

    public final androidx.compose.material3.TabIndicatorModifier copy(androidx.compose.runtime.State<? extends java.util.List<androidx.compose.material3.TabPosition>> r2, int r3, boolean r4) {
            r1 = this;
            androidx.compose.material3.TabIndicatorModifier r0 = new androidx.compose.material3.TabIndicatorModifier
            r0.<init>(r2, r3, r4)
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.material3.TabIndicatorOffsetNode create() {
            r4 = this;
            androidx.compose.material3.TabIndicatorOffsetNode r0 = new androidx.compose.material3.TabIndicatorOffsetNode
            androidx.compose.runtime.State<java.util.List<androidx.compose.material3.TabPosition>> r1 = r4.tabPositionsState
            int r2 = r4.selectedTabIndex
            boolean r3 = r4.followContentSize
            r0.<init>(r1, r2, r3)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.material3.TabIndicatorOffsetNode create() {
            r1 = this;
            androidx.compose.material3.TabIndicatorOffsetNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.material3.TabIndicatorModifier
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.material3.TabIndicatorModifier r5 = (androidx.compose.material3.TabIndicatorModifier) r5
            androidx.compose.runtime.State<java.util.List<androidx.compose.material3.TabPosition>> r1 = r4.tabPositionsState
            androidx.compose.runtime.State<java.util.List<androidx.compose.material3.TabPosition>> r3 = r5.tabPositionsState
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.selectedTabIndex
            int r3 = r5.selectedTabIndex
            if (r1 == r3) goto L1e
            return r2
        L1e:
            boolean r1 = r4.followContentSize
            boolean r5 = r5.followContentSize
            if (r1 == r5) goto L25
            return r2
        L25:
            return r0
    }

    public final boolean getFollowContentSize() {
            r1 = this;
            boolean r0 = r1.followContentSize
            return r0
    }

    public final int getSelectedTabIndex() {
            r1 = this;
            int r0 = r1.selectedTabIndex
            return r0
    }

    public final androidx.compose.runtime.State<java.util.List<androidx.compose.material3.TabPosition>> getTabPositionsState() {
            r1 = this;
            androidx.compose.runtime.State<java.util.List<androidx.compose.material3.TabPosition>> r0 = r1.tabPositionsState
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.runtime.State<java.util.List<androidx.compose.material3.TabPosition>> r0 = r2.tabPositionsState
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            int r1 = r2.selectedTabIndex
            int r1 = java.lang.Integer.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.followContentSize
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public void inspectableProperties(androidx.compose.ui.platform.InspectorInfo r1) {
            r0 = this;
            return
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TabIndicatorModifier(tabPositionsState="
            r0.<init>(r1)
            androidx.compose.runtime.State<java.util.List<androidx.compose.material3.TabPosition>> r1 = r2.tabPositionsState
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", selectedTabIndex="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.selectedTabIndex
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", followContentSize="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.followContentSize
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.material3.TabIndicatorOffsetNode r2) {
            r1 = this;
            androidx.compose.runtime.State<java.util.List<androidx.compose.material3.TabPosition>> r0 = r1.tabPositionsState
            r2.setTabPositionsState(r0)
            int r0 = r1.selectedTabIndex
            r2.setSelectedTabIndex(r0)
            boolean r0 = r1.followContentSize
            r2.setFollowContentSize(r0)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.material3.TabIndicatorOffsetNode r1) {
            r0 = this;
            androidx.compose.material3.TabIndicatorOffsetNode r1 = (androidx.compose.material3.TabIndicatorOffsetNode) r1
            r0.update2(r1)
            return
    }
}
