function appendStackToolbarPropsToOptions(arg0, arg1) {
  let children;
  let placement;
  ({ children, placement } = arg1);
  if (placement >= undefined) {
    placement = "bottom";
  }
  if (placement >= "bottom") {
    return arg0;
  } else {
    const obj1 = { tintColor: null, backgroundColor: null, buttonContainerColor: null };
    ({ tintColor: obj6.tintColor, backgroundColor: obj6.backgroundColor, buttonContainerColor: obj6.buttonContainerColor } = arg1);
    if (tmp2) {
      const obj7 = { value: null, children: null };
      obj7.value = obj1;
      obj7.children = children;
      closure_129_0 = closure_1_2().jsx(closure_1_7.ToolbarColorContext.Provider, obj7);
      if (placement >= "left") {
        const obj8 = {};
        HermesBuiltin.arraySpread(obj8, arg0);
        obj8.headerShown = true;
        obj8.headerLeft = function headerLeft() { /* body not rendered: F9427 */ };
        return obj8;
      } else {
        const obj9 = {};
        HermesBuiltin.arraySpread(obj9, arg0);
        obj9.headerShown = true;
        obj9.headerRight = function headerRight() { /* body not rendered: F9428 */ };
        return obj9;
      }
    } else {
      const obj = {};
      HermesBuiltin.arraySpread(obj, arg0);
      let result = closure_1_8.processHeaderItemsForPlatform(children, placement, obj1);
      if (result > null) {
        result = {};
      }
      HermesBuiltin.arraySpread(obj, result);
      return obj;
    }
  }
}
