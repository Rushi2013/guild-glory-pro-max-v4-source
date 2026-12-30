.class public Lb/s;
.super LY/f;
.source "SourceFile"


# virtual methods
.method public B(Lb/I;Lb/I;Landroid/view/Window;Landroid/view/View;ZZ)V
    .locals 1

    .line 1
    const-string v0, "statusBarStyle"

    .line 2
    .line 3
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "navigationBarStyle"

    .line 7
    .line 8
    invoke-static {p2, p1}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, "window"

    .line 12
    .line 13
    invoke-static {p3, p1}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p1, "view"

    .line 17
    .line 18
    invoke-static {p4, p1}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    invoke-static {p3, p1}, LY/h;->G(Landroid/view/Window;Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p3, p1}, Landroid/view/Window;->setStatusBarColor(I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p3, p1}, Landroid/view/Window;->setNavigationBarColor(I)V

    .line 29
    .line 30
    .line 31
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 32
    .line 33
    const/16 p2, 0x1e

    .line 34
    .line 35
    if-lt p1, p2, :cond_0

    .line 36
    .line 37
    new-instance p1, LY0/m;

    .line 38
    .line 39
    const/16 v0, 0xd

    .line 40
    .line 41
    invoke-direct {p1, v0, p4}, LA/Z;-><init>(ILjava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    iput-object p4, p1, LY0/m;->f:Landroid/view/View;

    .line 45
    .line 46
    :cond_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 47
    .line 48
    const/16 p4, 0x23

    .line 49
    .line 50
    if-lt p1, p4, :cond_1

    .line 51
    .line 52
    new-instance p1, LY0/W;

    .line 53
    .line 54
    invoke-direct {p1, p3}, LY0/V;-><init>(Landroid/view/Window;)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    if-lt p1, p2, :cond_2

    .line 59
    .line 60
    new-instance p1, LY0/V;

    .line 61
    .line 62
    invoke-direct {p1, p3}, LY0/V;-><init>(Landroid/view/Window;)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    const/16 p2, 0x1a

    .line 67
    .line 68
    if-lt p1, p2, :cond_3

    .line 69
    .line 70
    new-instance p1, LY0/U;

    .line 71
    .line 72
    invoke-direct {p1, p3}, LY0/T;-><init>(Landroid/view/Window;)V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_3
    new-instance p1, LY0/T;

    .line 77
    .line 78
    invoke-direct {p1, p3}, LY0/T;-><init>(Landroid/view/Window;)V

    .line 79
    .line 80
    .line 81
    :goto_0
    xor-int/lit8 p2, p5, 0x1

    .line 82
    .line 83
    invoke-virtual {p1, p2}, LY/f;->z(Z)V

    .line 84
    .line 85
    .line 86
    xor-int/lit8 p2, p6, 0x1

    .line 87
    .line 88
    invoke-virtual {p1, p2}, LY/f;->y(Z)V

    .line 89
    .line 90
    .line 91
    return-void
.end method
