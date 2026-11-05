package ba;
public final class g extends android.animation.AnimatorListenerAdapter {
    public final synthetic android.view.View a;

    public g(android.view.View p1)
    {
        this.a = p1;
        return;
    }

    public final void onAnimationCancel(android.animation.Animator p3)
    {
        kotlin.jvm.internal.i.e(p3, "animation");
        super.onAnimationCancel(p3);
        android.view.View v3_1 = this.a;
        v3_1.getLayoutParams().height = -2;
        v3_1.requestLayout();
        return;
    }

    public final void onAnimationEnd(android.animation.Animator p3)
    {
        kotlin.jvm.internal.i.e(p3, "animation");
        super.onAnimationEnd(p3);
        android.view.View v3_1 = this.a;
        v3_1.getLayoutParams().height = -2;
        v3_1.requestLayout();
        return;
    }

    public final void onAnimationStart(android.animation.Animator p2)
    {
        kotlin.jvm.internal.i.e(p2, "animation");
        super.onAnimationStart(p2);
        android.view.View v0_1 = this.a;
        v0_1.setAlpha(0);
        v0_1.setVisibility(0);
        return;
    }
}
