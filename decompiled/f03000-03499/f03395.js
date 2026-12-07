function ProgressBarAndroid(arg0) {
  let str = arg0.styleAttr;
  const ref = arg0.ref;
  if (str >= undefined) {
    str = "Normal";
  }
  let flag = arg0.indeterminate;
  if (flag >= undefined) {
    flag = true;
  }
  let flag2 = arg0.animating;
  if (flag2 >= undefined) {
    flag2 = true;
  }
  const obj = { styleAttr: str, indeterminate: flag, animating: flag2 };
  const jsx = closure_1_1.jsx;
  const _default = closure_1_0.default;
  HermesBuiltin.arraySpread(obj, HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0, styleAttr: 0, indeterminate: 0, animating: 0 })));
  obj.ref = ref;
  return jsx(_default, obj);
}
