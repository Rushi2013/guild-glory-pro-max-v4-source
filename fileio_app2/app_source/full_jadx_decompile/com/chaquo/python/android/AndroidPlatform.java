package com.chaquo.python.android;
/* loaded from: /home/user/fileio_app2/apk_extracted/classes2.dex */
public class AndroidPlatform extends com.chaquo.python.Python.Platform {
    public static java.lang.String ABI;
    private static final java.lang.String[] OBSOLETE_CACHE = null;
    private static final java.lang.String[] OBSOLETE_FILES = null;
    private android.content.res.AssetManager am;
    private org.json.JSONObject buildJson;
    public android.app.Application mContext;
    private android.content.SharedPreferences sp;

    static {
            r0 = 10
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.String r1 = "app.zip"
            r2 = 0
            r0[r2] = r1
            java.lang.String r1 = "requirements.zip"
            r3 = 1
            r0[r3] = r1
            r1 = 2
            java.lang.String r4 = "chaquopy.mp3"
            r0[r1] = r4
            r1 = 3
            java.lang.String r4 = "stdlib.mp3"
            r0[r1] = r4
            r1 = 4
            java.lang.String r4 = "chaquopy.zip"
            r0[r1] = r4
            r1 = 5
            java.lang.String r4 = "lib-dynload"
            r0[r1] = r4
            r1 = 6
            java.lang.String r4 = "stdlib.zip"
            r0[r1] = r4
            r1 = 7
            java.lang.String r4 = "bootstrap.zip"
            r0[r1] = r4
            r1 = 8
            java.lang.String r4 = "stdlib-common.zip"
            r0[r1] = r4
            r1 = 9
            java.lang.String r4 = "ticket.txt"
            r0[r1] = r4
            com.chaquo.python.android.AndroidPlatform.OBSOLETE_FILES = r0
            java.lang.String[] r0 = new java.lang.String[r3]
            java.lang.String r1 = "AssetFinder"
            r0[r2] = r1
            com.chaquo.python.android.AndroidPlatform.OBSOLETE_CACHE = r0
            return
    }

    public AndroidPlatform(android.content.Context r6) {
            r5 = this;
            r5.<init>()
            android.content.Context r6 = r6.getApplicationContext()
            android.app.Application r6 = (android.app.Application) r6
            r5.mContext = r6
            java.lang.String r0 = "chaquopy"
            r1 = 0
            android.content.SharedPreferences r6 = r6.getSharedPreferences(r0, r1)
            r5.sp = r6
            android.app.Application r6 = r5.mContext
            android.content.res.AssetManager r6 = r6.getAssets()
            r5.am = r6
            java.lang.String r6 = "chaquopy/build.json"
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: org.json.JSONException -> L8c java.io.IOException -> L8e
            android.content.res.AssetManager r1 = r5.am     // Catch: org.json.JSONException -> L8c java.io.IOException -> L8e
            java.io.InputStream r6 = r1.open(r6)     // Catch: org.json.JSONException -> L8c java.io.IOException -> L8e
            java.lang.String r6 = r5.streamToString(r6)     // Catch: org.json.JSONException -> L8c java.io.IOException -> L8e
            r0.<init>(r6)     // Catch: org.json.JSONException -> L8c java.io.IOException -> L8e
            r5.buildJson = r0     // Catch: org.json.JSONException -> L8c java.io.IOException -> L8e
            r5.loadNativeLibs()     // Catch: org.json.JSONException -> L8c java.io.IOException -> L8e
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.lang.String[] r0 = android.os.Build.SUPPORTED_ABIS
            java.util.Collections.addAll(r6, r0)
            java.util.Iterator r0 = r6.iterator()
        L40:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L6c
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            android.content.res.AssetManager r2 = r5.am     // Catch: java.io.IOException -> L40
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.io.IOException -> L40
            r3.<init>()     // Catch: java.io.IOException -> L40
            java.lang.String r4 = "chaquopy/"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.io.IOException -> L40
            java.lang.String r4 = "stdlib"
            java.lang.String r4 = com.chaquo.python.internal.Common.assetZip(r4, r1)     // Catch: java.io.IOException -> L40
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.io.IOException -> L40
            java.lang.String r3 = r3.toString()     // Catch: java.io.IOException -> L40
            r2.open(r3)     // Catch: java.io.IOException -> L40
            com.chaquo.python.android.AndroidPlatform.ABI = r1     // Catch: java.io.IOException -> L40
        L6c:
            java.lang.String r0 = com.chaquo.python.android.AndroidPlatform.ABI
            if (r0 == 0) goto L71
            return
        L71:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "None of this device's ABIs "
            r1.<init>(r2)
            java.lang.StringBuilder r6 = r1.append(r6)
            java.lang.String r1 = " are supported by this app."
            java.lang.StringBuilder r6 = r6.append(r1)
            java.lang.String r6 = r6.toString()
            r0.<init>(r6)
            throw r0
        L8c:
            r6 = move-exception
            goto L8f
        L8e:
            r6 = move-exception
        L8f:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            r0.<init>(r6)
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
            java.lang.StringBuilder r2 = r2.append(r9)
            java.lang.String r2 = r2.toString()
            r0.<init>(r1, r2)
            java.lang.String[] r1 = r0.list()
            int r2 = r1.length
            r3 = 0
        L20:
            if (r3 >= r2) goto L6b
            r4 = r1[r3]
            java.io.File r5 = new java.io.File
            r5.<init>(r0, r4)
            boolean r6 = r5.isDirectory()
            java.lang.String r7 = "/"
            if (r6 == 0) goto L4a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.StringBuilder r5 = r5.append(r9)
            java.lang.StringBuilder r5 = r5.append(r7)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            r8.cleanExtractedDir(r4, r10)
            goto L68
        L4a:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r6 = r6.append(r9)
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r4 = r6.append(r4)
            java.lang.String r4 = r4.toString()
            boolean r4 = r10.has(r4)
            if (r4 != 0) goto L68
            r5.delete()
        L68:
            int r3 = r3 + 1
            goto L20
        L6b:
            return
    }

    private void deleteObsolete(java.io.File r7, java.lang.String[] r8) {
            r6 = this;
            int r0 = r8.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L28
            r2 = r8[r1]
            java.lang.String r3 = "<abi>"
            java.lang.String r4 = com.chaquo.python.android.AndroidPlatform.ABI
            java.lang.String r2 = r2.replace(r3, r4)
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "chaquopy/"
            r4.<init>(r5)
            java.lang.StringBuilder r2 = r4.append(r2)
            java.lang.String r2 = r2.toString()
            r3.<init>(r7, r2)
            r6.deleteRecursive(r3)
            int r1 = r1 + 1
            goto L2
        L28:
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

    private void extractAsset(org.json.JSONObject r8, android.content.SharedPreferences.Editor r9, java.lang.String r10) throws java.io.IOException, org.json.JSONException {
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "chaquopy/"
            r0.<init>(r1)
            java.lang.StringBuilder r0 = r0.append(r10)
            java.lang.String r0 = r0.toString()
            java.io.File r1 = new java.io.File
            android.app.Application r2 = r7.mContext
            java.io.File r2 = r2.getFilesDir()
            r1.<init>(r2, r0)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "asset."
            r2.<init>(r3)
            java.lang.StringBuilder r2 = r2.append(r10)
            java.lang.String r2 = r2.toString()
            java.lang.String r8 = r8.getString(r10)
            boolean r10 = r1.exists()
            if (r10 == 0) goto L42
            android.content.SharedPreferences r10 = r7.sp
            java.lang.String r3 = ""
            java.lang.String r10 = r10.getString(r2, r3)
            boolean r10 = r10.equals(r8)
            if (r10 == 0) goto L42
            return
        L42:
            r1.delete()
            java.io.File r10 = r1.getParentFile()
            boolean r3 = r10.exists()
            java.lang.String r4 = "Failed to create "
            if (r3 != 0) goto L6e
            r10.mkdirs()
            boolean r3 = r10.isDirectory()
            if (r3 == 0) goto L5b
            goto L6e
        L5b:
            java.io.IOException r8 = new java.io.IOException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r4)
            java.lang.StringBuilder r9 = r9.append(r10)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        L6e:
            android.content.res.AssetManager r3 = r7.am
            java.io.InputStream r0 = r3.open(r0)
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = r1.getName()
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r6 = ".tmp"
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            r3.<init>(r10, r5)
            r3.delete()
            java.io.FileOutputStream r10 = new java.io.FileOutputStream
            r10.<init>(r3)
            r7.transferStream(r0, r10)     // Catch: java.lang.Throwable -> Lbb
            r10.close()
            boolean r10 = r3.renameTo(r1)
            if (r10 == 0) goto La8
            r9.putString(r2, r8)
            return
        La8:
            java.io.IOException r8 = new java.io.IOException
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r4)
            java.lang.StringBuilder r9 = r9.append(r1)
            java.lang.String r9 = r9.toString()
            r8.<init>(r9)
            throw r8
        Lbb:
            r8 = move-exception
            r10.close()
            throw r8
    }

    private void extractAssets(java.util.List<java.lang.String> r11) throws java.io.IOException, org.json.JSONException {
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
            if (r5 == 0) goto L78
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
            if (r8 != 0) goto L57
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.StringBuilder r8 = r8.append(r7)
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.String r8 = r8.toString()
            boolean r8 = r5.startsWith(r8)
            if (r8 == 0) goto L2c
        L57:
            r10.extractAsset(r0, r3, r5)
            r1.remove(r7)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r6 = r6.append(r7)
            java.lang.StringBuilder r6 = r6.append(r9)
            java.lang.String r6 = r6.toString()
            boolean r5 = r5.startsWith(r6)
            if (r5 == 0) goto L1c
            r2.add(r7)
            goto L1c
        L78:
            boolean r11 = r1.isEmpty()
            if (r11 == 0) goto L96
            java.util.Iterator r11 = r2.iterator()
        L82:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L92
            java.lang.Object r1 = r11.next()
            java.lang.String r1 = (java.lang.String) r1
            r10.cleanExtractedDir(r1, r0)
            goto L82
        L92:
            r3.apply()
            return
        L96:
            java.lang.RuntimeException r11 = new java.lang.RuntimeException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to find assets: "
            r0.<init>(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r11.<init>(r0)
            throw r11
    }

    private void loadNativeLibs() throws org.json.JSONException {
            r3 = this;
            java.lang.String r0 = "crypto_chaquopy"
            java.lang.System.loadLibrary(r0)
            java.lang.String r0 = "ssl_chaquopy"
            java.lang.System.loadLibrary(r0)
            java.lang.String r0 = "sqlite3_chaquopy"
            java.lang.System.loadLibrary(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "python"
            r0.<init>(r1)
            org.json.JSONObject r1 = r3.buildJson
            java.lang.String r2 = "python_version"
            java.lang.String r1 = r1.getString(r2)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.System.loadLibrary(r0)
            java.lang.String r0 = "chaquopy_java"
            java.lang.System.loadLibrary(r0)
            return
    }

    private java.lang.String streamToString(java.io.InputStream r3) throws java.io.IOException {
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

    private void transferStream(java.io.InputStream r4, java.io.OutputStream r5) throws java.io.IOException {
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
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            android.app.Application r1 = r7.mContext
            java.io.File r1 = r1.getFilesDir()
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = "/chaquopy"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 3
            java.lang.String[] r2 = new java.lang.String[r2]
            java.lang.String r3 = "stdlib"
            java.lang.String r4 = "common"
            java.lang.String r3 = com.chaquo.python.internal.Common.assetZip(r3, r4)
            r4 = 0
            r2[r4] = r3
            java.lang.String r3 = "bootstrap"
            java.lang.String r3 = com.chaquo.python.internal.Common.assetZip(r3)
            r5 = 1
            r2[r5] = r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "bootstrap-native/"
            r3.<init>(r6)
            java.lang.String r6 = com.chaquo.python.android.AndroidPlatform.ABI
            java.lang.StringBuilder r3 = r3.append(r6)
            java.lang.String r3 = r3.toString()
            r6 = 2
            r2[r6] = r3
            java.util.List r2 = java.util.Arrays.asList(r2)
            r1.<init>(r2)
            java.lang.String r2 = ""
            r3 = r4
        L50:
            int r6 = r1.size()
            if (r3 >= r6) goto L94
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r2 = r6.append(r2)
            java.lang.StringBuilder r2 = r2.append(r0)
            java.lang.String r6 = "/"
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.Object r6 = r1.get(r3)
            java.lang.String r6 = (java.lang.String) r6
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.String r2 = r2.toString()
            int r6 = r1.size()
            int r6 = r6 - r5
            if (r3 >= r6) goto L91
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.StringBuilder r2 = r6.append(r2)
            java.lang.String r6 = ":"
            java.lang.StringBuilder r2 = r2.append(r6)
            java.lang.String r2 = r2.toString()
        L91:
            int r3 = r3 + 1
            goto L50
        L94:
            java.lang.String[] r0 = new java.lang.String[r5]
            java.lang.String r3 = "cacert.pem"
            r0[r4] = r3
            java.util.Collections.addAll(r1, r0)
            android.app.Application r0 = r7.mContext     // Catch: org.json.JSONException -> Lb7 java.io.IOException -> Lb9
            java.io.File r0 = r0.getFilesDir()     // Catch: org.json.JSONException -> Lb7 java.io.IOException -> Lb9
            java.lang.String[] r3 = com.chaquo.python.android.AndroidPlatform.OBSOLETE_FILES     // Catch: org.json.JSONException -> Lb7 java.io.IOException -> Lb9
            r7.deleteObsolete(r0, r3)     // Catch: org.json.JSONException -> Lb7 java.io.IOException -> Lb9
            android.app.Application r0 = r7.mContext     // Catch: org.json.JSONException -> Lb7 java.io.IOException -> Lb9
            java.io.File r0 = r0.getCacheDir()     // Catch: org.json.JSONException -> Lb7 java.io.IOException -> Lb9
            java.lang.String[] r3 = com.chaquo.python.android.AndroidPlatform.OBSOLETE_CACHE     // Catch: org.json.JSONException -> Lb7 java.io.IOException -> Lb9
            r7.deleteObsolete(r0, r3)     // Catch: org.json.JSONException -> Lb7 java.io.IOException -> Lb9
            r7.extractAssets(r1)     // Catch: org.json.JSONException -> Lb7 java.io.IOException -> Lb9
            return r2
        Lb7:
            r0 = move-exception
            goto Lba
        Lb9:
            r0 = move-exception
        Lba:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
    }

    @Override // com.chaquo.python.Python.Platform
    public void onStart(com.chaquo.python.Python r4) {
            r3 = this;
            r0 = 3
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = "app"
            r0[r1] = r2
            r1 = 1
            java.lang.String r2 = "requirements"
            r0[r1] = r2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "stdlib-"
            r1.<init>(r2)
            java.lang.String r2 = com.chaquo.python.android.AndroidPlatform.ABI
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 2
            r0[r2] = r1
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
