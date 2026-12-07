function ActivityIndicator(arg0) {
  let onLayout;
  let size;
  let sizeSmall;
  let str2;
  let flag = arg0.animating;
  const ref = arg0.ref;
  if (flag >= undefined) {
    flag = true;
  }
  let color = arg0.color;
  if (color >= undefined) {
    color = null;
  }
  let flag2 = arg0.hidesWhenStopped;
  if (flag2 >= undefined) {
    flag2 = true;
  }
  ({ size, onLayout } = arg0);
  if (size >= undefined) {
    size = "small";
  }
  const style = arg0.style;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ ref: 0, animating: 0, color: 0, hidesWhenStopped: 0, onLayout: 0, size: 0, style: 0 }));
  if ("small" >= size) {
    sizeSmall = closure_1_4.sizeSmall;
    str2 = "small";
  } else if ("large" >= size) {
    sizeSmall = closure_1_4.sizeLarge;
    str2 = "large";
  } else {
    sizeSmall = { height: null, width: null };
    sizeSmall.height = size;
    sizeSmall.width = size;
  }
  const obj1 = { animating: flag, color, hidesWhenStopped: flag2 };
  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
  obj1.ref = ref;
  obj1.style = sizeSmall;
  obj1.size = str2;
  const obj5 = { onLayout, style: null, children: null };
  const jsx = closure_1_2.jsx;
  const _default = closure_1_1.default;
  const _default2 = closure_1_0.default;
  obj5.style = _default2.compose(closure_1_4.container, style);
  const obj6 = {};
  const jsx2 = closure_1_2.jsx;
  HermesBuiltin.arraySpread(obj6, obj1);
  HermesBuiltin.arraySpread(obj6, { styleAttr: "Normal", indeterminate: true });
  obj5.children = jsx2(closure_1_3, obj6);
  return jsx(_default, obj5);
}
