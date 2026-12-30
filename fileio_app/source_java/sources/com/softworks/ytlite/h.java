package com.softworks.ytlite;
/* compiled from: h.kt */
@kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/softworks/ytlite/h;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class h extends android.content.BroadcastReceiver {
    public h() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context r4, android.content.Intent r5) {
            r3 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x0028: FILL_ARRAY_DATA  , data: [-4, -104, -32, 39, -73, 66, 123} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0030: FILL_ARRAY_DATA  , data: [-97, -9, -114, 83, -46, 58, 15, 110} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0038: FILL_ARRAY_DATA  , data: [115, 95, -43, -6, -114, 86} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x0040: FILL_ARRAY_DATA  , data: [26, 49, -95, -97, -32, 34, -37, 95} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            return
    }
}
