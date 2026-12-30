.class public final LY0/S;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:LY0/S;


# instance fields
.field public final a:LY0/O;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget-object v0, LY0/N;->q:LY0/S;

    .line 8
    .line 9
    sput-object v0, LY0/S;->b:LY0/S;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v0, LY0/O;->b:LY0/S;

    .line 13
    .line 14
    sput-object v0, LY0/S;->b:LY0/S;

    .line 15
    .line 16
    :goto_0
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    new-instance v0, LY0/O;

    invoke-direct {v0, p0}, LY0/O;-><init>(LY0/S;)V

    iput-object v0, p0, LY0/S;->a:LY0/O;

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsets;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    .line 3
    new-instance v0, LY0/N;

    invoke-direct {v0, p0, p1}, LY0/N;-><init>(LY0/S;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LY0/S;->a:LY0/O;

    goto :goto_0

    :cond_0
    const/16 v1, 0x1d

    if-lt v0, v1, :cond_1

    .line 4
    new-instance v0, LY0/M;

    invoke-direct {v0, p0, p1}, LY0/M;-><init>(LY0/S;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LY0/S;->a:LY0/O;

    goto :goto_0

    :cond_1
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_2

    .line 5
    new-instance v0, LY0/L;

    invoke-direct {v0, p0, p1}, LY0/L;-><init>(LY0/S;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LY0/S;->a:LY0/O;

    goto :goto_0

    .line 6
    :cond_2
    new-instance v0, LY0/K;

    invoke-direct {v0, p0, p1}, LY0/K;-><init>(LY0/S;Landroid/view/WindowInsets;)V

    iput-object v0, p0, LY0/S;->a:LY0/O;

    :goto_0
    return-void
.end method

.method public static b(Landroid/view/View;Landroid/view/WindowInsets;)LY0/S;
    .locals 2

    .line 1
    new-instance v0, LY0/S;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-direct {v0, p1}, LY0/S;-><init>(Landroid/view/WindowInsets;)V

    .line 7
    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    sget p1, LY0/u;->a:I

    .line 18
    .line 19
    invoke-static {p0}, LY0/q;->a(Landroid/view/View;)LY0/S;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iget-object v1, v0, LY0/S;->a:LY0/O;

    .line 24
    .line 25
    invoke-virtual {v1, p1}, LY0/O;->q(LY0/S;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-virtual {v1, p0}, LY0/O;->d(Landroid/view/View;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-object v0
.end method


# virtual methods
.method public final a()Landroid/view/WindowInsets;
    .locals 2

    .line 1
    iget-object v0, p0, LY0/S;->a:LY0/O;

    .line 2
    .line 3
    instance-of v1, v0, LY0/J;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    check-cast v0, LY0/J;

    .line 8
    .line 9
    iget-object v0, v0, LY0/J;->c:Landroid/view/WindowInsets;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, LY0/S;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    return p1

    .line 11
    :cond_1
    check-cast p1, LY0/S;

    .line 12
    .line 13
    iget-object p1, p1, LY0/S;->a:LY0/O;

    .line 14
    .line 15
    iget-object v0, p0, LY0/S;->a:LY0/O;

    .line 16
    .line 17
    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    return p1
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LY0/S;->a:LY0/O;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, LY0/O;->hashCode()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    :goto_0
    return v0
.end method
