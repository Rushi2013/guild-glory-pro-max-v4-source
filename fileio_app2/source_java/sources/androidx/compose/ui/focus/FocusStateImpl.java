package androidx.compose.ui.focus;
/* compiled from: FocusState.kt */
@kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007j\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/focus/FocusStateImpl;", "", "Landroidx/compose/ui/focus/FocusState;", "(Ljava/lang/String;I)V", "hasFocus", "", "getHasFocus", "()Z", "isCaptured", "isFocused", "Active", "ActiveParent", "Captured", "Inactive", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public enum FocusStateImpl extends java.lang.Enum<androidx.compose.ui.focus.FocusStateImpl> implements androidx.compose.ui.focus.FocusState {
    private static final /* synthetic */ androidx.compose.ui.focus.FocusStateImpl[] $VALUES = null;
    public static final androidx.compose.ui.focus.FocusStateImpl Active = null;
    public static final androidx.compose.ui.focus.FocusStateImpl ActiveParent = null;
    public static final androidx.compose.ui.focus.FocusStateImpl Captured = null;
    public static final androidx.compose.ui.focus.FocusStateImpl Inactive = null;

    /* compiled from: FocusState.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.ui.focus.FocusStateImpl[] r0 = androidx.compose.ui.focus.FocusStateImpl.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Captured     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Active     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.Inactive     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.ui.focus.FocusStateImpl.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    private static final /* synthetic */ androidx.compose.ui.focus.FocusStateImpl[] $values() {
            androidx.compose.ui.focus.FocusStateImpl r0 = androidx.compose.ui.focus.FocusStateImpl.Active
            androidx.compose.ui.focus.FocusStateImpl r1 = androidx.compose.ui.focus.FocusStateImpl.ActiveParent
            androidx.compose.ui.focus.FocusStateImpl r2 = androidx.compose.ui.focus.FocusStateImpl.Captured
            androidx.compose.ui.focus.FocusStateImpl r3 = androidx.compose.ui.focus.FocusStateImpl.Inactive
            androidx.compose.ui.focus.FocusStateImpl[] r0 = new androidx.compose.ui.focus.FocusStateImpl[]{r0, r1, r2, r3}
            return r0
    }

    static {
            androidx.compose.ui.focus.FocusStateImpl r0 = new androidx.compose.ui.focus.FocusStateImpl
            java.lang.String r1 = "Active"
            r2 = 0
            r0.<init>(r1, r2)
            androidx.compose.ui.focus.FocusStateImpl.Active = r0
            androidx.compose.ui.focus.FocusStateImpl r0 = new androidx.compose.ui.focus.FocusStateImpl
            java.lang.String r1 = "ActiveParent"
            r2 = 1
            r0.<init>(r1, r2)
            androidx.compose.ui.focus.FocusStateImpl.ActiveParent = r0
            androidx.compose.ui.focus.FocusStateImpl r0 = new androidx.compose.ui.focus.FocusStateImpl
            java.lang.String r1 = "Captured"
            r2 = 2
            r0.<init>(r1, r2)
            androidx.compose.ui.focus.FocusStateImpl.Captured = r0
            androidx.compose.ui.focus.FocusStateImpl r0 = new androidx.compose.ui.focus.FocusStateImpl
            java.lang.String r1 = "Inactive"
            r2 = 3
            r0.<init>(r1, r2)
            androidx.compose.ui.focus.FocusStateImpl.Inactive = r0
            androidx.compose.ui.focus.FocusStateImpl[] r0 = $values()
            androidx.compose.ui.focus.FocusStateImpl.$VALUES = r0
            return
    }

    FocusStateImpl(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static androidx.compose.ui.focus.FocusStateImpl valueOf(java.lang.String r1) {
            java.lang.Class<androidx.compose.ui.focus.FocusStateImpl> r0 = androidx.compose.ui.focus.FocusStateImpl.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            androidx.compose.ui.focus.FocusStateImpl r1 = (androidx.compose.ui.focus.FocusStateImpl) r1
            return r1
    }

    public static androidx.compose.ui.focus.FocusStateImpl[] values() {
            androidx.compose.ui.focus.FocusStateImpl[] r0 = androidx.compose.ui.focus.FocusStateImpl.$VALUES
            java.lang.Object r0 = r0.clone()
            androidx.compose.ui.focus.FocusStateImpl[] r0 = (androidx.compose.ui.focus.FocusStateImpl[]) r0
            return r0
    }

    @Override // androidx.compose.ui.focus.FocusState
    public boolean getHasFocus() {
            r3 = this;
            int[] r0 = androidx.compose.ui.focus.FocusStateImpl.WhenMappings.$EnumSwitchMapping$0
            int r1 = r3.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L1c
            r2 = 2
            if (r0 == r2) goto L1c
            r2 = 3
            if (r0 == r2) goto L1c
            r1 = 4
            if (r0 != r1) goto L16
            r1 = 0
            goto L1c
        L16:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L1c:
            return r1
    }

    @Override // androidx.compose.ui.focus.FocusState
    public boolean isCaptured() {
            r2 = this;
            int[] r0 = androidx.compose.ui.focus.FocusStateImpl.WhenMappings.$EnumSwitchMapping$0
            int r1 = r2.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L1c
            r1 = 2
            if (r0 == r1) goto L1b
            r1 = 3
            if (r0 == r1) goto L1b
            r1 = 4
            if (r0 != r1) goto L15
            goto L1b
        L15:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L1b:
            r1 = 0
        L1c:
            return r1
    }

    @Override // androidx.compose.ui.focus.FocusState
    public boolean isFocused() {
            r3 = this;
            int[] r0 = androidx.compose.ui.focus.FocusStateImpl.WhenMappings.$EnumSwitchMapping$0
            int r1 = r3.ordinal()
            r0 = r0[r1]
            r1 = 1
            if (r0 == r1) goto L1c
            r2 = 2
            if (r0 == r2) goto L1c
            r1 = 3
            if (r0 == r1) goto L1b
            r1 = 4
            if (r0 != r1) goto L15
            goto L1b
        L15:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L1b:
            r1 = 0
        L1c:
            return r1
    }
}
