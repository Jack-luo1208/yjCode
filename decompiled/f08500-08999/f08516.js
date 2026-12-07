function f8516() {
  let viewConfig;
  if (expo != null) {
    viewConfig = expo.getViewConfig(closure_1_0, closure_1_1);
  }
  if (viewConfig) {
    const obj1 = { uiViewClassName: null, directEventTypes: null, validAttributes: null };
    obj1.uiViewClassName = closure_1_2;
    obj1.directEventTypes = viewConfig.directEventTypes;
    obj1.validAttributes = closure_2_7(viewConfig.validAttributes);
    return obj1;
  } else {
    let str = closure_1_1;
    const _console = console;
    if (closure_1_1 > null) {
      str = "default view";
    }
    warn("Unable to get the view config for %s from module %s", str, closure_1_0);
    const obj = { uiViewClassName: null };
    obj.uiViewClassName = closure_1_2;
    return obj;
  }
}
