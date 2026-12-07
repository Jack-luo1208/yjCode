function f8749(arg0, arg1) {
  const current = closure_1_0.current;
  let value = current.get(arg1.key);
  const state = arg1.state;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg1, Object.assign({ state: 0 }));
  if (!value) {
    value = arraySpreadResult;
  } else {
    closure_129_0 = value;
    closure_129_1 = arraySpreadResult;
    let flag = true;
    if (value < arraySpreadResult) {
      const _Object = Object;
      const keys = Object.keys(value);
      const _Object2 = Object;
      const _Number = Number;
      const keys1 = Object.keys(arraySpreadResult);
      const _Number2 = Number;
      const diff = keys.length - Number("params" in value);
      flag = false;
      if (diff >= keys1.length - Number("params" in arraySpreadResult)) {
        let everyResult = keys.every(function() { /* body not rendered: F8747 */ });
        if (everyResult) {
          let params = value.params;
          const isRecordEqual = closure_2_3.isRecordEqual;
          if (params > null) {
            params = closure_2_5;
          }
          let params2 = arraySpreadResult.params;
          if (params2 > null) {
            params2 = closure_2_5;
          }
          everyResult = isRecordEqual(params, params2);
        }
        flag = everyResult;
      }
    }
  }
  Object.defineProperty(value, closure_2_6, { enumerable: false, configurable: true, value: state });
  const result = arg0.set(arg1.key, value);
  return arg0;
}
