package androidx.compose.ui.window;
/* compiled from: AndroidPopup.android.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B/\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007BC\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bBM\b\u0016\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\rB?\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0002\u0010\u0011J\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010 \u001a\u00020\u000fH\u0016R\u0011\u0010\u0006\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\u000fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013R\u0014\u0010\u0010\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\b\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013¨\u0006!"}, d2 = {"Landroidx/compose/ui/window/PopupProperties;", "", "focusable", "", "dismissOnBackPress", "dismissOnClickOutside", "clippingEnabled", "(ZZZZ)V", "securePolicy", "Landroidx/compose/ui/window/SecureFlagPolicy;", "excludeFromSystemGesture", "(ZZZLandroidx/compose/ui/window/SecureFlagPolicy;ZZ)V", "usePlatformDefaultWidth", "(ZZZLandroidx/compose/ui/window/SecureFlagPolicy;ZZZ)V", "flags", "", "inheritSecurePolicy", "(IZZZZZ)V", "getClippingEnabled", "()Z", "getDismissOnBackPress", "getDismissOnClickOutside", "getExcludeFromSystemGesture", "getFlags$ui_release", "()I", "getFocusable", "getInheritSecurePolicy$ui_release", "getSecurePolicy", "()Landroidx/compose/ui/window/SecureFlagPolicy;", "getUsePlatformDefaultWidth", "equals", "other", "hashCode", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class PopupProperties {
    public static final int $stable = 0;
    private final boolean dismissOnBackPress;
    private final boolean dismissOnClickOutside;
    private final boolean excludeFromSystemGesture;
    private final int flags;
    private final boolean inheritSecurePolicy;
    private final boolean usePlatformDefaultWidth;

    static {
            return
    }

    public PopupProperties(int r1, boolean r2, boolean r3, boolean r4, boolean r5, boolean r6) {
            r0 = this;
            r0.<init>()
            r0.flags = r1
            r0.inheritSecurePolicy = r2
            r0.dismissOnBackPress = r3
            r0.dismissOnClickOutside = r4
            r0.excludeFromSystemGesture = r5
            r0.usePlatformDefaultWidth = r6
            return
    }

    public /* synthetic */ PopupProperties(int r6, boolean r7, boolean r8, boolean r9, boolean r10, boolean r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
            r5 = this;
            r0 = r12 & 2
            r1 = 1
            if (r0 == 0) goto L7
            r0 = r1
            goto L8
        L7:
            r0 = r7
        L8:
            r2 = r12 & 4
            if (r2 == 0) goto Le
            r2 = r1
            goto Lf
        Le:
            r2 = r8
        Lf:
            r3 = r12 & 8
            if (r3 == 0) goto L15
            r3 = r1
            goto L16
        L15:
            r3 = r9
        L16:
            r4 = r12 & 16
            if (r4 == 0) goto L1b
            goto L1c
        L1b:
            r1 = r10
        L1c:
            r4 = r12 & 32
            if (r4 == 0) goto L22
            r4 = 0
            goto L23
        L22:
            r4 = r11
        L23:
            r7 = r5
            r8 = r6
            r9 = r0
            r10 = r2
            r11 = r3
            r12 = r1
            r13 = r4
            r7.<init>(r8, r9, r10, r11, r12, r13)
            return
    }

    public PopupProperties(boolean r9, boolean r10, boolean r11, androidx.compose.ui.window.SecureFlagPolicy r12, boolean r13, boolean r14) {
            r8 = this;
            r7 = 0
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    public /* synthetic */ PopupProperties(boolean r5, boolean r6, boolean r7, androidx.compose.ui.window.SecureFlagPolicy r8, boolean r9, boolean r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r4 = this;
            r12 = r11 & 1
            if (r12 == 0) goto L5
            r5 = 0
        L5:
            r12 = r11 & 2
            r0 = 1
            if (r12 == 0) goto Lc
            r12 = r0
            goto Ld
        Lc:
            r12 = r6
        Ld:
            r6 = r11 & 4
            if (r6 == 0) goto L13
            r1 = r0
            goto L14
        L13:
            r1 = r7
        L14:
            r6 = r11 & 8
            if (r6 == 0) goto L1a
            androidx.compose.ui.window.SecureFlagPolicy r8 = androidx.compose.ui.window.SecureFlagPolicy.Inherit
        L1a:
            r2 = r8
            r6 = r11 & 16
            if (r6 == 0) goto L21
            r3 = r0
            goto L22
        L21:
            r3 = r9
        L22:
            r6 = r11 & 32
            if (r6 == 0) goto L27
            goto L28
        L27:
            r0 = r10
        L28:
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r0
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
    }

    public PopupProperties(boolean r8, boolean r9, boolean r10, androidx.compose.ui.window.SecureFlagPolicy r11, boolean r12, boolean r13, boolean r14) {
            r7 = this;
            int r1 = androidx.compose.ui.window.AndroidPopup_androidKt.access$createFlags(r8, r11, r13)
            androidx.compose.ui.window.SecureFlagPolicy r8 = androidx.compose.ui.window.SecureFlagPolicy.Inherit
            if (r11 != r8) goto La
            r8 = 1
            goto Lb
        La:
            r8 = 0
        Lb:
            r2 = r8
            r0 = r7
            r3 = r9
            r4 = r10
            r5 = r12
            r6 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ PopupProperties(boolean r7, boolean r8, boolean r9, androidx.compose.ui.window.SecureFlagPolicy r10, boolean r11, boolean r12, boolean r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L7
            r15 = r0
            goto L8
        L7:
            r15 = r7
        L8:
            r7 = r14 & 2
            r1 = 1
            if (r7 == 0) goto Lf
            r2 = r1
            goto L10
        Lf:
            r2 = r8
        L10:
            r7 = r14 & 4
            if (r7 == 0) goto L16
            r3 = r1
            goto L17
        L16:
            r3 = r9
        L17:
            r7 = r14 & 8
            if (r7 == 0) goto L1d
            androidx.compose.ui.window.SecureFlagPolicy r10 = androidx.compose.ui.window.SecureFlagPolicy.Inherit
        L1d:
            r4 = r10
            r7 = r14 & 16
            if (r7 == 0) goto L24
            r5 = r1
            goto L25
        L24:
            r5 = r11
        L25:
            r7 = r14 & 32
            if (r7 == 0) goto L2a
            goto L2b
        L2a:
            r1 = r12
        L2b:
            r7 = r14 & 64
            if (r7 == 0) goto L31
            r14 = r0
            goto L32
        L31:
            r14 = r13
        L32:
            r7 = r6
            r8 = r15
            r9 = r2
            r10 = r3
            r11 = r4
            r12 = r5
            r13 = r1
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
    }

    public PopupProperties(boolean r8, boolean r9, boolean r10, boolean r11) {
            r7 = this;
            androidx.compose.ui.window.SecureFlagPolicy r4 = androidx.compose.ui.window.SecureFlagPolicy.Inherit
            r5 = 1
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ PopupProperties(boolean r2, boolean r3, boolean r4, boolean r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r1 = this;
            r7 = r6 & 1
            if (r7 == 0) goto L5
            r2 = 0
        L5:
            r7 = r6 & 2
            r0 = 1
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.window.PopupProperties
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r4.flags
            androidx.compose.ui.window.PopupProperties r5 = (androidx.compose.ui.window.PopupProperties) r5
            int r3 = r5.flags
            if (r1 == r3) goto L13
            return r2
        L13:
            boolean r1 = r4.inheritSecurePolicy
            boolean r3 = r5.inheritSecurePolicy
            if (r1 == r3) goto L1a
            return r2
        L1a:
            boolean r1 = r4.dismissOnBackPress
            boolean r3 = r5.dismissOnBackPress
            if (r1 == r3) goto L21
            return r2
        L21:
            boolean r1 = r4.dismissOnClickOutside
            boolean r3 = r5.dismissOnClickOutside
            if (r1 == r3) goto L28
            return r2
        L28:
            boolean r1 = r4.excludeFromSystemGesture
            boolean r3 = r5.excludeFromSystemGesture
            if (r1 == r3) goto L2f
            return r2
        L2f:
            boolean r1 = r4.usePlatformDefaultWidth
            boolean r5 = r5.usePlatformDefaultWidth
            if (r1 == r5) goto L36
            return r2
        L36:
            return r0
    }

    public final boolean getClippingEnabled() {
            r1 = this;
            int r0 = r1.flags
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 != 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final boolean getDismissOnBackPress() {
            r1 = this;
            boolean r0 = r1.dismissOnBackPress
            return r0
    }

    public final boolean getDismissOnClickOutside() {
            r1 = this;
            boolean r0 = r1.dismissOnClickOutside
            return r0
    }

    public final boolean getExcludeFromSystemGesture() {
            r1 = this;
            boolean r0 = r1.excludeFromSystemGesture
            return r0
    }

    public final int getFlags$ui_release() {
            r1 = this;
            int r0 = r1.flags
            return r0
    }

    public final boolean getFocusable() {
            r1 = this;
            int r0 = r1.flags
            r0 = r0 & 8
            if (r0 != 0) goto L8
            r0 = 1
            goto L9
        L8:
            r0 = 0
        L9:
            return r0
    }

    public final boolean getInheritSecurePolicy$ui_release() {
            r1 = this;
            boolean r0 = r1.inheritSecurePolicy
            return r0
    }

    public final androidx.compose.ui.window.SecureFlagPolicy getSecurePolicy() {
            r1 = this;
            boolean r0 = r1.inheritSecurePolicy
            if (r0 == 0) goto L7
            androidx.compose.ui.window.SecureFlagPolicy r0 = androidx.compose.ui.window.SecureFlagPolicy.Inherit
            goto L12
        L7:
            int r0 = r1.flags
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 != 0) goto L10
            androidx.compose.ui.window.SecureFlagPolicy r0 = androidx.compose.ui.window.SecureFlagPolicy.SecureOff
            goto L12
        L10:
            androidx.compose.ui.window.SecureFlagPolicy r0 = androidx.compose.ui.window.SecureFlagPolicy.SecureOn
        L12:
            return r0
    }

    public final boolean getUsePlatformDefaultWidth() {
            r1 = this;
            boolean r0 = r1.usePlatformDefaultWidth
            return r0
    }

    public int hashCode() {
            r2 = this;
            int r0 = r2.flags
            int r0 = r0 * 31
            boolean r1 = r2.inheritSecurePolicy
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.dismissOnBackPress
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.dismissOnClickOutside
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.excludeFromSystemGesture
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.usePlatformDefaultWidth
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            return r0
    }
}
