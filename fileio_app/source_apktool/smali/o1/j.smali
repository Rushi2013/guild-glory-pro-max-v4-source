.class public final synthetic Lo1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lq1/i;Lq1/f;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, Lo1/j;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/j;->e:Ljava/lang/Object;

    iput-object p2, p0, Lo1/j;->f:Ljava/lang/Object;

    iput-object p3, p0, Lo1/j;->g:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Landroid/content/Context;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lo1/j;->d:I

    iput-object p1, p0, Lo1/j;->f:Ljava/lang/Object;

    iput-object p2, p0, Lo1/j;->e:Ljava/lang/Object;

    iput-object p3, p0, Lo1/j;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lq1/f;Ljava/lang/String;LG/c0;)V
    .locals 1

    .line 3
    const/4 v0, 0x3

    iput v0, p0, Lo1/j;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo1/j;->g:Ljava/lang/Object;

    iput-object p2, p0, Lo1/j;->f:Ljava/lang/Object;

    iput-object p3, p0, Lo1/j;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lo1/j;->d:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lp1/r;->g()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget-object v2, v0, Lo1/j;->g:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v2, Lq1/f;

    .line 15
    .line 16
    if-eqz v1, :cond_3

    .line 17
    .line 18
    invoke-static {}, Lp1/r;->j()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_3

    .line 23
    .line 24
    iget-object v1, v0, Lo1/j;->f:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v1, Ljava/lang/String;

    .line 27
    .line 28
    const-string v3, "value"

    .line 29
    .line 30
    invoke-static {v1, v3}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    invoke-static {}, Lp1/r;->j()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_4

    .line 38
    .line 39
    invoke-static {}, Lp1/r;->g()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-nez v3, :cond_0

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_0
    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 47
    .line 48
    invoke-virtual {v1, v3}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    const-string v3, "toUpperCase(...)"

    .line 53
    .line 54
    invoke-static {v1, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    sget-object v3, Lq1/g;->a:Ljava/util/List;

    .line 58
    .line 59
    invoke-interface {v3, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    const/4 v1, 0x0

    .line 67
    :goto_0
    if-nez v1, :cond_2

    .line 68
    .line 69
    const-string v1, "IND"

    .line 70
    .line 71
    :cond_2
    move-object/from16 v21, v1

    .line 72
    .line 73
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    const/16 v22, 0x0

    .line 78
    .line 79
    const v25, 0x1dffff

    .line 80
    .line 81
    .line 82
    const/4 v4, 0x0

    .line 83
    const/4 v5, 0x0

    .line 84
    const/4 v6, 0x0

    .line 85
    const/4 v7, 0x0

    .line 86
    const/4 v8, 0x0

    .line 87
    const/4 v9, 0x0

    .line 88
    const/4 v10, 0x0

    .line 89
    const/4 v11, 0x0

    .line 90
    const/4 v12, 0x0

    .line 91
    const/4 v13, 0x0

    .line 92
    const/4 v14, 0x0

    .line 93
    const/4 v15, 0x0

    .line 94
    const/16 v16, 0x0

    .line 95
    .line 96
    const/16 v17, 0x0

    .line 97
    .line 98
    const/16 v18, 0x0

    .line 99
    .line 100
    const/16 v19, 0x0

    .line 101
    .line 102
    const/16 v20, 0x0

    .line 103
    .line 104
    const/16 v23, 0x0

    .line 105
    .line 106
    const/16 v24, 0x0

    .line 107
    .line 108
    invoke-static/range {v3 .. v25}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-virtual {v2, v1}, Lq1/f;->l(Lq1/i;)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {v2}, Lq1/f;->j()V

    .line 116
    .line 117
    .line 118
    goto :goto_1

    .line 119
    :cond_3
    invoke-virtual {v2}, Lq1/f;->g()V

    .line 120
    .line 121
    .line 122
    :cond_4
    :goto_1
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 123
    .line 124
    iget-object v2, v0, Lo1/j;->e:Ljava/lang/Object;

    .line 125
    .line 126
    check-cast v2, LG/c0;

    .line 127
    .line 128
    invoke-interface {v2, v1}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 132
    .line 133
    return-object v1

    .line 134
    :pswitch_0
    invoke-static {}, Lp1/r;->g()Z

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    if-eqz v1, :cond_7

    .line 139
    .line 140
    invoke-static {}, Lp1/r;->j()Z

    .line 141
    .line 142
    .line 143
    move-result v1

    .line 144
    if-eqz v1, :cond_7

    .line 145
    .line 146
    invoke-static {}, Lp1/k;->v()Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_7

    .line 151
    .line 152
    iget-object v1, v0, Lo1/j;->e:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v1, Landroid/content/Context;

    .line 155
    .line 156
    const-string v2, "clipboard"

    .line 157
    .line 158
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v2

    .line 162
    instance-of v3, v2, Landroid/content/ClipboardManager;

    .line 163
    .line 164
    if-eqz v3, :cond_5

    .line 165
    .line 166
    check-cast v2, Landroid/content/ClipboardManager;

    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_5
    const/4 v2, 0x0

    .line 170
    :goto_2
    if-eqz v2, :cond_6

    .line 171
    .line 172
    iget-object v3, v0, Lo1/j;->f:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v3, Lq1/i;

    .line 175
    .line 176
    iget-object v3, v3, Lq1/i;->l:Ljava/lang/String;

    .line 177
    .line 178
    const-string v4, "Engine Log"

    .line 179
    .line 180
    invoke-static {v4, v3}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    invoke-virtual {v2, v3}, Landroid/content/ClipboardManager;->setPrimaryClip(Landroid/content/ClipData;)V

    .line 185
    .line 186
    .line 187
    :cond_6
    const-string v2, "Engine log copied"

    .line 188
    .line 189
    const/4 v3, 0x0

    .line 190
    invoke-static {v1, v2, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 195
    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_7
    iget-object v1, v0, Lo1/j;->g:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast v1, Lq1/f;

    .line 201
    .line 202
    invoke-virtual {v1}, Lq1/f;->g()V

    .line 203
    .line 204
    .line 205
    :goto_3
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 206
    .line 207
    return-object v1

    .line 208
    :pswitch_1
    iget-object v1, v0, Lo1/j;->f:Ljava/lang/Object;

    .line 209
    .line 210
    check-cast v1, Ljava/lang/String;

    .line 211
    .line 212
    iget-object v2, v0, Lo1/j;->e:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v2, Landroid/content/Context;

    .line 215
    .line 216
    const/4 v3, 0x0

    .line 217
    if-eqz v1, :cond_9

    .line 218
    .line 219
    invoke-static {v1}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 220
    .line 221
    .line 222
    move-result v4

    .line 223
    if-eqz v4, :cond_8

    .line 224
    .line 225
    goto :goto_4

    .line 226
    :cond_8
    :try_start_0
    new-instance v4, Landroid/content/Intent;

    .line 227
    .line 228
    const-string v5, "android.intent.action.VIEW"

    .line 229
    .line 230
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 231
    .line 232
    .line 233
    move-result-object v1

    .line 234
    invoke-direct {v4, v5, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 235
    .line 236
    .line 237
    const/high16 v1, 0x10000000

    .line 238
    .line 239
    invoke-virtual {v4, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 240
    .line 241
    .line 242
    move-result-object v1

    .line 243
    invoke-virtual {v2, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 244
    .line 245
    .line 246
    goto :goto_5

    .line 247
    :catchall_0
    const-string v1, "Could not open link"

    .line 248
    .line 249
    invoke-static {v2, v1, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 254
    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_9
    :goto_4
    iget-object v1, v0, Lo1/j;->g:Ljava/lang/Object;

    .line 258
    .line 259
    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 260
    .line 261
    if-eqz v1, :cond_a

    .line 262
    .line 263
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 264
    .line 265
    .line 266
    goto :goto_5

    .line 267
    :cond_a
    const-string v1, "Service is temporarily unavailable."

    .line 268
    .line 269
    invoke-static {v2, v1, v3}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 270
    .line 271
    .line 272
    move-result-object v1

    .line 273
    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 274
    .line 275
    .line 276
    :goto_5
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 277
    .line 278
    return-object v1

    .line 279
    :pswitch_2
    iget-object v1, v0, Lo1/j;->f:Ljava/lang/Object;

    .line 280
    .line 281
    check-cast v1, Lc/i;

    .line 282
    .line 283
    invoke-static {}, Lp1/r;->g()Z

    .line 284
    .line 285
    .line 286
    move-result v2

    .line 287
    if-eqz v2, :cond_b

    .line 288
    .line 289
    invoke-static {}, Lp1/r;->j()Z

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    if-eqz v2, :cond_b

    .line 294
    .line 295
    invoke-static {}, Lp1/k;->v()Z

    .line 296
    .line 297
    .line 298
    move-result v2

    .line 299
    if-eqz v2, :cond_b

    .line 300
    .line 301
    :try_start_1
    const-string v2, "application/json"

    .line 302
    .line 303
    const-string v3, "text/plain"

    .line 304
    .line 305
    const-string v4, "*/*"

    .line 306
    .line 307
    filled-new-array {v2, v3, v4}, [Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    invoke-virtual {v1, v2}, Lc/i;->a(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 312
    .line 313
    .line 314
    goto :goto_6

    .line 315
    :catchall_1
    const/4 v1, 0x1

    .line 316
    iget-object v2, v0, Lo1/j;->e:Ljava/lang/Object;

    .line 317
    .line 318
    check-cast v2, Landroid/content/Context;

    .line 319
    .line 320
    const-string v3, "No file picker available."

    .line 321
    .line 322
    invoke-static {v2, v3, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 323
    .line 324
    .line 325
    move-result-object v1

    .line 326
    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    .line 327
    .line 328
    .line 329
    goto :goto_6

    .line 330
    :cond_b
    iget-object v1, v0, Lo1/j;->g:Ljava/lang/Object;

    .line 331
    .line 332
    check-cast v1, Lq1/f;

    .line 333
    .line 334
    invoke-virtual {v1}, Lq1/f;->g()V

    .line 335
    .line 336
    .line 337
    :goto_6
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 338
    .line 339
    return-object v1

    .line 340
    nop

    .line 341
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
