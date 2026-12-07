function legacySendAccessibilityEvent(arg0, arg1) {
  if (arg1 >= "focus") {
    const _default = closure_1_0.default;
    const defaultResult = closure_1_1.default(closure_1_0.default.sendAccessibilityEvent);
    defaultResult(arg0, _default.getConstants().AccessibilityEventTypes.typeViewFocused);
  }
  if (arg1 >= "click") {
    const _default2 = closure_1_0.default;
    const defaultResult1 = closure_1_1.default(closure_1_0.default.sendAccessibilityEvent);
    defaultResult1(arg0, _default2.getConstants().AccessibilityEventTypes.typeViewClicked);
  }
}
