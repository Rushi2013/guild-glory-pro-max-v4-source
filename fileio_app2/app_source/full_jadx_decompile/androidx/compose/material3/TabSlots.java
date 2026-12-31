package androidx.compose.material3;
/* compiled from: TabRow.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/material3/TabSlots;", "", "(Ljava/lang/String;I)V", "Tabs", "Divider", "Indicator", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
enum TabSlots extends java.lang.Enum<androidx.compose.material3.TabSlots> {
    private static final /* synthetic */ androidx.compose.material3.TabSlots[] $VALUES = null;
    public static final androidx.compose.material3.TabSlots Divider = null;
    public static final androidx.compose.material3.TabSlots Indicator = null;
    public static final androidx.compose.material3.TabSlots Tabs = null;

    private static final /* synthetic */ androidx.compose.material3.TabSlots[] $values() {
            androidx.compose.material3.TabSlots r0 = androidx.compose.material3.TabSlots.Tabs
            androidx.compose.material3.TabSlots r1 = androidx.compose.material3.TabSlots.Divider
            androidx.compose.material3.TabSlots r2 = androidx.compose.material3.TabSlots.Indicator
            androidx.compose.material3.TabSlots[] r0 = new androidx.compose.material3.TabSlots[]{r0, r1, r2}
            return r0
    }

    static {
            androidx.compose.material3.TabSlots r0 = new androidx.compose.material3.TabSlots
            java.lang.String r1 = "Tabs"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.material3.TabSlots.Tabs = r0
            androidx.compose.material3.TabSlots r0 = new androidx.compose.material3.TabSlots
            java.lang.String r1 = "Divider"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.material3.TabSlots.Divider = r0
            androidx.compose.material3.TabSlots r0 = new androidx.compose.material3.TabSlots
            java.lang.String r1 = "Indicator"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.material3.TabSlots.Indicator = r0
            androidx.compose.material3.TabSlots[] r0 = $values()
            androidx.compose.material3.TabSlots.$VALUES = r0
            return
    }

    TabSlots(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.material3.TabSlots valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.material3.TabSlots> r0 = androidx.compose.material3.TabSlots.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.material3.TabSlots r1 = (androidx.compose.material3.TabSlots) r1
            return r1
    }

    public static androidx.compose.material3.TabSlots[] values() {
            androidx.compose.material3.TabSlots[] r0 = androidx.compose.material3.TabSlots.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.material3.TabSlots[] r0 = (androidx.compose.material3.TabSlots[]) r0
            return r0
    }
}
