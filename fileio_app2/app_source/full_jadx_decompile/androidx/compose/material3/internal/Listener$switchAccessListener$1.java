package androidx.compose.material3.internal;
/* compiled from: AccessibilityServiceStateProvider.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R+\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u00038F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u000f"}, d2 = {"androidx/compose/material3/internal/Listener$switchAccessListener$1", "Landroid/view/accessibility/AccessibilityManager$AccessibilityServicesStateChangeListener;", "<set-?>", "", "enabled", "getEnabled", "()Z", "setEnabled", "(Z)V", "enabled$delegate", "Landroidx/compose/runtime/MutableState;", "onAccessibilityServicesStateChanged", "", "am", "Landroid/view/accessibility/AccessibilityManager;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class Listener$switchAccessListener$1 implements android.view.accessibility.AccessibilityManager.AccessibilityServicesStateChangeListener {
    private final androidx.compose.runtime.MutableState enabled$delegate;
    final /* synthetic */ androidx.compose.material3.internal.Listener this$0;

    Listener$switchAccessListener$1(androidx.compose.material3.internal.Listener r3) {
            r2 = this;
            r2.this$0 = r3
            r2.<init>()
            r3 = 0
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r0 = 0
            r1 = 2
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r3, r0, r1, r0)
            r2.enabled$delegate = r3
            return
    }

    public final boolean getEnabled() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.enabled$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public void onAccessibilityServicesStateChanged(android.view.accessibility.AccessibilityManager r2) {
            r1 = this;
            androidx.compose.material3.internal.Listener r0 = r1.this$0
            boolean r2 = androidx.compose.material3.internal.Listener.access$getSwitchAccessEnabled(r0, r2)
            r1.setEnabled(r2)
            return
    }

    public final void setEnabled(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.enabled$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }
}
