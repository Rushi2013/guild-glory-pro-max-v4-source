.class public final LA/g0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LA/g0;->e:I

    iput-object p1, p0, LA/g0;->f:Ljava/lang/Object;

    iput-object p3, p0, LA/g0;->g:Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    const/4 v2, 0x2

    .line 5
    const/16 v3, 0x8

    .line 6
    .line 7
    const-wide/16 v4, 0x0

    .line 8
    .line 9
    const/4 v7, 0x0

    .line 10
    const/4 v8, 0x1

    .line 11
    sget-object v9, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    iget-object v10, v0, LA/g0;->g:Ljava/lang/Object;

    .line 14
    .line 15
    iget-object v11, v0, LA/g0;->f:Ljava/lang/Object;

    .line 16
    .line 17
    iget v12, v0, LA/g0;->e:I

    .line 18
    .line 19
    packed-switch v12, :pswitch_data_0

    .line 20
    .line 21
    .line 22
    check-cast v11, Lw/Q;

    .line 23
    .line 24
    check-cast v10, LF0/m;

    .line 25
    .line 26
    iget v1, v10, LF0/m;->e:I

    .line 27
    .line 28
    new-instance v2, LF0/l;

    .line 29
    .line 30
    invoke-direct {v2, v1}, LF0/l;-><init>(I)V

    .line 31
    .line 32
    .line 33
    iget-object v1, v11, Lw/Q;->u:Lw/r;

    .line 34
    .line 35
    invoke-virtual {v1, v2}, Lw/r;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 39
    .line 40
    return-object v1

    .line 41
    :pswitch_0
    check-cast v11, LF0/y;

    .line 42
    .line 43
    check-cast v10, LG/c0;

    .line 44
    .line 45
    invoke-interface {v10}, LG/S0;->getValue()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, LF0/y;

    .line 50
    .line 51
    iget-wide v1, v1, LF0/y;->b:J

    .line 52
    .line 53
    iget-wide v3, v11, LF0/y;->b:J

    .line 54
    .line 55
    invoke-static {v3, v4, v1, v2}, Lz0/F;->a(JJ)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_0

    .line 60
    .line 61
    invoke-interface {v10}, LG/S0;->getValue()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v1

    .line 65
    check-cast v1, LF0/y;

    .line 66
    .line 67
    iget-object v1, v1, LF0/y;->c:Lz0/F;

    .line 68
    .line 69
    iget-object v2, v11, LF0/y;->c:Lz0/F;

    .line 70
    .line 71
    invoke-static {v2, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-nez v1, :cond_1

    .line 76
    .line 77
    :cond_0
    invoke-interface {v10, v11}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 78
    .line 79
    .line 80
    :cond_1
    return-object v9

    .line 81
    :pswitch_1
    check-cast v11, LY/e;

    .line 82
    .line 83
    if-nez v11, :cond_3

    .line 84
    .line 85
    check-cast v10, Lq0/Z;

    .line 86
    .line 87
    invoke-virtual {v10}, Lq0/Z;->I0()LS/p;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    iget-boolean v1, v1, LS/p;->p:Z

    .line 92
    .line 93
    if-eqz v1, :cond_2

    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_2
    move-object v10, v7

    .line 97
    :goto_0
    if-eqz v10, :cond_4

    .line 98
    .line 99
    iget-wide v1, v10, Lo0/M;->f:J

    .line 100
    .line 101
    invoke-static {v1, v2}, Li0/c;->I(J)J

    .line 102
    .line 103
    .line 104
    move-result-wide v1

    .line 105
    invoke-static {v4, v5, v1, v2}, LY/f;->d(JJ)LY/e;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    goto :goto_1

    .line 110
    :cond_3
    move-object v7, v11

    .line 111
    :cond_4
    :goto_1
    return-object v7

    .line 112
    :pswitch_2
    check-cast v11, Lr0/P0;

    .line 113
    .line 114
    iget-object v1, v11, Lr0/P0;->h:Lx0/g;

    .line 115
    .line 116
    iget-object v2, v11, Lr0/P0;->i:Lx0/g;

    .line 117
    .line 118
    iget-object v3, v11, Lr0/P0;->f:Ljava/lang/Float;

    .line 119
    .line 120
    iget-object v4, v11, Lr0/P0;->g:Ljava/lang/Float;

    .line 121
    .line 122
    const/4 v5, 0x0

    .line 123
    if-eqz v1, :cond_5

    .line 124
    .line 125
    if-eqz v3, :cond_5

    .line 126
    .line 127
    iget-object v6, v1, Lx0/g;->a:LD1/j;

    .line 128
    .line 129
    invoke-interface {v6}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    check-cast v6, Ljava/lang/Number;

    .line 134
    .line 135
    invoke-virtual {v6}, Ljava/lang/Number;->floatValue()F

    .line 136
    .line 137
    .line 138
    move-result v6

    .line 139
    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    .line 140
    .line 141
    .line 142
    move-result v3

    .line 143
    sub-float/2addr v6, v3

    .line 144
    goto :goto_2

    .line 145
    :cond_5
    move v6, v5

    .line 146
    :goto_2
    if-eqz v2, :cond_6

    .line 147
    .line 148
    if-eqz v4, :cond_6

    .line 149
    .line 150
    iget-object v3, v2, Lx0/g;->a:LD1/j;

    .line 151
    .line 152
    invoke-interface {v3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    check-cast v3, Ljava/lang/Number;

    .line 157
    .line 158
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 159
    .line 160
    .line 161
    move-result v3

    .line 162
    invoke-virtual {v4}, Ljava/lang/Float;->floatValue()F

    .line 163
    .line 164
    .line 165
    move-result v4

    .line 166
    sub-float/2addr v3, v4

    .line 167
    goto :goto_3

    .line 168
    :cond_6
    move v3, v5

    .line 169
    :goto_3
    cmpg-float v4, v6, v5

    .line 170
    .line 171
    if-nez v4, :cond_7

    .line 172
    .line 173
    cmpg-float v3, v3, v5

    .line 174
    .line 175
    if-nez v3, :cond_7

    .line 176
    .line 177
    goto :goto_4

    .line 178
    :cond_7
    iget v3, v11, Lr0/P0;->d:I

    .line 179
    .line 180
    check-cast v10, Lr0/I;

    .line 181
    .line 182
    invoke-virtual {v10, v3}, Lr0/I;->w(I)I

    .line 183
    .line 184
    .line 185
    move-result v3

    .line 186
    invoke-virtual {v10}, Lr0/I;->l()Lj/r;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    iget v5, v10, Lr0/I;->n:I

    .line 191
    .line 192
    invoke-virtual {v4, v5}, Lj/r;->e(I)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    check-cast v4, Lr0/R0;

    .line 197
    .line 198
    if-eqz v4, :cond_8

    .line 199
    .line 200
    :try_start_0
    iget-object v5, v10, Lr0/I;->o:LZ0/e;

    .line 201
    .line 202
    if-eqz v5, :cond_8

    .line 203
    .line 204
    invoke-virtual {v10, v4}, Lr0/I;->c(Lr0/R0;)Landroid/graphics/Rect;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    iget-object v5, v5, LZ0/e;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 209
    .line 210
    invoke-virtual {v5, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setBoundsInScreen(Landroid/graphics/Rect;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    .line 211
    .line 212
    .line 213
    :catch_0
    :cond_8
    iget-object v4, v10, Lr0/I;->d:Lr0/w;

    .line 214
    .line 215
    invoke-virtual {v4}, Landroid/view/View;->invalidate()V

    .line 216
    .line 217
    .line 218
    invoke-virtual {v10}, Lr0/I;->l()Lj/r;

    .line 219
    .line 220
    .line 221
    move-result-object v4

    .line 222
    invoke-virtual {v4, v3}, Lj/r;->e(I)Ljava/lang/Object;

    .line 223
    .line 224
    .line 225
    move-result-object v4

    .line 226
    check-cast v4, Lr0/R0;

    .line 227
    .line 228
    if-eqz v4, :cond_b

    .line 229
    .line 230
    iget-object v4, v4, Lr0/R0;->a:Lx0/m;

    .line 231
    .line 232
    if-eqz v4, :cond_b

    .line 233
    .line 234
    iget-object v4, v4, Lx0/m;->c:Lq0/D;

    .line 235
    .line 236
    if-eqz v4, :cond_b

    .line 237
    .line 238
    if-eqz v1, :cond_9

    .line 239
    .line 240
    iget-object v5, v10, Lr0/I;->q:Lj/r;

    .line 241
    .line 242
    invoke-virtual {v5, v3, v1}, Lj/r;->h(ILjava/lang/Object;)V

    .line 243
    .line 244
    .line 245
    :cond_9
    if-eqz v2, :cond_a

    .line 246
    .line 247
    iget-object v5, v10, Lr0/I;->r:Lj/r;

    .line 248
    .line 249
    invoke-virtual {v5, v3, v2}, Lj/r;->h(ILjava/lang/Object;)V

    .line 250
    .line 251
    .line 252
    :cond_a
    invoke-virtual {v10, v4}, Lr0/I;->s(Lq0/D;)V

    .line 253
    .line 254
    .line 255
    :cond_b
    :goto_4
    if-eqz v1, :cond_c

    .line 256
    .line 257
    iget-object v1, v1, Lx0/g;->a:LD1/j;

    .line 258
    .line 259
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    check-cast v1, Ljava/lang/Float;

    .line 264
    .line 265
    iput-object v1, v11, Lr0/P0;->f:Ljava/lang/Float;

    .line 266
    .line 267
    :cond_c
    if-eqz v2, :cond_d

    .line 268
    .line 269
    iget-object v1, v2, Lx0/g;->a:LD1/j;

    .line 270
    .line 271
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 272
    .line 273
    .line 274
    move-result-object v1

    .line 275
    check-cast v1, Ljava/lang/Float;

    .line 276
    .line 277
    iput-object v1, v11, Lr0/P0;->g:Ljava/lang/Float;

    .line 278
    .line 279
    :cond_d
    return-object v9

    .line 280
    :pswitch_3
    check-cast v11, Lr0/w;

    .line 281
    .line 282
    check-cast v10, Landroid/view/KeyEvent;

    .line 283
    .line 284
    invoke-static {v11, v10}, Lr0/w;->e(Lr0/w;Landroid/view/KeyEvent;)Z

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    return-object v1

    .line 293
    :pswitch_4
    check-cast v11, Lq0/j0;

    .line 294
    .line 295
    iget-object v1, v11, Lq0/j0;->d:Lo0/F;

    .line 296
    .line 297
    invoke-interface {v1}, Lo0/F;->k()Lkotlin/jvm/functions/Function1;

    .line 298
    .line 299
    .line 300
    move-result-object v1

    .line 301
    if-eqz v1, :cond_e

    .line 302
    .line 303
    check-cast v10, Lq0/N;

    .line 304
    .line 305
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 306
    .line 307
    .line 308
    new-instance v2, Lq0/M;

    .line 309
    .line 310
    invoke-direct {v2, v10}, Lq0/M;-><init>(Lq0/N;)V

    .line 311
    .line 312
    .line 313
    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 314
    .line 315
    .line 316
    :cond_e
    return-object v9

    .line 317
    :pswitch_5
    check-cast v11, Lq0/K;

    .line 318
    .line 319
    invoke-virtual {v11}, Lq0/K;->a()Lq0/Z;

    .line 320
    .line 321
    .line 322
    move-result-object v1

    .line 323
    iget-object v1, v1, Lq0/Z;->q:Lq0/Z;

    .line 324
    .line 325
    if-eqz v1, :cond_f

    .line 326
    .line 327
    iget-object v1, v1, Lq0/N;->l:Lo0/B;

    .line 328
    .line 329
    if-nez v1, :cond_10

    .line 330
    .line 331
    :cond_f
    iget-object v1, v11, Lq0/K;->a:Lq0/D;

    .line 332
    .line 333
    invoke-static {v1}, Lq0/G;->a(Lq0/D;)Lq0/f0;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    check-cast v1, Lr0/w;

    .line 338
    .line 339
    invoke-virtual {v1}, Lr0/w;->getPlacementScope()Lo0/L;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    :cond_10
    check-cast v10, Lq0/J;

    .line 344
    .line 345
    iget-object v2, v10, Lq0/J;->C:Lkotlin/jvm/functions/Function1;

    .line 346
    .line 347
    if-nez v2, :cond_11

    .line 348
    .line 349
    invoke-virtual {v11}, Lq0/K;->a()Lq0/Z;

    .line 350
    .line 351
    .line 352
    move-result-object v2

    .line 353
    iget-wide v3, v10, Lq0/J;->D:J

    .line 354
    .line 355
    iget v5, v10, Lq0/J;->E:F

    .line 356
    .line 357
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 358
    .line 359
    .line 360
    invoke-static {v1, v2}, Lo0/L;->a(Lo0/L;Lo0/M;)V

    .line 361
    .line 362
    .line 363
    iget-wide v10, v2, Lo0/M;->h:J

    .line 364
    .line 365
    invoke-static {v3, v4, v10, v11}, LL0/h;->c(JJ)J

    .line 366
    .line 367
    .line 368
    move-result-wide v3

    .line 369
    invoke-virtual {v2, v3, v4, v5, v7}, Lo0/M;->c0(JFLkotlin/jvm/functions/Function1;)V

    .line 370
    .line 371
    .line 372
    goto :goto_5

    .line 373
    :cond_11
    invoke-virtual {v11}, Lq0/K;->a()Lq0/Z;

    .line 374
    .line 375
    .line 376
    move-result-object v3

    .line 377
    iget-wide v4, v10, Lq0/J;->D:J

    .line 378
    .line 379
    iget v6, v10, Lq0/J;->E:F

    .line 380
    .line 381
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 382
    .line 383
    .line 384
    invoke-static {v1, v3}, Lo0/L;->a(Lo0/L;Lo0/M;)V

    .line 385
    .line 386
    .line 387
    iget-wide v7, v3, Lo0/M;->h:J

    .line 388
    .line 389
    invoke-static {v4, v5, v7, v8}, LL0/h;->c(JJ)J

    .line 390
    .line 391
    .line 392
    move-result-wide v4

    .line 393
    invoke-virtual {v3, v4, v5, v6, v2}, Lo0/M;->c0(JFLkotlin/jvm/functions/Function1;)V

    .line 394
    .line 395
    .line 396
    :goto_5
    return-object v9

    .line 397
    :pswitch_6
    check-cast v11, Lq0/D;

    .line 398
    .line 399
    iget-object v1, v11, Lq0/D;->y:LG/t;

    .line 400
    .line 401
    iget-object v2, v1, LG/t;->f:Ljava/lang/Object;

    .line 402
    .line 403
    check-cast v2, LS/p;

    .line 404
    .line 405
    iget v2, v2, LS/p;->g:I

    .line 406
    .line 407
    and-int/2addr v2, v3

    .line 408
    if-eqz v2, :cond_1c

    .line 409
    .line 410
    iget-object v1, v1, LG/t;->e:Ljava/lang/Object;

    .line 411
    .line 412
    check-cast v1, Lq0/n0;

    .line 413
    .line 414
    :goto_6
    if-eqz v1, :cond_1c

    .line 415
    .line 416
    iget v2, v1, LS/p;->f:I

    .line 417
    .line 418
    and-int/2addr v2, v3

    .line 419
    if-eqz v2, :cond_1b

    .line 420
    .line 421
    move-object v2, v1

    .line 422
    move-object v4, v7

    .line 423
    :goto_7
    if-eqz v2, :cond_1b

    .line 424
    .line 425
    instance-of v5, v2, Lq0/m0;

    .line 426
    .line 427
    if-eqz v5, :cond_14

    .line 428
    .line 429
    check-cast v2, Lq0/m0;

    .line 430
    .line 431
    invoke-interface {v2}, Lq0/m0;->O()Z

    .line 432
    .line 433
    .line 434
    move-result v5

    .line 435
    move-object v11, v10

    .line 436
    check-cast v11, LD1/t;

    .line 437
    .line 438
    if-eqz v5, :cond_12

    .line 439
    .line 440
    new-instance v5, Lx0/i;

    .line 441
    .line 442
    invoke-direct {v5}, Lx0/i;-><init>()V

    .line 443
    .line 444
    .line 445
    iput-object v5, v11, LD1/t;->d:Ljava/lang/Object;

    .line 446
    .line 447
    iput-boolean v8, v5, Lx0/i;->f:Z

    .line 448
    .line 449
    :cond_12
    invoke-interface {v2}, Lq0/m0;->R()Z

    .line 450
    .line 451
    .line 452
    move-result v5

    .line 453
    if-eqz v5, :cond_13

    .line 454
    .line 455
    iget-object v5, v11, LD1/t;->d:Ljava/lang/Object;

    .line 456
    .line 457
    check-cast v5, Lx0/i;

    .line 458
    .line 459
    iput-boolean v8, v5, Lx0/i;->e:Z

    .line 460
    .line 461
    :cond_13
    iget-object v5, v11, LD1/t;->d:Ljava/lang/Object;

    .line 462
    .line 463
    check-cast v5, Lx0/i;

    .line 464
    .line 465
    invoke-interface {v2, v5}, Lq0/m0;->C(Lx0/i;)V

    .line 466
    .line 467
    .line 468
    goto :goto_a

    .line 469
    :cond_14
    iget v5, v2, LS/p;->f:I

    .line 470
    .line 471
    and-int/2addr v5, v3

    .line 472
    if-eqz v5, :cond_1a

    .line 473
    .line 474
    instance-of v5, v2, Lq0/m;

    .line 475
    .line 476
    if-eqz v5, :cond_1a

    .line 477
    .line 478
    move-object v5, v2

    .line 479
    check-cast v5, Lq0/m;

    .line 480
    .line 481
    iget-object v5, v5, Lq0/m;->r:LS/p;

    .line 482
    .line 483
    const/4 v11, 0x0

    .line 484
    :goto_8
    if-eqz v5, :cond_19

    .line 485
    .line 486
    iget v12, v5, LS/p;->f:I

    .line 487
    .line 488
    and-int/2addr v12, v3

    .line 489
    if-eqz v12, :cond_18

    .line 490
    .line 491
    add-int/2addr v11, v8

    .line 492
    if-ne v11, v8, :cond_15

    .line 493
    .line 494
    move-object v2, v5

    .line 495
    goto :goto_9

    .line 496
    :cond_15
    if-nez v4, :cond_16

    .line 497
    .line 498
    new-instance v4, LI/d;

    .line 499
    .line 500
    const/16 v12, 0x10

    .line 501
    .line 502
    new-array v12, v12, [LS/p;

    .line 503
    .line 504
    invoke-direct {v4, v12}, LI/d;-><init>([Ljava/lang/Object;)V

    .line 505
    .line 506
    .line 507
    :cond_16
    if-eqz v2, :cond_17

    .line 508
    .line 509
    invoke-virtual {v4, v2}, LI/d;->b(Ljava/lang/Object;)V

    .line 510
    .line 511
    .line 512
    move-object v2, v7

    .line 513
    :cond_17
    invoke-virtual {v4, v5}, LI/d;->b(Ljava/lang/Object;)V

    .line 514
    .line 515
    .line 516
    :cond_18
    :goto_9
    iget-object v5, v5, LS/p;->i:LS/p;

    .line 517
    .line 518
    goto :goto_8

    .line 519
    :cond_19
    if-ne v11, v8, :cond_1a

    .line 520
    .line 521
    goto :goto_7

    .line 522
    :cond_1a
    :goto_a
    invoke-static {v4}, Lq0/f;->f(LI/d;)LS/p;

    .line 523
    .line 524
    .line 525
    move-result-object v2

    .line 526
    goto :goto_7

    .line 527
    :cond_1b
    iget-object v1, v1, LS/p;->h:LS/p;

    .line 528
    .line 529
    goto :goto_6

    .line 530
    :cond_1c
    return-object v9

    .line 531
    :pswitch_7
    sget-object v1, Lo0/K;->a:LG/z;

    .line 532
    .line 533
    check-cast v10, Ln/F;

    .line 534
    .line 535
    invoke-static {v10, v1}, Lq0/f;->i(Lq0/k;LG/p0;)Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v1

    .line 539
    check-cast v11, LD1/t;

    .line 540
    .line 541
    iput-object v1, v11, LD1/t;->d:Ljava/lang/Object;

    .line 542
    .line 543
    return-object v9

    .line 544
    :pswitch_8
    check-cast v10, LX/t;

    .line 545
    .line 546
    invoke-virtual {v10}, LX/t;->w0()LX/l;

    .line 547
    .line 548
    .line 549
    move-result-object v1

    .line 550
    check-cast v11, LD1/t;

    .line 551
    .line 552
    iput-object v1, v11, LD1/t;->d:Ljava/lang/Object;

    .line 553
    .line 554
    return-object v9

    .line 555
    :pswitch_9
    check-cast v11, LW/b;

    .line 556
    .line 557
    iget-object v1, v11, LW/b;->t:Lkotlin/jvm/functions/Function1;

    .line 558
    .line 559
    check-cast v10, LW/c;

    .line 560
    .line 561
    invoke-interface {v1, v10}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 562
    .line 563
    .line 564
    return-object v9

    .line 565
    :pswitch_a
    check-cast v11, Lj/C;

    .line 566
    .line 567
    iget-object v4, v11, Lj/C;->b:[Ljava/lang/Object;

    .line 568
    .line 569
    iget-object v5, v11, Lj/C;->a:[J

    .line 570
    .line 571
    array-length v7, v5

    .line 572
    sub-int/2addr v7, v2

    .line 573
    if-ltz v7, :cond_20

    .line 574
    .line 575
    const/4 v2, 0x0

    .line 576
    :goto_b
    aget-wide v11, v5, v2

    .line 577
    .line 578
    not-long v13, v11

    .line 579
    const/4 v15, 0x7

    .line 580
    shl-long/2addr v13, v15

    .line 581
    and-long/2addr v13, v11

    .line 582
    const-wide v15, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    and-long/2addr v13, v15

    .line 588
    cmp-long v13, v13, v15

    .line 589
    .line 590
    if-eqz v13, :cond_1f

    .line 591
    .line 592
    sub-int v13, v2, v7

    .line 593
    .line 594
    not-int v13, v13

    .line 595
    ushr-int/lit8 v13, v13, 0x1f

    .line 596
    .line 597
    rsub-int/lit8 v13, v13, 0x8

    .line 598
    .line 599
    const/4 v14, 0x0

    .line 600
    :goto_c
    if-ge v14, v13, :cond_1e

    .line 601
    .line 602
    const-wide/16 v15, 0xff

    .line 603
    .line 604
    and-long/2addr v15, v11

    .line 605
    const-wide/16 v17, 0x80

    .line 606
    .line 607
    cmp-long v15, v15, v17

    .line 608
    .line 609
    if-gez v15, :cond_1d

    .line 610
    .line 611
    shl-int/lit8 v15, v2, 0x3

    .line 612
    .line 613
    add-int/2addr v15, v14

    .line 614
    aget-object v15, v4, v15

    .line 615
    .line 616
    move-object v6, v10

    .line 617
    check-cast v6, LG/u;

    .line 618
    .line 619
    invoke-virtual {v6, v15}, LG/u;->x(Ljava/lang/Object;)V

    .line 620
    .line 621
    .line 622
    :cond_1d
    shr-long/2addr v11, v3

    .line 623
    add-int/2addr v14, v8

    .line 624
    goto :goto_c

    .line 625
    :cond_1e
    if-ne v13, v3, :cond_20

    .line 626
    .line 627
    :cond_1f
    if-eq v2, v7, :cond_20

    .line 628
    .line 629
    add-int/2addr v2, v8

    .line 630
    goto :goto_b

    .line 631
    :cond_20
    return-object v9

    .line 632
    :pswitch_b
    check-cast v10, LG/c0;

    .line 633
    .line 634
    invoke-interface {v10}, LG/S0;->getValue()Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object v3

    .line 638
    check-cast v3, LL0/j;

    .line 639
    .line 640
    iget-wide v9, v3, LL0/j;->a:J

    .line 641
    .line 642
    check-cast v11, LA/b0;

    .line 643
    .line 644
    invoke-virtual {v11}, LA/b0;->g()LY/c;

    .line 645
    .line 646
    .line 647
    move-result-object v3

    .line 648
    const-wide v12, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    if-eqz v3, :cond_29

    .line 654
    .line 655
    iget-object v6, v11, LA/b0;->d:Lw/Q;

    .line 656
    .line 657
    if-eqz v6, :cond_21

    .line 658
    .line 659
    iget-object v6, v6, Lw/Q;->a:Lw/Y;

    .line 660
    .line 661
    iget-object v7, v6, Lw/Y;->a:Lz0/f;

    .line 662
    .line 663
    :cond_21
    if-eqz v7, :cond_29

    .line 664
    .line 665
    iget-object v6, v7, Lz0/f;->a:Ljava/lang/String;

    .line 666
    .line 667
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 668
    .line 669
    .line 670
    move-result v6

    .line 671
    if-nez v6, :cond_22

    .line 672
    .line 673
    goto/16 :goto_10

    .line 674
    .line 675
    :cond_22
    iget-object v6, v11, LA/b0;->o:LG/j0;

    .line 676
    .line 677
    invoke-virtual {v6}, LG/j0;->getValue()Ljava/lang/Object;

    .line 678
    .line 679
    .line 680
    move-result-object v6

    .line 681
    check-cast v6, Lw/F;

    .line 682
    .line 683
    const/4 v7, -0x1

    .line 684
    if-nez v6, :cond_23

    .line 685
    .line 686
    move v6, v7

    .line 687
    goto :goto_d

    .line 688
    :cond_23
    sget-object v14, LA/e0;->a:[I

    .line 689
    .line 690
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 691
    .line 692
    .line 693
    move-result v6

    .line 694
    aget v6, v14, v6

    .line 695
    .line 696
    :goto_d
    if-eq v6, v7, :cond_29

    .line 697
    .line 698
    const/16 v7, 0x20

    .line 699
    .line 700
    if-eq v6, v8, :cond_25

    .line 701
    .line 702
    if-eq v6, v2, :cond_25

    .line 703
    .line 704
    if-ne v6, v1, :cond_24

    .line 705
    .line 706
    invoke-virtual {v11}, LA/b0;->j()LF0/y;

    .line 707
    .line 708
    .line 709
    move-result-object v1

    .line 710
    iget-wide v14, v1, LF0/y;->b:J

    .line 711
    .line 712
    sget v1, Lz0/F;->c:I

    .line 713
    .line 714
    const-wide v17, 0xffffffffL

    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    and-long v14, v14, v17

    .line 720
    .line 721
    :goto_e
    long-to-int v1, v14

    .line 722
    goto :goto_f

    .line 723
    :cond_24
    new-instance v1, LM1/o;

    .line 724
    .line 725
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 726
    .line 727
    .line 728
    throw v1

    .line 729
    :cond_25
    invoke-virtual {v11}, LA/b0;->j()LF0/y;

    .line 730
    .line 731
    .line 732
    move-result-object v1

    .line 733
    iget-wide v14, v1, LF0/y;->b:J

    .line 734
    .line 735
    sget v1, Lz0/F;->c:I

    .line 736
    .line 737
    shr-long/2addr v14, v7

    .line 738
    goto :goto_e

    .line 739
    :goto_f
    iget-object v6, v11, LA/b0;->d:Lw/Q;

    .line 740
    .line 741
    if-eqz v6, :cond_29

    .line 742
    .line 743
    invoke-virtual {v6}, Lw/Q;->d()Lw/p0;

    .line 744
    .line 745
    .line 746
    move-result-object v6

    .line 747
    if-nez v6, :cond_26

    .line 748
    .line 749
    goto :goto_10

    .line 750
    :cond_26
    iget-object v8, v11, LA/b0;->d:Lw/Q;

    .line 751
    .line 752
    if-eqz v8, :cond_29

    .line 753
    .line 754
    iget-object v8, v8, Lw/Q;->a:Lw/Y;

    .line 755
    .line 756
    iget-object v8, v8, Lw/Y;->a:Lz0/f;

    .line 757
    .line 758
    if-nez v8, :cond_27

    .line 759
    .line 760
    goto :goto_10

    .line 761
    :cond_27
    iget-object v11, v11, LA/b0;->b:LD/N;

    .line 762
    .line 763
    invoke-virtual {v11, v1}, LD/N;->a(I)I

    .line 764
    .line 765
    .line 766
    iget-object v8, v8, Lz0/f;->a:Ljava/lang/String;

    .line 767
    .line 768
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 769
    .line 770
    .line 771
    move-result v8

    .line 772
    const/4 v11, 0x0

    .line 773
    invoke-static {v1, v11, v8}, La/a;->u(III)I

    .line 774
    .line 775
    .line 776
    move-result v1

    .line 777
    iget-wide v14, v3, LY/c;->a:J

    .line 778
    .line 779
    invoke-virtual {v6, v14, v15}, Lw/p0;->d(J)J

    .line 780
    .line 781
    .line 782
    move-result-wide v14

    .line 783
    invoke-static {v14, v15}, LY/c;->d(J)F

    .line 784
    .line 785
    .line 786
    move-result v3

    .line 787
    iget-object v6, v6, Lw/p0;->a:Lz0/D;

    .line 788
    .line 789
    invoke-virtual {v6, v1}, Lz0/D;->e(I)I

    .line 790
    .line 791
    .line 792
    move-result v1

    .line 793
    invoke-virtual {v6, v1}, Lz0/D;->f(I)F

    .line 794
    .line 795
    .line 796
    move-result v8

    .line 797
    invoke-virtual {v6, v1}, Lz0/D;->g(I)F

    .line 798
    .line 799
    .line 800
    move-result v11

    .line 801
    invoke-static {v8, v11}, Ljava/lang/Math;->min(FF)F

    .line 802
    .line 803
    .line 804
    move-result v14

    .line 805
    invoke-static {v8, v11}, Ljava/lang/Math;->max(FF)F

    .line 806
    .line 807
    .line 808
    move-result v8

    .line 809
    invoke-static {v3, v14, v8}, La/a;->t(FFF)F

    .line 810
    .line 811
    .line 812
    move-result v8

    .line 813
    invoke-static {v9, v10, v4, v5}, LL0/j;->a(JJ)Z

    .line 814
    .line 815
    .line 816
    move-result v4

    .line 817
    if-nez v4, :cond_28

    .line 818
    .line 819
    sub-float/2addr v3, v8

    .line 820
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 821
    .line 822
    .line 823
    move-result v3

    .line 824
    shr-long v4, v9, v7

    .line 825
    .line 826
    long-to-int v4, v4

    .line 827
    div-int/2addr v4, v2

    .line 828
    int-to-float v4, v4

    .line 829
    cmpl-float v3, v3, v4

    .line 830
    .line 831
    if-lez v3, :cond_28

    .line 832
    .line 833
    goto :goto_10

    .line 834
    :cond_28
    iget-object v3, v6, Lz0/D;->b:Lz0/m;

    .line 835
    .line 836
    invoke-virtual {v3, v1}, Lz0/m;->d(I)F

    .line 837
    .line 838
    .line 839
    move-result v4

    .line 840
    invoke-virtual {v3, v1}, Lz0/m;->b(I)F

    .line 841
    .line 842
    .line 843
    move-result v1

    .line 844
    sub-float/2addr v1, v4

    .line 845
    int-to-float v2, v2

    .line 846
    div-float/2addr v1, v2

    .line 847
    add-float/2addr v1, v4

    .line 848
    invoke-static {v8, v1}, LY/d;->z(FF)J

    .line 849
    .line 850
    .line 851
    move-result-wide v12

    .line 852
    :cond_29
    :goto_10
    new-instance v1, LY/c;

    .line 853
    .line 854
    invoke-direct {v1, v12, v13}, LY/c;-><init>(J)V

    .line 855
    .line 856
    .line 857
    return-object v1

    .line 858
    nop

    .line 859
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
