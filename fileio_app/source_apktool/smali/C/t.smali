.class public final synthetic LC/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LC/t;->d:I

    iput-object p2, p0, LC/t;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x2

    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v5, 0x1

    .line 7
    iget v6, v1, LC/t;->d:I

    .line 8
    .line 9
    packed-switch v6, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object v0, v1, LC/t;->e:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast v0, Lr0/I;

    .line 15
    .line 16
    const-string v2, "measureAndLayout"

    .line 17
    .line 18
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    :try_start_0
    iget-object v2, v0, Lr0/I;->d:Lr0/w;

    .line 22
    .line 23
    invoke-virtual {v2, v5}, Lr0/w;->t(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 24
    .line 25
    .line 26
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 27
    .line 28
    .line 29
    const-string v2, "checkForSemanticsChanges"

    .line 30
    .line 31
    invoke-static {v2}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    :try_start_1
    invoke-virtual {v0}, Lr0/I;->f()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    .line 36
    .line 37
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 38
    .line 39
    .line 40
    iput-boolean v4, v0, Lr0/I;->J:Z

    .line 41
    .line 42
    return-void

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    move-object v2, v0

    .line 45
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 46
    .line 47
    .line 48
    throw v2

    .line 49
    :catchall_1
    move-exception v0

    .line 50
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 51
    .line 52
    .line 53
    throw v0

    .line 54
    :pswitch_0
    iget-object v0, v1, LC/t;->e:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v0, Lr0/w;

    .line 57
    .line 58
    iput-boolean v4, v0, Lr0/w;->v0:Z

    .line 59
    .line 60
    iget-object v2, v0, Lr0/w;->p0:Landroid/view/MotionEvent;

    .line 61
    .line 62
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 66
    .line 67
    .line 68
    move-result v3

    .line 69
    const/16 v4, 0xa

    .line 70
    .line 71
    if-ne v3, v4, :cond_0

    .line 72
    .line 73
    invoke-virtual {v0, v2}, Lr0/w;->G(Landroid/view/MotionEvent;)I

    .line 74
    .line 75
    .line 76
    return-void

    .line 77
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    const-string v2, "The ACTION_HOVER_EXIT event was not cleared."

    .line 80
    .line 81
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    throw v0

    .line 85
    :pswitch_1
    iget-object v0, v1, LC/t;->e:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v0, Lp1/u;

    .line 88
    .line 89
    invoke-virtual {v0}, Lp1/u;->c()V

    .line 90
    .line 91
    .line 92
    return-void

    .line 93
    :pswitch_2
    iget-object v0, v1, LC/t;->e:Ljava/lang/Object;

    .line 94
    .line 95
    move-object v2, v0

    .line 96
    check-cast v2, Lc1/q;

    .line 97
    .line 98
    const-string v0, "fetchFonts result is not OK. ("

    .line 99
    .line 100
    iget-object v4, v2, Lc1/q;->g:Ljava/lang/Object;

    .line 101
    .line 102
    monitor-enter v4

    .line 103
    :try_start_2
    iget-object v5, v2, Lc1/q;->k:LY/h;

    .line 104
    .line 105
    if-nez v5, :cond_1

    .line 106
    .line 107
    monitor-exit v4

    .line 108
    goto/16 :goto_6

    .line 109
    .line 110
    :catchall_2
    move-exception v0

    .line 111
    goto/16 :goto_8

    .line 112
    .line 113
    :cond_1
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 114
    :try_start_3
    invoke-virtual {v2}, Lc1/q;->b()LW0/d;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    iget v5, v4, LW0/d;->e:I

    .line 119
    .line 120
    if-ne v5, v3, :cond_2

    .line 121
    .line 122
    iget-object v3, v2, Lc1/q;->g:Ljava/lang/Object;

    .line 123
    .line 124
    monitor-enter v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 125
    :try_start_4
    monitor-exit v3

    .line 126
    goto :goto_0

    .line 127
    :catchall_3
    move-exception v0

    .line 128
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 129
    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 130
    :catchall_4
    move-exception v0

    .line 131
    goto/16 :goto_4

    .line 132
    .line 133
    :cond_2
    :goto_0
    if-nez v5, :cond_5

    .line 134
    .line 135
    :try_start_6
    const-string v0, "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"

    .line 136
    .line 137
    sget v3, LV0/c;->a:I

    .line 138
    .line 139
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 140
    .line 141
    .line 142
    iget-object v0, v2, Lc1/q;->f:LE0/a;

    .line 143
    .line 144
    iget-object v3, v2, Lc1/q;->d:Landroid/content/Context;

    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 147
    .line 148
    .line 149
    filled-new-array {v4}, [LW0/d;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    sget-object v5, LT0/c;->a:Li0/c;

    .line 154
    .line 155
    const-string v5, "TypefaceCompat.createFromFontInfo"

    .line 156
    .line 157
    invoke-static {v5}, LY/d;->M(Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_7

    .line 158
    .line 159
    .line 160
    :try_start_7
    sget-object v5, LT0/c;->a:Li0/c;

    .line 161
    .line 162
    invoke-virtual {v5, v3, v0}, Li0/c;->m(Landroid/content/Context;[LW0/d;)Landroid/graphics/Typeface;

    .line 163
    .line 164
    .line 165
    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_8

    .line 166
    :try_start_8
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 167
    .line 168
    .line 169
    iget-object v3, v2, Lc1/q;->d:Landroid/content/Context;

    .line 170
    .line 171
    iget-object v4, v4, LW0/d;->a:Landroid/net/Uri;

    .line 172
    .line 173
    invoke-static {v3, v4}, LF1/a;->S(Landroid/content/Context;Landroid/net/Uri;)Ljava/nio/MappedByteBuffer;

    .line 174
    .line 175
    .line 176
    move-result-object v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_7

    .line 177
    if-eqz v3, :cond_4

    .line 178
    .line 179
    if-eqz v0, :cond_4

    .line 180
    .line 181
    :try_start_9
    const-string v4, "EmojiCompat.MetadataRepo.create"

    .line 182
    .line 183
    invoke-static {v4}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    new-instance v4, Lc1/t;

    .line 187
    .line 188
    invoke-static {v3}, LY/f;->w(Ljava/nio/MappedByteBuffer;)Ld1/b;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    invoke-direct {v4, v0, v3}, Lc1/t;-><init>(Landroid/graphics/Typeface;Ld1/b;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    .line 193
    .line 194
    .line 195
    :try_start_a
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 196
    .line 197
    .line 198
    :try_start_b
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 199
    .line 200
    .line 201
    iget-object v3, v2, Lc1/q;->g:Ljava/lang/Object;

    .line 202
    .line 203
    monitor-enter v3
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    .line 204
    :try_start_c
    iget-object v0, v2, Lc1/q;->k:LY/h;

    .line 205
    .line 206
    if-eqz v0, :cond_3

    .line 207
    .line 208
    invoke-virtual {v0, v4}, LY/h;->B(Lc1/t;)V

    .line 209
    .line 210
    .line 211
    goto :goto_1

    .line 212
    :catchall_5
    move-exception v0

    .line 213
    goto :goto_2

    .line 214
    :cond_3
    :goto_1
    monitor-exit v3
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    .line 215
    :try_start_d
    invoke-virtual {v2}, Lc1/q;->a()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 216
    .line 217
    .line 218
    goto :goto_6

    .line 219
    :goto_2
    :try_start_e
    monitor-exit v3
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_5

    .line 220
    :try_start_f
    throw v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_4

    .line 221
    :catchall_6
    move-exception v0

    .line 222
    :try_start_10
    sget v3, LV0/c;->a:I

    .line 223
    .line 224
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 225
    .line 226
    .line 227
    throw v0

    .line 228
    :cond_4
    new-instance v0, Ljava/lang/RuntimeException;

    .line 229
    .line 230
    const-string v3, "Unable to open file."

    .line 231
    .line 232
    invoke-direct {v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    throw v0

    .line 236
    :catchall_7
    move-exception v0

    .line 237
    goto :goto_3

    .line 238
    :catchall_8
    move-exception v0

    .line 239
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 240
    .line 241
    .line 242
    throw v0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    .line 243
    :goto_3
    :try_start_11
    sget v3, LV0/c;->a:I

    .line 244
    .line 245
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 246
    .line 247
    .line 248
    throw v0

    .line 249
    :cond_5
    new-instance v3, Ljava/lang/RuntimeException;

    .line 250
    .line 251
    new-instance v4, Ljava/lang/StringBuilder;

    .line 252
    .line 253
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 257
    .line 258
    .line 259
    const-string v0, ")"

    .line 260
    .line 261
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 262
    .line 263
    .line 264
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    invoke-direct {v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    throw v3
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_4

    .line 272
    :goto_4
    iget-object v3, v2, Lc1/q;->g:Ljava/lang/Object;

    .line 273
    .line 274
    monitor-enter v3

    .line 275
    :try_start_12
    iget-object v4, v2, Lc1/q;->k:LY/h;

    .line 276
    .line 277
    if-eqz v4, :cond_6

    .line 278
    .line 279
    invoke-virtual {v4, v0}, LY/h;->A(Ljava/lang/Throwable;)V

    .line 280
    .line 281
    .line 282
    goto :goto_5

    .line 283
    :catchall_9
    move-exception v0

    .line 284
    goto :goto_7

    .line 285
    :cond_6
    :goto_5
    monitor-exit v3
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    .line 286
    invoke-virtual {v2}, Lc1/q;->a()V

    .line 287
    .line 288
    .line 289
    :goto_6
    return-void

    .line 290
    :goto_7
    :try_start_13
    monitor-exit v3
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 291
    throw v0

    .line 292
    :goto_8
    :try_start_14
    monitor-exit v4
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_2

    .line 293
    throw v0

    .line 294
    :pswitch_3
    iget-object v0, v1, LC/t;->e:Ljava/lang/Object;

    .line 295
    .line 296
    check-cast v0, LO0/y;

    .line 297
    .line 298
    invoke-static {v0}, LO0/y;->a(LO0/y;)V

    .line 299
    .line 300
    .line 301
    return-void

    .line 302
    :pswitch_4
    const-string v0, "this$0"

    .line 303
    .line 304
    iget-object v3, v1, LC/t;->e:Ljava/lang/Object;

    .line 305
    .line 306
    check-cast v3, Lb/k;

    .line 307
    .line 308
    invoke-static {v3, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 309
    .line 310
    .line 311
    iget-object v0, v3, Lb/k;->e:Ljava/lang/Runnable;

    .line 312
    .line 313
    if-eqz v0, :cond_7

    .line 314
    .line 315
    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    .line 316
    .line 317
    .line 318
    iput-object v2, v3, Lb/k;->e:Ljava/lang/Runnable;

    .line 319
    .line 320
    :cond_7
    return-void

    .line 321
    :pswitch_5
    iget-object v0, v1, LC/t;->e:Ljava/lang/Object;

    .line 322
    .line 323
    check-cast v0, Landroidx/lifecycle/B;

    .line 324
    .line 325
    const-string v2, "this$0"

    .line 326
    .line 327
    invoke-static {v0, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    iget v2, v0, Landroidx/lifecycle/B;->e:I

    .line 331
    .line 332
    iget-object v3, v0, Landroidx/lifecycle/B;->i:Landroidx/lifecycle/w;

    .line 333
    .line 334
    if-nez v2, :cond_8

    .line 335
    .line 336
    iput-boolean v5, v0, Landroidx/lifecycle/B;->f:Z

    .line 337
    .line 338
    sget-object v2, Landroidx/lifecycle/n;->ON_PAUSE:Landroidx/lifecycle/n;

    .line 339
    .line 340
    invoke-virtual {v3, v2}, Landroidx/lifecycle/w;->e(Landroidx/lifecycle/n;)V

    .line 341
    .line 342
    .line 343
    :cond_8
    iget v2, v0, Landroidx/lifecycle/B;->d:I

    .line 344
    .line 345
    if-nez v2, :cond_9

    .line 346
    .line 347
    iget-boolean v2, v0, Landroidx/lifecycle/B;->f:Z

    .line 348
    .line 349
    if-eqz v2, :cond_9

    .line 350
    .line 351
    sget-object v2, Landroidx/lifecycle/n;->ON_STOP:Landroidx/lifecycle/n;

    .line 352
    .line 353
    invoke-virtual {v3, v2}, Landroidx/lifecycle/w;->e(Landroidx/lifecycle/n;)V

    .line 354
    .line 355
    .line 356
    iput-boolean v5, v0, Landroidx/lifecycle/B;->g:Z

    .line 357
    .line 358
    :cond_9
    return-void

    .line 359
    :pswitch_6
    iget-object v0, v1, LC/t;->e:Ljava/lang/Object;

    .line 360
    .line 361
    check-cast v0, Landroid/view/View;

    .line 362
    .line 363
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 364
    .line 365
    .line 366
    move-result-object v2

    .line 367
    const-string v3, "input_method"

    .line 368
    .line 369
    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    check-cast v2, Landroid/view/inputmethod/InputMethodManager;

    .line 374
    .line 375
    invoke-virtual {v2, v0, v4}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 376
    .line 377
    .line 378
    return-void

    .line 379
    :pswitch_7
    iget-object v6, v1, LC/t;->e:Ljava/lang/Object;

    .line 380
    .line 381
    check-cast v6, LU/d;

    .line 382
    .line 383
    invoke-virtual {v6}, LU/d;->g()Z

    .line 384
    .line 385
    .line 386
    move-result v7

    .line 387
    if-nez v7, :cond_a

    .line 388
    .line 389
    goto/16 :goto_18

    .line 390
    .line 391
    :cond_a
    iget-object v7, v6, LU/d;->d:Lr0/w;

    .line 392
    .line 393
    invoke-virtual {v7, v5}, Lr0/w;->t(Z)V

    .line 394
    .line 395
    .line 396
    invoke-virtual {v7}, Lr0/w;->getSemanticsOwner()Lx0/n;

    .line 397
    .line 398
    .line 399
    move-result-object v8

    .line 400
    invoke-virtual {v8}, Lx0/n;->a()Lx0/m;

    .line 401
    .line 402
    .line 403
    move-result-object v8

    .line 404
    iget-object v9, v6, LU/d;->r:Lr0/Q0;

    .line 405
    .line 406
    invoke-virtual {v6, v8, v9}, LU/d;->k(Lx0/m;Lr0/Q0;)V

    .line 407
    .line 408
    .line 409
    invoke-virtual {v7}, Lr0/w;->getSemanticsOwner()Lx0/n;

    .line 410
    .line 411
    .line 412
    move-result-object v8

    .line 413
    invoke-virtual {v8}, Lx0/n;->a()Lx0/m;

    .line 414
    .line 415
    .line 416
    move-result-object v8

    .line 417
    iget-object v9, v6, LU/d;->r:Lr0/Q0;

    .line 418
    .line 419
    invoke-virtual {v6, v8, v9}, LU/d;->i(Lx0/m;Lr0/Q0;)V

    .line 420
    .line 421
    .line 422
    invoke-virtual {v6}, LU/d;->f()Lj/r;

    .line 423
    .line 424
    .line 425
    move-result-object v8

    .line 426
    iget-object v9, v8, Lj/r;->b:[I

    .line 427
    .line 428
    iget-object v10, v8, Lj/r;->a:[J

    .line 429
    .line 430
    array-length v11, v10

    .line 431
    sub-int/2addr v11, v3

    .line 432
    iget-object v12, v6, LU/d;->q:Lj/r;

    .line 433
    .line 434
    const-wide/16 v13, 0x80

    .line 435
    .line 436
    const-wide/16 v15, 0xff

    .line 437
    .line 438
    const/16 v4, 0x8

    .line 439
    .line 440
    const-wide v17, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    const/16 v19, 0x7

    .line 446
    .line 447
    if-ltz v11, :cond_1b

    .line 448
    .line 449
    move-object/from16 v20, v6

    .line 450
    .line 451
    const/4 v3, 0x0

    .line 452
    :goto_9
    aget-wide v5, v10, v3

    .line 453
    .line 454
    not-long v0, v5

    .line 455
    shl-long v0, v0, v19

    .line 456
    .line 457
    and-long/2addr v0, v5

    .line 458
    and-long v0, v0, v17

    .line 459
    .line 460
    cmp-long v0, v0, v17

    .line 461
    .line 462
    if-eqz v0, :cond_1a

    .line 463
    .line 464
    sub-int v0, v3, v11

    .line 465
    .line 466
    not-int v0, v0

    .line 467
    ushr-int/lit8 v0, v0, 0x1f

    .line 468
    .line 469
    rsub-int/lit8 v0, v0, 0x8

    .line 470
    .line 471
    const/4 v1, 0x0

    .line 472
    :goto_a
    if-ge v1, v0, :cond_19

    .line 473
    .line 474
    and-long v22, v5, v15

    .line 475
    .line 476
    cmp-long v22, v22, v13

    .line 477
    .line 478
    if-gez v22, :cond_18

    .line 479
    .line 480
    const/16 v21, 0x3

    .line 481
    .line 482
    shl-int/lit8 v22, v3, 0x3

    .line 483
    .line 484
    add-int v22, v22, v1

    .line 485
    .line 486
    aget v13, v9, v22

    .line 487
    .line 488
    invoke-virtual {v12, v13}, Lj/r;->e(I)Ljava/lang/Object;

    .line 489
    .line 490
    .line 491
    move-result-object v14

    .line 492
    check-cast v14, Lr0/Q0;

    .line 493
    .line 494
    invoke-virtual {v8, v13}, Lj/r;->e(I)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v13

    .line 498
    check-cast v13, Lr0/R0;

    .line 499
    .line 500
    if-eqz v13, :cond_b

    .line 501
    .line 502
    iget-object v13, v13, Lr0/R0;->a:Lx0/m;

    .line 503
    .line 504
    goto :goto_b

    .line 505
    :cond_b
    move-object v13, v2

    .line 506
    :goto_b
    if-eqz v13, :cond_17

    .line 507
    .line 508
    iget-object v15, v13, Lx0/m;->d:Lx0/i;

    .line 509
    .line 510
    iget v13, v13, Lx0/m;->g:I

    .line 511
    .line 512
    iget-object v4, v15, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 513
    .line 514
    if-nez v14, :cond_10

    .line 515
    .line 516
    invoke-virtual {v15}, Lx0/i;->iterator()Ljava/util/Iterator;

    .line 517
    .line 518
    .line 519
    move-result-object v14

    .line 520
    :goto_c
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    .line 521
    .line 522
    .line 523
    move-result v15

    .line 524
    if-eqz v15, :cond_f

    .line 525
    .line 526
    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 527
    .line 528
    .line 529
    move-result-object v15

    .line 530
    check-cast v15, Ljava/util/Map$Entry;

    .line 531
    .line 532
    invoke-interface {v15}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v15

    .line 536
    sget-object v2, Lx0/p;->u:Lx0/s;

    .line 537
    .line 538
    invoke-static {v15, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 539
    .line 540
    .line 541
    move-result v15

    .line 542
    if-eqz v15, :cond_e

    .line 543
    .line 544
    invoke-virtual {v4, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 545
    .line 546
    .line 547
    move-result-object v2

    .line 548
    if-nez v2, :cond_c

    .line 549
    .line 550
    const/4 v2, 0x0

    .line 551
    :cond_c
    check-cast v2, Ljava/util/List;

    .line 552
    .line 553
    if-eqz v2, :cond_d

    .line 554
    .line 555
    invoke-static {v2}, Ls1/l;->Q(Ljava/util/List;)Ljava/lang/Object;

    .line 556
    .line 557
    .line 558
    move-result-object v2

    .line 559
    check-cast v2, Lz0/f;

    .line 560
    .line 561
    goto :goto_d

    .line 562
    :cond_d
    const/4 v2, 0x0

    .line 563
    :goto_d
    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 564
    .line 565
    .line 566
    move-result-object v2

    .line 567
    move-object/from16 v15, v20

    .line 568
    .line 569
    invoke-virtual {v15, v2, v13}, LU/d;->j(Ljava/lang/String;I)V

    .line 570
    .line 571
    .line 572
    :cond_e
    const/4 v2, 0x0

    .line 573
    goto :goto_c

    .line 574
    :cond_f
    move-object/from16 v26, v8

    .line 575
    .line 576
    move-object/from16 v2, v20

    .line 577
    .line 578
    :goto_e
    move-object/from16 v20, v9

    .line 579
    .line 580
    goto :goto_12

    .line 581
    :cond_10
    move-object/from16 v2, v20

    .line 582
    .line 583
    invoke-virtual {v15}, Lx0/i;->iterator()Ljava/util/Iterator;

    .line 584
    .line 585
    .line 586
    move-result-object v15

    .line 587
    :goto_f
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    .line 588
    .line 589
    .line 590
    move-result v20

    .line 591
    if-eqz v20, :cond_16

    .line 592
    .line 593
    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 594
    .line 595
    .line 596
    move-result-object v20

    .line 597
    check-cast v20, Ljava/util/Map$Entry;

    .line 598
    .line 599
    invoke-interface/range {v20 .. v20}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 600
    .line 601
    .line 602
    move-result-object v20

    .line 603
    move-object/from16 v26, v8

    .line 604
    .line 605
    move-object/from16 v8, v20

    .line 606
    .line 607
    check-cast v8, Lx0/s;

    .line 608
    .line 609
    move-object/from16 v20, v9

    .line 610
    .line 611
    sget-object v9, Lx0/p;->u:Lx0/s;

    .line 612
    .line 613
    invoke-static {v8, v9}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 614
    .line 615
    .line 616
    move-result v8

    .line 617
    if-eqz v8, :cond_15

    .line 618
    .line 619
    iget-object v8, v14, Lr0/Q0;->a:Lx0/i;

    .line 620
    .line 621
    iget-object v8, v8, Lx0/i;->d:Ljava/util/LinkedHashMap;

    .line 622
    .line 623
    invoke-virtual {v8, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 624
    .line 625
    .line 626
    move-result-object v8

    .line 627
    if-nez v8, :cond_11

    .line 628
    .line 629
    const/4 v8, 0x0

    .line 630
    :cond_11
    check-cast v8, Ljava/util/List;

    .line 631
    .line 632
    if-eqz v8, :cond_12

    .line 633
    .line 634
    invoke-static {v8}, Ls1/l;->Q(Ljava/util/List;)Ljava/lang/Object;

    .line 635
    .line 636
    .line 637
    move-result-object v8

    .line 638
    check-cast v8, Lz0/f;

    .line 639
    .line 640
    goto :goto_10

    .line 641
    :cond_12
    const/4 v8, 0x0

    .line 642
    :goto_10
    invoke-virtual {v4, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 643
    .line 644
    .line 645
    move-result-object v9

    .line 646
    if-nez v9, :cond_13

    .line 647
    .line 648
    const/4 v9, 0x0

    .line 649
    :cond_13
    check-cast v9, Ljava/util/List;

    .line 650
    .line 651
    if-eqz v9, :cond_14

    .line 652
    .line 653
    invoke-static {v9}, Ls1/l;->Q(Ljava/util/List;)Ljava/lang/Object;

    .line 654
    .line 655
    .line 656
    move-result-object v9

    .line 657
    check-cast v9, Lz0/f;

    .line 658
    .line 659
    goto :goto_11

    .line 660
    :cond_14
    const/4 v9, 0x0

    .line 661
    :goto_11
    invoke-static {v8, v9}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 662
    .line 663
    .line 664
    move-result v8

    .line 665
    if-nez v8, :cond_15

    .line 666
    .line 667
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 668
    .line 669
    .line 670
    move-result-object v8

    .line 671
    invoke-virtual {v2, v8, v13}, LU/d;->j(Ljava/lang/String;I)V

    .line 672
    .line 673
    .line 674
    :cond_15
    move-object/from16 v9, v20

    .line 675
    .line 676
    move-object/from16 v8, v26

    .line 677
    .line 678
    goto :goto_f

    .line 679
    :cond_16
    move-object/from16 v26, v8

    .line 680
    .line 681
    goto :goto_e

    .line 682
    :goto_12
    const/16 v4, 0x8

    .line 683
    .line 684
    goto :goto_13

    .line 685
    :cond_17
    const-string v0, "no value for specified key"

    .line 686
    .line 687
    invoke-static {v0}, LY/h;->J(Ljava/lang/String;)V

    .line 688
    .line 689
    .line 690
    const/4 v0, 0x0

    .line 691
    throw v0

    .line 692
    :cond_18
    move-object/from16 v26, v8

    .line 693
    .line 694
    move-object/from16 v2, v20

    .line 695
    .line 696
    move-object/from16 v20, v9

    .line 697
    .line 698
    :goto_13
    shr-long/2addr v5, v4

    .line 699
    const/4 v8, 0x1

    .line 700
    add-int/2addr v1, v8

    .line 701
    move-object/from16 v9, v20

    .line 702
    .line 703
    move-object/from16 v8, v26

    .line 704
    .line 705
    const-wide/16 v13, 0x80

    .line 706
    .line 707
    const-wide/16 v15, 0xff

    .line 708
    .line 709
    move-object/from16 v20, v2

    .line 710
    .line 711
    const/4 v2, 0x0

    .line 712
    goto/16 :goto_a

    .line 713
    .line 714
    :cond_19
    move-object/from16 v26, v8

    .line 715
    .line 716
    move-object/from16 v2, v20

    .line 717
    .line 718
    const/4 v8, 0x1

    .line 719
    move-object/from16 v20, v9

    .line 720
    .line 721
    if-ne v0, v4, :cond_1c

    .line 722
    .line 723
    goto :goto_14

    .line 724
    :cond_1a
    move-object/from16 v26, v8

    .line 725
    .line 726
    move-object/from16 v2, v20

    .line 727
    .line 728
    const/4 v8, 0x1

    .line 729
    move-object/from16 v20, v9

    .line 730
    .line 731
    :goto_14
    if-eq v3, v11, :cond_1c

    .line 732
    .line 733
    add-int/2addr v3, v8

    .line 734
    move-object/from16 v1, p0

    .line 735
    .line 736
    move-object/from16 v9, v20

    .line 737
    .line 738
    move-object/from16 v8, v26

    .line 739
    .line 740
    const/16 v4, 0x8

    .line 741
    .line 742
    const-wide/16 v13, 0x80

    .line 743
    .line 744
    const-wide/16 v15, 0xff

    .line 745
    .line 746
    move-object/from16 v20, v2

    .line 747
    .line 748
    const/4 v2, 0x0

    .line 749
    goto/16 :goto_9

    .line 750
    .line 751
    :cond_1b
    move-object v2, v6

    .line 752
    :cond_1c
    invoke-virtual {v12}, Lj/r;->a()V

    .line 753
    .line 754
    .line 755
    invoke-virtual {v2}, LU/d;->f()Lj/r;

    .line 756
    .line 757
    .line 758
    move-result-object v0

    .line 759
    iget-object v1, v0, Lj/r;->b:[I

    .line 760
    .line 761
    iget-object v3, v0, Lj/r;->c:[Ljava/lang/Object;

    .line 762
    .line 763
    iget-object v0, v0, Lj/r;->a:[J

    .line 764
    .line 765
    array-length v4, v0

    .line 766
    const/4 v5, 0x2

    .line 767
    sub-int/2addr v4, v5

    .line 768
    if-ltz v4, :cond_20

    .line 769
    .line 770
    const/4 v5, 0x0

    .line 771
    :goto_15
    aget-wide v8, v0, v5

    .line 772
    .line 773
    not-long v10, v8

    .line 774
    shl-long v10, v10, v19

    .line 775
    .line 776
    and-long/2addr v10, v8

    .line 777
    and-long v10, v10, v17

    .line 778
    .line 779
    cmp-long v6, v10, v17

    .line 780
    .line 781
    if-eqz v6, :cond_1f

    .line 782
    .line 783
    sub-int v6, v5, v4

    .line 784
    .line 785
    not-int v6, v6

    .line 786
    ushr-int/lit8 v6, v6, 0x1f

    .line 787
    .line 788
    const/16 v10, 0x8

    .line 789
    .line 790
    rsub-int/lit8 v6, v6, 0x8

    .line 791
    .line 792
    const/4 v10, 0x0

    .line 793
    :goto_16
    if-ge v10, v6, :cond_1e

    .line 794
    .line 795
    const-wide/16 v13, 0xff

    .line 796
    .line 797
    and-long v24, v8, v13

    .line 798
    .line 799
    const-wide/16 v22, 0x80

    .line 800
    .line 801
    cmp-long v11, v24, v22

    .line 802
    .line 803
    if-gez v11, :cond_1d

    .line 804
    .line 805
    const/4 v11, 0x3

    .line 806
    shl-int/lit8 v15, v5, 0x3

    .line 807
    .line 808
    add-int/2addr v15, v10

    .line 809
    aget v11, v1, v15

    .line 810
    .line 811
    aget-object v15, v3, v15

    .line 812
    .line 813
    check-cast v15, Lr0/R0;

    .line 814
    .line 815
    new-instance v13, Lr0/Q0;

    .line 816
    .line 817
    iget-object v14, v15, Lr0/R0;->a:Lx0/m;

    .line 818
    .line 819
    invoke-virtual {v2}, LU/d;->f()Lj/r;

    .line 820
    .line 821
    .line 822
    move-result-object v15

    .line 823
    invoke-direct {v13, v14, v15}, Lr0/Q0;-><init>(Lx0/m;Lj/r;)V

    .line 824
    .line 825
    .line 826
    invoke-virtual {v12, v11, v13}, Lj/r;->h(ILjava/lang/Object;)V

    .line 827
    .line 828
    .line 829
    :cond_1d
    const/16 v11, 0x8

    .line 830
    .line 831
    shr-long/2addr v8, v11

    .line 832
    const/4 v13, 0x1

    .line 833
    add-int/2addr v10, v13

    .line 834
    goto :goto_16

    .line 835
    :cond_1e
    const/16 v11, 0x8

    .line 836
    .line 837
    const/4 v13, 0x1

    .line 838
    const-wide/16 v22, 0x80

    .line 839
    .line 840
    if-ne v6, v11, :cond_20

    .line 841
    .line 842
    goto :goto_17

    .line 843
    :cond_1f
    const/16 v11, 0x8

    .line 844
    .line 845
    const/4 v13, 0x1

    .line 846
    const-wide/16 v22, 0x80

    .line 847
    .line 848
    :goto_17
    if-eq v5, v4, :cond_20

    .line 849
    .line 850
    add-int/2addr v5, v13

    .line 851
    goto :goto_15

    .line 852
    :cond_20
    new-instance v0, Lr0/Q0;

    .line 853
    .line 854
    invoke-virtual {v7}, Lr0/w;->getSemanticsOwner()Lx0/n;

    .line 855
    .line 856
    .line 857
    move-result-object v1

    .line 858
    invoke-virtual {v1}, Lx0/n;->a()Lx0/m;

    .line 859
    .line 860
    .line 861
    move-result-object v1

    .line 862
    invoke-virtual {v2}, LU/d;->f()Lj/r;

    .line 863
    .line 864
    .line 865
    move-result-object v3

    .line 866
    invoke-direct {v0, v1, v3}, Lr0/Q0;-><init>(Lx0/m;Lj/r;)V

    .line 867
    .line 868
    .line 869
    iput-object v0, v2, LU/d;->r:Lr0/Q0;

    .line 870
    .line 871
    const/4 v8, 0x0

    .line 872
    iput-boolean v8, v2, LU/d;->s:Z

    .line 873
    .line 874
    :goto_18
    return-void

    .line 875
    :pswitch_8
    move v8, v4

    .line 876
    iget-object v0, v1, LC/t;->e:Ljava/lang/Object;

    .line 877
    .line 878
    check-cast v0, LF0/B;

    .line 879
    .line 880
    const/4 v2, 0x0

    .line 881
    iput-object v2, v0, LF0/B;->n:LC/t;

    .line 882
    .line 883
    iget-object v3, v0, LF0/B;->m:LI/d;

    .line 884
    .line 885
    iget v4, v3, LI/d;->f:I

    .line 886
    .line 887
    if-lez v4, :cond_27

    .line 888
    .line 889
    iget-object v5, v3, LI/d;->d:[Ljava/lang/Object;

    .line 890
    .line 891
    move-object v6, v2

    .line 892
    move v7, v8

    .line 893
    :cond_21
    aget-object v9, v5, v7

    .line 894
    .line 895
    check-cast v9, LF0/A;

    .line 896
    .line 897
    invoke-virtual {v9}, Ljava/lang/Enum;->ordinal()I

    .line 898
    .line 899
    .line 900
    move-result v10

    .line 901
    if-eqz v10, :cond_26

    .line 902
    .line 903
    const/4 v11, 0x1

    .line 904
    if-eq v10, v11, :cond_25

    .line 905
    .line 906
    const/4 v11, 0x2

    .line 907
    const/4 v12, 0x3

    .line 908
    if-eq v10, v11, :cond_23

    .line 909
    .line 910
    if-eq v10, v12, :cond_23

    .line 911
    .line 912
    :cond_22
    :goto_19
    const/4 v9, 0x1

    .line 913
    goto :goto_1c

    .line 914
    :cond_23
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 915
    .line 916
    invoke-static {v2, v10}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 917
    .line 918
    .line 919
    move-result v10

    .line 920
    if-nez v10, :cond_22

    .line 921
    .line 922
    sget-object v6, LF0/A;->f:LF0/A;

    .line 923
    .line 924
    if-ne v9, v6, :cond_24

    .line 925
    .line 926
    const/4 v6, 0x1

    .line 927
    goto :goto_1a

    .line 928
    :cond_24
    move v6, v8

    .line 929
    :goto_1a
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 930
    .line 931
    .line 932
    move-result-object v6

    .line 933
    goto :goto_19

    .line 934
    :cond_25
    const/4 v11, 0x2

    .line 935
    const/4 v12, 0x3

    .line 936
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 937
    .line 938
    :goto_1b
    move-object v6, v2

    .line 939
    goto :goto_19

    .line 940
    :cond_26
    const/4 v11, 0x2

    .line 941
    const/4 v12, 0x3

    .line 942
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 943
    .line 944
    goto :goto_1b

    .line 945
    :goto_1c
    add-int/2addr v7, v9

    .line 946
    if-lt v7, v4, :cond_21

    .line 947
    .line 948
    goto :goto_1d

    .line 949
    :cond_27
    move-object v6, v2

    .line 950
    :goto_1d
    invoke-virtual {v3}, LI/d;->g()V

    .line 951
    .line 952
    .line 953
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 954
    .line 955
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 956
    .line 957
    .line 958
    move-result v3

    .line 959
    iget-object v0, v0, LF0/B;->b:LF0/n;

    .line 960
    .line 961
    if-eqz v3, :cond_28

    .line 962
    .line 963
    iget-object v3, v0, LF0/n;->a:Ljava/lang/Object;

    .line 964
    .line 965
    invoke-interface {v3}, Lr1/d;->getValue()Ljava/lang/Object;

    .line 966
    .line 967
    .line 968
    move-result-object v3

    .line 969
    check-cast v3, Landroid/view/inputmethod/InputMethodManager;

    .line 970
    .line 971
    iget-object v4, v0, LF0/n;->b:Ljava/lang/Object;

    .line 972
    .line 973
    check-cast v4, Landroid/view/View;

    .line 974
    .line 975
    invoke-virtual {v3, v4}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 976
    .line 977
    .line 978
    :cond_28
    if-eqz v6, :cond_2a

    .line 979
    .line 980
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 981
    .line 982
    .line 983
    move-result v3

    .line 984
    if-eqz v3, :cond_29

    .line 985
    .line 986
    iget-object v3, v0, LF0/n;->c:Ljava/lang/Object;

    .line 987
    .line 988
    check-cast v3, LA/Z;

    .line 989
    .line 990
    iget-object v3, v3, LA/Z;->e:Ljava/lang/Object;

    .line 991
    .line 992
    check-cast v3, LA/Z;

    .line 993
    .line 994
    invoke-virtual {v3}, LA/Z;->A()V

    .line 995
    .line 996
    .line 997
    goto :goto_1e

    .line 998
    :cond_29
    iget-object v3, v0, LF0/n;->c:Ljava/lang/Object;

    .line 999
    .line 1000
    check-cast v3, LA/Z;

    .line 1001
    .line 1002
    iget-object v3, v3, LA/Z;->e:Ljava/lang/Object;

    .line 1003
    .line 1004
    check-cast v3, LA/Z;

    .line 1005
    .line 1006
    invoke-virtual {v3}, LA/Z;->s()V

    .line 1007
    .line 1008
    .line 1009
    :cond_2a
    :goto_1e
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 1010
    .line 1011
    invoke-static {v2, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 1012
    .line 1013
    .line 1014
    move-result v2

    .line 1015
    if-eqz v2, :cond_2b

    .line 1016
    .line 1017
    iget-object v2, v0, LF0/n;->a:Ljava/lang/Object;

    .line 1018
    .line 1019
    invoke-interface {v2}, Lr1/d;->getValue()Ljava/lang/Object;

    .line 1020
    .line 1021
    .line 1022
    move-result-object v2

    .line 1023
    check-cast v2, Landroid/view/inputmethod/InputMethodManager;

    .line 1024
    .line 1025
    iget-object v0, v0, LF0/n;->b:Ljava/lang/Object;

    .line 1026
    .line 1027
    check-cast v0, Landroid/view/View;

    .line 1028
    .line 1029
    invoke-virtual {v2, v0}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    .line 1030
    .line 1031
    .line 1032
    :cond_2b
    return-void

    .line 1033
    :pswitch_9
    iget-object v0, v1, LC/t;->e:Ljava/lang/Object;

    .line 1034
    .line 1035
    check-cast v0, LC/u;

    .line 1036
    .line 1037
    invoke-static {v0}, LC/u;->a(LC/u;)V

    .line 1038
    .line 1039
    .line 1040
    return-void

    .line 1041
    :pswitch_data_0
    .packed-switch 0x0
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
