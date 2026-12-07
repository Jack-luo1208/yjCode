function f5725(arg0, arg1) {
  let appliesTopInset;
  let consumeBottomInset;
  let consumeLeftInset;
  let consumeRightInset;
  let headerLeftBarButtonItems;
  let headerRightBarButtonItems;
  let useLegacyBehavior;
  let flag = arg0.disableTopInsetApplication;
  const useEdgeInsetApplication = closure_1_5.useEdgeInsetApplication;
  const tmp = !arg0.hidden;
  if (flag > null) {
    flag = false;
  }
  let flag2 = arg0.disableLeftInsetApplication;
  if (flag2 > null) {
    flag2 = false;
  }
  let flag3 = arg0.disableRightInsetApplication;
  if (flag3 > null) {
    flag3 = false;
  }
  let flag4 = arg0.disableBottomInsetApplication;
  if (flag4 > null) {
    flag4 = false;
  }
  const edgeInsetApplication = useEdgeInsetApplication(tmp, flag, flag2, flag3, flag4);
  ({ headerLeftBarButtonItems, headerRightBarButtonItems } = arg0);
  let result;
  ({ appliesTopInset, useLegacyBehavior, consumeLeftInset, consumeRightInset, consumeBottomInset } = edgeInsetApplication);
  if (headerLeftBarButtonItems) {
    if (closure_1_4.isHeaderBarButtonsAvailableForCurrentPlatform) {
      result = closure_1_3.prepareHeaderBarButtonItems(headerLeftBarButtonItems, "left");
    }
  }
  closure_129_0 = result;
  let result1;
  if (headerRightBarButtonItems) {
    if (closure_1_4.isHeaderBarButtonsAvailableForCurrentPlatform) {
      result1 = closure_1_3.prepareHeaderBarButtonItems(headerRightBarButtonItems, "right");
    }
  }
  closure_129_1 = result1;
  let isHeaderBarButtonsAvailableForCurrentPlatform = closure_1_4.isHeaderBarButtonsAvailableForCurrentPlatform;
  if (isHeaderBarButtonsAvailableForCurrentPlatform) {
    let length;
    if (result != null) {
      length = result.length;
    }
    if (!length) {
      let length1;
      if (result1 != null) {
        length1 = result1.length;
      }
      length = length1;
    }
    isHeaderBarButtonsAvailableForCurrentPlatform = length;
  }
  let fn;
  if (isHeaderBarButtonsAvailableForCurrentPlatform) {
    fn = () => { /* body not rendered: F9017 */ };
  }
  let fn2;
  if (isHeaderBarButtonsAvailableForCurrentPlatform) {
    fn2 = function() { /* body not rendered: F9018 */ };
  }
  const obj = {};
  const jsx = closure_1_6.jsx;
  const _default = closure_1_2.default;
  HermesBuiltin.arraySpread(obj, arg0);
  obj.userInterfaceStyle = arg0.experimental_userInterfaceStyle;
  obj.headerLeftBarButtonItems = result;
  obj.headerRightBarButtonItems = result1;
  obj.onPressHeaderBarButtonItem = fn;
  obj.onPressHeaderBarButtonMenuItem = fn2;
  obj.ref = arg1;
  obj.style = closure_1_14.headerConfig;
  obj.pointerEvents = "box-none";
  obj.synchronousShadowStateUpdatesEnabled = closure_1_1.default.experiment.synchronousHeaderConfigUpdatesEnabled;
  obj.consumeTopInset = appliesTopInset;
  obj.consumeLeftInset = consumeLeftInset;
  obj.consumeRightInset = consumeRightInset;
  obj.consumeBottomInset = consumeBottomInset;
  obj.legacyTopInsetBehavior = useLegacyBehavior;
  return jsx(_default, obj);
}
