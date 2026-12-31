package com.nexvo.mods;
/* compiled from: NexvoService.kt */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R+\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\r8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\f\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/nexvo/mods/AppState;", "", "<init>", "()V", "<set-?>", "", "expired", "getExpired", "()Z", "setExpired", "(Z)V", "expired$delegate", "Landroidx/compose/runtime/MutableState;", "", "tgVerify", "getTgVerify", "()Ljava/lang/String;", "setTgVerify", "(Ljava/lang/String;)V", "tgVerify$delegate", "tgExpired", "getTgExpired", "setTgExpired", "tgExpired$delegate", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public final class AppState {
    public static final int $stable = 0;
    public static final com.nexvo.mods.AppState INSTANCE = null;
    private static final androidx.compose.runtime.MutableState expired$delegate = null;
    private static final androidx.compose.runtime.MutableState tgExpired$delegate = null;
    private static final androidx.compose.runtime.MutableState tgVerify$delegate = null;

    static {
            com.nexvo.mods.AppState r0 = new com.nexvo.mods.AppState
            r0.<init>()
            com.nexvo.mods.AppState.INSTANCE = r0
            r0 = 0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1 = 0
            r2 = 2
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r1, r2, r1)
            com.nexvo.mods.AppState.expired$delegate = r0
            java.lang.String r0 = "https://t.me/NexvoMods01"
            androidx.compose.runtime.MutableState r3 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r1, r2, r1)
            com.nexvo.mods.AppState.tgVerify$delegate = r3
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0, r1, r2, r1)
            com.nexvo.mods.AppState.tgExpired$delegate = r0
            return
    }

    private AppState() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean getExpired() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = com.nexvo.mods.AppState.expired$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
    }

    public final java.lang.String getTgExpired() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = com.nexvo.mods.AppState.tgExpired$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final java.lang.String getTgVerify() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = com.nexvo.mods.AppState.tgVerify$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final void setExpired(boolean r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = com.nexvo.mods.AppState.expired$delegate
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r0.setValue(r2)
            return
    }

    public final void setTgExpired(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.compose.runtime.MutableState r0 = com.nexvo.mods.AppState.tgExpired$delegate
            r0.setValue(r2)
            return
    }

    public final void setTgVerify(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            androidx.compose.runtime.MutableState r0 = com.nexvo.mods.AppState.tgVerify$delegate
            r0.setValue(r2)
            return
    }
}
