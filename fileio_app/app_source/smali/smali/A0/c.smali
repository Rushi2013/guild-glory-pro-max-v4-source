.class public final LA0/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LA0/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LA0/c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LA0/c;->a:LA0/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LA0/H;Landroid/graphics/RectF;ILkotlin/jvm/functions/Function2;)[I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA0/H;",
            "Landroid/graphics/RectF;",
            "I",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroid/graphics/RectF;",
            "-",
            "Landroid/graphics/RectF;",
            "Ljava/lang/Boolean;",
            ">;)[I"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p3, v0, :cond_0

    .line 3
    .line 4
    sget-object p3, LB0/b;->a:LB0/b;

    .line 5
    .line 6
    new-instance v0, Ly/s;

    .line 7
    .line 8
    iget-object v1, p1, LA0/H;->f:Landroid/text/Layout;

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {p1}, LA0/H;->j()LB0/f;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x1

    .line 19
    invoke-direct {v0, v1, v3, v2}, Ly/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p3, v0}, LB0/b;->a(LB0/e;)Landroid/text/SegmentFinder;

    .line 23
    .line 24
    .line 25
    move-result-object p3

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-static {}, LA0/a;->m()V

    .line 28
    .line 29
    .line 30
    iget-object p3, p1, LA0/H;->f:Landroid/text/Layout;

    .line 31
    .line 32
    invoke-virtual {p3}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    .line 33
    .line 34
    .line 35
    move-result-object p3

    .line 36
    iget-object v0, p1, LA0/H;->a:Landroid/text/TextPaint;

    .line 37
    .line 38
    invoke-static {p3, v0}, LA0/a;->e(Ljava/lang/CharSequence;Landroid/text/TextPaint;)Landroid/text/GraphemeClusterSegmentFinder;

    .line 39
    .line 40
    .line 41
    move-result-object p3

    .line 42
    invoke-static {p3}, LA0/a;->f(Ljava/lang/Object;)Landroid/text/SegmentFinder;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    :goto_0
    iget-object p1, p1, LA0/H;->f:Landroid/text/Layout;

    .line 47
    .line 48
    new-instance v0, LA0/b;

    .line 49
    .line 50
    invoke-direct {v0, p4}, LA0/b;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 51
    .line 52
    .line 53
    invoke-static {p1, p2, p3, v0}, LA0/a;->r(Landroid/text/Layout;Landroid/graphics/RectF;Landroid/text/SegmentFinder;LA0/b;)[I

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    return-object p1
.end method
