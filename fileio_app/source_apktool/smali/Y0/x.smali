.class public final LY0/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/animation/ValueAnimator$AnimatorUpdateListener;


# instance fields
.field public final synthetic a:LY0/E;

.field public final synthetic b:LY0/S;

.field public final synthetic c:LY0/S;

.field public final synthetic d:I

.field public final synthetic e:Landroid/view/View;


# direct methods
.method public constructor <init>(LY0/E;LY0/S;LY0/S;ILandroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY0/x;->a:LY0/E;

    .line 5
    .line 6
    iput-object p2, p0, LY0/x;->b:LY0/S;

    .line 7
    .line 8
    iput-object p3, p0, LY0/x;->c:LY0/S;

    .line 9
    .line 10
    iput p4, p0, LY0/x;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LY0/x;->e:Landroid/view/View;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onAnimationUpdate(Landroid/animation/ValueAnimator;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Landroid/animation/ValueAnimator;->getAnimatedFraction()F

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    iget-object v3, v0, LY0/x;->a:LY0/E;

    .line 8
    .line 9
    iget-object v4, v3, LY0/E;->a:LY0/D;

    .line 10
    .line 11
    invoke-virtual {v4, v2}, LY0/D;->c(F)V

    .line 12
    .line 13
    .line 14
    iget-object v2, v3, LY0/E;->a:LY0/D;

    .line 15
    .line 16
    invoke-virtual {v2}, LY0/D;->b()F

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    sget-object v4, LY0/A;->d:Landroid/view/animation/PathInterpolator;

    .line 21
    .line 22
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 23
    .line 24
    iget-object v5, v0, LY0/x;->b:LY0/S;

    .line 25
    .line 26
    const/16 v6, 0x1e

    .line 27
    .line 28
    if-lt v4, v6, :cond_0

    .line 29
    .line 30
    new-instance v4, LY0/H;

    .line 31
    .line 32
    invoke-direct {v4, v5}, LY0/H;-><init>(LY0/S;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/16 v6, 0x1d

    .line 37
    .line 38
    if-lt v4, v6, :cond_1

    .line 39
    .line 40
    new-instance v4, LY0/G;

    .line 41
    .line 42
    invoke-direct {v4, v5}, LY0/G;-><init>(LY0/S;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    new-instance v4, LY0/F;

    .line 47
    .line 48
    invoke-direct {v4, v5}, LY0/F;-><init>(LY0/S;)V

    .line 49
    .line 50
    .line 51
    :goto_0
    const/4 v6, 0x1

    .line 52
    :goto_1
    const/16 v7, 0x100

    .line 53
    .line 54
    if-gt v6, v7, :cond_4

    .line 55
    .line 56
    iget v7, v0, LY0/x;->d:I

    .line 57
    .line 58
    and-int/2addr v7, v6

    .line 59
    iget-object v8, v5, LY0/S;->a:LY0/O;

    .line 60
    .line 61
    if-nez v7, :cond_2

    .line 62
    .line 63
    invoke-virtual {v8, v6}, LY0/O;->f(I)LT0/a;

    .line 64
    .line 65
    .line 66
    move-result-object v7

    .line 67
    invoke-virtual {v4, v6, v7}, LY0/I;->c(ILT0/a;)V

    .line 68
    .line 69
    .line 70
    move/from16 p1, v2

    .line 71
    .line 72
    move-object/from16 v16, v3

    .line 73
    .line 74
    move-object v11, v4

    .line 75
    :goto_2
    const/4 v1, 0x1

    .line 76
    goto :goto_4

    .line 77
    :cond_2
    invoke-virtual {v8, v6}, LY0/O;->f(I)LT0/a;

    .line 78
    .line 79
    .line 80
    move-result-object v7

    .line 81
    iget-object v8, v0, LY0/x;->c:LY0/S;

    .line 82
    .line 83
    iget-object v8, v8, LY0/S;->a:LY0/O;

    .line 84
    .line 85
    invoke-virtual {v8, v6}, LY0/O;->f(I)LT0/a;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    iget v9, v7, LT0/a;->a:I

    .line 90
    .line 91
    iget v10, v8, LT0/a;->a:I

    .line 92
    .line 93
    sub-int v10, v9, v10

    .line 94
    .line 95
    int-to-float v10, v10

    .line 96
    const/high16 v11, 0x3f800000    # 1.0f

    .line 97
    .line 98
    sub-float/2addr v11, v2

    .line 99
    mul-float/2addr v10, v11

    .line 100
    float-to-double v12, v10

    .line 101
    const-wide/high16 v14, 0x3fe0000000000000L    # 0.5

    .line 102
    .line 103
    add-double/2addr v12, v14

    .line 104
    double-to-int v10, v12

    .line 105
    iget v12, v8, LT0/a;->b:I

    .line 106
    .line 107
    iget v13, v7, LT0/a;->b:I

    .line 108
    .line 109
    sub-int v12, v13, v12

    .line 110
    .line 111
    int-to-float v12, v12

    .line 112
    mul-float/2addr v12, v11

    .line 113
    move/from16 p1, v2

    .line 114
    .line 115
    float-to-double v1, v12

    .line 116
    add-double/2addr v1, v14

    .line 117
    double-to-int v1, v1

    .line 118
    iget v2, v8, LT0/a;->c:I

    .line 119
    .line 120
    iget v12, v7, LT0/a;->c:I

    .line 121
    .line 122
    sub-int v2, v12, v2

    .line 123
    .line 124
    int-to-float v2, v2

    .line 125
    mul-float/2addr v2, v11

    .line 126
    move-object/from16 v16, v3

    .line 127
    .line 128
    float-to-double v2, v2

    .line 129
    add-double/2addr v2, v14

    .line 130
    double-to-int v2, v2

    .line 131
    iget v3, v8, LT0/a;->d:I

    .line 132
    .line 133
    iget v8, v7, LT0/a;->d:I

    .line 134
    .line 135
    sub-int v3, v8, v3

    .line 136
    .line 137
    int-to-float v3, v3

    .line 138
    mul-float/2addr v3, v11

    .line 139
    move-object v11, v4

    .line 140
    float-to-double v3, v3

    .line 141
    add-double/2addr v3, v14

    .line 142
    double-to-int v3, v3

    .line 143
    sub-int/2addr v9, v10

    .line 144
    const/4 v4, 0x0

    .line 145
    invoke-static {v4, v9}, Ljava/lang/Math;->max(II)I

    .line 146
    .line 147
    .line 148
    move-result v9

    .line 149
    sub-int/2addr v13, v1

    .line 150
    invoke-static {v4, v13}, Ljava/lang/Math;->max(II)I

    .line 151
    .line 152
    .line 153
    move-result v13

    .line 154
    sub-int/2addr v12, v2

    .line 155
    invoke-static {v4, v12}, Ljava/lang/Math;->max(II)I

    .line 156
    .line 157
    .line 158
    move-result v12

    .line 159
    sub-int/2addr v8, v3

    .line 160
    invoke-static {v4, v8}, Ljava/lang/Math;->max(II)I

    .line 161
    .line 162
    .line 163
    move-result v4

    .line 164
    if-ne v9, v10, :cond_3

    .line 165
    .line 166
    if-ne v13, v1, :cond_3

    .line 167
    .line 168
    if-ne v12, v2, :cond_3

    .line 169
    .line 170
    if-ne v4, v3, :cond_3

    .line 171
    .line 172
    goto :goto_3

    .line 173
    :cond_3
    invoke-static {v9, v13, v12, v4}, LT0/a;->b(IIII)LT0/a;

    .line 174
    .line 175
    .line 176
    move-result-object v7

    .line 177
    :goto_3
    invoke-virtual {v11, v6, v7}, LY0/I;->c(ILT0/a;)V

    .line 178
    .line 179
    .line 180
    goto :goto_2

    .line 181
    :goto_4
    shl-int/2addr v6, v1

    .line 182
    move/from16 v2, p1

    .line 183
    .line 184
    move-object v4, v11

    .line 185
    move-object/from16 v3, v16

    .line 186
    .line 187
    goto/16 :goto_1

    .line 188
    .line 189
    :cond_4
    move-object/from16 v16, v3

    .line 190
    .line 191
    move-object v11, v4

    .line 192
    invoke-virtual {v11}, LY0/I;->b()LY0/S;

    .line 193
    .line 194
    .line 195
    move-result-object v1

    .line 196
    invoke-static/range {v16 .. v16}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 197
    .line 198
    .line 199
    iget-object v2, v0, LY0/x;->e:Landroid/view/View;

    .line 200
    .line 201
    invoke-static {v2, v1}, LY0/A;->f(Landroid/view/View;LY0/S;)V

    .line 202
    .line 203
    .line 204
    return-void
.end method
