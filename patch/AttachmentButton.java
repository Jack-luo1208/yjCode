package ai.workbuddy.mobile.attachment;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

public final class AttachmentButton extends ImageButton implements
        ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnPreDrawListener {
    private static final String TAG = "workbuddy.chat.attachment-button";
    private static final String ZH_HINT = "\u8f93\u5165\u6d88\u606f\u2026";
    private static final String EN_HINT = "Message\u2026";
    private static final int PICK_FILE = 0x7751;

    private final Activity host;
    private final FrameLayout decor;
    private final int touchSize;
    private final Rect visible = new Rect();
    private final int[] inputPosition = new int[2];
    private final int[] decorPosition = new int[2];
    private ViewTreeObserver observer;
    private EditText composer;
    private Drawable spacer;
    private int iconColor;
    private boolean chinese;
    private boolean pickerOpen;

    public static void attach(Activity activity) {
        View window = activity.getWindow().getDecorView();
        if (!(window instanceof FrameLayout) || window.findViewWithTag(TAG) != null) {
            return;
        }
        FrameLayout root = (FrameLayout) window;
        AttachmentButton button = new AttachmentButton(activity, root);
        root.addView(button, new FrameLayout.LayoutParams(button.touchSize, button.touchSize,
                Gravity.TOP | Gravity.LEFT));
    }

    public static void onPickerResult(Activity activity, int request, int result, Intent data) {
        if (request != PICK_FILE) {
            return;
        }
        AttachmentButton button = activity.getWindow().getDecorView().findViewWithTag(TAG);
        if (button == null || !button.pickerOpen) {
            return;
        }
        button.pickerOpen = false;
        if (result == Activity.RESULT_OK && data != null && data.getData() != null
                && "content".equals(data.getData().getScheme())) {
            button.notice("\u5df2\u9009\u62e9\u6587\u4ef6\uff0c\u5c1a\u672a\u4e0a\u4f20", "File selected. Not uploaded.");
        }
    }

    private AttachmentButton(Activity activity, FrameLayout root) {
        super(activity);
        host = activity;
        decor = root;
        touchSize = dp(48);
        setTag(TAG);
        setVisibility(INVISIBLE);
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_YES);
        setFocusable(true);
        setPadding(0, 0, 0, 0);
        setScaleType(ImageView.ScaleType.CENTER);
        setOnClickListener(view -> openPicker());
    }

    @Override protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        observer = decor.getViewTreeObserver();
        observer.addOnGlobalLayoutListener(this);
        observer.addOnPreDrawListener(this);
    }

    @Override protected void onDetachedFromWindow() {
        if (observer != null && observer.isAlive()) {
            observer.removeOnGlobalLayoutListener(this);
            observer.removeOnPreDrawListener(this);
        }
        observer = null;
        clearSpacer();
        composer = null;
        super.onDetachedFromWindow();
    }

    @Override public void onGlobalLayout() {
        EditText next = findComposer(host.findViewById(android.R.id.content));
        if (composer != next) {
            clearSpacer();
            composer = next;
        }
        if (composer != null) {
            updateAppearance();
            updateSpacer();
        }
        placeButton();
    }

    @Override public boolean onPreDraw() {
        placeButton();
        return true;
    }

    private EditText findComposer(View view) {
        if (view == null || view.getVisibility() != VISIBLE || view.getAlpha() <= 0.01f) {
            return null;
        }
        if (view instanceof EditText) {
            EditText input = (EditText) view;
            CharSequence hint = input.getHint();
            if (input.isEnabled() && input.getWidth() >= touchSize + dp(48)
                    && (ZH_HINT.contentEquals(hint == null ? "" : hint)
                    || EN_HINT.contentEquals(hint == null ? "" : hint))
                    && input.getGlobalVisibleRect(visible) && visible.height() >= dp(32)) {
                return input;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup group = (ViewGroup) view;
            for (int i = group.getChildCount() - 1; i >= 0; i--) {
                EditText found = findComposer(group.getChildAt(i));
                if (found != null) {
                    return found;
                }
            }
        }
        return null;
    }

    private void updateAppearance() {
        boolean useChinese = ZH_HINT.contentEquals(composer.getHint());
        if (getContentDescription() == null || chinese != useChinese) {
            chinese = useChinese;
            String label = chinese ? "\u6dfb\u52a0\u9644\u4ef6" : "Add attachment";
            setContentDescription(label);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                setTooltipText(label);
            }
        }
        int color = composer.getCurrentTextColor();
        if (getDrawable() == null || iconColor != color) {
            iconColor = color;
            setImageDrawable(new Paperclip(color, dp(22)));
            GradientDrawable mask = new GradientDrawable();
            mask.setShape(GradientDrawable.OVAL);
            mask.setColor(0xFFFFFFFF);
            setBackground(new RippleDrawable(ColorStateList.valueOf(0x24000000 | (color & 0xFFFFFF)),
                    null, mask));
        }
    }

    private void updateSpacer() {
        Drawable[] drawables = composer.getCompoundDrawablesRelative();
        if (drawables[0] != null && drawables[0] != spacer) {
            spacer = null;
            return;
        }
        // Reserve room inside the native input without changing React's measured row.
        int width = Math.max(1, touchSize + dp(2) - composer.getPaddingStart()
                - composer.getCompoundDrawablePadding());
        if (spacer == null) {
            spacer = new ColorDrawable(0x00000000);
        }
        if (drawables[0] != spacer || spacer.getBounds().width() != width) {
            spacer.setBounds(0, 0, width, 1);
            composer.setCompoundDrawablesRelative(spacer, drawables[1], drawables[2], drawables[3]);
        }
    }

    private void clearSpacer() {
        if (composer != null && spacer != null) {
            Drawable[] drawables = composer.getCompoundDrawablesRelative();
            if (drawables[0] == spacer) {
                composer.setCompoundDrawablesRelative(null, drawables[1], drawables[2], drawables[3]);
            }
        }
        spacer = null;
    }

    private void placeButton() {
        if (composer == null || spacer == null || !composer.isShown() || !composer.isEnabled()
                || !composer.getGlobalVisibleRect(visible) || visible.height() < dp(32)
                || visible.width() < touchSize + dp(48)) {
            setVisibility(INVISIBLE);
            return;
        }
        composer.getLocationInWindow(inputPosition);
        decor.getLocationInWindow(decorPosition);
        int leadingOffset = composer.getLayoutDirection() == LAYOUT_DIRECTION_RTL
                ? composer.getWidth() - touchSize : 0;
        int height = composer.getHeight();
        int verticalOffset = height >= touchSize ? height - touchSize : (height - touchSize) / 2;
        setTranslationX(inputPosition[0] - decorPosition[0] - decor.getPaddingLeft() + leadingOffset);
        setTranslationY(inputPosition[1] - decorPosition[1] - decor.getPaddingTop() + verticalOffset);
        setVisibility(VISIBLE);
    }

    private void openPicker() {
        if (pickerOpen || composer == null || getVisibility() != VISIBLE) {
            return;
        }
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        intent.setType("*/*");
        intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        try {
            pickerOpen = true;
            host.startActivityForResult(intent, PICK_FILE);
        } catch (ActivityNotFoundException | SecurityException error) {
            pickerOpen = false;
            notice("\u65e0\u6cd5\u6253\u5f00\u7cfb\u7edf\u6587\u4ef6\u9009\u62e9\u5668", "Could not open the system file picker.");
        }
    }

    private void notice(String zh, String en) {
        Toast.makeText(host, chinese ? zh : en, Toast.LENGTH_SHORT).show();
    }

    private int dp(int size) {
        return Math.round(size * getResources().getDisplayMetrics().density);
    }

    private static final class Paperclip extends Drawable {
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path path = new Path();
        private final int size;

        Paperclip(int color, int size) {
            this.size = size;
            paint.setColor(color);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(1.9f);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
            path.moveTo(20.5f, 11.2f);
            path.lineTo(11.9f, 19.8f);
            path.cubicTo(9.8f, 21.9f, 6.5f, 21.9f, 4.4f, 19.8f);
            path.cubicTo(2.3f, 17.7f, 2.3f, 14.4f, 4.4f, 12.3f);
            path.lineTo(13.8f, 2.9f);
            path.cubicTo(15.2f, 1.5f, 17.4f, 1.5f, 18.8f, 2.9f);
            path.cubicTo(20.2f, 4.3f, 20.2f, 6.5f, 18.8f, 7.9f);
            path.lineTo(9.7f, 17.0f);
            path.cubicTo(9.0f, 17.7f, 7.8f, 17.7f, 7.1f, 17.0f);
            path.cubicTo(6.4f, 16.3f, 6.4f, 15.1f, 7.1f, 14.4f);
            path.lineTo(15.7f, 5.8f);
        }

        @Override public void draw(Canvas canvas) {
            Rect bounds = getBounds();
            canvas.save();
            canvas.translate(bounds.left, bounds.top);
            canvas.scale(bounds.width() / 24f, bounds.height() / 24f);
            canvas.drawPath(path, paint);
            canvas.restore();
        }

        @Override public int getIntrinsicWidth() { return size; }
        @Override public int getIntrinsicHeight() { return size; }
        @Override public void setAlpha(int alpha) { paint.setAlpha(alpha); invalidateSelf(); }
        @Override public void setColorFilter(ColorFilter filter) { paint.setColorFilter(filter); invalidateSelf(); }
        @Override public int getOpacity() { return PixelFormat.TRANSLUCENT; }
    }
}
