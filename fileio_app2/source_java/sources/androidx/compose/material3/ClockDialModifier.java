package androidx.compose.material3;
/* compiled from: TimePicker.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u000b\u001a\u00020\u0004HÂ\u0003J\t\u0010\f\u001a\u00020\u0006HÂ\u0003J\u0016\u0010\r\u001a\u00020\bHÂ\u0003ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ1\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0002H\u0016J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0002H\u0016J\f\u0010\u001e\u001a\u00020\u001c*\u00020\u001fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u00020\bX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\n\u0002\u0010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, d2 = {"Landroidx/compose/material3/ClockDialModifier;", "Landroidx/compose/ui/node/ModifierNodeElement;", "Landroidx/compose/material3/ClockDialNode;", "state", "Landroidx/compose/material3/AnalogTimePickerState;", "autoSwitchToMinute", "", "selection", "Landroidx/compose/material3/TimePickerSelectionMode;", "(Landroidx/compose/material3/AnalogTimePickerState;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V", "I", "component1", "component2", "component3", "component3-yecRtBI", "()I", "copy", "copy-e8ubxrI", "(Landroidx/compose/material3/AnalogTimePickerState;ZI)Landroidx/compose/material3/ClockDialModifier;", "create", "equals", "other", "", "hashCode", "", "toString", "", "update", "", "node", "inspectableProperties", "Landroidx/compose/ui/platform/InspectorInfo;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ClockDialModifier extends androidx.compose.ui.node.ModifierNodeElement<androidx.compose.material3.ClockDialNode> {
    public static final int $stable = 0;
    private final boolean autoSwitchToMinute;
    private final int selection;
    private final androidx.compose.material3.AnalogTimePickerState state;

    static {
            return
    }

    private ClockDialModifier(androidx.compose.material3.AnalogTimePickerState r1, boolean r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.state = r1
            r0.autoSwitchToMinute = r2
            r0.selection = r3
            return
    }

    public /* synthetic */ ClockDialModifier(androidx.compose.material3.AnalogTimePickerState r1, boolean r2, int r3, kotlin.jvm.internal.DefaultConstructorMarker r4) {
            r0 = this;
            r0.<init>(r1, r2, r3)
            return
    }

    private final androidx.compose.material3.AnalogTimePickerState component1() {
            r1 = this;
            androidx.compose.material3.AnalogTimePickerState r0 = r1.state
            return r0
    }

    private final boolean component2() {
            r1 = this;
            boolean r0 = r1.autoSwitchToMinute
            return r0
    }

    /* renamed from: component3-yecRtBI  reason: not valid java name */
    private final int m1559component3yecRtBI() {
            r1 = this;
            int r0 = r1.selection
            return r0
    }

    /* renamed from: copy-e8ubxrI$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.material3.ClockDialModifier m1560copye8ubxrI$default(androidx.compose.material3.ClockDialModifier r0, androidx.compose.material3.AnalogTimePickerState r1, boolean r2, int r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            androidx.compose.material3.AnalogTimePickerState r1 = r0.state
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            boolean r2 = r0.autoSwitchToMinute
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            int r3 = r0.selection
        L12:
            androidx.compose.material3.ClockDialModifier r0 = r0.m1561copye8ubxrI(r1, r2, r3)
            return r0
    }

    /* renamed from: copy-e8ubxrI  reason: not valid java name */
    public final androidx.compose.material3.ClockDialModifier m1561copye8ubxrI(androidx.compose.material3.AnalogTimePickerState r3, boolean r4, int r5) {
            r2 = this;
            androidx.compose.material3.ClockDialModifier r0 = new androidx.compose.material3.ClockDialModifier
            r1 = 0
            r0.<init>(r3, r4, r5, r1)
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.ui.node.ModifierNodeElement
    public androidx.compose.material3.ClockDialNode create() {
            r5 = this;
            androidx.compose.material3.ClockDialNode r0 = new androidx.compose.material3.ClockDialNode
            androidx.compose.material3.AnalogTimePickerState r1 = r5.state
            boolean r2 = r5.autoSwitchToMinute
            int r3 = r5.selection
            r4 = 0
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ androidx.compose.material3.ClockDialNode create() {
            r1 = this;
            androidx.compose.material3.ClockDialNode r0 = r1.create()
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
            boolean r1 = r5 instanceof androidx.compose.material3.ClockDialModifier
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.material3.ClockDialModifier r5 = (androidx.compose.material3.ClockDialModifier) r5
            androidx.compose.material3.AnalogTimePickerState r1 = r4.state
            androidx.compose.material3.AnalogTimePickerState r3 = r5.state
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            boolean r1 = r4.autoSwitchToMinute
            boolean r3 = r5.autoSwitchToMinute
            if (r1 == r3) goto L1e
            return r2
        L1e:
            int r1 = r4.selection
            int r5 = r5.selection
            boolean r5 = androidx.compose.material3.TimePickerSelectionMode.m2427equalsimpl0(r1, r5)
            if (r5 != 0) goto L29
            return r2
        L29:
            return r0
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public int hashCode() {
            r2 = this;
            androidx.compose.material3.AnalogTimePickerState r0 = r2.state
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            boolean r1 = r2.autoSwitchToMinute
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.selection
            int r1 = androidx.compose.material3.TimePickerSelectionMode.m2428hashCodeimpl(r1)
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
            java.lang.String r1 = "ClockDialModifier(state="
            r0.<init>(r1)
            androidx.compose.material3.AnalogTimePickerState r1 = r2.state
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", autoSwitchToMinute="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.autoSwitchToMinute
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", selection="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.selection
            java.lang.String r1 = androidx.compose.material3.TimePickerSelectionMode.m2429toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }

    /* renamed from: update  reason: avoid collision after fix types in other method */
    public void update2(androidx.compose.material3.ClockDialNode r4) {
            r3 = this;
            androidx.compose.material3.AnalogTimePickerState r0 = r3.state
            boolean r1 = r3.autoSwitchToMinute
            int r2 = r3.selection
            r4.m1562updateNodee8ubxrI(r0, r1, r2)
            return
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public /* bridge */ /* synthetic */ void update(androidx.compose.material3.ClockDialNode r1) {
            r0 = this;
            androidx.compose.material3.ClockDialNode r1 = (androidx.compose.material3.ClockDialNode) r1
            r0.update2(r1)
            return
    }
}
