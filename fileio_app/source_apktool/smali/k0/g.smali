.class public final Lk0/g;
.super Lk0/h;
.source "SourceFile"


# instance fields
.field public final b:LS/p;

.field public final c:LL/m;

.field public final d:Lj/m;

.field public e:Lq0/Z;

.field public f:Lk0/i;

.field public g:Z

.field public h:Z

.field public i:Z


# direct methods
.method public constructor <init>(LS/p;)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lk0/h;-><init>(I)V

    .line 3
    .line 4
    .line 5
    iput-object p1, p0, Lk0/g;->b:LS/p;

    .line 6
    .line 7
    new-instance p1, LL/m;

    .line 8
    .line 9
    const/4 v0, 0x2

    .line 10
    invoke-direct {p1, v0}, LL/m;-><init>(I)V

    .line 11
    .line 12
    .line 13
    new-array v1, v0, [J

    .line 14
    .line 15
    iput-object v1, p1, LL/m;->c:Ljava/lang/Object;

    .line 16
    .line 17
    iput-object p1, p0, Lk0/g;->c:LL/m;

    .line 18
    .line 19
    new-instance p1, Lj/m;

    .line 20
    .line 21
    invoke-direct {p1, v0}, Lj/m;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p0, Lk0/g;->d:Lj/m;

    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    iput-boolean p1, p0, Lk0/g;->h:Z

    .line 28
    .line 29
    iput-boolean p1, p0, Lk0/g;->i:Z

    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final a(Lj/m;Lo0/p;Ly/s;Z)Z
    .locals 41

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    move-object/from16 v3, p3

    .line 8
    .line 9
    invoke-super/range {p0 .. p4}, Lk0/h;->a(Lj/m;Lo0/p;Ly/s;Z)Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    iget-object v5, v0, Lk0/g;->b:LS/p;

    .line 14
    .line 15
    iget-boolean v6, v5, LS/p;->p:Z

    .line 16
    .line 17
    const/4 v7, 0x1

    .line 18
    if-nez v6, :cond_0

    .line 19
    .line 20
    return v7

    .line 21
    :cond_0
    const/4 v8, 0x0

    .line 22
    :goto_0
    if-eqz v5, :cond_8

    .line 23
    .line 24
    instance-of v10, v5, Lq0/k0;

    .line 25
    .line 26
    const/16 v11, 0x10

    .line 27
    .line 28
    if-eqz v10, :cond_1

    .line 29
    .line 30
    check-cast v5, Lq0/k0;

    .line 31
    .line 32
    invoke-static {v5, v11}, Lq0/f;->r(Lq0/l;I)Lq0/Z;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    iput-object v5, v0, Lk0/g;->e:Lq0/Z;

    .line 37
    .line 38
    goto :goto_3

    .line 39
    :cond_1
    iget v10, v5, LS/p;->f:I

    .line 40
    .line 41
    and-int/2addr v10, v11

    .line 42
    if-eqz v10, :cond_7

    .line 43
    .line 44
    instance-of v10, v5, Lq0/m;

    .line 45
    .line 46
    if-eqz v10, :cond_7

    .line 47
    .line 48
    move-object v10, v5

    .line 49
    check-cast v10, Lq0/m;

    .line 50
    .line 51
    iget-object v10, v10, Lq0/m;->r:LS/p;

    .line 52
    .line 53
    const/4 v9, 0x0

    .line 54
    :goto_1
    if-eqz v10, :cond_6

    .line 55
    .line 56
    iget v12, v10, LS/p;->f:I

    .line 57
    .line 58
    and-int/2addr v12, v11

    .line 59
    if-eqz v12, :cond_5

    .line 60
    .line 61
    add-int/lit8 v9, v9, 0x1

    .line 62
    .line 63
    if-ne v9, v7, :cond_2

    .line 64
    .line 65
    move-object v5, v10

    .line 66
    goto :goto_2

    .line 67
    :cond_2
    if-nez v8, :cond_3

    .line 68
    .line 69
    new-instance v8, LI/d;

    .line 70
    .line 71
    new-array v12, v11, [LS/p;

    .line 72
    .line 73
    invoke-direct {v8, v12}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 74
    .line 75
    .line 76
    :cond_3
    if-eqz v5, :cond_4

    .line 77
    .line 78
    invoke-virtual {v8, v5}, LI/d;->b(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    const/4 v5, 0x0

    .line 82
    :cond_4
    invoke-virtual {v8, v10}, LI/d;->b(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_5
    :goto_2
    iget-object v10, v10, LS/p;->i:LS/p;

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_6
    if-ne v9, v7, :cond_7

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_7
    :goto_3
    invoke-static {v8}, Lq0/f;->f(LI/d;)LS/p;

    .line 92
    .line 93
    .line 94
    move-result-object v5

    .line 95
    goto :goto_0

    .line 96
    :cond_8
    invoke-virtual/range {p1 .. p1}, Lj/m;->c()I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    const/4 v8, 0x0

    .line 101
    :goto_4
    iget-object v10, v0, Lk0/g;->d:Lj/m;

    .line 102
    .line 103
    iget-object v11, v0, Lk0/g;->c:LL/m;

    .line 104
    .line 105
    if-ge v8, v5, :cond_e

    .line 106
    .line 107
    invoke-virtual {v1, v8}, Lj/m;->a(I)J

    .line 108
    .line 109
    .line 110
    move-result-wide v12

    .line 111
    invoke-virtual {v1, v8}, Lj/m;->d(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v14

    .line 115
    check-cast v14, Lk0/s;

    .line 116
    .line 117
    invoke-virtual {v11, v12, v13}, LL/m;->b(J)Z

    .line 118
    .line 119
    .line 120
    move-result v11

    .line 121
    if-eqz v11, :cond_d

    .line 122
    .line 123
    iget-wide v6, v14, Lk0/s;->g:J

    .line 124
    .line 125
    invoke-static {v6, v7}, LY/c;->f(J)Z

    .line 126
    .line 127
    .line 128
    move-result v11

    .line 129
    if-eqz v11, :cond_d

    .line 130
    .line 131
    move-object/from16 v16, v10

    .line 132
    .line 133
    iget-wide v9, v14, Lk0/s;->c:J

    .line 134
    .line 135
    invoke-static {v9, v10}, LY/c;->f(J)Z

    .line 136
    .line 137
    .line 138
    move-result v11

    .line 139
    if-eqz v11, :cond_d

    .line 140
    .line 141
    new-instance v11, Ljava/util/ArrayList;

    .line 142
    .line 143
    iget-object v15, v14, Lk0/s;->k:Ljava/util/ArrayList;

    .line 144
    .line 145
    sget-object v17, Ls1/t;->d:Ls1/t;

    .line 146
    .line 147
    if-nez v15, :cond_9

    .line 148
    .line 149
    move-object/from16 v15, v17

    .line 150
    .line 151
    :cond_9
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 152
    .line 153
    .line 154
    move-result v15

    .line 155
    invoke-direct {v11, v15}, Ljava/util/ArrayList;-><init>(I)V

    .line 156
    .line 157
    .line 158
    iget-object v15, v14, Lk0/s;->k:Ljava/util/ArrayList;

    .line 159
    .line 160
    move/from16 v37, v5

    .line 161
    .line 162
    if-nez v15, :cond_a

    .line 163
    .line 164
    move-object/from16 v15, v17

    .line 165
    .line 166
    :cond_a
    invoke-interface {v15}, Ljava/util/List;->size()I

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    move/from16 v38, v4

    .line 171
    .line 172
    const/4 v4, 0x0

    .line 173
    :goto_5
    if-ge v4, v5, :cond_c

    .line 174
    .line 175
    invoke-interface {v15, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v17

    .line 179
    move/from16 v18, v5

    .line 180
    .line 181
    move-object/from16 v5, v17

    .line 182
    .line 183
    check-cast v5, Lk0/d;

    .line 184
    .line 185
    move-wide/from16 v39, v12

    .line 186
    .line 187
    iget-wide v12, v5, Lk0/d;->b:J

    .line 188
    .line 189
    invoke-static {v12, v13}, LY/c;->f(J)Z

    .line 190
    .line 191
    .line 192
    move-result v17

    .line 193
    if-eqz v17, :cond_b

    .line 194
    .line 195
    move-object/from16 v17, v15

    .line 196
    .line 197
    new-instance v15, Lk0/d;

    .line 198
    .line 199
    iget-object v3, v0, Lk0/g;->e:Lq0/Z;

    .line 200
    .line 201
    invoke-static {v3}, LD1/i;->b(Ljava/lang/Object;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v3, v2, v12, v13}, Lq0/Z;->Q0(Lo0/p;J)J

    .line 205
    .line 206
    .line 207
    move-result-wide v22

    .line 208
    iget-wide v12, v5, Lk0/d;->a:J

    .line 209
    .line 210
    move v3, v8

    .line 211
    move-wide/from16 v26, v9

    .line 212
    .line 213
    iget-wide v8, v5, Lk0/d;->c:J

    .line 214
    .line 215
    move-object/from16 v19, v15

    .line 216
    .line 217
    move-wide/from16 v20, v12

    .line 218
    .line 219
    move-wide/from16 v24, v8

    .line 220
    .line 221
    invoke-direct/range {v19 .. v25}, Lk0/d;-><init>(JJJ)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    goto :goto_6

    .line 228
    :cond_b
    move v3, v8

    .line 229
    move-wide/from16 v26, v9

    .line 230
    .line 231
    move-object/from16 v17, v15

    .line 232
    .line 233
    :goto_6
    add-int/lit8 v4, v4, 0x1

    .line 234
    .line 235
    move v8, v3

    .line 236
    move-object/from16 v15, v17

    .line 237
    .line 238
    move/from16 v5, v18

    .line 239
    .line 240
    move-wide/from16 v9, v26

    .line 241
    .line 242
    move-wide/from16 v12, v39

    .line 243
    .line 244
    move-object/from16 v3, p3

    .line 245
    .line 246
    goto :goto_5

    .line 247
    :cond_c
    move v3, v8

    .line 248
    move-wide/from16 v26, v9

    .line 249
    .line 250
    move-wide/from16 v39, v12

    .line 251
    .line 252
    iget-object v4, v0, Lk0/g;->e:Lq0/Z;

    .line 253
    .line 254
    invoke-static {v4}, LD1/i;->b(Ljava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    invoke-virtual {v4, v2, v6, v7}, Lq0/Z;->Q0(Lo0/p;J)J

    .line 258
    .line 259
    .line 260
    move-result-wide v28

    .line 261
    iget-object v4, v0, Lk0/g;->e:Lq0/Z;

    .line 262
    .line 263
    invoke-static {v4}, LD1/i;->b(Ljava/lang/Object;)V

    .line 264
    .line 265
    .line 266
    move-wide/from16 v5, v26

    .line 267
    .line 268
    invoke-virtual {v4, v2, v5, v6}, Lq0/Z;->Q0(Lo0/p;J)J

    .line 269
    .line 270
    .line 271
    move-result-wide v22

    .line 272
    new-instance v4, Lk0/s;

    .line 273
    .line 274
    move-object/from16 v17, v4

    .line 275
    .line 276
    iget-wide v5, v14, Lk0/s;->j:J

    .line 277
    .line 278
    move-wide/from16 v33, v5

    .line 279
    .line 280
    iget-wide v5, v14, Lk0/s;->l:J

    .line 281
    .line 282
    move-wide/from16 v35, v5

    .line 283
    .line 284
    iget-wide v5, v14, Lk0/s;->a:J

    .line 285
    .line 286
    move-wide/from16 v18, v5

    .line 287
    .line 288
    iget-wide v5, v14, Lk0/s;->b:J

    .line 289
    .line 290
    move-wide/from16 v20, v5

    .line 291
    .line 292
    iget-boolean v5, v14, Lk0/s;->d:Z

    .line 293
    .line 294
    move/from16 v24, v5

    .line 295
    .line 296
    iget v5, v14, Lk0/s;->e:F

    .line 297
    .line 298
    move/from16 v25, v5

    .line 299
    .line 300
    iget-wide v5, v14, Lk0/s;->f:J

    .line 301
    .line 302
    move-wide/from16 v26, v5

    .line 303
    .line 304
    iget-boolean v5, v14, Lk0/s;->h:Z

    .line 305
    .line 306
    move/from16 v30, v5

    .line 307
    .line 308
    iget v5, v14, Lk0/s;->i:I

    .line 309
    .line 310
    move/from16 v31, v5

    .line 311
    .line 312
    move-object/from16 v32, v11

    .line 313
    .line 314
    invoke-direct/range {v17 .. v36}, Lk0/s;-><init>(JJJZFJJZILjava/util/ArrayList;JJ)V

    .line 315
    .line 316
    .line 317
    iget-object v5, v14, Lk0/s;->m:Lk0/c;

    .line 318
    .line 319
    iput-object v5, v4, Lk0/s;->m:Lk0/c;

    .line 320
    .line 321
    move-object/from16 v5, v16

    .line 322
    .line 323
    move-wide/from16 v6, v39

    .line 324
    .line 325
    invoke-virtual {v5, v6, v7, v4}, Lj/m;->b(JLjava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    goto :goto_7

    .line 329
    :cond_d
    move/from16 v38, v4

    .line 330
    .line 331
    move/from16 v37, v5

    .line 332
    .line 333
    move v3, v8

    .line 334
    :goto_7
    add-int/lit8 v8, v3, 0x1

    .line 335
    .line 336
    move-object/from16 v3, p3

    .line 337
    .line 338
    move/from16 v5, v37

    .line 339
    .line 340
    move/from16 v4, v38

    .line 341
    .line 342
    const/4 v7, 0x1

    .line 343
    goto/16 :goto_4

    .line 344
    .line 345
    :cond_e
    move/from16 v38, v4

    .line 346
    .line 347
    move-object v5, v10

    .line 348
    invoke-virtual {v5}, Lj/m;->c()I

    .line 349
    .line 350
    .line 351
    move-result v2

    .line 352
    if-nez v2, :cond_f

    .line 353
    .line 354
    const/4 v2, 0x0

    .line 355
    iput v2, v11, LL/m;->b:I

    .line 356
    .line 357
    iget-object v1, v0, Lk0/h;->a:LI/d;

    .line 358
    .line 359
    invoke-virtual {v1}, LI/d;->g()V

    .line 360
    .line 361
    .line 362
    const/4 v2, 0x1

    .line 363
    return v2

    .line 364
    :cond_f
    const/4 v2, 0x1

    .line 365
    iget v3, v11, LL/m;->b:I

    .line 366
    .line 367
    sub-int/2addr v3, v2

    .line 368
    :goto_8
    const/4 v2, -0x1

    .line 369
    if-ge v2, v3, :cond_15

    .line 370
    .line 371
    iget-object v2, v11, LL/m;->c:Ljava/lang/Object;

    .line 372
    .line 373
    check-cast v2, [J

    .line 374
    .line 375
    aget-wide v6, v2, v3

    .line 376
    .line 377
    iget-boolean v2, v1, Lj/m;->d:Z

    .line 378
    .line 379
    if-eqz v2, :cond_13

    .line 380
    .line 381
    iget v2, v1, Lj/m;->g:I

    .line 382
    .line 383
    iget-object v4, v1, Lj/m;->e:[J

    .line 384
    .line 385
    iget-object v8, v1, Lj/m;->f:[Ljava/lang/Object;

    .line 386
    .line 387
    const/4 v9, 0x0

    .line 388
    const/4 v10, 0x0

    .line 389
    :goto_9
    if-ge v10, v2, :cond_12

    .line 390
    .line 391
    aget-object v12, v8, v10

    .line 392
    .line 393
    sget-object v13, Lj/n;->a:Ljava/lang/Object;

    .line 394
    .line 395
    if-eq v12, v13, :cond_11

    .line 396
    .line 397
    if-eq v10, v9, :cond_10

    .line 398
    .line 399
    aget-wide v13, v4, v10

    .line 400
    .line 401
    aput-wide v13, v4, v9

    .line 402
    .line 403
    aput-object v12, v8, v9

    .line 404
    .line 405
    const/4 v12, 0x0

    .line 406
    aput-object v12, v8, v10

    .line 407
    .line 408
    goto :goto_a

    .line 409
    :cond_10
    const/4 v12, 0x0

    .line 410
    :goto_a
    add-int/lit8 v9, v9, 0x1

    .line 411
    .line 412
    goto :goto_b

    .line 413
    :cond_11
    const/4 v12, 0x0

    .line 414
    :goto_b
    add-int/lit8 v10, v10, 0x1

    .line 415
    .line 416
    goto :goto_9

    .line 417
    :cond_12
    const/4 v10, 0x0

    .line 418
    const/4 v12, 0x0

    .line 419
    iput-boolean v10, v1, Lj/m;->d:Z

    .line 420
    .line 421
    iput v9, v1, Lj/m;->g:I

    .line 422
    .line 423
    goto :goto_c

    .line 424
    :cond_13
    const/4 v12, 0x0

    .line 425
    :goto_c
    iget-object v2, v1, Lj/m;->e:[J

    .line 426
    .line 427
    iget v4, v1, Lj/m;->g:I

    .line 428
    .line 429
    invoke-static {v2, v4, v6, v7}, Lk/a;->b([JIJ)I

    .line 430
    .line 431
    .line 432
    move-result v2

    .line 433
    if-ltz v2, :cond_14

    .line 434
    .line 435
    goto :goto_d

    .line 436
    :cond_14
    invoke-virtual {v11, v3}, LL/m;->c(I)V

    .line 437
    .line 438
    .line 439
    :goto_d
    add-int/lit8 v3, v3, -0x1

    .line 440
    .line 441
    goto :goto_8

    .line 442
    :cond_15
    const/4 v12, 0x0

    .line 443
    new-instance v1, Ljava/util/ArrayList;

    .line 444
    .line 445
    invoke-virtual {v5}, Lj/m;->c()I

    .line 446
    .line 447
    .line 448
    move-result v2

    .line 449
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 450
    .line 451
    .line 452
    invoke-virtual {v5}, Lj/m;->c()I

    .line 453
    .line 454
    .line 455
    move-result v2

    .line 456
    const/4 v3, 0x0

    .line 457
    :goto_e
    if-ge v3, v2, :cond_16

    .line 458
    .line 459
    invoke-virtual {v5, v3}, Lj/m;->d(I)Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object v4

    .line 463
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 464
    .line 465
    .line 466
    add-int/lit8 v3, v3, 0x1

    .line 467
    .line 468
    goto :goto_e

    .line 469
    :cond_16
    new-instance v2, Lk0/i;

    .line 470
    .line 471
    move-object/from16 v3, p3

    .line 472
    .line 473
    invoke-direct {v2, v1, v3}, Lk0/i;-><init>(Ljava/util/List;Ly/s;)V

    .line 474
    .line 475
    .line 476
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 477
    .line 478
    .line 479
    move-result v4

    .line 480
    const/4 v5, 0x0

    .line 481
    :goto_f
    if-ge v5, v4, :cond_18

    .line 482
    .line 483
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 484
    .line 485
    .line 486
    move-result-object v6

    .line 487
    move-object v7, v6

    .line 488
    check-cast v7, Lk0/s;

    .line 489
    .line 490
    iget-wide v7, v7, Lk0/s;->a:J

    .line 491
    .line 492
    invoke-virtual {v3, v7, v8}, Ly/s;->m(J)Z

    .line 493
    .line 494
    .line 495
    move-result v7

    .line 496
    if-eqz v7, :cond_17

    .line 497
    .line 498
    goto :goto_10

    .line 499
    :cond_17
    add-int/lit8 v5, v5, 0x1

    .line 500
    .line 501
    goto :goto_f

    .line 502
    :cond_18
    move-object v6, v12

    .line 503
    :goto_10
    check-cast v6, Lk0/s;

    .line 504
    .line 505
    const/4 v1, 0x3

    .line 506
    if-eqz v6, :cond_20

    .line 507
    .line 508
    iget-boolean v3, v6, Lk0/s;->d:Z

    .line 509
    .line 510
    if-nez p4, :cond_1a

    .line 511
    .line 512
    const/4 v4, 0x0

    .line 513
    iput-boolean v4, v0, Lk0/g;->h:Z

    .line 514
    .line 515
    :cond_19
    const/4 v6, 0x1

    .line 516
    goto :goto_11

    .line 517
    :cond_1a
    const/4 v4, 0x0

    .line 518
    iget-boolean v5, v0, Lk0/g;->h:Z

    .line 519
    .line 520
    if-nez v5, :cond_19

    .line 521
    .line 522
    if-nez v3, :cond_1b

    .line 523
    .line 524
    iget-boolean v5, v6, Lk0/s;->h:Z

    .line 525
    .line 526
    if-eqz v5, :cond_19

    .line 527
    .line 528
    :cond_1b
    iget-object v5, v0, Lk0/g;->e:Lq0/Z;

    .line 529
    .line 530
    invoke-static {v5}, LD1/i;->b(Ljava/lang/Object;)V

    .line 531
    .line 532
    .line 533
    iget-wide v7, v5, Lo0/M;->f:J

    .line 534
    .line 535
    invoke-static {v6, v7, v8}, Lk0/q;->f(Lk0/s;J)Z

    .line 536
    .line 537
    .line 538
    move-result v5

    .line 539
    const/4 v6, 0x1

    .line 540
    xor-int/2addr v5, v6

    .line 541
    iput-boolean v5, v0, Lk0/g;->h:Z

    .line 542
    .line 543
    :goto_11
    iget-boolean v5, v0, Lk0/g;->h:Z

    .line 544
    .line 545
    iget-boolean v7, v0, Lk0/g;->g:Z

    .line 546
    .line 547
    const/4 v8, 0x5

    .line 548
    const/4 v9, 0x4

    .line 549
    if-eq v5, v7, :cond_1e

    .line 550
    .line 551
    iget v5, v2, Lk0/i;->c:I

    .line 552
    .line 553
    invoke-static {v5, v1}, Lk0/q;->d(II)Z

    .line 554
    .line 555
    .line 556
    move-result v5

    .line 557
    if-nez v5, :cond_1c

    .line 558
    .line 559
    iget v5, v2, Lk0/i;->c:I

    .line 560
    .line 561
    invoke-static {v5, v9}, Lk0/q;->d(II)Z

    .line 562
    .line 563
    .line 564
    move-result v5

    .line 565
    if-nez v5, :cond_1c

    .line 566
    .line 567
    iget v5, v2, Lk0/i;->c:I

    .line 568
    .line 569
    invoke-static {v5, v8}, Lk0/q;->d(II)Z

    .line 570
    .line 571
    .line 572
    move-result v5

    .line 573
    if-eqz v5, :cond_1e

    .line 574
    .line 575
    :cond_1c
    iget-boolean v3, v0, Lk0/g;->h:Z

    .line 576
    .line 577
    if-eqz v3, :cond_1d

    .line 578
    .line 579
    move v8, v9

    .line 580
    :cond_1d
    iput v8, v2, Lk0/i;->c:I

    .line 581
    .line 582
    goto :goto_12

    .line 583
    :cond_1e
    iget v5, v2, Lk0/i;->c:I

    .line 584
    .line 585
    invoke-static {v5, v9}, Lk0/q;->d(II)Z

    .line 586
    .line 587
    .line 588
    move-result v5

    .line 589
    if-eqz v5, :cond_1f

    .line 590
    .line 591
    iget-boolean v5, v0, Lk0/g;->g:Z

    .line 592
    .line 593
    if-eqz v5, :cond_1f

    .line 594
    .line 595
    iget-boolean v5, v0, Lk0/g;->i:Z

    .line 596
    .line 597
    if-nez v5, :cond_1f

    .line 598
    .line 599
    iput v1, v2, Lk0/i;->c:I

    .line 600
    .line 601
    goto :goto_12

    .line 602
    :cond_1f
    iget v5, v2, Lk0/i;->c:I

    .line 603
    .line 604
    invoke-static {v5, v8}, Lk0/q;->d(II)Z

    .line 605
    .line 606
    .line 607
    move-result v5

    .line 608
    if-eqz v5, :cond_21

    .line 609
    .line 610
    iget-boolean v5, v0, Lk0/g;->h:Z

    .line 611
    .line 612
    if-eqz v5, :cond_21

    .line 613
    .line 614
    if-eqz v3, :cond_21

    .line 615
    .line 616
    iput v1, v2, Lk0/i;->c:I

    .line 617
    .line 618
    goto :goto_12

    .line 619
    :cond_20
    const/4 v4, 0x0

    .line 620
    const/4 v6, 0x1

    .line 621
    :cond_21
    :goto_12
    if-nez v38, :cond_25

    .line 622
    .line 623
    iget v3, v2, Lk0/i;->c:I

    .line 624
    .line 625
    invoke-static {v3, v1}, Lk0/q;->d(II)Z

    .line 626
    .line 627
    .line 628
    move-result v1

    .line 629
    if-eqz v1, :cond_25

    .line 630
    .line 631
    iget-object v1, v0, Lk0/g;->f:Lk0/i;

    .line 632
    .line 633
    if-eqz v1, :cond_25

    .line 634
    .line 635
    iget-object v1, v1, Lk0/i;->a:Ljava/lang/Object;

    .line 636
    .line 637
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 638
    .line 639
    .line 640
    move-result v3

    .line 641
    iget-object v5, v2, Lk0/i;->a:Ljava/lang/Object;

    .line 642
    .line 643
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 644
    .line 645
    .line 646
    move-result v7

    .line 647
    if-eq v3, v7, :cond_22

    .line 648
    .line 649
    goto :goto_14

    .line 650
    :cond_22
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 651
    .line 652
    .line 653
    move-result v3

    .line 654
    move v7, v4

    .line 655
    :goto_13
    if-ge v7, v3, :cond_24

    .line 656
    .line 657
    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 658
    .line 659
    .line 660
    move-result-object v8

    .line 661
    check-cast v8, Lk0/s;

    .line 662
    .line 663
    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    move-result-object v9

    .line 667
    check-cast v9, Lk0/s;

    .line 668
    .line 669
    iget-wide v10, v8, Lk0/s;->c:J

    .line 670
    .line 671
    iget-wide v8, v9, Lk0/s;->c:J

    .line 672
    .line 673
    invoke-static {v10, v11, v8, v9}, LY/c;->b(JJ)Z

    .line 674
    .line 675
    .line 676
    move-result v8

    .line 677
    if-nez v8, :cond_23

    .line 678
    .line 679
    goto :goto_14

    .line 680
    :cond_23
    add-int/lit8 v7, v7, 0x1

    .line 681
    .line 682
    goto :goto_13

    .line 683
    :cond_24
    move v7, v4

    .line 684
    goto :goto_15

    .line 685
    :cond_25
    :goto_14
    move v7, v6

    .line 686
    :goto_15
    iput-object v2, v0, Lk0/g;->f:Lk0/i;

    .line 687
    .line 688
    return v7
.end method

.method public final c(Ly/s;)V
    .locals 13

    .line 1
    invoke-super {p0, p1}, Lk0/h;->c(Ly/s;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lk0/g;->f:Lk0/i;

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    iget-boolean v1, p0, Lk0/g;->h:Z

    .line 10
    .line 11
    iput-boolean v1, p0, Lk0/g;->g:Z

    .line 12
    .line 13
    iget-object v1, v0, Lk0/i;->a:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    const/4 v3, 0x0

    .line 20
    move v4, v3

    .line 21
    :goto_0
    if-ge v4, v2, :cond_5

    .line 22
    .line 23
    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v5

    .line 27
    check-cast v5, Lk0/s;

    .line 28
    .line 29
    iget-boolean v6, v5, Lk0/s;->d:Z

    .line 30
    .line 31
    iget-wide v7, v5, Lk0/s;->a:J

    .line 32
    .line 33
    invoke-virtual {p1, v7, v8}, Ly/s;->m(J)Z

    .line 34
    .line 35
    .line 36
    move-result v5

    .line 37
    iget-boolean v9, p0, Lk0/g;->h:Z

    .line 38
    .line 39
    if-nez v6, :cond_1

    .line 40
    .line 41
    if-eqz v5, :cond_2

    .line 42
    .line 43
    :cond_1
    if-nez v6, :cond_4

    .line 44
    .line 45
    if-nez v9, :cond_4

    .line 46
    .line 47
    :cond_2
    iget-object v5, p0, Lk0/g;->c:LL/m;

    .line 48
    .line 49
    iget v6, v5, LL/m;->b:I

    .line 50
    .line 51
    move v9, v3

    .line 52
    :goto_1
    if-ge v9, v6, :cond_4

    .line 53
    .line 54
    iget-object v10, v5, LL/m;->c:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v10, [J

    .line 57
    .line 58
    aget-wide v11, v10, v9

    .line 59
    .line 60
    cmp-long v10, v7, v11

    .line 61
    .line 62
    if-nez v10, :cond_3

    .line 63
    .line 64
    invoke-virtual {v5, v9}, LL/m;->c(I)V

    .line 65
    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    add-int/lit8 v9, v9, 0x1

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_4
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_5
    iput-boolean v3, p0, Lk0/g;->h:Z

    .line 75
    .line 76
    iget p1, v0, Lk0/i;->c:I

    .line 77
    .line 78
    const/4 v0, 0x5

    .line 79
    invoke-static {p1, v0}, Lk0/q;->d(II)Z

    .line 80
    .line 81
    .line 82
    move-result p1

    .line 83
    iput-boolean p1, p0, Lk0/g;->i:Z

    .line 84
    .line 85
    return-void
.end method

.method public final f()V
    .locals 9

    .line 1
    iget-object v0, p0, Lk0/h;->a:LI/d;

    .line 2
    .line 3
    iget v1, v0, LI/d;->f:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-lez v1, :cond_1

    .line 8
    .line 9
    iget-object v0, v0, LI/d;->d:[Ljava/lang/Object;

    .line 10
    .line 11
    move v4, v3

    .line 12
    :cond_0
    aget-object v5, v0, v4

    .line 13
    .line 14
    check-cast v5, Lk0/g;

    .line 15
    .line 16
    invoke-virtual {v5}, Lk0/g;->f()V

    .line 17
    .line 18
    .line 19
    add-int/2addr v4, v2

    .line 20
    if-lt v4, v1, :cond_0

    .line 21
    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    iget-object v1, p0, Lk0/g;->b:LS/p;

    .line 24
    .line 25
    move-object v4, v0

    .line 26
    :goto_0
    if-eqz v1, :cond_9

    .line 27
    .line 28
    instance-of v5, v1, Lq0/k0;

    .line 29
    .line 30
    if-eqz v5, :cond_2

    .line 31
    .line 32
    check-cast v1, Lq0/k0;

    .line 33
    .line 34
    invoke-interface {v1}, Lq0/k0;->N()V

    .line 35
    .line 36
    .line 37
    goto :goto_3

    .line 38
    :cond_2
    iget v5, v1, LS/p;->f:I

    .line 39
    .line 40
    const/16 v6, 0x10

    .line 41
    .line 42
    and-int/2addr v5, v6

    .line 43
    if-eqz v5, :cond_8

    .line 44
    .line 45
    instance-of v5, v1, Lq0/m;

    .line 46
    .line 47
    if-eqz v5, :cond_8

    .line 48
    .line 49
    move-object v5, v1

    .line 50
    check-cast v5, Lq0/m;

    .line 51
    .line 52
    iget-object v5, v5, Lq0/m;->r:LS/p;

    .line 53
    .line 54
    move v7, v3

    .line 55
    :goto_1
    if-eqz v5, :cond_7

    .line 56
    .line 57
    iget v8, v5, LS/p;->f:I

    .line 58
    .line 59
    and-int/2addr v8, v6

    .line 60
    if-eqz v8, :cond_6

    .line 61
    .line 62
    add-int/lit8 v7, v7, 0x1

    .line 63
    .line 64
    if-ne v7, v2, :cond_3

    .line 65
    .line 66
    move-object v1, v5

    .line 67
    goto :goto_2

    .line 68
    :cond_3
    if-nez v4, :cond_4

    .line 69
    .line 70
    new-instance v4, LI/d;

    .line 71
    .line 72
    new-array v8, v6, [LS/p;

    .line 73
    .line 74
    invoke-direct {v4, v8}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_4
    if-eqz v1, :cond_5

    .line 78
    .line 79
    invoke-virtual {v4, v1}, LI/d;->b(Ljava/lang/Object;)V

    .line 80
    .line 81
    .line 82
    move-object v1, v0

    .line 83
    :cond_5
    invoke-virtual {v4, v5}, LI/d;->b(Ljava/lang/Object;)V

    .line 84
    .line 85
    .line 86
    :cond_6
    :goto_2
    iget-object v5, v5, LS/p;->i:LS/p;

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_7
    if-ne v7, v2, :cond_8

    .line 90
    .line 91
    goto :goto_0

    .line 92
    :cond_8
    :goto_3
    invoke-static {v4}, Lq0/f;->f(LI/d;)LS/p;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    goto :goto_0

    .line 97
    :cond_9
    return-void
.end method

.method public final g(Ly/s;)Z
    .locals 14

    .line 1
    iget-object v0, p0, Lk0/g;->d:Lj/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj/m;->c()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    move v1, v3

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v1, v2

    .line 14
    :goto_0
    const/4 v4, 0x0

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    :goto_1
    move v3, v2

    .line 18
    goto/16 :goto_6

    .line 19
    .line 20
    :cond_1
    iget-object v1, p0, Lk0/g;->b:LS/p;

    .line 21
    .line 22
    iget-boolean v5, v1, LS/p;->p:Z

    .line 23
    .line 24
    if-nez v5, :cond_2

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    iget-object v5, p0, Lk0/g;->f:Lk0/i;

    .line 28
    .line 29
    invoke-static {v5}, LD1/i;->b(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object v6, p0, Lk0/g;->e:Lq0/Z;

    .line 33
    .line 34
    invoke-static {v6}, LD1/i;->b(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    iget-wide v6, v6, Lo0/M;->f:J

    .line 38
    .line 39
    move-object v8, v1

    .line 40
    move-object v9, v4

    .line 41
    :goto_2
    if-eqz v8, :cond_a

    .line 42
    .line 43
    instance-of v10, v8, Lq0/k0;

    .line 44
    .line 45
    if-eqz v10, :cond_3

    .line 46
    .line 47
    check-cast v8, Lq0/k0;

    .line 48
    .line 49
    sget-object v10, Lk0/j;->f:Lk0/j;

    .line 50
    .line 51
    invoke-interface {v8, v5, v10, v6, v7}, Lq0/k0;->W(Lk0/i;Lk0/j;J)V

    .line 52
    .line 53
    .line 54
    goto :goto_5

    .line 55
    :cond_3
    iget v10, v8, LS/p;->f:I

    .line 56
    .line 57
    const/16 v11, 0x10

    .line 58
    .line 59
    and-int/2addr v10, v11

    .line 60
    if-eqz v10, :cond_9

    .line 61
    .line 62
    instance-of v10, v8, Lq0/m;

    .line 63
    .line 64
    if-eqz v10, :cond_9

    .line 65
    .line 66
    move-object v10, v8

    .line 67
    check-cast v10, Lq0/m;

    .line 68
    .line 69
    iget-object v10, v10, Lq0/m;->r:LS/p;

    .line 70
    .line 71
    move v12, v2

    .line 72
    :goto_3
    if-eqz v10, :cond_8

    .line 73
    .line 74
    iget v13, v10, LS/p;->f:I

    .line 75
    .line 76
    and-int/2addr v13, v11

    .line 77
    if-eqz v13, :cond_7

    .line 78
    .line 79
    add-int/lit8 v12, v12, 0x1

    .line 80
    .line 81
    if-ne v12, v3, :cond_4

    .line 82
    .line 83
    move-object v8, v10

    .line 84
    goto :goto_4

    .line 85
    :cond_4
    if-nez v9, :cond_5

    .line 86
    .line 87
    new-instance v9, LI/d;

    .line 88
    .line 89
    new-array v13, v11, [LS/p;

    .line 90
    .line 91
    invoke-direct {v9, v13}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_5
    if-eqz v8, :cond_6

    .line 95
    .line 96
    invoke-virtual {v9, v8}, LI/d;->b(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    move-object v8, v4

    .line 100
    :cond_6
    invoke-virtual {v9, v10}, LI/d;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_7
    :goto_4
    iget-object v10, v10, LS/p;->i:LS/p;

    .line 104
    .line 105
    goto :goto_3

    .line 106
    :cond_8
    if-ne v12, v3, :cond_9

    .line 107
    .line 108
    goto :goto_2

    .line 109
    :cond_9
    :goto_5
    invoke-static {v9}, Lq0/f;->f(LI/d;)LS/p;

    .line 110
    .line 111
    .line 112
    move-result-object v8

    .line 113
    goto :goto_2

    .line 114
    :cond_a
    iget-boolean v1, v1, LS/p;->p:Z

    .line 115
    .line 116
    if-eqz v1, :cond_c

    .line 117
    .line 118
    iget-object v1, p0, Lk0/h;->a:LI/d;

    .line 119
    .line 120
    iget v5, v1, LI/d;->f:I

    .line 121
    .line 122
    if-lez v5, :cond_c

    .line 123
    .line 124
    iget-object v1, v1, LI/d;->d:[Ljava/lang/Object;

    .line 125
    .line 126
    move v6, v2

    .line 127
    :cond_b
    aget-object v7, v1, v6

    .line 128
    .line 129
    check-cast v7, Lk0/g;

    .line 130
    .line 131
    invoke-virtual {v7, p1}, Lk0/g;->g(Ly/s;)Z

    .line 132
    .line 133
    .line 134
    add-int/2addr v6, v3

    .line 135
    if-lt v6, v5, :cond_b

    .line 136
    .line 137
    :cond_c
    :goto_6
    invoke-virtual {p0, p1}, Lk0/g;->c(Ly/s;)V

    .line 138
    .line 139
    .line 140
    iget p1, v0, Lj/m;->g:I

    .line 141
    .line 142
    iget-object v1, v0, Lj/m;->f:[Ljava/lang/Object;

    .line 143
    .line 144
    move v5, v2

    .line 145
    :goto_7
    if-ge v5, p1, :cond_d

    .line 146
    .line 147
    aput-object v4, v1, v5

    .line 148
    .line 149
    add-int/lit8 v5, v5, 0x1

    .line 150
    .line 151
    goto :goto_7

    .line 152
    :cond_d
    iput v2, v0, Lj/m;->g:I

    .line 153
    .line 154
    iput-boolean v2, v0, Lj/m;->d:Z

    .line 155
    .line 156
    iput-object v4, p0, Lk0/g;->e:Lq0/Z;

    .line 157
    .line 158
    return v3
.end method

.method public final h(Ly/s;Z)Z
    .locals 13

    .line 1
    iget-object v0, p0, Lk0/g;->d:Lj/m;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj/m;->c()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x1

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    move v0, v2

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v1

    .line 14
    :goto_0
    if-eqz v0, :cond_1

    .line 15
    .line 16
    goto/16 :goto_9

    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lk0/g;->b:LS/p;

    .line 19
    .line 20
    iget-boolean v3, v0, LS/p;->p:Z

    .line 21
    .line 22
    if-nez v3, :cond_2

    .line 23
    .line 24
    goto/16 :goto_9

    .line 25
    .line 26
    :cond_2
    iget-object v3, p0, Lk0/g;->f:Lk0/i;

    .line 27
    .line 28
    invoke-static {v3}, LD1/i;->b(Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    iget-object v4, p0, Lk0/g;->e:Lq0/Z;

    .line 32
    .line 33
    invoke-static {v4}, LD1/i;->b(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-wide v4, v4, Lo0/M;->f:J

    .line 37
    .line 38
    const/4 v6, 0x0

    .line 39
    move-object v7, v0

    .line 40
    move-object v8, v6

    .line 41
    :goto_1
    const/16 v9, 0x10

    .line 42
    .line 43
    if-eqz v7, :cond_a

    .line 44
    .line 45
    instance-of v10, v7, Lq0/k0;

    .line 46
    .line 47
    if-eqz v10, :cond_3

    .line 48
    .line 49
    check-cast v7, Lq0/k0;

    .line 50
    .line 51
    sget-object v9, Lk0/j;->d:Lk0/j;

    .line 52
    .line 53
    invoke-interface {v7, v3, v9, v4, v5}, Lq0/k0;->W(Lk0/i;Lk0/j;J)V

    .line 54
    .line 55
    .line 56
    goto :goto_4

    .line 57
    :cond_3
    iget v10, v7, LS/p;->f:I

    .line 58
    .line 59
    and-int/2addr v10, v9

    .line 60
    if-eqz v10, :cond_9

    .line 61
    .line 62
    instance-of v10, v7, Lq0/m;

    .line 63
    .line 64
    if-eqz v10, :cond_9

    .line 65
    .line 66
    move-object v10, v7

    .line 67
    check-cast v10, Lq0/m;

    .line 68
    .line 69
    iget-object v10, v10, Lq0/m;->r:LS/p;

    .line 70
    .line 71
    move v11, v1

    .line 72
    :goto_2
    if-eqz v10, :cond_8

    .line 73
    .line 74
    iget v12, v10, LS/p;->f:I

    .line 75
    .line 76
    and-int/2addr v12, v9

    .line 77
    if-eqz v12, :cond_7

    .line 78
    .line 79
    add-int/lit8 v11, v11, 0x1

    .line 80
    .line 81
    if-ne v11, v2, :cond_4

    .line 82
    .line 83
    move-object v7, v10

    .line 84
    goto :goto_3

    .line 85
    :cond_4
    if-nez v8, :cond_5

    .line 86
    .line 87
    new-instance v8, LI/d;

    .line 88
    .line 89
    new-array v12, v9, [LS/p;

    .line 90
    .line 91
    invoke-direct {v8, v12}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 92
    .line 93
    .line 94
    :cond_5
    if-eqz v7, :cond_6

    .line 95
    .line 96
    invoke-virtual {v8, v7}, LI/d;->b(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    move-object v7, v6

    .line 100
    :cond_6
    invoke-virtual {v8, v10}, LI/d;->b(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_7
    :goto_3
    iget-object v10, v10, LS/p;->i:LS/p;

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_8
    if-ne v11, v2, :cond_9

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_9
    :goto_4
    invoke-static {v8}, Lq0/f;->f(LI/d;)LS/p;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    goto :goto_1

    .line 114
    :cond_a
    iget-boolean v7, v0, LS/p;->p:Z

    .line 115
    .line 116
    if-eqz v7, :cond_c

    .line 117
    .line 118
    iget-object v7, p0, Lk0/h;->a:LI/d;

    .line 119
    .line 120
    iget v8, v7, LI/d;->f:I

    .line 121
    .line 122
    if-lez v8, :cond_c

    .line 123
    .line 124
    iget-object v7, v7, LI/d;->d:[Ljava/lang/Object;

    .line 125
    .line 126
    move v10, v1

    .line 127
    :cond_b
    aget-object v11, v7, v10

    .line 128
    .line 129
    check-cast v11, Lk0/g;

    .line 130
    .line 131
    iget-object v12, p0, Lk0/g;->e:Lq0/Z;

    .line 132
    .line 133
    invoke-static {v12}, LD1/i;->b(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v11, p1, p2}, Lk0/g;->h(Ly/s;Z)Z

    .line 137
    .line 138
    .line 139
    add-int/2addr v10, v2

    .line 140
    if-lt v10, v8, :cond_b

    .line 141
    .line 142
    :cond_c
    iget-boolean p1, v0, LS/p;->p:Z

    .line 143
    .line 144
    if-eqz p1, :cond_14

    .line 145
    .line 146
    move-object p1, v6

    .line 147
    :goto_5
    if-eqz v0, :cond_14

    .line 148
    .line 149
    instance-of p2, v0, Lq0/k0;

    .line 150
    .line 151
    if-eqz p2, :cond_d

    .line 152
    .line 153
    check-cast v0, Lq0/k0;

    .line 154
    .line 155
    sget-object p2, Lk0/j;->e:Lk0/j;

    .line 156
    .line 157
    invoke-interface {v0, v3, p2, v4, v5}, Lq0/k0;->W(Lk0/i;Lk0/j;J)V

    .line 158
    .line 159
    .line 160
    goto :goto_8

    .line 161
    :cond_d
    iget p2, v0, LS/p;->f:I

    .line 162
    .line 163
    and-int/2addr p2, v9

    .line 164
    if-eqz p2, :cond_13

    .line 165
    .line 166
    instance-of p2, v0, Lq0/m;

    .line 167
    .line 168
    if-eqz p2, :cond_13

    .line 169
    .line 170
    move-object p2, v0

    .line 171
    check-cast p2, Lq0/m;

    .line 172
    .line 173
    iget-object p2, p2, Lq0/m;->r:LS/p;

    .line 174
    .line 175
    move v7, v1

    .line 176
    :goto_6
    if-eqz p2, :cond_12

    .line 177
    .line 178
    iget v8, p2, LS/p;->f:I

    .line 179
    .line 180
    and-int/2addr v8, v9

    .line 181
    if-eqz v8, :cond_11

    .line 182
    .line 183
    add-int/lit8 v7, v7, 0x1

    .line 184
    .line 185
    if-ne v7, v2, :cond_e

    .line 186
    .line 187
    move-object v0, p2

    .line 188
    goto :goto_7

    .line 189
    :cond_e
    if-nez p1, :cond_f

    .line 190
    .line 191
    new-instance p1, LI/d;

    .line 192
    .line 193
    new-array v8, v9, [LS/p;

    .line 194
    .line 195
    invoke-direct {p1, v8}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    :cond_f
    if-eqz v0, :cond_10

    .line 199
    .line 200
    invoke-virtual {p1, v0}, LI/d;->b(Ljava/lang/Object;)V

    .line 201
    .line 202
    .line 203
    move-object v0, v6

    .line 204
    :cond_10
    invoke-virtual {p1, p2}, LI/d;->b(Ljava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    :cond_11
    :goto_7
    iget-object p2, p2, LS/p;->i:LS/p;

    .line 208
    .line 209
    goto :goto_6

    .line 210
    :cond_12
    if-ne v7, v2, :cond_13

    .line 211
    .line 212
    goto :goto_5

    .line 213
    :cond_13
    :goto_8
    invoke-static {p1}, Lq0/f;->f(LI/d;)LS/p;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    goto :goto_5

    .line 218
    :cond_14
    move v1, v2

    .line 219
    :goto_9
    return v1
.end method

.method public final i(JLj/x;)V
    .locals 8

    .line 1
    iget-object v0, p0, Lk0/g;->c:LL/m;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, LL/m;->b(J)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_5

    .line 10
    .line 11
    iget-object v1, p3, Lj/x;->a:[Ljava/lang/Object;

    .line 12
    .line 13
    iget v4, p3, Lj/x;->b:I

    .line 14
    .line 15
    move v5, v2

    .line 16
    :goto_0
    if-ge v5, v4, :cond_1

    .line 17
    .line 18
    aget-object v6, v1, v5

    .line 19
    .line 20
    invoke-virtual {p0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    if-eqz v6, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    add-int/lit8 v5, v5, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v5, -0x1

    .line 31
    :goto_1
    if-ltz v5, :cond_2

    .line 32
    .line 33
    move v1, v3

    .line 34
    goto :goto_2

    .line 35
    :cond_2
    move v1, v2

    .line 36
    :goto_2
    if-nez v1, :cond_5

    .line 37
    .line 38
    iget v1, v0, LL/m;->b:I

    .line 39
    .line 40
    move v4, v2

    .line 41
    :goto_3
    if-ge v4, v1, :cond_4

    .line 42
    .line 43
    iget-object v5, v0, LL/m;->c:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v5, [J

    .line 46
    .line 47
    aget-wide v6, v5, v4

    .line 48
    .line 49
    cmp-long v5, p1, v6

    .line 50
    .line 51
    if-nez v5, :cond_3

    .line 52
    .line 53
    invoke-virtual {v0, v4}, LL/m;->c(I)V

    .line 54
    .line 55
    .line 56
    goto :goto_4

    .line 57
    :cond_3
    add-int/lit8 v4, v4, 0x1

    .line 58
    .line 59
    goto :goto_3

    .line 60
    :cond_4
    :goto_4
    iget-object v0, p0, Lk0/g;->d:Lj/m;

    .line 61
    .line 62
    iget-object v1, v0, Lj/m;->e:[J

    .line 63
    .line 64
    iget v4, v0, Lj/m;->g:I

    .line 65
    .line 66
    invoke-static {v1, v4, p1, p2}, Lk/a;->b([JIJ)I

    .line 67
    .line 68
    .line 69
    move-result v1

    .line 70
    if-ltz v1, :cond_5

    .line 71
    .line 72
    iget-object v4, v0, Lj/m;->f:[Ljava/lang/Object;

    .line 73
    .line 74
    aget-object v5, v4, v1

    .line 75
    .line 76
    sget-object v6, Lj/n;->a:Ljava/lang/Object;

    .line 77
    .line 78
    if-eq v5, v6, :cond_5

    .line 79
    .line 80
    aput-object v6, v4, v1

    .line 81
    .line 82
    iput-boolean v3, v0, Lj/m;->d:Z

    .line 83
    .line 84
    :cond_5
    iget-object v0, p0, Lk0/h;->a:LI/d;

    .line 85
    .line 86
    iget v1, v0, LI/d;->f:I

    .line 87
    .line 88
    if-lez v1, :cond_7

    .line 89
    .line 90
    iget-object v0, v0, LI/d;->d:[Ljava/lang/Object;

    .line 91
    .line 92
    :cond_6
    aget-object v4, v0, v2

    .line 93
    .line 94
    check-cast v4, Lk0/g;

    .line 95
    .line 96
    invoke-virtual {v4, p1, p2, p3}, Lk0/g;->i(JLj/x;)V

    .line 97
    .line 98
    .line 99
    add-int/2addr v2, v3

    .line 100
    if-lt v2, v1, :cond_6

    .line 101
    .line 102
    :cond_7
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Node(pointerInputFilter="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lk0/g;->b:LS/p;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", children="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-object v1, p0, Lk0/h;->a:LI/d;

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", pointerIds="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lk0/g;->c:LL/m;

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const/16 v1, 0x29

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method
