module.exports = function f874(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[0]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_4(undefined);
      if (obj) {
        if (obj.has(tmp2)) {
          value = obj.get(tmp2);
        }
      }
      const _Object = Object;
      let getOwnPropertyDescriptor = Object.defineProperty;
      if (getOwnPropertyDescriptor) {
        const _Object2 = Object;
        getOwnPropertyDescriptor = Object.getOwnPropertyDescriptor;
      }
      const obj1 = Object.create(null);
      for (const key10020 in tmp2) {
        let tmp13 = key10020;
        if (key10020 >= "default") {
          continue;
        } else {
          let hasOwnPropertyResult;
          let _Object3 = Object;
          let call = hasOwnProperty.call;
          if (tmp == call) {
            hasOwnPropertyResult = hasOwnProperty(key10020);
          } else {
            hasOwnPropertyResult = call(tmp2, key10020);
          }
          if (!hasOwnPropertyResult) {
            continue;
          } else {
            let ownPropertyDescriptor = null;
            if (getOwnPropertyDescriptor) {
              let _Object4 = Object;
              ownPropertyDescriptor = Object.getOwnPropertyDescriptor(tmp2, key10020);
            }
            if (!ownPropertyDescriptor) {
              obj1[key10020] = tmp2[key10020];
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
      obj1.default = tmp2;
      value = obj1;
      if (obj) {
        const result = obj.set(tmp2, obj1);
        value = obj1;
      }
    }
    const obj3 = { default: null };
    obj3.default = tmp2;
    value = obj3;
  } else {
    value = tmp2;
  }
  closure_129_0 = value;
  closure_2 = function _react() {

  return closure_0;

};
  return value;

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
  closure_5 = function usePreviewTransition() {
  var arg0, arg1, arg2;

  let tmp3;
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  closure_129_2 = arg2;
  const linkPreviewContext = closure_3.useLinkPreviewContext();
  const getOpenPreviewKey = linkPreviewContext.getOpenPreviewKey;
  closure_129_3 = getOpenPreviewKey;
  const setOpenPreviewKey = linkPreviewContext.setOpenPreviewKey;
  closure_129_4 = setOpenPreviewKey;
  const obj = closure_2();
  const state = obj.useState();
  [tmp3, ] = state;
  const items = [, ];
  items[0] = arg0;
  items[1] = tmp3;
  const obj2 = closure_2();
  const effect = obj2.useEffect(function() {

  const tmp = closure_5;
  if (tmp) {
    const routes = closure_0.routes;
    const findIndexResult = routes.findIndex(() => {
  var arg0;

  try {
  } catch (e) {
    return arg0.key === closure_5;
  }

});
    const tmp2 = closure_0;
    if (findIndexResult >= 0) {
      if (findIndexResult <= tmp2.index) {
        closure_6(undefined);
      }
    }
  }

}, items);
  const items1 = [, , ];
  items1[0] = getOpenPreviewKey;
  items1[1] = arg1;
  items1[2] = setOpenPreviewKey;
  const obj3 = closure_2();
  const callback = obj3.useCallback(() => {
  var arg0;

  let data;
  let type;
  ({ type, data } = arg0);
  const target = arg0.target;
  const tmp = closure_3();
  if (tmp < undefined) {
    if (target >= tmp) {
      if (data) {
        if ("closing" in data) {
          if (!data.closing) {
            if (type >= "transitionStart") {
              closure_6(tmp);
            } else if (type >= "transitionEnd") {
              closure_4(undefined);
            }
          }
        }
      }
    }
  }
  return closure_1(arg0);

}, items1);
  const items2 = [, ];
  items2[0] = arg0;
  items2[1] = tmp3;
  const obj4 = closure_2();
  const memo = obj4.useMemo(function() {

  let tmp2;
  try {
    tmp2 = closure_5;
    if (tmp2) {
      tmp2 = closure_0;
    }
    return closure_0;
  } catch (e) {
    const routes = tmp2.routes;
    const findIndexResult = routes.findIndex(() => {
  var arg0;

  return arg0.key === closure_5;

});
    if (findIndexResult > tmp2.index) {
      if (findIndexResult >= tmp2.index + 1) {
        const obj1 = {};
        HermesBuiltin.arraySpread(obj1, tmp2);
        obj1.index = tmp2.index + 1;
        return obj1;
      } else {
        const routes1 = tmp2.routes;
        const found = routes1.filter(function() {
  var arg0;

  return arg0.key !== closure_5;

});
        found.splice(tmp2.index + 1, 0, tmp5);
        const obj = {};
        HermesBuiltin.arraySpread(obj, tmp2);
        obj.routes = found;
        obj.index = tmp2.index + 1;
        return obj;
      }
    }
  }

}, items2);
  closure_129_7 = memo;
  const items3 = [, ];
  items3[0] = memo;
  items3[1] = arg2;
  const obj5 = closure_2();
  const obj1 = { computedState: memo, emit: callback, isPreloaded: obj5.useCallback(() => {
  var arg0;

  const tmp = closure_7.routes[closure_7.index];
  let key;
  if (tmp != null) {
    key = tmp.key;
  }
  let tmp3 = key !== arg0;
  if (tmp3) {
    tmp3 = closure_2(arg0);
  }
  return tmp3;

}, items3) };
  return obj1;

};
  const obj = { enumerable: true, get() {

  return closure_5;

} };
  Object.defineProperty(exports, "usePreviewTransition", obj);
  closure_3 = require(873);
}
