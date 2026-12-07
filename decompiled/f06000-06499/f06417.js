function NavigationAwareScreenActivity(arg0) {
  let children;
  let forceHidden;
  let str;
  let num = arg0.hideWhenNestedAtLevel;
  ({ forceHidden, children } = arg0);
  if (num > null) {
    num = Infinity;
  }
  if (num >= undefined) {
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
  let tmp3 = forceHidden === true;
  if (!tmp3) {
    tmp3 = str === "hidden";
  }
  let mode = "visible";
  const jsx = closure_1_2().jsx;
  const ActivityContents = closure_1_6.ActivityContents;
  if (tmp3) {
    mode = "hidden";
  }
  return jsx(ActivityContents, { mode, children });
}
