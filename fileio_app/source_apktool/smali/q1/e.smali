.class public final Lq1/e;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public final synthetic i:Lq1/f;


# direct methods
.method public constructor <init>(Lq1/f;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lq1/e;->i:Lq1/f;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lx1/i;-><init>(ILv1/d;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 1

    .line 1
    new-instance p1, Lq1/e;

    .line 2
    .line 3
    iget-object v0, p0, Lq1/e;->i:Lq1/f;

    .line 4
    .line 5
    invoke-direct {p1, v0, p2}, Lq1/e;-><init>(Lq1/f;Lv1/d;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lq1/e;->h:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    .line 16
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 17
    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    throw p1

    .line 22
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    :cond_2
    :goto_0
    iput v2, p0, Lq1/e;->h:I

    .line 26
    .line 27
    const-wide/16 v3, 0x5dc

    .line 28
    .line 29
    invoke-static {v3, v4, p0}, LM1/x;->e(JLx1/c;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    if-ne p1, v0, :cond_3

    .line 34
    .line 35
    return-object v0

    .line 36
    :cond_3
    :goto_1
    invoke-static {}, Lp1/r;->g()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    iget-object v1, p0, Lq1/e;->i:Lq1/f;

    .line 41
    .line 42
    if-eqz p1, :cond_b

    .line 43
    .line 44
    invoke-static {}, Lp1/r;->j()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_4

    .line 49
    .line 50
    goto/16 :goto_4

    .line 51
    .line 52
    :cond_4
    invoke-virtual {v1}, Lq1/f;->k()V

    .line 53
    .line 54
    .line 55
    invoke-static {}, Lp1/r;->g()Z

    .line 56
    .line 57
    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_5

    .line 60
    .line 61
    invoke-virtual {v1}, Lq1/f;->g()V

    .line 62
    .line 63
    .line 64
    goto/16 :goto_5

    .line 65
    .line 66
    :cond_5
    invoke-virtual {v1}, Lq1/f;->h()Lq1/i;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    iget-object p1, p1, Lq1/i;->h:Ljava/lang/Double;

    .line 71
    .line 72
    if-eqz p1, :cond_6

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    .line 75
    .line 76
    .line 77
    move-result-wide v3

    .line 78
    invoke-static {v3, v4}, LF1/a;->Z(D)I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    new-instance v3, Ljava/lang/Integer;

    .line 83
    .line 84
    invoke-direct {v3, p1}, Ljava/lang/Integer;-><init>(I)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v3}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    if-nez p1, :cond_7

    .line 92
    .line 93
    :cond_6
    const-string p1, "\u2014"

    .line 94
    .line 95
    :cond_7
    sget-object v3, Lcom/guild/glory/updated/dbs3/engine/BotService;->Companion:Lp1/g;

    .line 96
    .line 97
    invoke-virtual {v1}, Lq1/f;->h()Lq1/i;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    iget-boolean v4, v4, Lq1/i;->c:Z

    .line 102
    .line 103
    if-eqz v4, :cond_8

    .line 104
    .line 105
    invoke-virtual {v1}, Lq1/f;->h()Lq1/i;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    iget-object p1, p1, Lq1/i;->s:Ljava/lang/String;

    .line 110
    .line 111
    invoke-static {p1}, Lq1/g;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    const-string v4, " \u00b7 finishing live matches\u2026"

    .line 116
    .line 117
    invoke-virtual {p1, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    goto :goto_2

    .line 122
    :cond_8
    invoke-virtual {v1}, Lq1/f;->h()Lq1/i;

    .line 123
    .line 124
    .line 125
    move-result-object v4

    .line 126
    iget-object v4, v4, Lq1/i;->s:Ljava/lang/String;

    .line 127
    .line 128
    invoke-static {v4}, Lq1/g;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v4

    .line 132
    invoke-virtual {v1}, Lq1/f;->h()Lq1/i;

    .line 133
    .line 134
    .line 135
    move-result-object v5

    .line 136
    iget v5, v5, Lq1/i;->e:I

    .line 137
    .line 138
    invoke-virtual {v1}, Lq1/f;->h()Lq1/i;

    .line 139
    .line 140
    .line 141
    move-result-object v6

    .line 142
    iget v6, v6, Lq1/i;->f:I

    .line 143
    .line 144
    new-instance v7, Ljava/lang/StringBuilder;

    .line 145
    .line 146
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const-string v4, " \u00b7 "

    .line 153
    .line 154
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    const-string v4, " live \u00b7 "

    .line 161
    .line 162
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 163
    .line 164
    .line 165
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 166
    .line 167
    .line 168
    const-string v4, " done \u00b7 "

    .line 169
    .line 170
    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 171
    .line 172
    .line 173
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 174
    .line 175
    .line 176
    const-string p1, " avg honor"

    .line 177
    .line 178
    invoke-virtual {v7, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    :goto_2
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 186
    .line 187
    .line 188
    const-string v3, "<set-?>"

    .line 189
    .line 190
    invoke-static {p1, v3}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 191
    .line 192
    .line 193
    invoke-static {p1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$setStatsLine$cp(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v1}, Landroidx/lifecycle/a;->d()Landroid/app/Application;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-static {}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getRunning$cp()Z

    .line 201
    .line 202
    .line 203
    move-result v1

    .line 204
    if-eqz v1, :cond_2

    .line 205
    .line 206
    invoke-static {}, Lp1/r;->g()Z

    .line 207
    .line 208
    .line 209
    move-result v1

    .line 210
    if-nez v1, :cond_9

    .line 211
    .line 212
    goto/16 :goto_0

    .line 213
    .line 214
    :cond_9
    const-class v1, Landroid/app/NotificationManager;

    .line 215
    .line 216
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    check-cast v1, Landroid/app/NotificationManager;

    .line 221
    .line 222
    if-eqz v1, :cond_2

    .line 223
    .line 224
    new-instance v3, LQ0/d;

    .line 225
    .line 226
    invoke-direct {v3, p1}, LQ0/d;-><init>(Landroid/content/ContextWrapper;)V

    .line 227
    .line 228
    .line 229
    const-string p1, "Guild Glory Pro Max"

    .line 230
    .line 231
    invoke-static {p1}, LQ0/d;->a(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 232
    .line 233
    .line 234
    move-result-object p1

    .line 235
    iput-object p1, v3, LQ0/d;->e:Ljava/lang/CharSequence;

    .line 236
    .line 237
    invoke-static {}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getStatsLine$cp()Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    move-result-object p1

    .line 241
    invoke-static {p1}, LQ0/d;->a(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 242
    .line 243
    .line 244
    move-result-object p1

    .line 245
    iput-object p1, v3, LQ0/d;->f:Ljava/lang/CharSequence;

    .line 246
    .line 247
    sget p1, Lcom/guild/glory/updated/dbs3/R$drawable;->ic_launcher_legacy:I

    .line 248
    .line 249
    iget-object v4, v3, LQ0/d;->m:Landroid/app/Notification;

    .line 250
    .line 251
    iput p1, v4, Landroid/app/Notification;->icon:I

    .line 252
    .line 253
    iget p1, v4, Landroid/app/Notification;->flags:I

    .line 254
    .line 255
    or-int/lit8 p1, p1, 0x2

    .line 256
    .line 257
    iput p1, v4, Landroid/app/Notification;->flags:I

    .line 258
    .line 259
    const/4 p1, -0x1

    .line 260
    iput p1, v3, LQ0/d;->g:I

    .line 261
    .line 262
    const-string p1, "service"

    .line 263
    .line 264
    iput-object p1, v3, LQ0/d;->i:Ljava/lang/String;

    .line 265
    .line 266
    new-instance p1, LF0/n;

    .line 267
    .line 268
    invoke-direct {p1, v3}, LF0/n;-><init>(LQ0/d;)V

    .line 269
    .line 270
    .line 271
    iget-object v3, p1, LF0/n;->a:Ljava/lang/Object;

    .line 272
    .line 273
    check-cast v3, LQ0/d;

    .line 274
    .line 275
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 276
    .line 277
    .line 278
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 279
    .line 280
    iget-object p1, p1, LF0/n;->b:Ljava/lang/Object;

    .line 281
    .line 282
    check-cast p1, Landroid/app/Notification$Builder;

    .line 283
    .line 284
    const/16 v4, 0x1a

    .line 285
    .line 286
    if-lt v3, v4, :cond_a

    .line 287
    .line 288
    invoke-virtual {p1}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 289
    .line 290
    .line 291
    move-result-object p1

    .line 292
    goto :goto_3

    .line 293
    :cond_a
    invoke-virtual {p1}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    .line 294
    .line 295
    .line 296
    move-result-object p1

    .line 297
    :goto_3
    const/16 v3, 0x3e9

    .line 298
    .line 299
    invoke-virtual {v1, v3, p1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    .line 300
    .line 301
    .line 302
    goto/16 :goto_0

    .line 303
    .line 304
    :cond_b
    :goto_4
    invoke-virtual {v1}, Lq1/f;->g()V

    .line 305
    .line 306
    .line 307
    :goto_5
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 308
    .line 309
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM1/w;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lq1/e;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lq1/e;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lq1/e;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
