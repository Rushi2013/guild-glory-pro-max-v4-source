package W0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final j.o f3028a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final A0.v f3029b = null;

    static {
            j.o r0 = new j.o
            r1 = 2
            r0.<init>(r1)
            W0.b.f3028a = r0
            A0.v r0 = new A0.v
            r1 = 2
            r0.<init>(r1)
            W0.b.f3029b = r0
            return
    }

    public static L.m a(android.content.Context r5, java.util.List r6) {
            java.lang.String r0 = "FontProvider.getFontFamilyResult"
            Y.d.M(r0)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L3b
            r0.<init>()     // Catch: java.lang.Throwable -> L3b
            r1 = 0
        Lb:
            int r2 = r6.size()     // Catch: java.lang.Throwable -> L3b
            if (r1 >= r2) goto L3d
            java.lang.Object r2 = r6.get(r1)     // Catch: java.lang.Throwable -> L3b
            W0.c r2 = (W0.c) r2     // Catch: java.lang.Throwable -> L3b
            android.content.pm.PackageManager r3 = r5.getPackageManager()     // Catch: java.lang.Throwable -> L3b
            android.content.res.Resources r4 = r5.getResources()     // Catch: java.lang.Throwable -> L3b
            android.content.pm.ProviderInfo r3 = b(r3, r2, r4)     // Catch: java.lang.Throwable -> L3b
            if (r3 != 0) goto L2f
            L.m r5 = new L.m     // Catch: java.lang.Throwable -> L3b
            r6 = 1
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L3b
            android.os.Trace.endSection()
            return r5
        L2f:
            java.lang.String r3 = r3.authority     // Catch: java.lang.Throwable -> L3b
            W0.d[] r2 = c(r5, r2, r3)     // Catch: java.lang.Throwable -> L3b
            r0.add(r2)     // Catch: java.lang.Throwable -> L3b
            int r1 = r1 + 1
            goto Lb
        L3b:
            r5 = move-exception
            goto L46
        L3d:
            L.m r5 = new L.m     // Catch: java.lang.Throwable -> L3b
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L3b
            android.os.Trace.endSection()
            return r5
        L46:
            android.os.Trace.endSection()
            throw r5
    }

    public static android.content.pm.ProviderInfo b(android.content.pm.PackageManager r9, W0.c r10, android.content.res.Resources r11) {
            j.o r0 = W0.b.f3028a
            java.lang.String r1 = "Found content provider "
            java.lang.String r2 = "No package found for authority: "
            java.lang.String r3 = "FontProvider.getProvider"
            Y.d.M(r3)
            java.util.List r3 = r10.f3033d     // Catch: java.lang.Throwable -> La8
            java.lang.String r4 = r10.f3030a
            java.lang.String r10 = r10.f3031b
            r5 = 0
            if (r3 == 0) goto L15
            goto L19
        L15:
            java.util.List r3 = i0.c.E(r11, r5)     // Catch: java.lang.Throwable -> La8
        L19:
            W0.a r11 = new W0.a     // Catch: java.lang.Throwable -> La8
            r11.<init>()     // Catch: java.lang.Throwable -> La8
            r11.f3025a = r4     // Catch: java.lang.Throwable -> La8
            r11.f3026b = r10     // Catch: java.lang.Throwable -> La8
            r11.f3027c = r3     // Catch: java.lang.Throwable -> La8
            java.lang.Object r6 = r0.a(r11)     // Catch: java.lang.Throwable -> La8
            android.content.pm.ProviderInfo r6 = (android.content.pm.ProviderInfo) r6     // Catch: java.lang.Throwable -> La8
            if (r6 == 0) goto L30
            android.os.Trace.endSection()
            return r6
        L30:
            android.content.pm.ProviderInfo r6 = r9.resolveContentProvider(r4, r5)     // Catch: java.lang.Throwable -> La8
            if (r6 == 0) goto Lc9
            java.lang.String r2 = r6.packageName     // Catch: java.lang.Throwable -> La8
            boolean r2 = r2.equals(r10)     // Catch: java.lang.Throwable -> La8
            if (r2 == 0) goto Laf
            java.lang.String r10 = r6.packageName     // Catch: java.lang.Throwable -> La8
            r1 = 64
            android.content.pm.PackageInfo r9 = r9.getPackageInfo(r10, r1)     // Catch: java.lang.Throwable -> La8
            android.content.pm.Signature[] r9 = r9.signatures     // Catch: java.lang.Throwable -> La8
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> La8
            r10.<init>()     // Catch: java.lang.Throwable -> La8
            int r1 = r9.length     // Catch: java.lang.Throwable -> La8
            r2 = r5
        L4f:
            if (r2 >= r1) goto L5d
            r4 = r9[r2]     // Catch: java.lang.Throwable -> La8
            byte[] r4 = r4.toByteArray()     // Catch: java.lang.Throwable -> La8
            r10.add(r4)     // Catch: java.lang.Throwable -> La8
            int r2 = r2 + 1
            goto L4f
        L5d:
            A0.v r9 = W0.b.f3029b
            java.util.Collections.sort(r10, r9)     // Catch: java.lang.Throwable -> La8
            r1 = r5
        L63:
            int r2 = r3.size()     // Catch: java.lang.Throwable -> La8
            if (r1 >= r2) goto Laa
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> La8
            java.lang.Object r4 = r3.get(r1)     // Catch: java.lang.Throwable -> La8
            java.util.Collection r4 = (java.util.Collection) r4     // Catch: java.lang.Throwable -> La8
            r2.<init>(r4)     // Catch: java.lang.Throwable -> La8
            java.util.Collections.sort(r2, r9)     // Catch: java.lang.Throwable -> La8
            int r4 = r10.size()     // Catch: java.lang.Throwable -> La8
            int r7 = r2.size()     // Catch: java.lang.Throwable -> La8
            if (r4 == r7) goto L82
            goto L9b
        L82:
            r4 = r5
        L83:
            int r7 = r10.size()     // Catch: java.lang.Throwable -> La8
            if (r4 >= r7) goto La1
            java.lang.Object r7 = r10.get(r4)     // Catch: java.lang.Throwable -> La8
            byte[] r7 = (byte[]) r7     // Catch: java.lang.Throwable -> La8
            java.lang.Object r8 = r2.get(r4)     // Catch: java.lang.Throwable -> La8
            byte[] r8 = (byte[]) r8     // Catch: java.lang.Throwable -> La8
            boolean r7 = java.util.Arrays.equals(r7, r8)     // Catch: java.lang.Throwable -> La8
            if (r7 != 0) goto L9e
        L9b:
            int r1 = r1 + 1
            goto L63
        L9e:
            int r4 = r4 + 1
            goto L83
        La1:
            r0.b(r11, r6)     // Catch: java.lang.Throwable -> La8
            android.os.Trace.endSection()
            return r6
        La8:
            r9 = move-exception
            goto Ldb
        Laa:
            android.os.Trace.endSection()
            r9 = 0
            return r9
        Laf:
            android.content.pm.PackageManager$NameNotFoundException r9 = new android.content.pm.PackageManager$NameNotFoundException     // Catch: java.lang.Throwable -> La8
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La8
            r11.<init>(r1)     // Catch: java.lang.Throwable -> La8
            r11.append(r4)     // Catch: java.lang.Throwable -> La8
            java.lang.String r0 = ", but package was not "
            r11.append(r0)     // Catch: java.lang.Throwable -> La8
            r11.append(r10)     // Catch: java.lang.Throwable -> La8
            java.lang.String r10 = r11.toString()     // Catch: java.lang.Throwable -> La8
            r9.<init>(r10)     // Catch: java.lang.Throwable -> La8
            throw r9     // Catch: java.lang.Throwable -> La8
        Lc9:
            android.content.pm.PackageManager$NameNotFoundException r9 = new android.content.pm.PackageManager$NameNotFoundException     // Catch: java.lang.Throwable -> La8
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> La8
            r10.<init>(r2)     // Catch: java.lang.Throwable -> La8
            r10.append(r4)     // Catch: java.lang.Throwable -> La8
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> La8
            r9.<init>(r10)     // Catch: java.lang.Throwable -> La8
            throw r9     // Catch: java.lang.Throwable -> La8
        Ldb:
            android.os.Trace.endSection()
            throw r9
    }

    public static W0.d[] c(android.content.Context r20, W0.c r21, java.lang.String r22) {
            r0 = r22
            java.lang.String r1 = "content"
            java.lang.String r2 = "FontProvider.query"
            Y.d.M(r2)
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L10a
            r2.<init>()     // Catch: java.lang.Throwable -> L10a
            android.net.Uri$Builder r3 = new android.net.Uri$Builder     // Catch: java.lang.Throwable -> L10a
            r3.<init>()     // Catch: java.lang.Throwable -> L10a
            android.net.Uri$Builder r3 = r3.scheme(r1)     // Catch: java.lang.Throwable -> L10a
            android.net.Uri$Builder r3 = r3.authority(r0)     // Catch: java.lang.Throwable -> L10a
            android.net.Uri r3 = r3.build()     // Catch: java.lang.Throwable -> L10a
            android.net.Uri$Builder r4 = new android.net.Uri$Builder     // Catch: java.lang.Throwable -> L10a
            r4.<init>()     // Catch: java.lang.Throwable -> L10a
            android.net.Uri$Builder r1 = r4.scheme(r1)     // Catch: java.lang.Throwable -> L10a
            android.net.Uri$Builder r0 = r1.authority(r0)     // Catch: java.lang.Throwable -> L10a
            java.lang.String r1 = "file"
            android.net.Uri$Builder r0 = r0.appendPath(r1)     // Catch: java.lang.Throwable -> L10a
            android.net.Uri r1 = r0.build()     // Catch: java.lang.Throwable -> L10a
            android.content.ContentResolver r0 = r20.getContentResolver()     // Catch: java.lang.Throwable -> L10a
            android.content.ContentProviderClient r11 = r0.acquireUnstableContentProviderClient(r3)     // Catch: java.lang.Throwable -> L10a
            r12 = 0
            java.lang.String r4 = "_id"
            java.lang.String r5 = "file_id"
            java.lang.String r6 = "font_ttc_index"
            java.lang.String r7 = "font_variation_settings"
            java.lang.String r8 = "font_weight"
            java.lang.String r9 = "font_italic"
            java.lang.String r10 = "result_code"
            java.lang.String[] r6 = new java.lang.String[]{r4, r5, r6, r7, r8, r9, r10}     // Catch: java.lang.Throwable -> Lba
            java.lang.String r0 = "ContentQueryWrapper.query"
            Y.d.M(r0)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r7 = "query = ?"
            r0 = r21
            java.lang.String r0 = r0.f3032c     // Catch: java.lang.Throwable -> L11d
            java.lang.String[] r8 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L11d
            if (r11 != 0) goto L63
            goto L75
        L63:
            r9 = 0
            r10 = 0
            r4 = r11
            r5 = r3
            android.database.Cursor r12 = r4.query(r5, r6, r7, r8, r9, r10)     // Catch: android.os.RemoteException -> L6c java.lang.Throwable -> L11d
            goto L75
        L6c:
            r0 = move-exception
            r4 = r0
            java.lang.String r0 = "FontsProvider"
            java.lang.String r5 = "Unable to query the content provider"
            android.util.Log.w(r0, r5, r4)     // Catch: java.lang.Throwable -> L11d
        L75:
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Lba
            r0 = 0
            if (r12 == 0) goto L104
            int r4 = r12.getCount()     // Catch: java.lang.Throwable -> Lba
            if (r4 <= 0) goto L104
            java.lang.String r2 = "result_code"
            int r2 = r12.getColumnIndex(r2)     // Catch: java.lang.Throwable -> Lba
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lba
            r4.<init>()     // Catch: java.lang.Throwable -> Lba
            java.lang.String r5 = "_id"
            int r5 = r12.getColumnIndex(r5)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r6 = "file_id"
            int r6 = r12.getColumnIndex(r6)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r7 = "font_ttc_index"
            int r7 = r12.getColumnIndex(r7)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r8 = "font_weight"
            int r8 = r12.getColumnIndex(r8)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r9 = "font_italic"
            int r9 = r12.getColumnIndex(r9)     // Catch: java.lang.Throwable -> Lba
        Laa:
            boolean r10 = r12.moveToNext()     // Catch: java.lang.Throwable -> Lba
            if (r10 == 0) goto L103
            r10 = -1
            if (r2 == r10) goto Lbd
            int r13 = r12.getInt(r2)     // Catch: java.lang.Throwable -> Lba
            r19 = r13
            goto Lbf
        Lba:
            r0 = move-exception
            goto L122
        Lbd:
            r19 = r0
        Lbf:
            if (r7 == r10) goto Lc8
            int r13 = r12.getInt(r7)     // Catch: java.lang.Throwable -> Lba
            r16 = r13
            goto Lca
        Lc8:
            r16 = r0
        Lca:
            if (r6 != r10) goto Ld6
            long r13 = r12.getLong(r5)     // Catch: java.lang.Throwable -> Lba
            android.net.Uri r13 = android.content.ContentUris.withAppendedId(r3, r13)     // Catch: java.lang.Throwable -> Lba
        Ld4:
            r15 = r13
            goto Ldf
        Ld6:
            long r13 = r12.getLong(r6)     // Catch: java.lang.Throwable -> Lba
            android.net.Uri r13 = android.content.ContentUris.withAppendedId(r1, r13)     // Catch: java.lang.Throwable -> Lba
            goto Ld4
        Ldf:
            if (r8 == r10) goto Le8
            int r13 = r12.getInt(r8)     // Catch: java.lang.Throwable -> Lba
        Le5:
            r17 = r13
            goto Leb
        Le8:
            r13 = 400(0x190, float:5.6E-43)
            goto Le5
        Leb:
            if (r9 == r10) goto Lf7
            int r10 = r12.getInt(r9)     // Catch: java.lang.Throwable -> Lba
            r13 = 1
            if (r10 != r13) goto Lf7
            r18 = r13
            goto Lf9
        Lf7:
            r18 = r0
        Lf9:
            W0.d r10 = new W0.d     // Catch: java.lang.Throwable -> Lba
            r14 = r10
            r14.<init>(r15, r16, r17, r18, r19)     // Catch: java.lang.Throwable -> Lba
            r4.add(r10)     // Catch: java.lang.Throwable -> Lba
            goto Laa
        L103:
            r2 = r4
        L104:
            if (r12 == 0) goto L10c
            r12.close()     // Catch: java.lang.Throwable -> L10a
            goto L10c
        L10a:
            r0 = move-exception
            goto L12d
        L10c:
            if (r11 == 0) goto L111
            r11.close()     // Catch: java.lang.Throwable -> L10a
        L111:
            W0.d[] r0 = new W0.d[r0]     // Catch: java.lang.Throwable -> L10a
            java.lang.Object[] r0 = r2.toArray(r0)     // Catch: java.lang.Throwable -> L10a
            W0.d[] r0 = (W0.d[]) r0     // Catch: java.lang.Throwable -> L10a
            android.os.Trace.endSection()
            return r0
        L11d:
            r0 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> Lba
            throw r0     // Catch: java.lang.Throwable -> Lba
        L122:
            if (r12 == 0) goto L127
            r12.close()     // Catch: java.lang.Throwable -> L10a
        L127:
            if (r11 == 0) goto L12c
            r11.close()     // Catch: java.lang.Throwable -> L10a
        L12c:
            throw r0     // Catch: java.lang.Throwable -> L10a
        L12d:
            android.os.Trace.endSection()
            throw r0
    }
}
