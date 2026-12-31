package androidx.compose.runtime;
/* compiled from: RecomposeScopeImpl.kt */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0006\u001a\u0010\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0001H\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"DefaultsInScopeFlag", "", "DefaultsInvalidFlag", "ForcedRecomposeFlag", "RequiresRecomposeFlag", "RereadingFlag", "SkippedFlag", "UsedFlag", "callbackLock", "", "changedHighBitMask", "changedLowBitMask", "changedMask", "updateChangedFlags", "flags", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class RecomposeScopeImplKt {
    private static final int DefaultsInScopeFlag = 2;
    private static final int DefaultsInvalidFlag = 4;
    private static final int ForcedRecomposeFlag = 64;
    private static final int RequiresRecomposeFlag = 8;
    private static final int RereadingFlag = 32;
    private static final int SkippedFlag = 16;
    private static final int UsedFlag = 1;
    private static final java.lang.Object callbackLock = null;
    private static final int changedHighBitMask = 613566756;
    private static final int changedLowBitMask = 306783378;
    private static final int changedMask = -920350135;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            androidx.compose.runtime.RecomposeScopeImplKt.callbackLock = r0
            return
    }

    public static final /* synthetic */ java.lang.Object access$getCallbackLock$p() {
            java.lang.Object r0 = androidx.compose.runtime.RecomposeScopeImplKt.callbackLock
            return r0
    }

    public static final int updateChangedFlags(int r3) {
            r0 = 306783378(0x12492492, float:6.3469493E-28)
            r0 = r0 & r3
            r1 = 613566756(0x24924924, float:6.344131E-17)
            r1 = r1 & r3
            r2 = -920350135(0xffffffffc9249249, float:-674084.56)
            r3 = r3 & r2
            int r2 = r1 >> 1
            r2 = r2 | r0
            r3 = r3 | r2
            int r0 = r0 << 1
            r0 = r0 & r1
            r3 = r3 | r0
            return r3
    }
}
