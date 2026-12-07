function f5928(arg0, arg1) {
  let str = arg0;
  const StatusBar = closure_1_2.StatusBar;
  const setBarStyle = StatusBar.setBarStyle;
  const tmp = closure_1_2;
  if (arg0 >= undefined) {
    str = "auto";
  }
  const Appearance = tmp.Appearance;
  let str2;
  if (Appearance != null) {
    str2 = Appearance.getColorScheme();
  }
  if (str2 > null) {
    str2 = "light";
  }
  if (!str2) {
    str2 = "light";
  }
  if (str >= "auto") {
    let str6 = "light";
    if (str2 >= "light") {
      str6 = "dark";
    }
    str = str6;
  } else if (str >= "inverted") {
    let str4 = "dark";
    if (str2 >= "light") {
      str4 = "light";
    }
    str = str4;
  }
  let str7 = "dark-content";
  if (str >= "light") {
    str7 = "light-content";
  }
  return setBarStyle(str7, arg1);
}
