.class public final LG/F;
.super LQ/y;
.source "SourceFile"

# interfaces
.implements LG/S0;


# instance fields
.field public final e:Lkotlin/jvm/functions/Function0;

.field public final f:LG/W;

.field public g:LG/E;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function0;LG/W;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LQ/y;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LG/F;->e:Lkotlin/jvm/functions/Function0;

    .line 5
    .line 6
    iput-object p2, p0, LG/F;->f:LG/W;

    .line 7
    .line 8
    new-instance p1, LG/E;

    .line 9
    .line 10
    invoke-direct {p1}, LG/E;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object p1, p0, LG/F;->g:LG/E;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final a(LQ/z;)V
    .locals 1

    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>"

    .line 2
    .line 3
    invoke-static {p1, v0}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    check-cast p1, LG/E;

    .line 7
    .line 8
    iput-object p1, p0, LG/F;->g:LG/E;

    .line 9
    .line 10
    return-void
.end method

.method public final b()LQ/z;
    .locals 1

    .line 1
    iget-object v0, p0, LG/F;->g:LG/E;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g(LG/E;LQ/i;ZLkotlin/jvm/functions/Function0;)LG/E;
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, LG/E;->c(LG/F;LQ/i;)Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x1

    .line 12
    const/4 v5, 0x0

    .line 13
    if-eqz v3, :cond_b

    .line 14
    .line 15
    if-eqz p3, :cond_a

    .line 16
    .line 17
    invoke-static {}, LG/d;->A()LI/d;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    iget v6, v3, LI/d;->f:I

    .line 22
    .line 23
    if-lez v6, :cond_1

    .line 24
    .line 25
    iget-object v7, v3, LI/d;->d:[Ljava/lang/Object;

    .line 26
    .line 27
    move v8, v5

    .line 28
    :cond_0
    aget-object v9, v7, v8

    .line 29
    .line 30
    check-cast v9, LG/o;

    .line 31
    .line 32
    invoke-virtual {v9}, LG/o;->b()V

    .line 33
    .line 34
    .line 35
    add-int/2addr v8, v4

    .line 36
    if-lt v8, v6, :cond_0

    .line 37
    .line 38
    :cond_1
    :try_start_0
    iget-object v6, v0, LG/E;->e:Lj/w;

    .line 39
    .line 40
    sget-object v7, LG/N0;->a:LF0/n;

    .line 41
    .line 42
    invoke-virtual {v7}, LF0/n;->g()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v8

    .line 46
    check-cast v8, LO/p;

    .line 47
    .line 48
    if-nez v8, :cond_2

    .line 49
    .line 50
    new-instance v8, LO/p;

    .line 51
    .line 52
    invoke-direct {v8, v5}, LO/p;-><init>(I)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v7, v8}, LF0/n;->v(Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :catchall_0
    move-exception v0

    .line 60
    goto/16 :goto_4

    .line 61
    .line 62
    :cond_2
    :goto_0
    iget v7, v8, LO/p;->a:I

    .line 63
    .line 64
    iget-object v9, v6, Lj/w;->b:[Ljava/lang/Object;

    .line 65
    .line 66
    iget-object v10, v6, Lj/w;->c:[I

    .line 67
    .line 68
    iget-object v6, v6, Lj/w;->a:[J

    .line 69
    .line 70
    array-length v11, v6

    .line 71
    add-int/lit8 v11, v11, -0x2

    .line 72
    .line 73
    if-ltz v11, :cond_7

    .line 74
    .line 75
    move v12, v5

    .line 76
    :goto_1
    aget-wide v13, v6, v12

    .line 77
    .line 78
    move-object/from16 p3, v6

    .line 79
    .line 80
    not-long v5, v13

    .line 81
    const/16 v16, 0x7

    .line 82
    .line 83
    shl-long v5, v5, v16

    .line 84
    .line 85
    and-long/2addr v5, v13

    .line 86
    const-wide v16, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    and-long v5, v5, v16

    .line 92
    .line 93
    cmp-long v5, v5, v16

    .line 94
    .line 95
    if-eqz v5, :cond_6

    .line 96
    .line 97
    sub-int v5, v12, v11

    .line 98
    .line 99
    not-int v5, v5

    .line 100
    ushr-int/lit8 v5, v5, 0x1f

    .line 101
    .line 102
    const/16 v6, 0x8

    .line 103
    .line 104
    rsub-int/lit8 v5, v5, 0x8

    .line 105
    .line 106
    const/4 v15, 0x0

    .line 107
    :goto_2
    if-ge v15, v5, :cond_5

    .line 108
    .line 109
    const-wide/16 v17, 0xff

    .line 110
    .line 111
    and-long v17, v13, v17

    .line 112
    .line 113
    const-wide/16 v19, 0x80

    .line 114
    .line 115
    cmp-long v17, v17, v19

    .line 116
    .line 117
    if-gez v17, :cond_4

    .line 118
    .line 119
    shl-int/lit8 v17, v12, 0x3

    .line 120
    .line 121
    add-int v17, v17, v15

    .line 122
    .line 123
    aget-object v18, v9, v17

    .line 124
    .line 125
    aget v17, v10, v17

    .line 126
    .line 127
    move-object/from16 v4, v18

    .line 128
    .line 129
    check-cast v4, LQ/x;

    .line 130
    .line 131
    add-int v6, v7, v17

    .line 132
    .line 133
    iput v6, v8, LO/p;->a:I

    .line 134
    .line 135
    invoke-virtual/range {p2 .. p2}, LQ/i;->f()Lkotlin/jvm/functions/Function1;

    .line 136
    .line 137
    .line 138
    move-result-object v6

    .line 139
    if-eqz v6, :cond_3

    .line 140
    .line 141
    invoke-interface {v6, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    :cond_3
    const/16 v4, 0x8

    .line 145
    .line 146
    goto :goto_3

    .line 147
    :cond_4
    move v4, v6

    .line 148
    :goto_3
    shr-long/2addr v13, v4

    .line 149
    add-int/lit8 v15, v15, 0x1

    .line 150
    .line 151
    move v6, v4

    .line 152
    const/4 v4, 0x1

    .line 153
    goto :goto_2

    .line 154
    :cond_5
    move v4, v6

    .line 155
    if-ne v5, v4, :cond_7

    .line 156
    .line 157
    :cond_6
    if-eq v12, v11, :cond_7

    .line 158
    .line 159
    add-int/lit8 v12, v12, 0x1

    .line 160
    .line 161
    move-object/from16 v6, p3

    .line 162
    .line 163
    const/4 v4, 0x1

    .line 164
    const/4 v5, 0x0

    .line 165
    goto :goto_1

    .line 166
    :cond_7
    iput v7, v8, LO/p;->a:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 167
    .line 168
    iget v2, v3, LI/d;->f:I

    .line 169
    .line 170
    if-lez v2, :cond_a

    .line 171
    .line 172
    iget-object v3, v3, LI/d;->d:[Ljava/lang/Object;

    .line 173
    .line 174
    const/4 v5, 0x0

    .line 175
    :cond_8
    aget-object v4, v3, v5

    .line 176
    .line 177
    check-cast v4, LG/o;

    .line 178
    .line 179
    invoke-virtual {v4}, LG/o;->a()V

    .line 180
    .line 181
    .line 182
    const/4 v4, 0x1

    .line 183
    add-int/2addr v5, v4

    .line 184
    if-lt v5, v2, :cond_8

    .line 185
    .line 186
    goto :goto_6

    .line 187
    :goto_4
    iget v2, v3, LI/d;->f:I

    .line 188
    .line 189
    if-lez v2, :cond_9

    .line 190
    .line 191
    iget-object v3, v3, LI/d;->d:[Ljava/lang/Object;

    .line 192
    .line 193
    const/4 v5, 0x0

    .line 194
    :goto_5
    aget-object v4, v3, v5

    .line 195
    .line 196
    check-cast v4, LG/o;

    .line 197
    .line 198
    invoke-virtual {v4}, LG/o;->a()V

    .line 199
    .line 200
    .line 201
    const/4 v4, 0x1

    .line 202
    add-int/2addr v5, v4

    .line 203
    if-ge v5, v2, :cond_9

    .line 204
    .line 205
    goto :goto_5

    .line 206
    :cond_9
    throw v0

    .line 207
    :cond_a
    :goto_6
    return-object v0

    .line 208
    :cond_b
    new-instance v2, Lj/w;

    .line 209
    .line 210
    invoke-direct {v2}, Lj/w;-><init>()V

    .line 211
    .line 212
    .line 213
    sget-object v3, LG/N0;->a:LF0/n;

    .line 214
    .line 215
    invoke-virtual {v3}, LF0/n;->g()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object v4

    .line 219
    check-cast v4, LO/p;

    .line 220
    .line 221
    if-nez v4, :cond_c

    .line 222
    .line 223
    new-instance v4, LO/p;

    .line 224
    .line 225
    const/4 v5, 0x0

    .line 226
    invoke-direct {v4, v5}, LO/p;-><init>(I)V

    .line 227
    .line 228
    .line 229
    invoke-virtual {v3, v4}, LF0/n;->v(Ljava/lang/Object;)V

    .line 230
    .line 231
    .line 232
    goto :goto_7

    .line 233
    :cond_c
    const/4 v5, 0x0

    .line 234
    :goto_7
    iget v3, v4, LO/p;->a:I

    .line 235
    .line 236
    invoke-static {}, LG/d;->A()LI/d;

    .line 237
    .line 238
    .line 239
    move-result-object v6

    .line 240
    iget v7, v6, LI/d;->f:I

    .line 241
    .line 242
    if-lez v7, :cond_e

    .line 243
    .line 244
    iget-object v8, v6, LI/d;->d:[Ljava/lang/Object;

    .line 245
    .line 246
    move/from16 v16, v5

    .line 247
    .line 248
    :goto_8
    aget-object v9, v8, v16

    .line 249
    .line 250
    check-cast v9, LG/o;

    .line 251
    .line 252
    invoke-virtual {v9}, LG/o;->b()V

    .line 253
    .line 254
    .line 255
    const/4 v9, 0x1

    .line 256
    add-int/lit8 v10, v16, 0x1

    .line 257
    .line 258
    if-lt v10, v7, :cond_d

    .line 259
    .line 260
    goto :goto_9

    .line 261
    :cond_d
    move/from16 v16, v10

    .line 262
    .line 263
    goto :goto_8

    .line 264
    :cond_e
    :goto_9
    add-int/lit8 v7, v3, 0x1

    .line 265
    .line 266
    :try_start_1
    iput v7, v4, LO/p;->a:I

    .line 267
    .line 268
    new-instance v7, LD/f;

    .line 269
    .line 270
    invoke-direct {v7, v1, v4, v2, v3}, LD/f;-><init>(LG/F;LO/p;Lj/w;I)V

    .line 271
    .line 272
    .line 273
    move-object/from16 v8, p4

    .line 274
    .line 275
    invoke-static {v8, v7}, LQ/t;->e(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 276
    .line 277
    .line 278
    move-result-object v7

    .line 279
    iput v3, v4, LO/p;->a:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 280
    .line 281
    iget v3, v6, LI/d;->f:I

    .line 282
    .line 283
    if-lez v3, :cond_10

    .line 284
    .line 285
    iget-object v4, v6, LI/d;->d:[Ljava/lang/Object;

    .line 286
    .line 287
    :cond_f
    aget-object v6, v4, v5

    .line 288
    .line 289
    check-cast v6, LG/o;

    .line 290
    .line 291
    invoke-virtual {v6}, LG/o;->a()V

    .line 292
    .line 293
    .line 294
    const/4 v6, 0x1

    .line 295
    add-int/2addr v5, v6

    .line 296
    if-lt v5, v3, :cond_f

    .line 297
    .line 298
    :cond_10
    sget-object v3, LQ/p;->b:Ljava/lang/Object;

    .line 299
    .line 300
    monitor-enter v3

    .line 301
    :try_start_2
    invoke-static {}, LQ/p;->k()LQ/i;

    .line 302
    .line 303
    .line 304
    move-result-object v4

    .line 305
    iget-object v5, v0, LG/E;->f:Ljava/lang/Object;

    .line 306
    .line 307
    sget-object v6, LG/E;->h:Ljava/lang/Object;

    .line 308
    .line 309
    if-eq v5, v6, :cond_11

    .line 310
    .line 311
    iget-object v6, v1, LG/F;->f:LG/W;

    .line 312
    .line 313
    if-eqz v6, :cond_11

    .line 314
    .line 315
    invoke-virtual {v6, v7, v5}, LG/W;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v5

    .line 319
    const/4 v6, 0x1

    .line 320
    if-ne v5, v6, :cond_11

    .line 321
    .line 322
    iput-object v2, v0, LG/E;->e:Lj/w;

    .line 323
    .line 324
    invoke-virtual {v0, v1, v4}, LG/E;->d(LG/F;LQ/i;)I

    .line 325
    .line 326
    .line 327
    move-result v2

    .line 328
    iput v2, v0, LG/E;->g:I

    .line 329
    .line 330
    goto :goto_a

    .line 331
    :catchall_1
    move-exception v0

    .line 332
    goto :goto_c

    .line 333
    :cond_11
    iget-object v0, v1, LG/F;->g:LG/E;

    .line 334
    .line 335
    monitor-enter v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 336
    :try_start_3
    invoke-static {v0, v1}, LQ/p;->m(LQ/z;LQ/x;)LQ/z;

    .line 337
    .line 338
    .line 339
    move-result-object v5

    .line 340
    invoke-virtual {v5, v0}, LQ/z;->a(LQ/z;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v4}, LQ/i;->d()I

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    iput v0, v5, LQ/z;->a:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 348
    .line 349
    :try_start_4
    monitor-exit v3

    .line 350
    move-object v0, v5

    .line 351
    check-cast v0, LG/E;

    .line 352
    .line 353
    iput-object v2, v0, LG/E;->e:Lj/w;

    .line 354
    .line 355
    invoke-virtual {v0, v1, v4}, LG/E;->d(LG/F;LQ/i;)I

    .line 356
    .line 357
    .line 358
    move-result v2

    .line 359
    iput v2, v0, LG/E;->g:I

    .line 360
    .line 361
    iput-object v7, v0, LG/E;->f:Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 362
    .line 363
    :goto_a
    monitor-exit v3

    .line 364
    sget-object v2, LG/N0;->a:LF0/n;

    .line 365
    .line 366
    invoke-virtual {v2}, LF0/n;->g()Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    check-cast v2, LO/p;

    .line 371
    .line 372
    if-eqz v2, :cond_12

    .line 373
    .line 374
    iget v2, v2, LO/p;->a:I

    .line 375
    .line 376
    if-nez v2, :cond_12

    .line 377
    .line 378
    invoke-static {}, LQ/p;->k()LQ/i;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    invoke-virtual {v2}, LQ/i;->m()V

    .line 383
    .line 384
    .line 385
    monitor-enter v3

    .line 386
    :try_start_5
    invoke-static {}, LQ/p;->k()LQ/i;

    .line 387
    .line 388
    .line 389
    move-result-object v2

    .line 390
    invoke-virtual {v2}, LQ/i;->d()I

    .line 391
    .line 392
    .line 393
    move-result v4

    .line 394
    iput v4, v0, LG/E;->c:I

    .line 395
    .line 396
    invoke-virtual {v2}, LQ/i;->h()I

    .line 397
    .line 398
    .line 399
    move-result v2

    .line 400
    iput v2, v0, LG/E;->d:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 401
    .line 402
    monitor-exit v3

    .line 403
    goto :goto_b

    .line 404
    :catchall_2
    move-exception v0

    .line 405
    monitor-exit v3

    .line 406
    throw v0

    .line 407
    :cond_12
    :goto_b
    return-object v0

    .line 408
    :catchall_3
    move-exception v0

    .line 409
    :try_start_6
    monitor-exit v3

    .line 410
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 411
    :goto_c
    monitor-exit v3

    .line 412
    throw v0

    .line 413
    :catchall_4
    move-exception v0

    .line 414
    iget v2, v6, LI/d;->f:I

    .line 415
    .line 416
    if-lez v2, :cond_13

    .line 417
    .line 418
    iget-object v3, v6, LI/d;->d:[Ljava/lang/Object;

    .line 419
    .line 420
    :goto_d
    aget-object v4, v3, v5

    .line 421
    .line 422
    check-cast v4, LG/o;

    .line 423
    .line 424
    invoke-virtual {v4}, LG/o;->a()V

    .line 425
    .line 426
    .line 427
    const/4 v4, 0x1

    .line 428
    add-int/2addr v5, v4

    .line 429
    if-ge v5, v2, :cond_13

    .line 430
    .line 431
    goto :goto_d

    .line 432
    :cond_13
    throw v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 4

    .line 1
    invoke-static {}, LQ/p;->k()LQ/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, LQ/i;->f()Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-interface {v0, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-static {}, LQ/p;->k()LQ/i;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, LG/F;->g:LG/E;

    .line 19
    .line 20
    invoke-static {v1, v0}, LQ/p;->j(LQ/z;LQ/i;)LQ/z;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, LG/E;

    .line 25
    .line 26
    const/4 v2, 0x1

    .line 27
    iget-object v3, p0, LG/F;->e:Lkotlin/jvm/functions/Function0;

    .line 28
    .line 29
    invoke-virtual {p0, v1, v0, v2, v3}, LG/F;->g(LG/E;LQ/i;ZLkotlin/jvm/functions/Function0;)LG/E;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v0, v0, LG/E;->f:Ljava/lang/Object;

    .line 34
    .line 35
    return-object v0
.end method

.method public final h()LG/E;
    .locals 4

    .line 1
    invoke-static {}, LQ/p;->k()LQ/i;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LG/F;->g:LG/E;

    .line 6
    .line 7
    invoke-static {v1, v0}, LQ/p;->j(LQ/z;LQ/i;)LQ/z;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, LG/E;

    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    iget-object v3, p0, LG/F;->e:Lkotlin/jvm/functions/Function0;

    .line 15
    .line 16
    invoke-virtual {p0, v1, v0, v2, v3}, LG/F;->g(LG/E;LQ/i;ZLkotlin/jvm/functions/Function0;)LG/E;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LG/F;->g:LG/E;

    .line 2
    .line 3
    invoke-static {v0}, LQ/p;->i(LQ/z;)LQ/z;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, LG/E;

    .line 8
    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    const-string v1, "DerivedState(value="

    .line 12
    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, LG/F;->g:LG/E;

    .line 17
    .line 18
    invoke-static {v1}, LQ/p;->i(LQ/z;)LQ/z;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    check-cast v1, LG/E;

    .line 23
    .line 24
    invoke-static {}, LQ/p;->k()LQ/i;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, p0, v2}, LG/E;->c(LG/F;LQ/i;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_0

    .line 33
    .line 34
    iget-object v1, v1, LG/E;->f:Ljava/lang/Object;

    .line 35
    .line 36
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const-string v1, "<Not calculated>"

    .line 42
    .line 43
    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string v1, ")@"

    .line 47
    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    return-object v0
.end method
