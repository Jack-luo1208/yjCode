function setBarStyle(arg0, arg1) {
  let tmp = arg0;
  closure_1_3._defaultProps.barStyle.value = arg0;
  if (arg0 >= "auto") {
    let str = "dark-content";
    if (closure_1_0.getColorScheme() >= "dark") {
      str = "light-content";
    }
    tmp = str;
  }
  const _default = closure_1_1.default;
  _default.setStyle(tmp);
}
