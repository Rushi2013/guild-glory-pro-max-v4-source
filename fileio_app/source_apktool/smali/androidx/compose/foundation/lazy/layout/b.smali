.class public final Landroidx/compose/foundation/lazy/layout/b;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic e:Lt/A;

.field public final synthetic f:LS/q;

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:LG/c0;


# direct methods
.method public constructor <init>(Lt/A;LS/q;Lkotlin/jvm/functions/Function2;LG/c0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/b;->e:Lt/A;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/b;->f:LS/q;

    .line 4
    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/lazy/layout/b;->g:Lkotlin/jvm/functions/Function2;

    .line 6
    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/lazy/layout/b;->h:LG/c0;

    .line 8
    .line 9
    const/4 p1, 0x3

    .line 10
    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, LP/c;

    .line 2
    .line 3
    check-cast p2, LG/p;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    sget-object v0, LG/l;->a:LG/W;

    .line 15
    .line 16
    if-ne p3, v0, :cond_0

    .line 17
    .line 18
    new-instance p3, Lt/r;

    .line 19
    .line 20
    new-instance v1, LC/v;

    .line 21
    .line 22
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/b;->h:LG/c0;

    .line 23
    .line 24
    const/4 v3, 0x2

    .line 25
    invoke-direct {v1, v2, v3}, LC/v;-><init>(LG/c0;I)V

    .line 26
    .line 27
    .line 28
    invoke-direct {p3, p1, v1}, Lt/r;-><init>(LP/c;LC/v;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_0
    check-cast p3, Lt/r;

    .line 35
    .line 36
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-ne p1, v0, :cond_1

    .line 41
    .line 42
    new-instance p1, Lo0/V;

    .line 43
    .line 44
    new-instance v1, Ly/s;

    .line 45
    .line 46
    invoke-direct {v1, p3}, Ly/s;-><init>(Lt/r;)V

    .line 47
    .line 48
    .line 49
    invoke-direct {p1, v1}, Lo0/V;-><init>(Lo0/Y;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p2, p1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    :cond_1
    check-cast p1, Lo0/V;

    .line 56
    .line 57
    const/4 v7, 0x0

    .line 58
    iget-object v8, p0, Landroidx/compose/foundation/lazy/layout/b;->e:Lt/A;

    .line 59
    .line 60
    if-eqz v8, :cond_a

    .line 61
    .line 62
    const v1, 0xc3c1857

    .line 63
    .line 64
    .line 65
    invoke-virtual {p2, v1}, LG/p;->U(I)V

    .line 66
    .line 67
    .line 68
    const v1, 0x650ec3

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, v1}, LG/p;->U(I)V

    .line 72
    .line 73
    .line 74
    sget-object v1, Lt/M;->a:Lt/g;

    .line 75
    .line 76
    if-eqz v1, :cond_2

    .line 77
    .line 78
    const v2, 0x485a89af

    .line 79
    .line 80
    .line 81
    invoke-virtual {p2, v2}, LG/p;->U(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p2, v7}, LG/p;->p(Z)V

    .line 85
    .line 86
    .line 87
    move-object v5, v1

    .line 88
    goto :goto_0

    .line 89
    :cond_2
    const v1, 0x485b21a8    # 224390.62f

    .line 90
    .line 91
    .line 92
    invoke-virtual {p2, v1}, LG/p;->U(I)V

    .line 93
    .line 94
    .line 95
    sget-object v1, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->f:LG/T0;

    .line 96
    .line 97
    invoke-virtual {p2, v1}, LG/p;->k(LG/p0;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    check-cast v1, Landroid/view/View;

    .line 102
    .line 103
    invoke-virtual {p2, v1}, LG/p;->f(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    if-nez v2, :cond_3

    .line 112
    .line 113
    if-ne v3, v0, :cond_4

    .line 114
    .line 115
    :cond_3
    new-instance v3, Lt/b;

    .line 116
    .line 117
    invoke-direct {v3, v1}, Lt/b;-><init>(Landroid/view/View;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {p2, v3}, LG/p;->e0(Ljava/lang/Object;)V

    .line 121
    .line 122
    .line 123
    :cond_4
    check-cast v3, Lt/b;

    .line 124
    .line 125
    invoke-virtual {p2, v7}, LG/p;->p(Z)V

    .line 126
    .line 127
    .line 128
    move-object v5, v3

    .line 129
    :goto_0
    invoke-virtual {p2, v7}, LG/p;->p(Z)V

    .line 130
    .line 131
    .line 132
    filled-new-array {v8, p3, p1, v5}, [Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v9

    .line 136
    invoke-virtual {p2, v8}, LG/p;->f(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    invoke-virtual {p2, p3}, LG/p;->h(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v2

    .line 144
    or-int/2addr v1, v2

    .line 145
    invoke-virtual {p2, p1}, LG/p;->h(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result v2

    .line 149
    or-int/2addr v1, v2

    .line 150
    invoke-virtual {p2, v5}, LG/p;->h(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v2

    .line 154
    or-int/2addr v1, v2

    .line 155
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v2

    .line 159
    if-nez v1, :cond_5

    .line 160
    .line 161
    if-ne v2, v0, :cond_6

    .line 162
    .line 163
    :cond_5
    new-instance v10, Lm/a;

    .line 164
    .line 165
    const/4 v6, 0x3

    .line 166
    move-object v1, v10

    .line 167
    move-object v2, v8

    .line 168
    move-object v3, p3

    .line 169
    move-object v4, p1

    .line 170
    invoke-direct/range {v1 .. v6}, Lm/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p2, v10}, LG/p;->e0(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    move-object v2, v10

    .line 177
    :cond_6
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 178
    .line 179
    const/4 v1, 0x4

    .line 180
    invoke-static {v9, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    array-length v3, v1

    .line 185
    move v4, v7

    .line 186
    move v5, v4

    .line 187
    :goto_1
    if-ge v4, v3, :cond_7

    .line 188
    .line 189
    aget-object v6, v1, v4

    .line 190
    .line 191
    invoke-virtual {p2, v6}, LG/p;->f(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v6

    .line 195
    or-int/2addr v5, v6

    .line 196
    add-int/lit8 v4, v4, 0x1

    .line 197
    .line 198
    goto :goto_1

    .line 199
    :cond_7
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    if-nez v5, :cond_8

    .line 204
    .line 205
    if-ne v1, v0, :cond_9

    .line 206
    .line 207
    :cond_8
    new-instance v1, LG/G;

    .line 208
    .line 209
    invoke-direct {v1, v2}, LG/G;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p2, v1}, LG/p;->e0(Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    :cond_9
    invoke-virtual {p2, v7}, LG/p;->p(Z)V

    .line 216
    .line 217
    .line 218
    goto :goto_2

    .line 219
    :cond_a
    const v1, 0xc452841

    .line 220
    .line 221
    .line 222
    invoke-virtual {p2, v1}, LG/p;->U(I)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p2, v7}, LG/p;->p(Z)V

    .line 226
    .line 227
    .line 228
    :goto_2
    sget v1, Lt/B;->b:I

    .line 229
    .line 230
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/b;->f:LS/q;

    .line 231
    .line 232
    if-eqz v8, :cond_c

    .line 233
    .line 234
    new-instance v2, Landroidx/compose/foundation/lazy/layout/TraversablePrefetchStateModifierElement;

    .line 235
    .line 236
    invoke-direct {v2, v8}, Landroidx/compose/foundation/lazy/layout/TraversablePrefetchStateModifierElement;-><init>(Lt/A;)V

    .line 237
    .line 238
    .line 239
    invoke-interface {v1, v2}, LS/q;->i(LS/q;)LS/q;

    .line 240
    .line 241
    .line 242
    move-result-object v2

    .line 243
    if-nez v2, :cond_b

    .line 244
    .line 245
    goto :goto_3

    .line 246
    :cond_b
    move-object v1, v2

    .line 247
    :cond_c
    :goto_3
    invoke-virtual {p2, p3}, LG/p;->f(Ljava/lang/Object;)Z

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    iget-object v3, p0, Landroidx/compose/foundation/lazy/layout/b;->g:Lkotlin/jvm/functions/Function2;

    .line 252
    .line 253
    invoke-virtual {p2, v3}, LG/p;->f(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v4

    .line 257
    or-int/2addr v2, v4

    .line 258
    invoke-virtual {p2}, LG/p;->K()Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v4

    .line 262
    if-nez v2, :cond_d

    .line 263
    .line 264
    if-ne v4, v0, :cond_e

    .line 265
    .line 266
    :cond_d
    new-instance v4, LD/c;

    .line 267
    .line 268
    const/4 v0, 0x6

    .line 269
    invoke-direct {v4, p3, v3, v0}, LD/c;-><init>(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;I)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {p2, v4}, LG/p;->e0(Ljava/lang/Object;)V

    .line 273
    .line 274
    .line 275
    :cond_e
    check-cast v4, Lkotlin/jvm/functions/Function2;

    .line 276
    .line 277
    const/16 p3, 0x8

    .line 278
    .line 279
    invoke-static {p1, v1, v4, p2, p3}, Lo0/S;->c(Lo0/V;LS/q;Lkotlin/jvm/functions/Function2;LG/p;I)V

    .line 280
    .line 281
    .line 282
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 283
    .line 284
    return-object p1
.end method
