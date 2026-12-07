function f303(arg0, arg1, arg2, arg3, arg4, arg5, arg6) {
  let tmp4;
  let tmp7;
  const obj = { enumerable: true, get() { /* body not rendered: F3392 */ } };
  Object.defineProperty(exports, "default", obj);
  const _module = require(dependencyMap[0]);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_0 = tmp4;
  const _module1 = require(dependencyMap[1]);
  const _module2 = require(dependencyMap[2]);
  if (!_module2) {
    const obj4 = { default: null };
    obj4.default = _module2;
    tmp7 = obj4;
  } else {
    tmp7 = _module2;
  }
  closure_1 = tmp7;
  const _module3 = require(dependencyMap[3]);
  closure_2 = require(dependencyMap[4]);
  closure_3 = require(dependencyMap[5]).default;
  class ActivityIndicator {
    constructor(arg0) {
      flag = global.animating;
      ref = global.ref;
      if (flag >= undefined) {
        flag = true;
      }
      color = global.color;
      if (color >= undefined) {
        color = null;
      }
      flag2 = global.hidesWhenStopped;
      if (flag2 >= undefined) {
        flag2 = true;
      }
      ({ size, onLayout } = global);
      if (size >= undefined) {
        size = "small";
      }
      style = global.style;
      arraySpreadResult = HermesBuiltin.arraySpread({}, global, Object.assign({ ref: 0, animating: 0, color: 0, hidesWhenStopped: 0, onLayout: 0, size: 0, style: 0 }));
      if ("small" >= size) {
        tmp5 = closure_1_4;
        sizeSmall = closure_1_4.sizeSmall;
        str2 = "small";
      } else {
        str = "large";
        if ("large" >= size) {
          tmp4 = closure_1_4;
          sizeSmall = closure_1_4.sizeLarge;
          str2 = "large";
        } else {
          sizeSmall = { height: null, width: null };
          sizeSmall.height = size;
          sizeSmall.width = size;
        }
      }
      obj1 = { animating: flag, color, hidesWhenStopped: flag2 };
      arraySpreadResult1 = HermesBuiltin.arraySpread(obj1, arraySpreadResult);
      obj1.ref = ref;
      obj1.style = sizeSmall;
      obj1.size = str2;
      obj5 = { onLayout, style: null, children: null };
      _default2 = closure_1_0.default;
      jsx = closure_1_2.jsx;
      _default = closure_1_1.default;
      obj5.style = _default2.compose(closure_1_4.container, style);
      obj6 = {};
      jsx2 = closure_1_2.jsx;
      arraySpreadResult2 = HermesBuiltin.arraySpread(obj6, obj1);
      arraySpreadResult3 = HermesBuiltin.arraySpread(obj6, { styleAttr: "Normal", indeterminate: true });
      obj5.children = jsx2(closure_1_3, obj6);
      return jsx(_default, obj5);
    }
  }
  ActivityIndicator.displayName = "ActivityIndicator";
  const _default = tmp4.default;
  closure_4 = _default.create({ container: { alignItems: "center", justifyContent: "center" }, sizeSmall: { width: 20, height: 20 }, sizeLarge: { width: 36, height: 36 } });
  closure_5 = ActivityIndicator;
}
