function f7987(arg0, arg1) {
  const obj = { RootComponent: null, initialProps: null, rootTag: null, WrapperComponent: null, rootViewStyle: null, isLogBox: null, debugName: null, displayMode: null };
  const _default = closure_2_0(closure_2_1[4]).default;
  obj.RootComponent = closure_2_10(closure_1_1, closure_2_2.default);
  ({ initialProps: obj.initialProps, rootTag: obj.rootTag } = arg0);
  let tmpResult = closure_2_11;
  if (tmpResult) {
    tmpResult = tmp(arg0, closure_1_0);
  }
  obj.WrapperComponent = tmpResult;
  obj.rootViewStyle = closure_2_12 && closure_2_12(arg0);
  obj.isLogBox = closure_1_0 === "LogBox";
  obj.debugName = closure_1_0;
  obj.displayMode = arg1;
  const tmp4 = closure_2_12 && closure_2_12(arg0);
  _default(obj);
}
