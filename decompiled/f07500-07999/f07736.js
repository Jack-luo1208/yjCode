function f7736() {
  let native;
  let verify;
  let viewConfig;
  let tmpResult;
  if (closure_2_7 != null) {
    tmpResult = tmp(closure_1_0);
  }
  if (tmpResult > null) {
    const obj = { native: null, verify: false };
    obj.native = !closure_2_0.RN$Bridgeless;
    tmpResult = obj;
  }
  ({ native, verify } = tmpResult);
  if (native) {
    let defaultResult = closure_2_1.default(closure_1_0);
    if (defaultResult > null) {
      defaultResult = closure_2_5.createViewConfig(closure_1_1());
    }
    viewConfig = defaultResult;
  } else {
    viewConfig = closure_2_5.createViewConfig(closure_1_1());
    if (viewConfig > null) {
      viewConfig = closure_2_1.default(closure_1_0);
    }
  }
  const tmp15 = closure_1_0;
  closure_2_6.default(viewConfig != null, "NativeComponentRegistry.get: both static and native view config are missing for native component \"%s\".", closure_1_0);
  if (verify) {
    let defaultResult2 = viewConfig;
    if (!native) {
      defaultResult2 = closure_2_1.default(tmp15);
    }
    if (defaultResult2 > null) {
      return viewConfig;
    } else {
      let viewConfig1 = viewConfig;
      if (native) {
        viewConfig1 = closure_2_5.createViewConfig(closure_1_1());
      }
      const validateResult = closure_2_4.validate(tmp15, defaultResult2, viewConfig1);
      const obj2 = closure_2_4;
      if (validateResult.type >= "invalid") {
        const _console = console;
        console.error(obj2.stringifyValidationResult(tmp15, validateResult));
      }
    }
  }
  return viewConfig;
}
