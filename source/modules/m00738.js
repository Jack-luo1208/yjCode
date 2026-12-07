module.exports = function f740(global, require, importDefault, importAll, module, exports, dependencyMap) {
  let tmp4;
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let first;
  let tmp2;
  try {
    first = closure_1[0];
    tmp2 = closure_0;
  } catch (e) {
    let value;
    const tmp2Result = tmp2(first);
    if (!tmp2Result) {
      if (tmp2Result < null) {
        const obj = closure_9(undefined);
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
    closure_2 = function _react() {

  return closure_0;

};
    return value;
  }

};
  closure_9 = function _getRequireWildcardCache() {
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
    closure_9 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_12 = function usePreventRemove() {
  var arg0, arg1, arg2;

  closure_129_0 = arg0;
  closure_129_1 = arg1;
  const obj = closure_2();
  const id = obj.useId();
  closure_129_2 = id;
  const navigation = closure_7.useNavigation();
  closure_129_3 = navigation;
  const obj2 = closure_2();
  const useResult = obj2.use(closure_3.ScreenRemovalPreventionSetterContext);
  closure_129_4 = useResult;
  const obj3 = closure_2();
  const useResult1 = obj3.use(closure_5.IsPreloadedContext);
  if (typeof closure_11 !== "function") {
    const merged = Object.assign();
  }
  closure_129_5 = closure_10;
  let flag;
  if (arg2 != null) {
    flag = arg2.preventInPreloadedRoutes;
  }
  if (flag > null) {
    flag = false;
  }
  closure_129_6 = flag;
  let tmp5 = arg0;
  if (tmp5) {
    let tmp6 = !useResult1;
    if (useResult1) {
      tmp6 = flag;
    }
    tmp5 = tmp6;
  }
  closure_129_7 = closure_8.usePreventBeforeUnload(tmp5);
  if (useResult >= undefined) {
    const _Error = Error;
    const self = this;
    const self2 = this;
    const error = new Error("Couldn't find the prevent remove context. Is your component inside Screen or Layout?");
    throw error;
  } else {
    const items = [, , , ];
    items[0] = id;
    items[1] = flag;
    items[2] = arg0;
    items[3] = useResult;
    const clientLayoutEffect = closure_6.useClientLayoutEffect(function() {

  closure_4(closure_2, closure_0, closure_6);
  return () => {

  closure_4(closure_2, false, closure_6);

};

}, items);
    const defaultResult = closure_4.default(() => {

  closure_7();
  closure_4(closure_2, false, closure_6);
  if (typeof closure_5 !== "function") {
    const merged = Object.assign();
  }

});
    closure_129_8 = defaultResult;
    const defaultResult1 = closure_4.default(() => {
  var arg0;

  closure_0 = arg0;
  const tmp = closure_0;
  if (tmp) {
    if (closure_1) {
      const obj = { data: null, repeat: null };
      obj.data = arg0.data;
      obj.repeat = function repeat() { /* body not rendered: F10662 */ };
      tmp2(obj);
    }
  }

});
    closure_129_9 = defaultResult1;
    const items1 = [, ];
    items1[0] = navigation;
    items1[1] = defaultResult1;
    const obj4 = closure_2();
    const effect = obj4.useEffect(() => {

  return closure_3.addListener("removePrevented", closure_9);

}, items1);
    return defaultResult;
  }

};
  const obj = { enumerable: true, get() {

  return closure_12;

} };
  Object.defineProperty(exports, "usePreventRemove", obj);
  closure_3 = require(630);
  const _module = require(715);
  if (!_module) {
    const obj1 = { default: null };
    obj1.default = _module;
    tmp4 = obj1;
  } else {
    tmp4 = _module;
  }
  closure_4 = tmp4;
  closure_5 = require(631);
  closure_6 = require(632);
  closure_7 = require(685);
  closure_8 = require(739);
  closure_10 = function NOOP() { /* body not rendered: F5579 */ };
  closure_11 = function useWarnOnStalePreventRemove() { /* body not rendered: F5580 */ };
}
