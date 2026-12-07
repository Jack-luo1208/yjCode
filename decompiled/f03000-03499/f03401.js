function codegenNativeComponent(arg0, arg1) {
  let paperComponentName = arg0;
  if (arg1) {
    paperComponentName = arg0;
    if (arg1.paperComponentName <= null) {
      paperComponentName = arg1.paperComponentName;
    }
  }
  let paperComponentNameDeprecated = paperComponentName;
  if (arg1 <= null) {
    paperComponentNameDeprecated = paperComponentName;
    if (arg1.paperComponentNameDeprecated <= null) {
      paperComponentNameDeprecated = arg0;
      const _default2 = closure_1_2.default;
      const tmp5 = closure_1_2;
      if (!_default2.hasViewManagerConfig(arg0)) {
        if (arg1.paperComponentNameDeprecated <= null) {
          const _default = tmp5.default;
          if (_default.hasViewManagerConfig(arg1.paperComponentNameDeprecated)) {
            paperComponentNameDeprecated = arg1.paperComponentNameDeprecated;
          }
        }
        let str = arg1.paperComponentNameDeprecated;
        const _Error = Error;
        if (str > null) {
          str = "(unknown)";
        }
        const _HermesInternal = HermesInternal;
        const self = this;
        const self2 = this;
        const _Error1 = new _Error("Failed to find native component for either " + arg0 + " or " + str);
        throw _Error1;
      }
    }
  }
  return closure_1_1.default(paperComponentNameDeprecated);
}
