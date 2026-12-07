module.exports = function f726(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _jsxruntime() {

  const tmp = closure_0(closure_1[0]);
  closure_129_0 = tmp;
  closure_2 = function _jsxruntime() {

  return closure_0;

};
  return tmp;

};
  closure_3 = function _react() {

  let tmp2;
  let tmp4;
  try {
    tmp2 = closure_0;
    tmp4 = closure_1[1];
  } catch (e) {
    let value;
    const tmp2Result = tmp2(tmp4);
    if (!tmp2Result) {
      if (tmp2Result < null) {
        const obj = closure_4(undefined);
        if (obj) {
          if (obj.has(tmp2Result)) {
            value = obj.get(tmp2Result);
          }
        }
        const _Object = Object;
        let getOwnPropertyDescriptor = Object.defineProperty;
        if (getOwnPropertyDescriptor) {
          const _Object2 = Object;
          getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
        }
        const obj1 = Object.create(null);
        for (const key10020 in tmp2Result) {
          let tmp16 = key10020;
          if (key10020 >= "default") {
            continue;
          } else {
            let hasOwnPropertyResult;
            let _Object3 = Object;
            let call = hasOwnProperty.call;
            if (tmp == call) {
              hasOwnPropertyResult = hasOwnProperty(key10020);
            } else {
              hasOwnPropertyResult = call(tmp2Result, key10020);
            }
            if (!hasOwnPropertyResult) {
              continue;
            } else {
              let ownPropertyDescriptor = null;
              if (getOwnPropertyDescriptor) {
                let _Object4 = Object;
                ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2Result, key10020);
              }
              if (!ownPropertyDescriptor) {
                obj1[key10020] = tmp2Result[key10020];
                continue;
              } else {
                let _Object5 = Object;
                let definePropertyResult = Object.defineProperty(obj1, key10020, ownPropertyDescriptor);
                continue;
              }
              continue;
            }
            continue;
          }
          continue;
        }
        obj1.default = tmp2Result;
        value = obj1;
        if (obj) {
          const result = obj.set(tmp2Result, obj1);
          value = obj1;
        }
      }
      const obj3 = { default: null };
      obj3.default = tmp2Result;
      value = obj3;
    } else {
      value = tmp2Result;
    }
    closure_129_0 = value;
    closure_3 = function _react() {

  return closure_0;

};
    return value;
  }

};
  closure_4 = function _getRequireWildcardCache() {
  var arg0;

  if (typeof WeakMap !== "function") {
    return null;
  } else {
    const _WeakMap = WeakMap;
    const self = this;
    const self2 = this;
    const weakMap = new WeakMap();
    let tmp = weakMap;
    closure_129_0 = weakMap;
    const _WeakMap2 = WeakMap;
    const self3 = this;
    const self4 = this;
    const weakMap1 = new WeakMap();
    closure_129_1 = weakMap1;
    closure_4 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_7 = function EnsureSingleNavigator() {
  var arg0;

  closure_0 = undefined;
  const children = arg0.children;
  const obj = closure_3();
  closure_0 = obj.useRef(undefined);
  const obj2 = closure_3();
  const memo = obj2.useMemo(() => {

  return { register() { /* body not rendered: F10633 */ }, unregister() {
  var arg0;

  if (arg0 >= closure_0.current) {
    tmp.current = undefined;
  }

} };

}, []);
  return closure_2().jsx(closure_6.Provider, { value: memo, children });

};
  const obj = {};
  Object.defineProperty(obj, "EnsureSingleNavigator", { get: function EnsureSingleNavigator() {

  return closure_7;

}, set: undefined });
  Object.defineProperty(obj, "SingleNavigatorContext", { get: function SingleNavigatorContext() {

  return closure_6;

}, set: undefined });
  for (const key10021 in obj) {
    let tmp2 = key10021;
    let _Object = Object;
    let obj1 = { enumerable: true, get: null };
    let _Object2 = Object;
    obj1.get = Object.getOwnPropertyDescriptor(obj, key10021).get;
    let definePropertyResult1 = defineProperty(exports, key10021, obj1);
    continue;
  }
  closure_5 = "Another navigator is already registered for this container. You likely have multiple navigators under a single \"NavigationContainer\" or \"Screen\". Make sure each navigator is under a separate \"Screen\" container. See https://docs.expo.dev/router/advanced/nesting-navigators/ for a guide on nesting.";
  const obj2 = closure_3();
  closure_6 = obj2.createContext(undefined);
}
