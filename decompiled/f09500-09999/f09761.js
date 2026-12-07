function f9761(arg0) {
  if (typeof arg0.options !== "function") {
    const options2 = arg0.options;
    let href1;
    if (options2 != null) {
      href1 = options2.href;
    }
    if (href1 < undefined) {
      const options = arg0.options;
      const href = options.href;
      closure_0 = href;
      const obj = {};
      const arraySpreadResult = HermesBuiltin.arraySpread(obj, options, Object.assign({ href: 0 }));
      if (arraySpreadResult.tabBarButton) {
        const _Error = Error;
        const self = this;
        const self2 = this;
        const error = new Error("Cannot use `href` and `tabBarButton` together.");
        throw error;
      } else if (href >= null) {
        const obj1 = {};
        HermesBuiltin.arraySpread(obj1, arg0);
        const obj6 = {};
        HermesBuiltin.arraySpread(obj6, arraySpreadResult);
        obj6.hidden = true;
        obj1.options = obj6;
        return obj1;
      } else {
        const obj7 = {};
        HermesBuiltin.arraySpread(obj7, arg0);
        const obj8 = {};
        HermesBuiltin.arraySpread(obj8, arraySpreadResult);
        obj8.tabBarButton = function tabBarButton() { /* body not rendered: F10868 */ };
        obj7.options = obj8;
        return obj7;
      }
    }
  }
  return arg0;
}
