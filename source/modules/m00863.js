module.exports = function f865(global, require, importDefault, importAll, module, exports, dependencyMap) {
  closure_0 = require;
  closure_1 = dependencyMap;
  closure_2 = function _react() {

  let value;
  const tmp2 = closure_0(closure_1[0]);
  if (!tmp2) {
    if (tmp2 < null) {
      const obj = closure_3(undefined);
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
  closure_3 = function _getRequireWildcardCache() {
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
    closure_3 = function _getRequireWildcardCache() {
  var arg0;

  return arg0 ? closure_1 : closure_0;

};
    if (arg0) {
      tmp = weakMap1;
    }
    return tmp;
  }

};
  closure_4 = function useInvalidPreventRemoveError() {
  var arg0, arg1;

  closure_129_0 = arg1;
  const values = Object.values(arg0);
  const found = values.find(function() {
  var arg0;

  const route = arg0.route;
  let tmp = route.key !== undefined;
  if (tmp) {
    tmp = closure_0(route.key);
  }
  return tmp;

});
  closure_129_1 = found;
  let prop;
  if (found != null) {
    const options = found.options;
    if (options != null) {
      prop = options.headerBackButtonMenuEnabled;
    }
  }
  closure_129_2 = prop;
  let name;
  if (found != null) {
    const route = found.route;
    if (route != null) {
      name = route.name;
    }
  }
  closure_129_3 = name;
  const items = [, , ];
  items[0] = found;
  items[1] = prop;
  items[2] = name;
  const obj = closure_2();
  const effect = obj.useEffect(() => {

  if (closure_1 <= null) {
    const tmp = closure_2;
    if (tmp) {
      const _HermesInternal = HermesInternal;
      const _HermesInternal2 = HermesInternal;
      const combined = "The screen " + closure_3 + " uses 'usePreventRemove' hook alongside 'headerBackButtonMenuEnabled: true', which is not supported. \n\n";
      const _console = console;
      console.error(combined + "Consider removing 'headerBackButtonMenuEnabled: true' from " + closure_3 + " screen to get rid of this error.");
    }
  }

}, items);

};
  const obj = { enumerable: true, get() {

  return closure_4;

} };
  Object.defineProperty(exports, "useInvalidPreventRemoveError", obj);
}
