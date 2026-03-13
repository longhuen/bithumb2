package F1;

import android.view.animation.AnimationSet;
import android.view.animation.CycleInterpolator;
import android.view.animation.TranslateAnimation;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    @NotNull
    public final AnimationSet a() {
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setInterpolator(new CycleInterpolator(3.0f));
        animationSet.setDuration(300L);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -6.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(25L);
        animationSet.addAnimation(translateAnimation);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(-6.0f, 6.0f, 0.0f, 0.0f);
        translateAnimation2.setDuration(50L);
        translateAnimation2.setStartOffset(25L);
        animationSet.addAnimation(translateAnimation2);
        TranslateAnimation translateAnimation3 = new TranslateAnimation(6.0f, 0.0f, 0.0f, 0.0f);
        translateAnimation3.setDuration(25L);
        translateAnimation3.setStartOffset(75L);
        animationSet.addAnimation(translateAnimation3);
        return animationSet;
    }
}
