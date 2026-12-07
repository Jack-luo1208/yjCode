function LinkTrigger(arg0) {
  const withAppleZoom = arg0.withAppleZoom;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ withAppleZoom: 0 }));
  const Children = closure_1_3().default.Children;
  if (Children.count(arraySpreadResult.children) <= 1) {
    if (closure_1_3().isValidElement(arraySpreadResult.children)) {
      const obj = {};
      const jsx = closure_1_2().jsx;
      const Slot = closure_1_4.Slot;
      HermesBuiltin.arraySpread(obj, arraySpreadResult);
      const jsxResult = jsx(Slot, obj);
      if (withAppleZoom) {
        const obj1 = { children: null };
        obj1.children = jsxResult;
        return closure_1_2().jsx(closure_1_7.LinkAppleZoom, obj1);
      } else {
        return jsxResult;
      }
    }
  }
  if (arraySpreadResult) {
    if (typeof arraySpreadResult === "object") {
      if ("onPress" in arraySpreadResult) {
        const _Error = Error;
        const self = this;
        const self2 = this;
        const error = new Error("When using Link.Trigger in an asChild Link, you must pass a single child element that will emit onPress event.");
        throw error;
      }
    }
  }
  return arraySpreadResult.children;
}
