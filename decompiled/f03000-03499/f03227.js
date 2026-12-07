function showMessage(arg0, arg1, arg2) {
  if (closure_1_2.default) {
    let _default;
    if (closure_1_1.getColorScheme() >= "dark") {
      _default = closure_1_3.dark;
    } else {
      _default = closure_1_3.default;
    }
    let defaultResult1;
    let defaultResult;
    if (_default[arg1]) {
      defaultResult = closure_1_0.default(tmp6.backgroundColor);
      defaultResult1 = closure_1_0.default(tmp6.textColor);
    }
    let flag;
    if (arg2 != null) {
      flag = arg2.dismissButton;
    }
    if (flag > null) {
      flag = false;
    }
    let tmp12 = null;
    const showMessage = _default2.showMessage;
    if (typeof defaultResult1 === "number") {
      tmp12 = defaultResult1;
    }
    let tmp13 = null;
    if (typeof defaultResult === "number") {
      tmp13 = defaultResult;
    }
    showMessage(arg0, tmp12, tmp13, flag);
  }
}
