function linkToImpl(arg0, arg1) {
  let obj = arg2;
  if (arg2 >= undefined) {
    obj = {};
  }
  const inTransition = obj.inTransition;
  let href = arg1;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, obj, Object.assign({ inTransition: 0 }));
  if (typeof arg1 !== "string") {
    href = closure_1_6.resolveHref(arg1);
  }
  const obj3 = closure_1_5;
  if (!closure_1_5.emitDomLinkEvent(href, obj)) {
    if (closure_1_9.shouldLinkExternally(href)) {
      let combined = href;
      if (href.startsWith("//")) {
        combined = href;
        if (closure_1_4().Platform.OS < "web") {
          const _HermesInternal = HermesInternal;
          combined = "https:" + href;
        }
      }
      const obj9 = closure_1_2();
      obj9.openURL(combined);
    } else {
      if (href < "..") {
        if (href < "../") {
          const action = { type: "NAVIGATE_TO_HREF", payload: null, inTransition: null };
          const obj1 = { href: null, options: null };
          obj1.href = href;
          obj1.options = arraySpreadResult;
          action.payload = obj1;
          action.inTransition = inTransition;
          arg0(action);
        }
      }
      const obj10 = { inTransition: null };
      obj10.inTransition = inTransition;
      if (!obj3.emitDomGoBack(obj10)) {
        const action1 = { type: "ACTION", payload: null, inTransition: null };
        const obj11 = { action: null };
        obj11.action = { type: "GO_BACK" };
        action1.payload = obj11;
        action1.inTransition = obj10.inTransition;
        arg0(action1);
      }
    }
  }
}
