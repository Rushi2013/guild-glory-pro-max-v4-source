package androidx.compose.material3;
/* compiled from: Scaffold.kt */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/material3/ScaffoldLayoutContent;", "", "(Ljava/lang/String;I)V", "TopBar", "MainContent", "Snackbar", "Fab", "BottomBar", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
enum ScaffoldLayoutContent extends java.lang.Enum<androidx.compose.material3.ScaffoldLayoutContent> {
    private static final /* synthetic */ androidx.compose.material3.ScaffoldLayoutContent[] $VALUES = null;
    public static final androidx.compose.material3.ScaffoldLayoutContent BottomBar = null;
    public static final androidx.compose.material3.ScaffoldLayoutContent Fab = null;
    public static final androidx.compose.material3.ScaffoldLayoutContent MainContent = null;
    public static final androidx.compose.material3.ScaffoldLayoutContent Snackbar = null;
    public static final androidx.compose.material3.ScaffoldLayoutContent TopBar = null;

    private static final /* synthetic */ androidx.compose.material3.ScaffoldLayoutContent[] $values() {
            androidx.compose.material3.ScaffoldLayoutContent r0 = androidx.compose.material3.ScaffoldLayoutContent.TopBar
            androidx.compose.material3.ScaffoldLayoutContent r1 = androidx.compose.material3.ScaffoldLayoutContent.MainContent
            androidx.compose.material3.ScaffoldLayoutContent r2 = androidx.compose.material3.ScaffoldLayoutContent.Snackbar
            androidx.compose.material3.ScaffoldLayoutContent r3 = androidx.compose.material3.ScaffoldLayoutContent.Fab
            androidx.compose.material3.ScaffoldLayoutContent r4 = androidx.compose.material3.ScaffoldLayoutContent.BottomBar
            androidx.compose.material3.ScaffoldLayoutContent[] r0 = new androidx.compose.material3.ScaffoldLayoutContent[]{r0, r1, r2, r3, r4}
            return r0
    }

    static {
            androidx.compose.material3.ScaffoldLayoutContent r0 = new androidx.compose.material3.ScaffoldLayoutContent
            java.lang.String r1 = "TopBar"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.material3.ScaffoldLayoutContent.TopBar = r0
            androidx.compose.material3.ScaffoldLayoutContent r0 = new androidx.compose.material3.ScaffoldLayoutContent
            java.lang.String r1 = "MainContent"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.material3.ScaffoldLayoutContent.MainContent = r0
            androidx.compose.material3.ScaffoldLayoutContent r0 = new androidx.compose.material3.ScaffoldLayoutContent
            java.lang.String r1 = "Snackbar"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.material3.ScaffoldLayoutContent.Snackbar = r0
            androidx.compose.material3.ScaffoldLayoutContent r0 = new androidx.compose.material3.ScaffoldLayoutContent
            java.lang.String r1 = "Fab"
            r2 = 3
            r0.<init>(r1, r2)
            androidx.compose.material3.ScaffoldLayoutContent.Fab = r0
            androidx.compose.material3.ScaffoldLayoutContent r0 = new androidx.compose.material3.ScaffoldLayoutContent
            java.lang.String r1 = "BottomBar"
            r2 = 4
            r0.<init>(r1, r2)
            androidx.compose.material3.ScaffoldLayoutContent.BottomBar = r0
            androidx.compose.material3.ScaffoldLayoutContent[] r0 = $values()
            androidx.compose.material3.ScaffoldLayoutContent.$VALUES = r0
            return
    }

    ScaffoldLayoutContent(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.material3.ScaffoldLayoutContent valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.material3.ScaffoldLayoutContent> r0 = androidx.compose.material3.ScaffoldLayoutContent.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.material3.ScaffoldLayoutContent r1 = (androidx.compose.material3.ScaffoldLayoutContent) r1
            return r1
    }

    public static androidx.compose.material3.ScaffoldLayoutContent[] values() {
            androidx.compose.material3.ScaffoldLayoutContent[] r0 = androidx.compose.material3.ScaffoldLayoutContent.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.material3.ScaffoldLayoutContent[] r0 = (androidx.compose.material3.ScaffoldLayoutContent[]) r0
            return r0
    }
}
