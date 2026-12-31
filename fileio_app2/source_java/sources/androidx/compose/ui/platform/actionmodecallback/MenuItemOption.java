package androidx.compose.ui.platform.actionmodecallback;
/* compiled from: TextActionModeCallback.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/platform/actionmodecallback/MenuItemOption;", "", "id", "", "(Ljava/lang/String;II)V", "getId", "()I", "order", "getOrder", "titleResource", "getTitleResource", "Copy", "Paste", "Cut", "SelectAll", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum MenuItemOption extends java.lang.Enum<androidx.compose.ui.platform.actionmodecallback.MenuItemOption> {
    private static final /* synthetic */ androidx.compose.ui.platform.actionmodecallback.MenuItemOption[] $VALUES = null;
    public static final androidx.compose.ui.platform.actionmodecallback.MenuItemOption Copy = null;
    public static final androidx.compose.ui.platform.actionmodecallback.MenuItemOption Cut = null;
    public static final androidx.compose.ui.platform.actionmodecallback.MenuItemOption Paste = null;
    public static final androidx.compose.ui.platform.actionmodecallback.MenuItemOption SelectAll = null;
    private final int id;
    private final int order;

    /* compiled from: TextActionModeCallback.android.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.platform.actionmodecallback.MenuItemOption[] r0 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.platform.actionmodecallback.MenuItemOption r1 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Copy     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.platform.actionmodecallback.MenuItemOption r1 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Paste     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.platform.actionmodecallback.MenuItemOption r1 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Cut     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.platform.actionmodecallback.MenuItemOption r1 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.SelectAll     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.platform.actionmodecallback.MenuItemOption.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    private static final /* synthetic */ androidx.compose.ui.platform.actionmodecallback.MenuItemOption[] $values() {
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r0 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Copy
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r1 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Paste
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r2 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Cut
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r3 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.SelectAll
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption[] r0 = new androidx.compose.ui.platform.actionmodecallback.MenuItemOption[]{r0, r1, r2, r3}
            return r0
    }

    static {
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r0 = new androidx.compose.ui.platform.actionmodecallback.MenuItemOption
            java.lang.String r1 = "Copy"
            r2 = 0
            r0.<init>(r1, r2, r2)
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Copy = r0
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r0 = new androidx.compose.ui.platform.actionmodecallback.MenuItemOption
            java.lang.String r1 = "Paste"
            r2 = 1
            r0.<init>(r1, r2, r2)
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Paste = r0
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r0 = new androidx.compose.ui.platform.actionmodecallback.MenuItemOption
            java.lang.String r1 = "Cut"
            r2 = 2
            r0.<init>(r1, r2, r2)
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption.Cut = r0
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r0 = new androidx.compose.ui.platform.actionmodecallback.MenuItemOption
            java.lang.String r1 = "SelectAll"
            r2 = 3
            r0.<init>(r1, r2, r2)
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption.SelectAll = r0
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption[] r0 = $values()
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption.$VALUES = r0
            return
    }

    MenuItemOption(java.lang.String r1, int r2, int r3) {
            r0 = this;
            r0.<init>(r1, r2)
            r0.id = r3
            r0.order = r3
            return
    }

    public static androidx.compose.ui.platform.actionmodecallback.MenuItemOption valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.ui.platform.actionmodecallback.MenuItemOption> r0 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption r1 = (androidx.compose.ui.platform.actionmodecallback.MenuItemOption) r1
            return r1
    }

    public static androidx.compose.ui.platform.actionmodecallback.MenuItemOption[] values() {
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption[] r0 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.ui.platform.actionmodecallback.MenuItemOption[] r0 = (androidx.compose.ui.platform.actionmodecallback.MenuItemOption[]) r0
            return r0
    }

    public final int getId() {
            r1 = this;
            int r0 = r1.id
            return r0
    }

    public final int getOrder() {
            r1 = this;
            int r0 = r1.order
            return r0
    }

    public final int getTitleResource() {
            r2 = this;
            int[] r0 = androidx.compose.ui.platform.actionmodecallback.MenuItemOption.WhenMappings.$EnumSwitchMapping$0
            int r1 = r2.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L26
            r1 = 2
            if (r0 == r1) goto L22
            r1 = 3
            if (r0 == r1) goto L1e
            r1 = 4
            if (r0 != r1) goto L18
            r0 = 17039373(0x104000d, float:2.4244607E-38)
            goto L29
        L18:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L1e:
            r0 = 17039363(0x1040003, float:2.424458E-38)
            goto L29
        L22:
            r0 = 17039371(0x104000b, float:2.4244602E-38)
            goto L29
        L26:
            r0 = 17039361(0x1040001, float:2.4244574E-38)
        L29:
            return r0
    }
}
