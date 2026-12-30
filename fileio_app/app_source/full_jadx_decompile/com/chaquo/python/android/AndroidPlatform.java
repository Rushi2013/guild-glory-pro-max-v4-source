package com.chaquo.python.android;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class AndroidPlatform extends com.chaquo.python.Python.Platform {
    public static java.lang.String ABI;
    private static final java.lang.String[] OBSOLETE_CACHE = null;
    private static final java.lang.String[] OBSOLETE_FILES = null;
    private android.content.res.AssetManager am;
    private org.json.JSONObject buildJson;
    public android.app.Application mContext;
    private android.content.SharedPreferences sp;

    static {
            java.lang.String r8 = "stdlib-common.zip"
            java.lang.String r9 = "ticket.txt"
            java.lang.String r0 = "app.zip"
            java.lang.String r1 = "requirements.zip"
            java.lang.String r2 = "chaquopy.mp3"
            java.lang.String r3 = "stdlib.mp3"
            java.lang.String r4 = "chaquopy.zip"
            java.lang.String r5 = "lib-dynload"
            java.lang.String r6 = "stdlib.zip"
            java.lang.String r7 = "bootstrap.zip"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9}
            com.chaquo.python.android.AndroidPlatform.OBSOLETE_FILES = r0
            java.lang.String r0 = "AssetFinder"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            com.chaquo.python.android.AndroidPlatform.OBSOLETE_CACHE = r0
            return
    }

    public AndroidPlatform(android.content.Context r7) {
            r6 = this;
            r6.<init>()
            android.content.Context r7 = r7.getApplicationContext()
            android.app.Application r7 = (android.app.Application) r7
            r6.mContext = r7
            java.lang.String r0 = "chaquopy"
            r1 = 0
            android.content.SharedPreferences r7 = r7.getSharedPreferences(r0, r1)
            r6.sp = r7
            android.app.Application r7 = r6.mContext
            android.content.res.AssetManager r7 = r7.getAssets()
            r6.am = r7
            java.lang.String r7 = "chaquopy/build.json"
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L7f java.io.IOException -> L81
            android.content.res.AssetManager r2 = r6.am     // Catch: org.json.JSONException -> L7f java.io.IOException -> L81
            java.io.InputStream r7 = r2.open(r7)     // Catch: org.json.JSONException -> L7f java.io.IOException -> L81
            java.lang.String r7 = r6.streamToString(r7)     // Catch: org.json.JSONException -> L7f java.io.IOException -> L81
            r0.<init>(r7)     // Catch: org.json.JSONException -> L7f java.io.IOException -> L81
            r6.buildJson = r0     // Catch: org.json.JSONException -> L7f java.io.IOException -> L81
            r6.loadNativeLibs()     // Catch: org.json.JSONException -> L7f java.io.IOException -> L81
            java.lang.String[] r7 = android.os.Build.SUPPORTED_ABIS
            int r0 = r7.length
        L35:
            if (r1 >= r0) goto L5b
            r2 = r7[r1]
            android.content.res.AssetManager r3 = r6.am     // Catch: java.io.IOException -> L58
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L58
            r4.<init>()     // Catch: java.io.IOException -> L58
            java.lang.String r5 = "chaquopy/"
            r4.append(r5)     // Catch: java.io.IOException -> L58
            java.lang.String r5 = "stdlib"
            java.lang.String r5 = com.chaquo.python.internal.Common.assetZip(r5, r2)     // Catch: java.io.IOException -> L58
            r4.append(r5)     // Catch: java.io.IOException -> L58
            java.lang.String r4 = r4.toString()     // Catch: java.io.IOException -> L58
            r3.open(r4)     // Catch: java.io.IOException -> L58
            com.chaquo.python.android.AndroidPlatform.ABI = r2     // Catch: java.io.IOException -> L58
            goto L5b
        L58:
            int r1 = r1 + 1
            goto L35
        L5b:
            java.lang.String r7 = com.chaquo.python.android.AndroidPlatform.ABI
            if (r7 == 0) goto L60
            return
        L60:
            java.lang.RuntimeException r7 = new java.lang.RuntimeException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "None of this device's ABIs "
            r0.<init>(r1)
            java.lang.String[] r1 = android.os.Build.SUPPORTED_ABIS
            java.lang.String r1 = java.util.Arrays.toString(r1)
            r0.append(r1)
            java.lang.String r1 = " are supported by this app."
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r7.<init>(r0)
            throw r7
        L7f:
            r7 = move-exception
            goto L82
        L81:
            r7 = move-exception
        L82:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r7)
            throw r0
    }

    private void cleanExtractedDir(java.lang.String r9, org.json.JSONObject r10) {
            r8 = this;
            java.io.File r0 = new java.io.File
            android.app.Application r1 = r8.mContext
            java.io.File r1 = r1.getFilesDir()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "chaquopy/"
            r2.<init>(r3)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            r0.<init>(r1, r2)
            java.lang.String[] r1 = r0.list()
            int r2 = r1.length
            r3 = 0
        L1f:
            if (r3 >= r2) goto L64
            r4 = r1[r3]
            java.io.File r5 = new java.io.File
            r5.<init>(r0, r4)
            boolean r6 = r5.isDirectory()
            java.lang.String r7 = "/"
            if (r6 == 0) goto L46
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r9)
            r5.append(r7)
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r8.cleanExtractedDir(r4, r10)
            goto L61
        L46:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r9)
            r6.append(r7)
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            boolean r4 = r10.has(r4)
            if (r4 != 0) goto L61
            r5.delete()
        L61:
            int r3 = r3 + 1
            goto L1f
        L64:
            return
    }

    private void deleteObsolete(java.io.File r7, java.lang.String[] r8) {
            r6 = this;
            int r0 = r8.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L27
            r2 = r8[r1]
            java.lang.String r3 = "<abi>"
            java.lang.String r4 = com.chaquo.python.android.AndroidPlatform.ABI
            java.lang.String r2 = r2.replace(r3, r4)
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "chaquopy/"
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            r3.<init>(r7, r2)
            r6.deleteRecursive(r3)
            int r1 = r1 + 1
            goto L2
        L27:
            return
    }

    private void deleteRecursive(java.io.File r5) {
            r4 = this;
            java.io.File[] r0 = r5.listFiles()
            if (r0 == 0) goto L12
            int r1 = r0.length
            r2 = 0
        L8:
            if (r2 >= r1) goto L12
            r3 = r0[r2]
            r4.deleteRecursive(r3)
            int r2 = r2 + 1
            goto L8
        L12:
            r5.delete()
            return
    }

    private void extractAsset(org.json.JSONObject r8, android.content.SharedPreferences.Editor r9, java.lang.String r10) {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "chaquopy/"
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.io.File r1 = new java.io.File
            android.app.Application r2 = r7.mContext
            java.io.File r2 = r2.getFilesDir()
            r1.<init>(r2, r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "asset."
            r2.<init>(r3)
            r2.append(r10)
            java.lang.String r2 = r2.toString()
            java.lang.String r8 = r8.getString(r10)
            boolean r10 = r1.exists()
            if (r10 == 0) goto L40
            android.content.SharedPreferences r10 = r7.sp
            java.lang.String r3 = ""
            java.lang.String r10 = r10.getString(r2, r3)
            boolean r10 = r10.equals(r8)
            if (r10 == 0) goto L40
            return
        L40:
            r1.delete()
            java.io.File r10 = r1.getParentFile()
            boolean r3 = r10.exists()
            java.lang.String r4 = "Failed to create "
            if (r3 != 0) goto L6b
            r10.mkdirs()
            boolean r3 = r10.isDirectory()
            if (r3 == 0) goto L59
            goto L6b
        L59:
            java.io.IOException r8 = new java.io.IOException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r4)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L6b:
            android.content.res.AssetManager r3 = r7.am
            java.io.InputStream r0 = r3.open(r0)
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r1.getName()
            r5.append(r6)
            java.lang.String r6 = ".tmp"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r3.<init>(r10, r5)
            r3.delete()
            java.io.FileOutputStream r10 = new java.io.FileOutputStream
            r10.<init>(r3)
            r7.transferStream(r0, r10)     // Catch: java.lang.Throwable -> Lb5
            r10.close()
            boolean r10 = r3.renameTo(r1)
            if (r10 == 0) goto La3
            r9.putString(r2, r8)
            return
        La3:
            java.io.IOException r8 = new java.io.IOException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r4)
            r9.append(r1)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        Lb5:
            r8 = move-exception
            r10.close()
            throw r8
    }

    private void extractAssets(java.util.List<java.lang.String> r11) {
            r10 = this;
            org.json.JSONObject r0 = r10.buildJson
            java.lang.String r1 = "assets"
            org.json.JSONObject r0 = r0.getJSONObject(r1)
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>(r11)
            java.util.HashSet r2 = new java.util.HashSet
            r2.<init>()
            android.content.SharedPreferences r3 = r10.sp
            android.content.SharedPreferences$Editor r3 = r3.edit()
            java.util.Iterator r4 = r0.keys()
        L1c:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L74
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            java.util.Iterator r6 = r11.iterator()
        L2c:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L1c
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            boolean r8 = r5.equals(r7)
            java.lang.String r9 = "/"
            if (r8 != 0) goto L55
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r7)
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            boolean r8 = r5.startsWith(r8)
            if (r8 == 0) goto L2c
        L55:
            r10.extractAsset(r0, r3, r5)
            r1.remove(r7)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r7)
            r6.append(r9)
            java.lang.String r6 = r6.toString()
            boolean r5 = r5.startsWith(r6)
            if (r5 == 0) goto L1c
            r2.add(r7)
            goto L1c
        L74:
            boolean r11 = r1.isEmpty()
            if (r11 == 0) goto L92
            java.util.Iterator r11 = r2.iterator()
        L7e:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L8e
            java.lang.Object r1 = r11.next()
            java.lang.String r1 = (java.lang.String) r1
            r10.cleanExtractedDir(r1, r0)
            goto L7e
        L8e:
            r3.apply()
            return
        L92:
            java.lang.RuntimeException r11 = new java.lang.RuntimeException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to find assets: "
            r0.<init>(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
    }

    private void loadNativeLibs() {
            r5 = this;
            java.lang.String r0 = "chaquopy"
            java.lang.String r1 = "python"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            java.util.List r0 = java.util.Arrays.asList(r0)
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L50
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "crypto_"
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            java.lang.System.loadLibrary(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "ssl_"
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r3 = r3.toString()
            java.lang.System.loadLibrary(r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "sqlite3_"
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.System.loadLibrary(r2)
            goto L10
        L50:
            org.json.JSONObject r0 = r5.buildJson
            java.lang.String r2 = "python_version"
            java.lang.String r0 = r0.getString(r2)
            java.lang.String r2 = "\\."
            java.lang.String[] r2 = r0.split(r2)
            r3 = 0
            r2 = r2[r3]
            java.lang.String r0 = r1.concat(r0)
            java.lang.System.loadLibrary(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.System.loadLibrary(r0)
            java.lang.String r0 = "chaquopy_java"
            java.lang.System.loadLibrary(r0)
            return
    }

    private java.lang.String streamToString(java.io.InputStream r3) {
            r2 = this;
            java.io.BufferedReader r0 = new java.io.BufferedReader
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            r1.<init>(r3)
            r0.<init>(r1)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
        Lf:
            java.lang.String r1 = r0.readLine()
            if (r1 == 0) goto L1e
            r3.append(r1)
            java.lang.String r1 = "\n"
            r3.append(r1)
            goto Lf
        L1e:
            java.lang.String r3 = r3.toString()
            return r3
    }

    private void transferStream(java.io.InputStream r4, java.io.OutputStream r5) {
            r3 = this;
            r0 = 1048576(0x100000, float:1.469368E-39)
            byte[] r0 = new byte[r0]
            int r1 = r4.read(r0)
        L8:
            r2 = -1
            if (r1 == r2) goto L14
            r2 = 0
            r5.write(r0, r2, r1)
            int r1 = r4.read(r0)
            goto L8
        L14:
            return
    }

    public android.app.Application getApplication() {
            r1 = this;
            android.app.Application r0 = r1.mContext
            return r0
    }

    @Override // com.chaquo.python.Python.Platform
    public java.lang.String getPath() {
            r6 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.app.Application r1 = r6.mContext
            java.io.File r1 = r1.getFilesDir()
            r0.append(r1)
            java.lang.String r1 = "/chaquopy"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.util.ArrayList r1 = new java.util.ArrayList
            java.lang.String r2 = "stdlib"
            java.lang.String r3 = "common"
            java.lang.String r2 = com.chaquo.python.internal.Common.assetZip(r2, r3)
            java.lang.String r3 = "bootstrap"
            java.lang.String r3 = com.chaquo.python.internal.Common.assetZip(r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "bootstrap-native/"
            r4.<init>(r5)
            java.lang.String r5 = com.chaquo.python.android.AndroidPlatform.ABI
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r4}
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.<init>(r2)
            java.lang.String r2 = ""
            r3 = 0
        L45:
            int r4 = r1.size()
            if (r3 >= r4) goto L84
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            r4.append(r0)
            java.lang.String r2 = "/"
            r4.append(r2)
            java.lang.Object r2 = r1.get(r3)
            java.lang.String r2 = (java.lang.String) r2
            r4.append(r2)
            java.lang.String r2 = r4.toString()
            int r4 = r1.size()
            int r4 = r4 + (-1)
            if (r3 >= r4) goto L81
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            java.lang.String r2 = ":"
            r4.append(r2)
            java.lang.String r2 = r4.toString()
        L81:
            int r3 = r3 + 1
            goto L45
        L84:
            java.lang.String r0 = "cacert.pem"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            java.util.Collections.addAll(r1, r0)
            android.app.Application r0 = r6.mContext     // Catch: org.json.JSONException -> La7 java.io.IOException -> La9
            java.io.File r0 = r0.getFilesDir()     // Catch: org.json.JSONException -> La7 java.io.IOException -> La9
            java.lang.String[] r3 = com.chaquo.python.android.AndroidPlatform.OBSOLETE_FILES     // Catch: org.json.JSONException -> La7 java.io.IOException -> La9
            r6.deleteObsolete(r0, r3)     // Catch: org.json.JSONException -> La7 java.io.IOException -> La9
            android.app.Application r0 = r6.mContext     // Catch: org.json.JSONException -> La7 java.io.IOException -> La9
            java.io.File r0 = r0.getCacheDir()     // Catch: org.json.JSONException -> La7 java.io.IOException -> La9
            java.lang.String[] r3 = com.chaquo.python.android.AndroidPlatform.OBSOLETE_CACHE     // Catch: org.json.JSONException -> La7 java.io.IOException -> La9
            r6.deleteObsolete(r0, r3)     // Catch: org.json.JSONException -> La7 java.io.IOException -> La9
            r6.extractAssets(r1)     // Catch: org.json.JSONException -> La7 java.io.IOException -> La9
            return r2
        La7:
            r0 = move-exception
            goto Laa
        La9:
            r0 = move-exception
        Laa:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }

    @Override // com.chaquo.python.Python.Platform
    public void onStart(com.chaquo.python.Python r4) {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "stdlib-"
            r0.<init>(r1)
            java.lang.String r1 = com.chaquo.python.android.AndroidPlatform.ABI
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "app"
            java.lang.String r2 = "requirements"
            java.lang.String[] r0 = new java.lang.String[]{r1, r2, r0}
            java.lang.String r1 = "java.android"
            com.chaquo.python.PyObject r4 = r4.getModule(r1)
            android.app.Application r1 = r3.mContext
            org.json.JSONObject r2 = r3.buildJson
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r2, r0}
            java.lang.String r1 = "initialize"
            r4.callAttr(r1, r0)
            return
    }

    public native void redirectStdioToLogcat();
}
