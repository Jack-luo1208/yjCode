function LayoutAncestorHiddenProvider(arg0) {
  let ancestorHidden;
  let hideWhenNestedAtLevel;
  let str;
  ({ hideWhenNestedAtLevel, ancestorHidden } = arg0);
  let num = hideWhenNestedAtLevel;
  const children = arg0.children;
  if (hideWhenNestedAtLevel > null) {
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
  let value = ancestorHidden === true;
  if (!value) {
    value = str === "hidden";
  }
  const jsx = closure_1_2().jsx;
  const AncestorHiddenContext = closure_1_7.AncestorHiddenContext;
  if (hideWhenNestedAtLevel >= undefined) {
    value = ancestorHidden;
  }
  return jsx(AncestorHiddenContext, { value, children });
}
