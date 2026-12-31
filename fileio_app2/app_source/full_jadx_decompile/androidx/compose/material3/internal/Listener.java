package androidx.compose.material3.internal;
/* compiled from: AccessibilityServiceStateProvider.android.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0002\u0010\u0013\b\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001\"B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0003H\u0016J\u000e\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0019J\u000e\u0010!\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0019R+\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00038B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0018\u001a\u00020\u0003*\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006#"}, d2 = {"Landroidx/compose/material3/internal/Listener;", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "Landroidx/compose/runtime/State;", "", "listenToTouchExplorationState", "listenToSwitchAccessState", "(ZZ)V", "<set-?>", "accessibilityEnabled", "getAccessibilityEnabled", "()Z", "setAccessibilityEnabled", "(Z)V", "accessibilityEnabled$delegate", "Landroidx/compose/runtime/MutableState;", "switchAccessListener", "androidx/compose/material3/internal/Listener$switchAccessListener$1", "Landroidx/compose/material3/internal/Listener$switchAccessListener$1;", "touchExplorationListener", "androidx/compose/material3/internal/Listener$touchExplorationListener$1", "Landroidx/compose/material3/internal/Listener$touchExplorationListener$1;", "value", "getValue", "()Ljava/lang/Boolean;", "switchAccessEnabled", "Landroid/view/accessibility/AccessibilityManager;", "getSwitchAccessEnabled", "(Landroid/view/accessibility/AccessibilityManager;)Z", "onAccessibilityStateChanged", "", "enabled", "register", "am", "unregister", "Api33Impl", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class Listener implements android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener, androidx.compose.runtime.State<java.lang.Boolean> {
    private final androidx.compose.runtime.MutableState accessibilityEnabled$delegate;
    private final androidx.compose.material3.internal.Listener$switchAccessListener$1 switchAccessListener;
    private final androidx.compose.material3.internal.Listener$touchExplorationListener$1 touchExplorationListener;

    /* compiled from: AccessibilityServiceStateProvider.android.kt */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\n"}, d2 = {"Landroidx/compose/material3/internal/Listener$Api33Impl;", "", "()V", "addAccessibilityServicesStateChangeListener", "", "am", "Landroid/view/accessibility/AccessibilityManager;", "listener", "Landroid/view/accessibility/AccessibilityManager$AccessibilityServicesStateChangeListener;", "removeAccessibilityServicesStateChangeListener", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class Api33Impl {
        public static final androidx.compose.material3.internal.Listener.Api33Impl INSTANCE = null;

        static {
                androidx.compose.material3.internal.Listener$Api33Impl r0 = new androidx.compose.material3.internal.Listener$Api33Impl
                r0.<init>()
                androidx.compose.material3.internal.Listener.Api33Impl.INSTANCE = r0
                return
        }

        private Api33Impl() {
                r0 = this;
                r0.<init>()
                return
        }

        @kotlin.jvm.JvmStatic
        public static final void addAccessibilityServicesStateChangeListener(android.view.accessibility.AccessibilityManager r0, android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener r1) {
                r0.addAccessibilityServicesStateChangeListener(r1)
                return
        }

        @kotlin.jvm.JvmStatic
        public static final void removeAccessibilityServicesStateChangeListener(android.view.accessibility.AccessibilityManager r0, android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener r1) {
                r0.removeAccessibilityServicesStateChangeListener(r1)
                return
        }
    }

    public Listener(boolean r4, boolean r5) {
            r3 = this;
            r3.<init>()
            r0 = 0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 2
            r2 = 0
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r2, r1, r2)
            r3.accessibilityEnabled$delegate = r0
            if (r4 == 0) goto L18
            androidx.compose.material3.internal.Listener$touchExplorationListener$1 r4 = new androidx.compose.material3.internal.Listener$touchExplorationListener$1
            r4.<init>()
            goto L19
        L18:
            r4 = r2
        L19:
            r3.touchExplorationListener = r4
            if (r5 == 0) goto L28
            int r4 = android.os.Build.VERSION.SDK_INT
            r5 = 33
            if (r4 < r5) goto L28
            androidx.compose.material3.internal.Listener$switchAccessListener$1 r2 = new androidx.compose.material3.internal.Listener$switchAccessListener$1
            r2.<init>(r3)
        L28:
            r3.switchAccessListener = r2
            return
    }

    public static final /* synthetic */ boolean access$getSwitchAccessEnabled(androidx.compose.material3.internal.Listener r0, android.view.accessibility.AccessibilityManager r1) {
            boolean r0 = r0.getSwitchAccessEnabled(r1)
            return r0
    }

    private final boolean getAccessibilityEnabled() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.accessibilityEnabled$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    private final boolean getSwitchAccessEnabled(android.view.accessibility.AccessibilityManager r8) {
            r7 = this;
            r0 = 16
            java.util.List r8 = r8.getEnabledAccessibilityServiceList(r0)
            int r0 = r8.size()
            r1 = 0
            r2 = r1
        Lc:
            if (r2 >= r0) goto L2e
            java.lang.Object r3 = r8.get(r2)
            android.accessibilityservice.AccessibilityServiceInfo r3 = (android.accessibilityservice.AccessibilityServiceInfo) r3
            java.lang.String r3 = r3.getSettingsActivityName()
            if (r3 == 0) goto L2b
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            java.lang.String r4 = "SwitchAccess"
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r5 = 2
            r6 = 0
            boolean r3 = kotlin.text.StringsKt.contains$default(r3, r4, r1, r5, r6)
            r4 = 1
            if (r3 != r4) goto L2b
            r1 = r4
            goto L2e
        L2b:
            int r2 = r2 + 1
            goto Lc
        L2e:
            return r1
    }

    private final void setAccessibilityEnabled(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.accessibilityEnabled$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.State
    public java.lang.Boolean getValue() {
            r2 = this;
            boolean r0 = r2.getAccessibilityEnabled()
            r1 = 0
            if (r0 == 0) goto L20
            androidx.compose.material3.internal.Listener$touchExplorationListener$1 r0 = r2.touchExplorationListener
            if (r0 == 0) goto L10
            boolean r0 = r0.getEnabled()
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 != 0) goto L1f
            androidx.compose.material3.internal.Listener$switchAccessListener$1 r0 = r2.switchAccessListener
            if (r0 == 0) goto L1c
            boolean r0 = r0.getEnabled()
            goto L1d
        L1c:
            r0 = r1
        L1d:
            if (r0 == 0) goto L20
        L1f:
            r1 = 1
        L20:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
    }

    @Override // androidx.compose.runtime.State
    public /* bridge */ /* synthetic */ java.lang.Boolean getValue() {
            r1 = this;
            java.lang.Boolean r0 = r1.getValue()
            return r0
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean r1) {
            r0 = this;
            r0.setAccessibilityEnabled(r1)
            return
    }

    public final void register(android.view.accessibility.AccessibilityManager r3) {
            r2 = this;
            boolean r0 = r3.isEnabled()
            r2.setAccessibilityEnabled(r0)
            r0 = r2
            android.view.accessibility.AccessibilityManager$AccessibilityStateChangeListener r0 = (android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener) r0
            r3.addAccessibilityStateChangeListener(r0)
            androidx.compose.material3.internal.Listener$touchExplorationListener$1 r0 = r2.touchExplorationListener
            if (r0 == 0) goto L1d
            boolean r1 = r3.isTouchExplorationEnabled()
            r0.setEnabled(r1)
            android.view.accessibility.AccessibilityManager$TouchExplorationStateChangeListener r0 = (android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener) r0
            r3.addTouchExplorationStateChangeListener(r0)
        L1d:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L33
            androidx.compose.material3.internal.Listener$switchAccessListener$1 r0 = r2.switchAccessListener
            if (r0 == 0) goto L33
            boolean r1 = r2.getSwitchAccessEnabled(r3)
            r0.setEnabled(r1)
            android.view.accessibility.AccessibilityManager$AccessibilityServicesStateChangeListener r0 = (android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener) r0
            androidx.compose.material3.internal.Listener.Api33Impl.addAccessibilityServicesStateChangeListener(r3, r0)
        L33:
            return
    }

    public final void unregister(android.view.accessibility.AccessibilityManager r3) {
            r2 = this;
            r0 = r2
            android.view.accessibility.AccessibilityManager$AccessibilityStateChangeListener r0 = (android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener) r0
            r3.removeAccessibilityStateChangeListener(r0)
            androidx.compose.material3.internal.Listener$touchExplorationListener$1 r0 = r2.touchExplorationListener
            if (r0 == 0) goto Lf
            android.view.accessibility.AccessibilityManager$TouchExplorationStateChangeListener r0 = (android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener) r0
            r3.removeTouchExplorationStateChangeListener(r0)
        Lf:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L1e
            androidx.compose.material3.internal.Listener$switchAccessListener$1 r0 = r2.switchAccessListener
            if (r0 == 0) goto L1e
            android.view.accessibility.AccessibilityManager$AccessibilityServicesStateChangeListener r0 = (android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener) r0
            androidx.compose.material3.internal.Listener.Api33Impl.removeAccessibilityServicesStateChangeListener(r3, r0)
        L1e:
            return
    }
}
