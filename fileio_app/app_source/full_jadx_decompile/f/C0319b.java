package f;
/* renamed from: f.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0319b extends f.AbstractC0318a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4004a;

    public /* synthetic */ C0319b(int r1) {
            r0 = this;
            r0.f4004a = r1
            r0.<init>()
            return
    }

    @Override // f.AbstractC0318a
    public final android.content.Intent a(com.guild.glory.updated.dbs3.MainActivity r2, java.lang.Object r3) {
            r1 = this;
            int r2 = r1.f4004a
            switch(r2) {
                case 0: goto L21;
                case 1: goto L8;
                default: goto L5;
            }
        L5:
            android.content.Intent r3 = (android.content.Intent) r3
            return r3
        L8:
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String[] r2 = new java.lang.String[]{r3}
            android.content.Intent r3 = new android.content.Intent
            java.lang.String r0 = "androidx.activity.result.contract.action.REQUEST_PERMISSIONS"
            r3.<init>(r0)
            java.lang.String r0 = "androidx.activity.result.contract.extra.PERMISSIONS"
            android.content.Intent r2 = r3.putExtra(r0, r2)
            java.lang.String r3 = "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)"
            D1.i.d(r2, r3)
            return r2
        L21:
            java.lang.String[] r3 = (java.lang.String[]) r3
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.OPEN_DOCUMENT"
            r2.<init>(r0)
            java.lang.String r0 = "android.intent.extra.MIME_TYPES"
            android.content.Intent r2 = r2.putExtra(r0, r3)
            java.lang.String r3 = "*/*"
            android.content.Intent r2 = r2.setType(r3)
            java.lang.String r3 = "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")"
            D1.i.d(r2, r3)
            return r2
    }

    @Override // f.AbstractC0318a
    public E0.a b(com.guild.glory.updated.dbs3.MainActivity r2, java.lang.Object r3) {
            r1 = this;
            int r0 = r1.f4004a
            switch(r0) {
                case 0: goto L1c;
                case 1: goto La;
                default: goto L5;
            }
        L5:
            E0.a r2 = super.b(r2, r3)
            return r2
        La:
            java.lang.String r3 = (java.lang.String) r3
            int r2 = a.AbstractC0220a.o(r2, r3)
            if (r2 != 0) goto L1a
            E0.a r2 = new E0.a
            r3 = 18
            r2.<init>(r3)
            goto L1b
        L1a:
            r2 = 0
        L1b:
            return r2
        L1c:
            java.lang.String[] r3 = (java.lang.String[]) r3
            r2 = 0
            return r2
    }

    @Override // f.AbstractC0318a
    public final java.lang.Object c(android.content.Intent r4, int r5) {
            r3 = this;
            int r0 = r3.f4004a
            switch(r0) {
                case 0: goto L2f;
                case 1: goto Lb;
                default: goto L5;
            }
        L5:
            e.b r0 = new e.b
            r0.<init>(r4, r5)
            return r0
        Lb:
            if (r4 == 0) goto L2c
            r0 = -1
            if (r5 == r0) goto L11
            goto L2c
        L11:
            java.lang.String r5 = "androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS"
            int[] r4 = r4.getIntArrayExtra(r5)
            r5 = 0
            if (r4 == 0) goto L27
            int r0 = r4.length
            r1 = r5
        L1c:
            if (r1 >= r0) goto L27
            r2 = r4[r1]
            if (r2 != 0) goto L24
            r5 = 1
            goto L27
        L24:
            int r1 = r1 + 1
            goto L1c
        L27:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r5)
            goto L2e
        L2c:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
        L2e:
            return r4
        L2f:
            r0 = -1
            r1 = 0
            if (r5 != r0) goto L34
            goto L35
        L34:
            r4 = r1
        L35:
            if (r4 == 0) goto L3b
            android.net.Uri r1 = r4.getData()
        L3b:
            return r1
    }
}
