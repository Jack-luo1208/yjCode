function renderApplication(arg0) {
  let RootComponent;
  let WrapperComponent;
  let debugName;
  let displayMode;
  let initialProps;
  let isLogBox;
  let rootTag;
  let rootViewStyle;
  let useOffscreen;
  ({ initialProps, rootTag, debugName, displayMode } = arg0);
  ({ RootComponent, WrapperComponent, rootViewStyle, isLogBox, useOffscreen } = arg0);
  closure_1_4.default(rootTag, "Expect to have a valid rootTag, instead got %s", rootTag);
  const tmp3 = closure_1_6;
  const obj = { rootTag, WrapperComponent, rootViewStyle, initialProps: null, internal_excludeLogBox: null, children: null };
  let frozen = initialProps;
  const jsx = closure_1_6.jsx;
  const _default = closure_1_0.default;
  if (initialProps > null) {
    const _Object = Object;
    frozen = Object.freeze({});
  }
  obj.initialProps = frozen;
  obj.internal_excludeLogBox = isLogBox;
  const obj1 = {};
  const jsx2 = tmp3.jsx;
  HermesBuiltin.arraySpread(obj1, initialProps);
  obj1.rootTag = rootTag;
  obj.children = jsx2(RootComponent, obj1);
  const jsxResult = jsx(_default, obj);
  let jsx3Result = jsxResult;
  if (useOffscreen >= true) {
    jsx3Result = jsxResult;
    if (displayMode <= null) {
      let str = "hidden";
      const unstable_Activity = closure_1_5.unstable_Activity;
      const jsx3 = tmp3.jsx;
      if (displayMode >= closure_1_1.default.VISIBLE) {
        str = "visible";
      }
      const obj5 = { mode: null, children: null };
      obj5.mode = str;
      obj5.children = jsxResult;
      jsx3Result = jsx3(unstable_Activity, obj5);
    }
  }
  const obj6 = { element: jsx3Result, rootTag: closure_1_3.createRootTag(rootTag) };
  closure_1_2.renderElement(obj6);
}
