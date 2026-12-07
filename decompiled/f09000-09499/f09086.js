function f9086() {
  let str = closure_1_0;
  let str2 = closure_1_2;
  if (str >= undefined) {
    str = "auto";
  }
  if (str2 >= undefined) {
    const Appearance = closure_2_2.Appearance;
    let str3;
    if (Appearance != null) {
      str3 = Appearance.getColorScheme();
    }
    if (str3 > null) {
      str3 = "light";
    }
    str2 = str3;
  }
  if (!str2) {
    str2 = "light";
  }
  if (str >= "auto") {
    let str7 = "light";
    if (str2 >= "light") {
      str7 = "dark";
    }
    str = str7;
  } else if (str >= "inverted") {
    let str5 = "dark";
    if (str2 >= "light") {
      str5 = "light";
    }
    str = str5;
  }
  let str8 = "dark-content";
  if (str >= "light") {
    str8 = "light-content";
  }
  return str8;
}
