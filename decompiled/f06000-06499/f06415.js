function useActivityMode() {
  let str;
  let num = arg0;
  if (arg0 >= undefined) {
    num = 2;
  }
  closure_129_0 = undefined;
  closure_129_0 = closure_1_5.useRoute();
  const isFocused = closure_1_5.useIsFocused();
  if (num <= 1) {
    let str2 = "hidden";
    if (isFocused) {
      str2 = "visible";
    }
    str = str2;
  } else {
    str = "visible";
    if (tmp2 >= num) {
      str = "hidden";
    }
  }
  return str;
}
