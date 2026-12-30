.class public final LG/x0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:LG/z0;

.field public final synthetic f:Lj/C;

.field public final synthetic g:Lj/C;

.field public final synthetic h:Ljava/util/List;

.field public final synthetic i:Ljava/util/List;

.field public final synthetic j:Lj/C;

.field public final synthetic k:Ljava/util/List;

.field public final synthetic l:Lj/C;

.field public final synthetic m:Ljava/util/Set;


# direct methods
.method public constructor <init>(LG/z0;Lj/C;Lj/C;Ljava/util/List;Ljava/util/List;Lj/C;Ljava/util/List;Lj/C;Ljava/util/Set;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG/x0;->e:LG/z0;

    .line 2
    .line 3
    iput-object p2, p0, LG/x0;->f:Lj/C;

    .line 4
    .line 5
    iput-object p3, p0, LG/x0;->g:Lj/C;

    .line 6
    .line 7
    iput-object p4, p0, LG/x0;->h:Ljava/util/List;

    .line 8
    .line 9
    iput-object p5, p0, LG/x0;->i:Ljava/util/List;

    .line 10
    .line 11
    iput-object p6, p0, LG/x0;->j:Lj/C;

    .line 12
    .line 13
    iput-object p7, p0, LG/x0;->k:Ljava/util/List;

    .line 14
    .line 15
    iput-object p8, p0, LG/x0;->l:Lj/C;

    .line 16
    .line 17
    iput-object p9, p0, LG/x0;->m:Ljava/util/Set;

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    check-cast v0, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v2

    .line 11
    iget-object v0, v1, LG/x0;->e:LG/z0;

    .line 12
    .line 13
    iget-object v4, v0, LG/z0;->b:Ljava/lang/Object;

    .line 14
    .line 15
    monitor-enter v4

    .line 16
    :try_start_0
    invoke-virtual {v0}, LG/z0;->u()Z

    .line 17
    .line 18
    .line 19
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_a

    .line 20
    monitor-exit v4

    .line 21
    const/4 v4, 0x0

    .line 22
    const/4 v5, 0x1

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    const-string v0, "Recomposer:animation"

    .line 26
    .line 27
    iget-object v6, v1, LG/x0;->e:LG/z0;

    .line 28
    .line 29
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    :try_start_1
    iget-object v0, v6, LG/z0;->a:LG/g;

    .line 33
    .line 34
    invoke-virtual {v0, v2, v3}, LG/g;->h(J)V

    .line 35
    .line 36
    .line 37
    sget-object v2, LQ/p;->b:Ljava/lang/Object;

    .line 38
    .line 39
    monitor-enter v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    :try_start_2
    sget-object v0, LQ/p;->i:Ljava/util/concurrent/atomic/AtomicReference;

    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, LQ/c;

    .line 47
    .line 48
    iget-object v0, v0, LQ/d;->h:Lj/C;

    .line 49
    .line 50
    if-eqz v0, :cond_0

    .line 51
    .line 52
    invoke-virtual {v0}, Lj/C;->h()Z

    .line 53
    .line 54
    .line 55
    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 56
    if-ne v0, v5, :cond_0

    .line 57
    .line 58
    move v0, v5

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    move v0, v4

    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    goto :goto_1

    .line 64
    :goto_0
    :try_start_3
    monitor-exit v2

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    invoke-static {}, LQ/p;->a()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 68
    .line 69
    .line 70
    :cond_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :goto_1
    :try_start_4
    monitor-exit v2

    .line 75
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 76
    :catchall_1
    move-exception v0

    .line 77
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 78
    .line 79
    .line 80
    throw v0

    .line 81
    :cond_2
    :goto_2
    const-string v0, "Recomposer:recompose"

    .line 82
    .line 83
    iget-object v6, v1, LG/x0;->e:LG/z0;

    .line 84
    .line 85
    iget-object v12, v1, LG/x0;->f:Lj/C;

    .line 86
    .line 87
    iget-object v13, v1, LG/x0;->g:Lj/C;

    .line 88
    .line 89
    iget-object v2, v1, LG/x0;->h:Ljava/util/List;

    .line 90
    .line 91
    iget-object v8, v1, LG/x0;->i:Ljava/util/List;

    .line 92
    .line 93
    iget-object v3, v1, LG/x0;->j:Lj/C;

    .line 94
    .line 95
    iget-object v14, v1, LG/x0;->k:Ljava/util/List;

    .line 96
    .line 97
    iget-object v15, v1, LG/x0;->l:Lj/C;

    .line 98
    .line 99
    iget-object v7, v1, LG/x0;->m:Ljava/util/Set;

    .line 100
    .line 101
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 102
    .line 103
    .line 104
    :try_start_5
    invoke-static {v6}, LG/z0;->q(LG/z0;)Z

    .line 105
    .line 106
    .line 107
    iget-object v9, v6, LG/z0;->b:Ljava/lang/Object;

    .line 108
    .line 109
    monitor-enter v9
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 110
    :try_start_6
    iget-object v0, v6, LG/z0;->h:LI/d;

    .line 111
    .line 112
    iget v10, v0, LI/d;->f:I

    .line 113
    .line 114
    if-lez v10, :cond_4

    .line 115
    .line 116
    iget-object v0, v0, LI/d;->d:[Ljava/lang/Object;

    .line 117
    .line 118
    move v11, v4

    .line 119
    :goto_3
    aget-object v16, v0, v11

    .line 120
    .line 121
    move-object/from16 v5, v16

    .line 122
    .line 123
    check-cast v5, LG/u;

    .line 124
    .line 125
    invoke-interface {v2, v5}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    add-int/lit8 v11, v11, 0x1

    .line 129
    .line 130
    if-lt v11, v10, :cond_3

    .line 131
    .line 132
    goto :goto_4

    .line 133
    :cond_3
    const/4 v5, 0x1

    .line 134
    goto :goto_3

    .line 135
    :catchall_2
    move-exception v0

    .line 136
    goto/16 :goto_2d

    .line 137
    .line 138
    :cond_4
    :goto_4
    iget-object v0, v6, LG/z0;->h:LI/d;

    .line 139
    .line 140
    invoke-virtual {v0}, LI/d;->g()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 141
    .line 142
    .line 143
    :try_start_7
    monitor-exit v9

    .line 144
    invoke-virtual {v12}, Lj/C;->b()V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v13}, Lj/C;->b()V

    .line 148
    .line 149
    .line 150
    :goto_5
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    const/4 v5, 0x2

    .line 155
    if-eqz v0, :cond_5

    .line 156
    .line 157
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    if-nez v0, :cond_6

    .line 162
    .line 163
    :cond_5
    move-object v5, v6

    .line 164
    move-object/from16 v24, v12

    .line 165
    .line 166
    move-object/from16 v25, v13

    .line 167
    .line 168
    goto/16 :goto_1d

    .line 169
    .line 170
    :cond_6
    invoke-interface {v14}, Ljava/util/Collection;->isEmpty()Z

    .line 171
    .line 172
    .line 173
    move-result v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 174
    const/4 v7, 0x6

    .line 175
    if-nez v0, :cond_9

    .line 176
    .line 177
    :try_start_8
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 178
    .line 179
    .line 180
    move-result v0

    .line 181
    move v9, v4

    .line 182
    :goto_6
    if-ge v9, v0, :cond_7

    .line 183
    .line 184
    invoke-interface {v14, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 185
    .line 186
    .line 187
    move-result-object v10

    .line 188
    check-cast v10, LG/u;

    .line 189
    .line 190
    invoke-virtual {v15, v10}, Lj/C;->a(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    add-int/lit8 v9, v9, 0x1

    .line 194
    .line 195
    goto :goto_6

    .line 196
    :catchall_3
    move-exception v0

    .line 197
    goto :goto_a

    .line 198
    :catch_0
    move-exception v0

    .line 199
    goto :goto_8

    .line 200
    :cond_7
    invoke-interface {v14}, Ljava/util/List;->size()I

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    move v9, v4

    .line 205
    :goto_7
    if-ge v9, v0, :cond_8

    .line 206
    .line 207
    invoke-interface {v14, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 208
    .line 209
    .line 210
    move-result-object v10

    .line 211
    check-cast v10, LG/u;

    .line 212
    .line 213
    invoke-virtual {v10}, LG/u;->d()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 214
    .line 215
    .line 216
    add-int/lit8 v9, v9, 0x1

    .line 217
    .line 218
    goto :goto_7

    .line 219
    :cond_8
    :try_start_9
    invoke-interface {v14}, Ljava/util/List;->clear()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 220
    .line 221
    .line 222
    goto :goto_b

    .line 223
    :catchall_4
    move-exception v0

    .line 224
    goto/16 :goto_2e

    .line 225
    .line 226
    :goto_8
    :try_start_a
    invoke-static {v6, v0, v4, v7}, LG/z0;->A(LG/z0;Ljava/lang/Exception;ZI)V

    .line 227
    .line 228
    .line 229
    move-object v7, v2

    .line 230
    move-object v9, v14

    .line 231
    move-object v10, v3

    .line 232
    move-object v11, v15

    .line 233
    invoke-static/range {v6 .. v13}, LG/y0;->f(LG/z0;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lj/C;Lj/C;Lj/C;Lj/C;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 234
    .line 235
    .line 236
    :try_start_b
    invoke-interface {v14}, Ljava/util/List;->clear()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 237
    .line 238
    .line 239
    :goto_9
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 240
    .line 241
    .line 242
    goto/16 :goto_2b

    .line 243
    .line 244
    :goto_a
    :try_start_c
    invoke-interface {v14}, Ljava/util/List;->clear()V

    .line 245
    .line 246
    .line 247
    throw v0

    .line 248
    :cond_9
    :goto_b
    invoke-virtual {v3}, Lj/C;->h()Z

    .line 249
    .line 250
    .line 251
    move-result v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 252
    const-wide/16 v16, 0xff

    .line 253
    .line 254
    const/4 v11, 0x7

    .line 255
    const-wide v18, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    const/16 v4, 0x8

    .line 261
    .line 262
    if-eqz v0, :cond_f

    .line 263
    .line 264
    :try_start_d
    invoke-virtual {v15, v3}, Lj/C;->i(Lj/C;)V

    .line 265
    .line 266
    .line 267
    iget-object v0, v3, Lj/C;->b:[Ljava/lang/Object;

    .line 268
    .line 269
    iget-object v7, v3, Lj/C;->a:[J

    .line 270
    .line 271
    array-length v9, v7
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_3
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 272
    sub-int/2addr v9, v5

    .line 273
    move-object/from16 v23, v6

    .line 274
    .line 275
    if-ltz v9, :cond_d

    .line 276
    .line 277
    const/4 v10, 0x0

    .line 278
    :goto_c
    :try_start_e
    aget-wide v5, v7, v10
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_2
    .catchall {:try_start_e .. :try_end_e} :catchall_5

    .line 279
    .line 280
    move-object/from16 v24, v12

    .line 281
    .line 282
    move-object/from16 v25, v13

    .line 283
    .line 284
    not-long v12, v5

    .line 285
    shl-long/2addr v12, v11

    .line 286
    and-long/2addr v12, v5

    .line 287
    and-long v12, v12, v18

    .line 288
    .line 289
    cmp-long v12, v12, v18

    .line 290
    .line 291
    if-eqz v12, :cond_c

    .line 292
    .line 293
    sub-int v12, v10, v9

    .line 294
    .line 295
    not-int v12, v12

    .line 296
    ushr-int/lit8 v12, v12, 0x1f

    .line 297
    .line 298
    rsub-int/lit8 v12, v12, 0x8

    .line 299
    .line 300
    const/4 v13, 0x0

    .line 301
    :goto_d
    if-ge v13, v12, :cond_b

    .line 302
    .line 303
    and-long v26, v5, v16

    .line 304
    .line 305
    const-wide/16 v20, 0x80

    .line 306
    .line 307
    cmp-long v26, v26, v20

    .line 308
    .line 309
    if-gez v26, :cond_a

    .line 310
    .line 311
    shl-int/lit8 v26, v10, 0x3

    .line 312
    .line 313
    add-int v26, v26, v13

    .line 314
    .line 315
    :try_start_f
    aget-object v26, v0, v26

    .line 316
    .line 317
    check-cast v26, LG/u;

    .line 318
    .line 319
    invoke-virtual/range {v26 .. v26}, LG/u;->f()V
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_1
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    .line 320
    .line 321
    .line 322
    goto :goto_f

    .line 323
    :goto_e
    move-object/from16 v5, v23

    .line 324
    .line 325
    const/4 v4, 0x0

    .line 326
    const/4 v6, 0x6

    .line 327
    goto :goto_11

    .line 328
    :catchall_5
    move-exception v0

    .line 329
    goto :goto_12

    .line 330
    :catch_1
    move-exception v0

    .line 331
    goto :goto_e

    .line 332
    :cond_a
    :goto_f
    shr-long/2addr v5, v4

    .line 333
    add-int/lit8 v13, v13, 0x1

    .line 334
    .line 335
    goto :goto_d

    .line 336
    :cond_b
    if-ne v12, v4, :cond_e

    .line 337
    .line 338
    :cond_c
    if-eq v10, v9, :cond_e

    .line 339
    .line 340
    add-int/lit8 v10, v10, 0x1

    .line 341
    .line 342
    move-object/from16 v12, v24

    .line 343
    .line 344
    move-object/from16 v13, v25

    .line 345
    .line 346
    goto :goto_c

    .line 347
    :catch_2
    move-exception v0

    .line 348
    :goto_10
    move-object/from16 v24, v12

    .line 349
    .line 350
    move-object/from16 v25, v13

    .line 351
    .line 352
    goto :goto_e

    .line 353
    :cond_d
    move-object/from16 v24, v12

    .line 354
    .line 355
    move-object/from16 v25, v13

    .line 356
    .line 357
    :cond_e
    :try_start_10
    invoke-virtual {v3}, Lj/C;->b()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_4

    .line 358
    .line 359
    .line 360
    move-object/from16 v5, v23

    .line 361
    .line 362
    goto :goto_13

    .line 363
    :catch_3
    move-exception v0

    .line 364
    move-object/from16 v23, v6

    .line 365
    .line 366
    goto :goto_10

    .line 367
    :goto_11
    :try_start_11
    invoke-static {v5, v0, v4, v6}, LG/z0;->A(LG/z0;Ljava/lang/Exception;ZI)V

    .line 368
    .line 369
    .line 370
    move-object v6, v5

    .line 371
    move-object v7, v2

    .line 372
    move-object v9, v14

    .line 373
    move-object v10, v3

    .line 374
    move-object v11, v15

    .line 375
    move-object/from16 v12, v24

    .line 376
    .line 377
    move-object/from16 v13, v25

    .line 378
    .line 379
    invoke-static/range {v6 .. v13}, LG/y0;->f(LG/z0;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lj/C;Lj/C;Lj/C;Lj/C;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_5

    .line 380
    .line 381
    .line 382
    :try_start_12
    invoke-virtual {v3}, Lj/C;->b()V

    .line 383
    .line 384
    .line 385
    goto/16 :goto_9

    .line 386
    .line 387
    :goto_12
    invoke-virtual {v3}, Lj/C;->b()V

    .line 388
    .line 389
    .line 390
    throw v0

    .line 391
    :cond_f
    move-object v5, v6

    .line 392
    move-object/from16 v24, v12

    .line 393
    .line 394
    move-object/from16 v25, v13

    .line 395
    .line 396
    :goto_13
    invoke-virtual {v15}, Lj/C;->h()Z

    .line 397
    .line 398
    .line 399
    move-result v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_4

    .line 400
    if-eqz v0, :cond_15

    .line 401
    .line 402
    :try_start_13
    iget-object v0, v15, Lj/C;->b:[Ljava/lang/Object;

    .line 403
    .line 404
    iget-object v6, v15, Lj/C;->a:[J

    .line 405
    .line 406
    array-length v7, v6

    .line 407
    const/4 v9, 0x2

    .line 408
    sub-int/2addr v7, v9

    .line 409
    if-ltz v7, :cond_13

    .line 410
    .line 411
    const/4 v9, 0x0

    .line 412
    :goto_14
    aget-wide v12, v6, v9
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_5
    .catchall {:try_start_13 .. :try_end_13} :catchall_6

    .line 413
    .line 414
    move-object/from16 v23, v5

    .line 415
    .line 416
    not-long v4, v12

    .line 417
    shl-long/2addr v4, v11

    .line 418
    and-long/2addr v4, v12

    .line 419
    and-long v4, v4, v18

    .line 420
    .line 421
    cmp-long v4, v4, v18

    .line 422
    .line 423
    if-eqz v4, :cond_12

    .line 424
    .line 425
    sub-int v4, v9, v7

    .line 426
    .line 427
    not-int v4, v4

    .line 428
    ushr-int/lit8 v4, v4, 0x1f

    .line 429
    .line 430
    const/16 v5, 0x8

    .line 431
    .line 432
    rsub-int/lit8 v4, v4, 0x8

    .line 433
    .line 434
    const/4 v5, 0x0

    .line 435
    :goto_15
    if-ge v5, v4, :cond_11

    .line 436
    .line 437
    and-long v26, v12, v16

    .line 438
    .line 439
    const-wide/16 v20, 0x80

    .line 440
    .line 441
    cmp-long v22, v26, v20

    .line 442
    .line 443
    if-gez v22, :cond_10

    .line 444
    .line 445
    shl-int/lit8 v22, v9, 0x3

    .line 446
    .line 447
    add-int v22, v22, v5

    .line 448
    .line 449
    :try_start_14
    aget-object v22, v0, v22

    .line 450
    .line 451
    check-cast v22, LG/u;

    .line 452
    .line 453
    invoke-virtual/range {v22 .. v22}, LG/u;->g()V
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_4
    .catchall {:try_start_14 .. :try_end_14} :catchall_6

    .line 454
    .line 455
    .line 456
    :cond_10
    const/16 v10, 0x8

    .line 457
    .line 458
    goto :goto_18

    .line 459
    :goto_16
    move-object/from16 v5, v23

    .line 460
    .line 461
    :goto_17
    const/4 v4, 0x0

    .line 462
    const/4 v6, 0x6

    .line 463
    goto :goto_1a

    .line 464
    :catchall_6
    move-exception v0

    .line 465
    goto :goto_1b

    .line 466
    :catch_4
    move-exception v0

    .line 467
    goto :goto_16

    .line 468
    :goto_18
    shr-long/2addr v12, v10

    .line 469
    add-int/lit8 v5, v5, 0x1

    .line 470
    .line 471
    goto :goto_15

    .line 472
    :cond_11
    const/16 v10, 0x8

    .line 473
    .line 474
    const-wide/16 v20, 0x80

    .line 475
    .line 476
    if-ne v4, v10, :cond_14

    .line 477
    .line 478
    goto :goto_19

    .line 479
    :cond_12
    const/16 v10, 0x8

    .line 480
    .line 481
    const-wide/16 v20, 0x80

    .line 482
    .line 483
    :goto_19
    if-eq v9, v7, :cond_14

    .line 484
    .line 485
    add-int/lit8 v9, v9, 0x1

    .line 486
    .line 487
    move v4, v10

    .line 488
    move-object/from16 v5, v23

    .line 489
    .line 490
    goto :goto_14

    .line 491
    :catch_5
    move-exception v0

    .line 492
    move-object/from16 v23, v5

    .line 493
    .line 494
    goto :goto_17

    .line 495
    :cond_13
    move-object/from16 v23, v5

    .line 496
    .line 497
    :cond_14
    :try_start_15
    invoke-virtual {v15}, Lj/C;->b()V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_4

    .line 498
    .line 499
    .line 500
    move-object/from16 v5, v23

    .line 501
    .line 502
    goto :goto_1c

    .line 503
    :goto_1a
    :try_start_16
    invoke-static {v5, v0, v4, v6}, LG/z0;->A(LG/z0;Ljava/lang/Exception;ZI)V

    .line 504
    .line 505
    .line 506
    move-object v6, v5

    .line 507
    move-object v7, v2

    .line 508
    move-object v9, v14

    .line 509
    move-object v10, v3

    .line 510
    move-object v11, v15

    .line 511
    move-object/from16 v12, v24

    .line 512
    .line 513
    move-object/from16 v13, v25

    .line 514
    .line 515
    invoke-static/range {v6 .. v13}, LG/y0;->f(LG/z0;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lj/C;Lj/C;Lj/C;Lj/C;)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_6

    .line 516
    .line 517
    .line 518
    :try_start_17
    invoke-virtual {v15}, Lj/C;->b()V

    .line 519
    .line 520
    .line 521
    goto/16 :goto_9

    .line 522
    .line 523
    :goto_1b
    invoke-virtual {v15}, Lj/C;->b()V

    .line 524
    .line 525
    .line 526
    throw v0

    .line 527
    :cond_15
    :goto_1c
    iget-object v2, v5, LG/z0;->b:Ljava/lang/Object;

    .line 528
    .line 529
    monitor-enter v2
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_4

    .line 530
    :try_start_18
    invoke-virtual {v5}, LG/z0;->t()LM1/e;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_7

    .line 531
    .line 532
    .line 533
    :try_start_19
    monitor-exit v2

    .line 534
    invoke-static {}, LQ/p;->k()LQ/i;

    .line 535
    .line 536
    .line 537
    move-result-object v0

    .line 538
    invoke-virtual {v0}, LQ/i;->m()V

    .line 539
    .line 540
    .line 541
    invoke-virtual/range {v25 .. v25}, Lj/C;->b()V

    .line 542
    .line 543
    .line 544
    invoke-virtual/range {v24 .. v24}, Lj/C;->b()V

    .line 545
    .line 546
    .line 547
    const/4 v0, 0x0

    .line 548
    iput-object v0, v5, LG/z0;->n:Ljava/util/LinkedHashSet;

    .line 549
    .line 550
    goto/16 :goto_9

    .line 551
    .line 552
    :catchall_7
    move-exception v0

    .line 553
    move-object v3, v0

    .line 554
    monitor-exit v2

    .line 555
    throw v3
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_4

    .line 556
    :goto_1d
    :try_start_1a
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 557
    .line 558
    .line 559
    move-result v0

    .line 560
    move v6, v4

    .line 561
    :goto_1e
    if-ge v6, v0, :cond_17

    .line 562
    .line 563
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v9

    .line 567
    check-cast v9, LG/u;
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_8
    .catchall {:try_start_1a .. :try_end_1a} :catchall_8

    .line 568
    .line 569
    move-object/from16 v12, v24

    .line 570
    .line 571
    :try_start_1b
    invoke-static {v5, v9, v12}, LG/z0;->p(LG/z0;LG/u;Lj/C;)LG/u;

    .line 572
    .line 573
    .line 574
    move-result-object v10

    .line 575
    if-eqz v10, :cond_16

    .line 576
    .line 577
    invoke-interface {v14, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z
    :try_end_1b
    .catch Ljava/lang/Exception; {:try_start_1b .. :try_end_1b} :catch_6
    .catchall {:try_start_1b .. :try_end_1b} :catchall_8

    .line 578
    .line 579
    .line 580
    :cond_16
    move-object/from16 v13, v25

    .line 581
    .line 582
    goto :goto_21

    .line 583
    :catchall_8
    move-exception v0

    .line 584
    goto/16 :goto_2c

    .line 585
    .line 586
    :catch_6
    move-exception v0

    .line 587
    :goto_1f
    move-object/from16 v13, v25

    .line 588
    .line 589
    :goto_20
    const/4 v4, 0x1

    .line 590
    const/4 v6, 0x2

    .line 591
    goto/16 :goto_2a

    .line 592
    .line 593
    :goto_21
    :try_start_1c
    invoke-virtual {v13, v9}, Lj/C;->a(Ljava/lang/Object;)Z
    :try_end_1c
    .catch Ljava/lang/Exception; {:try_start_1c .. :try_end_1c} :catch_7
    .catchall {:try_start_1c .. :try_end_1c} :catchall_8

    .line 594
    .line 595
    .line 596
    add-int/lit8 v6, v6, 0x1

    .line 597
    .line 598
    move-object/from16 v24, v12

    .line 599
    .line 600
    move-object/from16 v25, v13

    .line 601
    .line 602
    goto :goto_1e

    .line 603
    :catch_7
    move-exception v0

    .line 604
    goto :goto_20

    .line 605
    :catch_8
    move-exception v0

    .line 606
    move-object/from16 v12, v24

    .line 607
    .line 608
    goto :goto_1f

    .line 609
    :cond_17
    move-object/from16 v12, v24

    .line 610
    .line 611
    move-object/from16 v13, v25

    .line 612
    .line 613
    :try_start_1d
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 614
    .line 615
    .line 616
    invoke-virtual {v12}, Lj/C;->h()Z

    .line 617
    .line 618
    .line 619
    move-result v0

    .line 620
    if-nez v0, :cond_18

    .line 621
    .line 622
    iget-object v0, v5, LG/z0;->h:LI/d;

    .line 623
    .line 624
    invoke-virtual {v0}, LI/d;->l()Z

    .line 625
    .line 626
    .line 627
    move-result v0

    .line 628
    if-eqz v0, :cond_1e

    .line 629
    .line 630
    :cond_18
    iget-object v6, v5, LG/z0;->b:Ljava/lang/Object;

    .line 631
    .line 632
    monitor-enter v6
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_4

    .line 633
    :try_start_1e
    invoke-virtual {v5}, LG/z0;->w()Ljava/util/List;

    .line 634
    .line 635
    .line 636
    move-result-object v0

    .line 637
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 638
    .line 639
    .line 640
    move-result v9

    .line 641
    move v10, v4

    .line 642
    :goto_22
    if-ge v10, v9, :cond_1a

    .line 643
    .line 644
    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 645
    .line 646
    .line 647
    move-result-object v11

    .line 648
    check-cast v11, LG/u;

    .line 649
    .line 650
    invoke-virtual {v13, v11}, Lj/C;->c(Ljava/lang/Object;)Z

    .line 651
    .line 652
    .line 653
    move-result v16

    .line 654
    if-nez v16, :cond_19

    .line 655
    .line 656
    invoke-virtual {v11, v7}, LG/u;->t(Ljava/util/Set;)Z

    .line 657
    .line 658
    .line 659
    move-result v16

    .line 660
    if-eqz v16, :cond_19

    .line 661
    .line 662
    invoke-interface {v2, v11}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 663
    .line 664
    .line 665
    goto :goto_23

    .line 666
    :catchall_9
    move-exception v0

    .line 667
    goto/16 :goto_29

    .line 668
    .line 669
    :cond_19
    :goto_23
    add-int/lit8 v10, v10, 0x1

    .line 670
    .line 671
    goto :goto_22

    .line 672
    :cond_1a
    iget-object v0, v5, LG/z0;->h:LI/d;

    .line 673
    .line 674
    iget v9, v0, LI/d;->f:I

    .line 675
    .line 676
    move v10, v4

    .line 677
    move v11, v10

    .line 678
    :goto_24
    if-ge v10, v9, :cond_1d

    .line 679
    .line 680
    iget-object v4, v0, LI/d;->d:[Ljava/lang/Object;

    .line 681
    .line 682
    aget-object v4, v4, v10

    .line 683
    .line 684
    check-cast v4, LG/u;

    .line 685
    .line 686
    invoke-virtual {v13, v4}, Lj/C;->c(Ljava/lang/Object;)Z

    .line 687
    .line 688
    .line 689
    move-result v16

    .line 690
    if-nez v16, :cond_1b

    .line 691
    .line 692
    invoke-interface {v2, v4}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 693
    .line 694
    .line 695
    move-result v16

    .line 696
    if-nez v16, :cond_1b

    .line 697
    .line 698
    invoke-interface {v2, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 699
    .line 700
    .line 701
    add-int/lit8 v11, v11, 0x1

    .line 702
    .line 703
    goto :goto_25

    .line 704
    :cond_1b
    if-lez v11, :cond_1c

    .line 705
    .line 706
    iget-object v4, v0, LI/d;->d:[Ljava/lang/Object;

    .line 707
    .line 708
    sub-int v16, v10, v11

    .line 709
    .line 710
    aget-object v17, v4, v10

    .line 711
    .line 712
    aput-object v17, v4, v16

    .line 713
    .line 714
    :cond_1c
    :goto_25
    add-int/lit8 v10, v10, 0x1

    .line 715
    .line 716
    const/4 v4, 0x0

    .line 717
    goto :goto_24

    .line 718
    :cond_1d
    iget-object v4, v0, LI/d;->d:[Ljava/lang/Object;

    .line 719
    .line 720
    sub-int v10, v9, v11

    .line 721
    .line 722
    invoke-static {v4, v10, v9}, Ls1/k;->x0([Ljava/lang/Object;II)V

    .line 723
    .line 724
    .line 725
    iput v10, v0, LI/d;->f:I
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_9

    .line 726
    .line 727
    :try_start_1f
    monitor-exit v6

    .line 728
    :cond_1e
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 729
    .line 730
    .line 731
    move-result v0
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_4

    .line 732
    if-eqz v0, :cond_20

    .line 733
    .line 734
    :try_start_20
    invoke-static {v8, v5}, LG/y0;->g(Ljava/util/List;LG/z0;)V

    .line 735
    .line 736
    .line 737
    :goto_26
    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    .line 738
    .line 739
    .line 740
    move-result v0

    .line 741
    if-nez v0, :cond_20

    .line 742
    .line 743
    invoke-virtual {v5, v8, v12}, LG/z0;->y(Ljava/util/List;Lj/C;)Ljava/util/List;

    .line 744
    .line 745
    .line 746
    move-result-object v0

    .line 747
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 748
    .line 749
    .line 750
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 751
    .line 752
    .line 753
    move-result-object v0

    .line 754
    :goto_27
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 755
    .line 756
    .line 757
    move-result v4

    .line 758
    if-eqz v4, :cond_1f

    .line 759
    .line 760
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 761
    .line 762
    .line 763
    move-result-object v4

    .line 764
    invoke-virtual {v3, v4}, Lj/C;->d(Ljava/lang/Object;)I

    .line 765
    .line 766
    .line 767
    move-result v6

    .line 768
    iget-object v9, v3, Lj/C;->b:[Ljava/lang/Object;

    .line 769
    .line 770
    aput-object v4, v9, v6

    .line 771
    .line 772
    goto :goto_27

    .line 773
    :cond_1f
    invoke-static {v8, v5}, LG/y0;->g(Ljava/util/List;LG/z0;)V
    :try_end_20
    .catch Ljava/lang/Exception; {:try_start_20 .. :try_end_20} :catch_9
    .catchall {:try_start_20 .. :try_end_20} :catchall_4

    .line 774
    .line 775
    .line 776
    goto :goto_26

    .line 777
    :catch_9
    move-exception v0

    .line 778
    const/4 v4, 0x1

    .line 779
    const/4 v6, 0x2

    .line 780
    goto :goto_28

    .line 781
    :cond_20
    move-object v6, v5

    .line 782
    const/4 v4, 0x0

    .line 783
    goto/16 :goto_5

    .line 784
    .line 785
    :goto_28
    :try_start_21
    invoke-static {v5, v0, v4, v6}, LG/z0;->A(LG/z0;Ljava/lang/Exception;ZI)V

    .line 786
    .line 787
    .line 788
    move-object v6, v5

    .line 789
    move-object v7, v2

    .line 790
    move-object v9, v14

    .line 791
    move-object v10, v3

    .line 792
    move-object v11, v15

    .line 793
    invoke-static/range {v6 .. v13}, LG/y0;->f(LG/z0;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lj/C;Lj/C;Lj/C;Lj/C;)V

    .line 794
    .line 795
    .line 796
    goto/16 :goto_9

    .line 797
    .line 798
    :goto_29
    monitor-exit v6

    .line 799
    throw v0
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_4

    .line 800
    :goto_2a
    :try_start_22
    invoke-static {v5, v0, v4, v6}, LG/z0;->A(LG/z0;Ljava/lang/Exception;ZI)V

    .line 801
    .line 802
    .line 803
    move-object v6, v5

    .line 804
    move-object v7, v2

    .line 805
    move-object v9, v14

    .line 806
    move-object v10, v3

    .line 807
    move-object v11, v15

    .line 808
    invoke-static/range {v6 .. v13}, LG/y0;->f(LG/z0;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lj/C;Lj/C;Lj/C;Lj/C;)V
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_8

    .line 809
    .line 810
    .line 811
    :try_start_23
    invoke-interface {v2}, Ljava/util/List;->clear()V
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_4

    .line 812
    .line 813
    .line 814
    goto/16 :goto_9

    .line 815
    .line 816
    :goto_2b
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 817
    .line 818
    return-object v0

    .line 819
    :goto_2c
    :try_start_24
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 820
    .line 821
    .line 822
    throw v0

    .line 823
    :goto_2d
    monitor-exit v9

    .line 824
    throw v0
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_4

    .line 825
    :goto_2e
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 826
    .line 827
    .line 828
    throw v0

    .line 829
    :catchall_a
    move-exception v0

    .line 830
    move-object v2, v0

    .line 831
    monitor-exit v4

    .line 832
    throw v2
.end method
