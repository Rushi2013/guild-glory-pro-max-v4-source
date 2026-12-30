.class public final Ln/o;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, Ln/o;->e:I

    iput-object p1, p0, Ln/o;->f:Ljava/lang/Object;

    iput-object p2, p0, Ln/o;->g:Ljava/lang/Object;

    iput-object p3, p0, Ln/o;->h:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lu/i;Lq0/Z;Lkotlin/jvm/functions/Function0;)V
    .locals 1

    const/4 v0, 0x6

    iput v0, p0, Ln/o;->e:I

    .line 2
    iput-object p1, p0, Ln/o;->f:Ljava/lang/Object;

    iput-object p2, p0, Ln/o;->g:Ljava/lang/Object;

    check-cast p3, LD1/j;

    iput-object p3, p0, Ln/o;->h:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v2, Lr1/m;->a:Lr1/m;

    .line 5
    .line 6
    iget-object v3, v0, Ln/o;->f:Ljava/lang/Object;

    .line 7
    .line 8
    iget-object v4, v0, Ln/o;->h:Ljava/lang/Object;

    .line 9
    .line 10
    iget-object v5, v0, Ln/o;->g:Ljava/lang/Object;

    .line 11
    .line 12
    const/4 v6, 0x1

    .line 13
    iget v7, v0, Ln/o;->e:I

    .line 14
    .line 15
    packed-switch v7, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    check-cast v5, Lq0/Z;

    .line 19
    .line 20
    check-cast v4, LD1/j;

    .line 21
    .line 22
    check-cast v3, Lu/i;

    .line 23
    .line 24
    invoke-static {v3, v5, v4}, Lu/i;->w0(Lu/i;Lq0/Z;Lkotlin/jvm/functions/Function0;)LY/e;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_1

    .line 29
    .line 30
    iget-object v2, v3, Lu/i;->q:Lp/k;

    .line 31
    .line 32
    iget-wide v3, v2, Lp/k;->y:J

    .line 33
    .line 34
    const-wide/16 v5, 0x0

    .line 35
    .line 36
    invoke-static {v3, v4, v5, v6}, LL0/j;->a(JJ)Z

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    if-nez v3, :cond_0

    .line 41
    .line 42
    iget-wide v3, v2, Lp/k;->y:J

    .line 43
    .line 44
    invoke-virtual {v2, v1, v3, v4}, Lp/k;->A0(LY/e;J)J

    .line 45
    .line 46
    .line 47
    move-result-wide v2

    .line 48
    const-wide v4, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    xor-long/2addr v2, v4

    .line 54
    invoke-virtual {v1, v2, v3}, LY/e;->h(J)LY/e;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 60
    .line 61
    const-string v2, "Expected BringIntoViewRequester to not be used before parents are placed."

    .line 62
    .line 63
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    throw v1

    .line 67
    :cond_1
    const/4 v1, 0x0

    .line 68
    :goto_0
    return-object v1

    .line 69
    :pswitch_0
    check-cast v3, LG/F;

    .line 70
    .line 71
    invoke-virtual {v3}, LG/F;->getValue()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    check-cast v2, Ls/f;

    .line 76
    .line 77
    new-instance v3, LA/l;

    .line 78
    .line 79
    check-cast v5, Ls/u;

    .line 80
    .line 81
    iget-object v7, v5, Ls/u;->d:LC/F;

    .line 82
    .line 83
    iget-object v7, v7, LC/F;->e:Ljava/lang/Object;

    .line 84
    .line 85
    check-cast v7, Lt/v;

    .line 86
    .line 87
    invoke-virtual {v7}, Lt/v;->getValue()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    check-cast v7, LI1/d;

    .line 92
    .line 93
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 94
    .line 95
    .line 96
    iget-object v8, v2, Ls/f;->a:LA/l;

    .line 97
    .line 98
    iget v9, v7, LI1/b;->d:I

    .line 99
    .line 100
    if-ltz v9, :cond_8

    .line 101
    .line 102
    iget v10, v8, LA/l;->d:I

    .line 103
    .line 104
    sub-int/2addr v10, v6

    .line 105
    iget v7, v7, LI1/b;->e:I

    .line 106
    .line 107
    invoke-static {v7, v10}, Ljava/lang/Math;->min(II)I

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    if-ge v7, v9, :cond_2

    .line 112
    .line 113
    sget-object v6, Lj/D;->a:Lj/w;

    .line 114
    .line 115
    const-string v7, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>"

    .line 116
    .line 117
    invoke-static {v6, v7}, LD1/i;->c(Ljava/lang/Object;Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    iput-object v6, v3, LA/l;->e:Ljava/lang/Object;

    .line 121
    .line 122
    new-array v6, v1, [Ljava/lang/Object;

    .line 123
    .line 124
    iput-object v6, v3, LA/l;->f:Ljava/lang/Object;

    .line 125
    .line 126
    iput v1, v3, LA/l;->d:I

    .line 127
    .line 128
    goto/16 :goto_3

    .line 129
    .line 130
    :cond_2
    sub-int v1, v7, v9

    .line 131
    .line 132
    add-int/2addr v1, v6

    .line 133
    new-array v10, v1, [Ljava/lang/Object;

    .line 134
    .line 135
    iput-object v10, v3, LA/l;->f:Ljava/lang/Object;

    .line 136
    .line 137
    iput v9, v3, LA/l;->d:I

    .line 138
    .line 139
    new-instance v10, Lj/w;

    .line 140
    .line 141
    invoke-direct {v10, v1}, Lj/w;-><init>(I)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {v8, v9}, LA/l;->a(I)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v8, v7}, LA/l;->a(I)V

    .line 148
    .line 149
    .line 150
    if-lt v7, v9, :cond_7

    .line 151
    .line 152
    iget-object v1, v8, LA/l;->e:Ljava/lang/Object;

    .line 153
    .line 154
    check-cast v1, LI/d;

    .line 155
    .line 156
    invoke-static {v9, v1}, LY/f;->g(ILI/d;)I

    .line 157
    .line 158
    .line 159
    move-result v8

    .line 160
    iget-object v11, v1, LI/d;->d:[Ljava/lang/Object;

    .line 161
    .line 162
    aget-object v11, v11, v8

    .line 163
    .line 164
    check-cast v11, Lt/h;

    .line 165
    .line 166
    iget v11, v11, Lt/h;->a:I

    .line 167
    .line 168
    :goto_1
    if-gt v11, v7, :cond_6

    .line 169
    .line 170
    iget-object v12, v1, LI/d;->d:[Ljava/lang/Object;

    .line 171
    .line 172
    aget-object v12, v12, v8

    .line 173
    .line 174
    check-cast v12, Lt/h;

    .line 175
    .line 176
    iget-object v13, v12, Lt/h;->c:LF0/n;

    .line 177
    .line 178
    iget-object v13, v13, LF0/n;->b:Ljava/lang/Object;

    .line 179
    .line 180
    check-cast v13, LA/y;

    .line 181
    .line 182
    iget v14, v12, Lt/h;->a:I

    .line 183
    .line 184
    invoke-static {v9, v14}, Ljava/lang/Math;->max(II)I

    .line 185
    .line 186
    .line 187
    move-result v15

    .line 188
    iget v0, v12, Lt/h;->b:I

    .line 189
    .line 190
    add-int/2addr v0, v14

    .line 191
    sub-int/2addr v0, v6

    .line 192
    invoke-static {v7, v0}, Ljava/lang/Math;->min(II)I

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    if-gt v15, v0, :cond_4

    .line 197
    .line 198
    :goto_2
    sub-int v16, v15, v14

    .line 199
    .line 200
    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 201
    .line 202
    .line 203
    move-result-object v6

    .line 204
    invoke-virtual {v13, v6}, LA/y;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 205
    .line 206
    .line 207
    move-result-object v6

    .line 208
    if-nez v6, :cond_3

    .line 209
    .line 210
    new-instance v6, Lt/f;

    .line 211
    .line 212
    invoke-direct {v6, v15}, Lt/f;-><init>(I)V

    .line 213
    .line 214
    .line 215
    :cond_3
    invoke-virtual {v10, v15, v6}, Lj/w;->f(ILjava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    move-object/from16 v16, v1

    .line 219
    .line 220
    iget-object v1, v3, LA/l;->f:Ljava/lang/Object;

    .line 221
    .line 222
    check-cast v1, [Ljava/lang/Object;

    .line 223
    .line 224
    move-object/from16 v17, v13

    .line 225
    .line 226
    iget v13, v3, LA/l;->d:I

    .line 227
    .line 228
    sub-int v13, v15, v13

    .line 229
    .line 230
    aput-object v6, v1, v13

    .line 231
    .line 232
    const/4 v1, 0x1

    .line 233
    if-eq v15, v0, :cond_5

    .line 234
    .line 235
    add-int/2addr v15, v1

    .line 236
    move v6, v1

    .line 237
    move-object/from16 v1, v16

    .line 238
    .line 239
    move-object/from16 v13, v17

    .line 240
    .line 241
    goto :goto_2

    .line 242
    :cond_4
    move-object/from16 v16, v1

    .line 243
    .line 244
    move v1, v6

    .line 245
    :cond_5
    iget v0, v12, Lt/h;->b:I

    .line 246
    .line 247
    add-int/2addr v11, v0

    .line 248
    add-int/2addr v8, v1

    .line 249
    move-object/from16 v0, p0

    .line 250
    .line 251
    move v6, v1

    .line 252
    move-object/from16 v1, v16

    .line 253
    .line 254
    goto :goto_1

    .line 255
    :cond_6
    iput-object v10, v3, LA/l;->e:Ljava/lang/Object;

    .line 256
    .line 257
    :goto_3
    new-instance v0, Ls/h;

    .line 258
    .line 259
    check-cast v4, Ls/c;

    .line 260
    .line 261
    invoke-direct {v0, v5, v2, v4, v3}, Ls/h;-><init>(Ls/u;Ls/f;Ls/c;LA/l;)V

    .line 262
    .line 263
    .line 264
    return-object v0

    .line 265
    :cond_7
    new-instance v0, Ljava/lang/StringBuilder;

    .line 266
    .line 267
    const-string v1, "toIndex ("

    .line 268
    .line 269
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 273
    .line 274
    .line 275
    const-string v1, ") should be not smaller than fromIndex ("

    .line 276
    .line 277
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    const/16 v1, 0x29

    .line 284
    .line 285
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v0

    .line 292
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 293
    .line 294
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 295
    .line 296
    .line 297
    move-result-object v0

    .line 298
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    throw v1

    .line 302
    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 303
    .line 304
    const-string v1, "negative nearestRange.first"

    .line 305
    .line 306
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 307
    .line 308
    .line 309
    throw v0

    .line 310
    :pswitch_1
    check-cast v3, Lr0/a;

    .line 311
    .line 312
    check-cast v5, Lr0/z;

    .line 313
    .line 314
    invoke-virtual {v3, v5}, Landroid/view/View;->removeOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    .line 315
    .line 316
    .line 317
    check-cast v4, LA/s;

    .line 318
    .line 319
    const-string v0, "listener"

    .line 320
    .line 321
    invoke-static {v4, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 322
    .line 323
    .line 324
    invoke-static {v3}, LY/h;->v(Landroid/view/View;)Lb1/a;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    iget-object v0, v0, Lb1/a;->a:Ljava/util/ArrayList;

    .line 329
    .line 330
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    return-object v2

    .line 334
    :pswitch_2
    sget-object v0, Lq0/Z;->H:LZ/L;

    .line 335
    .line 336
    check-cast v5, LZ/p;

    .line 337
    .line 338
    check-cast v4, Lc0/b;

    .line 339
    .line 340
    check-cast v3, Lq0/Z;

    .line 341
    .line 342
    invoke-virtual {v3, v5, v4}, Lq0/Z;->C0(LZ/p;Lc0/b;)V

    .line 343
    .line 344
    .line 345
    return-object v2

    .line 346
    :pswitch_3
    check-cast v3, Lq0/I;

    .line 347
    .line 348
    iget-object v0, v3, Lq0/I;->z:Lq0/K;

    .line 349
    .line 350
    iput v1, v0, Lq0/K;->j:I

    .line 351
    .line 352
    iget-object v0, v0, Lq0/K;->a:Lq0/D;

    .line 353
    .line 354
    invoke-virtual {v0}, Lq0/D;->v()LI/d;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    iget v6, v0, LI/d;->f:I

    .line 359
    .line 360
    const v7, 0x7fffffff

    .line 361
    .line 362
    .line 363
    if-lez v6, :cond_b

    .line 364
    .line 365
    iget-object v0, v0, LI/d;->d:[Ljava/lang/Object;

    .line 366
    .line 367
    move v8, v1

    .line 368
    :cond_9
    aget-object v9, v0, v8

    .line 369
    .line 370
    check-cast v9, Lq0/D;

    .line 371
    .line 372
    iget-object v9, v9, Lq0/D;->z:Lq0/K;

    .line 373
    .line 374
    iget-object v9, v9, Lq0/K;->s:Lq0/I;

    .line 375
    .line 376
    invoke-static {v9}, LD1/i;->b(Ljava/lang/Object;)V

    .line 377
    .line 378
    .line 379
    iget v10, v9, Lq0/I;->k:I

    .line 380
    .line 381
    iput v10, v9, Lq0/I;->j:I

    .line 382
    .line 383
    iput v7, v9, Lq0/I;->k:I

    .line 384
    .line 385
    iget v10, v9, Lq0/I;->l:I

    .line 386
    .line 387
    const/4 v11, 0x2

    .line 388
    if-ne v10, v11, :cond_a

    .line 389
    .line 390
    const/4 v10, 0x3

    .line 391
    iput v10, v9, Lq0/I;->l:I

    .line 392
    .line 393
    :cond_a
    const/4 v9, 0x1

    .line 394
    add-int/2addr v8, v9

    .line 395
    if-lt v8, v6, :cond_9

    .line 396
    .line 397
    :cond_b
    iget-object v0, v3, Lq0/I;->z:Lq0/K;

    .line 398
    .line 399
    iget-object v6, v0, Lq0/K;->a:Lq0/D;

    .line 400
    .line 401
    invoke-virtual {v6}, Lq0/D;->v()LI/d;

    .line 402
    .line 403
    .line 404
    move-result-object v6

    .line 405
    iget v8, v6, LI/d;->f:I

    .line 406
    .line 407
    if-lez v8, :cond_d

    .line 408
    .line 409
    iget-object v6, v6, LI/d;->d:[Ljava/lang/Object;

    .line 410
    .line 411
    move v9, v1

    .line 412
    :cond_c
    aget-object v10, v6, v9

    .line 413
    .line 414
    check-cast v10, Lq0/D;

    .line 415
    .line 416
    iget-object v10, v10, Lq0/D;->z:Lq0/K;

    .line 417
    .line 418
    iget-object v10, v10, Lq0/K;->s:Lq0/I;

    .line 419
    .line 420
    invoke-static {v10}, LD1/i;->b(Ljava/lang/Object;)V

    .line 421
    .line 422
    .line 423
    iget-object v10, v10, Lq0/I;->s:Lq0/E;

    .line 424
    .line 425
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 426
    .line 427
    .line 428
    const/4 v10, 0x1

    .line 429
    add-int/2addr v9, v10

    .line 430
    if-lt v9, v8, :cond_c

    .line 431
    .line 432
    :cond_d
    invoke-virtual {v3}, Lq0/I;->O()Lq0/t;

    .line 433
    .line 434
    .line 435
    move-result-object v6

    .line 436
    iget-object v6, v6, Lq0/t;->N:Lq0/s;

    .line 437
    .line 438
    check-cast v4, Lq0/K;

    .line 439
    .line 440
    if-eqz v6, :cond_f

    .line 441
    .line 442
    iget-boolean v6, v6, Lq0/N;->k:Z

    .line 443
    .line 444
    iget-object v8, v4, Lq0/K;->a:Lq0/D;

    .line 445
    .line 446
    invoke-virtual {v8}, Lq0/D;->n()Ljava/util/List;

    .line 447
    .line 448
    .line 449
    move-result-object v8

    .line 450
    check-cast v8, LI/a;

    .line 451
    .line 452
    iget-object v9, v8, LI/a;->d:LI/d;

    .line 453
    .line 454
    iget v9, v9, LI/d;->f:I

    .line 455
    .line 456
    move v10, v1

    .line 457
    :goto_4
    if-ge v10, v9, :cond_f

    .line 458
    .line 459
    invoke-virtual {v8, v10}, LI/a;->get(I)Ljava/lang/Object;

    .line 460
    .line 461
    .line 462
    move-result-object v11

    .line 463
    check-cast v11, Lq0/D;

    .line 464
    .line 465
    iget-object v11, v11, Lq0/D;->y:LG/t;

    .line 466
    .line 467
    iget-object v11, v11, LG/t;->d:Ljava/lang/Object;

    .line 468
    .line 469
    check-cast v11, Lq0/Z;

    .line 470
    .line 471
    invoke-virtual {v11}, Lq0/Z;->G0()Lq0/O;

    .line 472
    .line 473
    .line 474
    move-result-object v11

    .line 475
    if-nez v11, :cond_e

    .line 476
    .line 477
    :goto_5
    const/4 v11, 0x1

    .line 478
    goto :goto_6

    .line 479
    :cond_e
    iput-boolean v6, v11, Lq0/N;->k:Z

    .line 480
    .line 481
    goto :goto_5

    .line 482
    :goto_6
    add-int/2addr v10, v11

    .line 483
    goto :goto_4

    .line 484
    :cond_f
    check-cast v5, Lq0/s;

    .line 485
    .line 486
    invoke-virtual {v5}, Lq0/O;->r0()Lo0/F;

    .line 487
    .line 488
    .line 489
    move-result-object v5

    .line 490
    invoke-interface {v5}, Lo0/F;->j()V

    .line 491
    .line 492
    .line 493
    invoke-virtual {v3}, Lq0/I;->O()Lq0/t;

    .line 494
    .line 495
    .line 496
    move-result-object v3

    .line 497
    iget-object v3, v3, Lq0/t;->N:Lq0/s;

    .line 498
    .line 499
    if-eqz v3, :cond_11

    .line 500
    .line 501
    iget-object v3, v4, Lq0/K;->a:Lq0/D;

    .line 502
    .line 503
    invoke-virtual {v3}, Lq0/D;->n()Ljava/util/List;

    .line 504
    .line 505
    .line 506
    move-result-object v3

    .line 507
    check-cast v3, LI/a;

    .line 508
    .line 509
    iget-object v4, v3, LI/a;->d:LI/d;

    .line 510
    .line 511
    iget v4, v4, LI/d;->f:I

    .line 512
    .line 513
    move v5, v1

    .line 514
    :goto_7
    if-ge v5, v4, :cond_11

    .line 515
    .line 516
    invoke-virtual {v3, v5}, LI/a;->get(I)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    move-result-object v6

    .line 520
    check-cast v6, Lq0/D;

    .line 521
    .line 522
    iget-object v6, v6, Lq0/D;->y:LG/t;

    .line 523
    .line 524
    iget-object v6, v6, LG/t;->d:Ljava/lang/Object;

    .line 525
    .line 526
    check-cast v6, Lq0/Z;

    .line 527
    .line 528
    invoke-virtual {v6}, Lq0/Z;->G0()Lq0/O;

    .line 529
    .line 530
    .line 531
    move-result-object v6

    .line 532
    if-nez v6, :cond_10

    .line 533
    .line 534
    :goto_8
    const/4 v6, 0x1

    .line 535
    goto :goto_9

    .line 536
    :cond_10
    iput-boolean v1, v6, Lq0/N;->k:Z

    .line 537
    .line 538
    goto :goto_8

    .line 539
    :goto_9
    add-int/2addr v5, v6

    .line 540
    goto :goto_7

    .line 541
    :cond_11
    iget-object v0, v0, Lq0/K;->a:Lq0/D;

    .line 542
    .line 543
    invoke-virtual {v0}, Lq0/D;->v()LI/d;

    .line 544
    .line 545
    .line 546
    move-result-object v3

    .line 547
    iget v4, v3, LI/d;->f:I

    .line 548
    .line 549
    if-lez v4, :cond_14

    .line 550
    .line 551
    iget-object v3, v3, LI/d;->d:[Ljava/lang/Object;

    .line 552
    .line 553
    move v5, v1

    .line 554
    :cond_12
    aget-object v6, v3, v5

    .line 555
    .line 556
    check-cast v6, Lq0/D;

    .line 557
    .line 558
    iget-object v6, v6, Lq0/D;->z:Lq0/K;

    .line 559
    .line 560
    iget-object v6, v6, Lq0/K;->s:Lq0/I;

    .line 561
    .line 562
    invoke-static {v6}, LD1/i;->b(Ljava/lang/Object;)V

    .line 563
    .line 564
    .line 565
    iget v8, v6, Lq0/I;->j:I

    .line 566
    .line 567
    iget v9, v6, Lq0/I;->k:I

    .line 568
    .line 569
    if-eq v8, v9, :cond_13

    .line 570
    .line 571
    if-ne v9, v7, :cond_13

    .line 572
    .line 573
    invoke-virtual {v6}, Lq0/I;->l0()V

    .line 574
    .line 575
    .line 576
    :cond_13
    const/4 v6, 0x1

    .line 577
    add-int/2addr v5, v6

    .line 578
    if-lt v5, v4, :cond_12

    .line 579
    .line 580
    :cond_14
    invoke-virtual {v0}, Lq0/D;->v()LI/d;

    .line 581
    .line 582
    .line 583
    move-result-object v0

    .line 584
    iget v3, v0, LI/d;->f:I

    .line 585
    .line 586
    if-lez v3, :cond_16

    .line 587
    .line 588
    iget-object v0, v0, LI/d;->d:[Ljava/lang/Object;

    .line 589
    .line 590
    move v4, v1

    .line 591
    :cond_15
    aget-object v5, v0, v4

    .line 592
    .line 593
    check-cast v5, Lq0/D;

    .line 594
    .line 595
    iget-object v5, v5, Lq0/D;->z:Lq0/K;

    .line 596
    .line 597
    iget-object v5, v5, Lq0/K;->s:Lq0/I;

    .line 598
    .line 599
    invoke-static {v5}, LD1/i;->b(Ljava/lang/Object;)V

    .line 600
    .line 601
    .line 602
    iget-object v5, v5, Lq0/I;->s:Lq0/E;

    .line 603
    .line 604
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 605
    .line 606
    .line 607
    iput-boolean v1, v5, Lq0/E;->c:Z

    .line 608
    .line 609
    const/4 v5, 0x1

    .line 610
    add-int/2addr v4, v5

    .line 611
    if-lt v4, v3, :cond_15

    .line 612
    .line 613
    :cond_16
    return-object v2

    .line 614
    :pswitch_4
    check-cast v3, Lp/k;

    .line 615
    .line 616
    iget-object v0, v3, Lp/k;->u:Lk0/h;

    .line 617
    .line 618
    :goto_a
    iget-object v6, v0, Lk0/h;->a:LI/d;

    .line 619
    .line 620
    invoke-virtual {v6}, LI/d;->l()Z

    .line 621
    .line 622
    .line 623
    move-result v6

    .line 624
    if-eqz v6, :cond_19

    .line 625
    .line 626
    iget-object v6, v0, Lk0/h;->a:LI/d;

    .line 627
    .line 628
    invoke-virtual {v6}, LI/d;->k()Z

    .line 629
    .line 630
    .line 631
    move-result v7

    .line 632
    if-nez v7, :cond_18

    .line 633
    .line 634
    iget v7, v6, LI/d;->f:I

    .line 635
    .line 636
    const/4 v8, 0x1

    .line 637
    sub-int/2addr v7, v8

    .line 638
    iget-object v8, v6, LI/d;->d:[Ljava/lang/Object;

    .line 639
    .line 640
    aget-object v7, v8, v7

    .line 641
    .line 642
    check-cast v7, Lp/h;

    .line 643
    .line 644
    iget-object v7, v7, Lp/h;->a:Lu/e;

    .line 645
    .line 646
    invoke-virtual {v7}, Lu/e;->invoke()Ljava/lang/Object;

    .line 647
    .line 648
    .line 649
    move-result-object v7

    .line 650
    check-cast v7, LY/e;

    .line 651
    .line 652
    if-nez v7, :cond_17

    .line 653
    .line 654
    const/4 v7, 0x1

    .line 655
    goto :goto_b

    .line 656
    :cond_17
    iget-wide v8, v3, Lp/k;->y:J

    .line 657
    .line 658
    invoke-virtual {v3, v7, v8, v9}, Lp/k;->y0(LY/e;J)Z

    .line 659
    .line 660
    .line 661
    move-result v7

    .line 662
    :goto_b
    if-eqz v7, :cond_19

    .line 663
    .line 664
    iget v7, v6, LI/d;->f:I

    .line 665
    .line 666
    const/4 v8, 0x1

    .line 667
    sub-int/2addr v7, v8

    .line 668
    invoke-virtual {v6, v7}, LI/d;->n(I)Ljava/lang/Object;

    .line 669
    .line 670
    .line 671
    move-result-object v6

    .line 672
    check-cast v6, Lp/h;

    .line 673
    .line 674
    iget-object v6, v6, Lp/h;->b:LM1/f;

    .line 675
    .line 676
    invoke-virtual {v6, v2}, LM1/f;->r(Ljava/lang/Object;)V

    .line 677
    .line 678
    .line 679
    goto :goto_a

    .line 680
    :cond_18
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 681
    .line 682
    const-string v1, "MutableVector is empty."

    .line 683
    .line 684
    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 685
    .line 686
    .line 687
    throw v0

    .line 688
    :cond_19
    iget-boolean v0, v3, Lp/k;->x:Z

    .line 689
    .line 690
    if-eqz v0, :cond_1b

    .line 691
    .line 692
    invoke-virtual {v3}, Lp/k;->x0()LY/e;

    .line 693
    .line 694
    .line 695
    move-result-object v0

    .line 696
    if-eqz v0, :cond_1a

    .line 697
    .line 698
    iget-wide v6, v3, Lp/k;->y:J

    .line 699
    .line 700
    invoke-virtual {v3, v0, v6, v7}, Lp/k;->y0(LY/e;J)Z

    .line 701
    .line 702
    .line 703
    move-result v0

    .line 704
    const/4 v6, 0x1

    .line 705
    if-ne v0, v6, :cond_1a

    .line 706
    .line 707
    goto :goto_c

    .line 708
    :cond_1a
    move v6, v1

    .line 709
    :goto_c
    if-eqz v6, :cond_1b

    .line 710
    .line 711
    iput-boolean v1, v3, Lp/k;->x:Z

    .line 712
    .line 713
    :cond_1b
    check-cast v4, Lp/d;

    .line 714
    .line 715
    invoke-static {v3, v4}, Lp/k;->w0(Lp/k;Lp/d;)F

    .line 716
    .line 717
    .line 718
    move-result v0

    .line 719
    check-cast v5, Lp/Y0;

    .line 720
    .line 721
    iput v0, v5, Lp/Y0;->e:F

    .line 722
    .line 723
    return-object v2

    .line 724
    :pswitch_5
    check-cast v5, Ln/p;

    .line 725
    .line 726
    iget-object v0, v5, Ln/p;->t:LZ/O;

    .line 727
    .line 728
    check-cast v4, Lq0/F;

    .line 729
    .line 730
    iget-object v1, v4, Lq0/F;->d:Lb0/b;

    .line 731
    .line 732
    invoke-interface {v1}, Lb0/d;->g()J

    .line 733
    .line 734
    .line 735
    move-result-wide v5

    .line 736
    invoke-virtual {v4}, Lq0/F;->getLayoutDirection()LL0/k;

    .line 737
    .line 738
    .line 739
    move-result-object v1

    .line 740
    invoke-interface {v0, v5, v6, v1, v4}, LZ/O;->b(JLL0/k;LL0/b;)LZ/H;

    .line 741
    .line 742
    .line 743
    move-result-object v0

    .line 744
    check-cast v3, LD1/t;

    .line 745
    .line 746
    iput-object v0, v3, LD1/t;->d:Ljava/lang/Object;

    .line 747
    .line 748
    return-object v2

    .line 749
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
