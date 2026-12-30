.class public final synthetic Lo1/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroid/content/Context;

.field public final synthetic f:Lq1/f;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lq1/f;Lq1/i;LG/c0;LG/c0;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lo1/k;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/k;->e:Landroid/content/Context;

    iput-object p2, p0, Lo1/k;->f:Lq1/f;

    iput-object p3, p0, Lo1/k;->g:Ljava/lang/Object;

    iput-object p4, p0, Lo1/k;->h:Ljava/lang/Object;

    iput-object p5, p0, Lo1/k;->i:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lq1/f;Ljava/io/File;Lc/i;Landroid/content/Context;Lc/i;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lo1/k;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/k;->f:Lq1/f;

    iput-object p2, p0, Lo1/k;->g:Ljava/lang/Object;

    iput-object p3, p0, Lo1/k;->h:Ljava/lang/Object;

    iput-object p4, p0, Lo1/k;->e:Landroid/content/Context;

    iput-object p5, p0, Lo1/k;->i:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, Lo1/k;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lp1/r;->g()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-static {}, Lp1/r;->j()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-static {}, Lp1/k;->v()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    const-string v0, "package:"

    .line 25
    .line 26
    iget-object v1, p0, Lo1/k;->e:Landroid/content/Context;

    .line 27
    .line 28
    invoke-static {v1}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_0

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    :try_start_0
    new-instance v3, Landroid/content/Intent;

    .line 36
    .line 37
    const-string v4, "android.settings.action.MANAGE_OVERLAY_PERMISSION"

    .line 38
    .line 39
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    new-instance v6, Ljava/lang/StringBuilder;

    .line 44
    .line 45
    invoke-direct {v6, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-direct {v3, v4, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 60
    .line 61
    .line 62
    const/high16 v0, 0x10000000

    .line 63
    .line 64
    invoke-virtual {v3, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 69
    .line 70
    .line 71
    const-string v0, "Allow Display over other apps, then tap Start Engine again."

    .line 72
    .line 73
    invoke-static {v1, v0, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 78
    .line 79
    .line 80
    goto :goto_0

    .line 81
    :catchall_0
    const-string v0, "Please enable Display over other apps for Guild Glory."

    .line 82
    .line 83
    invoke-static {v1, v0, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 88
    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_0
    iget-object v0, p0, Lo1/k;->g:Ljava/lang/Object;

    .line 92
    .line 93
    check-cast v0, Lq1/i;

    .line 94
    .line 95
    iget-object v0, v0, Lq1/i;->s:Ljava/lang/String;

    .line 96
    .line 97
    iget-object v1, p0, Lo1/k;->h:Ljava/lang/Object;

    .line 98
    .line 99
    check-cast v1, LG/c0;

    .line 100
    .line 101
    invoke-interface {v1, v0}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 105
    .line 106
    iget-object v1, p0, Lo1/k;->i:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v1, LG/c0;

    .line 109
    .line 110
    invoke-interface {v1, v0}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_1
    iget-object v0, p0, Lo1/k;->f:Lq1/f;

    .line 115
    .line 116
    invoke-virtual {v0}, Lq1/f;->g()V

    .line 117
    .line 118
    .line 119
    :goto_0
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 120
    .line 121
    return-object v0

    .line 122
    :pswitch_0
    iget-object v0, p0, Lo1/k;->h:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v0, Lc/i;

    .line 125
    .line 126
    const-string v1, "package:"

    .line 127
    .line 128
    invoke-static {}, Lp1/r;->g()Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    iget-object v3, p0, Lo1/k;->f:Lq1/f;

    .line 133
    .line 134
    if-eqz v2, :cond_6

    .line 135
    .line 136
    invoke-static {}, Lp1/r;->j()Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_6

    .line 141
    .line 142
    invoke-static {}, Lp1/k;->v()Z

    .line 143
    .line 144
    .line 145
    move-result v2

    .line 146
    if-nez v2, :cond_2

    .line 147
    .line 148
    goto/16 :goto_2

    .line 149
    .line 150
    :cond_2
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 151
    .line 152
    const/16 v4, 0x1e

    .line 153
    .line 154
    iget-object v5, p0, Lo1/k;->g:Ljava/lang/Object;

    .line 155
    .line 156
    check-cast v5, Ljava/io/File;

    .line 157
    .line 158
    iget-object v6, p0, Lo1/k;->e:Landroid/content/Context;

    .line 159
    .line 160
    if-lt v2, v4, :cond_4

    .line 161
    .line 162
    invoke-static {}, LY0/P;->f()Z

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    if-eqz v2, :cond_3

    .line 167
    .line 168
    invoke-virtual {v3, v5}, Lq1/f;->f(Ljava/io/File;)V

    .line 169
    .line 170
    .line 171
    goto :goto_3

    .line 172
    :cond_3
    const/4 v2, 0x1

    .line 173
    :try_start_1
    new-instance v3, Landroid/content/Intent;

    .line 174
    .line 175
    const-string v4, "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION"

    .line 176
    .line 177
    invoke-virtual {v6}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 178
    .line 179
    .line 180
    move-result-object v7

    .line 181
    new-instance v8, Ljava/lang/StringBuilder;

    .line 182
    .line 183
    invoke-direct {v8, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 194
    .line 195
    .line 196
    move-result-object v1

    .line 197
    invoke-direct {v3, v4, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0, v3}, Lc/i;->a(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 201
    .line 202
    .line 203
    goto :goto_1

    .line 204
    :catchall_1
    :try_start_2
    new-instance v1, Landroid/content/Intent;

    .line 205
    .line 206
    const-string v3, "android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"

    .line 207
    .line 208
    invoke-direct {v1, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, v1}, Lc/i;->a(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 212
    .line 213
    .line 214
    :goto_1
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    new-instance v1, Ljava/lang/StringBuilder;

    .line 219
    .line 220
    const-string v3, "Allow All files access, then return to save "

    .line 221
    .line 222
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 226
    .line 227
    .line 228
    const-string v0, "."

    .line 229
    .line 230
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 231
    .line 232
    .line 233
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    invoke-static {v6, v0, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 238
    .line 239
    .line 240
    move-result-object v0

    .line 241
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 242
    .line 243
    .line 244
    goto :goto_3

    .line 245
    :catchall_2
    const-string v0, "Enable All files access in app settings, then tap Export."

    .line 246
    .line 247
    invoke-static {v6, v0, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 252
    .line 253
    .line 254
    goto :goto_3

    .line 255
    :cond_4
    const-string v0, "android.permission.WRITE_EXTERNAL_STORAGE"

    .line 256
    .line 257
    invoke-static {v6, v0}, La/a;->o(Landroid/content/Context;Ljava/lang/String;)I

    .line 258
    .line 259
    .line 260
    move-result v1

    .line 261
    if-nez v1, :cond_5

    .line 262
    .line 263
    invoke-virtual {v3, v5}, Lq1/f;->f(Ljava/io/File;)V

    .line 264
    .line 265
    .line 266
    goto :goto_3

    .line 267
    :cond_5
    iget-object v1, p0, Lo1/k;->i:Ljava/lang/Object;

    .line 268
    .line 269
    check-cast v1, Lc/i;

    .line 270
    .line 271
    invoke-virtual {v1, v0}, Lc/i;->a(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    goto :goto_3

    .line 275
    :cond_6
    :goto_2
    invoke-virtual {v3}, Lq1/f;->g()V

    .line 276
    .line 277
    .line 278
    :goto_3
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 279
    .line 280
    return-object v0

    .line 281
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
