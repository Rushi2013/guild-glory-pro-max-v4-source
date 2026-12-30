.class public final Lm/a;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lm/a;->e:I

    iput-object p1, p0, Lm/a;->f:Ljava/lang/Object;

    iput-object p2, p0, Lm/a;->g:Ljava/lang/Object;

    iput-object p3, p0, Lm/a;->h:Ljava/lang/Object;

    iput-object p4, p0, Lm/a;->i:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget v0, p0, Lm/a;->e:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, LG/I;

    .line 7
    .line 8
    iget-object p1, p0, Lm/a;->f:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Lw/Q;

    .line 11
    .line 12
    invoke-virtual {p1}, Lw/Q;->b()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    new-instance v0, LD1/t;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v1, LP/h;

    .line 24
    .line 25
    iget-object v2, p1, Lw/Q;->d:Ly/s;

    .line 26
    .line 27
    iget-object v3, p1, Lw/Q;->t:Lw/r;

    .line 28
    .line 29
    const/16 v4, 0xe

    .line 30
    .line 31
    invoke-direct {v1, v2, v3, v0, v4}, LP/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 32
    .line 33
    .line 34
    iget-object v2, p0, Lm/a;->g:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v2, LF0/z;

    .line 37
    .line 38
    iget-object v3, v2, LF0/z;->a:LF0/t;

    .line 39
    .line 40
    iget-object v4, p0, Lm/a;->h:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v4, LF0/y;

    .line 43
    .line 44
    iget-object v5, p0, Lm/a;->i:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v5, LF0/m;

    .line 47
    .line 48
    iget-object v6, p1, Lw/Q;->u:Lw/r;

    .line 49
    .line 50
    invoke-interface {v3, v4, v5, v1, v6}, LF0/t;->d(LF0/y;LF0/m;LP/h;Lw/r;)V

    .line 51
    .line 52
    .line 53
    new-instance v1, LF0/E;

    .line 54
    .line 55
    invoke-direct {v1, v2, v3}, LF0/E;-><init>(LF0/z;LF0/t;)V

    .line 56
    .line 57
    .line 58
    iget-object v2, v2, LF0/z;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 59
    .line 60
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iput-object v1, v0, LD1/t;->d:Ljava/lang/Object;

    .line 64
    .line 65
    iput-object v1, p1, Lw/Q;->e:LF0/E;

    .line 66
    .line 67
    :cond_0
    new-instance p1, Lw/m;

    .line 68
    .line 69
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 70
    .line 71
    .line 72
    return-object p1

    .line 73
    :pswitch_0
    check-cast p1, LG/I;

    .line 74
    .line 75
    new-instance p1, LF0/n;

    .line 76
    .line 77
    iget-object v0, p0, Lm/a;->g:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast v0, Lt/r;

    .line 80
    .line 81
    iget-object v1, p0, Lm/a;->h:Ljava/lang/Object;

    .line 82
    .line 83
    check-cast v1, Lo0/V;

    .line 84
    .line 85
    iget-object v2, p0, Lm/a;->i:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v2, Lt/L;

    .line 88
    .line 89
    invoke-direct {p1, v0, v1, v2}, LF0/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    iget-object v0, p0, Lm/a;->f:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast v0, Lt/A;

    .line 95
    .line 96
    iput-object p1, v0, Lt/A;->c:LF0/n;

    .line 97
    .line 98
    new-instance p1, LO0/a;

    .line 99
    .line 100
    const/4 v1, 0x6

    .line 101
    invoke-direct {p1, v1, v0}, LO0/a;-><init>(ILjava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    return-object p1

    .line 105
    :pswitch_1
    check-cast p1, Lm/h;

    .line 106
    .line 107
    iget-object v0, p1, Lm/h;->e:LG/j0;

    .line 108
    .line 109
    invoke-virtual {v0}, LG/j0;->getValue()Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    check-cast v0, Ljava/lang/Number;

    .line 114
    .line 115
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    iget-object v1, p0, Lm/a;->f:Ljava/lang/Object;

    .line 120
    .line 121
    check-cast v1, LD1/q;

    .line 122
    .line 123
    iget v2, v1, LD1/q;->d:F

    .line 124
    .line 125
    sub-float/2addr v0, v2

    .line 126
    iget-object v2, p0, Lm/a;->g:Ljava/lang/Object;

    .line 127
    .line 128
    check-cast v2, Lp/p0;

    .line 129
    .line 130
    invoke-virtual {v2, v0}, Lp/p0;->a(F)F

    .line 131
    .line 132
    .line 133
    move-result v2

    .line 134
    iget-object v3, p1, Lm/h;->e:LG/j0;

    .line 135
    .line 136
    invoke-virtual {v3}, LG/j0;->getValue()Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    check-cast v3, Ljava/lang/Number;

    .line 141
    .line 142
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    iput v3, v1, LD1/q;->d:F

    .line 147
    .line 148
    iget-object v1, p1, Lm/h;->a:Ly/s;

    .line 149
    .line 150
    iget-object v1, v1, Ly/s;->f:Ljava/lang/Object;

    .line 151
    .line 152
    check-cast v1, Lkotlin/jvm/functions/Function1;

    .line 153
    .line 154
    iget-object v3, p1, Lm/h;->f:Lm/o;

    .line 155
    .line 156
    invoke-interface {v1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v1

    .line 160
    check-cast v1, Ljava/lang/Number;

    .line 161
    .line 162
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 163
    .line 164
    .line 165
    move-result v1

    .line 166
    iget-object v3, p0, Lm/a;->h:Ljava/lang/Object;

    .line 167
    .line 168
    check-cast v3, LD1/q;

    .line 169
    .line 170
    iput v1, v3, LD1/q;->d:F

    .line 171
    .line 172
    sub-float/2addr v0, v2

    .line 173
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    const/high16 v1, 0x3f000000    # 0.5f

    .line 178
    .line 179
    cmpl-float v0, v0, v1

    .line 180
    .line 181
    if-lez v0, :cond_1

    .line 182
    .line 183
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 184
    .line 185
    iget-object v1, p1, Lm/h;->i:LG/j0;

    .line 186
    .line 187
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 188
    .line 189
    .line 190
    iget-object p1, p1, Lm/h;->d:LD1/j;

    .line 191
    .line 192
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    :cond_1
    iget-object p1, p0, Lm/a;->i:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast p1, Lp/m;

    .line 198
    .line 199
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 200
    .line 201
    .line 202
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 203
    .line 204
    return-object p1

    .line 205
    :pswitch_2
    check-cast p1, Ljava/lang/Number;

    .line 206
    .line 207
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 208
    .line 209
    .line 210
    move-result-wide v0

    .line 211
    iget-object p1, p0, Lm/a;->f:Ljava/lang/Object;

    .line 212
    .line 213
    check-cast p1, LG/c0;

    .line 214
    .line 215
    invoke-interface {p1}, LG/S0;->getValue()Ljava/lang/Object;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    check-cast p1, LG/S0;

    .line 220
    .line 221
    if-eqz p1, :cond_2

    .line 222
    .line 223
    invoke-interface {p1}, LG/S0;->getValue()Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    check-cast p1, Ljava/lang/Number;

    .line 228
    .line 229
    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    .line 230
    .line 231
    .line 232
    move-result-wide v2

    .line 233
    goto :goto_0

    .line 234
    :cond_2
    move-wide v2, v0

    .line 235
    :goto_0
    iget-object p1, p0, Lm/a;->g:Ljava/lang/Object;

    .line 236
    .line 237
    check-cast p1, Lm/G;

    .line 238
    .line 239
    iget-wide v4, p1, Lm/G;->c:J

    .line 240
    .line 241
    const-wide/high16 v6, -0x8000000000000000L

    .line 242
    .line 243
    cmp-long v4, v4, v6

    .line 244
    .line 245
    iget-object v5, p1, Lm/G;->a:LI/d;

    .line 246
    .line 247
    const/4 v6, 0x1

    .line 248
    iget-object v7, p0, Lm/a;->i:Ljava/lang/Object;

    .line 249
    .line 250
    check-cast v7, LM1/w;

    .line 251
    .line 252
    const/4 v8, 0x0

    .line 253
    iget-object v9, p0, Lm/a;->h:Ljava/lang/Object;

    .line 254
    .line 255
    check-cast v9, LD1/q;

    .line 256
    .line 257
    if-eqz v4, :cond_3

    .line 258
    .line 259
    iget v4, v9, LD1/q;->d:F

    .line 260
    .line 261
    invoke-interface {v7}, LM1/w;->n()Lv1/i;

    .line 262
    .line 263
    .line 264
    move-result-object v10

    .line 265
    invoke-static {v10}, Lm/e;->h(Lv1/i;)F

    .line 266
    .line 267
    .line 268
    move-result v10

    .line 269
    cmpg-float v4, v4, v10

    .line 270
    .line 271
    if-nez v4, :cond_3

    .line 272
    .line 273
    goto :goto_1

    .line 274
    :cond_3
    iput-wide v0, p1, Lm/G;->c:J

    .line 275
    .line 276
    iget v0, v5, LI/d;->f:I

    .line 277
    .line 278
    if-lez v0, :cond_5

    .line 279
    .line 280
    iget-object v1, v5, LI/d;->d:[Ljava/lang/Object;

    .line 281
    .line 282
    move v4, v8

    .line 283
    :cond_4
    aget-object v10, v1, v4

    .line 284
    .line 285
    check-cast v10, Lm/D;

    .line 286
    .line 287
    iput-boolean v6, v10, Lm/D;->j:Z

    .line 288
    .line 289
    add-int/lit8 v4, v4, 0x1

    .line 290
    .line 291
    if-lt v4, v0, :cond_4

    .line 292
    .line 293
    :cond_5
    invoke-interface {v7}, LM1/w;->n()Lv1/i;

    .line 294
    .line 295
    .line 296
    move-result-object v0

    .line 297
    invoke-static {v0}, Lm/e;->h(Lv1/i;)F

    .line 298
    .line 299
    .line 300
    move-result v0

    .line 301
    iput v0, v9, LD1/q;->d:F

    .line 302
    .line 303
    :goto_1
    iget v0, v9, LD1/q;->d:F

    .line 304
    .line 305
    const/4 v1, 0x0

    .line 306
    cmpg-float v1, v0, v1

    .line 307
    .line 308
    if-nez v1, :cond_7

    .line 309
    .line 310
    iget p1, v5, LI/d;->f:I

    .line 311
    .line 312
    if-lez p1, :cond_d

    .line 313
    .line 314
    iget-object v0, v5, LI/d;->d:[Ljava/lang/Object;

    .line 315
    .line 316
    :cond_6
    aget-object v1, v0, v8

    .line 317
    .line 318
    check-cast v1, Lm/D;

    .line 319
    .line 320
    iget-object v2, v1, Lm/D;->h:Lm/Y;

    .line 321
    .line 322
    iget-object v2, v2, Lm/Y;->c:Ljava/lang/Object;

    .line 323
    .line 324
    iget-object v3, v1, Lm/D;->g:LG/j0;

    .line 325
    .line 326
    invoke-virtual {v3, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 327
    .line 328
    .line 329
    iput-boolean v6, v1, Lm/D;->j:Z

    .line 330
    .line 331
    add-int/lit8 v8, v8, 0x1

    .line 332
    .line 333
    if-lt v8, p1, :cond_6

    .line 334
    .line 335
    goto :goto_3

    .line 336
    :cond_7
    iget-wide v9, p1, Lm/G;->c:J

    .line 337
    .line 338
    sub-long/2addr v2, v9

    .line 339
    long-to-float v1, v2

    .line 340
    div-float/2addr v1, v0

    .line 341
    float-to-long v0, v1

    .line 342
    iget v2, v5, LI/d;->f:I

    .line 343
    .line 344
    if-lez v2, :cond_c

    .line 345
    .line 346
    iget-object v3, v5, LI/d;->d:[Ljava/lang/Object;

    .line 347
    .line 348
    move v5, v6

    .line 349
    move v4, v8

    .line 350
    :cond_8
    aget-object v7, v3, v4

    .line 351
    .line 352
    check-cast v7, Lm/D;

    .line 353
    .line 354
    iget-boolean v9, v7, Lm/D;->i:Z

    .line 355
    .line 356
    if-nez v9, :cond_a

    .line 357
    .line 358
    iget-object v9, v7, Lm/D;->l:Lm/G;

    .line 359
    .line 360
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 361
    .line 362
    iget-object v9, v9, Lm/G;->b:LG/j0;

    .line 363
    .line 364
    invoke-virtual {v9, v10}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 365
    .line 366
    .line 367
    iget-boolean v9, v7, Lm/D;->j:Z

    .line 368
    .line 369
    if-eqz v9, :cond_9

    .line 370
    .line 371
    iput-boolean v8, v7, Lm/D;->j:Z

    .line 372
    .line 373
    iput-wide v0, v7, Lm/D;->k:J

    .line 374
    .line 375
    :cond_9
    iget-wide v9, v7, Lm/D;->k:J

    .line 376
    .line 377
    sub-long v9, v0, v9

    .line 378
    .line 379
    iget-object v11, v7, Lm/D;->h:Lm/Y;

    .line 380
    .line 381
    invoke-virtual {v11, v9, v10}, Lm/Y;->b(J)Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v11

    .line 385
    iget-object v12, v7, Lm/D;->g:LG/j0;

    .line 386
    .line 387
    invoke-virtual {v12, v11}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 388
    .line 389
    .line 390
    iget-object v11, v7, Lm/D;->h:Lm/Y;

    .line 391
    .line 392
    invoke-interface {v11, v9, v10}, Lm/f;->f(J)Z

    .line 393
    .line 394
    .line 395
    move-result v9

    .line 396
    iput-boolean v9, v7, Lm/D;->i:Z

    .line 397
    .line 398
    :cond_a
    iget-boolean v7, v7, Lm/D;->i:Z

    .line 399
    .line 400
    if-nez v7, :cond_b

    .line 401
    .line 402
    move v5, v8

    .line 403
    :cond_b
    add-int/lit8 v4, v4, 0x1

    .line 404
    .line 405
    if-lt v4, v2, :cond_8

    .line 406
    .line 407
    goto :goto_2

    .line 408
    :cond_c
    move v5, v6

    .line 409
    :goto_2
    xor-int/lit8 v0, v5, 0x1

    .line 410
    .line 411
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    iget-object p1, p1, Lm/G;->d:LG/j0;

    .line 416
    .line 417
    invoke-virtual {p1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 418
    .line 419
    .line 420
    :cond_d
    :goto_3
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 421
    .line 422
    return-object p1

    .line 423
    :pswitch_3
    check-cast p1, Lm/h;

    .line 424
    .line 425
    iget-object v0, p0, Lm/a;->f:Ljava/lang/Object;

    .line 426
    .line 427
    check-cast v0, Lm/d;

    .line 428
    .line 429
    iget-object v1, v0, Lm/d;->c:Lm/j;

    .line 430
    .line 431
    invoke-static {p1, v1}, Lm/e;->m(Lm/h;Lm/j;)V

    .line 432
    .line 433
    .line 434
    iget-object v1, p1, Lm/h;->e:LG/j0;

    .line 435
    .line 436
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v2

    .line 440
    invoke-static {v0, v2}, Lm/d;->a(Lm/d;Ljava/lang/Object;)Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v2

    .line 444
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 445
    .line 446
    .line 447
    move-result-object v1

    .line 448
    invoke-static {v2, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    move-result v1

    .line 452
    iget-object v3, p0, Lm/a;->h:Ljava/lang/Object;

    .line 453
    .line 454
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 455
    .line 456
    if-nez v1, :cond_f

    .line 457
    .line 458
    iget-object v1, v0, Lm/d;->c:Lm/j;

    .line 459
    .line 460
    iget-object v1, v1, Lm/j;->e:LG/j0;

    .line 461
    .line 462
    invoke-virtual {v1, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    iget-object v1, p0, Lm/a;->g:Ljava/lang/Object;

    .line 466
    .line 467
    check-cast v1, Lm/j;

    .line 468
    .line 469
    iget-object v1, v1, Lm/j;->e:LG/j0;

    .line 470
    .line 471
    invoke-virtual {v1, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 472
    .line 473
    .line 474
    if-eqz v3, :cond_e

    .line 475
    .line 476
    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    :cond_e
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 480
    .line 481
    iget-object v1, p1, Lm/h;->i:LG/j0;

    .line 482
    .line 483
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 484
    .line 485
    .line 486
    iget-object p1, p1, Lm/h;->d:LD1/j;

    .line 487
    .line 488
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    iget-object p1, p0, Lm/a;->i:Ljava/lang/Object;

    .line 492
    .line 493
    check-cast p1, LD1/p;

    .line 494
    .line 495
    const/4 v0, 0x1

    .line 496
    iput-boolean v0, p1, LD1/p;->d:Z

    .line 497
    .line 498
    goto :goto_4

    .line 499
    :cond_f
    if-eqz v3, :cond_10

    .line 500
    .line 501
    invoke-interface {v3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 502
    .line 503
    .line 504
    :cond_10
    :goto_4
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 505
    .line 506
    return-object p1

    .line 507
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
