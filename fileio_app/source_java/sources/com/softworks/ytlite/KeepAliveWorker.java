package com.softworks.ytlite;
/* compiled from: KeepAliveWorker.kt */
@kotlin.Deprecated(message = "Replaced by f; framework-only payload has no WorkManager")
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/softworks/ytlite/KeepAliveWorker;", "", "()V", "doWork", "", "context", "Landroid/content/Context;", "Companion", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class KeepAliveWorker {
    public static final com.softworks.ytlite.KeepAliveWorker.Companion Companion = null;
    public static final java.lang.String WORK_NAME = null;

    /* compiled from: KeepAliveWorker.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/softworks/ytlite/KeepAliveWorker$Companion;", "", "()V", "WORK_NAME", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            r0 = 16
            byte[] r0 = new byte[r0]
            r0 = {x001e: FILL_ARRAY_DATA  , data: [-117, -5, 98, 126, 111, -93, -115, 1, -105, -22, 126, 118, 119, -81, -92, 15} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x002a: FILL_ARRAY_DATA  , data: [-14, -113, 14, 23, 27, -58, -46, 106} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.KeepAliveWorker.WORK_NAME = r0
            com.softworks.ytlite.KeepAliveWorker$Companion r0 = new com.softworks.ytlite.KeepAliveWorker$Companion
            r1 = 0
            r0.<init>(r1)
            com.softworks.ytlite.KeepAliveWorker.Companion = r0
            return
    }

    public KeepAliveWorker() {
            r0 = this;
            r0.<init>()
            return
    }

    public final void doWork(android.content.Context r4) {
            r3 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0038: FILL_ARRAY_DATA  , data: [-34, 68, -91, -108, -72, 90, -47} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0040: FILL_ARRAY_DATA  , data: [-67, 43, -53, -32, -35, 34, -91, 51} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 15
            byte[] r0 = new byte[r0]
            r0 = {x0048: FILL_ARRAY_DATA  , data: [45, -80, 57, -69, 88, 26, -42, 52, 3, -126, 51, -71, 114, 19, -51} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0054: FILL_ARRAY_DATA  , data: [102, -43, 92, -53, 25, 118, -65, 66} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            r2 = 50
            byte[] r2 = new byte[r2]
            r2 = {x005c: FILL_ARRAY_DATA  , data: [125, -102, 40, -124, 36, 102, -112, 0, 97, -108, 104, -114, 35, 41, -54, 13, 62, -102, 107, -121, 45, 102, -56, 7, 106, -103, 106, -118, 48, 106, -104, 7, 127, -108, 119, -122, 116, 37, -48, 7, 122, -101, 37, -118, 55, 50, -47, 16, 118, -36} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x007a: FILL_ARRAY_DATA  , data: [19, -11, 5, -21, 84, 70, -72, 102} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r2, r1)
            android.util.Log.i(r0, r1)
            return
    }
}
