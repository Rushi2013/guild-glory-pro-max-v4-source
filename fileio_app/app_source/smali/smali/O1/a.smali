.class public final LO1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM1/s0;


# instance fields
.field public d:Ljava/lang/Object;

.field public e:LM1/f;

.field public final synthetic f:LO1/b;


# direct methods
.method public constructor <init>(LO1/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO1/a;->f:LO1/b;

    .line 5
    .line 6
    sget-object p1, LO1/d;->p:LR1/u;

    .line 7
    .line 8
    iput-object p1, p0, LO1/a;->d:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a(LR1/s;I)V
    .locals 1

    .line 1
    iget-object v0, p0, LO1/a;->e:LM1/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1, p2}, LM1/f;->a(LR1/s;I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final b(Lx1/c;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v7, p0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    sget-object v1, LO1/b;->k:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 5
    .line 6
    iget-object v14, v7, LO1/a;->f:LO1/b;

    .line 7
    .line 8
    invoke-virtual {v1, v14}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    check-cast v1, LO1/j;

    .line 13
    .line 14
    :goto_0
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    sget-object v2, LO1/b;->f:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 18
    .line 19
    invoke-virtual {v2, v14}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->get(Ljava/lang/Object;)J

    .line 20
    .line 21
    .line 22
    move-result-wide v2

    .line 23
    invoke-virtual {v14, v2, v3, v0}, LO1/b;->u(JZ)Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    sget-object v0, LO1/d;->l:LR1/u;

    .line 30
    .line 31
    iput-object v0, v7, LO1/a;->d:Ljava/lang/Object;

    .line 32
    .line 33
    invoke-virtual {v14}, LO1/b;->o()Ljava/lang/Throwable;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 40
    .line 41
    goto/16 :goto_8

    .line 42
    .line 43
    :cond_0
    sget v1, LR1/t;->a:I

    .line 44
    .line 45
    throw v0

    .line 46
    :cond_1
    sget-object v2, LO1/b;->g:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 47
    .line 48
    invoke-virtual {v2, v14}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    .line 49
    .line 50
    .line 51
    move-result-wide v15

    .line 52
    sget v2, LO1/d;->b:I

    .line 53
    .line 54
    int-to-long v2, v2

    .line 55
    div-long v4, v15, v2

    .line 56
    .line 57
    rem-long v2, v15, v2

    .line 58
    .line 59
    long-to-int v6, v2

    .line 60
    iget-wide v2, v1, LR1/s;->f:J

    .line 61
    .line 62
    cmp-long v2, v2, v4

    .line 63
    .line 64
    if-eqz v2, :cond_3

    .line 65
    .line 66
    invoke-virtual {v14, v4, v5, v1}, LO1/b;->n(JLO1/j;)LO1/j;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    if-nez v2, :cond_2

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    move-object v4, v2

    .line 74
    goto :goto_1

    .line 75
    :cond_3
    move-object v4, v1

    .line 76
    :goto_1
    const/4 v13, 0x0

    .line 77
    move-object v8, v14

    .line 78
    move-object v9, v4

    .line 79
    move v10, v6

    .line 80
    move-wide v11, v15

    .line 81
    invoke-virtual/range {v8 .. v13}, LO1/b;->C(LO1/j;IJLjava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    sget-object v8, LO1/d;->m:LR1/u;

    .line 86
    .line 87
    if-eq v1, v8, :cond_13

    .line 88
    .line 89
    sget-object v9, LO1/d;->o:LR1/u;

    .line 90
    .line 91
    if-ne v1, v9, :cond_5

    .line 92
    .line 93
    invoke-virtual {v14}, LO1/b;->r()J

    .line 94
    .line 95
    .line 96
    move-result-wide v1

    .line 97
    cmp-long v1, v15, v1

    .line 98
    .line 99
    if-gez v1, :cond_4

    .line 100
    .line 101
    invoke-virtual {v4}, LR1/c;->a()V

    .line 102
    .line 103
    .line 104
    :cond_4
    move-object v1, v4

    .line 105
    goto :goto_0

    .line 106
    :cond_5
    sget-object v2, LO1/d;->n:LR1/u;

    .line 107
    .line 108
    if-ne v1, v2, :cond_12

    .line 109
    .line 110
    iget-object v10, v7, LO1/a;->f:LO1/b;

    .line 111
    .line 112
    invoke-static/range {p1 .. p1}, LY/h;->w(Lv1/d;)Lv1/d;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    invoke-static {v1}, LM1/x;->j(Lv1/d;)LM1/f;

    .line 117
    .line 118
    .line 119
    move-result-object v11

    .line 120
    :try_start_0
    iput-object v11, v7, LO1/a;->e:LM1/f;

    .line 121
    .line 122
    move-object v1, v10

    .line 123
    move-object v2, v4

    .line 124
    move v3, v6

    .line 125
    move-object v12, v4

    .line 126
    move-wide v4, v15

    .line 127
    move v13, v6

    .line 128
    move-object/from16 v6, p0

    .line 129
    .line 130
    invoke-virtual/range {v1 .. v6}, LO1/b;->C(LO1/j;IJLjava/lang/Object;)Ljava/lang/Object;

    .line 131
    .line 132
    .line 133
    move-result-object v1

    .line 134
    if-ne v1, v8, :cond_6

    .line 135
    .line 136
    invoke-virtual {v7, v12, v13}, LO1/a;->a(LR1/s;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 137
    .line 138
    .line 139
    goto/16 :goto_6

    .line 140
    .line 141
    :cond_6
    const/4 v8, 0x0

    .line 142
    iget-object v13, v11, LM1/f;->h:Lv1/i;

    .line 143
    .line 144
    iget-object v6, v10, LO1/b;->e:Lkotlin/jvm/functions/Function1;

    .line 145
    .line 146
    if-ne v1, v9, :cond_11

    .line 147
    .line 148
    :try_start_1
    invoke-virtual {v10}, LO1/b;->r()J

    .line 149
    .line 150
    .line 151
    move-result-wide v1

    .line 152
    cmp-long v1, v15, v1

    .line 153
    .line 154
    if-gez v1, :cond_7

    .line 155
    .line 156
    invoke-virtual {v12}, LR1/c;->a()V

    .line 157
    .line 158
    .line 159
    goto :goto_2

    .line 160
    :catchall_0
    move-exception v0

    .line 161
    goto/16 :goto_7

    .line 162
    .line 163
    :cond_7
    :goto_2
    sget-object v1, LO1/b;->k:Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;

    .line 164
    .line 165
    invoke-virtual {v1, v10}, Ljava/util/concurrent/atomic/AtomicReferenceFieldUpdater;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    check-cast v1, LO1/j;

    .line 170
    .line 171
    :goto_3
    sget-object v2, LO1/b;->f:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 172
    .line 173
    invoke-virtual {v2, v10}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->get(Ljava/lang/Object;)J

    .line 174
    .line 175
    .line 176
    move-result-wide v2

    .line 177
    invoke-virtual {v10, v2, v3, v0}, LO1/b;->u(JZ)Z

    .line 178
    .line 179
    .line 180
    move-result v2

    .line 181
    if-eqz v2, :cond_9

    .line 182
    .line 183
    iget-object v0, v7, LO1/a;->e:LM1/f;

    .line 184
    .line 185
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 186
    .line 187
    .line 188
    iput-object v8, v7, LO1/a;->e:LM1/f;

    .line 189
    .line 190
    sget-object v1, LO1/d;->l:LR1/u;

    .line 191
    .line 192
    iput-object v1, v7, LO1/a;->d:Ljava/lang/Object;

    .line 193
    .line 194
    invoke-virtual {v14}, LO1/b;->o()Ljava/lang/Throwable;

    .line 195
    .line 196
    .line 197
    move-result-object v1

    .line 198
    if-nez v1, :cond_8

    .line 199
    .line 200
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 201
    .line 202
    invoke-virtual {v0, v1}, LM1/f;->r(Ljava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    goto/16 :goto_6

    .line 206
    .line 207
    :cond_8
    invoke-static {v1}, LY/d;->O(Ljava/lang/Throwable;)Lr1/i;

    .line 208
    .line 209
    .line 210
    move-result-object v1

    .line 211
    invoke-virtual {v0, v1}, LM1/f;->r(Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    goto/16 :goto_6

    .line 215
    .line 216
    :cond_9
    sget-object v2, LO1/b;->g:Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;

    .line 217
    .line 218
    invoke-virtual {v2, v10}, Ljava/util/concurrent/atomic/AtomicLongFieldUpdater;->getAndIncrement(Ljava/lang/Object;)J

    .line 219
    .line 220
    .line 221
    move-result-wide v15

    .line 222
    sget v2, LO1/d;->b:I

    .line 223
    .line 224
    int-to-long v2, v2

    .line 225
    div-long v4, v15, v2

    .line 226
    .line 227
    rem-long v2, v15, v2

    .line 228
    .line 229
    long-to-int v9, v2

    .line 230
    iget-wide v2, v1, LR1/s;->f:J

    .line 231
    .line 232
    cmp-long v2, v2, v4

    .line 233
    .line 234
    if-eqz v2, :cond_b

    .line 235
    .line 236
    invoke-virtual {v10, v4, v5, v1}, LO1/b;->n(JLO1/j;)LO1/j;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    if-nez v2, :cond_a

    .line 241
    .line 242
    goto :goto_3

    .line 243
    :cond_a
    move-object v12, v2

    .line 244
    goto :goto_4

    .line 245
    :cond_b
    move-object v12, v1

    .line 246
    :goto_4
    move-object v1, v10

    .line 247
    move-object v2, v12

    .line 248
    move v3, v9

    .line 249
    move-wide v4, v15

    .line 250
    move-object v0, v6

    .line 251
    move-object/from16 v6, p0

    .line 252
    .line 253
    invoke-virtual/range {v1 .. v6}, LO1/b;->C(LO1/j;IJLjava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v1

    .line 257
    sget-object v2, LO1/d;->m:LR1/u;

    .line 258
    .line 259
    if-ne v1, v2, :cond_c

    .line 260
    .line 261
    invoke-virtual {v7, v12, v9}, LO1/a;->a(LR1/s;I)V

    .line 262
    .line 263
    .line 264
    goto :goto_6

    .line 265
    :cond_c
    sget-object v2, LO1/d;->o:LR1/u;

    .line 266
    .line 267
    if-ne v1, v2, :cond_e

    .line 268
    .line 269
    invoke-virtual {v10}, LO1/b;->r()J

    .line 270
    .line 271
    .line 272
    move-result-wide v1

    .line 273
    cmp-long v1, v15, v1

    .line 274
    .line 275
    if-gez v1, :cond_d

    .line 276
    .line 277
    invoke-virtual {v12}, LR1/c;->a()V

    .line 278
    .line 279
    .line 280
    :cond_d
    move-object v6, v0

    .line 281
    move-object v1, v12

    .line 282
    const/4 v0, 0x1

    .line 283
    goto :goto_3

    .line 284
    :cond_e
    sget-object v2, LO1/d;->n:LR1/u;

    .line 285
    .line 286
    if-eq v1, v2, :cond_10

    .line 287
    .line 288
    invoke-virtual {v12}, LR1/c;->a()V

    .line 289
    .line 290
    .line 291
    iput-object v1, v7, LO1/a;->d:Ljava/lang/Object;

    .line 292
    .line 293
    iput-object v8, v7, LO1/a;->e:LM1/f;

    .line 294
    .line 295
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 296
    .line 297
    if-eqz v0, :cond_f

    .line 298
    .line 299
    new-instance v8, LP/h;

    .line 300
    .line 301
    const/4 v3, 0x1

    .line 302
    invoke-direct {v8, v0, v1, v13, v3}, LP/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 303
    .line 304
    .line 305
    :cond_f
    :goto_5
    invoke-virtual {v11, v2, v8}, LM1/f;->w(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 306
    .line 307
    .line 308
    goto :goto_6

    .line 309
    :cond_10
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 310
    .line 311
    const-string v1, "unexpected"

    .line 312
    .line 313
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 314
    .line 315
    .line 316
    throw v0

    .line 317
    :cond_11
    move-object v0, v6

    .line 318
    invoke-virtual {v12}, LR1/c;->a()V

    .line 319
    .line 320
    .line 321
    iput-object v1, v7, LO1/a;->d:Ljava/lang/Object;

    .line 322
    .line 323
    iput-object v8, v7, LO1/a;->e:LM1/f;

    .line 324
    .line 325
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 326
    .line 327
    if-eqz v0, :cond_f

    .line 328
    .line 329
    new-instance v8, LP/h;

    .line 330
    .line 331
    const/4 v3, 0x1

    .line 332
    invoke-direct {v8, v0, v1, v13, v3}, LP/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 333
    .line 334
    .line 335
    goto :goto_5

    .line 336
    :goto_6
    invoke-virtual {v11}, LM1/f;->p()Ljava/lang/Object;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    return-object v0

    .line 341
    :goto_7
    invoke-virtual {v11}, LM1/f;->B()V

    .line 342
    .line 343
    .line 344
    throw v0

    .line 345
    :cond_12
    move-object v12, v4

    .line 346
    invoke-virtual {v12}, LR1/c;->a()V

    .line 347
    .line 348
    .line 349
    iput-object v1, v7, LO1/a;->d:Ljava/lang/Object;

    .line 350
    .line 351
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 352
    .line 353
    :goto_8
    return-object v0

    .line 354
    :cond_13
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 355
    .line 356
    const-string v1, "unreachable"

    .line 357
    .line 358
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 359
    .line 360
    .line 361
    throw v0
.end method

.method public final c()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, LO1/a;->d:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v1, LO1/d;->p:LR1/u;

    .line 4
    .line 5
    if-eq v0, v1, :cond_1

    .line 6
    .line 7
    iput-object v1, p0, LO1/a;->d:Ljava/lang/Object;

    .line 8
    .line 9
    sget-object v1, LO1/d;->l:LR1/u;

    .line 10
    .line 11
    if-eq v0, v1, :cond_0

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, LO1/a;->f:LO1/b;

    .line 15
    .line 16
    invoke-virtual {v0}, LO1/b;->p()Ljava/lang/Throwable;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    sget v1, LR1/t;->a:I

    .line 21
    .line 22
    throw v0

    .line 23
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v1, "`hasNext()` has not been invoked"

    .line 26
    .line 27
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw v0
.end method
