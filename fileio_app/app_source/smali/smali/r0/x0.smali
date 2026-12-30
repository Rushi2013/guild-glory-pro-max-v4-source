.class public final Lr0/x0;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lr0/x0;->e:I

    iput-object p2, p0, Lr0/x0;->f:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, Lr0/x0;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LF0/i;

    .line 7
    .line 8
    iget-object v0, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ly/A;

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Ly/A;->a(LF0/i;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_0
    check-cast p1, Ljava/util/List;

    .line 19
    .line 20
    iget-object v0, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v0, Lt/C;

    .line 23
    .line 24
    invoke-virtual {v0}, Lt/C;->invoke()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/lang/Float;

    .line 29
    .line 30
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    return-object p1

    .line 39
    :pswitch_1
    check-cast p1, Lx0/i;

    .line 40
    .line 41
    iget-object v0, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v0, Lx0/f;

    .line 44
    .line 45
    iget v0, v0, Lx0/f;->a:I

    .line 46
    .line 47
    invoke-static {p1, v0}, Lx0/r;->d(Lx0/i;I)V

    .line 48
    .line 49
    .line 50
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 51
    .line 52
    return-object p1

    .line 53
    :pswitch_2
    check-cast p1, Ljava/lang/Throwable;

    .line 54
    .line 55
    if-eqz p1, :cond_0

    .line 56
    .line 57
    iget-object p1, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p1, Landroid/os/CancellationSignal;

    .line 60
    .line 61
    invoke-virtual {p1}, Landroid/os/CancellationSignal;->cancel()V

    .line 62
    .line 63
    .line 64
    :cond_0
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 65
    .line 66
    return-object p1

    .line 67
    :pswitch_3
    check-cast p1, Ljava/lang/Number;

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 70
    .line 71
    .line 72
    move-result p1

    .line 73
    iget-object v0, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 74
    .line 75
    check-cast v0, Lw/n0;

    .line 76
    .line 77
    iget-object v1, v0, Lw/n0;->a:LG/f0;

    .line 78
    .line 79
    invoke-virtual {v1}, LG/f0;->g()F

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    add-float/2addr v1, p1

    .line 84
    iget-object v2, v0, Lw/n0;->b:LG/f0;

    .line 85
    .line 86
    invoke-virtual {v2}, LG/f0;->g()F

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    cmpl-float v3, v1, v3

    .line 91
    .line 92
    iget-object v0, v0, Lw/n0;->a:LG/f0;

    .line 93
    .line 94
    if-lez v3, :cond_1

    .line 95
    .line 96
    invoke-virtual {v2}, LG/f0;->g()F

    .line 97
    .line 98
    .line 99
    move-result p1

    .line 100
    invoke-virtual {v0}, LG/f0;->g()F

    .line 101
    .line 102
    .line 103
    move-result v1

    .line 104
    sub-float/2addr p1, v1

    .line 105
    goto :goto_0

    .line 106
    :cond_1
    const/4 v2, 0x0

    .line 107
    cmpg-float v1, v1, v2

    .line 108
    .line 109
    if-gez v1, :cond_2

    .line 110
    .line 111
    invoke-virtual {v0}, LG/f0;->g()F

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    neg-float p1, p1

    .line 116
    :cond_2
    :goto_0
    invoke-virtual {v0}, LG/f0;->g()F

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    add-float/2addr v1, p1

    .line 121
    invoke-virtual {v0, v1}, LG/f0;->h(F)V

    .line 122
    .line 123
    .line 124
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    return-object p1

    .line 129
    :pswitch_4
    check-cast p1, LZ/D;

    .line 130
    .line 131
    iget-object p1, p1, LZ/D;->a:[F

    .line 132
    .line 133
    iget-object v0, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 134
    .line 135
    check-cast v0, Lo0/p;

    .line 136
    .line 137
    invoke-interface {v0}, Lo0/p;->r()Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-eqz v1, :cond_3

    .line 142
    .line 143
    invoke-static {v0}, Lo0/S;->g(Lo0/p;)Lo0/p;

    .line 144
    .line 145
    .line 146
    move-result-object v1

    .line 147
    invoke-interface {v1, v0, p1}, Lo0/p;->e(Lo0/p;[F)V

    .line 148
    .line 149
    .line 150
    :cond_3
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 151
    .line 152
    return-object p1

    .line 153
    :pswitch_5
    check-cast p1, Lx0/i;

    .line 154
    .line 155
    sget-object v0, LA/G;->c:Lx0/s;

    .line 156
    .line 157
    new-instance v7, LA/F;

    .line 158
    .line 159
    sget-object v2, Lw/F;->d:Lw/F;

    .line 160
    .line 161
    iget-object v1, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 162
    .line 163
    check-cast v1, LA/o;

    .line 164
    .line 165
    invoke-interface {v1}, LA/o;->a()J

    .line 166
    .line 167
    .line 168
    move-result-wide v3

    .line 169
    const/4 v5, 0x2

    .line 170
    const/4 v6, 0x1

    .line 171
    move-object v1, v7

    .line 172
    invoke-direct/range {v1 .. v6}, LA/F;-><init>(Lw/F;JIZ)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1, v0, v7}, Lx0/i;->c(Lx0/s;Ljava/lang/Object;)V

    .line 176
    .line 177
    .line 178
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 179
    .line 180
    return-object p1

    .line 181
    :pswitch_6
    check-cast p1, LG/I;

    .line 182
    .line 183
    new-instance p1, LO0/a;

    .line 184
    .line 185
    iget-object v0, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 186
    .line 187
    check-cast v0, Lt/w;

    .line 188
    .line 189
    const/4 v1, 0x7

    .line 190
    invoke-direct {p1, v1, v0}, LO0/a;-><init>(ILjava/lang/Object;)V

    .line 191
    .line 192
    .line 193
    return-object p1

    .line 194
    :pswitch_7
    check-cast p1, LG/I;

    .line 195
    .line 196
    new-instance p1, LO0/a;

    .line 197
    .line 198
    iget-object v0, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 199
    .line 200
    check-cast v0, Lt/q;

    .line 201
    .line 202
    const/4 v1, 0x5

    .line 203
    invoke-direct {p1, v1, v0}, LO0/a;-><init>(ILjava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    return-object p1

    .line 207
    :pswitch_8
    check-cast p1, Ljava/util/Map$Entry;

    .line 208
    .line 209
    const-string v0, "it"

    .line 210
    .line 211
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    iget-object v0, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 215
    .line 216
    check-cast v0, Ls1/f;

    .line 217
    .line 218
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 219
    .line 220
    .line 221
    new-instance v1, Ljava/lang/StringBuilder;

    .line 222
    .line 223
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 224
    .line 225
    .line 226
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 227
    .line 228
    .line 229
    move-result-object v2

    .line 230
    const-string v3, "(this Map)"

    .line 231
    .line 232
    if-ne v2, v0, :cond_4

    .line 233
    .line 234
    move-object v2, v3

    .line 235
    goto :goto_1

    .line 236
    :cond_4
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    :goto_1
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    .line 242
    .line 243
    const/16 v2, 0x3d

    .line 244
    .line 245
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    if-ne p1, v0, :cond_5

    .line 253
    .line 254
    goto :goto_2

    .line 255
    :cond_5
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 256
    .line 257
    .line 258
    move-result-object v3

    .line 259
    :goto_2
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 260
    .line 261
    .line 262
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    return-object p1

    .line 267
    :pswitch_9
    iget-object v0, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 268
    .line 269
    check-cast v0, Ls1/a;

    .line 270
    .line 271
    if-ne p1, v0, :cond_6

    .line 272
    .line 273
    const-string p1, "(this Collection)"

    .line 274
    .line 275
    goto :goto_3

    .line 276
    :cond_6
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 277
    .line 278
    .line 279
    move-result-object p1

    .line 280
    :goto_3
    return-object p1

    .line 281
    :pswitch_a
    check-cast p1, Ljava/lang/Number;

    .line 282
    .line 283
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 284
    .line 285
    .line 286
    move-result p1

    .line 287
    neg-float p1, p1

    .line 288
    const/4 v0, 0x0

    .line 289
    cmpg-float v1, p1, v0

    .line 290
    .line 291
    iget-object v2, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 292
    .line 293
    check-cast v2, Ls/u;

    .line 294
    .line 295
    if-gez v1, :cond_7

    .line 296
    .line 297
    invoke-virtual {v2}, Ls/u;->a()Z

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    if-eqz v1, :cond_8

    .line 302
    .line 303
    :cond_7
    cmpl-float v1, p1, v0

    .line 304
    .line 305
    if-lez v1, :cond_9

    .line 306
    .line 307
    invoke-virtual {v2}, Ls/u;->d()Z

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    if-nez v1, :cond_9

    .line 312
    .line 313
    :cond_8
    move p1, v0

    .line 314
    goto :goto_5

    .line 315
    :cond_9
    iget v1, v2, Ls/u;->g:F

    .line 316
    .line 317
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 318
    .line 319
    .line 320
    move-result v1

    .line 321
    const/high16 v3, 0x3f000000    # 0.5f

    .line 322
    .line 323
    cmpg-float v1, v1, v3

    .line 324
    .line 325
    if-gtz v1, :cond_f

    .line 326
    .line 327
    iget v1, v2, Ls/u;->g:F

    .line 328
    .line 329
    add-float/2addr v1, p1

    .line 330
    iput v1, v2, Ls/u;->g:F

    .line 331
    .line 332
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 333
    .line 334
    .line 335
    move-result v1

    .line 336
    cmpl-float v1, v1, v3

    .line 337
    .line 338
    if-lez v1, :cond_d

    .line 339
    .line 340
    iget-object v1, v2, Ls/u;->e:LG/j0;

    .line 341
    .line 342
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    check-cast v1, Ls/l;

    .line 347
    .line 348
    iget v4, v2, Ls/u;->g:F

    .line 349
    .line 350
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 351
    .line 352
    .line 353
    move-result v5

    .line 354
    iget-object v6, v2, Ls/u;->c:Ls/l;

    .line 355
    .line 356
    iget-boolean v7, v2, Ls/u;->b:Z

    .line 357
    .line 358
    const/4 v8, 0x1

    .line 359
    xor-int/2addr v7, v8

    .line 360
    invoke-virtual {v1, v5, v7}, Ls/l;->a(IZ)Z

    .line 361
    .line 362
    .line 363
    move-result v7

    .line 364
    if-eqz v7, :cond_a

    .line 365
    .line 366
    if-eqz v6, :cond_a

    .line 367
    .line 368
    invoke-virtual {v6, v5, v8}, Ls/l;->a(IZ)Z

    .line 369
    .line 370
    .line 371
    move-result v7

    .line 372
    :cond_a
    if-eqz v7, :cond_b

    .line 373
    .line 374
    iget-boolean v5, v2, Ls/u;->b:Z

    .line 375
    .line 376
    invoke-virtual {v2, v1, v5, v8}, Ls/u;->f(Ls/l;ZZ)V

    .line 377
    .line 378
    .line 379
    sget-object v5, Lr1/m;->a:Lr1/m;

    .line 380
    .line 381
    iget-object v6, v2, Ls/u;->u:LG/c0;

    .line 382
    .line 383
    invoke-interface {v6, v5}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 384
    .line 385
    .line 386
    iget v5, v2, Ls/u;->g:F

    .line 387
    .line 388
    sub-float/2addr v4, v5

    .line 389
    invoke-virtual {v2, v4, v1}, Ls/u;->h(FLs/l;)V

    .line 390
    .line 391
    .line 392
    goto :goto_4

    .line 393
    :cond_b
    iget-object v1, v2, Ls/u;->j:Lq0/D;

    .line 394
    .line 395
    if-eqz v1, :cond_c

    .line 396
    .line 397
    invoke-virtual {v1}, Lq0/D;->k()V

    .line 398
    .line 399
    .line 400
    :cond_c
    iget v1, v2, Ls/u;->g:F

    .line 401
    .line 402
    sub-float/2addr v4, v1

    .line 403
    invoke-virtual {v2}, Ls/u;->g()Ls/l;

    .line 404
    .line 405
    .line 406
    move-result-object v1

    .line 407
    invoke-virtual {v2, v4, v1}, Ls/u;->h(FLs/l;)V

    .line 408
    .line 409
    .line 410
    :cond_d
    :goto_4
    iget v1, v2, Ls/u;->g:F

    .line 411
    .line 412
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 413
    .line 414
    .line 415
    move-result v1

    .line 416
    cmpg-float v1, v1, v3

    .line 417
    .line 418
    if-gtz v1, :cond_e

    .line 419
    .line 420
    goto :goto_5

    .line 421
    :cond_e
    iget v1, v2, Ls/u;->g:F

    .line 422
    .line 423
    sub-float/2addr p1, v1

    .line 424
    iput v0, v2, Ls/u;->g:F

    .line 425
    .line 426
    :goto_5
    neg-float p1, p1

    .line 427
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 428
    .line 429
    .line 430
    move-result-object p1

    .line 431
    return-object p1

    .line 432
    :cond_f
    new-instance p1, Ljava/lang/StringBuilder;

    .line 433
    .line 434
    const-string v0, "entered drag with non-zero pending scroll: "

    .line 435
    .line 436
    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 437
    .line 438
    .line 439
    iget v0, v2, Ls/u;->g:F

    .line 440
    .line 441
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 442
    .line 443
    .line 444
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 445
    .line 446
    .line 447
    move-result-object p1

    .line 448
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 449
    .line 450
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object p1

    .line 454
    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 455
    .line 456
    .line 457
    throw v0

    .line 458
    :pswitch_b
    check-cast p1, LZ/p;

    .line 459
    .line 460
    iget-object v0, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 461
    .line 462
    check-cast v0, LD/z;

    .line 463
    .line 464
    const/4 v1, 0x0

    .line 465
    invoke-virtual {v0, p1, v1}, LD/z;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 469
    .line 470
    return-object p1

    .line 471
    :pswitch_c
    check-cast p1, LF0/q;

    .line 472
    .line 473
    iget-object v0, p1, LF0/q;->b:Ly/A;

    .line 474
    .line 475
    if-eqz v0, :cond_10

    .line 476
    .line 477
    invoke-virtual {p1, v0}, LF0/q;->a(Ly/A;)V

    .line 478
    .line 479
    .line 480
    const/4 v0, 0x0

    .line 481
    iput-object v0, p1, LF0/q;->b:Ly/A;

    .line 482
    .line 483
    :cond_10
    iget-object v0, p0, Lr0/x0;->f:Ljava/lang/Object;

    .line 484
    .line 485
    check-cast v0, Lr0/y0;

    .line 486
    .line 487
    iget-object v1, v0, Lr0/y0;->d:LI/d;

    .line 488
    .line 489
    iget v2, v1, LI/d;->f:I

    .line 490
    .line 491
    if-lez v2, :cond_13

    .line 492
    .line 493
    iget-object v1, v1, LI/d;->d:[Ljava/lang/Object;

    .line 494
    .line 495
    const/4 v3, 0x0

    .line 496
    :cond_11
    aget-object v4, v1, v3

    .line 497
    .line 498
    check-cast v4, Ljava/lang/ref/WeakReference;

    .line 499
    .line 500
    invoke-static {v4, p1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 501
    .line 502
    .line 503
    move-result v4

    .line 504
    if-eqz v4, :cond_12

    .line 505
    .line 506
    goto :goto_6

    .line 507
    :cond_12
    add-int/lit8 v3, v3, 0x1

    .line 508
    .line 509
    if-lt v3, v2, :cond_11

    .line 510
    .line 511
    :cond_13
    const/4 v3, -0x1

    .line 512
    :goto_6
    iget-object p1, v0, Lr0/y0;->d:LI/d;

    .line 513
    .line 514
    if-ltz v3, :cond_14

    .line 515
    .line 516
    invoke-virtual {p1, v3}, LI/d;->n(I)Ljava/lang/Object;

    .line 517
    .line 518
    .line 519
    :cond_14
    invoke-virtual {p1}, LI/d;->k()Z

    .line 520
    .line 521
    .line 522
    move-result p1

    .line 523
    if-eqz p1, :cond_15

    .line 524
    .line 525
    iget-object p1, v0, Lr0/y0;->b:LA/K;

    .line 526
    .line 527
    invoke-virtual {p1}, LA/K;->invoke()Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    :cond_15
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 531
    .line 532
    return-object p1

    .line 533
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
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
