package androidx.databinding.adapters;

import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.method.DialerKeyListener;
import android.text.method.DigitsKeyListener;
import android.text.method.KeyListener;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TextKeyListener;
import android.util.Log;
import android.widget.TextView;
import androidx.annotation.b0;
import androidx.databinding.InterfaceC1872d;
import androidx.databinding.InterfaceC1875g;
import androidx.databinding.InterfaceC1876h;
import androidx.databinding.library.baseAdapters.b;

/* JADX INFO: loaded from: classes.dex */
@b0({b0.a.LIBRARY})
@InterfaceC1876h({@InterfaceC1875g(attribute = "android:autoLink", method = "setAutoLinkMask", type = TextView.class), @InterfaceC1875g(attribute = "android:drawablePadding", method = "setCompoundDrawablePadding", type = TextView.class), @InterfaceC1875g(attribute = "android:editorExtras", method = "setInputExtras", type = TextView.class), @InterfaceC1875g(attribute = "android:inputType", method = "setRawInputType", type = TextView.class), @InterfaceC1875g(attribute = "android:scrollHorizontally", method = "setHorizontallyScrolling", type = TextView.class), @InterfaceC1875g(attribute = "android:textAllCaps", method = "setAllCaps", type = TextView.class), @InterfaceC1875g(attribute = "android:textColorHighlight", method = "setHighlightColor", type = TextView.class), @InterfaceC1875g(attribute = "android:textColorHint", method = "setHintTextColor", type = TextView.class), @InterfaceC1875g(attribute = "android:textColorLink", method = "setLinkTextColor", type = TextView.class), @InterfaceC1875g(attribute = "android:onEditorAction", method = "setOnEditorActionListener", type = TextView.class)})
public class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f19985a = "TextViewBindingAdapters";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f19986b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f19987c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f19988d = 5;

    class a implements TextWatcher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f19989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f19990b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.databinding.o f19991c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ b f19992d;

        a(c cVar, d dVar, androidx.databinding.o oVar, b bVar) {
            this.f19989a = cVar;
            this.f19990b = dVar;
            this.f19991c = oVar;
            this.f19992d = bVar;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            b bVar = this.f19992d;
            if (bVar != null) {
                bVar.afterTextChanged(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
            c cVar = this.f19989a;
            if (cVar != null) {
                cVar.beforeTextChanged(charSequence, i7, i8, i9);
            }
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i7, int i8, int i9) {
            d dVar = this.f19990b;
            if (dVar != null) {
                dVar.onTextChanged(charSequence, i7, i8, i9);
            }
            androidx.databinding.o oVar = this.f19991c;
            if (oVar != null) {
                oVar.a();
            }
        }
    }

    public interface b {
        void afterTextChanged(Editable editable);
    }

    public interface c {
        void beforeTextChanged(CharSequence charSequence, int i7, int i8, int i9);
    }

    public interface d {
        void onTextChanged(CharSequence charSequence, int i7, int i8, int i9);
    }

    @InterfaceC1872d({"android:text"})
    public static void A(TextView textView, CharSequence charSequence) {
        CharSequence text = textView.getText();
        if (charSequence != text) {
            if (charSequence == null && text.length() == 0) {
                return;
            }
            if (charSequence instanceof Spanned) {
                if (charSequence.equals(text)) {
                    return;
                }
            } else if (!b(charSequence, text)) {
                return;
            }
            textView.setText(charSequence);
        }
    }

    @InterfaceC1872d({"android:textSize"})
    public static void B(TextView textView, float f7) {
        textView.setTextSize(0, f7);
    }

    @InterfaceC1872d(requireAll = false, value = {"android:beforeTextChanged", "android:onTextChanged", "android:afterTextChanged", "android:textAttrChanged"})
    public static void C(TextView textView, c cVar, d dVar, b bVar, androidx.databinding.o oVar) {
        a aVar = (cVar == null && bVar == null && dVar == null && oVar == null) ? null : new a(cVar, dVar, oVar, bVar);
        TextWatcher textWatcher = (TextWatcher) r.b(textView, aVar, b.a.f20220c);
        if (textWatcher != null) {
            textView.removeTextChangedListener(textWatcher);
        }
        if (aVar != null) {
            textView.addTextChangedListener(aVar);
        }
    }

    @androidx.databinding.n(attribute = "android:text", event = "android:textAttrChanged")
    public static String a(TextView textView) {
        return textView.getText().toString();
    }

    private static boolean b(CharSequence charSequence, CharSequence charSequence2) {
        if ((charSequence == null) != (charSequence2 == null)) {
            return true;
        }
        if (charSequence == null) {
            return false;
        }
        int length = charSequence.length();
        if (length != charSequence2.length()) {
            return true;
        }
        for (int i7 = 0; i7 < length; i7++) {
            if (charSequence.charAt(i7) != charSequence2.charAt(i7)) {
                return true;
            }
        }
        return false;
    }

    @InterfaceC1872d({"android:autoText"})
    public static void c(TextView textView, boolean z7) {
        KeyListener keyListener = textView.getKeyListener();
        TextKeyListener.Capitalize capitalize = TextKeyListener.Capitalize.NONE;
        int inputType = keyListener != null ? keyListener.getInputType() : 0;
        if ((inputType & 4096) != 0) {
            capitalize = TextKeyListener.Capitalize.CHARACTERS;
        } else if ((inputType & 8192) != 0) {
            capitalize = TextKeyListener.Capitalize.WORDS;
        } else if ((inputType & 16384) != 0) {
            capitalize = TextKeyListener.Capitalize.SENTENCES;
        }
        textView.setKeyListener(TextKeyListener.getInstance(z7, capitalize));
    }

    @InterfaceC1872d({"android:bufferType"})
    public static void d(TextView textView, TextView.BufferType bufferType) {
        textView.setText(textView.getText(), bufferType);
    }

    @InterfaceC1872d({"android:capitalize"})
    public static void e(TextView textView, TextKeyListener.Capitalize capitalize) {
        textView.setKeyListener(TextKeyListener.getInstance((textView.getKeyListener().getInputType() & 32768) != 0, capitalize));
    }

    @InterfaceC1872d({"android:digits"})
    public static void f(TextView textView, CharSequence charSequence) {
        if (charSequence != null) {
            textView.setKeyListener(DigitsKeyListener.getInstance(charSequence.toString()));
        } else if (textView.getKeyListener() instanceof DigitsKeyListener) {
            textView.setKeyListener(null);
        }
    }

    @InterfaceC1872d({"android:drawableBottom"})
    public static void g(TextView textView, Drawable drawable) {
        p(drawable);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        textView.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], drawable);
    }

    @InterfaceC1872d({"android:drawableEnd"})
    public static void h(TextView textView, Drawable drawable) {
        p(drawable);
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        textView.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[1], drawable, compoundDrawablesRelative[3]);
    }

    @InterfaceC1872d({"android:drawableLeft"})
    public static void i(TextView textView, Drawable drawable) {
        p(drawable);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        textView.setCompoundDrawables(drawable, compoundDrawables[1], compoundDrawables[2], compoundDrawables[3]);
    }

    @InterfaceC1872d({"android:drawableRight"})
    public static void j(TextView textView, Drawable drawable) {
        p(drawable);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        textView.setCompoundDrawables(compoundDrawables[0], compoundDrawables[1], drawable, compoundDrawables[3]);
    }

    @InterfaceC1872d({"android:drawableStart"})
    public static void k(TextView textView, Drawable drawable) {
        p(drawable);
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        textView.setCompoundDrawablesRelative(drawable, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
    }

    @InterfaceC1872d({"android:drawableTop"})
    public static void l(TextView textView, Drawable drawable) {
        p(drawable);
        Drawable[] compoundDrawables = textView.getCompoundDrawables();
        textView.setCompoundDrawables(compoundDrawables[0], drawable, compoundDrawables[2], compoundDrawables[3]);
    }

    @InterfaceC1872d({"android:imeActionId"})
    public static void m(TextView textView, int i7) {
        textView.setImeActionLabel(textView.getImeActionLabel(), i7);
    }

    @InterfaceC1872d({"android:imeActionLabel"})
    public static void n(TextView textView, CharSequence charSequence) {
        textView.setImeActionLabel(charSequence, textView.getImeActionId());
    }

    @InterfaceC1872d({"android:inputMethod"})
    public static void o(TextView textView, CharSequence charSequence) {
        try {
            textView.setKeyListener((KeyListener) Class.forName(charSequence.toString()).newInstance());
        } catch (ClassNotFoundException e7) {
            Log.e(f19985a, "Could not create input method: " + ((Object) charSequence), e7);
        } catch (IllegalAccessException e8) {
            Log.e(f19985a, "Could not create input method: " + ((Object) charSequence), e8);
        } catch (InstantiationException e9) {
            Log.e(f19985a, "Could not create input method: " + ((Object) charSequence), e9);
        }
    }

    private static void p(Drawable drawable) {
        if (drawable != null) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
    }

    @InterfaceC1872d({"android:lineSpacingExtra"})
    public static void q(TextView textView, float f7) {
        textView.setLineSpacing(f7, textView.getLineSpacingMultiplier());
    }

    @InterfaceC1872d({"android:lineSpacingMultiplier"})
    public static void r(TextView textView, float f7) {
        textView.setLineSpacing(textView.getLineSpacingExtra(), f7);
    }

    @InterfaceC1872d({"android:maxLength"})
    public static void s(TextView textView, int i7) {
        InputFilter[] filters = textView.getFilters();
        if (filters != null) {
            int i8 = 0;
            while (true) {
                if (i8 >= filters.length) {
                    int length = filters.length;
                    InputFilter[] inputFilterArr = new InputFilter[length + 1];
                    System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
                    inputFilterArr[length] = new InputFilter.LengthFilter(i7);
                    filters = inputFilterArr;
                    break;
                }
                InputFilter inputFilter = filters[i8];
                if (!(inputFilter instanceof InputFilter.LengthFilter)) {
                    i8++;
                } else if (((InputFilter.LengthFilter) inputFilter).getMax() != i7) {
                    filters[i8] = new InputFilter.LengthFilter(i7);
                }
            }
        } else {
            filters = new InputFilter[]{new InputFilter.LengthFilter(i7)};
        }
        textView.setFilters(filters);
    }

    @InterfaceC1872d({"android:numeric"})
    public static void t(TextView textView, int i7) {
        textView.setKeyListener(DigitsKeyListener.getInstance((i7 & 3) != 0, (i7 & 5) != 0));
    }

    @InterfaceC1872d({"android:password"})
    public static void u(TextView textView, boolean z7) {
        if (z7) {
            textView.setTransformationMethod(PasswordTransformationMethod.getInstance());
        } else if (textView.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textView.setTransformationMethod(null);
        }
    }

    @InterfaceC1872d({"android:phoneNumber"})
    public static void v(TextView textView, boolean z7) {
        if (z7) {
            textView.setKeyListener(DialerKeyListener.getInstance());
        } else if (textView.getKeyListener() instanceof DialerKeyListener) {
            textView.setKeyListener(null);
        }
    }

    @InterfaceC1872d({"android:shadowColor"})
    public static void w(TextView textView, int i7) {
        textView.setShadowLayer(textView.getShadowRadius(), textView.getShadowDx(), textView.getShadowDy(), i7);
    }

    @InterfaceC1872d({"android:shadowDx"})
    public static void x(TextView textView, float f7) {
        int shadowColor = textView.getShadowColor();
        textView.setShadowLayer(textView.getShadowRadius(), f7, textView.getShadowDy(), shadowColor);
    }

    @InterfaceC1872d({"android:shadowDy"})
    public static void y(TextView textView, float f7) {
        int shadowColor = textView.getShadowColor();
        textView.setShadowLayer(textView.getShadowRadius(), textView.getShadowDx(), f7, shadowColor);
    }

    @InterfaceC1872d({"android:shadowRadius"})
    public static void z(TextView textView, float f7) {
        textView.setShadowLayer(f7, textView.getShadowDx(), textView.getShadowDy(), textView.getShadowColor());
    }
}
